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
import p063c.p099g.p100a.p101t.AbstractC1499a;
import p063c.p099g.p100a.p101t.AbstractC1501c;
import p063c.p099g.p100a.p101t.C1507f;
import p063c.p099g.p100a.p101t.C1508g;
import p063c.p099g.p100a.p101t.C1509h;
import p063c.p099g.p100a.p102u.AbstractC1511b;
import p063c.p099g.p100a.p102u.C1510a;
import p063c.p099g.p100a.p103v.AbstractC1514c;
import p063c.p099g.p100a.p103v.C1515d;
import p485tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.g.a.g */
/* loaded from: classes.dex */
public class C1477g {

    /* renamed from: a */
    private final Object f6916a;

    /* renamed from: b */
    private final ExecutorService f6917b;

    /* renamed from: c */
    private final Map<String, C1482h> f6918c;

    /* renamed from: d */
    private final ServerSocket f6919d;

    /* renamed from: e */
    private final int f6920e;

    /* renamed from: f */
    private final Thread f6921f;

    /* renamed from: g */
    private final C1473c f6922g;

    /* renamed from: h */
    private final C1487l f6923h;

    /* renamed from: c.g.a.g$b */
    /* loaded from: classes.dex */
    public static final class C1479b {

        /* renamed from: a */
        private File f6924a;

        /* renamed from: d */
        private AbstractC1514c f6927d;

        /* renamed from: f */
        private HostnameVerifier f6929f;

        /* renamed from: g */
        private TrustManager[] f6930g;

        /* renamed from: c */
        private AbstractC1499a f6926c = new C1509h(IjkMediaMeta.AV_CH_STEREO_LEFT);

        /* renamed from: b */
        private AbstractC1501c f6925b = new C1507f();

        /* renamed from: e */
        private AbstractC1511b f6928e = new C1510a();

        public C1479b(Context context) {
            this.f6927d = C1515d.m7617b(context);
            this.f6924a = C1498s.m7580c(context);
        }

        /* renamed from: b */
        private C1473c m7513b() {
            return new C1473c(this.f6924a, this.f6925b, this.f6926c, this.f6927d, this.f6928e, this.f6929f, this.f6930g);
        }

        /* renamed from: a */
        public C1477g mo6814a() {
            return new C1477g(m7513b());
        }

        /* renamed from: c */
        public C1479b mo6815c(File file) {
            this.f6924a = (File) C1490m.m7552d(file);
            return this;
        }

        /* renamed from: d */
        public C1479b mo6816d(AbstractC1501c abstractC1501c) {
            this.f6925b = (AbstractC1501c) C1490m.m7552d(abstractC1501c);
            return this;
        }

        /* renamed from: e */
        public C1479b mo6817e(AbstractC1511b abstractC1511b) {
            this.f6928e = (AbstractC1511b) C1490m.m7552d(abstractC1511b);
            return this;
        }

        /* renamed from: f */
        public C1479b mo6818f(HostnameVerifier hostnameVerifier) {
            this.f6929f = hostnameVerifier;
            return this;
        }

        /* renamed from: g */
        public C1479b mo6819g(int i) {
            this.f6926c = new C1508g(i);
            return this;
        }

        /* renamed from: h */
        public C1479b mo6820h(long j) {
            this.f6926c = new C1509h(j);
            return this;
        }

