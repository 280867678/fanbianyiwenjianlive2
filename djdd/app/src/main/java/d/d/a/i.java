package d.d.a;

import android.content.Context;
import android.net.Uri;
import d.d.a.w.f;
import d.d.a.w.g;
import d.d.a.w.h;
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
public class i {

    /* renamed from: i  reason: collision with root package name */
    private static final i.c.c f7676i = i.c.d.a("HttpProxyCacheServer");

    /* renamed from: j  reason: collision with root package name */
    private static final String f7677j = "127.0.0.1";

    /* renamed from: a  reason: collision with root package name */
    private final Object f7678a;

    /* renamed from: b  reason: collision with root package name */
    private final ExecutorService f7679b;

    /* renamed from: c  reason: collision with root package name */
    private final Map<String, j> f7680c;

    /* renamed from: d  reason: collision with root package name */
    private final ServerSocket f7681d;

    /* renamed from: e  reason: collision with root package name */
    private final int f7682e;

    /* renamed from: f  reason: collision with root package name */
    private final Thread f7683f;

    /* renamed from: g  reason: collision with root package name */
    private final f f7684g;

    /* renamed from: h  reason: collision with root package name */
    private final n f7685h;

    /* compiled from: HttpProxyCacheServer.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: f  reason: collision with root package name */
        private static final long f7686f = 536870912;

        /* renamed from: a  reason: collision with root package name */
        private File f7687a;

        /* renamed from: d  reason: collision with root package name */
        private d.d.a.y.c f7690d;

        /* renamed from: c  reason: collision with root package name */
        private d.d.a.w.a f7689c = new h(f7686f);

        /* renamed from: b  reason: collision with root package name */
        private d.d.a.w.c f7688b = new f();

        /* renamed from: e  reason: collision with root package name */
        private d.d.a.x.b f7691e = new d.d.a.x.a();

        public b(Context context) {
            this.f7690d = d.d.a.y.d.a(context);
            this.f7687a = v.b(context);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public f b() {
            return new f(this.f7687a, this.f7688b, this.f7689c, this.f7690d, this.f7691e);
        }

        public b a(File file) {
            this.f7687a = (File) o.a(file);
            return this;
        }

        public b a(d.d.a.w.c cVar) {
            this.f7688b = (d.d.a.w.c) o.a(cVar);
            return this;
        }

        public b a(long j2) {
            this.f7689c = new h(j2);
            return this;
        }

        public b a(int i2) {
            this.f7689c = new g(i2);
            return this;
        }

        public b a(d.d.a.w.a aVar) {
            this.f7689c = (d.d.a.w.a) o.a(aVar);
            return this;
        }

        public b a(d.d.a.x.b bVar) {
            this.f7691e = (d.d.a.x.b) o.a(bVar);
            return this;
        }

        public i a() {
            return new i(b());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: HttpProxyCacheServer.java */
    /* loaded from: classes.dex */
    public final class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final Socket f7692a;

        public c(Socket socket) {
            this.f7692a = socket;
        }

        @Override // java.lang.Runnable
        public void run() {
            i.this.d(this.f7692a);
        }
    }

    /* compiled from: HttpProxyCacheServer.java */
    /* loaded from: classes.dex */
    private final class d implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final CountDownLatch f7694a;

        public d(CountDownLatch countDownLatch) {
            this.f7694a = countDownLatch;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f7694a.countDown();
            i.this.e();
        }
    }

    private boolean c() {
        return this.f7685h.a(3, 70);
    }

