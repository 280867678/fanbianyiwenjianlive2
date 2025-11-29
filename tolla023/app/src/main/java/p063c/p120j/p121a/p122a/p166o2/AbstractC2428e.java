package p063c.p120j.p121a.p122a.p166o2;

import android.os.SystemClock;
import java.util.Arrays;
import java.util.List;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p153m2.C2286r0;
import p063c.p120j.p121a.p122a.p153m2.p155v0.AbstractC2306e;
import p063c.p120j.p121a.p122a.p153m2.p155v0.AbstractC2317m;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.o2.e */
/* loaded from: classes.dex */
public abstract class AbstractC2428e implements AbstractC2441h {

    /* renamed from: a */
    protected final C2286r0 f10268a;

    /* renamed from: b */
    protected final int f10269b;

    /* renamed from: c */
    protected final int[] f10270c;

    /* renamed from: d */
    private final C2545v0[] f10271d;

    /* renamed from: e */
    private final long[] f10272e;

    /* renamed from: f */
    private int f10273f;

    public AbstractC2428e(C2286r0 c2286r0, int... iArr) {
        int i = 0;
        C2469f.m18566f(iArr.length > 0);
        this.f10268a = (C2286r0) C2469f.m18567e(c2286r0);
        int length = iArr.length;
        this.f10269b = length;
        this.f10271d = new C2545v0[length];
        for (int i2 = 0; i2 < iArr.length; i2++) {
            this.f10271d[i2] = c2286r0.m19271n(iArr[i2]);
        }
        Arrays.sort(this.f10271d, C2422a.f10244a);
        this.f10270c = new int[this.f10269b];
        while (true) {
            int i3 = this.f10269b;
            if (i >= i3) {
                this.f10272e = new long[i3];
                return;
            } else {
                this.f10270c[i] = c2286r0.m19272C(this.f10271d[i]);
                i++;
            }
        }
    }

    /* renamed from: v */
    public static /* synthetic */ int m18762v(C2545v0 c2545v0, C2545v0 c2545v02) {
        return c2545v02.f10692h - c2545v0.f10692h;
    }

    @Override // p063c.p120j.p121a.p122a.p166o2.AbstractC2447k
    /* renamed from: a */
    public final C2286r0 mo18676a() {
        return this.f10268a;
    }

    @Override // p063c.p120j.p121a.p122a.p166o2.AbstractC2441h
    /* renamed from: c */
    public final boolean mo18700c(int i, long j) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean m18763u = m18763u(i, elapsedRealtime);
        int i2 = 0;
        while (i2 < this.f10269b && !m18763u) {
            m18763u = i2 != i && !m18763u(i2, elapsedRealtime);
            i2++;
        }
        if (!m18763u) {
            return false;
        }
        long[] jArr = this.f10272e;
        jArr[i] = Math.max(jArr[i], C2500p0.m18410a(elapsedRealtime, j, Long.MAX_VALUE));
        return true;
    }

    @Override // p063c.p120j.p121a.p122a.p166o2.AbstractC2441h
    /* renamed from: d */
    public /* synthetic */ boolean mo18699d(long j, AbstractC2306e abstractC2306e, List list) {
        return C2440g.m18701d(this, j, abstractC2306e, list);
    }

    @Override // p063c.p120j.p121a.p122a.p166o2.AbstractC2441h
    /* renamed from: e */
    public void mo18698e() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AbstractC2428e abstractC2428e = (AbstractC2428e) obj;
        return this.f10268a == abstractC2428e.f10268a && Arrays.equals(this.f10270c, abstractC2428e.f10270c);
    }

    @Override // p063c.p120j.p121a.p122a.p166o2.AbstractC2441h
    /* renamed from: f */
    public /* synthetic */ void mo18697f(boolean z) {
        C2440g.m18703b(this, z);
    }

    @Override // p063c.p120j.p121a.p122a.p166o2.AbstractC2447k
    /* renamed from: g */
    public final C2545v0 mo18675g(int i) {
        return this.f10271d[i];
    }

    @Override // p063c.p120j.p121a.p122a.p166o2.AbstractC2441h
    /* renamed from: h */
    public void mo18696h() {
    }

    public int hashCode() {
        if (this.f10273f == 0) {
            this.f10273f = (System.identityHashCode(this.f10268a) * 31) + Arrays.hashCode(this.f10270c);
        }
        return this.f10273f;
    }

    @Override // p063c.p120j.p121a.p122a.p166o2.AbstractC2447k
    /* renamed from: i */
    public final int mo18674i(int i) {
        return this.f10270c[i];
    }

    @Override // p063c.p120j.p121a.p122a.p166o2.AbstractC2441h
    /* renamed from: j */
    public int mo18695j(long j, List<? extends AbstractC2317m> list) {
        return list.size();
    }

    @Override // p063c.p120j.p121a.p122a.p166o2.AbstractC2447k
    /* renamed from: k */
    public final int mo18673k(C2545v0 c2545v0) {
        for (int i = 0; i < this.f10269b; i++) {
            if (this.f10271d[i] == c2545v0) {
                return i;
            }
        }
        return -1;
    }

    @Override // p063c.p120j.p121a.p122a.p166o2.AbstractC2447k
    public final int length() {
        return this.f10270c.length;
    }

    @Override // p063c.p120j.p121a.p122a.p166o2.AbstractC2441h
    /* renamed from: m */
    public final int mo18694m() {
        return this.f10270c[mo12890b()];
    }

    @Override // p063c.p120j.p121a.p122a.p166o2.AbstractC2441h
    /* renamed from: n */
    public final C2545v0 mo18693n() {
        return this.f10271d[mo12890b()];
    }

    @Override // p063c.p120j.p121a.p122a.p166o2.AbstractC2441h
    /* renamed from: p */
    public void mo18692p(float f) {
    }

    @Override // p063c.p120j.p121a.p122a.p166o2.AbstractC2441h
    /* renamed from: r */
    public /* synthetic */ void mo18691r() {
        C2440g.m18704a(this);
    }

    @Override // p063c.p120j.p121a.p122a.p166o2.AbstractC2441h
    /* renamed from: s */
    public /* synthetic */ void mo18690s() {
        C2440g.m18702c(this);
    }

    @Override // p063c.p120j.p121a.p122a.p166o2.AbstractC2447k
    /* renamed from: t */
    public final int mo18672t(int i) {
        for (int i2 = 0; i2 < this.f10269b; i2++) {
            if (this.f10270c[i2] == i) {
                return i2;
            }
        }
        return -1;
    }

    /* renamed from: u */
    public final boolean m18763u(int i, long j) {
        return this.f10272e[i] > j;
    }
}
