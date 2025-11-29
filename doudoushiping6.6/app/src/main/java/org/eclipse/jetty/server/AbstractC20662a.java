package org.eclipse.jetty.server;

import com.tomatolive.library.utils.ConstantUtils;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.concurrent.atomic.AtomicLong;
import org.eclipse.jetty.http.AbstractC20533d;
import org.eclipse.jetty.http.C20534e;
import org.eclipse.jetty.http.C20538h;
import org.eclipse.jetty.http.C20552k;
import org.eclipse.jetty.p561io.AbstractC20603m;
import org.eclipse.jetty.p561io.AbstractC20604n;
import org.eclipse.jetty.p561io.Buffers;
import org.eclipse.jetty.p561io.EofException;
import org.eclipse.jetty.util.C20975u;
import org.eclipse.jetty.util.p573b.AbstractC20893e;
import org.eclipse.jetty.util.p573b.C20886b;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;
import org.eclipse.jetty.util.p578g.C20935a;
import org.eclipse.jetty.util.p578g.C20936b;
import org.eclipse.jetty.util.p579h.AbstractC20944d;
import p477jc.cameralibrary.JCameraView;

/* renamed from: org.eclipse.jetty.server.a */
/* loaded from: classes.dex */
public abstract class AbstractC20662a extends C20886b implements AbstractC20533d, AbstractC20741h, AbstractC20893e {

    /* renamed from: e */
    private static final AbstractC20904e f64166e = C20902d.m3444a(AbstractC20662a.class);

    /* renamed from: B */
    private transient Thread[] f64168B;

    /* renamed from: f */
    private String f64173f;

    /* renamed from: g */
    private C20810w f64174g;

    /* renamed from: h */
    private AbstractC20944d f64175h;

    /* renamed from: i */
    private String f64176i;

    /* renamed from: r */
    private boolean f64185r;

    /* renamed from: s */
    private boolean f64186s;

    /* renamed from: t */
    private String f64187t;

    /* renamed from: y */
    private String f64196y;

    /* renamed from: z */
    private String f64197z;

    /* renamed from: j */
    private int f64177j = 0;

    /* renamed from: k */
    private String f64178k = "https";

    /* renamed from: l */
    private int f64179l = 0;

    /* renamed from: m */
    private String f64180m = "https";

    /* renamed from: n */
    private int f64181n = 0;

    /* renamed from: o */
    private int f64182o = 0;

    /* renamed from: p */
    private int f64183p = 1;

    /* renamed from: q */
    private int f64184q = 0;

    /* renamed from: u */
    private String f64189u = C20552k.f63472U;

    /* renamed from: v */
    private String f64191v = C20552k.f63471T;

    /* renamed from: w */
    private String f64193w = C20552k.f63469R;

    /* renamed from: x */
    private String f64195x = C20552k.f63470S;

    /* renamed from: A */
    private boolean f64167A = true;

    /* renamed from: t_ */
    protected int f64188t_ = JCameraView.MEDIA_QUALITY_DESPAIR;

    /* renamed from: u_ */
    protected int f64190u_ = -1;

    /* renamed from: v_ */
    protected int f64192v_ = -1;

    /* renamed from: C */
    private final AtomicLong f64169C = new AtomicLong(-1);

    /* renamed from: D */
    private final C20935a f64170D = new C20935a();

    /* renamed from: E */
    private final C20936b f64171E = new C20936b();

    /* renamed from: F */
    private final C20936b f64172F = new C20936b();

    /* renamed from: w_ */
    protected final C20534e f64194w_ = new C20534e();

    @Override // org.eclipse.jetty.server.AbstractC20741h
    /* renamed from: a */
    public void mo4613a(AbstractC20604n nVar) throws IOException {
    }

    @Override // org.eclipse.jetty.server.AbstractC20741h
    /* renamed from: a */
    public boolean mo4611a(C20801s sVar) {
        return false;
    }

    /* renamed from: o */
    protected abstract void mo4230o(int i) throws IOException, InterruptedException;

    /* renamed from: p */
    public void m5117p(int i) throws Exception {
    }

    public AbstractC20662a() {
        mo3492a(this.f64194w_);
    }

    @Override // org.eclipse.jetty.server.AbstractC20741h
    /* renamed from: a */
    public C20810w mo4616a() {
        return this.f64174g;
    }

