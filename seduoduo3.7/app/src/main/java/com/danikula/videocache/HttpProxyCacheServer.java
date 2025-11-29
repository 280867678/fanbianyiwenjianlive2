package com.danikula.videocache;

import android.content.Context;
import android.net.Uri;
import com.danikula.videocache.file.DiskUsage;
import com.danikula.videocache.file.FileNameGenerator;
import com.danikula.videocache.file.Md5FileNameGenerator;
import com.danikula.videocache.file.TotalCountLruDiskUsage;
import com.danikula.videocache.file.TotalSizeLruDiskUsage;
import com.danikula.videocache.headers.EmptyHeadersInjector;
import com.danikula.videocache.headers.HeaderInjector;
import com.danikula.videocache.sourcestorage.SourceInfoStorage;
import com.danikula.videocache.sourcestorage.SourceInfoStorageFactory;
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
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.TrustManager;

/* loaded from: classes.dex */
public class HttpProxyCacheServer {

    /* renamed from: a */
    public final Object f12557a;

    /* renamed from: b */
    public final ExecutorService f12558b;

    /* renamed from: c */
    public final Map<String, HttpProxyCacheServerClients> f12559c;

    /* renamed from: d */
    public final ServerSocket f12560d;

    /* renamed from: e */
    public final int f12561e;

    /* renamed from: f */
    public final Thread f12562f;

    /* renamed from: g */
    public final Config f12563g;

    /* renamed from: h */
    public final Pinger f12564h;

    /* loaded from: classes.dex */
    public static final class Builder {

        /* renamed from: a */
        public File f12565a;

        /* renamed from: d */
        public final SourceInfoStorage f12568d;

        /* renamed from: f */
        public HostnameVerifier f12570f;

        /* renamed from: g */
        public TrustManager[] f12571g;

        /* renamed from: c */
        public DiskUsage f12567c = new TotalSizeLruDiskUsage(536870912);

        /* renamed from: b */
        public FileNameGenerator f12566b = new Md5FileNameGenerator();

        /* renamed from: e */
        public HeaderInjector f12569e = new EmptyHeadersInjector();

        public Builder(Context context) {
            this.f12568d = SourceInfoStorageFactory.m31658a(context);
            this.f12565a = StorageUtils.m31684b(context);
        }

        /* renamed from: a */
        public Builder m31741a(File file) {
            Preconditions.m31714a(file);
            this.f12565a = file;
            return this;
        }

        /* renamed from: b */
        public final Config m31738b() {
            return new Config(this.f12565a, this.f12566b, this.f12567c, this.f12568d, this.f12569e, this.f12570f, this.f12571g);
        }

        /* renamed from: a */
        public Builder m31743a(FileNameGenerator fileNameGenerator) {
            Preconditions.m31714a(fileNameGenerator);
            this.f12566b = fileNameGenerator;
            return this;
        }

        /* renamed from: a */
        public Builder m31744a(long j) {
            this.f12567c = new TotalSizeLruDiskUsage(j);
            return this;
        }

        /* renamed from: a */
        public Builder m31745a(int i) {
            this.f12567c = new TotalCountLruDiskUsage(i);
            return this;
        }

        /* renamed from: a */
        public Builder m31742a(HeaderInjector headerInjector) {
            Preconditions.m31714a(headerInjector);
            this.f12569e = headerInjector;
            return this;
        }

        /* renamed from: a */
        public Builder m31740a(HostnameVerifier hostnameVerifier) {
            this.f12570f = hostnameVerifier;
            return this;
        }

        /* renamed from: a */
        public Builder m31739a(TrustManager[] trustManagerArr) {
            this.f12571g = trustManagerArr;
            return this;
        }

