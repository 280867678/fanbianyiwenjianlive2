package com.download.library;

import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import com.download.library.DownloadTask;
import java.io.File;
import java.io.Serializable;
import java.util.HashMap;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import p063c.p245l.p246a.C3166d;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.download.library.k */
/* loaded from: classes.dex */
public class C4023k extends AbstractC4038q implements Serializable, Cloneable {

    /* renamed from: u */
    static final String f15044u = "Download-" + C4023k.class.getSimpleName();

    /* renamed from: A */
    protected AbstractC4028m f15045A;

    /* renamed from: N */
    AbstractC4013i f15056N;

    /* renamed from: O */
    Throwable f15057O;

    /* renamed from: S */
    protected C4010h f15061S;

    /* renamed from: w */
    long f15064w;

    /* renamed from: x */
    protected Context f15065x;

    /* renamed from: y */
    protected File f15066y;

    /* renamed from: z */
    protected AbstractC4008f f15067z;

    /* renamed from: v */
    int f15063v = C4043u.m12707r().m12718g();

    /* renamed from: B */
    protected String f15046B = "";

    /* renamed from: C */
    long f15047C = 0;

    /* renamed from: D */
    long f15048D = 0;

    /* renamed from: G */
    long f15049G = 0;

    /* renamed from: H */
    long f15050H = 0;

    /* renamed from: I */
    boolean f15051I = false;

    /* renamed from: J */
    boolean f15052J = true;

    /* renamed from: K */
    int f15053K = 0;

    /* renamed from: L */
    volatile long f15054L = 0;

    /* renamed from: M */
    String f15055M = "";

    /* renamed from: P */
    Lock f15058P = null;

    /* renamed from: Q */
    Condition f15059Q = null;

    /* renamed from: R */
    volatile boolean f15060R = false;

    /* renamed from: T */
    private volatile int f15062T = IjkMediaCodecInfo.RANK_MAX;

    /* renamed from: com.download.library.k$a */
    /* loaded from: classes.dex */
    public class RunnableC4024a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AbstractC4013i f15068a;

        /* renamed from: b */
        final /* synthetic */ C4023k f15069b;

        /* renamed from: c */
        final /* synthetic */ int f15070c;

