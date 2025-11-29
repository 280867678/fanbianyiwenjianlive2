package p006b.p021e.p024b.p025k;

import java.io.PrintStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import p006b.p021e.p024b.C0938d;
import p006b.p021e.p024b.C0941e;
import p006b.p021e.p024b.C0947i;
import p006b.p021e.p024b.p025k.C0956e;
import p006b.p021e.p024b.p025k.p026n.C0970b;
import p006b.p021e.p024b.p025k.p026n.C0975e;
import p006b.p021e.p024b.p025k.p026n.C0979h;
import p006b.p021e.p024b.p025k.p026n.C0980i;
import p485tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: b.e.b.k.f */
/* loaded from: classes.dex */
public class C0959f extends C0968m {

    /* renamed from: S0 */
    public C0941e f5228S0;

    /* renamed from: U0 */
    int f5230U0;

    /* renamed from: V0 */
    int f5231V0;

    /* renamed from: W0 */
    int f5232W0;

    /* renamed from: X0 */
    int f5233X0;

    /* renamed from: O0 */
    C0970b f5224O0 = new C0970b(this);

    /* renamed from: P0 */
    public C0975e f5225P0 = new C0975e(this);

    /* renamed from: Q0 */
    protected C0970b.AbstractC0972b f5226Q0 = null;

    /* renamed from: R0 */
    private boolean f5227R0 = false;

    /* renamed from: T0 */
    protected C0938d f5229T0 = new C0938d();

    /* renamed from: Y0 */
    public int f5234Y0 = 0;

    /* renamed from: Z0 */
    public int f5235Z0 = 0;

    /* renamed from: a1 */
    C0952c[] f5236a1 = new C0952c[4];

    /* renamed from: b1 */
    C0952c[] f5237b1 = new C0952c[4];

    /* renamed from: c1 */
    public boolean f5238c1 = false;

    /* renamed from: d1 */
    public boolean f5239d1 = false;

    /* renamed from: e1 */
    public boolean f5240e1 = false;

    /* renamed from: f1 */
    public int f5241f1 = 0;

    /* renamed from: g1 */
    public int f5242g1 = 0;

    /* renamed from: h1 */
    private int f5243h1 = 257;

    /* renamed from: i1 */
    public boolean f5244i1 = false;

    /* renamed from: j1 */
    private boolean f5245j1 = false;

    /* renamed from: k1 */
    private boolean f5246k1 = false;

    /* renamed from: l1 */
    int f5247l1 = 0;

    /* renamed from: m1 */
    private WeakReference<C0953d> f5248m1 = null;

    /* renamed from: n1 */
    private WeakReference<C0953d> f5249n1 = null;

    /* renamed from: o1 */
    private WeakReference<C0953d> f5250o1 = null;

    /* renamed from: p1 */
    private WeakReference<C0953d> f5251p1 = null;

    /* renamed from: q1 */
    public C0970b.C0971a f5252q1 = new C0970b.C0971a();

