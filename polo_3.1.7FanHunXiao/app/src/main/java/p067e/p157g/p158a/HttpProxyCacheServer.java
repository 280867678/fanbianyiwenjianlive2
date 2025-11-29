package p067e.p157g.p158a;

import android.content.Context;
import android.net.Uri;
import com.danikula.videocache.ProxyCacheException;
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
import p067e.p157g.p158a.p159r.DiskUsage;
import p067e.p157g.p158a.p159r.FileNameGenerator;
import p067e.p157g.p158a.p159r.Md5FileNameGenerator;
import p067e.p157g.p158a.p159r.TotalSizeLruDiskUsage;
import p067e.p157g.p158a.p160s.EmptyHeadersInjector;
import p067e.p157g.p158a.p160s.HeaderInjector;
import p067e.p157g.p158a.p161t.SourceInfoStorage;
import p067e.p157g.p158a.p161t.SourceInfoStorageFactory;

/* renamed from: e.g.a.g */
/* loaded from: classes.dex */
public class HttpProxyCacheServer {

    /* renamed from: a */
    public final Object f13278a;

    /* renamed from: b */
    public final ExecutorService f13279b;

    /* renamed from: c */
    public final Map<String, HttpProxyCacheServerClients> f13280c;

    /* renamed from: d */
    public final ServerSocket f13281d;

    /* renamed from: e */
    public final int f13282e;

    /* renamed from: f */
    public final Thread f13283f;

    /* renamed from: g */
    public final C4335c f13284g;

    /* renamed from: h */
    public final Pinger f13285h;

    /* compiled from: HttpProxyCacheServer.java */
    /* renamed from: e.g.a.g$b */
    /* loaded from: classes.dex */
    public static final class C4337b {

        /* renamed from: a */
        public File f13286a;

        /* renamed from: d */
        public SourceInfoStorage f13289d;

        /* renamed from: c */
        public DiskUsage f13288c = new TotalSizeLruDiskUsage(536870912);

        /* renamed from: b */
        public FileNameGenerator f13287b = new Md5FileNameGenerator();

        /* renamed from: e */
        public HeaderInjector f13290e = new EmptyHeadersInjector();

        public C4337b(Context context) {
            this.f13289d = SourceInfoStorageFactory.m8850a(context);
            this.f13286a = StorageUtils.m8875b(context);
        }

        /* renamed from: a */
        public C4337b m8930a(File file) {
            Preconditions.m8905a(file);
            this.f13286a = file;
            return this;
        }

        /* renamed from: b */
        public final C4335c m8929b() {
            return new C4335c(this.f13286a, this.f13287b, this.f13288c, this.f13289d, this.f13290e);
        }

        /* renamed from: a */
        public C4337b m8931a(HeaderInjector bVar) {
            Preconditions.m8905a(bVar);
            this.f13290e = bVar;
            return this;
        }

        /* renamed from: a */
        public HttpProxyCacheServer m8932a() {
            return new HttpProxyCacheServer(m8929b());
        }
    }

    /* compiled from: HttpProxyCacheServer.java */
    /* renamed from: e.g.a.g$c */
    /* loaded from: classes.dex */
    public final class RunnableC4338c implements Runnable {

        /* renamed from: b */
        public final Socket f13291b;

        public RunnableC4338c(Socket socket) {
            this.f13291b = socket;
        }

        @Override // java.lang.Runnable
        public void run() {
            HttpProxyCacheServer.this.m8936d(this.f13291b);
        }
    }

    /* compiled from: HttpProxyCacheServer.java */
    /* renamed from: e.g.a.g$d */
    /* loaded from: classes.dex */
    public final class RunnableC4339d implements Runnable {

        /* renamed from: b */
        public final CountDownLatch f13293b;

        public RunnableC4339d(CountDownLatch countDownLatch) {
            this.f13293b = countDownLatch;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f13293b.countDown();
            HttpProxyCacheServer.this.m8935e();
        }
    }

    /* renamed from: b */
    public final boolean m8944b() {
        return this.f13285h.m8911a(3, 70);
    }

    /* renamed from: c */
    public void m8941c() {
        HttpProxyCacheDebuger.m8958b("Shutdown proxy server");
        m8938d();
        this.f13284g.f13267d.release();
        this.f13283f.interrupt();
        try {
            if (!this.f13281d.isClosed()) {
                this.f13281d.close();
            }
        } catch (IOException e) {
            m8946a(new ProxyCacheException("Error shutting down proxy server", e));
        }
    }

    /* renamed from: d */
    public String m8937d(String str) {
        return m8947a(str, true);
    }

    /* renamed from: e */
    public boolean m8934e(String str) {
        Preconditions.m8904a(str, "Url can't be null!");
        return m8943b(str).exists();
    }

    public HttpProxyCacheServer(C4335c cVar) {
        this.f13278a = new Object();
        this.f13279b = Executors.newFixedThreadPool(8);
        this.f13280c = new ConcurrentHashMap();
        Preconditions.m8905a(cVar);
        this.f13284g = cVar;
        try {
            this.f13281d = new ServerSocket(0, 8, InetAddress.getByName("127.0.0.1"));
            this.f13282e = this.f13281d.getLocalPort();
            IgnoreHostProxySelector.m8913a("127.0.0.1", this.f13282e);
            CountDownLatch countDownLatch = new CountDownLatch(1);
            this.f13283f = new Thread(new RunnableC4339d(countDownLatch));
            this.f13283f.start();
            countDownLatch.await();
            this.f13285h = new Pinger("127.0.0.1", this.f13282e);
            HttpProxyCacheDebuger.m8958b("Proxy cache server started. Is it alive? " + m8944b());
        } catch (IOException | InterruptedException e) {
            this.f13279b.shutdown();
            throw new IllegalStateException("Error starting local proxy server", e);
        }
    }