        RunnableC4024a(AbstractC4013i abstractC4013i, C4023k c4023k, int i) {
            C4023k.this = r1;
            this.f15068a = abstractC4013i;
            this.f15069b = c4023k;
            this.f15070c = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f15068a.onDownloadStatusChanged(this.f15069b.clone(), this.f15070c);
        }
    }

    /* renamed from: A */
    public void m12856A() {
        this.f15063v = -1;
        this.f15105g = null;
        this.f15065x = null;
        this.f15066y = null;
        this.f15103e = false;
        this.f15099a = false;
        this.f15100b = true;
        this.f15101c = 17301633;
        this.f15102d = 17301634;
        this.f15103e = true;
        this.f15104f = true;
        this.f15109k = "";
        this.f15106h = "";
        this.f15108j = "";
        this.f15107i = -1L;
        HashMap<String, String> hashMap = this.f15110l;
        if (hashMap != null) {
            hashMap.clear();
            this.f15110l = null;
        }
        this.f15118t = 3;
        this.f15117s = "";
        this.f15116r = "";
    }

    /* renamed from: A0 */
    public C4023k m12855A0(String str) {
        this.f15109k = str;
        return this;
    }

    /* renamed from: B */
    public void m12854B() {
        this.f15049G = SystemClock.elapsedRealtime();
        m12806w0(1007);
    }

    /* renamed from: B0 */
    public void m12853B0() {
        this.f15049G = SystemClock.elapsedRealtime();
        m12806w0(1005);
    }

    /* renamed from: C */
    public String m12852C() {
        return this.f15046B;
    }

    /* renamed from: C0 */
    public void m12851C0(long j) {
        long j2 = this.f15047C;
        if (j2 == 0) {
            this.f15047C = j;
        } else if (j2 == j) {
        } else {
            this.f15050H += Math.abs(j - this.f15048D);
        }
    }

    /* renamed from: D */
    public Context m12850D() {
        return this.f15065x;
    }

    /* renamed from: E */
    public AbstractC4008f m12849E() {
        return this.f15067z;
    }

    /* renamed from: F */
    public AbstractC4028m m12848F() {
        return this.f15045A;
    }

    /* renamed from: G */
    public File m12847G() {
        return this.f15066y;
    }

    /* renamed from: H */
    public Uri m12846H() {
        return Uri.fromFile(this.f15066y);
    }

    /* renamed from: I */
    public int m12845I() {
        return this.f15063v;
    }

    /* renamed from: J */
    public String m12844J() {
        return this.f15055M;
    }

    /* renamed from: K */
    public synchronized int m12843K() {
        return this.f15062T;
    }

    /* renamed from: L */
    public long m12842L() {
        return this.f15064w;
    }

    /* renamed from: M */
    public long m12841M() {
        long j;
        if (this.f15062T == 1002) {
            if (this.f15047C <= 0) {
                return 0L;
            }
            return (SystemClock.elapsedRealtime() - this.f15047C) - this.f15050H;
        }
        if (this.f15062T != 1006) {
            if (this.f15062T == 1001) {
                long j2 = this.f15048D;
                if (j2 <= 0) {
                    return 0L;
                }
                return (j2 - this.f15047C) - this.f15050H;
            } else if (this.f15062T == 1004 || this.f15062T == 1003) {
                j = this.f15048D;
                return (j - this.f15047C) - this.f15050H;
            } else if (this.f15062T == 1000) {
                long j3 = this.f15048D;
                if (j3 <= 0) {
                    return 0L;
                }
                return (j3 - this.f15047C) - this.f15050H;
            } else if (this.f15062T != 1005 && this.f15062T != 1007) {
                return 0L;
            }
        }
        j = this.f15049G;
        return (j - this.f15047C) - this.f15050H;
    }

    /* renamed from: N */
    public boolean m12840N() {
        return this.f15051I;
    }

    /* renamed from: O */
    public boolean m12839O() {
        return m12843K() == 1004;
    }

    /* renamed from: P */
    public boolean m12838P() {
        return m12843K() == 1003;
    }

    /* renamed from: Q */
    public boolean m12837Q() {
        return m12843K() == 1005;
    }

    /* renamed from: R */
    public boolean m12836R() {
        return this.f15052J;
    }

    /* renamed from: T */
    public boolean m12835T() {
        return m12843K() == 1006;
    }

    /* renamed from: X */
    public void m12834X() {
        this.f15048D = SystemClock.elapsedRealtime();
        this.f15053K = 0;
        m12806w0(1004);
    }

    /* renamed from: Y */
    public void m12833Y() {
        this.f15053K = 0;
    }

    /* renamed from: Z */
    public void m12832Z() {
        this.f15047C = 0L;
        this.f15048D = 0L;
        this.f15049G = 0L;
        this.f15050H = 0L;
    }

    /* renamed from: a0 */
    public C4023k m12831a0(long j) {
        this.f15114p = j;
        return this;
    }

    /* renamed from: b0 */
    public C4023k m12830b0(boolean z) {
        this.f15104f = z;
        return this;
    }

    /* renamed from: c0 */
    public C4023k m12829c0(long j) {
        this.f15113o = j;
        return this;
    }

    public void cancel() {
        this.f15049G = SystemClock.elapsedRealtime();
        m12806w0(1006);
    }

    /* renamed from: d0 */
    public C4023k m12828d0(String str) {
        this.f15106h = str;
        return this;
    }

    /* renamed from: e0 */
    public C4023k m12827e0(long j) {
        this.f15107i = j;
        return this;
    }

    /* renamed from: f0 */
    public C4023k m12826f0(Context context) {
        this.f15065x = context.getApplicationContext();
        return this;
    }

    /* renamed from: g0 */
    protected C4023k m12825g0(AbstractC4008f abstractC4008f) {
        this.f15067z = abstractC4008f;
        return this;
    }

    @Override // com.download.library.AbstractC4038q
    /* renamed from: h */
    public String mo12754h() {
        if (TextUtils.isEmpty(this.f15117s)) {
            String m12728A = C4043u.m12707r().m12728A(this.f15066y);
            this.f15117s = m12728A;
            if (m12728A == null) {
                this.f15117s = "";
            }
        }
        return super.mo12754h();
    }

    /* renamed from: h0 */
    public C4023k m12824h0(C4009g c4009g) {
        m12825g0(c4009g);
        m12821k0(c4009g);
        m12823i0(c4009g);
        return this;
    }

    /* renamed from: i0 */
    void m12823i0(AbstractC4013i abstractC4013i) {
        this.f15056N = abstractC4013i;
    }

    /* renamed from: j0 */
    public C4023k m12822j0(long j) {
        this.f15112n = j;
        return this;
    }

    /* renamed from: k0 */
    protected C4023k m12821k0(AbstractC4028m abstractC4028m) {
        this.f15045A = abstractC4028m;
        return this;
    }

    /* renamed from: l0 */
    public C4023k m12820l0(boolean z) {
        if (z && this.f15066y != null && TextUtils.isEmpty(this.f15046B)) {
            C4043u.m12707r().m12699z(f15044u, "Custom file path, you must specify authority, otherwise the notification should not be turned on. ");
            z = false;
        }
        this.f15100b = z;
        return this;
    }

    /* renamed from: m0 */
    public C4023k m12819m0(String str) {
        this.f15117s = str;
        return this;
    }

    /* renamed from: n0 */
    public C4023k m12818n0(File file) {
        this.f15066y = file;
        return this;
    }

    /* renamed from: o0 */
    public C4023k m12817o0(boolean z) {
        this.f15099a = z;
        return this;
    }

    /* renamed from: p0 */
    public C4023k m12816p0(int i) {
        this.f15101c = i;
        return this;
    }

    /* renamed from: q0 */
    public void m12815q0(long j) {
        this.f15054L = j;
    }

    /* renamed from: r0 */
    public C4023k m12814r0(String str) {
        this.f15108j = str;
        return this;
    }

    /* renamed from: s0 */
    public C4023k m12813s0(boolean z) {
        this.f15103e = z;
        return this;
    }

    /* renamed from: t0 */
    public C4023k m12812t0(boolean z) {
        this.f15115q = z;
        return this;
    }

    /* renamed from: u */
    public void m12811u() {
        Lock lock = this.f15058P;
        if (lock == null) {
            return;
        }
        lock.lock();
        try {
            this.f15059Q.signalAll();
        } finally {
            this.f15058P.unlock();
        }
    }

    /* renamed from: u0 */
    public void m12810u0(String str) {
        this.f15055M = str;
    }

    /* renamed from: v */
    public C4023k m12809v() {
        this.f15111m = true;
        if (this.f15066y != null && TextUtils.isEmpty(this.f15046B)) {
            C4043u.m12707r().m12699z(f15044u, "Custom file path, you must specify authority, otherwise the auto open should be closed. ");
            this.f15111m = false;
        }
        return this;
    }

    /* renamed from: v0 */
    public C4023k m12808v0(int i) {
        if (i > 5) {
            i = 5;
        }
        if (i < 0) {
            i = 0;
        }
        this.f15118t = i;
        return this;
    }

    /* renamed from: w */
    public C4023k clone() {
        try {
            C4023k c4023k = new C4023k();
            m12761a(c4023k);
            return c4023k;
        } catch (Throwable th) {
            th.printStackTrace();
            return new C4023k();
        }
    }

    /* renamed from: w0 */
    public synchronized void m12806w0(@DownloadTask.DownloadTaskStatus int i) {
        this.f15062T = i;
        AbstractC4013i abstractC4013i = this.f15056N;
        if (abstractC4013i != null) {
            C3166d.m14907a().m14913g(new RunnableC4024a(abstractC4013i, this, i));
        }
    }

    /* renamed from: x */
    public C4023k m12805x() {
        this.f15111m = false;
        return this;
    }

    /* renamed from: x0 */
    public void m12804x0(Throwable th) {
        this.f15057O = th;
    }

    /* renamed from: y */
    public void m12803y() {
        this.f15049G = SystemClock.elapsedRealtime();
    }

    /* renamed from: y0 */
    public void m12802y0(long j) {
        this.f15064w = j;
    }

    /* renamed from: z */
    public void m12801z() {
        C4010h c4010h = this.f15061S;
        if (c4010h != null) {
            c4010h.m12884i(this);
        } else {
            Context applicationContext = m12850D().getApplicationContext();
            if (applicationContext != null && m12746q()) {
                C4010h c4010h2 = new C4010h(applicationContext, m12845I());
                this.f15061S = c4010h2;
                c4010h2.m12884i(this);
            }
        }
        C4010h c4010h3 = this.f15061S;
        if (c4010h3 != null) {
            c4010h3.m12879n();
        }
    }

    /* renamed from: z0 */
    public C4023k m12800z0(String str) {
        this.f15105g = str;
        return this;
    }
}