    /* renamed from: F1 */
    public static boolean m5506F1(C0956e c0956e, C0970b.AbstractC0972b abstractC0972b, C0970b.C0971a c0971a, int i) {
        int i2;
        int i3;
        if (abstractC0972b == null) {
            return false;
        }
        c0971a.f5327d = c0956e.mo5577B();
        c0971a.f5328e = c0956e.mo5609R();
        c0971a.f5329f = c0956e.mo5615U();
        c0971a.f5330g = c0956e.mo5668y();
        c0971a.f5335l = false;
        c0971a.f5336m = i;
        C0956e.EnumC0958b enumC0958b = c0971a.f5327d;
        C0956e.EnumC0958b enumC0958b2 = C0956e.EnumC0958b.MATCH_CONSTRAINT;
        boolean z = enumC0958b == enumC0958b2;
        boolean z2 = c0971a.f5328e == enumC0958b2;
        boolean z3 = z && c0956e.f5170Z > 0.0f;
        boolean z4 = z2 && c0956e.f5170Z > 0.0f;
        if (z && c0956e.mo5623Y(0) && c0956e.f5202q == 0 && !z3) {
            c0971a.f5327d = C0956e.EnumC0958b.WRAP_CONTENT;
            if (z2 && c0956e.f5204r == 0) {
                c0971a.f5327d = C0956e.EnumC0958b.FIXED;
            }
            z = false;
        }
        if (z2 && c0956e.mo5623Y(1) && c0956e.f5204r == 0 && !z4) {
            c0971a.f5328e = C0956e.EnumC0958b.WRAP_CONTENT;
            if (z && c0956e.f5202q == 0) {
                c0971a.f5328e = C0956e.EnumC0958b.FIXED;
            }
            z2 = false;
        }
        if (c0956e.mo5540h0()) {
            c0971a.f5327d = C0956e.EnumC0958b.FIXED;
            z = false;
        }
        if (c0956e.mo5542i0()) {
            c0971a.f5328e = C0956e.EnumC0958b.FIXED;
            z2 = false;
        }
        if (z3) {
            if (c0956e.f5206s[0] == 4) {
                c0971a.f5327d = C0956e.EnumC0958b.FIXED;
            } else if (!z2) {
                C0956e.EnumC0958b enumC0958b3 = c0971a.f5328e;
                C0956e.EnumC0958b enumC0958b4 = C0956e.EnumC0958b.FIXED;
                if (enumC0958b3 == enumC0958b4) {
                    i3 = c0971a.f5330g;
                } else {
                    c0971a.f5327d = C0956e.EnumC0958b.WRAP_CONTENT;
                    abstractC0972b.mo2414b(c0956e, c0971a);
                    i3 = c0971a.f5332i;
                }
                c0971a.f5327d = enumC0958b4;
                int i4 = c0956e.f5171a0;
                c0971a.f5329f = (int) ((i4 == 0 || i4 == -1) ? c0956e.mo5664w() * i3 : c0956e.mo5664w() / i3);
            }
        }
        if (z4) {
            if (c0956e.f5206s[1] == 4) {
                c0971a.f5328e = C0956e.EnumC0958b.FIXED;
            } else if (!z) {
                C0956e.EnumC0958b enumC0958b5 = c0971a.f5327d;
                C0956e.EnumC0958b enumC0958b6 = C0956e.EnumC0958b.FIXED;
                if (enumC0958b5 == enumC0958b6) {
                    i2 = c0971a.f5329f;
                } else {
                    c0971a.f5328e = C0956e.EnumC0958b.WRAP_CONTENT;
                    abstractC0972b.mo2414b(c0956e, c0971a);
                    i2 = c0971a.f5331h;
                }
                c0971a.f5328e = enumC0958b6;
                int i5 = c0956e.f5171a0;
                c0971a.f5330g = (int) ((i5 == 0 || i5 == -1) ? i2 / c0956e.mo5664w() : i2 * c0956e.mo5664w());
            }
        }
        abstractC0972b.mo2414b(c0956e, c0971a);
        c0956e.mo5624Y0(c0971a.f5331h);
        c0956e.mo5671z0(c0971a.f5332i);
        c0956e.mo5669y0(c0971a.f5334k);
        c0956e.mo5649o0(c0971a.f5333j);
        c0971a.f5336m = C0970b.C0971a.f5324a;
        return c0971a.f5335l;
    }

    /* renamed from: H1 */
    private void m5507H1() {
        this.f5234Y0 = 0;
        this.f5235Z0 = 0;
    }

    /* renamed from: k1 */
    private void m5508k1(C0956e c0956e) {
        int i = this.f5234Y0 + 1;
        C0952c[] c0952cArr = this.f5237b1;
        if (i >= c0952cArr.length) {
            this.f5237b1 = (C0952c[]) Arrays.copyOf(c0952cArr, c0952cArr.length * 2);
        }
        this.f5237b1[this.f5234Y0] = new C0952c(c0956e, 0, mo5674C1());
        this.f5234Y0++;
    }

