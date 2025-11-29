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
import p063c.p099g.p100a.p101t.AbstractC1517a;
import p063c.p099g.p100a.p101t.AbstractC1519c;
import p063c.p099g.p100a.p101t.C1525f;
import p063c.p099g.p100a.p101t.C1526g;
import p063c.p099g.p100a.p101t.C1527h;
import p063c.p099g.p100a.p102u.AbstractC1529b;
import p063c.p099g.p100a.p102u.C1528a;
import p063c.p099g.p100a.p103v.AbstractC1532c;
import p063c.p099g.p100a.p103v.C1533d;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.g.a.g */
/* loaded from: classes.dex */
public class C1495g {

    /* renamed from: a */
    private final Object f6922a;

    /* renamed from: b */
    private final ExecutorService f6923b;

    /* renamed from: c */
    private final Map<String, C1500h> f6924c;

    /* renamed from: d */
    private final ServerSocket f6925d;

    /* renamed from: e */
    private final int f6926e;

    /* renamed from: f */
    private final Thread f6927f;

    /* renamed from: g */
    private final C1491c f6928g;

    /* renamed from: h */
    private final C1505l f6929h;

    /* renamed from: c.g.a.g$b */
    /* loaded from: classes.dex */
    public static final class C1497b {

        /* renamed from: a */
        private File f6930a;

        /* renamed from: d */
        private AbstractC1532c f6933d;

        /* renamed from: f */
        private HostnameVerifier f6935f;

        /* renamed from: g */
        private TrustManager[] f6936g;

        /* renamed from: c */
        private AbstractC1517a f6932c = new C1527h(IjkMediaMeta.AV_CH_STEREO_LEFT);

        /* renamed from: b */
        private AbstractC1519c f6931b = new C1525f();

        /* renamed from: e */
        private AbstractC1529b f6934e = new C1528a();

        public C1497b(Context context) {
            this.f6933d = C1533d.m20447b(context);
            this.f6930a = C1516s.m20474c(context);
        }

        /* renamed from: b */
        private C1491c m20537b() {
            return new C1491c(this.f6930a, this.f6931b, this.f6932c, this.f6933d, this.f6934e, this.f6935f, this.f6936g);
        }

        /* renamed from: a */
        public C1495g m20538a() {
            return new C1495g(m20537b());
        }

        /* renamed from: c */
        public C1497b m20536c(File file) {
            this.f6930a = (File) C1508m.m20502d(file);
            return this;
        }

        /* renamed from: d */
        public C1497b m20535d(AbstractC1519c abstractC1519c) {
            this.f6931b = (AbstractC1519c) C1508m.m20502d(abstractC1519c);
            return this;
        }

        /* renamed from: e */
        public C1497b m20534e(AbstractC1529b abstractC1529b) {
            this.f6934e = (AbstractC1529b) C1508m.m20502d(abstractC1529b);
            return this;
        }

        /* renamed from: f */
        public C1497b m20533f(HostnameVerifier hostnameVerifier) {
            this.f6935f = hostnameVerifier;
            return this;
        }

        /* renamed from: g */
        public C1497b m20532g(int i) {
            this.f6932c = new C1526g(i);
            return this;
        }

        /* renamed from: h */
        public C1497b m20531h(long j) {
            this.f6932c = new C1527h(j);
            return this;
        }

