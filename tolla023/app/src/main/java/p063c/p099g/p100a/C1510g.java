package p063c.p099g.p100a;

import android.content.Context;
import android.net.Uri;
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
import p063c.p099g.p100a.p101t.AbstractC1532a;
import p063c.p099g.p100a.p101t.AbstractC1534c;
import p063c.p099g.p100a.p101t.C1540f;
import p063c.p099g.p100a.p101t.C1541g;
import p063c.p099g.p100a.p101t.C1542h;
import p063c.p099g.p100a.p102u.AbstractC1544b;
import p063c.p099g.p100a.p102u.C1543a;
import p063c.p099g.p100a.p103v.AbstractC1547c;
import p063c.p099g.p100a.p103v.C1548d;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.g.a.g */
/* loaded from: classes.dex */
public class C1510g {

    /* renamed from: a */
    private final Object f6927a;

    /* renamed from: b */
    private final ExecutorService f6928b;

    /* renamed from: c */
    private final Map<String, C1515h> f6929c;

    /* renamed from: d */
    private final ServerSocket f6930d;

    /* renamed from: e */
    private final int f6931e;

    /* renamed from: f */
    private final Thread f6932f;

    /* renamed from: g */
    private final C1506c f6933g;

    /* renamed from: h */
    private final C1520l f6934h;

    /* renamed from: c.g.a.g$b */
    /* loaded from: classes.dex */
    public static final class C1512b {

        /* renamed from: a */
        private File f6935a;

        /* renamed from: d */
        private AbstractC1547c f6938d;

        /* renamed from: f */
        private HostnameVerifier f6940f;

        /* renamed from: g */
        private TrustManager[] f6941g;

        /* renamed from: c */
        private AbstractC1532a f6937c = new C1542h(IjkMediaMeta.AV_CH_STEREO_LEFT);

        /* renamed from: b */
        private AbstractC1534c f6936b = new C1540f();

        /* renamed from: e */
        private AbstractC1544b f6939e = new C1543a();

        public C1512b(Context context) {
            this.f6938d = C1548d.m21477b(context);
            this.f6935a = C1531s.m21504c(context);
        }

        /* renamed from: b */
        private C1506c m21567b() {
            return new C1506c(this.f6935a, this.f6936b, this.f6937c, this.f6938d, this.f6939e, this.f6940f, this.f6941g);
        }

        /* renamed from: a */
        public C1510g m21568a() {
            return new C1510g(m21567b());
        }

        /* renamed from: c */
        public C1512b m21566c(File file) {
            this.f6935a = (File) C1523m.m21532d(file);
            return this;
        }

        /* renamed from: d */
        public C1512b m21565d(AbstractC1534c abstractC1534c) {
            this.f6936b = (AbstractC1534c) C1523m.m21532d(abstractC1534c);
            return this;
        }

        /* renamed from: e */
        public C1512b m21564e(AbstractC1544b abstractC1544b) {
            this.f6939e = (AbstractC1544b) C1523m.m21532d(abstractC1544b);
            return this;
        }

        /* renamed from: f */
        public C1512b m21563f(HostnameVerifier hostnameVerifier) {
            this.f6940f = hostnameVerifier;
            return this;
        }

        /* renamed from: g */
        public C1512b m21562g(int i) {
            this.f6937c = new C1541g(i);
            return this;
        }

        /* renamed from: h */
        public C1512b m21561h(long j) {
            this.f6937c = new C1542h(j);
            return this;
        }