    /* renamed from: n1 */
    private void m5509n1(C0953d c0953d, C0947i c0947i) {
        this.f5229T0.mo5503h(c0947i, this.f5229T0.mo5510q(c0953d), 0, 5);
    }

    /* renamed from: o1 */
    private void m5510o1(C0953d c0953d, C0947i c0947i) {
        this.f5229T0.mo5503h(this.f5229T0.mo5510q(c0953d), c0947i, 0, 5);
    }

    /* renamed from: p1 */
    private void m5511p1(C0956e c0956e) {
        int i = this.f5235Z0 + 1;
        C0952c[] c0952cArr = this.f5236a1;
        if (i >= c0952cArr.length) {
            this.f5236a1 = (C0952c[]) Arrays.copyOf(c0952cArr, c0952cArr.length * 2);
        }
        this.f5236a1[this.f5235Z0] = new C0952c(c0956e, 1, mo5674C1());
        this.f5235Z0++;
    }

    /* renamed from: A1 */
    public void mo5672A1() {
        this.f5225P0.mo5780k();
    }

    /* renamed from: B1 */
    public boolean mo5673B1() {
        return this.f5246k1;
    }

    /* renamed from: C1 */
    public boolean mo5674C1() {
        return this.f5227R0;
    }

    /* renamed from: D1 */
    public boolean mo5675D1() {
        return this.f5245j1;
    }

    /* renamed from: E1 */
    public long mo5676E1(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        this.f5230U0 = i8;
        this.f5231V0 = i9;
        return this.f5224O0.mo5765d(this, i, i8, i9, i2, i3, i4, i5, i6, i7);
    }

    /* renamed from: G1 */
    public boolean mo5677G1(int i) {
        return (this.f5243h1 & i) == i;
    }

    /* renamed from: I1 */
    public void mo5678I1(C0970b.AbstractC0972b abstractC0972b) {
        this.f5226Q0 = abstractC0972b;
        this.f5225P0.mo5782n(abstractC0972b);
    }

    /* renamed from: J1 */
    public void mo5679J1(int i) {
        this.f5243h1 = i;
        C0938d.f5024a = mo5677G1(IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED);
    }

    /* renamed from: K1 */
    public void mo5680K1(boolean z) {
        this.f5227R0 = z;
    }

    /* renamed from: L1 */
    public void mo5681L1(C0938d c0938d, boolean[] zArr) {
        zArr[2] = false;
        boolean mo5677G1 = mo5677G1(64);
        mo5633d1(c0938d, mo5677G1);
        int size = this.f5320N0.size();
        for (int i = 0; i < size; i++) {
            this.f5320N0.get(i).mo5633d1(c0938d, mo5677G1);
        }
    }

    /* renamed from: M1 */
    public void mo5682M1() {
        this.f5224O0.mo5766e(this);
    }