    private File d(String str) {
        f fVar = this.f7684g;
        return new File(fVar.f7665a, fVar.f7666b.a(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        while (!Thread.currentThread().isInterrupted()) {
            try {
                Socket accept = this.f7681d.accept();
                i.c.c cVar = f7676i;
                cVar.b("Accept new socket " + accept);
                this.f7679b.submit(new c(accept));
            } catch (IOException e2) {
                a(new q("Error during waiting connection", e2));
                return;
            }
        }
    }

    public void b(e eVar, String str) {
        o.a(eVar, str);
        synchronized (this.f7678a) {
            try {
                e(str).b(eVar);
            } catch (q e2) {
                f7676i.c("Error registering cache listener", (Throwable) e2);
            }
        }
    }

    public i(Context context) {
        this(new b(context).b());
    }

    private String c(String str) {
        return String.format(Locale.US, "http://%s:%d/%s", "127.0.0.1", Integer.valueOf(this.f7682e), r.c(str));
    }

    private i(f fVar) {
        this.f7678a = new Object();
        this.f7679b = Executors.newFixedThreadPool(8);
        this.f7680c = new ConcurrentHashMap();
        this.f7684g = (f) o.a(fVar);
        try {
            this.f7681d = new ServerSocket(0, 8, InetAddress.getByName("127.0.0.1"));
            this.f7682e = this.f7681d.getLocalPort();
            l.a("127.0.0.1", this.f7682e);
            CountDownLatch countDownLatch = new CountDownLatch(1);
            this.f7683f = new Thread(new d(countDownLatch));
            this.f7683f.start();
            countDownLatch.await();
            this.f7685h = new n("127.0.0.1", this.f7682e);
            i.c.c cVar = f7676i;
            cVar.c("Proxy cache server started. Is it alive? " + c());
        } catch (IOException | InterruptedException e2) {
            this.f7679b.shutdown();
            throw new IllegalStateException("Error starting local proxy server", e2);
        }
    }

    private void c(Socket socket) {
        try {
            if (!socket.isOutputShutdown()) {
                socket.shutdownOutput();
            }
        } catch (IOException e2) {
            f7676i.b("Failed to close socket on proxy side: {}. It seems client have already closed connection.", e2.getMessage());
        }
    }

    public String a(String str) {
        return a(str, true);
    }

    private void d() {
        synchronized (this.f7678a) {
            for (j jVar : this.f7680c.values()) {
                jVar.b();
            }
            this.f7680c.clear();
        }
    }

    public String a(String str, boolean z) {
        if (!z || !b(str)) {
            return c() ? c(str) : str;
        }
        File d2 = d(str);
        a(d2);
        return Uri.fromFile(d2).toString();
    }

    private j e(String str) throws q {
        j jVar;
        synchronized (this.f7678a) {
            jVar = this.f7680c.get(str);
            if (jVar == null) {
                jVar = new j(str, this.f7684g);
                this.f7680c.put(str, jVar);
            }
        }
        return jVar;
    }

    public boolean b(String str) {
        o.a(str, "Url can't be null!");
        return d(str).exists();
    }

    private int b() {
        int i2;
        synchronized (this.f7678a) {
            i2 = 0;
            for (j jVar : this.f7680c.values()) {
                i2 += jVar.a();
            }
        }
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(Socket socket) {
        i.c.c cVar;
        StringBuilder sb;
        Throwable e2;
        try {
            try {
                g a2 = g.a(socket.getInputStream());
                i.c.c cVar2 = f7676i;
                cVar2.b("Request to cache proxy:" + a2);
                String b2 = r.b(a2.f7672a);
                if (this.f7685h.a(b2)) {
                    this.f7685h.a(socket);
                } else {
                    e(b2).a(a2, socket);
                }
                e(socket);
                cVar = f7676i;
                sb = new StringBuilder();
            } catch (q e3) {
                e2 = e3;
                a(new q("Error processing request", e2));
                e(socket);
                cVar = f7676i;
                sb = new StringBuilder();
            } catch (SocketException unused) {
                f7676i.b("Closing socket… Socket is closed by client.");
                e(socket);
                cVar = f7676i;
                sb = new StringBuilder();
            } catch (IOException e4) {
                e2 = e4;
                a(new q("Error processing request", e2));
                e(socket);
                cVar = f7676i;
                sb = new StringBuilder();
            }
            sb.append("Opened connections: ");
            sb.append(b());
            cVar.b(sb.toString());
        } catch (Throwable th) {
            e(socket);
            i.c.c cVar3 = f7676i;
            cVar3.b("Opened connections: " + b());
            throw th;
        }
    }

    public void a(e eVar, String str) {
        o.a(eVar, str);
        synchronized (this.f7678a) {
            try {
                e(str).a(eVar);
            } catch (q e2) {
                f7676i.c("Error registering cache listener", (Throwable) e2);
            }
        }
    }

    private void e(Socket socket) {
        b(socket);
        c(socket);
        a(socket);
    }

    private void b(Socket socket) {
        try {
            if (!socket.isInputShutdown()) {
                socket.shutdownInput();
            }
        } catch (SocketException unused) {
            f7676i.b("Releasing input stream… Socket is closed by client.");
        } catch (IOException e2) {
            a(new q("Error closing socket input stream", e2));
        }
    }

    public void a(e eVar) {
        o.a(eVar);
        synchronized (this.f7678a) {
            for (j jVar : this.f7680c.values()) {
                jVar.b(eVar);
            }
        }
    }

    public void a() {
        f7676i.c("Shutdown proxy server");
        d();
        this.f7684g.f7668d.a();
        this.f7683f.interrupt();
        try {
            if (!this.f7681d.isClosed()) {
                this.f7681d.close();
            }
        } catch (IOException e2) {
            a(new q("Error shutting down proxy server", e2));
        }
    }

    private void a(File file) {
        try {
            this.f7684g.f7667c.a(file);
        } catch (IOException e2) {
            i.c.c cVar = f7676i;
            cVar.a("Error touching file " + file, (Throwable) e2);
        }
    }

    private void a(Socket socket) {
        try {
            if (!socket.isClosed()) {
                socket.close();
            }
        } catch (IOException e2) {
            a(new q("Error closing socket", e2));
        }
    }

    private void a(Throwable th) {
        f7676i.a("HttpProxyCacheServer error", th);
    }
}
