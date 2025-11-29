package com.danikula.videocache.server;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.danikula.videocache.entity.HlsPlay;
import com.danikula.videocache.entity.HlsPlayConstant;
import com.danikula.videocache.file.FileCache;
import com.danikula.videocache.file.FileNameUtil;
import com.danikula.videocache.net.OkHttpUrlSource;
import java.io.File;
import java.io.IOException;
import java.net.Socket;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import timber.log.Timber;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes7.dex */
public final class HttpProxyCacheServerClients {
    private final Config config;
    private Map<String, Object> hlsPlayMap;
    private volatile HttpProxyCache proxyCache;
    private String tsMultistagePath;
    private final CacheListener uiCacheListener;
    private final String url;
    private final AtomicInteger clientsCount = new AtomicInteger(0);
    private final List<CacheListener> listeners = new CopyOnWriteArrayList();
    private final Object shutdownLock = new Object();

    public HttpProxyCacheServerClients(String str, Config config) {
        this.url = (String) Preconditions.checkNotNull(str);
        this.config = (Config) Preconditions.checkNotNull(config);
        this.uiCacheListener = new UiListenerHandler(str, this.listeners);
    }

    public HttpProxyCacheServerClients(String str, Config config, Map<String, Object> map) {
        this.url = (String) Preconditions.checkNotNull(str);
        this.config = (Config) Preconditions.checkNotNull(config);
        this.uiCacheListener = new UiListenerHandler(str, this.listeners);
        this.hlsPlayMap = map;
    }

    public HttpProxyCacheServerClients(String str, Config config, Map<String, Object> map, String str2) {
        this.url = (String) Preconditions.checkNotNull(str);
        this.config = (Config) Preconditions.checkNotNull(config);
        this.uiCacheListener = new UiListenerHandler(str, this.listeners);
        this.hlsPlayMap = map;
        this.tsMultistagePath = str2;
    }

    public void processRequest(GetRequest getRequest, Socket socket) throws ProxyCacheException, IOException {
        startProcessRequest();
        try {
            try {
                this.clientsCount.incrementAndGet();
                this.proxyCache.processRequest(getRequest, socket);
            } catch (Exception e) {
                e.printStackTrace();
            }
        } finally {
            finishProcessRequest();
        }
    }

    private synchronized void startProcessRequest() throws ProxyCacheException {
        this.proxyCache = this.proxyCache == null ? newHttpProxyCache() : this.proxyCache;
    }

    private synchronized void finishProcessRequest() {
        synchronized (this.shutdownLock) {
            if (this.clientsCount.decrementAndGet() <= 0) {
                this.proxyCache.shutdown();
                this.proxyCache = null;
            }
        }
    }

    public void registerCacheListener(CacheListener cacheListener) {
        this.listeners.add(cacheListener);
    }

    public void unregisterCacheListener(CacheListener cacheListener) {
        this.listeners.remove(cacheListener);
    }

    public void shutdown() {
        synchronized (this.shutdownLock) {
            this.listeners.clear();
            if (this.proxyCache != null) {
                this.proxyCache.registerCacheListener(null);
                this.proxyCache.shutdown();
                this.proxyCache = null;
            }
            this.clientsCount.set(0);
        }
    }

    public int getClientsCount() {
        return this.clientsCount.get();
    }

    private HttpProxyCache newHttpProxyCache() throws ProxyCacheException {
        FileCache fileCache;
        String str = this.url;
        Config config = this.config;
        OkHttpUrlSource okHttpUrlSource = new OkHttpUrlSource(str, config.sourceInfoStorage, config.headerInjector);
        String generateFileName = FileNameUtil.generateFileName(this.url);
        String fileName = FileNameUtil.getFileName(this.url);
        if (generateFileName.trim().toLowerCase().endsWith("ts") || generateFileName.trim().toLowerCase().endsWith("key")) {
            HlsPlay hlsPlay = HlsPlayConstant.getHlsPlay(this.hlsPlayMap, fileName);
            if (hlsPlay != null) {
                fileCache = new FileCache(new File(this.config.cacheRoot, FileNameUtil.generate(this.config.cacheRoot.getAbsolutePath(), hlsPlay.url, generateFileName, this.tsMultistagePath)), this.config.diskUsage);
            } else {
                Timber.tag("TTT").mo18i("url parse error", new Object[0]);
                throw new ProxyCacheException("url parse error for HttpProxyCache");
            }
        } else {
            fileCache = new FileCache(new File(this.config.cacheRoot, FileNameUtil.generate(this.config.cacheRoot.getAbsolutePath(), this.url, generateFileName)), this.config.diskUsage);
        }
        Timber.Tree tag = Timber.tag("TTT");
        tag.mo18i("FileCache:" + fileCache.getFile().getAbsolutePath(), new Object[0]);
        HttpProxyCache httpProxyCache = new HttpProxyCache(okHttpUrlSource, fileCache, this.hlsPlayMap, this.config);
        httpProxyCache.registerCacheListener(this.uiCacheListener);
        return httpProxyCache;
    }

    /* loaded from: classes7.dex */
    private static final class UiListenerHandler extends Handler implements CacheListener {
        private final List<CacheListener> listeners;
        private final String url;

        public UiListenerHandler(String str, List<CacheListener> list) {
            super(Looper.getMainLooper());
            this.url = str;
            this.listeners = list;
        }

        @Override // com.danikula.videocache.server.CacheListener
        public void onCacheAvailable(File file, String str, int i) {
            Message obtainMessage = obtainMessage();
            obtainMessage.arg1 = i;
            obtainMessage.obj = file;
            sendMessage(obtainMessage);
        }

        @Override // com.danikula.videocache.server.CacheListener
        public void onFileLoadIsWrong(int i, String str) {
            for (CacheListener cacheListener : this.listeners) {
                cacheListener.onFileLoadIsWrong(i, str);
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            for (CacheListener cacheListener : this.listeners) {
                cacheListener.onCacheAvailable((File) message.obj, this.url, message.arg1);
            }
        }
    }
}
