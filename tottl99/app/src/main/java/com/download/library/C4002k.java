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
import p063c.p245l.p246a.C3148d;
import p485tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.download.library.k */
/* loaded from: classes.dex */
public class C4002k extends AbstractC4017q implements Serializable, Cloneable {

    /* renamed from: u */
    static final String f15033u = "Download-" + C4002k.class.getSimpleName();

    /* renamed from: A */
    protected AbstractC4007m f15034A;

    /* renamed from: N */
    AbstractC3992i f15045N;

    /* renamed from: O */
    Throwable f15046O;

    /* renamed from: S */
    protected C3989h f15050S;

    /* renamed from: w */
    long f15053w;

    /* renamed from: x */
    protected Context f15054x;

    /* renamed from: y */
    protected File f15055y;

    /* renamed from: z */
    protected AbstractC3987f f15056z;

    /* renamed from: v */
    int f15052v = C4022u.m17689r().mo14359g();

    /* renamed from: B */
    protected String f15035B = "";

    /* renamed from: C */
    long f15036C = 0;

    /* renamed from: D */
    long f15037D = 0;

    /* renamed from: G */
    long f15038G = 0;

    /* renamed from: H */
    long f15039H = 0;

    /* renamed from: I */
    boolean f15040I = false;

    /* renamed from: J */
    boolean f15041J = true;

    /* renamed from: K */
    int f15042K = 0;

    /* renamed from: L */
    volatile long f15043L = 0;

    /* renamed from: M */
    String f15044M = "";

    /* renamed from: P */
    Lock f15047P = null;

    /* renamed from: Q */
    Condition f15048Q = null;

    /* renamed from: R */
    volatile boolean f15049R = false;

    /* renamed from: T */
    private volatile int f15051T = IjkMediaCodecInfo.RANK_MAX;

    /* renamed from: com.download.library.k$a */
    /* loaded from: classes.dex */
    public class RunnableC4003a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AbstractC3992i f15057a;

        /* renamed from: b */
        final /* synthetic */ C4002k f15058b;

        /* renamed from: c */
        final /* synthetic */ int f15059c;