    @Override // p006b.p021e.p024b.p025k.C0956e
    /* renamed from: c1 */
    public void mo5631c1(boolean z, boolean z2) {
        super.mo5631c1(z, z2);
        int size = this.f5320N0.size();
        for (int i = 0; i < size; i++) {
            this.f5320N0.get(i).mo5631c1(z, z2);
        }
    }

    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v13 */
    @Override // p006b.p021e.p024b.p025k.C0968m
    /* renamed from: f1 */
    public void mo5683f1() {
        int i;
        int i2;
        boolean z;
        boolean z2;
        ?? r8;
        boolean z3;
        C0956e.EnumC0958b enumC0958b;
        this.f5173b0 = 0;
        this.f5175c0 = 0;
        this.f5245j1 = false;
        this.f5246k1 = false;
        int size = this.f5320N0.size();
        int max = Math.max(0, mo5615U());
        int max2 = Math.max(0, mo5668y());
        C0956e.EnumC0958b[] enumC0958bArr = this.f5166V;
        C0956e.EnumC0958b enumC0958b2 = enumC0958bArr[1];
        C0956e.EnumC0958b enumC0958b3 = enumC0958bArr[0];
        WeakReference<C0953d> weakReference = null;
        if (this.f5228S0 == null) {
            if (C0966k.m5625b(this.f5243h1, 1)) {
                C0979h.m5698h(this, mo5693v1());
                for (int i3 = 0; i3 < size; i3++) {
                    C0956e c0956e = this.f5320N0.get(i3);
                    if (c0956e.mo5638g0() && !(c0956e instanceof C0962h) && !(c0956e instanceof C0950a) && !(c0956e instanceof C0967l) && !c0956e.mo5637f0()) {
                        C0956e.EnumC0958b mo5662v = c0956e.mo5662v(0);
                        C0956e.EnumC0958b mo5662v2 = c0956e.mo5662v(1);
                        C0956e.EnumC0958b enumC0958b4 = C0956e.EnumC0958b.MATCH_CONSTRAINT;
                        if (!(mo5662v == enumC0958b4 && c0956e.f5202q != 1 && mo5662v2 == enumC0958b4 && c0956e.f5204r != 1)) {
                            m5506F1(c0956e, this.f5226Q0, new C0970b.C0971a(), C0970b.C0971a.f5324a);
                        }
                    }
                }
            }
            if (size <= 2 || (!(enumC0958b3 == (enumC0958b = C0956e.EnumC0958b.WRAP_CONTENT) || enumC0958b2 == enumC0958b) || !C0966k.m5625b(this.f5243h1, 1024) || !C0980i.m5702c(this, mo5693v1()))) {
                i = max2;
                i2 = max;
                z = false;
            } else {
                if (enumC0958b3 == enumC0958b) {
                    if (max >= mo5615U() || max <= 0) {
                        max = mo5615U();
                    } else {
                        mo5624Y0(max);
                        this.f5245j1 = true;
                    }
                }
                if (enumC0958b2 == enumC0958b) {
                    if (max2 >= mo5668y() || max2 <= 0) {
                        max2 = mo5668y();
                    } else {
                        mo5671z0(max2);
                        this.f5246k1 = true;
                    }
                }
                i = max2;
                i2 = max;
                z = true;
            }
            boolean z4 = mo5677G1(64) || mo5677G1(128);
            C0938d c0938d = this.f5229T0;
            c0938d.f5040q = false;
            c0938d.f5041r = false;
            if (this.f5243h1 != 0 && z4) {
                c0938d.f5041r = true;
            }
            ArrayList<C0956e> arrayList = this.f5320N0;
            C0956e.EnumC0958b mo5577B = mo5577B();
            C0956e.EnumC0958b enumC0958b5 = C0956e.EnumC0958b.WRAP_CONTENT;
            boolean z5 = mo5577B == enumC0958b5 || mo5609R() == enumC0958b5;
            m5507H1();
            for (int i4 = 0; i4 < size; i4++) {
                C0956e c0956e2 = this.f5320N0.get(i4);
                if (c0956e2 instanceof C0968m) {
                    ((C0968m) c0956e2).mo5683f1();
                }
            }
            boolean mo5677G1 = mo5677G1(64);
            boolean z6 = z;
            int i5 = 0;
            boolean z7 = true;
            while (z7) {
                int i6 = i5 + 1;
                try {
                    this.f5229T0.mo5496D();
                    m5507H1();
                    mo5646n(this.f5229T0);
                    for (int i7 = 0; i7 < size; i7++) {
                        this.f5320N0.get(i7).mo5646n(this.f5229T0);
                    }
                    z7 = mo5685j1(this.f5229T0);
                    WeakReference<C0953d> weakReference2 = this.f5248m1;
                    if (weakReference2 != null && weakReference2.get() != null) {
                        m5510o1(this.f5248m1.get(), this.f5229T0.mo5510q(this.f5154L));
                        this.f5248m1 = weakReference;
                    }
                    WeakReference<C0953d> weakReference3 = this.f5250o1;
                    if (weakReference3 != null && weakReference3.get() != null) {
                        m5509n1(this.f5250o1.get(), this.f5229T0.mo5510q(this.f5158N));
                        this.f5250o1 = weakReference;
                    }
                    WeakReference<C0953d> weakReference4 = this.f5249n1;
                    if (weakReference4 != null && weakReference4.get() != null) {
                        m5510o1(this.f5249n1.get(), this.f5229T0.mo5510q(this.f5152K));
                        this.f5249n1 = weakReference;
                    }
                    WeakReference<C0953d> weakReference5 = this.f5251p1;
                    if (weakReference5 != null && weakReference5.get() != null) {
                        m5509n1(this.f5251p1.get(), this.f5229T0.mo5510q(this.f5156M));
                        this.f5251p1 = weakReference;
                    }
                    if (z7) {
                        this.f5229T0.mo5515z();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    PrintStream printStream = System.out;
                    printStream.println("EXCEPTION : " + e);
                }
                C0938d c0938d2 = this.f5229T0;
                if (z7) {
                    mo5681L1(c0938d2, C0966k.f5306a);
                } else {
                    mo5633d1(c0938d2, mo5677G1);
                    for (int i8 = 0; i8 < size; i8++) {
                        this.f5320N0.get(i8).mo5633d1(this.f5229T0, mo5677G1);
                    }
                }
                if (!z5 || i6 >= 8 || !C0966k.f5306a[2]) {
                    z2 = false;
                } else {
                    int i9 = 0;
                    int i10 = 0;
                    for (int i11 = 0; i11 < size; i11++) {
                        C0956e c0956e3 = this.f5320N0.get(i11);
                        i9 = Math.max(i9, c0956e3.f5173b0 + c0956e3.mo5615U());
                        i10 = Math.max(i10, c0956e3.f5175c0 + c0956e3.mo5668y());
                    }
                    int max3 = Math.max(this.f5187i0, i9);
                    int max4 = Math.max(this.f5189j0, i10);
                    C0956e.EnumC0958b enumC0958b6 = C0956e.EnumC0958b.WRAP_CONTENT;
                    if (enumC0958b3 != enumC0958b6 || mo5615U() >= max3) {
                        z2 = false;
                    } else {
                        mo5624Y0(max3);
                        this.f5166V[0] = enumC0958b6;
                        z2 = true;
                        z6 = true;
                    }
                    if (enumC0958b2 == enumC0958b6 && mo5668y() < max4) {
                        mo5671z0(max4);
                        this.f5166V[1] = enumC0958b6;
                        z2 = true;
                        z6 = true;
                    }
                }
                int max5 = Math.max(this.f5187i0, mo5615U());
                if (max5 > mo5615U()) {
                    mo5624Y0(max5);
                    this.f5166V[0] = C0956e.EnumC0958b.FIXED;
                    z2 = true;
                    z6 = true;
                }
                int max6 = Math.max(this.f5189j0, mo5668y());
                if (max6 > mo5668y()) {
                    mo5671z0(max6);
                    r8 = 1;
                    this.f5166V[1] = C0956e.EnumC0958b.FIXED;
                    z2 = true;
                    z3 = true;
                } else {
                    r8 = 1;
                    z3 = z6;
                }
                if (!z3) {
                    C0956e.EnumC0958b enumC0958b7 = this.f5166V[0];
                    C0956e.EnumC0958b enumC0958b8 = C0956e.EnumC0958b.WRAP_CONTENT;
                    if (enumC0958b7 == enumC0958b8 && i2 > 0 && mo5615U() > i2) {
                        this.f5245j1 = r8;
                        this.f5166V[0] = C0956e.EnumC0958b.FIXED;
                        mo5624Y0(i2);
                        z2 = true;
                        z3 = true;
                    }
                    C0956e.EnumC0958b[] enumC0958bArr2 = this.f5166V;
                    char c = r8 == true ? 1 : 0;
                    char c2 = r8 == true ? 1 : 0;
                    if (enumC0958bArr2[c] == enumC0958b8 && i > 0 && mo5668y() > i) {
                        this.f5246k1 = r8;
                        this.f5166V[r8] = C0956e.EnumC0958b.FIXED;
                        mo5671z0(i);
                        z6 = true;
                        z7 = true;
                        i5 = i6;
                        weakReference = null;
                    }
                }
                z7 = z2;
                z6 = z3;
                i5 = i6;
                weakReference = null;
            }
            this.f5320N0 = arrayList;
            if (z6) {
                C0956e.EnumC0958b[] enumC0958bArr3 = this.f5166V;
                enumC0958bArr3[0] = enumC0958b3;
                enumC0958bArr3[1] = enumC0958b2;
            }
            mo5647n0(this.f5229T0.mo5513v());
            return;
        }
        throw null;
    }

    /* renamed from: i1 */
    public void mo5684i1(C0956e c0956e, int i) {
        if (i == 0) {
            m5508k1(c0956e);
        } else if (i != 1) {
        } else {
            m5511p1(c0956e);
        }
    }

    /* renamed from: j1 */
    public boolean mo5685j1(C0938d c0938d) {
        boolean mo5677G1 = mo5677G1(64);
        mo5537g(c0938d, mo5677G1);
        int size = this.f5320N0.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            C0956e c0956e = this.f5320N0.get(i);
            c0956e.mo5588G0(0, false);
            c0956e.mo5588G0(1, false);
            if (c0956e instanceof C0950a) {
                z = true;
            }
        }
        if (z) {
            for (int i2 = 0; i2 < size; i2++) {
                C0956e c0956e2 = this.f5320N0.get(i2);
                if (c0956e2 instanceof C0950a) {
                    ((C0950a) c0956e2).mo5546l1();
                }
            }
        }
        for (int i3 = 0; i3 < size; i3++) {
            C0956e c0956e3 = this.f5320N0.get(i3);
            if (c0956e3.mo5636f()) {
                c0956e3.mo5537g(c0938d, mo5677G1);
            }
        }
        if (C0938d.f5024a) {
            HashSet<C0956e> hashSet = new HashSet<>();
            for (int i4 = 0; i4 < size; i4++) {
                C0956e c0956e4 = this.f5320N0.get(i4);
                if (!c0956e4.mo5636f()) {
                    hashSet.add(c0956e4);
                }
            }
            mo5634e(this, c0938d, hashSet, mo5577B() == C0956e.EnumC0958b.WRAP_CONTENT ? 0 : 1, false);
            Iterator<C0956e> it = hashSet.iterator();
            while (it.hasNext()) {
                C0956e next = it.next();
                C0966k.m5624a(this, c0938d, next);
                next.mo5537g(c0938d, mo5677G1);
            }
        } else {
            for (int i5 = 0; i5 < size; i5++) {
                C0956e c0956e5 = this.f5320N0.get(i5);
                if (c0956e5 instanceof C0959f) {
                    C0956e.EnumC0958b[] enumC0958bArr = c0956e5.f5166V;
                    C0956e.EnumC0958b enumC0958b = enumC0958bArr[0];
                    C0956e.EnumC0958b enumC0958b2 = enumC0958bArr[1];
                    C0956e.EnumC0958b enumC0958b3 = C0956e.EnumC0958b.WRAP_CONTENT;
                    if (enumC0958b == enumC0958b3) {
                        c0956e5.mo5582D0(C0956e.EnumC0958b.FIXED);
                    }
                    if (enumC0958b2 == enumC0958b3) {
                        c0956e5.mo5616U0(C0956e.EnumC0958b.FIXED);
                    }
                    c0956e5.mo5537g(c0938d, mo5677G1);
                    if (enumC0958b == enumC0958b3) {
                        c0956e5.mo5582D0(enumC0958b);
                    }
                    if (enumC0958b2 == enumC0958b3) {
                        c0956e5.mo5616U0(enumC0958b2);
                    }
                } else {
                    C0966k.m5624a(this, c0938d, c0956e5);
                    if (!c0956e5.mo5636f()) {
                        c0956e5.mo5537g(c0938d, mo5677G1);
                    }
                }
            }
        }
        if (this.f5234Y0 > 0) {
            C0951b.m5376b(this, c0938d, null, 0);
        }
        if (this.f5235Z0 > 0) {
            C0951b.m5376b(this, c0938d, null, 1);
        }
        return true;
    }