        /* renamed from: i */
        public C1512b m21560i(TrustManager[] trustManagerArr) {
            this.f6941g = trustManagerArr;
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.g.a.g$c */
    /* loaded from: classes.dex */
    public final class RunnableC1513c implements Runnable {

        /* renamed from: a */
        private final Socket f6942a;

        public RunnableC1513c(Socket socket) {
            this.f6942a = socket;
        }

        @Override // java.lang.Runnable
        public void run() {
            C1510g.this.m21576o(this.f6942a);
        }
    }

    /* renamed from: c.g.a.g$d */
    /* loaded from: classes.dex */
    private final class RunnableC1514d implements Runnable {

        /* renamed from: a */
        private final CountDownLatch f6944a;

        public RunnableC1514d(CountDownLatch countDownLatch) {
            this.f6944a = countDownLatch;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f6944a.countDown();
            C1510g.this.m21569v();
        }
    }

    private C1510g(C1506c c1506c) {
        this.f6927a = new Object();
        this.f6928b = Executors.newFixedThreadPool(8);
        this.f6929c = new ConcurrentHashMap();
        this.f6933g = (C1506c) C1523m.m21532d(c1506c);
        try {
            ServerSocket serverSocket = new ServerSocket(0, 8, InetAddress.getByName("127.0.0.1"));
            this.f6930d = serverSocket;
            int localPort = serverSocket.getLocalPort();
            this.f6931e = localPort;
            C1518j.m21544a("127.0.0.1", localPort);
            CountDownLatch countDownLatch = new CountDownLatch(1);
            Thread thread = new Thread(new RunnableC1514d(countDownLatch));
            this.f6932f = thread;
            thread.start();
            countDownLatch.await();
            this.f6934h = new C1520l("127.0.0.1", localPort);
            C1509f.m21594d("Proxy cache server started. Is it alive? " + m21579l());
        } catch (IOException | InterruptedException e) {
            this.f6928b.shutdown();
            throw new IllegalStateException("Error starting local proxy server", e);
        }
    }

    /* renamed from: c */
    private String m21588c(String str) {
        return String.format(Locale.US, "http://%s:%d/%s", "127.0.0.1", Integer.valueOf(this.f6931e), C1528p.m21510f(str));
    }

    /* renamed from: d */
    private void m21587d(Socket socket) {
        try {
            if (socket.isClosed()) {
                return;
            }
            socket.close();
        } catch (IOException unused) {
        }
    }

    /* renamed from: e */
    private void m21586e(Socket socket) {
        try {
            if (socket.isInputShutdown()) {
                return;
            }
            socket.shutdownInput();
        } catch (SocketException | IOException unused) {
        }
    }

    /* renamed from: f */
    private void m21585f(Socket socket) {
        try {
            if (socket.isOutputShutdown()) {
                return;
            }
            socket.shutdownOutput();
        } catch (IOException e) {
            C1509f.m21591g("Failed to close socket on proxy side: {}. It seems client have already closed connection.", e.getMessage());
        }
    }

    /* renamed from: g */
    private File m21584g(String str) {
        C1506c c1506c = this.f6933g;
        return new File(c1506c.f6911a, c1506c.f6912b.mo21485a(str));
    }

    /* renamed from: h */
    private C1515h m21583h(String str) {
        C1515h c1515h;
        synchronized (this.f6927a) {
            c1515h = this.f6929c.get(str);
            if (c1515h == null) {
                c1515h = new C1515h(str, this.f6933g);
                this.f6929c.put(str, c1515h);
            }
        }
        return c1515h;
    }

    /* renamed from: i */
    private int m21582i() {
        int i;
        synchronized (this.f6927a) {
            i = 0;
            for (C1515h c1515h : this.f6929c.values()) {
                i += c1515h.m21558b();
            }
        }
        return i;
    }

    /* renamed from: l */
    private boolean m21579l() {
        return this.f6934h.m21539e(3, 70);
    }

    /* renamed from: n */
    private void m21577n(Throwable th) {
        C1509f.m21595c("HttpProxyCacheServer error", th.getMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public void m21576o(Socket socket) {
        StringBuilder sb;
        try {
            try {
                C1507d m21605c = C1507d.m21605c(socket.getInputStream());
                String m21511e = C1528p.m21511e(m21605c.f6920c);
                if (this.f6934h.m21540d(m21511e)) {
                    this.f6934h.m21537g(socket);
                } else {
                    m21583h(m21511e).m21556d(m21605c, socket);
                }
                m21574q(socket);
                sb = new StringBuilder();
            } catch (Throwable th) {
                m21574q(socket);
                C1509f.m21594d("Opened connections: " + m21582i());
                throw th;
            }
        } catch (C1527o e) {
            e = e;
            m21577n(new C1527o("Error processing request", e));
            m21574q(socket);
            sb = new StringBuilder();
        } catch (SocketException unused) {
            m21574q(socket);
            sb = new StringBuilder();
        } catch (IOException e2) {
            e = e2;
            m21577n(new C1527o("Error processing request", e));
            m21574q(socket);
            sb = new StringBuilder();
        }
        sb.append("Opened connections: ");
        sb.append(m21582i());
        C1509f.m21594d(sb.toString());
    }

    /* renamed from: q */
    private void m21574q(Socket socket) {
        m21586e(socket);
        m21585f(socket);
        m21587d(socket);
    }

    /* renamed from: s */
    private void m21572s() {
        synchronized (this.f6927a) {
            for (C1515h c1515h : this.f6929c.values()) {
                c1515h.m21554f();
            }
            this.f6929c.clear();
        }
    }

    /* renamed from: t */
    private void m21571t(File file) {
        try {
            this.f6933g.f6913c.mo21491a(file);
        } catch (IOException e) {
            C1509f.m21596b("Error touching file " + file, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v */
    public void m21569v() {
        while (!Thread.currentThread().isInterrupted()) {
            try {
                this.f6928b.submit(new RunnableC1513c(this.f6930d.accept()));
            } catch (IOException e) {
                m21577n(new C1527o("Error during waiting connection", e));
                return;
            }
        }
    }

    /* renamed from: j */
    public String m21581j(String str) {
        return m21580k(str, true);
    }

    /* renamed from: k */
    public String m21580k(String str, boolean z) {
        if (!z || !m21578m(str)) {
            return m21579l() ? m21588c(str) : str;
        }
        File m21584g = m21584g(str);
        m21571t(m21584g);
        return Uri.fromFile(m21584g).toString();
    }

    /* renamed from: m */
    public boolean m21578m(String str) {
        C1523m.m21531e(str, "Url can't be null!");
        return m21584g(str).exists();
    }

    /* renamed from: p */
    public void m21575p(AbstractC1505b abstractC1505b, String str) {
        C1523m.m21535a(abstractC1505b, str);
        synchronized (this.f6927a) {
            try {
                m21583h(str).m21555e(abstractC1505b);
            } catch (C1527o e) {
                C1509f.m21591g("Error registering cache listener", e.getMessage());
            }
        }
    }

    /* renamed from: r */
    public void m21573r() {
        C1509f.m21594d("Shutdown proxy server");
        m21572s();
        this.f6933g.f6914d.release();
        this.f6932f.interrupt();
        try {
            if (this.f6930d.isClosed()) {
                return;
            }
            this.f6930d.close();
        } catch (IOException e) {
            m21577n(new C1527o("Error shutting down proxy server", e));
        }
    }

    /* renamed from: u */
    public void m21570u(AbstractC1505b abstractC1505b) {
        C1523m.m21532d(abstractC1505b);
        synchronized (this.f6927a) {
            for (C1515h c1515h : this.f6929c.values()) {
                c1515h.m21552h(abstractC1505b);
            }
        }
    }
}