        RunnableC4003a(AbstractC3992i abstractC3992i, C4002k c4002k, int i) {
            C4002k.this = r1;
            this.f15057a = abstractC3992i;
            this.f15058b = c4002k;
            this.f15059c = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f15057a.onDownloadStatusChanged(this.f15058b.clone(), this.f15059c);
        }
    }

    /* renamed from: A */
    public void mo14246A() {
        this.f15052v = -1;
        this.f15094g = null;
        this.f15054x = null;
        this.f15055y = null;
        this.f15092e = false;
        this.f15088a = false;
        this.f15089b = true;
        this.f15090c = 17301633;
        this.f15091d = 17301634;
        this.f15092e = true;
        this.f15093f = true;
        this.f15098k = "";
        this.f15095h = "";
        this.f15097j = "";
        this.f15096i = -1L;
        HashMap<String, String> hashMap = this.f15099l;
        if (hashMap != null) {
            hashMap.clear();
            this.f15099l = null;
        }
        this.f15107t = 3;
        this.f15106s = "";
        this.f15105r = "";
    }

    /* renamed from: A0 */
    public C4002k mo14247A0(String str) {
        this.f15098k = str;
        return this;
    }

    /* renamed from: B */
    public void mo14248B() {
        this.f15038G = SystemClock.elapsedRealtime();
        mo14299w0(1007);
    }

    /* renamed from: B0 */
    public void mo14249B0() {
        this.f15038G = SystemClock.elapsedRealtime();
        mo14299w0(1005);
    }

    /* renamed from: C */
    public String mo14250C() {
        return this.f15035B;
    }

    /* renamed from: C0 */
    public void mo14251C0(long j) {
        long j2 = this.f15036C;
        if (j2 == 0) {
            this.f15036C = j;
        } else if (j2 == j) {
        } else {
            this.f15039H += Math.abs(j - this.f15037D);
        }
    }

    /* renamed from: D */
    public Context mo14252D() {
        return this.f15054x;
    }

    /* renamed from: E */
    public AbstractC3987f mo14253E() {
        return this.f15056z;
    }

    /* renamed from: F */
    public AbstractC4007m mo14254F() {
        return this.f15034A;
    }

    /* renamed from: G */
    public File mo14255G() {
        return this.f15055y;
    }

    /* renamed from: H */
    public Uri mo14256H() {
        return Uri.fromFile(this.f15055y);
    }

    /* renamed from: I */
    public int mo14257I() {
        return this.f15052v;
    }

    /* renamed from: J */
    public String mo14258J() {
        return this.f15044M;
    }

    /* renamed from: K */
    public synchronized int mo14259K() {
        return this.f15051T;
    }

    /* renamed from: L */
    public long mo14260L() {
        return this.f15053w;
    }

    /* renamed from: M */
    public long mo14261M() {
        long j;
        if (this.f15051T == 1002) {
            if (this.f15036C <= 0) {
                return 0L;
            }
            return (SystemClock.elapsedRealtime() - this.f15036C) - this.f15039H;
        }
        if (this.f15051T != 1006) {
            if (this.f15051T == 1001) {
                long j2 = this.f15037D;
                if (j2 <= 0) {
                    return 0L;
                }
                return (j2 - this.f15036C) - this.f15039H;
            } else if (this.f15051T == 1004 || this.f15051T == 1003) {
                j = this.f15037D;
                return (j - this.f15036C) - this.f15039H;
            } else if (this.f15051T == 1000) {
                long j3 = this.f15037D;
                if (j3 <= 0) {
                    return 0L;
                }
                return (j3 - this.f15036C) - this.f15039H;
            } else if (this.f15051T != 1005 && this.f15051T != 1007) {
                return 0L;
            }
        }
        j = this.f15038G;
        return (j - this.f15036C) - this.f15039H;
    }

    /* renamed from: N */
    public boolean mo14262N() {
        return this.f15040I;
    }

    /* renamed from: O */
    public boolean mo14263O() {
        return mo14259K() == 1004;
    }

    /* renamed from: P */
    public boolean mo14264P() {
        return mo14259K() == 1003;
    }

    /* renamed from: Q */
    public boolean mo14265Q() {
        return mo14259K() == 1005;
    }

    /* renamed from: R */
    public boolean mo14266R() {
        return this.f15041J;
    }

    /* renamed from: T */
    public boolean mo14267T() {
        return mo14259K() == 1006;
    }

    /* renamed from: X */
    public void mo14268X() {
        this.f15037D = SystemClock.elapsedRealtime();
        this.f15042K = 0;
        mo14299w0(1004);
    }

    /* renamed from: Y */
    public void mo14269Y() {
        this.f15042K = 0;
    }

    /* renamed from: Z */
    public void mo14270Z() {
        this.f15036C = 0L;
        this.f15037D = 0L;
        this.f15038G = 0L;
        this.f15039H = 0L;
    }

    /* renamed from: a0 */
    public C4002k mo14271a0(long j) {
        this.f15103p = j;
        return this;
    }

    /* renamed from: b0 */
    public C4002k mo14272b0(boolean z) {
        this.f15093f = z;
        return this;
    }

    /* renamed from: c0 */
    public C4002k mo14273c0(long j) {
        this.f15102o = j;
        return this;
    }

    public void cancel() {
        this.f15038G = SystemClock.elapsedRealtime();
        mo14299w0(1006);
    }

    /* renamed from: d0 */
    public C4002k mo14276d0(String str) {
        this.f15095h = str;
        return this;
    }

    /* renamed from: e0 */
    public C4002k mo14277e0(long j) {
        this.f15096i = j;
        return this;
    }

    /* renamed from: f0 */
    public C4002k mo14278f0(Context context) {
        this.f15054x = context.getApplicationContext();
        return this;
    }

    /* renamed from: g0 */
    protected C4002k mo14279g0(AbstractC3987f abstractC3987f) {
        this.f15056z = abstractC3987f;
        return this;
    }

    @Override // com.download.library.AbstractC4017q
    /* renamed from: h */
    public String mo14280h() {
        if (TextUtils.isEmpty(this.f15106s)) {
            String mo14350A = C4022u.m17689r().mo14350A(this.f15055y);
            this.f15106s = mo14350A;
            if (mo14350A == null) {
                this.f15106s = "";
            }
        }
        return super.mo14280h();
    }

    /* renamed from: h0 */
    public C4002k mo14281h0(C3988g c3988g) {
        mo14279g0(c3988g);
        mo14284k0(c3988g);
        mo14282i0(c3988g);
        return this;
    }

    /* renamed from: i0 */
    void mo14282i0(AbstractC3992i abstractC3992i) {
        this.f15045N = abstractC3992i;
    }

    /* renamed from: j0 */
    public C4002k mo14283j0(long j) {
        this.f15101n = j;
        return this;
    }

    /* renamed from: k0 */
    protected C4002k mo14284k0(AbstractC4007m abstractC4007m) {
        this.f15034A = abstractC4007m;
        return this;
    }

    /* renamed from: l0 */
    public C4002k mo14285l0(boolean z) {
        if (z && this.f15055y != null && TextUtils.isEmpty(this.f15035B)) {
            C4022u.m17689r().mo14376z(f15033u, "Custom file path, you must specify authority, otherwise the notification should not be turned on. ");
            z = false;
        }
        this.f15089b = z;
        return this;
    }

    /* renamed from: m0 */
    public C4002k mo14286m0(String str) {
        this.f15106s = str;
        return this;
    }

    /* renamed from: n0 */
    public C4002k mo14287n0(File file) {
        this.f15055y = file;
        return this;
    }

    /* renamed from: o0 */
    public C4002k mo14288o0(boolean z) {
        this.f15088a = z;
        return this;
    }

    /* renamed from: p0 */
    public C4002k mo14289p0(int i) {
        this.f15090c = i;
        return this;
    }

    /* renamed from: q0 */
    public void mo14290q0(long j) {
        this.f15043L = j;
    }

    /* renamed from: r0 */
    public C4002k mo14291r0(String str) {
        this.f15097j = str;
        return this;
    }

    /* renamed from: s0 */
    public C4002k mo14292s0(boolean z) {
        this.f15092e = z;
        return this;
    }

    /* renamed from: t0 */
    public C4002k mo14293t0(boolean z) {
        this.f15104q = z;
        return this;
    }

    /* renamed from: u */
    public void mo14294u() {
        Lock lock = this.f15047P;
        if (lock == null) {
            return;
        }
        lock.lock();
        try {
            this.f15048Q.signalAll();
        } finally {
            this.f15047P.unlock();
        }
    }

    /* renamed from: u0 */
    public void mo14295u0(String str) {
        this.f15044M = str;
    }

    /* renamed from: v */
    public C4002k mo14296v() {
        this.f15100m = true;
        if (this.f15055y != null && TextUtils.isEmpty(this.f15035B)) {
            C4022u.m17689r().mo14376z(f15033u, "Custom file path, you must specify authority, otherwise the auto open should be closed. ");
            this.f15100m = false;
        }
        return this;
    }

    /* renamed from: v0 */
    public C4002k mo14297v0(int i) {
        if (i > 5) {
            i = 5;
        }
        if (i < 0) {
            i = 0;
        }
        this.f15107t = i;
        return this;
    }

    /* renamed from: w */
    public C4002k clone() {
        try {
            C4002k c4002k = new C4002k();
            mo14321a(c4002k);
            return c4002k;
        } catch (Throwable th) {
            th.printStackTrace();
            return new C4002k();
        }
    }

    /* renamed from: w0 */
    public synchronized void mo14299w0(@DownloadTask.DownloadTaskStatus int i) {
        this.f15051T = i;
        AbstractC3992i abstractC3992i = this.f15045N;
        if (abstractC3992i != null) {
            C3148d.m14869a().mo10612g(new RunnableC4003a(abstractC3992i, this, i));
        }
    }

    /* renamed from: x */
    public C4002k mo14300x() {
        this.f15100m = false;
        return this;
    }

    /* renamed from: x0 */
    public void mo14301x0(Throwable th) {
        this.f15046O = th;
    }

    /* renamed from: y */
    public void mo14302y() {
        this.f15038G = SystemClock.elapsedRealtime();
    }

    /* renamed from: y0 */
    public void mo14303y0(long j) {
        this.f15053w = j;
    }

    /* renamed from: z */
    public void mo14304z() {
        C3989h c3989h = this.f15050S;
        if (c3989h != null) {
            c3989h.mo14224i(this);
        } else {
            Context applicationContext = mo14252D().getApplicationContext();
            if (applicationContext != null && mo14335q()) {
                C3989h c3989h2 = new C3989h(applicationContext, mo14257I());
                this.f15050S = c3989h2;
                c3989h2.mo14224i(this);
            }
        }
        C3989h c3989h3 = this.f15050S;
        if (c3989h3 != null) {
            c3989h3.mo14229n();
        }
    }

    /* renamed from: z0 */
    public C4002k mo14305z0(String str) {
        this.f15094g = str;
        return this;
    }
}
