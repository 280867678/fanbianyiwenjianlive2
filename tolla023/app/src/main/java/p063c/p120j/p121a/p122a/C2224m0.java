package p063c.p120j.p121a.p122a;

import com.arialyy.aria.util.BufferedRandomAccessFile;
import com.google.android.exoplayer2.upstream.AbstractC4584f;
import com.google.android.exoplayer2.upstream.C4656s;
import p063c.p120j.p121a.p122a.p153m2.C2289s0;
import p063c.p120j.p121a.p122a.p166o2.AbstractC2441h;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p121a.p122a.p167p2.C2509u;

/* renamed from: c.j.a.a.m0 */
/* loaded from: classes.dex */
public class C2224m0 implements AbstractC2568z0 {

    /* renamed from: a */
    private final C4656s f9417a;

    /* renamed from: b */
    private final long f9418b;

    /* renamed from: c */
    private final long f9419c;

    /* renamed from: d */
    private final long f9420d;

    /* renamed from: e */
    private final long f9421e;

    /* renamed from: f */
    private final int f9422f;

    /* renamed from: g */
    private final boolean f9423g;

    /* renamed from: h */
    private final long f9424h;

    /* renamed from: i */
    private final boolean f9425i;

    /* renamed from: j */
    private int f9426j;

    /* renamed from: k */
    private boolean f9427k;

    public C2224m0() {
        this(new C4656s(true, BufferedRandomAccessFile.BuffSz_), 50000, 50000, 2500, 5000, -1, false, 0, false);
    }

    protected C2224m0(C4656s c4656s, int i, int i2, int i3, int i4, int i5, boolean z, int i6, boolean z2) {
        m19492i(i3, 0, "bufferForPlaybackMs", "0");
        m19492i(i4, 0, "bufferForPlaybackAfterRebufferMs", "0");
        m19492i(i, i3, "minBufferMs", "bufferForPlaybackMs");
        m19492i(i, i4, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        m19492i(i2, i, "maxBufferMs", "minBufferMs");
        m19492i(i6, 0, "backBufferDurationMs", "0");
        this.f9417a = c4656s;
        this.f9418b = C1880i0.m20606c(i);
        this.f9419c = C1880i0.m20606c(i2);
        this.f9420d = C1880i0.m20606c(i3);
        this.f9421e = C1880i0.m20606c(i4);
        this.f9422f = i5;
        this.f9426j = i5 == -1 ? 13107200 : i5;
        this.f9423g = z;
        this.f9424h = C1880i0.m20606c(i6);
        this.f9425i = z2;
    }

    /* renamed from: i */
    private static void m19492i(int i, int i2, String str, String str2) {
        boolean z = i >= i2;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 21 + String.valueOf(str2).length());
        sb.append(str);
        sb.append(" cannot be less than ");
        sb.append(str2);
        C2469f.m18570b(z, sb.toString());
    }

    /* renamed from: k */
    private static int m19490k(int i) {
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
    private void m19489l(boolean z) {
        int i = this.f9422f;
        if (i == -1) {
            i = 13107200;
        }
        this.f9426j = i;
        this.f9427k = false;
        if (z) {
            this.f9417a.m11911g();
        }
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2568z0
    /* renamed from: a */
    public boolean mo17804a() {
        return this.f9425i;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2568z0
    /* renamed from: b */
    public long mo17803b() {
        return this.f9424h;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2568z0
    /* renamed from: c */
    public void mo17802c(AbstractC2521q1[] abstractC2521q1Arr, C2289s0 c2289s0, AbstractC2441h[] abstractC2441hArr) {
        int i = this.f9422f;
        if (i == -1) {
            i = m19491j(abstractC2521q1Arr, abstractC2441hArr);
        }
        this.f9426j = i;
        this.f9417a.m11910h(i);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2568z0
    /* renamed from: d */
    public void mo17801d() {
        m19489l(true);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2568z0
    /* renamed from: e */
    public boolean mo17800e(long j, float f, boolean z, long j2) {
        long m18407b0 = C2500p0.m18407b0(j, f);
        long j3 = z ? this.f9421e : this.f9420d;
        if (j2 != -9223372036854775807L) {
            j3 = Math.min(j2 / 2, j3);
        }
        return j3 <= 0 || m18407b0 >= j3 || (!this.f9423g && this.f9417a.m11912f() >= this.f9426j);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2568z0
    /* renamed from: f */
    public boolean mo17799f(long j, long j2, float f) {
        boolean z = true;
        boolean z2 = this.f9417a.m11912f() >= this.f9426j;
        long j3 = this.f9418b;
        if (f > 1.0f) {
            j3 = Math.min(C2500p0.m18422U(j3, f), this.f9419c);
        }
        if (j2 < Math.max(j3, 500000L)) {
            if (!this.f9423g && z2) {
                z = false;
            }
            this.f9427k = z;
            if (!z && j2 < 500000) {
                C2509u.m18303h("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
            }
        } else if (j2 >= this.f9419c || z2) {
            this.f9427k = false;
        }
        return this.f9427k;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2568z0
    /* renamed from: g */
    public AbstractC4584f mo17798g() {
        return this.f9417a;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2568z0
    /* renamed from: h */
    public void mo17797h() {
        m19489l(true);
    }

    /* renamed from: j */
    protected int m19491j(AbstractC2521q1[] abstractC2521q1Arr, AbstractC2441h[] abstractC2441hArr) {
        int i = 0;
        for (int i2 = 0; i2 < abstractC2521q1Arr.length; i2++) {
            if (abstractC2441hArr[i2] != null) {
                i += m19490k(abstractC2521q1Arr[i2].getTrackType());
            }
        }
        return Math.max(13107200, i);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2568z0
    public void onPrepared() {
        m19489l(false);
    }
}