        /* renamed from: i */
        public C1479b mo6821i(TrustManager[] trustManagerArr) {
            this.f6930g = trustManagerArr;
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.g.a.g$c */
    /* loaded from: classes.dex */
    public final class RunnableC1480c implements Runnable {

        /* renamed from: a */
        private final Socket f6931a;

        public RunnableC1480c(Socket socket) {
            this.f6931a = socket;
        }

        @Override // java.lang.Runnable
        public void run() {
            C1477g.this.m7502o(this.f6931a);
        }
    }

    /* renamed from: c.g.a.g$d */
    /* loaded from: classes.dex */
    private final class RunnableC1481d implements Runnable {

        /* renamed from: a */
        private final CountDownLatch f6933a;

        public RunnableC1481d(CountDownLatch countDownLatch) {
            this.f6933a = countDownLatch;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f6933a.countDown();
            C1477g.this.m7506v();
        }
    }

    private C1477g(C1473c c1473c) {
        this.f6916a = new Object();
        this.f6917b = Executors.newFixedThreadPool(8);
        this.f6918c = new ConcurrentHashMap();
        this.f6922g = (C1473c) C1490m.m7552d(c1473c);
        try {
            ServerSocket serverSocket = new ServerSocket(0, 8, InetAddress.getByName("127.0.0.1"));
            this.f6919d = serverSocket;
            int localPort = serverSocket.getLocalPort();
            this.f6920e = localPort;
            C1485j.m7540a("127.0.0.1", localPort);
            CountDownLatch countDownLatch = new CountDownLatch(1);
            Thread thread = new Thread(new RunnableC1481d(countDownLatch));
            this.f6921f = thread;
            thread.start();
            countDownLatch.await();
            this.f6923h = new C1487l("127.0.0.1", localPort);
            C1476f.m7487d("Proxy cache server started. Is it alive? " + m7500l());
        } catch (IOException | InterruptedException e) {
            this.f6917b.shutdown();
            throw new IllegalStateException("Error starting local proxy server", e);
        }
    }

    /* renamed from: c */
    private String m7493c(String str) {
        return String.format(Locale.US, "http://%s:%d/%s", "127.0.0.1", Integer.valueOf(this.f6920e), C1495p.m7574f(str));
    }

    /* renamed from: d */
    private void m7494d(Socket socket) {
        try {
            if (socket.isClosed()) {
                return;
            }
            socket.close();
        } catch (IOException unused) {
        }
    }

    /* renamed from: e */
    private void m7495e(Socket socket) {
        try {
            if (socket.isInputShutdown()) {
                return;
            }
            socket.shutdownInput();
        } catch (SocketException | IOException unused) {
        }
    }

    /* renamed from: f */
    private void m7496f(Socket socket) {
        try {
            if (socket.isOutputShutdown()) {
                return;
            }
            socket.shutdownOutput();
        } catch (IOException e) {
            C1476f.m7490g("Failed to close socket on proxy side: {}. It seems client have already closed connection.", e.getMessage());
        }
    }

    /* renamed from: g */
    private File m7497g(String str) {
        C1473c c1473c = this.f6922g;
        return new File(c1473c.f6900a, c1473c.f6901b.mo6851a(str));
    }

    /* renamed from: h */
    private C1482h m7498h(String str) {
        C1482h c1482h;
        synchronized (this.f6916a) {
            c1482h = this.f6918c.get(str);
            if (c1482h == null) {
                c1482h = new C1482h(str, this.f6922g);
                this.f6918c.put(str, c1482h);
            }
        }
        return c1482h;
    }

    /* renamed from: i */
    private int m7499i() {
        int i;
        synchronized (this.f6916a) {
            i = 0;
            for (C1482h c1482h : this.f6918c.values()) {
                i += c1482h.mo6824b();
            }
        }
        return i;
    }

    /* renamed from: l */
    private boolean m7500l() {
        return this.f6923h.mo6840e(3, 70);
    }

    /* renamed from: n */
    private void m7501n(Throwable th) {
        C1476f.m7486c("HttpProxyCacheServer error", th.getMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public void m7502o(Socket socket) {
        StringBuilder sb;
        try {
            try {
                C1474d m7475c = C1474d.m7475c(socket.getInputStream());
                String m7573e = C1495p.m7573e(m7475c.f6909c);
                if (this.f6923h.mo6839d(m7573e)) {
                    this.f6923h.mo6841g(socket);
                } else {
                    m7498h(m7573e).mo6825d(m7475c, socket);
                }
                m7503q(socket);
                sb = new StringBuilder();
            } catch (Throwable th) {
                m7503q(socket);
                C1476f.m7487d("Opened connections: " + m7499i());
                throw th;
            }
        } catch (C1494o e) {
            e = e;
            m7501n(new C1494o("Error processing request", e));
            m7503q(socket);
            sb = new StringBuilder();
        } catch (SocketException unused) {
            m7503q(socket);
            sb = new StringBuilder();
        } catch (IOException e2) {
            e = e2;
            m7501n(new C1494o("Error processing request", e));
            m7503q(socket);
            sb = new StringBuilder();
        }
        sb.append("Opened connections: ");
        sb.append(m7499i());
        C1476f.m7487d(sb.toString());
    }

    /* renamed from: q */
    private void m7503q(Socket socket) {
        m7495e(socket);
        m7496f(socket);
        m7494d(socket);
    }

    /* renamed from: s */
    private void m7504s() {
        synchronized (this.f6916a) {
            for (C1482h c1482h : this.f6918c.values()) {
                c1482h.mo6827f();
            }
            this.f6918c.clear();
        }
    }

    /* renamed from: t */
    private void m7505t(File file) {
        try {
            this.f6922g.f6902c.mo6850a(file);
        } catch (IOException e) {
            C1476f.m7485b("Error touching file " + file, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v */
    public void m7506v() {
        while (!Thread.currentThread().isInterrupted()) {
            try {
                this.f6917b.submit(new RunnableC1480c(this.f6919d.accept()));
            } catch (IOException e) {
                m7501n(new C1494o("Error during waiting connection", e));
                return;
            }
        }
    }

    /* renamed from: j */
    public String mo6808j(String str) {
        return mo6809k(str, true);
    }

    /* renamed from: k */
    public String mo6809k(String str, boolean z) {
        if (!z || !mo6810m(str)) {
            return m7500l() ? m7493c(str) : str;
        }
        File m7497g = m7497g(str);
        m7505t(m7497g);
        return Uri.fromFile(m7497g).toString();
    }

    /* renamed from: m */
    public boolean mo6810m(String str) {
        C1490m.m7553e(str, "Url can't be null!");
        return m7497g(str).exists();
    }

    /* renamed from: p */
    public void mo6811p(AbstractC1472b abstractC1472b, String str) {
        C1490m.m7549a(abstractC1472b, str);
        synchronized (this.f6916a) {
            try {
                m7498h(str).mo6826e(abstractC1472b);
            } catch (C1494o e) {
                C1476f.m7490g("Error registering cache listener", e.getMessage());
            }
        }
    }

    /* renamed from: r */
    public void mo6812r() {
        C1476f.m7487d("Shutdown proxy server");
        m7504s();
        this.f6922g.f6903d.release();
        this.f6921f.interrupt();
        try {
            if (this.f6919d.isClosed()) {
                return;
            }
            this.f6919d.close();
        } catch (IOException e) {
            m7501n(new C1494o("Error shutting down proxy server", e));
        }
    }

    /* renamed from: u */
    public void mo6813u(AbstractC1472b abstractC1472b) {
        C1490m.m7552d(abstractC1472b);
        synchronized (this.f6916a) {
            for (C1482h c1482h : this.f6918c.values()) {
                c1482h.mo6828h(abstractC1472b);
            }
        }
    }
}
