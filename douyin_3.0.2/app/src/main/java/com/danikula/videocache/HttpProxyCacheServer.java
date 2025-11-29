package com.danikula.videocache;

import android.content.Context;
import android.net.Uri;
import com.danikula.videocache.p152a.DiskUsage;
import com.danikula.videocache.p152a.FileNameGenerator;
import com.danikula.videocache.p152a.Md5FileNameGenerator;
import com.danikula.videocache.p152a.TotalCountLruDiskUsage;
import com.danikula.videocache.p152a.TotalSizeLruDiskUsage;
import com.danikula.videocache.p153b.EmptyHeadersInjector;
import com.danikula.videocache.p153b.HeaderInjector;
import com.danikula.videocache.p154c.SourceInfoStorage;
import com.danikula.videocache.p154c.SourceInfoStorageFactory;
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

/* renamed from: com.danikula.videocache.i */
/* loaded from: classes.dex */
public class HttpProxyCacheServer {

    /* renamed from: a */
    private static final String f12757a = "127.0.0.1";

    /* renamed from: b */
    private final Object f12758b;

    /* renamed from: c */
    private final ExecutorService f12759c;

    /* renamed from: d */
    private final Map<String, HttpProxyCacheServerClients> f12760d;

    /* renamed from: e */
    private final ServerSocket f12761e;

    /* renamed from: f */
    private final int f12762f;

    /* renamed from: g */
    private final Thread f12763g;

    /* renamed from: h */
    private final Config f12764h;

    /* renamed from: i */
    private final Pinger f12765i;

    public HttpProxyCacheServer(Context context) {
        this(new C2026a(context).m23987b());
    }

    private HttpProxyCacheServer(Config eVar) {
        this.f12758b = new Object();
        this.f12759c = Executors.newFixedThreadPool(8);
        this.f12760d = new ConcurrentHashMap();
        this.f12764h = (Config) C2032n.m23962a(eVar);
        try {
            this.f12761e = new ServerSocket(0, 8, InetAddress.getByName(f12757a));
            this.f12762f = this.f12761e.getLocalPort();
            IgnoreHostProxySelector.m23971a(f12757a, this.f12762f);
            CountDownLatch countDownLatch = new CountDownLatch(1);
            this.f12763g = new Thread(new RunnableC2028c(countDownLatch));
            this.f12763g.start();
            countDownLatch.await();
            this.f12765i = new Pinger(f12757a, this.f12762f);
            HttpProxyCacheDebuger.m24027a("Proxy cache server started. Is it alive? " + m24008b());
        } catch (IOException | InterruptedException e) {
            this.f12759c.shutdown();
            throw new IllegalStateException("Error starting local proxy server", e);
        }
    }

    /* renamed from: a */
    public String m24012a(String str) {
        return m24011a(str, true);
    }

    /* renamed from: a */
    public String m24011a(String str, boolean z) {
        if (!z || !m24006b(str)) {
            return m24008b() ? m24003c(str) : str;
        }
        File d = m24000d(str);
        m24013a(d);
        return Uri.fromFile(d).toString();
    }

    /* renamed from: a */
    public void m24016a(CacheListener dVar, String str) {
        C2032n.m23958a(dVar, str);
        synchronized (this.f12758b) {
            try {
                m23997e(str).m23985a(dVar);
            } catch (ProxyCacheException e) {
                HttpProxyCacheDebuger.m24022b("Error registering cache listener", e.getMessage());
            }
        }
    }

    /* renamed from: b */
    public void m24007b(CacheListener dVar, String str) {
        C2032n.m23958a(dVar, str);
        synchronized (this.f12758b) {
            try {
                m23997e(str).m23982b(dVar);
            } catch (ProxyCacheException e) {
                HttpProxyCacheDebuger.m24022b("Error registering cache listener", e.getMessage());
            }
        }
    }

    /* renamed from: a */
    public void m24017a(CacheListener dVar) {
        C2032n.m23962a(dVar);
        synchronized (this.f12758b) {
            for (HttpProxyCacheServerClients jVar : this.f12760d.values()) {
                jVar.m23982b(dVar);
            }
        }
    }