    @Override // p006b.p021e.p024b.p025k.C0968m, p006b.p021e.p024b.p025k.C0956e
    /* renamed from: k0 */
    public void mo5642k0() {
        this.f5229T0.mo5496D();
        this.f5230U0 = 0;
        this.f5232W0 = 0;
        this.f5231V0 = 0;
        this.f5233X0 = 0;
        this.f5244i1 = false;
        super.mo5642k0();
    }

    /* renamed from: l1 */
    public void mo5686l1(C0953d c0953d) {
        WeakReference<C0953d> weakReference = this.f5251p1;
        if (weakReference == null || weakReference.get() == null || c0953d.mo5557e() > this.f5251p1.get().mo5557e()) {
            this.f5251p1 = new WeakReference<>(c0953d);
        }
    }

    /* renamed from: m1 */
    public void mo5687m1(C0953d c0953d) {
        WeakReference<C0953d> weakReference = this.f5249n1;
        if (weakReference == null || weakReference.get() == null || c0953d.mo5557e() > this.f5249n1.get().mo5557e()) {
            this.f5249n1 = new WeakReference<>(c0953d);
        }
    }

    /* renamed from: q1 */
    public void mo5688q1(C0953d c0953d) {
        WeakReference<C0953d> weakReference = this.f5250o1;
        if (weakReference == null || weakReference.get() == null || c0953d.mo5557e() > this.f5250o1.get().mo5557e()) {
            this.f5250o1 = new WeakReference<>(c0953d);
        }
    }

