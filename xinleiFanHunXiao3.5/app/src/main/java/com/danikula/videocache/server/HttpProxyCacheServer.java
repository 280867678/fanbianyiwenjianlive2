package com.danikula.videocache.server;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.danikula.videocache.entity.HlsPlay;
import com.danikula.videocache.entity.HlsPlayConstant;
import com.danikula.videocache.file.DiskUsage;
import com.danikula.videocache.file.FileNameGenerator;
import com.danikula.videocache.file.FileNameUtil;
import com.danikula.videocache.file.Md5FileNameGenerator;
import com.danikula.videocache.file.TotalCountLruDiskUsage;
import com.danikula.videocache.file.TotalSizeLruDiskUsage;
import com.danikula.videocache.headers.EmptyHeadersInjector;
import com.danikula.videocache.headers.HeaderInjector;
import com.danikula.videocache.sourcestorage.SourceInfoStorage;
import com.danikula.videocache.sourcestorage.SourceInfoStorageFactory;
import com.tencent.smtt.sdk.TbsListener;
import java.io.File;
import java.io.IOException;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.eclipse.jetty.util.StringUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import timber.log.Timber;

/* loaded from: classes7.dex */
public class HttpProxyCacheServer {
    private static final Logger LOG = LoggerFactory.getLogger("HttpProxyCacheServer");
    public static String PROXY_HOST = "127.0.0.1";
    public static int port;
    private CacheListener cacheListener;
    private final Object clientsLock;
    private final Map<String, HttpProxyCacheServerClients> clientsMap;
    public Config config;
    private final Map<String, Object> hlsPlayMap;
    private boolean isCheckCache;
    private Pinger pinger;
    private ServerSocket serverSocket;
    private final ExecutorService socketProcessor;
    private Thread waitConnectionThread;

    private HttpProxyCacheServer(Config config) {
        this.clientsLock = new Object();
        this.socketProcessor = Executors.newFixedThreadPool(8);
        this.clientsMap = new ConcurrentHashMap();
        this.hlsPlayMap = new ConcurrentHashMap();
        this.isCheckCache = true;
        this.config = (Config) Preconditions.checkNotNull(config);
        initProxyCacheServer();
    }

    private HttpProxyCacheServer(Config config, String str) {
        this.clientsLock = new Object();
        this.socketProcessor = Executors.newFixedThreadPool(8);
        this.clientsMap = new ConcurrentHashMap();
        this.hlsPlayMap = new ConcurrentHashMap();
        this.isCheckCache = true;
        this.config = (Config) Preconditions.checkNotNull(config);
        try {
            PROXY_HOST = str;
            this.serverSocket = new ServerSocket(0, 8, InetAddress.getByName(PROXY_HOST));
            port = this.serverSocket.getLocalPort();
            IgnoreHostProxySelector.install(PROXY_HOST, port);
            CountDownLatch countDownLatch = new CountDownLatch(1);
            this.waitConnectionThread = new Thread(new WaitRequestsRunnable(countDownLatch));
            this.waitConnectionThread.start();
            countDownLatch.await();
            this.pinger = new Pinger(PROXY_HOST, port);
            Logger logger = LOG;
            logger.info("Proxy cache server started. Is it alive? " + isAlive());
        } catch (IOException | InterruptedException e) {
            this.socketProcessor.shutdown();
            throw new IllegalStateException("Error starting local proxy server", e);
        }
    }

    private void initProxyCacheServer() {
        try {
            PROXY_HOST = StringUtil.ALL_INTERFACES;
            this.serverSocket = new ServerSocket(0, 8, InetAddress.getByName(PROXY_HOST));
            port = this.serverSocket.getLocalPort();
            IgnoreHostProxySelector.install(PROXY_HOST, port);
            CountDownLatch countDownLatch = new CountDownLatch(1);
            this.waitConnectionThread = new Thread(new WaitRequestsRunnable(countDownLatch));
            this.waitConnectionThread.start();
            countDownLatch.await();
            this.pinger = new Pinger(PROXY_HOST, port);
            Logger logger = LOG;
            logger.info("Proxy cache server started. Is it alive? " + isAlive());
        } catch (IOException | InterruptedException e) {
            this.socketProcessor.shutdown();
            throw new IllegalStateException("Error starting local proxy server", e);
        }
    }