    /* renamed from: b */
    public boolean m24006b(String str) {
        C2032n.m23961a(str, "Url can't be null!");
        return m24000d(str).exists();
    }

    /* renamed from: a */
    public void m24018a() {
        HttpProxyCacheDebuger.m24027a("Shutdown proxy server");
        m24004c();
        this.f12764h.f12744d.mo24045a();
        this.f12763g.interrupt();
        try {
            if (!this.f12761e.isClosed()) {
                this.f12761e.close();
            }
        } catch (IOException e) {
            m24010a(new ProxyCacheException("Error shutting down proxy server", e));
        }
    }

    /* renamed from: b */
    private boolean m24008b() {
        return this.f12765i.m23969a(3, 70);
    }

    /* renamed from: c */
    private String m24003c(String str) {
        return String.format(Locale.US, "http://%s:%d/%s", f12757a, Integer.valueOf(this.f12762f), ProxyCacheUtils.m23937b(str));
    }

    /* renamed from: d */
    private File m24000d(String str) {
        return new File(this.f12764h.f12741a, this.f12764h.f12742b.mo24057a(str));
    }

    /* renamed from: a */
    private void m24013a(File file) {
        try {
            this.f12764h.f12743c.mo24054a(file);
        } catch (IOException e) {
            HttpProxyCacheDebuger.m24026a("Error touching file " + file, e);
        }
    }

