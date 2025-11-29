package com.danikula.videocache;

import android.content.Context;
import android.net.Uri;
import com.danikula.videocache.t.f;
import com.danikula.videocache.t.g;
import com.danikula.videocache.t.h;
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
    private static final String i = "127.0.0.1";

    /* renamed from: a  reason: collision with root package name */
    private final Object f4340a;

    /* renamed from: b  reason: collision with root package name */
    private final ExecutorService f4341b;

    /* renamed from: c  reason: collision with root package name */
    private final Map<String, j> f4342c;

    /* renamed from: d  reason: collision with root package name */
    private final ServerSocket f4343d;
    private final int e;
    private final Thread f;
    private final e g;
    private final m h;

    /* compiled from: HttpProxyCacheServer.java */
    /* loaded from: classes.dex */
    public static final class b {
        private static final long f = 536870912;

        /* renamed from: a  reason: collision with root package name */
        private File f4344a;

        /* renamed from: d  reason: collision with root package name */
        private com.danikula.videocache.v.c f4347d;

        /* renamed from: c  reason: collision with root package name */
        private com.danikula.videocache.t.a f4346c = new h(536870912);

        /* renamed from: b  reason: collision with root package name */
        private com.danikula.videocache.t.c f4345b = new f();
        private com.danikula.videocache.u.b e = new com.danikula.videocache.u.a();

        public b(Context context) {
            this.f4347d = com.danikula.videocache.v.d.a(context);
            this.f4344a = s.b(context);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public e b() {
            return new e(this.f4344a, this.f4345b, this.f4346c, this.f4347d, this.e);
        }

        public b a(File file) {
            this.f4344a = (File) n.a(file);
            return this;
        }

        public b a(com.danikula.videocache.t.c cVar) {
            this.f4345b = (com.danikula.videocache.t.c) n.a(cVar);
            return this;
        }

        public b a(long j) {
            this.f4346c = new h(j);
            return this;
        }

        public b a(int i) {
            this.f4346c = new g(i);
            return this;
        }

        public b a(com.danikula.videocache.t.a aVar) {
            this.f4346c = (com.danikula.videocache.t.a) n.a(aVar);
            return this;
        }

        public b a(com.danikula.videocache.u.b bVar) {
            this.e = (com.danikula.videocache.u.b) n.a(bVar);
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
        private final Socket o0;

        public c(Socket socket) {
            this.o0 = socket;
        }

        @Override // java.lang.Runnable
        public void run() {
            i.this.d(this.o0);
        }
    }

    /* compiled from: HttpProxyCacheServer.java */
    /* loaded from: classes.dex */
    private final class d implements Runnable {
        private final CountDownLatch o0;

        public d(CountDownLatch countDownLatch) {
            this.o0 = countDownLatch;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.o0.countDown();
            i.this.e();
        }
    }

    private boolean c() {
        return this.h.a(3, 70);
    }

    private File d(String str) {
        e eVar = this.g;
        return new File(eVar.f4330a, eVar.f4331b.a(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        while (!Thread.currentThread().isInterrupted()) {
            try {
                this.f4341b.submit(new c(this.f4343d.accept()));
            } catch (IOException e) {
                a(new ProxyCacheException("Error during waiting connection", e));
                return;
            }
        }
    }

    public void b(com.danikula.videocache.d dVar, String str) {
        n.a(dVar, str);
        synchronized (this.f4340a) {
            try {
                e(str).b(dVar);
            } catch (ProxyCacheException e) {
                h.c("Error registering cache listener", e.getMessage());
            }
        }
    }

    public i(Context context) {
        this(new b(context).b());
    }

    private String c(String str) {
        return String.format(Locale.US, "http://%s:%d/%s", i, Integer.valueOf(this.e), p.c(str));
    }

    private i(e eVar) {
        this.f4340a = new Object();
        this.f4341b = Executors.newFixedThreadPool(8);
        this.f4342c = new ConcurrentHashMap();
        this.g = (e) n.a(eVar);
        try {
            this.f4343d = new ServerSocket(0, 8, InetAddress.getByName(i));
            this.e = this.f4343d.getLocalPort();
            l.a(i, this.e);
            CountDownLatch countDownLatch = new CountDownLatch(1);
            this.f = new Thread(new d(countDownLatch));
            this.f.start();
            countDownLatch.await();
            this.h = new m(i, this.e);
            h.b("Proxy cache server started. Is it alive? " + c());
        } catch (IOException | InterruptedException e) {
            this.f4341b.shutdown();
            throw new IllegalStateException("Error starting local proxy server", e);
        }
    }

    private void c(Socket socket) {
        try {
            if (!socket.isOutputShutdown()) {
                socket.shutdownOutput();
            }
        } catch (IOException e) {
            h.c("Failed to close socket on proxy side: {}. It seems client have already closed connection.", e.getMessage());
        }
    }

    public String a(String str) {
        return a(str, true);
    }

    private void d() {
        synchronized (this.f4340a) {
            for (j jVar : this.f4342c.values()) {
                jVar.b();
            }
            this.f4342c.clear();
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

    private j e(String str) throws ProxyCacheException {
        j jVar;
        synchronized (this.f4340a) {
            jVar = this.f4342c.get(str);
            if (jVar == null) {
                jVar = new j(str, this.g);
                this.f4342c.put(str, jVar);
            }
        }
        return jVar;
    }

    public boolean b(String str) {
        n.a(str, "Url can't be null!");
        return d(str).exists();
    }

    private int b() {
        int i2;
        synchronized (this.f4340a) {
            i2 = 0;
            for (j jVar : this.f4342c.values()) {
                i2 += jVar.a();
            }
        }
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(Socket socket) {
        StringBuilder sb;
        Throwable e;
        try {
            try {
                f a2 = f.a(socket.getInputStream());
                String b2 = p.b(a2.f4335a);
                if (this.h.a(b2)) {
                    this.h.a(socket);
                } else {
                    e(b2).a(a2, socket);
                }
                e(socket);
                sb = new StringBuilder();
            } catch (Throwable th) {
                e(socket);
                h.b("Opened connections: " + b());
                throw th;
            }
        } catch (ProxyCacheException e2) {
            e = e2;
            a(new ProxyCacheException("Error processing request", e));
            e(socket);
            sb = new StringBuilder();
        } catch (SocketException unused) {
            e(socket);
            sb = new StringBuilder();
        } catch (IOException e3) {
            e = e3;
            a(new ProxyCacheException("Error processing request", e));
            e(socket);
            sb = new StringBuilder();
        }
        sb.append("Opened connections: ");
        sb.append(b());
        h.b(sb.toString());
    }

    public void a(com.danikula.videocache.d dVar, String str) {
        n.a(dVar, str);
        synchronized (this.f4340a) {
            try {
                e(str).a(dVar);
            } catch (ProxyCacheException e) {
                h.c("Error registering cache listener", e.getMessage());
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
        } catch (SocketException | IOException unused) {
        }
    }

    public void a(com.danikula.videocache.d dVar) {
        n.a(dVar);
        synchronized (this.f4340a) {
            for (j jVar : this.f4342c.values()) {
                jVar.b(dVar);
            }
        }
    }

    public void a() {
        h.b("Shutdown proxy server");
        d();
        this.g.f4333d.release();
        this.f.interrupt();
        try {
            if (!this.f4343d.isClosed()) {
                this.f4343d.close();
            }
        } catch (IOException e) {
            a(new ProxyCacheException("Error shutting down proxy server", e));
        }
    }

    private void a(File file) {
        try {
            this.g.f4332c.a(file);
        } catch (IOException e) {
            h.a("Error touching file " + file, e);
        }
    }

    private void a(Socket socket) {
        try {
            if (!socket.isClosed()) {
                socket.close();
            }
        } catch (IOException unused) {
        }
    }

    private void a(Throwable th) {
        h.a("HttpProxyCacheServer error", th.getMessage());
    }
}
