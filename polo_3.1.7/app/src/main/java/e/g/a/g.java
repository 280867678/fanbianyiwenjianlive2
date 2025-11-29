package e.g.a;

import android.content.Context;
import android.net.Uri;
import com.danikula.videocache.ProxyCacheException;
import e.g.a.r.f;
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

/* compiled from: HttpProxyCacheServer.java */
/* loaded from: classes.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    public final Object f8797a;

    /* renamed from: b  reason: collision with root package name */
    public final ExecutorService f8798b;

    /* renamed from: c  reason: collision with root package name */
    public final Map<String, h> f8799c;

    /* renamed from: d  reason: collision with root package name */
    public final ServerSocket f8800d;

    /* renamed from: e  reason: collision with root package name */
    public final int f8801e;

    /* renamed from: f  reason: collision with root package name */
    public final Thread f8802f;

    /* renamed from: g  reason: collision with root package name */
    public final e.g.a.c f8803g;

    /* renamed from: h  reason: collision with root package name */
    public final k f8804h;

    /* compiled from: HttpProxyCacheServer.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public File f8805a;

        /* renamed from: d  reason: collision with root package name */
        public e.g.a.t.c f8808d;

        /* renamed from: c  reason: collision with root package name */
        public e.g.a.r.a f8807c = new e.g.a.r.g(536870912);

        /* renamed from: b  reason: collision with root package name */
        public e.g.a.r.c f8806b = new f();

        /* renamed from: e  reason: collision with root package name */
        public e.g.a.s.b f8809e = new e.g.a.s.a();

        public b(Context context) {
            this.f8808d = e.g.a.t.d.a(context);
            this.f8805a = q.b(context);
        }

        public b a(File file) {
            l.a(file);
            this.f8805a = file;
            return this;
        }

        public final e.g.a.c b() {
            return new e.g.a.c(this.f8805a, this.f8806b, this.f8807c, this.f8808d, this.f8809e);
        }

        public b a(e.g.a.s.b bVar) {
            l.a(bVar);
            this.f8809e = bVar;
            return this;
        }

        public g a() {
            return new g(b());
        }
    }

    /* compiled from: HttpProxyCacheServer.java */
    /* loaded from: classes.dex */
    public final class c implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final Socket f8810b;

        public c(Socket socket) {
            this.f8810b = socket;
        }

        @Override // java.lang.Runnable
        public void run() {
            g.this.d(this.f8810b);
        }
    }

    /* compiled from: HttpProxyCacheServer.java */
    /* loaded from: classes.dex */
    public final class d implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final CountDownLatch f8812b;

        public d(CountDownLatch countDownLatch) {
            this.f8812b = countDownLatch;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f8812b.countDown();
            g.this.e();
        }
    }

    public final boolean b() {
        return this.f8804h.a(3, 70);
    }

    public void c() {
        f.b("Shutdown proxy server");
        d();
        this.f8803g.f8788d.release();
        this.f8802f.interrupt();
        try {
            if (!this.f8800d.isClosed()) {
                this.f8800d.close();
            }
        } catch (IOException e2) {
            a(new ProxyCacheException("Error shutting down proxy server", e2));
        }
    }

    public String d(String str) {
        return a(str, true);
    }

    public boolean e(String str) {
        l.a(str, "Url can't be null!");
        return b(str).exists();
    }

    public g(e.g.a.c cVar) {
        this.f8797a = new Object();
        this.f8798b = Executors.newFixedThreadPool(8);
        this.f8799c = new ConcurrentHashMap();
        l.a(cVar);
        this.f8803g = cVar;
        try {
            this.f8800d = new ServerSocket(0, 8, InetAddress.getByName("127.0.0.1"));
            this.f8801e = this.f8800d.getLocalPort();
            j.a("127.0.0.1", this.f8801e);
            CountDownLatch countDownLatch = new CountDownLatch(1);
            this.f8802f = new Thread(new d(countDownLatch));
            this.f8802f.start();
            countDownLatch.await();
            this.f8804h = new k("127.0.0.1", this.f8801e);
            f.b("Proxy cache server started. Is it alive? " + b());
        } catch (IOException | InterruptedException e2) {
            this.f8798b.shutdown();
            throw new IllegalStateException("Error starting local proxy server", e2);
        }
    }

    public final File b(String str) {
        e.g.a.c cVar = this.f8803g;
        return new File(cVar.f8785a, cVar.f8786b.a(str));
    }

    public final void d() {
        synchronized (this.f8797a) {
            for (h hVar : this.f8799c.values()) {
                hVar.d();
            }
            this.f8799c.clear();
        }
    }

    public String a(String str, boolean z) {
        if (!z || !e(str)) {
            return b() ? a(str) : str;
        }
        File b2 = b(str);
        a(b2);
        return Uri.fromFile(b2).toString();
    }

    public final void e() {
        while (!Thread.currentThread().isInterrupted()) {
            try {
                this.f8798b.submit(new c(this.f8800d.accept()));
            } catch (IOException e2) {
                a(new ProxyCacheException("Error during waiting connection", e2));
                return;
            }
        }
    }

    public final void b(Socket socket) {
        try {
            if (!socket.isInputShutdown()) {
                socket.shutdownInput();
            }
        } catch (SocketException | IOException unused) {
        }
    }

    public final void d(Socket socket) {
        StringBuilder sb;
        Throwable e2;
        try {
            try {
                e.g.a.d a2 = e.g.a.d.a(socket.getInputStream());
                String b2 = n.b(a2.f8792a);
                if (this.f8804h.a(b2)) {
                    this.f8804h.a(socket);
                } else {
                    c(b2).a(a2, socket);
                }
                e(socket);
                sb = new StringBuilder();
            } catch (Throwable th) {
                e(socket);
                f.b("Opened connections: " + a());
                throw th;
            }
        } catch (ProxyCacheException e3) {
            e2 = e3;
            a(new ProxyCacheException("Error processing request", e2));
            e(socket);
            sb = new StringBuilder();
        } catch (SocketException unused) {
            e(socket);
            sb = new StringBuilder();
        } catch (IOException e4) {
            e2 = e4;
            a(new ProxyCacheException("Error processing request", e2));
            e(socket);
            sb = new StringBuilder();
        }
        sb.append("Opened connections: ");
        sb.append(a());
        f.b(sb.toString());
    }

    public final void e(Socket socket) {
        b(socket);
        c(socket);
        a(socket);
    }

    public void a(e.g.a.b bVar, String str) {
        l.a(bVar, str);
        synchronized (this.f8797a) {
            try {
                c(str).a(bVar);
            } catch (ProxyCacheException e2) {
                f.c("Error registering cache listener", e2.getMessage());
            }
        }
    }

    public final h c(String str) throws ProxyCacheException {
        h hVar;
        synchronized (this.f8797a) {
            hVar = this.f8799c.get(str);
            if (hVar == null) {
                hVar = new h(str, this.f8803g);
                this.f8799c.put(str, hVar);
            }
        }
        return hVar;
    }

    public void a(e.g.a.b bVar) {
        l.a(bVar);
        synchronized (this.f8797a) {
            for (h hVar : this.f8799c.values()) {
                hVar.b(bVar);
            }
        }
    }

    public final void c(Socket socket) {
        try {
            if (!socket.isOutputShutdown()) {
                socket.shutdownOutput();
            }
        } catch (IOException e2) {
            f.c("Failed to close socket on proxy side: {}. It seems client have already closed connection.", e2.getMessage());
        }
    }

    public final String a(String str) {
        return String.format(Locale.US, "http://%s:%d/%s", "127.0.0.1", Integer.valueOf(this.f8801e), n.c(str));
    }

    public final void a(File file) {
        try {
            this.f8803g.f8787c.a(file);
        } catch (IOException e2) {
            f.a("Error touching file " + file, e2);
        }
    }

    public final int a() {
        int i2;
        synchronized (this.f8797a) {
            i2 = 0;
            for (h hVar : this.f8799c.values()) {
                i2 += hVar.b();
            }
        }
        return i2;
    }

    public final void a(Socket socket) {
        try {
            if (!socket.isClosed()) {
                socket.close();
            }
        } catch (IOException unused) {
        }
    }

    public final void a(Throwable th) {
        f.a("HttpProxyCacheServer error", th.getMessage());
    }
}
