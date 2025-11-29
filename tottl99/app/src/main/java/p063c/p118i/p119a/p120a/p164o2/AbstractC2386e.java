package p063c.p118i.p119a.p120a.p164o2;

import android.os.SystemClock;
import java.util.Arrays;
import java.util.List;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p151m2.C2244r0;
import p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2264e;
import p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2275m;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.o2.e */
/* loaded from: classes.dex */
public abstract class AbstractC2386e implements AbstractC2399h {

    /* renamed from: a */
    protected final C2244r0 f10234a;

    /* renamed from: b */
    protected final int f10235b;

    /* renamed from: c */
    protected final int[] f10236c;

    /* renamed from: d */
    private final C2503v0[] f10237d;

    /* renamed from: e */
    private final long[] f10238e;

    /* renamed from: f */
    private int f10239f;

    public AbstractC2386e(C2244r0 c2244r0, int... iArr) {
        int i = 0;
        C2427f.m11767f(iArr.length > 0);
        this.f10234a = (C2244r0) C2427f.m11766e(c2244r0);
        int length = iArr.length;
        this.f10235b = length;
        this.f10237d = new C2503v0[length];
        for (int i2 = 0; i2 < iArr.length; i2++) {
            this.f10237d[i2] = c2244r0.mo8457l(iArr[i2]);
        }
        Arrays.sort(this.f10237d, C2380a.f10210a);
        this.f10236c = new int[this.f10235b];
        while (true) {
            int i3 = this.f10235b;
            if (i >= i3) {
                this.f10238e = new long[i3];
                return;
            } else {
                this.f10236c[i] = c2244r0.mo8453C(this.f10237d[i]);
                i++;
            }
        }
    }

    /* renamed from: v */
    public static /* synthetic */ int m11539v(C2503v0 c2503v0, C2503v0 c2503v02) {
        return c2503v02.f10658h - c2503v0.f10658h;
    }

    @Override // p063c.p118i.p119a.p120a.p164o2.AbstractC2405k
    /* renamed from: a */
    public final C2244r0 mo8742a() {
        return this.f10234a;
    }

    @Override // p063c.p118i.p119a.p120a.p164o2.AbstractC2399h
    /* renamed from: c */
    public final boolean mo8743c(int i, long j) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean mo8757u = mo8757u(i, elapsedRealtime);
        int i2 = 0;
        while (i2 < this.f10235b && !mo8757u) {
            mo8757u = i2 != i && !mo8757u(i2, elapsedRealtime);
            i2++;
        }
        if (!mo8757u) {
            return false;
        }
        long[] jArr = this.f10238e;
        jArr[i] = Math.max(jArr[i], C2458p0.m11946a(elapsedRealtime, j, Long.MAX_VALUE));
        return true;
    }

    @Override // p063c.p118i.p119a.p120a.p164o2.AbstractC2399h
    /* renamed from: d */
    public /* synthetic */ boolean mo8744d(long j, AbstractC2264e abstractC2264e, List list) {
        return C2398g.m11620d(this, j, abstractC2264e, list);
    }

    @Override // p063c.p118i.p119a.p120a.p164o2.AbstractC2399h
    /* renamed from: e */
    public void mo8730e() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AbstractC2386e abstractC2386e = (AbstractC2386e) obj;
        return this.f10234a == abstractC2386e.f10234a && Arrays.equals(this.f10236c, abstractC2386e.f10236c);
    }

    @Override // p063c.p118i.p119a.p120a.p164o2.AbstractC2399h
    /* renamed from: f */
    public /* synthetic */ void mo8746f(boolean z) {
        C2398g.m11618b(this, z);
    }

    @Override // p063c.p118i.p119a.p120a.p164o2.AbstractC2405k
    /* renamed from: g */
    public final C2503v0 mo8747g(int i) {
        return this.f10237d[i];
    }

    @Override // p063c.p118i.p119a.p120a.p164o2.AbstractC2399h
    /* renamed from: h */
    public void mo8731h() {
    }

    public int hashCode() {
        if (this.f10239f == 0) {
            this.f10239f = (System.identityHashCode(this.f10234a) * 31) + Arrays.hashCode(this.f10236c);
        }
        return this.f10239f;
    }

    @Override // p063c.p118i.p119a.p120a.p164o2.AbstractC2405k
    /* renamed from: i */
    public final int mo8749i(int i) {
        return this.f10236c[i];
    }

    @Override // p063c.p118i.p119a.p120a.p164o2.AbstractC2399h
    /* renamed from: j */
    public int mo8732j(long j, List<? extends AbstractC2275m> list) {
        return list.size();
    }

    @Override // p063c.p118i.p119a.p120a.p164o2.AbstractC2405k
    /* renamed from: k */
    public final int mo8750k(C2503v0 c2503v0) {
        for (int i = 0; i < this.f10235b; i++) {
            if (this.f10237d[i] == c2503v0) {
                return i;
            }
        }
        return -1;
    }

    @Override // p063c.p118i.p119a.p120a.p164o2.AbstractC2405k
    public final int length() {
        return this.f10236c.length;
    }

    @Override // p063c.p118i.p119a.p120a.p164o2.AbstractC2399h
    /* renamed from: m */
    public final int mo8752m() {
        return this.f10236c[mo8729b()];
    }

    @Override // p063c.p118i.p119a.p120a.p164o2.AbstractC2399h
    /* renamed from: n */
    public final C2503v0 mo8753n() {
        return this.f10237d[mo8729b()];
    }

    @Override // p063c.p118i.p119a.p120a.p164o2.AbstractC2399h
    /* renamed from: p */
    public void mo8735p(float f) {
    }

    @Override // p063c.p118i.p119a.p120a.p164o2.AbstractC2399h
    /* renamed from: r */
    public /* synthetic */ void mo8754r() {
        C2398g.m11617a(this);
    }

    @Override // p063c.p118i.p119a.p120a.p164o2.AbstractC2399h
    /* renamed from: s */
    public /* synthetic */ void mo8755s() {
        C2398g.m11619c(this);
    }

    @Override // p063c.p118i.p119a.p120a.p164o2.AbstractC2405k
    /* renamed from: t */
    public final int mo8756t(int i) {
        for (int i2 = 0; i2 < this.f10235b; i2++) {
            if (this.f10236c[i2] == i) {
                return i2;
            }
        }
        return -1;
    }

    /* renamed from: u */
    public final boolean mo8757u(int i, long j) {
        return this.f10238e[i] > j;
    }
}
