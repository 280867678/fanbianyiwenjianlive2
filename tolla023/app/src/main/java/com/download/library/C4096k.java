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
import p063c.p249m.p250a.C3195d;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.download.library.k */
/* loaded from: classes.dex */
public class C4096k extends AbstractC4111q implements Serializable, Cloneable {

    /* renamed from: u */
    static final String f15217u = "Download-" + C4096k.class.getSimpleName();

    /* renamed from: A */
    protected AbstractC4101m f15218A;

    /* renamed from: N */
    AbstractC4086i f15229N;

    /* renamed from: O */
    Throwable f15230O;

    /* renamed from: S */
    protected C4083h f15234S;

    /* renamed from: w */
    long f15237w;

    /* renamed from: x */
    protected Context f15238x;

    /* renamed from: y */
    protected File f15239y;

    /* renamed from: z */
    protected AbstractC4081f f15240z;

    /* renamed from: v */
    int f15236v = C4116u.m13618r().m13629g();

    /* renamed from: B */
    protected String f15219B = "";

    /* renamed from: C */
    long f15220C = 0;

    /* renamed from: D */
    long f15221D = 0;

    /* renamed from: G */
    long f15222G = 0;

    /* renamed from: H */
    long f15223H = 0;

    /* renamed from: I */
    boolean f15224I = false;

    /* renamed from: J */
    boolean f15225J = true;

    /* renamed from: K */
    int f15226K = 0;

    /* renamed from: L */
    volatile long f15227L = 0;

    /* renamed from: M */
    String f15228M = "";

    /* renamed from: P */
    Lock f15231P = null;

    /* renamed from: Q */
    Condition f15232Q = null;

    /* renamed from: R */
    volatile boolean f15233R = false;

    /* renamed from: T */
    private volatile int f15235T = IjkMediaCodecInfo.RANK_MAX;

    /* renamed from: com.download.library.k$a */
    /* loaded from: classes.dex */
    public class RunnableC4097a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AbstractC4086i f15241a;

        /* renamed from: b */
        final /* synthetic */ C4096k f15242b;

        /* renamed from: c */
        final /* synthetic */ int f15243c;