    /* renamed from: r1 */
    public void mo5689r1(C0953d c0953d) {
        WeakReference<C0953d> weakReference = this.f5248m1;
        if (weakReference == null || weakReference.get() == null || c0953d.mo5557e() > this.f5248m1.get().mo5557e()) {
            this.f5248m1 = new WeakReference<>(c0953d);
        }
    }

    /* renamed from: s1 */
    public boolean mo5690s1(boolean z) {
        return this.f5225P0.mo5776f(z);
    }

    /* renamed from: t1 */
    public boolean mo5691t1(boolean z) {
        return this.f5225P0.mo5777g(z);
    }

    /* renamed from: u1 */
    public boolean mo5692u1(boolean z, int i) {
        return this.f5225P0.mo5778h(z, i);
    }

    /* renamed from: v1 */
    public C0970b.AbstractC0972b mo5693v1() {
        return this.f5226Q0;
    }

    /* renamed from: w1 */
    public int mo5694w1() {
        return this.f5243h1;
    }

    /* renamed from: x1 */
    public C0938d mo5695x1() {
        return this.f5229T0;
    }

    /* renamed from: y1 */
    public boolean mo5696y1() {
        return false;
    }

    /* renamed from: z1 */
    public void mo5697z1() {
        this.f5225P0.mo5779j();
    }
}