    public String getProxyUrl(String str) {
        clearMemCache();
        Timber.Tree tag = Timber.tag("TTT");
        tag.mo18i("origin video url:" + str, new Object[0]);
        if (isAlive()) {
            return appendToProxyUrl(str);
        }
        initProxyCacheServer();
        return isAlive() ? appendToProxyUrl(str) : str;
    }

    public void clearMemCache() {
        HlsPlayConstant.clear();
        this.hlsPlayMap.clear();
        shutdownClients();
    }

    public String getProxyUrl(String str, boolean z) {
        if (!z || !isCached(str)) {
            return isAlive() ? appendToProxyUrl(str) : str;
        }
        File cacheFile = getCacheFile(str);
        touchFileSafely(cacheFile);
        return Uri.fromFile(cacheFile).toString();
    }

    public void registerCacheListener(CacheListener cacheListener, String str) {
        Preconditions.checkAllNotNull(cacheListener, str);
        synchronized (this.clientsLock) {
            try {
                this.cacheListener = cacheListener;
                getClients(str).registerCacheListener(cacheListener);
            } catch (ProxyCacheException e) {
                LOG.warn("Error registering cache listener", (Throwable) e);
            }
        }
    }

    public void unregisterCacheListener(CacheListener cacheListener, String str) {
        Preconditions.checkAllNotNull(cacheListener, str);
        synchronized (this.clientsLock) {
            try {
                getClients(str).unregisterCacheListener(cacheListener);
            } catch (ProxyCacheException e) {
                LOG.warn("Error registering cache listener", (Throwable) e);
            }
        }
    }

    public void unregisterCacheListener(CacheListener cacheListener) {
        Preconditions.checkNotNull(cacheListener);
        synchronized (this.clientsLock) {
            for (HttpProxyCacheServerClients httpProxyCacheServerClients : this.clientsMap.values()) {
                httpProxyCacheServerClients.unregisterCacheListener(cacheListener);
            }
        }
    }

    public boolean isCached(String str) {
        Preconditions.checkNotNull(str, "Url can't be null!");
        return getCacheFile(str).exists();
    }

    public void shutdown() {
        LOG.info("Shutdown proxy server");
        shutdownClients();
        this.config.sourceInfoStorage.release();
        this.waitConnectionThread.interrupt();
        try {
            if (!this.serverSocket.isClosed()) {
                this.serverSocket.close();
            }
        } catch (IOException e) {
            onError(new ProxyCacheException("Error shutting down proxy server", e));
        }
    }

    private boolean isAlive() {
        return this.pinger.ping(3, TbsListener.ErrorCode.NEEDDOWNLOAD_1);
    }

    public static String appendToProxyUrl(String str) {
        return String.format(Locale.US, "http://%s:%d/%s", PROXY_HOST, Integer.valueOf(port), ProxyCacheUtils.encode(str));
    }

    private File getCacheFile(String str) {
        Config config = this.config;
        return new File(config.cacheRoot, config.fileNameGenerator.generate(str));
    }

    private void touchFileSafely(File file) {
        try {
            this.config.diskUsage.touch(file);
        } catch (IOException e) {
            Logger logger = LOG;
            logger.error("Error touching file " + file, (Throwable) e);
        }
    }

