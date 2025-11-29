package p063c.p118i.p119a.p120a.p164o2;

import android.os.SystemClock;
import java.util.Arrays;
import java.util.List;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p151m2.C2262r0;
import p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2282e;
import p063c.p118i.p119a.p120a.p151m2.p153v0.AbstractC2293m;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.o2.e */
/* loaded from: classes.dex */
public abstract class AbstractC2404e implements AbstractC2417h {

    /* renamed from: a */
    protected final C2262r0 f10240a;

    /* renamed from: b */
    protected final int f10241b;

    /* renamed from: c */
    protected final int[] f10242c;

    /* renamed from: d */
    private final C2521v0[] f10243d;

    /* renamed from: e */
    private final long[] f10244e;

    /* renamed from: f */
    private int f10245f;

    public AbstractC2404e(C2262r0 c2262r0, int... iArr) {
        int i = 0;
        C2445f.m17559f(iArr.length > 0);
        this.f10240a = (C2262r0) C2445f.m17560e(c2262r0);
        int length = iArr.length;
        this.f10241b = length;
        this.f10243d = new C2521v0[length];
        for (int i2 = 0; i2 < iArr.length; i2++) {
            this.f10243d[i2] = c2262r0.m18264l(iArr[i2]);
        }
        Arrays.sort(this.f10243d, C2398a.f10216a);
        this.f10242c = new int[this.f10241b];
        while (true) {
            int i3 = this.f10241b;
            if (i >= i3) {
                this.f10244e = new long[i3];
                return;
            } else {
                this.f10242c[i] = c2262r0.m18265C(this.f10243d[i]);
                i++;
            }
        }
    }

    /* renamed from: v */
    public static /* synthetic */ int m17755v(C2521v0 c2521v0, C2521v0 c2521v02) {
        return c2521v02.f10664h - c2521v0.f10664h;
    }

    @Override // p063c.p118i.p119a.p120a.p164o2.AbstractC2423k
    /* renamed from: a */
    public final C2262r0 mo17669a() {
        return this.f10240a;
    }

    @Override // p063c.p118i.p119a.p120a.p164o2.AbstractC2417h
    /* renamed from: c */
    public final boolean mo17693c(int i, long j) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean m17756u = m17756u(i, elapsedRealtime);
        int i2 = 0;
        while (i2 < this.f10241b && !m17756u) {
            m17756u = i2 != i && !m17756u(i2, elapsedRealtime);
            i2++;
        }
        if (!m17756u) {
            return false;
        }
        long[] jArr = this.f10244e;
        jArr[i] = Math.max(jArr[i], C2476p0.m17403a(elapsedRealtime, j, Long.MAX_VALUE));
        return true;
    }

    @Override // p063c.p118i.p119a.p120a.p164o2.AbstractC2417h
    /* renamed from: d */
    public /* synthetic */ boolean mo17692d(long j, AbstractC2282e abstractC2282e, List list) {
        return C2416g.m17694d(this, j, abstractC2282e, list);
    }

    @Override // p063c.p118i.p119a.p120a.p164o2.AbstractC2417h
    /* renamed from: e */
    public void mo17691e() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AbstractC2404e abstractC2404e = (AbstractC2404e) obj;
        return this.f10240a == abstractC2404e.f10240a && Arrays.equals(this.f10242c, abstractC2404e.f10242c);
    }

    @Override // p063c.p118i.p119a.p120a.p164o2.AbstractC2417h
    /* renamed from: f */
    public /* synthetic */ void mo17690f(boolean z) {
        C2416g.m17696b(this, z);
    }

    @Override // p063c.p118i.p119a.p120a.p164o2.AbstractC2423k
    /* renamed from: g */
    public final C2521v0 mo17668g(int i) {
        return this.f10243d[i];
    }

    @Override // p063c.p118i.p119a.p120a.p164o2.AbstractC2417h
    /* renamed from: h */
    public void mo17689h() {
    }

    public int hashCode() {
        if (this.f10245f == 0) {
            this.f10245f = (System.identityHashCode(this.f10240a) * 31) + Arrays.hashCode(this.f10242c);
        }
        return this.f10245f;
    }

    @Override // p063c.p118i.p119a.p120a.p164o2.AbstractC2423k
    /* renamed from: i */
    public final int mo17667i(int i) {
        return this.f10242c[i];
    }

    @Override // p063c.p118i.p119a.p120a.p164o2.AbstractC2417h
    /* renamed from: j */
    public int mo17688j(long j, List<? extends AbstractC2293m> list) {
        return list.size();
    }

    @Override // p063c.p118i.p119a.p120a.p164o2.AbstractC2423k
    /* renamed from: k */
    public final int mo17666k(C2521v0 c2521v0) {
        for (int i = 0; i < this.f10241b; i++) {
            if (this.f10243d[i] == c2521v0) {
                return i;
            }
        }
        return -1;
    }

    @Override // p063c.p118i.p119a.p120a.p164o2.AbstractC2423k
    public final int length() {
        return this.f10242c.length;
    }

    @Override // p063c.p118i.p119a.p120a.p164o2.AbstractC2417h
    /* renamed from: m */
    public final int mo17687m() {
        return this.f10242c[mo11980b()];
    }

    @Override // p063c.p118i.p119a.p120a.p164o2.AbstractC2417h
    /* renamed from: n */
    public final C2521v0 mo17686n() {
        return this.f10243d[mo11980b()];
    }

    @Override // p063c.p118i.p119a.p120a.p164o2.AbstractC2417h
    /* renamed from: p */
    public void mo17685p(float f) {
    }

    @Override // p063c.p118i.p119a.p120a.p164o2.AbstractC2417h
    /* renamed from: r */
    public /* synthetic */ void mo17684r() {
        C2416g.m17697a(this);
    }

    @Override // p063c.p118i.p119a.p120a.p164o2.AbstractC2417h
    /* renamed from: s */
    public /* synthetic */ void mo17683s() {
        C2416g.m17695c(this);
    }

    @Override // p063c.p118i.p119a.p120a.p164o2.AbstractC2423k
    /* renamed from: t */
    public final int mo17665t(int i) {
        for (int i2 = 0; i2 < this.f10241b; i2++) {
            if (this.f10242c[i2] == i) {
                return i2;
            }
        }
        return -1;
    }

    /* renamed from: u */
    public final boolean m17756u(int i, long j) {
        return this.f10244e[i] > j;
    }
}