    @Override // org.eclipse.jetty.server.AbstractC20741h
    /* renamed from: a */
    public void mo4610a(C20810w wVar) {
        this.f64174g = wVar;
    }

    public AbstractC20944d am_() {
        return this.f64175h;
    }

    /* renamed from: a */
    public void mo4942a(AbstractC20944d dVar) {
        mo3485b(this.f64175h);
        this.f64175h = dVar;
        mo3492a((Object) this.f64175h);
    }

    @Override // org.eclipse.jetty.server.AbstractC20741h
    /* renamed from: a */
    public void mo4614a(String str) {
        this.f64176i = str;
    }

    @Override // org.eclipse.jetty.server.AbstractC20741h
    /* renamed from: c */
    public String mo4606c() {
        return this.f64176i;
    }

    @Override // org.eclipse.jetty.server.AbstractC20741h
    /* renamed from: a */
    public void mo4615a(int i) {
        this.f64177j = i;
    }

    @Override // org.eclipse.jetty.server.AbstractC20741h
    /* renamed from: d */
    public int mo4604d() {
        return this.f64177j;
    }

    @Override // org.eclipse.jetty.server.AbstractC20741h
    /* renamed from: e */
    public int mo4602e() {
        return this.f64188t_;
    }

    @Override // org.eclipse.jetty.server.AbstractC20741h
    /* renamed from: b */
    public void mo4608b(int i) {
        this.f64188t_ = i;
    }

    public int al_() {
        return this.f64190u_;
    }

    /* renamed from: c */
    public void mo4939c(int i) {
        this.f64190u_ = i;
    }

    @Override // org.eclipse.jetty.server.AbstractC20741h
    @Deprecated
    /* renamed from: g */
    public final int mo4601g() {
        return al_();
    }

    @Override // org.eclipse.jetty.server.AbstractC20741h
    @Deprecated
    /* renamed from: d */
    public final void mo4603d(int i) {
        mo4939c(i);
    }

    public int an_() {
        return this.f64192v_;
    }

    /* renamed from: i */
    public int m5128i() {
        return this.f64182o;
    }

    /* renamed from: e */
    public void m5136e(int i) {
        this.f64182o = i;
    }

    /* renamed from: j */
    public int m5125j() {
        return this.f64183p;
    }

    /* renamed from: f */
    public void m5134f(int i) {
        if (i > Runtime.getRuntime().availableProcessors() * 2) {
            AbstractC20904e eVar = f64166e;
            eVar.mo3414a("Acceptors should be <=2*availableProcessors: " + this, new Object[0]);
        }
        this.f64183p = i;
    }