    public void shutdownClients() {
        synchronized (this.clientsLock) {
            for (HttpProxyCacheServerClients httpProxyCacheServerClients : this.clientsMap.values()) {
                httpProxyCacheServerClients.shutdown();
            }
            this.clientsMap.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void waitForRequest() {
        while (!Thread.currentThread().isInterrupted()) {
            try {
                Socket accept = this.serverSocket.accept();
                Logger logger = LOG;
                logger.debug("Accept new socket " + accept);
                this.socketProcessor.submit(new SocketProcessorRunnable(accept));
            } catch (IOException e) {
                onError(new ProxyCacheException("Error during waiting connection", e));
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01b6 A[Catch: all -> 0x01f9, IOException -> 0x01fc, ProxyCacheException -> 0x01fe, SocketException -> 0x0218, TryCatch #3 {ProxyCacheException -> 0x01fe, SocketException -> 0x0218, IOException -> 0x01fc, blocks: (B:3:0x0010, B:5:0x0020, B:6:0x0026, B:9:0x0053, B:11:0x005f, B:13:0x0065, B:15:0x006b, B:17:0x0073, B:19:0x007b, B:21:0x0087, B:24:0x00ae, B:26:0x00b4, B:27:0x00b8, B:29:0x00be, B:31:0x00d4, B:32:0x00e0, B:35:0x00ea, B:38:0x00f4, B:40:0x00fa, B:42:0x0100, B:43:0x011c, B:44:0x013f, B:46:0x014a, B:47:0x015f, B:48:0x0177, B:50:0x017d, B:52:0x0183, B:53:0x0198, B:55:0x01ae, B:57:0x01b6, B:58:0x01be, B:60:0x01e1, B:61:0x01e7), top: B:78:0x0010, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01e1 A[Catch: all -> 0x01f9, IOException -> 0x01fc, ProxyCacheException -> 0x01fe, SocketException -> 0x0218, TryCatch #3 {ProxyCacheException -> 0x01fe, SocketException -> 0x0218, IOException -> 0x01fc, blocks: (B:3:0x0010, B:5:0x0020, B:6:0x0026, B:9:0x0053, B:11:0x005f, B:13:0x0065, B:15:0x006b, B:17:0x0073, B:19:0x007b, B:21:0x0087, B:24:0x00ae, B:26:0x00b4, B:27:0x00b8, B:29:0x00be, B:31:0x00d4, B:32:0x00e0, B:35:0x00ea, B:38:0x00f4, B:40:0x00fa, B:42:0x0100, B:43:0x011c, B:44:0x013f, B:46:0x014a, B:47:0x015f, B:48:0x0177, B:50:0x017d, B:52:0x0183, B:53:0x0198, B:55:0x01ae, B:57:0x01b6, B:58:0x01be, B:60:0x01e1, B:61:0x01e7), top: B:78:0x0010, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01e7 A[Catch: all -> 0x01f9, IOException -> 0x01fc, ProxyCacheException -> 0x01fe, SocketException -> 0x0218, TRY_LEAVE, TryCatch #3 {ProxyCacheException -> 0x01fe, SocketException -> 0x0218, IOException -> 0x01fc, blocks: (B:3:0x0010, B:5:0x0020, B:6:0x0026, B:9:0x0053, B:11:0x005f, B:13:0x0065, B:15:0x006b, B:17:0x0073, B:19:0x007b, B:21:0x0087, B:24:0x00ae, B:26:0x00b4, B:27:0x00b8, B:29:0x00be, B:31:0x00d4, B:32:0x00e0, B:35:0x00ea, B:38:0x00f4, B:40:0x00fa, B:42:0x0100, B:43:0x011c, B:44:0x013f, B:46:0x014a, B:47:0x015f, B:48:0x0177, B:50:0x017d, B:52:0x0183, B:53:0x0198, B:55:0x01ae, B:57:0x01b6, B:58:0x01be, B:60:0x01e1, B:61:0x01e7), top: B:78:0x0010, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void processSocket(Socket socket) {
        StringBuilder sb;
        Logger logger;
        Exception e;
        GetRequest read;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        try {
            try {
                read = GetRequest.read(socket.getInputStream());
                str = read.uri;
                if (!str.equals("ping")) {
                    str = ProxyCacheUtils.decode(read.uri);
                }
                Timber.tag("TTT").mo18i("Request to cache proxy:" + read + " url:" + str, new Object[0]);
                int indexOf = str.indexOf("?");
                str2 = "";
                if (indexOf != -1) {
                    str3 = str.substring(0, indexOf);
                    str4 = str.substring(indexOf + 1);
                } else {
                    str3 = str;
                    str4 = str2;
                }
            } catch (ProxyCacheException e2) {
                e = e2;
                onError(new ProxyCacheException("Error processing request", e));
                e.printStackTrace();
                releaseSocket(socket);
                logger = LOG;
                sb = new StringBuilder();
            } catch (SocketException e3) {
                LOG.debug("Closing socket… Socket is closed by client.");
                e3.printStackTrace();
                releaseSocket(socket);
                logger = LOG;
                sb = new StringBuilder();
            } catch (IOException e4) {
                e = e4;
                onError(new ProxyCacheException("Error processing request", e));
                e.printStackTrace();
                releaseSocket(socket);
                logger = LOG;
                sb = new StringBuilder();
            }
            if (!str3.equals("ping") && !str3.startsWith("http") && (str3.endsWith("ts") || str3.endsWith("key"))) {
                HlsPlay hlsPlay = HlsPlayConstant.getHlsPlay(this.hlsPlayMap, FileNameUtil.getFileName(str3));
                if (hlsPlay == null) {
                    Timber.tag("TTT").mo18i("url parse error", new Object[0]);
                    releaseSocket(socket);
                    LOG.debug("Opened connections: " + getClientsCount());
                    return;
                }
                if (TextUtils.isEmpty(str4)) {
                    str4 = hlsPlay.getFileParam();
                }
                if (str3.contains("/") && !FileNameUtil.isPlayCache(this.config.sourceInfoStorage.getContext(), this.config.cacheRoot.getAbsolutePath())) {
                    str2 = str3.substring(0, str3.indexOf(47));
                }
                String str6 = hlsPlay.filePath;
                if (!str6.startsWith("http") && !str6.startsWith("HTTP")) {
                    if (TextUtils.isEmpty(str4)) {
                        String paramType = hlsPlay.getParamType(false);
                        if (TextUtils.isEmpty(paramType)) {
                            str5 = hlsPlay.rootUrl + "/" + str3;
                        } else {
                            str5 = hlsPlay.rootUrl + "/" + str3 + paramType;
                        }
                    } else if (str4.contains("type=")) {
                        str5 = hlsPlay.rootUrl + "/" + str3 + "?" + str4;
                    } else {
                        str5 = hlsPlay.rootUrl + "/" + str3 + "?" + str4 + hlsPlay.getParamType(true);
                    }
                    if (str5.contains(".m3u8")) {
                        clearMemCache();
                        HlsPlayConstant.loadM3U8(this.hlsPlayMap);
                    }
                    Timber.tag("TTT").mo18i("proxy url:" + str5, new Object[0]);
                    if (this.pinger.isPingRequest(str)) {
                        this.pinger.responseToPing(socket);
                    } else {
                        getClients(str5, str2).processRequest(read, socket);
                    }
                    releaseSocket(socket);
                    logger = LOG;
                    sb = new StringBuilder();
                    sb.append("Opened connections: ");
                    sb.append(getClientsCount());
                    logger.debug(sb.toString());
                }
                if (!str6.contains("?")) {
                    str5 = str6 + hlsPlay.getParamType(false);
                } else if (!str6.contains("type=")) {
                    str5 = str6 + hlsPlay.getParamType(true);
                }
                if (str5.contains(".m3u8")) {
                }
                Timber.tag("TTT").mo18i("proxy url:" + str5, new Object[0]);
                if (this.pinger.isPingRequest(str)) {
                }
                releaseSocket(socket);
                logger = LOG;
                sb = new StringBuilder();
                sb.append("Opened connections: ");
                sb.append(getClientsCount());
                logger.debug(sb.toString());
            }
            str5 = str;
            if (str5.contains(".m3u8")) {
            }
            Timber.tag("TTT").mo18i("proxy url:" + str5, new Object[0]);
            if (this.pinger.isPingRequest(str)) {
            }
            releaseSocket(socket);
            logger = LOG;
            sb = new StringBuilder();
            sb.append("Opened connections: ");
            sb.append(getClientsCount());
            logger.debug(sb.toString());
        } catch (Throwable th) {
            releaseSocket(socket);
            LOG.debug("Opened connections: " + getClientsCount());
            throw th;
        }
    }

    private HttpProxyCacheServerClients getClients(String str) throws ProxyCacheException {
        HttpProxyCacheServerClients httpProxyCacheServerClients;
        synchronized (this.clientsLock) {
            httpProxyCacheServerClients = this.clientsMap.get(str);
            if (httpProxyCacheServerClients == null) {
                httpProxyCacheServerClients = new HttpProxyCacheServerClients(str, this.config, this.hlsPlayMap);
                this.clientsMap.put(str, httpProxyCacheServerClients);
                httpProxyCacheServerClients.registerCacheListener(this.cacheListener);
            }
        }
        return httpProxyCacheServerClients;
    }

    private HttpProxyCacheServerClients getClients(String str, String str2) throws ProxyCacheException {
        HttpProxyCacheServerClients httpProxyCacheServerClients;
        synchronized (this.clientsLock) {
            httpProxyCacheServerClients = this.clientsMap.get(str);
            if (httpProxyCacheServerClients == null) {
                httpProxyCacheServerClients = new HttpProxyCacheServerClients(str, this.config, this.hlsPlayMap, str2);
                this.clientsMap.put(str, httpProxyCacheServerClients);
                httpProxyCacheServerClients.registerCacheListener(this.cacheListener);
            }
        }
        return httpProxyCacheServerClients;
    }

    private int getClientsCount() {
        int i;
        synchronized (this.clientsLock) {
            i = 0;
            for (HttpProxyCacheServerClients httpProxyCacheServerClients : this.clientsMap.values()) {
                i += httpProxyCacheServerClients.getClientsCount();
            }
        }
        return i;
    }

    private void releaseSocket(Socket socket) {
        closeSocketInput(socket);
        closeSocketOutput(socket);
        closeSocket(socket);
    }

    private void closeSocketInput(Socket socket) {
        try {
            if (!socket.isInputShutdown()) {
                socket.shutdownInput();
            }
        } catch (SocketException unused) {
            LOG.debug("Releasing input stream… Socket is closed by client.");
        } catch (IOException e) {
            onError(new ProxyCacheException("Error closing socket input stream", e));
        }
    }

    private void closeSocketOutput(Socket socket) {
        try {
            if (!socket.isOutputShutdown()) {
                socket.shutdownOutput();
            }
        } catch (IOException e) {
            LOG.warn("Failed to close socket on proxy side: {}. It seems client have already closed connection.", e.getMessage());
        }
    }

    private void closeSocket(Socket socket) {
        try {
            if (!socket.isClosed()) {
                socket.close();
            }
        } catch (IOException e) {
            onError(new ProxyCacheException("Error closing socket", e));
        }
    }

    private void onError(Throwable th) {
        LOG.error("HttpProxyCacheServer error", th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes7.dex */
    public final class WaitRequestsRunnable implements Runnable {
        private final CountDownLatch startSignal;

        public WaitRequestsRunnable(CountDownLatch countDownLatch) {
            this.startSignal = countDownLatch;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.startSignal.countDown();
            HttpProxyCacheServer.this.waitForRequest();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes7.dex */
    public final class SocketProcessorRunnable implements Runnable {
        private final Socket socket;

        public SocketProcessorRunnable(Socket socket) {
            this.socket = socket;
        }

        @Override // java.lang.Runnable
        public void run() {
            HttpProxyCacheServer.this.processSocket(this.socket);
        }
    }

    public Map<String, Object> getHlsPlayMap() {
        return this.hlsPlayMap;
    }

    public void setCheckCache(boolean z) {
        this.isCheckCache = z;
    }

    /* loaded from: classes7.dex */
    public static final class Builder {
        private static final long DEFAULT_MAX_SIZE = 536870912;
        private File cacheRoot;
        private DiskUsage diskUsage = new TotalSizeLruDiskUsage(536870912);
        private FileNameGenerator fileNameGenerator = new Md5FileNameGenerator();
        private HeaderInjector headerInjector = new EmptyHeadersInjector();
        private SourceInfoStorage sourceInfoStorage;

        public Builder(Context context) {
            this.sourceInfoStorage = SourceInfoStorageFactory.newSourceInfoStorage(context);
            this.cacheRoot = StorageUtils.getIndividualCacheDirectory(context);
        }

        public Builder cacheDirectory(File file) {
            this.cacheRoot = (File) Preconditions.checkNotNull(file);
            return this;
        }

        public Builder fileNameGenerator(FileNameGenerator fileNameGenerator) {
            this.fileNameGenerator = (FileNameGenerator) Preconditions.checkNotNull(fileNameGenerator);
            return this;
        }

        public Builder maxCacheSize(long j) {
            this.diskUsage = new TotalSizeLruDiskUsage(j);
            return this;
        }

        public Builder maxCacheFilesCount(int i) {
            this.diskUsage = new TotalCountLruDiskUsage(i);
            return this;
        }

        public Builder diskUsage(DiskUsage diskUsage) {
            this.diskUsage = (DiskUsage) Preconditions.checkNotNull(diskUsage);
            return this;
        }

        public Builder headerInjector(HeaderInjector headerInjector) {
            this.headerInjector = (HeaderInjector) Preconditions.checkNotNull(headerInjector);
            return this;
        }

        public HttpProxyCacheServer build() {
            return new HttpProxyCacheServer(buildConfig());
        }

        public HttpProxyCacheServer build(String str) {
            return new HttpProxyCacheServer(buildConfig(), str);
        }

        private Config buildConfig() {
            return new Config(this.cacheRoot, this.fileNameGenerator, this.diskUsage, this.sourceInfoStorage, this.headerInjector);
        }
    }
}