        /* renamed from: i */
        public C1497b m20530i(TrustManager[] trustManagerArr) {
            this.f6936g = trustManagerArr;
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.g.a.g$c */
    /* loaded from: classes.dex */
    public final class RunnableC1498c implements Runnable {

        /* renamed from: a */
        private final Socket f6937a;

        public RunnableC1498c(Socket socket) {
            this.f6937a = socket;
        }

        @Override // java.lang.Runnable
        public void run() {
            C1495g.this.m20546o(this.f6937a);
        }
    }

    /* renamed from: c.g.a.g$d */
    /* loaded from: classes.dex */
    private final class RunnableC1499d implements Runnable {

        /* renamed from: a */
        private final CountDownLatch f6939a;

        public RunnableC1499d(CountDownLatch countDownLatch) {
            this.f6939a = countDownLatch;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f6939a.countDown();
            C1495g.this.m20539v();
        }
    }

    private C1495g(C1491c c1491c) {
        this.f6922a = new Object();
        this.f6923b = Executors.newFixedThreadPool(8);
        this.f6924c = new ConcurrentHashMap();
        this.f6928g = (C1491c) C1508m.m20502d(c1491c);
        try {
            ServerSocket serverSocket = new ServerSocket(0, 8, InetAddress.getByName("127.0.0.1"));
            this.f6925d = serverSocket;
            int localPort = serverSocket.getLocalPort();
            this.f6926e = localPort;
            C1503j.m20514a("127.0.0.1", localPort);
            CountDownLatch countDownLatch = new CountDownLatch(1);
            Thread thread = new Thread(new RunnableC1499d(countDownLatch));
            this.f6927f = thread;
            thread.start();
            countDownLatch.await();
            this.f6929h = new C1505l("127.0.0.1", localPort);
            C1494f.m20564d("Proxy cache server started. Is it alive? " + m20549l());
        } catch (IOException | InterruptedException e) {
            this.f6923b.shutdown();
            throw new IllegalStateException("Error starting local proxy server", e);
        }
    }

    /* renamed from: c */
    private String m20558c(String str) {
        return String.format(Locale.US, "http://%s:%d/%s", "127.0.0.1", Integer.valueOf(this.f6926e), C1513p.m20480f(str));
    }

    /* renamed from: d */
    private void m20557d(Socket socket) {
        try {
            if (socket.isClosed()) {
                return;
            }
            socket.close();
        } catch (IOException unused) {
        }
    }

    /* renamed from: e */
    private void m20556e(Socket socket) {
        try {
            if (socket.isInputShutdown()) {
                return;
            }
            socket.shutdownInput();
        } catch (SocketException | IOException unused) {
        }
    }

    /* renamed from: f */
    private void m20555f(Socket socket) {
        try {
            if (socket.isOutputShutdown()) {
                return;
            }
            socket.shutdownOutput();
        } catch (IOException e) {
            C1494f.m20561g("Failed to close socket on proxy side: {}. It seems client have already closed connection.", e.getMessage());
        }
    }

    /* renamed from: g */
    private File m20554g(String str) {
        C1491c c1491c = this.f6928g;
        return new File(c1491c.f6906a, c1491c.f6907b.mo20455a(str));
    }

    /* renamed from: h */
    private C1500h m20553h(String str) {
        C1500h c1500h;
        synchronized (this.f6922a) {
            c1500h = this.f6924c.get(str);
            if (c1500h == null) {
                c1500h = new C1500h(str, this.f6928g);
                this.f6924c.put(str, c1500h);
            }
        }
        return c1500h;
    }

    /* renamed from: i */
    private int m20552i() {
        int i;
        synchronized (this.f6922a) {
            i = 0;
            for (C1500h c1500h : this.f6924c.values()) {
                i += c1500h.m20528b();
            }
        }
        return i;
    }

    /* renamed from: l */
    private boolean m20549l() {
        return this.f6929h.m20509e(3, 70);
    }

    /* renamed from: n */
    private void m20547n(Throwable th) {
        C1494f.m20565c("HttpProxyCacheServer error", th.getMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public void m20546o(Socket socket) {
        StringBuilder sb;
        try {
            try {
                C1492d m20575c = C1492d.m20575c(socket.getInputStream());
                String m20481e = C1513p.m20481e(m20575c.f6915c);
                if (this.f6929h.m20510d(m20481e)) {
                    this.f6929h.m20507g(socket);
                } else {
                    m20553h(m20481e).m20526d(m20575c, socket);
                }
                m20544q(socket);
                sb = new StringBuilder();
            } catch (Throwable th) {
                m20544q(socket);
                C1494f.m20564d("Opened connections: " + m20552i());
                throw th;
            }
        } catch (C1512o e) {
            e = e;
            m20547n(new C1512o("Error processing request", e));
            m20544q(socket);
            sb = new StringBuilder();
        } catch (SocketException unused) {
            m20544q(socket);
            sb = new StringBuilder();
        } catch (IOException e2) {
            e = e2;
            m20547n(new C1512o("Error processing request", e));
            m20544q(socket);
            sb = new StringBuilder();
        }
        sb.append("Opened connections: ");
        sb.append(m20552i());
        C1494f.m20564d(sb.toString());
    }

    /* renamed from: q */
    private void m20544q(Socket socket) {
        m20556e(socket);
        m20555f(socket);
        m20557d(socket);
    }

    /* renamed from: s */
    private void m20542s() {
        synchronized (this.f6922a) {
            for (C1500h c1500h : this.f6924c.values()) {
                c1500h.m20524f();
            }
            this.f6924c.clear();
        }
    }

    /* renamed from: t */
    private void m20541t(File file) {
        try {
            this.f6928g.f6908c.mo20461a(file);
        } catch (IOException e) {
            C1494f.m20566b("Error touching file " + file, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v */
    public void m20539v() {
        while (!Thread.currentThread().isInterrupted()) {
            try {
                this.f6923b.submit(new RunnableC1498c(this.f6925d.accept()));
            } catch (IOException e) {
                m20547n(new C1512o("Error during waiting connection", e));
                return;
            }
        }
    }

    /* renamed from: j */
    public String m20551j(String str) {
        return m20550k(str, true);
    }

    /* renamed from: k */
    public String m20550k(String str, boolean z) {
        if (!z || !m20548m(str)) {
            return m20549l() ? m20558c(str) : str;
        }
        File m20554g = m20554g(str);
        m20541t(m20554g);
        return Uri.fromFile(m20554g).toString();
    }

    /* renamed from: m */
    public boolean m20548m(String str) {
        C1508m.m20501e(str, "Url can't be null!");
        return m20554g(str).exists();
    }

    /* renamed from: p */
    public void m20545p(AbstractC1490b abstractC1490b, String str) {
        C1508m.m20505a(abstractC1490b, str);
        synchronized (this.f6922a) {
            try {
                m20553h(str).m20525e(abstractC1490b);
            } catch (C1512o e) {
                C1494f.m20561g("Error registering cache listener", e.getMessage());
            }
        }
    }

    /* renamed from: r */
    public void m20543r() {
        C1494f.m20564d("Shutdown proxy server");
        m20542s();
        this.f6928g.f6909d.release();
        this.f6927f.interrupt();
        try {
            if (this.f6925d.isClosed()) {
                return;
            }
            this.f6925d.close();
        } catch (IOException e) {
            m20547n(new C1512o("Error shutting down proxy server", e));
        }
    }

    /* renamed from: u */
    public void m20540u(AbstractC1490b abstractC1490b) {
        C1508m.m20502d(abstractC1490b);
        synchronized (this.f6922a) {
            for (C1500h c1500h : this.f6924c.values()) {
                c1500h.m20522h(abstractC1490b);
            }
        }
    }
}