    /* renamed from: b */
    public final File m8943b(String str) {
        C4335c cVar = this.f13284g;
        return new File(cVar.f13264a, cVar.f13265b.mo8858a(str));
    }

    /* renamed from: d */
    public final void m8938d() {
        synchronized (this.f13278a) {
            for (HttpProxyCacheServerClients hVar : this.f13280c.values()) {
                hVar.m8922d();
            }
            this.f13280c.clear();
        }
    }

    /* renamed from: a */
    public String m8947a(String str, boolean z) {
        if (!z || !m8934e(str)) {
            return m8944b() ? m8948a(str) : str;
        }
        File b = m8943b(str);
        m8949a(b);
        return Uri.fromFile(b).toString();
    }

    /* renamed from: e */
    public final void m8935e() {
        while (!Thread.currentThread().isInterrupted()) {
            try {
                this.f13279b.submit(new RunnableC4338c(this.f13281d.accept()));
            } catch (IOException e) {
                m8946a(new ProxyCacheException("Error during waiting connection", e));
                return;
            }
        }
    }

    /* renamed from: b */
    public final void m8942b(Socket socket) {
        try {
            if (!socket.isInputShutdown()) {
                socket.shutdownInput();
            }
        } catch (SocketException | IOException unused) {
        }
    }

    /* renamed from: d */
    public final void m8936d(Socket socket) {
        StringBuilder sb;
        Throwable e;
        try {
            try {
                GetRequest a = GetRequest.m8971a(socket.getInputStream());
                String b = ProxyCacheUtils.m8881b(a.f13271a);
                if (this.f13285h.m8909a(b)) {
                    this.f13285h.m8908a(socket);
                } else {
                    m8940c(b).m8926a(a, socket);
                }
                m8933e(socket);
                sb = new StringBuilder();
            } catch (Throwable th) {
                m8933e(socket);
                HttpProxyCacheDebuger.m8958b("Opened connections: " + m8954a());
                throw th;
            }
        } catch (ProxyCacheException e2) {
            e = e2;
            m8946a(new ProxyCacheException("Error processing request", e));
            m8933e(socket);
            sb = new StringBuilder();
        } catch (SocketException unused) {
            m8933e(socket);
            sb = new StringBuilder();
        } catch (IOException e3) {
            e = e3;
            m8946a(new ProxyCacheException("Error processing request", e));
            m8933e(socket);
            sb = new StringBuilder();
        }
        sb.append("Opened connections: ");
        sb.append(m8954a());
        HttpProxyCacheDebuger.m8958b(sb.toString());
    }

    /* renamed from: e */
    public final void m8933e(Socket socket) {
        m8942b(socket);
        m8939c(socket);
        m8945a(socket);
    }

    /* renamed from: a */
    public void m8952a(CacheListener bVar, String str) {
        Preconditions.m8901a(bVar, str);
        synchronized (this.f13278a) {
            try {
                m8940c(str).m8927a(bVar);
            } catch (ProxyCacheException e) {
                HttpProxyCacheDebuger.m8955c("Error registering cache listener", e.getMessage());
            }
        }
    }

    /* renamed from: c */
    public final HttpProxyCacheServerClients m8940c(String str) throws ProxyCacheException {
        HttpProxyCacheServerClients hVar;
        synchronized (this.f13278a) {
            hVar = this.f13280c.get(str);
            if (hVar == null) {
                hVar = new HttpProxyCacheServerClients(str, this.f13284g);
                this.f13280c.put(str, hVar);
            }
        }
        return hVar;
    }

    /* renamed from: a */
    public void m8953a(CacheListener bVar) {
        Preconditions.m8905a(bVar);
        synchronized (this.f13278a) {
            for (HttpProxyCacheServerClients hVar : this.f13280c.values()) {
                hVar.m8924b(bVar);
            }
        }
    }

    /* renamed from: c */
    public final void m8939c(Socket socket) {
        try {
            if (!socket.isOutputShutdown()) {
                socket.shutdownOutput();
            }
        } catch (IOException e) {
            HttpProxyCacheDebuger.m8955c("Failed to close socket on proxy side: {}. It seems client have already closed connection.", e.getMessage());
        }
    }

    /* renamed from: a */
    public final String m8948a(String str) {
        return String.format(Locale.US, "http://%s:%d/%s", "127.0.0.1", Integer.valueOf(this.f13282e), ProxyCacheUtils.m8880c(str));
    }

    /* renamed from: a */
    public final void m8949a(File file) {
        try {
            this.f13284g.f13266c.mo8862a(file);
        } catch (IOException e) {
            HttpProxyCacheDebuger.m8960a("Error touching file " + file, e);
        }
    }

    /* renamed from: a */
    public final int m8954a() {
        int i;
        synchronized (this.f13278a) {
            i = 0;
            for (HttpProxyCacheServerClients hVar : this.f13280c.values()) {
                i += hVar.m8925b();
            }
        }
        return i;
    }

    /* renamed from: a */
    public final void m8945a(Socket socket) {
        try {
            if (!socket.isClosed()) {
                socket.close();
            }
        } catch (IOException unused) {
        }
    }

    /* renamed from: a */
    public final void m8946a(Throwable th) {
        HttpProxyCacheDebuger.m8959a("HttpProxyCacheServer error", th.getMessage());
    }
}