        /* renamed from: a */
        public HttpProxyCacheServer m31746a() {
            return new HttpProxyCacheServer(m31738b());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class SocketProcessorRunnable implements Runnable {

        /* renamed from: a */
        public final Socket f12572a;

        public SocketProcessorRunnable(Socket socket) {
            this.f12572a = socket;
        }

        @Override // java.lang.Runnable
        public void run() {
            HttpProxyCacheServer.this.m31750d(this.f12572a);
        }
    }

    /* loaded from: classes.dex */
    private final class WaitRequestsRunnable implements Runnable {

        /* renamed from: a */
        public final CountDownLatch f12573a;

        public WaitRequestsRunnable(CountDownLatch countDownLatch) {
            this.f12573a = countDownLatch;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f12573a.countDown();
            HttpProxyCacheServer.this.m31749e();
        }
    }

    /* renamed from: b */
    public final boolean m31758b() {
        return this.f12564h.m31720a(3, 70);
    }

    /* renamed from: c */
    public void m31755c() {
        HttpProxyCacheDebuger.m31772b("Shutdown proxy server");
        m31752d();
        this.f12563g.f12544d.release();
        this.f12562f.interrupt();
        try {
            if (!this.f12560d.isClosed()) {
                this.f12560d.close();
            }
        } catch (IOException e) {
            m31760a(new ProxyCacheException("Error shutting down proxy server", e));
        }
    }

    /* renamed from: d */
    public String m31751d(String str) {
        return m31761a(str, true);
    }

    /* renamed from: e */
    public boolean m31748e(String str) {
        Preconditions.m31713a(str, "Url can't be null!");
        return m31757b(str).exists();
    }

    public HttpProxyCacheServer(Config config) {
        this.f12557a = new Object();
        this.f12558b = Executors.newFixedThreadPool(8);
        this.f12559c = new ConcurrentHashMap();
        Preconditions.m31714a(config);
        this.f12563g = config;
        try {
            this.f12560d = new ServerSocket(0, 8, InetAddress.getByName("127.0.0.1"));
            this.f12561e = this.f12560d.getLocalPort();
            IgnoreHostProxySelector.m31722a("127.0.0.1", this.f12561e);
            CountDownLatch countDownLatch = new CountDownLatch(1);
            this.f12562f = new Thread(new WaitRequestsRunnable(countDownLatch));
            this.f12562f.start();
            countDownLatch.await();
            this.f12564h = new Pinger("127.0.0.1", this.f12561e);
            HttpProxyCacheDebuger.m31772b("Proxy cache server started. Is it alive? " + m31758b());
        } catch (IOException | InterruptedException e) {
            this.f12558b.shutdown();
            throw new IllegalStateException("Error starting local proxy server", e);
        }
    }

    /* renamed from: b */
    public final File m31757b(String str) {
        Config config = this.f12563g;
        return new File(config.f12541a, config.f12542b.mo31667a(str));
    }

    /* renamed from: d */
    public final void m31752d() {
        synchronized (this.f12557a) {
            for (HttpProxyCacheServerClients httpProxyCacheServerClients : this.f12559c.values()) {
                httpProxyCacheServerClients.m31731d();
            }
            this.f12559c.clear();
        }
    }

    /* renamed from: a */
    public String m31761a(String str, boolean z) {
        if (!z || !m31748e(str)) {
            return m31758b() ? m31762a(str) : str;
        }
        File b = m31757b(str);
        m31763a(b);
        return Uri.fromFile(b).toString();
    }

    /* renamed from: e */
    public final void m31749e() {
        while (!Thread.currentThread().isInterrupted()) {
            try {
                this.f12558b.submit(new SocketProcessorRunnable(this.f12560d.accept()));
            } catch (IOException e) {
                m31760a(new ProxyCacheException("Error during waiting connection", e));
                return;
            }
        }
    }

    /* renamed from: b */
    public final void m31756b(Socket socket) {
        try {
            if (!socket.isInputShutdown()) {
                socket.shutdownInput();
            }
        } catch (SocketException | IOException unused) {
        }
    }

    /* renamed from: d */
    public final void m31750d(Socket socket) {
        StringBuilder sb;
        Throwable e;
        try {
            try {
                GetRequest a = GetRequest.m31785a(socket.getInputStream());
                String b = ProxyCacheUtils.m31690b(a.f12550c);
                if (this.f12564h.m31718a(b)) {
                    this.f12564h.m31717a(socket);
                } else {
                    m31754c(b).m31735a(a, socket);
                }
                m31747e(socket);
                sb = new StringBuilder();
            } catch (Throwable th) {
                m31747e(socket);
                HttpProxyCacheDebuger.m31772b("Opened connections: " + m31768a());
                throw th;
            }
        } catch (ProxyCacheException e2) {
            e = e2;
            m31760a(new ProxyCacheException("Error processing request", e));
            m31747e(socket);
            sb = new StringBuilder();
        } catch (SocketException unused) {
            m31747e(socket);
            sb = new StringBuilder();
        } catch (IOException e3) {
            e = e3;
            m31760a(new ProxyCacheException("Error processing request", e));
            m31747e(socket);
            sb = new StringBuilder();
        }
        sb.append("Opened connections: ");
        sb.append(m31768a());
        HttpProxyCacheDebuger.m31772b(sb.toString());
    }

    /* renamed from: e */
    public final void m31747e(Socket socket) {
        m31756b(socket);
        m31753c(socket);
        m31759a(socket);
    }

    /* renamed from: a */
    public void m31766a(CacheListener cacheListener, String str) {
        Preconditions.m31710a(cacheListener, str);
        synchronized (this.f12557a) {
            try {
                m31754c(str).m31736a(cacheListener);
            } catch (ProxyCacheException e) {
                HttpProxyCacheDebuger.m31769c("Error registering cache listener", e.getMessage());
            }
        }
    }

    /* renamed from: c */
    public final HttpProxyCacheServerClients m31754c(String str) throws ProxyCacheException {
        HttpProxyCacheServerClients httpProxyCacheServerClients;
        synchronized (this.f12557a) {
            httpProxyCacheServerClients = this.f12559c.get(str);
            if (httpProxyCacheServerClients == null) {
                httpProxyCacheServerClients = new HttpProxyCacheServerClients(str, this.f12563g);
                this.f12559c.put(str, httpProxyCacheServerClients);
            }
        }
        return httpProxyCacheServerClients;
    }

    /* renamed from: a */
    public void m31767a(CacheListener cacheListener) {
        Preconditions.m31714a(cacheListener);
        synchronized (this.f12557a) {
            for (HttpProxyCacheServerClients httpProxyCacheServerClients : this.f12559c.values()) {
                httpProxyCacheServerClients.m31733b(cacheListener);
            }
        }
    }

    /* renamed from: c */
    public final void m31753c(Socket socket) {
        try {
            if (!socket.isOutputShutdown()) {
                socket.shutdownOutput();
            }
        } catch (IOException e) {
            HttpProxyCacheDebuger.m31769c("Failed to close socket on proxy side: {}. It seems client have already closed connection.", e.getMessage());
        }
    }

    /* renamed from: a */
    public final String m31762a(String str) {
        return String.format(Locale.US, "http://%s:%d/%s", "127.0.0.1", Integer.valueOf(this.f12561e), ProxyCacheUtils.m31689c(str));
    }

    /* renamed from: a */
    public final void m31763a(File file) {
        try {
            this.f12563g.f12543c.mo31664a(file);
        } catch (IOException e) {
            HttpProxyCacheDebuger.m31774a("Error touching file " + file, e);
        }
    }

    /* renamed from: a */
    public final int m31768a() {
        int i;
        synchronized (this.f12557a) {
            i = 0;
            for (HttpProxyCacheServerClients httpProxyCacheServerClients : this.f12559c.values()) {
                i += httpProxyCacheServerClients.m31734b();
            }
        }
        return i;
    }

    /* renamed from: a */
    public final void m31759a(Socket socket) {
        try {
            if (!socket.isClosed()) {
                socket.close();
            }
        } catch (IOException unused) {
        }
    }

    /* renamed from: a */
    public final void m31760a(Throwable th) {
        HttpProxyCacheDebuger.m31773a("HttpProxyCacheServer error", th.getMessage());
    }
}
