package p063c.p118i.p119a.p120a;

import com.arialyy.aria.util.BufferedRandomAccessFile;
import com.google.android.exoplayer2.upstream.AbstractC4489f;
import com.google.android.exoplayer2.upstream.C4561s;
import p063c.p118i.p119a.p120a.p151m2.C2247s0;
import p063c.p118i.p119a.p120a.p164o2.AbstractC2399h;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p119a.p120a.p165p2.C2467u;

/* renamed from: c.i.a.a.m0 */
/* loaded from: classes.dex */
public class C2182m0 implements AbstractC2526z0 {

    /* renamed from: a */
    private final C4561s f9383a;

    /* renamed from: b */
    private final long f9384b;

    /* renamed from: c */
    private final long f9385c;

    /* renamed from: d */
    private final long f9386d;

    /* renamed from: e */
    private final long f9387e;

    /* renamed from: f */
    private final int f9388f;

    /* renamed from: g */
    private final boolean f9389g;

    /* renamed from: h */
    private final long f9390h;

    /* renamed from: i */
    private final boolean f9391i;

    /* renamed from: j */
    private int f9392j;

    /* renamed from: k */
    private boolean f9393k;

    public C2182m0() {
        this(new C4561s(true, BufferedRandomAccessFile.BuffSz_), 50000, 50000, 2500, 5000, -1, false, 0, false);
    }

    protected C2182m0(C4561s c4561s, int i, int i2, int i3, int i4, int i5, boolean z, int i6, boolean z2) {
        m10400i(i3, 0, "bufferForPlaybackMs", "0");
        m10400i(i4, 0, "bufferForPlaybackAfterRebufferMs", "0");
        m10400i(i, i3, "minBufferMs", "bufferForPlaybackMs");
        m10400i(i, i4, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        m10400i(i2, i, "maxBufferMs", "minBufferMs");
        m10400i(i6, 0, "backBufferDurationMs", "0");
        this.f9383a = c4561s;
        this.f9384b = C1838i0.m8817c(i);
        this.f9385c = C1838i0.m8817c(i2);
        this.f9386d = C1838i0.m8817c(i3);
        this.f9387e = C1838i0.m8817c(i4);
        this.f9388f = i5;
        this.f9392j = i5 == -1 ? 13107200 : i5;
        this.f9389g = z;
        this.f9390h = C1838i0.m8817c(i6);
        this.f9391i = z2;
    }

    /* renamed from: i */
    private static void m10400i(int i, int i2, String str, String str2) {
        boolean z = i >= i2;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 21 + String.valueOf(str2).length());
        sb.append(str);
        sb.append(" cannot be less than ");
        sb.append(str2);
        C2427f.m11763b(z, sb.toString());
    }

    /* renamed from: k */
    private static int m10401k(int i) {
        if (i != 0) {
            if (i == 1) {
                return 13107200;
            }
            if (i == 2) {
                return 131072000;
            }
            if (i == 3 || i == 5 || i == 6) {
                return 131072;
            }
            if (i != 7) {
                throw new IllegalArgumentException();
            }
            return 0;
        }
        return 144310272;
    }

    /* renamed from: l */
    private void m10402l(boolean z) {
        int i = this.f9388f;
        if (i == -1) {
            i = 13107200;
        }
        this.f9392j = i;
        this.f9393k = false;
        if (z) {
            this.f9383a.mo15878g();
        }
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2526z0
    /* renamed from: a */
    public boolean mo8217a() {
        return this.f9391i;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2526z0
    /* renamed from: b */
    public long mo8218b() {
        return this.f9390h;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2526z0
    /* renamed from: c */
    public void mo8219c(AbstractC2479q1[] abstractC2479q1Arr, C2247s0 c2247s0, AbstractC2399h[] abstractC2399hArr) {
        int i = this.f9388f;
        if (i == -1) {
            i = mo8225j(abstractC2479q1Arr, abstractC2399hArr);
        }
        this.f9392j = i;
        this.f9383a.mo15879h(i);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2526z0
    /* renamed from: d */
    public void mo8220d() {
        m10402l(true);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2526z0
    /* renamed from: e */
    public boolean mo8221e(long j, float f, boolean z, long j2) {
        long m11949b0 = C2458p0.m11949b0(j, f);
        long j3 = z ? this.f9387e : this.f9386d;
        if (j2 != -9223372036854775807L) {
            j3 = Math.min(j2 / 2, j3);
        }
        return j3 <= 0 || m11949b0 >= j3 || (!this.f9389g && this.f9383a.mo15877f() >= this.f9392j);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2526z0
    /* renamed from: f */
    public boolean mo8222f(long j, long j2, float f) {
        boolean z = true;
        boolean z2 = this.f9383a.mo15877f() >= this.f9392j;
        long j3 = this.f9384b;
        if (f > 1.0f) {
            j3 = Math.min(C2458p0.m11934U(j3, f), this.f9385c);
        }
        if (j2 < Math.max(j3, 500000L)) {
            if (!this.f9389g && z2) {
                z = false;
            }
            this.f9393k = z;
            if (!z && j2 < 500000) {
                C2467u.m12054h("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
            }
        } else if (j2 >= this.f9385c || z2) {
            this.f9393k = false;
        }
        return this.f9393k;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2526z0
    /* renamed from: g */
    public AbstractC4489f mo8223g() {
        return this.f9383a;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2526z0
    /* renamed from: h */
    public void mo8224h() {
        m10402l(true);
    }

    /* renamed from: j */
    protected int mo8225j(AbstractC2479q1[] abstractC2479q1Arr, AbstractC2399h[] abstractC2399hArr) {
        int i = 0;
        for (int i2 = 0; i2 < abstractC2479q1Arr.length; i2++) {
            if (abstractC2399hArr[i2] != null) {
                i += m10401k(abstractC2479q1Arr[i2].getTrackType());
            }
        }
        return Math.max(13107200, i);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2526z0
    public void onPrepared() {
        m10402l(false);
    }
}