    /* renamed from: c */
    private void m24004c() {
        synchronized (this.f12758b) {
            for (HttpProxyCacheServerClients jVar : this.f12760d.values()) {
                jVar.m23986a();
            }
            this.f12760d.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m24001d() {
        while (!Thread.currentThread().isInterrupted()) {
            try {
                this.f12759c.submit(new RunnableC2027b(this.f12761e.accept()));
            } catch (IOException e) {
                m24010a(new ProxyCacheException("Error during waiting connection", e));
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m24009a(Socket socket) {
        StringBuilder sb;
        Throwable e;
        try {
            try {
                GetRequest a = GetRequest.m24039a(socket.getInputStream());
                String c = ProxyCacheUtils.m23936c(a.f12748a);
                if (this.f12765i.m23967a(c)) {
                    this.f12765i.m23966a(socket);
                } else {
                    m23997e(c).m23984a(a, socket);
                }
                m24005b(socket);
                sb = new StringBuilder();
            } catch (Throwable th) {
                m24005b(socket);
                HttpProxyCacheDebuger.m24027a("Opened connections: " + m23998e());
                throw th;
            }
        } catch (ProxyCacheException e2) {
            e = e2;
            m24010a(new ProxyCacheException("Error processing request", e));
            m24005b(socket);
            sb = new StringBuilder();
        } catch (SocketException unused) {
            m24005b(socket);
            sb = new StringBuilder();
        } catch (IOException e3) {
            e = e3;
            m24010a(new ProxyCacheException("Error processing request", e));
            m24005b(socket);
            sb = new StringBuilder();
        }
        sb.append("Opened connections: ");
        sb.append(m23998e());
        HttpProxyCacheDebuger.m24027a(sb.toString());
    }

    /* renamed from: e */
    private HttpProxyCacheServerClients m23997e(String str) throws ProxyCacheException {
        HttpProxyCacheServerClients jVar;
        synchronized (this.f12758b) {
            jVar = this.f12760d.get(str);
            if (jVar == null) {
                jVar = new HttpProxyCacheServerClients(str, this.f12764h);
                this.f12760d.put(str, jVar);
            }
        }
        return jVar;
    }

    /* renamed from: e */
    private int m23998e() {
        int i;
        synchronized (this.f12758b) {
            i = 0;
            for (HttpProxyCacheServerClients jVar : this.f12760d.values()) {
                i += jVar.m23983b();
            }
        }
        return i;
    }

    /* renamed from: b */
    private void m24005b(Socket socket) {
        m24002c(socket);
        m23999d(socket);
        m23996e(socket);
    }

    /* renamed from: c */
    private void m24002c(Socket socket) {
        try {
            if (!socket.isInputShutdown()) {
                socket.shutdownInput();
            }
        } catch (SocketException | IOException unused) {
        }
    }

    /* renamed from: d */
    private void m23999d(Socket socket) {
        try {
            if (!socket.isOutputShutdown()) {
                socket.shutdownOutput();
            }
        } catch (IOException e) {
            HttpProxyCacheDebuger.m24022b("Failed to close socket on proxy side: {}. It seems client have already closed connection.", e.getMessage());
        }
    }

    /* renamed from: e */
    private void m23996e(Socket socket) {
        try {
            if (!socket.isClosed()) {
                socket.close();
            }
        } catch (IOException unused) {
        }
    }

    /* renamed from: a */
    private void m24010a(Throwable th) {
        HttpProxyCacheDebuger.m24019c("HttpProxyCacheServer error", th.getMessage());
    }

    /* compiled from: HttpProxyCacheServer.java */
    /* renamed from: com.danikula.videocache.i$c */
    /* loaded from: classes.dex */
    private final class RunnableC2028c implements Runnable {

        /* renamed from: b */
        private final CountDownLatch f12775b;

        public RunnableC2028c(CountDownLatch countDownLatch) {
            this.f12775b = countDownLatch;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f12775b.countDown();
            HttpProxyCacheServer.this.m24001d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: HttpProxyCacheServer.java */
    /* renamed from: com.danikula.videocache.i$b */
    /* loaded from: classes.dex */
    public final class RunnableC2027b implements Runnable {

        /* renamed from: b */
        private final Socket f12773b;

        public RunnableC2027b(Socket socket) {
            this.f12773b = socket;
        }

        @Override // java.lang.Runnable
        public void run() {
            HttpProxyCacheServer.this.m24009a(this.f12773b);
        }
    }

    /* compiled from: HttpProxyCacheServer.java */
    /* renamed from: com.danikula.videocache.i$a */
    /* loaded from: classes.dex */
    public static final class C2026a {

        /* renamed from: a */
        private static final long f12766a = 536870912;

        /* renamed from: b */
        private File f12767b;

        /* renamed from: e */
        private SourceInfoStorage f12770e;

        /* renamed from: d */
        private DiskUsage f12769d = new TotalSizeLruDiskUsage(536870912);

        /* renamed from: c */
        private FileNameGenerator f12768c = new Md5FileNameGenerator();

        /* renamed from: f */
        private HeaderInjector f12771f = new EmptyHeadersInjector();

        public C2026a(Context context) {
            this.f12770e = SourceInfoStorageFactory.m24041a(context);
            this.f12767b = StorageUtils.m23930a(context);
        }

        /* renamed from: a */
        public C2026a m23988a(File file) {
            this.f12767b = (File) C2032n.m23962a(file);
            return this;
        }

        /* renamed from: a */
        public C2026a m23991a(FileNameGenerator cVar) {
            this.f12768c = (FileNameGenerator) C2032n.m23962a(cVar);
            return this;
        }

        /* renamed from: a */
        public C2026a m23993a(long j) {
            this.f12769d = new TotalSizeLruDiskUsage(j);
            return this;
        }

        /* renamed from: a */
        public C2026a m23994a(int i) {
            this.f12769d = new TotalCountLruDiskUsage(i);
            return this;
        }

        /* renamed from: a */
        public C2026a m23992a(DiskUsage aVar) {
            this.f12769d = (DiskUsage) C2032n.m23962a(aVar);
            return this;
        }

        /* renamed from: a */
        public C2026a m23990a(HeaderInjector bVar) {
            this.f12771f = (HeaderInjector) C2032n.m23962a(bVar);
            return this;
        }

        /* renamed from: a */
        public HttpProxyCacheServer m23995a() {
            return new HttpProxyCacheServer(m23987b());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public Config m23987b() {
            return new Config(this.f12767b, this.f12768c, this.f12769d, this.f12770e, this.f12771f);
        }
    }
}