    /* renamed from: g */
    public void m5132g(int i) {
        this.f64192v_ = i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.util.p573b.C20886b, org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStart() throws Exception {
        if (this.f64174g != null) {
            mo4239Z_();
            if (this.f64175h == null) {
                this.f64175h = this.f64174g.m4003g();
                m3491a((Object) this.f64175h, false);
            }
            super.doStart();
            synchronized (this) {
                this.f64168B = new Thread[m5125j()];
                for (int i = 0; i < this.f64168B.length; i++) {
                    if (!this.f64175h.dispatch(new RunnableC20663a(i))) {
                        throw new IllegalStateException("!accepting");
                    }
                }
                if (this.f64175h.isLowOnThreads()) {
                    f64166e.mo3414a("insufficient threads configured for {}", this);
                }
            }
            f64166e.mo3400b("Started {}", this);
            return;
        }
        throw new IllegalStateException("No server");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.util.p573b.C20886b, org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStop() throws Exception {
        Thread[] threadArr;
        try {
            mo4236ad();
        } catch (IOException e) {
            f64166e.mo3407a(e);
        }
        super.doStop();
        synchronized (this) {
            threadArr = this.f64168B;
            this.f64168B = null;
        }
        if (threadArr != null) {
            for (Thread thread : threadArr) {
                if (thread != null) {
                    thread.interrupt();
                }
            }
        }
    }

    public void ao_() throws InterruptedException {
        Thread[] threadArr;
        synchronized (this) {
            threadArr = this.f64168B;
        }
        if (threadArr != null) {
            for (Thread thread : threadArr) {
                if (thread != null) {
                    thread.join();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo4678a(Socket socket) throws IOException {
        try {
            socket.setTcpNoDelay(true);
            if (this.f64192v_ >= 0) {
                socket.setSoLinger(true, this.f64192v_ / 1000);
            } else {
                socket.setSoLinger(false, 0);
            }
        } catch (Exception e) {
            f64166e.mo3390d(e);
        }
    }

    @Override // org.eclipse.jetty.server.AbstractC20741h
    /* renamed from: a */
    public void mo4612a(AbstractC20604n nVar, C20801s sVar) throws IOException {
        if (ap_()) {
            m5143b(nVar, sVar);
        }
    }

    /* renamed from: b */
    protected void m5143b(AbstractC20604n nVar, C20801s sVar) throws IOException {
        String c;
        String c2;
        C20538h k = sVar.m4167aa().m5041k();
        if (!(m5110x() == null || (c2 = k.m5709c(m5110x())) == null)) {
            sVar.mo4182a("javax.servlet.request.cipher_suite", (Object) c2);
        }
        if (!(m5156J() == null || (c = k.m5709c(m5156J())) == null)) {
            sVar.mo4182a("javax.servlet.request.ssl_session_id", (Object) c);
            sVar.m4098z("https");
        }
        String a = m5153a(k, m5114t());
        String a2 = m5153a(k, m5113u());
        String a3 = m5153a(k, m5112v());
        String a4 = m5153a(k, m5111w());
        InetAddress inetAddress = null;
        if (this.f64187t != null) {
            k.m5720a(C20552k.f63578bu, this.f64187t);
            sVar.m4194A(null);
            sVar.m4186a(-1);
            sVar.mo4127j();
        } else if (a != null) {
            k.m5720a(C20552k.f63578bu, a);
            sVar.m4194A(null);
            sVar.m4186a(-1);
            sVar.mo4127j();
        } else if (a2 != null) {
            sVar.m4194A(a2);
        }
        if (a3 != null) {
            sVar.m4106v(a3);
            if (this.f64185r) {
                try {
                    inetAddress = InetAddress.getByName(a3);
                } catch (UnknownHostException e) {
                    f64166e.mo3390d(e);
                }
            }
            if (inetAddress != null) {
                a3 = inetAddress.getHostName();
            }
            sVar.m4104w(a3);
        }
        if (a4 != null) {
            sVar.m4098z(a4);
        }
    }

    /* renamed from: a */
    protected String m5153a(C20538h hVar, String str) {
        String c;
        if (str == null || (c = hVar.m5709c(str)) == null) {
            return null;
        }
        int indexOf = c.indexOf(44);
        return indexOf == -1 ? c : c.substring(0, indexOf);
    }

    @Override // org.eclipse.jetty.server.AbstractC20741h
    /* renamed from: l */
    public int mo4596l() {
        return this.f64181n;
    }

    @Override // org.eclipse.jetty.server.AbstractC20741h
    /* renamed from: n */
    public String mo4595n() {
        return this.f64180m;
    }

    @Override // org.eclipse.jetty.server.AbstractC20741h
    /* renamed from: o */
    public int mo4594o() {
        return this.f64179l;
    }

    @Override // org.eclipse.jetty.server.AbstractC20741h
    /* renamed from: p */
    public String mo4593p() {
        return this.f64178k;
    }

    @Override // org.eclipse.jetty.server.AbstractC20741h
    /* renamed from: b */
    public boolean mo4607b(C20801s sVar) {
        return this.f64186s && sVar.mo4128i().equalsIgnoreCase("https");
    }

    /* renamed from: m */
    public void m5119m(int i) {
        this.f64181n = i;
    }

    /* renamed from: b */
    public void m5146b(String str) {
        this.f64180m = str;
    }

    /* renamed from: n */
    public void m5118n(int i) {
        this.f64179l = i;
    }

    /* renamed from: c */
    public void m5140c(String str) {
        this.f64178k = str;
    }

    @Override // org.eclipse.jetty.server.AbstractC20741h
    /* renamed from: Y_ */
    public boolean mo4617Y_() {
        return this.f64185r;
    }

    /* renamed from: c_ */
    public void m5139c_(boolean z) {
        this.f64185r = z;
    }

    public boolean ap_() {
        return this.f64186s;
    }

    /* renamed from: b */
    public void m5141b(boolean z) {
        if (z) {
            f64166e.mo3394c("{} is forwarded", this);
        }
        this.f64186s = z;
    }

    /* renamed from: s */
    public String m5115s() {
        return this.f64187t;
    }

    /* renamed from: d */
    public void m5138d(String str) {
        this.f64187t = str;
    }

    /* renamed from: t */
    public String m5114t() {
        return this.f64189u;
    }

    /* renamed from: e */
    public void m5135e(String str) {
        this.f64189u = str;
    }

    /* renamed from: u */
    public String m5113u() {
        return this.f64191v;
    }

    /* renamed from: f */
    public void m5133f(String str) {
        this.f64191v = str;
    }

    /* renamed from: v */
    public String m5112v() {
        return this.f64193w;
    }

    /* renamed from: g */
    public void m5131g(String str) {
        this.f64193w = str;
    }

    /* renamed from: w */
    public String m5111w() {
        return this.f64195x;
    }

    /* renamed from: h */
    public void m5129h(String str) {
        this.f64195x = str;
    }

    /* renamed from: x */
    public String m5110x() {
        return this.f64196y;
    }

    /* renamed from: i */
    public void m5126i(String str) {
        this.f64196y = str;
    }

    /* renamed from: J */
    public String m5156J() {
        return this.f64197z;
    }

    /* renamed from: j */
    public void m5123j(String str) {
        this.f64197z = str;
    }

    @Override // org.eclipse.jetty.http.AbstractC20533d
    /* renamed from: y */
    public int mo5109y() {
        return this.f64194w_.mo5109y();
    }

    @Override // org.eclipse.jetty.http.AbstractC20533d
    /* renamed from: h */
    public void mo5130h(int i) {
        this.f64194w_.mo5130h(i);
    }

    @Override // org.eclipse.jetty.http.AbstractC20533d
    /* renamed from: z */
    public int mo5108z() {
        return this.f64194w_.mo5108z();
    }

    @Override // org.eclipse.jetty.http.AbstractC20533d
    /* renamed from: i */
    public void mo5127i(int i) {
        this.f64194w_.mo5127i(i);
    }

    @Override // org.eclipse.jetty.http.AbstractC20533d
    /* renamed from: A */
    public int mo5165A() {
        return this.f64194w_.mo5165A();
    }

    @Override // org.eclipse.jetty.http.AbstractC20533d
    /* renamed from: j */
    public void mo5124j(int i) {
        this.f64194w_.mo5124j(i);
    }

    @Override // org.eclipse.jetty.http.AbstractC20533d
    /* renamed from: B */
    public int mo5164B() {
        return this.f64194w_.mo5164B();
    }

    @Override // org.eclipse.jetty.http.AbstractC20533d
    /* renamed from: k */
    public void mo5122k(int i) {
        this.f64194w_.mo5122k(i);
    }

    @Override // org.eclipse.jetty.http.AbstractC20533d
    /* renamed from: C */
    public Buffers.Type mo5163C() {
        return this.f64194w_.mo5163C();
    }

    @Override // org.eclipse.jetty.http.AbstractC20533d
    /* renamed from: D */
    public Buffers.Type mo5162D() {
        return this.f64194w_.mo5162D();
    }

    @Override // org.eclipse.jetty.http.AbstractC20533d
    /* renamed from: E */
    public Buffers.Type mo5161E() {
        return this.f64194w_.mo5161E();
    }

    @Override // org.eclipse.jetty.http.AbstractC20533d
    /* renamed from: F */
    public Buffers.Type mo5160F() {
        return this.f64194w_.mo5160F();
    }

    @Override // org.eclipse.jetty.http.AbstractC20533d
    /* renamed from: a */
    public void mo5152a(Buffers buffers) {
        this.f64194w_.mo5152a(buffers);
    }

    @Override // org.eclipse.jetty.http.AbstractC20533d
    /* renamed from: b */
    public void mo5145b(Buffers buffers) {
        this.f64194w_.mo5145b(buffers);
    }

    @Override // org.eclipse.jetty.http.AbstractC20533d
    /* renamed from: G */
    public Buffers mo5159G() {
        return this.f64194w_.mo5159G();
    }

    @Override // org.eclipse.jetty.http.AbstractC20533d
    /* renamed from: H */
    public Buffers mo5158H() {
        return this.f64194w_.mo5158H();
    }

    @Override // org.eclipse.jetty.http.AbstractC20533d
    /* renamed from: l */
    public void mo5120l(int i) {
        this.f64194w_.mo5120l(i);
    }

    @Override // org.eclipse.jetty.http.AbstractC20533d
    /* renamed from: I */
    public int mo5157I() {
        return this.f64194w_.mo5157I();
    }

    public String toString() {
        Object[] objArr = new Object[3];
        objArr[0] = getClass().getSimpleName();
        objArr[1] = mo4606c() == null ? C20975u.f65392a : mo4606c();
        objArr[2] = Integer.valueOf(mo4235ae() <= 0 ? mo4604d() : mo4235ae());
        return String.format("%s@%s:%d", objArr);
    }

    /* renamed from: org.eclipse.jetty.server.a$a */
    /* loaded from: classes.dex */
    private class RunnableC20663a implements Runnable {

        /* renamed from: a */
        int f64198a;

        RunnableC20663a(int i) {
            this.f64198a = 0;
            this.f64198a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            Thread currentThread = Thread.currentThread();
            synchronized (AbstractC20662a.this) {
                if (AbstractC20662a.this.f64168B != null) {
                    AbstractC20662a.this.f64168B[this.f64198a] = currentThread;
                    String name = AbstractC20662a.this.f64168B[this.f64198a].getName();
                    currentThread.setName(name + " Acceptor" + this.f64198a + ConstantUtils.PLACEHOLDER_STR_ONE + AbstractC20662a.this);
                    int priority = currentThread.getPriority();
                    try {
                        currentThread.setPriority(priority - AbstractC20662a.this.f64184q);
                        while (AbstractC20662a.this.isRunning() && AbstractC20662a.this.mo4234af() != null) {
                            try {
                                try {
                                    AbstractC20662a.this.mo4230o(this.f64198a);
                                } catch (EofException e) {
                                    AbstractC20662a.f64166e.mo3390d(e);
                                }
                            } catch (IOException e2) {
                                AbstractC20662a.f64166e.mo3390d(e2);
                            } catch (InterruptedException e3) {
                                AbstractC20662a.f64166e.mo3390d(e3);
                            }
                        }
                        currentThread.setPriority(priority);
                        currentThread.setName(name);
                        synchronized (AbstractC20662a.this) {
                            if (AbstractC20662a.this.f64168B != null) {
                                AbstractC20662a.this.f64168B[this.f64198a] = null;
                            }
                        }
                    } catch (Throwable th) {
                        currentThread.setPriority(priority);
                        currentThread.setName(name);
                        synchronized (AbstractC20662a.this) {
                            if (AbstractC20662a.this.f64168B != null) {
                                AbstractC20662a.this.f64168B[this.f64198a] = null;
                            }
                            throw th;
                        }
                    }
                }
            }
        }
    }

    @Override // org.eclipse.jetty.server.AbstractC20741h
    /* renamed from: K */
    public String mo4632K() {
        if (this.f64173f == null) {
            StringBuilder sb = new StringBuilder();
            sb.append(mo4606c() == null ? C20975u.f65392a : mo4606c());
            sb.append(C16737c.f52579I);
            sb.append(mo4235ae() <= 0 ? mo4604d() : mo4235ae());
            this.f64173f = sb.toString();
        }
        return this.f64173f;
    }

    /* renamed from: k */
    public void m5121k(String str) {
        this.f64173f = str;
    }

    @Override // org.eclipse.jetty.server.AbstractC20741h
    /* renamed from: L */
    public int mo4631L() {
        return (int) this.f64171E.m3192c();
    }

    @Override // org.eclipse.jetty.server.AbstractC20741h
    /* renamed from: M */
    public long mo4630M() {
        return this.f64172F.m3192c();
    }

    @Override // org.eclipse.jetty.server.AbstractC20741h
    /* renamed from: N */
    public int mo4629N() {
        return (int) this.f64170D.m3196f();
    }

    @Override // org.eclipse.jetty.server.AbstractC20741h
    /* renamed from: O */
    public int mo4628O() {
        return (int) this.f64170D.m3197e();
    }

    @Override // org.eclipse.jetty.server.AbstractC20741h
    /* renamed from: P */
    public int mo4627P() {
        return (int) this.f64170D.m3198d();
    }

    @Override // org.eclipse.jetty.server.AbstractC20741h
    /* renamed from: Q */
    public double mo4626Q() {
        return this.f64172F.m3190e();
    }

    @Override // org.eclipse.jetty.server.AbstractC20741h
    /* renamed from: R */
    public long mo4625R() {
        return this.f64172F.m3193b();
    }

    @Override // org.eclipse.jetty.server.AbstractC20741h
    /* renamed from: S */
    public double mo4624S() {
        return this.f64172F.m3188g();
    }

    @Override // org.eclipse.jetty.server.AbstractC20741h
    /* renamed from: T */
    public double mo4623T() {
        return this.f64171E.m3190e();
    }

    @Override // org.eclipse.jetty.server.AbstractC20741h
    /* renamed from: U */
    public int mo4622U() {
        return (int) this.f64171E.m3193b();
    }

    @Override // org.eclipse.jetty.server.AbstractC20741h
    /* renamed from: V */
    public double mo4621V() {
        return this.f64171E.m3188g();
    }

    @Override // org.eclipse.jetty.server.AbstractC20741h
    /* renamed from: W */
    public void mo4620W() {
        m5154a(this.f64169C, -1L, System.currentTimeMillis());
        this.f64171E.m3195a();
        this.f64170D.m3204a();
        this.f64172F.m3195a();
    }

    @Override // org.eclipse.jetty.server.AbstractC20741h
    /* renamed from: c */
    public void mo4605c(boolean z) {
        long j = -1;
        if (!z || this.f64169C.get() == -1) {
            if (f64166e.mo3403b()) {
                AbstractC20904e eVar = f64166e;
                eVar.mo3394c("Statistics on = " + z + " for " + this, new Object[0]);
            }
            mo4620W();
            AtomicLong atomicLong = this.f64169C;
            if (z) {
                j = System.currentTimeMillis();
            }
            atomicLong.set(j);
        }
    }

    @Override // org.eclipse.jetty.server.AbstractC20741h
    /* renamed from: X */
    public boolean mo4619X() {
        return this.f64169C.get() != -1;
    }

    @Override // org.eclipse.jetty.server.AbstractC20741h
    /* renamed from: Y */
    public long mo4618Y() {
        long j = this.f64169C.get();
        if (j != -1) {
            return System.currentTimeMillis() - j;
        }
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m5151a(AbstractC20603m mVar) {
        if (this.f64169C.get() != -1) {
            this.f64170D.m3202b();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m5150a(AbstractC20603m mVar, AbstractC20603m mVar2) {
        this.f64171E.m3194a(mVar instanceof AbstractC20675b ? ((AbstractC20675b) mVar).m5045g() : 0L);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void m5144b(AbstractC20603m mVar) {
        mVar.mo4529f();
        if (this.f64169C.get() != -1) {
            long currentTimeMillis = System.currentTimeMillis() - mVar.mo4523p();
            this.f64171E.m3194a(mVar instanceof AbstractC20675b ? ((AbstractC20675b) mVar).m5045g() : 0);
            this.f64170D.m3200c();
            this.f64172F.m3194a(currentTimeMillis);
        }
    }

    /* renamed from: Z */
    public int m5155Z() {
        return this.f64184q;
    }

    /* renamed from: q */
    public void m5116q(int i) {
        this.f64184q = i;
    }

    /* renamed from: aa */
    public boolean m5148aa() {
        return this.f64167A;
    }

    /* renamed from: d_ */
    public void m5137d_(boolean z) {
        this.f64167A = z;
    }

    @Override // org.eclipse.jetty.server.AbstractC20741h
    /* renamed from: ab */
    public boolean mo4609ab() {
        AbstractC20944d dVar = this.f64175h;
        if (dVar != null) {
            return dVar.isLowOnThreads();
        }
        return this.f64174g.m4003g().isLowOnThreads();
    }

    /* renamed from: a */
    private void m5154a(AtomicLong atomicLong, long j, long j2) {
        long j3 = atomicLong.get();
        while (j != j3 && !atomicLong.compareAndSet(j3, j2)) {
            j3 = atomicLong.get();
        }
    }
}