        RunnableC4097a(AbstractC4086i abstractC4086i, C4096k c4096k, int i) {
            C4096k.this = r1;
            this.f15241a = abstractC4086i;
            this.f15242b = c4096k;
            this.f15243c = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f15241a.onDownloadStatusChanged(this.f15242b.clone(), this.f15243c);
        }
    }

    /* renamed from: A */
    public void m13767A() {
        this.f15236v = -1;
        this.f15278g = null;
        this.f15238x = null;
        this.f15239y = null;
        this.f15276e = false;
        this.f15272a = false;
        this.f15273b = true;
        this.f15274c = 17301633;
        this.f15275d = 17301634;
        this.f15276e = true;
        this.f15277f = true;
        this.f15282k = "";
        this.f15279h = "";
        this.f15281j = "";
        this.f15280i = -1L;
        HashMap<String, String> hashMap = this.f15283l;
        if (hashMap != null) {
            hashMap.clear();
            this.f15283l = null;
        }
        this.f15291t = 3;
        this.f15290s = "";
        this.f15289r = "";
    }

    /* renamed from: A0 */
    public C4096k m13766A0(String str) {
        this.f15282k = str;
        return this;
    }

    /* renamed from: B */
    public void m13765B() {
        this.f15222G = SystemClock.elapsedRealtime();
        m13717w0(1007);
    }

    /* renamed from: B0 */
    public void m13764B0() {
        this.f15222G = SystemClock.elapsedRealtime();
        m13717w0(1005);
    }

    /* renamed from: C */
    public String m13763C() {
        return this.f15219B;
    }

    /* renamed from: C0 */
    public void m13762C0(long j) {
        long j2 = this.f15220C;
        if (j2 == 0) {
            this.f15220C = j;
        } else if (j2 == j) {
        } else {
            this.f15223H += Math.abs(j - this.f15221D);
        }
    }

    /* renamed from: D */
    public Context m13761D() {
        return this.f15238x;
    }

    /* renamed from: E */
    public AbstractC4081f m13760E() {
        return this.f15240z;
    }

    /* renamed from: F */
    public AbstractC4101m m13759F() {
        return this.f15218A;
    }

    /* renamed from: G */
    public File m13758G() {
        return this.f15239y;
    }

    /* renamed from: H */
    public Uri m13757H() {
        return Uri.fromFile(this.f15239y);
    }

    /* renamed from: I */
    public int m13756I() {
        return this.f15236v;
    }

    /* renamed from: J */
    public String m13755J() {
        return this.f15228M;
    }

    /* renamed from: K */
    public synchronized int m13754K() {
        return this.f15235T;
    }

    /* renamed from: L */
    public long m13753L() {
        return this.f15237w;
    }

    /* renamed from: M */
    public long m13752M() {
        long j;
        if (this.f15235T == 1002) {
            if (this.f15220C <= 0) {
                return 0L;
            }
            return (SystemClock.elapsedRealtime() - this.f15220C) - this.f15223H;
        }
        if (this.f15235T != 1006) {
            if (this.f15235T == 1001) {
                long j2 = this.f15221D;
                if (j2 <= 0) {
                    return 0L;
                }
                return (j2 - this.f15220C) - this.f15223H;
            } else if (this.f15235T == 1004 || this.f15235T == 1003) {
                j = this.f15221D;
                return (j - this.f15220C) - this.f15223H;
            } else if (this.f15235T == 1000) {
                long j3 = this.f15221D;
                if (j3 <= 0) {
                    return 0L;
                }
                return (j3 - this.f15220C) - this.f15223H;
            } else if (this.f15235T != 1005 && this.f15235T != 1007) {
                return 0L;
            }
        }
        j = this.f15222G;
        return (j - this.f15220C) - this.f15223H;
    }

    /* renamed from: N */
    public boolean m13751N() {
        return this.f15224I;
    }

    /* renamed from: O */
    public boolean m13750O() {
        return m13754K() == 1004;
    }

    /* renamed from: P */
    public boolean m13749P() {
        return m13754K() == 1003;
    }

    /* renamed from: Q */
    public boolean m13748Q() {
        return m13754K() == 1005;
    }

    /* renamed from: R */
    public boolean m13747R() {
        return this.f15225J;
    }

    /* renamed from: T */
    public boolean m13746T() {
        return m13754K() == 1006;
    }

    /* renamed from: X */
    public void m13745X() {
        this.f15221D = SystemClock.elapsedRealtime();
        this.f15226K = 0;
        m13717w0(1004);
    }

    /* renamed from: Y */
    public void m13744Y() {
        this.f15226K = 0;
    }

    /* renamed from: Z */
    public void m13743Z() {
        this.f15220C = 0L;
        this.f15221D = 0L;
        this.f15222G = 0L;
        this.f15223H = 0L;
    }

    /* renamed from: a0 */
    public C4096k m13742a0(long j) {
        this.f15287p = j;
        return this;
    }

    /* renamed from: b0 */
    public C4096k m13741b0(boolean z) {
        this.f15277f = z;
        return this;
    }

    /* renamed from: c0 */
    public C4096k m13740c0(long j) {
        this.f15286o = j;
        return this;
    }

    public void cancel() {
        this.f15222G = SystemClock.elapsedRealtime();
        m13717w0(1006);
    }

    /* renamed from: d0 */
    public C4096k m13739d0(String str) {
        this.f15279h = str;
        return this;
    }

    /* renamed from: e0 */
    public C4096k m13738e0(long j) {
        this.f15280i = j;
        return this;
    }

    /* renamed from: f0 */
    public C4096k m13737f0(Context context) {
        this.f15238x = context.getApplicationContext();
        return this;
    }

    /* renamed from: g0 */
    protected C4096k m13736g0(AbstractC4081f abstractC4081f) {
        this.f15240z = abstractC4081f;
        return this;
    }

    @Override // com.download.library.AbstractC4111q
    /* renamed from: h */
    public String mo13665h() {
        if (TextUtils.isEmpty(this.f15290s)) {
            String m13639A = C4116u.m13618r().m13639A(this.f15239y);
            this.f15290s = m13639A;
            if (m13639A == null) {
                this.f15290s = "";
            }
        }
        return super.mo13665h();
    }

    /* renamed from: h0 */
    public C4096k m13735h0(C4082g c4082g) {
        m13736g0(c4082g);
        m13732k0(c4082g);
        m13734i0(c4082g);
        return this;
    }

    /* renamed from: i0 */
    void m13734i0(AbstractC4086i abstractC4086i) {
        this.f15229N = abstractC4086i;
    }

    /* renamed from: j0 */
    public C4096k m13733j0(long j) {
        this.f15285n = j;
        return this;
    }

    /* renamed from: k0 */
    protected C4096k m13732k0(AbstractC4101m abstractC4101m) {
        this.f15218A = abstractC4101m;
        return this;
    }

    /* renamed from: l0 */
    public C4096k m13731l0(boolean z) {
        if (z && this.f15239y != null && TextUtils.isEmpty(this.f15219B)) {
            C4116u.m13618r().m13610z(f15217u, "Custom file path, you must specify authority, otherwise the notification should not be turned on. ");
            z = false;
        }
        this.f15273b = z;
        return this;
    }

    /* renamed from: m0 */
    public C4096k m13730m0(String str) {
        this.f15290s = str;
        return this;
    }

    /* renamed from: n0 */
    public C4096k m13729n0(File file) {
        this.f15239y = file;
        return this;
    }

    /* renamed from: o0 */
    public C4096k m13728o0(boolean z) {
        this.f15272a = z;
        return this;
    }

    /* renamed from: p0 */
    public C4096k m13727p0(int i) {
        this.f15274c = i;
        return this;
    }

    /* renamed from: q0 */
    public void m13726q0(long j) {
        this.f15227L = j;
    }

    /* renamed from: r0 */
    public C4096k m13725r0(String str) {
        this.f15281j = str;
        return this;
    }

    /* renamed from: s0 */
    public C4096k m13724s0(boolean z) {
        this.f15276e = z;
        return this;
    }

    /* renamed from: t0 */
    public C4096k m13723t0(boolean z) {
        this.f15288q = z;
        return this;
    }

    /* renamed from: u */
    public void m13722u() {
        Lock lock = this.f15231P;
        if (lock == null) {
            return;
        }
        lock.lock();
        try {
            this.f15232Q.signalAll();
        } finally {
            this.f15231P.unlock();
        }
    }

    /* renamed from: u0 */
    public void m13721u0(String str) {
        this.f15228M = str;
    }

    /* renamed from: v */
    public C4096k m13720v() {
        this.f15284m = true;
        if (this.f15239y != null && TextUtils.isEmpty(this.f15219B)) {
            C4116u.m13618r().m13610z(f15217u, "Custom file path, you must specify authority, otherwise the auto open should be closed. ");
            this.f15284m = false;
        }
        return this;
    }

    /* renamed from: v0 */
    public C4096k m13719v0(int i) {
        if (i > 5) {
            i = 5;
        }
        if (i < 0) {
            i = 0;
        }
        this.f15291t = i;
        return this;
    }

    /* renamed from: w */
    public C4096k clone() {
        try {
            C4096k c4096k = new C4096k();
            m13672a(c4096k);
            return c4096k;
        } catch (Throwable th) {
            th.printStackTrace();
            return new C4096k();
        }
    }

    /* renamed from: w0 */
    public synchronized void m13717w0(@DownloadTask.DownloadTaskStatus int i) {
        this.f15235T = i;
        AbstractC4086i abstractC4086i = this.f15229N;
        if (abstractC4086i != null) {
            C3195d.m15894a().m15900g(new RunnableC4097a(abstractC4086i, this, i));
        }
    }

    /* renamed from: x */
    public C4096k m13716x() {
        this.f15284m = false;
        return this;
    }

    /* renamed from: x0 */
    public void m13715x0(Throwable th) {
        this.f15230O = th;
    }

    /* renamed from: y */
    public void m13714y() {
        this.f15222G = SystemClock.elapsedRealtime();
    }

    /* renamed from: y0 */
    public void m13713y0(long j) {
        this.f15237w = j;
    }

    /* renamed from: z */
    public void m13712z() {
        C4083h c4083h = this.f15234S;
        if (c4083h != null) {
            c4083h.m13795i(this);
        } else {
            Context applicationContext = m13761D().getApplicationContext();
            if (applicationContext != null && m13657q()) {
                C4083h c4083h2 = new C4083h(applicationContext, m13756I());
                this.f15234S = c4083h2;
                c4083h2.m13795i(this);
            }
        }
        C4083h c4083h3 = this.f15234S;
        if (c4083h3 != null) {
            c4083h3.m13790n();
        }
    }

    /* renamed from: z0 */
    public C4096k m13711z0(String str) {
        this.f15278g = str;
        return this;
    }
}
