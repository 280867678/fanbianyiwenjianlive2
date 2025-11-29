package p006b.p021e.p024b.p025k;

import java.io.PrintStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import p006b.p021e.p024b.C0956d;
import p006b.p021e.p024b.C0959e;
import p006b.p021e.p024b.C0965i;
import p006b.p021e.p024b.p025k.C0974e;
import p006b.p021e.p024b.p025k.p026n.C0988b;
import p006b.p021e.p024b.p025k.p026n.C0993e;
import p006b.p021e.p024b.p025k.p026n.C0997h;
import p006b.p021e.p024b.p025k.p026n.C0998i;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: b.e.b.k.f */
/* loaded from: classes.dex */
public class C0977f extends C0986m {

    /* renamed from: S0 */
    public C0959e f5234S0;

    /* renamed from: U0 */
    int f5236U0;

    /* renamed from: V0 */
    int f5237V0;

    /* renamed from: W0 */
    int f5238W0;

    /* renamed from: X0 */
    int f5239X0;

    /* renamed from: O0 */
    C0988b f5230O0 = new C0988b(this);

    /* renamed from: P0 */
    public C0993e f5231P0 = new C0993e(this);

    /* renamed from: Q0 */
    protected C0988b.AbstractC0990b f5232Q0 = null;

    /* renamed from: R0 */
    private boolean f5233R0 = false;

    /* renamed from: T0 */
    protected C0956d f5235T0 = new C0956d();

    /* renamed from: Y0 */
    public int f5240Y0 = 0;

    /* renamed from: Z0 */
    public int f5241Z0 = 0;

    /* renamed from: a1 */
    C0970c[] f5242a1 = new C0970c[4];

    /* renamed from: b1 */
    C0970c[] f5243b1 = new C0970c[4];

    /* renamed from: c1 */
    public boolean f5244c1 = false;

    /* renamed from: d1 */
    public boolean f5245d1 = false;

    /* renamed from: e1 */
    public boolean f5246e1 = false;

    /* renamed from: f1 */
    public int f5247f1 = 0;

    /* renamed from: g1 */
    public int f5248g1 = 0;

    /* renamed from: h1 */
    private int f5249h1 = 257;

    /* renamed from: i1 */
    public boolean f5250i1 = false;

    /* renamed from: j1 */
    private boolean f5251j1 = false;

    /* renamed from: k1 */
    private boolean f5252k1 = false;

    /* renamed from: l1 */
    int f5253l1 = 0;

    /* renamed from: m1 */
    private WeakReference<C0971d> f5254m1 = null;

    /* renamed from: n1 */
    private WeakReference<C0971d> f5255n1 = null;

    /* renamed from: o1 */
    private WeakReference<C0971d> f5256o1 = null;

    /* renamed from: p1 */
    private WeakReference<C0971d> f5257p1 = null;

    /* renamed from: q1 */
    public C0988b.C0989a f5258q1 = new C0988b.C0989a();

    /* renamed from: F1 */
    public static boolean m22235F1(C0974e c0974e, C0988b.AbstractC0990b abstractC0990b, C0988b.C0989a c0989a, int i) {
        int i2;
        int i3;
        if (abstractC0990b == null) {
            return false;
        }
        c0989a.f5333d = c0974e.m22333B();
        c0989a.f5334e = c0974e.m22301R();
        c0989a.f5335f = c0974e.m22295U();
        c0989a.f5336g = c0974e.m22244y();
        c0989a.f5341l = false;
        c0989a.f5342m = i;
        C0974e.EnumC0976b enumC0976b = c0989a.f5333d;
        C0974e.EnumC0976b enumC0976b2 = C0974e.EnumC0976b.MATCH_CONSTRAINT;
        boolean z = enumC0976b == enumC0976b2;
        boolean z2 = c0989a.f5334e == enumC0976b2;
        boolean z3 = z && c0974e.f5176Z > 0.0f;
        boolean z4 = z2 && c0974e.f5176Z > 0.0f;
        if (z && c0974e.m22287Y(0) && c0974e.f5208q == 0 && !z3) {
            c0989a.f5333d = C0974e.EnumC0976b.WRAP_CONTENT;
            if (z2 && c0974e.f5210r == 0) {
                c0989a.f5333d = C0974e.EnumC0976b.FIXED;
            }
            z = false;
        }
        if (z2 && c0974e.m22287Y(1) && c0974e.f5210r == 0 && !z4) {
            c0989a.f5334e = C0974e.EnumC0976b.WRAP_CONTENT;
            if (z && c0974e.f5208q == 0) {
                c0989a.f5334e = C0974e.EnumC0976b.FIXED;
            }
            z2 = false;
        }
        if (c0974e.mo22147h0()) {
            c0989a.f5333d = C0974e.EnumC0976b.FIXED;
            z = false;
        }
        if (c0974e.mo22145i0()) {
            c0989a.f5334e = C0974e.EnumC0976b.FIXED;
            z2 = false;
        }
        if (z3) {
            if (c0974e.f5212s[0] == 4) {
                c0989a.f5333d = C0974e.EnumC0976b.FIXED;
            } else if (!z2) {
                C0974e.EnumC0976b enumC0976b3 = c0989a.f5334e;
                C0974e.EnumC0976b enumC0976b4 = C0974e.EnumC0976b.FIXED;
                if (enumC0976b3 == enumC0976b4) {
                    i3 = c0989a.f5336g;
                } else {
                    c0989a.f5333d = C0974e.EnumC0976b.WRAP_CONTENT;
                    abstractC0990b.mo22095b(c0974e, c0989a);
                    i3 = c0989a.f5338i;
                }
                c0989a.f5333d = enumC0976b4;
                int i4 = c0974e.f5177a0;
                c0989a.f5335f = (int) ((i4 == 0 || i4 == -1) ? c0974e.m22248w() * i3 : c0974e.m22248w() / i3);
            }
        }
        if (z4) {
            if (c0974e.f5212s[1] == 4) {
                c0989a.f5334e = C0974e.EnumC0976b.FIXED;
            } else if (!z) {
                C0974e.EnumC0976b enumC0976b5 = c0989a.f5333d;
                C0974e.EnumC0976b enumC0976b6 = C0974e.EnumC0976b.FIXED;
                if (enumC0976b5 == enumC0976b6) {
                    i2 = c0989a.f5335f;
                } else {
                    c0989a.f5334e = C0974e.EnumC0976b.WRAP_CONTENT;
                    abstractC0990b.mo22095b(c0974e, c0989a);
                    i2 = c0989a.f5337h;
                }
                c0989a.f5334e = enumC0976b6;
                int i5 = c0974e.f5177a0;
                c0989a.f5336g = (int) ((i5 == 0 || i5 == -1) ? i2 / c0974e.m22248w() : i2 * c0974e.m22248w());
            }
        }
        abstractC0990b.mo22095b(c0974e, c0989a);
        c0974e.m22286Y0(c0989a.f5337h);
        c0974e.m22241z0(c0989a.f5338i);
        c0974e.m22243y0(c0989a.f5340k);
        c0974e.m22262o0(c0989a.f5339j);
        c0989a.f5342m = C0988b.C0989a.f5330a;
        return c0989a.f5341l;
    }

    /* renamed from: H1 */
    private void m22233H1() {
        this.f5240Y0 = 0;
        this.f5241Z0 = 0;
    }

    /* renamed from: k1 */
    private void m22224k1(C0974e c0974e) {
        int i = this.f5240Y0 + 1;
        C0970c[] c0970cArr = this.f5243b1;
        if (i >= c0970cArr.length) {
            this.f5243b1 = (C0970c[]) Arrays.copyOf(c0970cArr, c0970cArr.length * 2);
        }
        this.f5243b1[this.f5240Y0] = new C0970c(c0974e, 0, m22238C1());
        this.f5240Y0++;
    }

    /* renamed from: n1 */
    private void m22221n1(C0971d c0971d, C0965i c0965i) {
        this.f5235T0.m22430h(c0965i, this.f5235T0.m22421q(c0971d), 0, 5);
    }

    /* renamed from: o1 */
    private void m22220o1(C0971d c0971d, C0965i c0965i) {
        this.f5235T0.m22430h(this.f5235T0.m22421q(c0971d), c0965i, 0, 5);
    }

    /* renamed from: p1 */
    private void m22219p1(C0974e c0974e) {
        int i = this.f5241Z0 + 1;
        C0970c[] c0970cArr = this.f5242a1;
        if (i >= c0970cArr.length) {
            this.f5242a1 = (C0970c[]) Arrays.copyOf(c0970cArr, c0970cArr.length * 2);
        }
        this.f5242a1[this.f5241Z0] = new C0970c(c0974e, 1, m22238C1());
        this.f5241Z0++;
    }

    /* renamed from: A1 */
    public void m22240A1() {
        this.f5231P0.m22081k();
    }

    /* renamed from: B1 */
    public boolean m22239B1() {
        return this.f5252k1;
    }

    /* renamed from: C1 */
    public boolean m22238C1() {
        return this.f5233R0;
    }

    /* renamed from: D1 */
    public boolean m22237D1() {
        return this.f5251j1;
    }

    /* renamed from: E1 */
    public long m22236E1(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        this.f5236U0 = i8;
        this.f5237V0 = i9;
        return this.f5230O0.m22098d(this, i, i8, i9, i2, i3, i4, i5, i6, i7);
    }

    /* renamed from: G1 */
    public boolean m22234G1(int i) {
        return (this.f5249h1 & i) == i;
    }

    /* renamed from: I1 */
    public void m22232I1(C0988b.AbstractC0990b abstractC0990b) {
        this.f5232Q0 = abstractC0990b;
        this.f5231P0.m22078n(abstractC0990b);
    }

    /* renamed from: J1 */
    public void m22231J1(int i) {
        this.f5249h1 = i;
        C0956d.f5030a = m22234G1(IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED);
    }

    /* renamed from: K1 */
    public void m22230K1(boolean z) {
        this.f5233R0 = z;
    }

    /* renamed from: L1 */
    public void m22229L1(C0956d c0956d, boolean[] zArr) {
        zArr[2] = false;
        boolean m22234G1 = m22234G1(64);
        mo22153d1(c0956d, m22234G1);
        int size = this.f5326N0.size();
        for (int i = 0; i < size; i++) {
            this.f5326N0.get(i).mo22153d1(c0956d, m22234G1);
        }
    }

    /* renamed from: M1 */
    public void m22228M1() {
        this.f5230O0.m22097e(this);
    }

    @Override // p006b.p021e.p024b.p025k.C0974e
    /* renamed from: c1 */
    public void mo22227c1(boolean z, boolean z2) {
        super.mo22227c1(z, z2);
        int size = this.f5326N0.size();
        for (int i = 0; i < size; i++) {
            this.f5326N0.get(i).mo22227c1(z, z2);
        }
    }

    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v13 */
    @Override // p006b.p021e.p024b.p025k.C0986m
    /* renamed from: f1 */
    public void mo22106f1() {
        int i;
        int i2;
        boolean z;
        boolean z2;
        ?? r8;
        boolean z3;
        C0974e.EnumC0976b enumC0976b;
        this.f5179b0 = 0;
        this.f5181c0 = 0;
        this.f5251j1 = false;
        this.f5252k1 = false;
        int size = this.f5326N0.size();
        int max = Math.max(0, m22295U());
        int max2 = Math.max(0, m22244y());
        C0974e.EnumC0976b[] enumC0976bArr = this.f5172V;
        C0974e.EnumC0976b enumC0976b2 = enumC0976bArr[1];
        C0974e.EnumC0976b enumC0976b3 = enumC0976bArr[0];
        WeakReference<C0971d> weakReference = null;
        if (this.f5234S0 == null) {
            if (C0984k.m22131b(this.f5249h1, 1)) {
                C0997h.m22067h(this, m22213v1());
                for (int i3 = 0; i3 < size; i3++) {
                    C0974e c0974e = this.f5326N0.get(i3);
                    if (c0974e.m22272g0() && !(c0974e instanceof C0980h) && !(c0974e instanceof C0968a) && !(c0974e instanceof C0985l) && !c0974e.m22273f0()) {
                        C0974e.EnumC0976b m22250v = c0974e.m22250v(0);
                        C0974e.EnumC0976b m22250v2 = c0974e.m22250v(1);
                        C0974e.EnumC0976b enumC0976b4 = C0974e.EnumC0976b.MATCH_CONSTRAINT;
                        if (!(m22250v == enumC0976b4 && c0974e.f5208q != 1 && m22250v2 == enumC0976b4 && c0974e.f5210r != 1)) {
                            m22235F1(c0974e, this.f5232Q0, new C0988b.C0989a(), C0988b.C0989a.f5330a);
                        }
                    }
                }
            }
            if (size <= 2 || (!(enumC0976b3 == (enumC0976b = C0974e.EnumC0976b.WRAP_CONTENT) || enumC0976b2 == enumC0976b) || !C0984k.m22131b(this.f5249h1, 1024) || !C0998i.m22063c(this, m22213v1()))) {
                i = max2;
                i2 = max;
                z = false;
            } else {
                if (enumC0976b3 == enumC0976b) {
                    if (max >= m22295U() || max <= 0) {
                        max = m22295U();
                    } else {
                        m22286Y0(max);
                        this.f5251j1 = true;
                    }
                }
                if (enumC0976b2 == enumC0976b) {
                    if (max2 >= m22244y() || max2 <= 0) {
                        max2 = m22244y();
                    } else {
                        m22241z0(max2);
                        this.f5252k1 = true;
                    }
                }
                i = max2;
                i2 = max;
                z = true;
            }
            boolean z4 = m22234G1(64) || m22234G1(128);
            C0956d c0956d = this.f5235T0;
            c0956d.f5046q = false;
            c0956d.f5047r = false;
            if (this.f5249h1 != 0 && z4) {
                c0956d.f5047r = true;
            }
            ArrayList<C0974e> arrayList = this.f5326N0;
            C0974e.EnumC0976b m22333B = m22333B();
            C0974e.EnumC0976b enumC0976b5 = C0974e.EnumC0976b.WRAP_CONTENT;
            boolean z5 = m22333B == enumC0976b5 || m22301R() == enumC0976b5;
            m22233H1();
            for (int i4 = 0; i4 < size; i4++) {
                C0974e c0974e2 = this.f5326N0.get(i4);
                if (c0974e2 instanceof C0986m) {
                    ((C0986m) c0974e2).mo22106f1();
                }
            }
            boolean m22234G1 = m22234G1(64);
            boolean z6 = z;
            int i5 = 0;
            boolean z7 = true;
            while (z7) {
                int i6 = i5 + 1;
                try {
                    this.f5235T0.m22438D();
                    m22233H1();
                    m22264n(this.f5235T0);
                    for (int i7 = 0; i7 < size; i7++) {
                        this.f5326N0.get(i7).m22264n(this.f5235T0);
                    }
                    z7 = m22225j1(this.f5235T0);
                    WeakReference<C0971d> weakReference2 = this.f5254m1;
                    if (weakReference2 != null && weakReference2.get() != null) {
                        m22220o1(this.f5254m1.get(), this.f5235T0.m22421q(this.f5160L));
                        this.f5254m1 = weakReference;
                    }
                    WeakReference<C0971d> weakReference3 = this.f5256o1;
                    if (weakReference3 != null && weakReference3.get() != null) {
                        m22221n1(this.f5256o1.get(), this.f5235T0.m22421q(this.f5164N));
                        this.f5256o1 = weakReference;
                    }
                    WeakReference<C0971d> weakReference4 = this.f5255n1;
                    if (weakReference4 != null && weakReference4.get() != null) {
                        m22220o1(this.f5255n1.get(), this.f5235T0.m22421q(this.f5158K));
                        this.f5255n1 = weakReference;
                    }
                    WeakReference<C0971d> weakReference5 = this.f5257p1;
                    if (weakReference5 != null && weakReference5.get() != null) {
                        m22221n1(this.f5257p1.get(), this.f5235T0.m22421q(this.f5162M));
                        this.f5257p1 = weakReference;
                    }
                    if (z7) {
                        this.f5235T0.m22412z();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    PrintStream printStream = System.out;
                    printStream.println("EXCEPTION : " + e);
                }
                C0956d c0956d2 = this.f5235T0;
                if (z7) {
                    m22229L1(c0956d2, C0984k.f5312a);
                } else {
                    mo22153d1(c0956d2, m22234G1);
                    for (int i8 = 0; i8 < size; i8++) {
                        this.f5326N0.get(i8).mo22153d1(this.f5235T0, m22234G1);
                    }
                }
                if (!z5 || i6 >= 8 || !C0984k.f5312a[2]) {
                    z2 = false;
                } else {
                    int i9 = 0;
                    int i10 = 0;
                    for (int i11 = 0; i11 < size; i11++) {
                        C0974e c0974e3 = this.f5326N0.get(i11);
                        i9 = Math.max(i9, c0974e3.f5179b0 + c0974e3.m22295U());
                        i10 = Math.max(i10, c0974e3.f5181c0 + c0974e3.m22244y());
                    }
                    int max3 = Math.max(this.f5193i0, i9);
                    int max4 = Math.max(this.f5195j0, i10);
                    C0974e.EnumC0976b enumC0976b6 = C0974e.EnumC0976b.WRAP_CONTENT;
                    if (enumC0976b3 != enumC0976b6 || m22295U() >= max3) {
                        z2 = false;
                    } else {
                        m22286Y0(max3);
                        this.f5172V[0] = enumC0976b6;
                        z2 = true;
                        z6 = true;
                    }
                    if (enumC0976b2 == enumC0976b6 && m22244y() < max4) {
                        m22241z0(max4);
                        this.f5172V[1] = enumC0976b6;
                        z2 = true;
                        z6 = true;
                    }
                }
                int max5 = Math.max(this.f5193i0, m22295U());
                if (max5 > m22295U()) {
                    m22286Y0(max5);
                    this.f5172V[0] = C0974e.EnumC0976b.FIXED;
                    z2 = true;
                    z6 = true;
                }
                int max6 = Math.max(this.f5195j0, m22244y());
                if (max6 > m22244y()) {
                    m22241z0(max6);
                    r8 = 1;
                    this.f5172V[1] = C0974e.EnumC0976b.FIXED;
                    z2 = true;
                    z3 = true;
                } else {
                    r8 = 1;
                    z3 = z6;
                }
                if (!z3) {
                    C0974e.EnumC0976b enumC0976b7 = this.f5172V[0];
                    C0974e.EnumC0976b enumC0976b8 = C0974e.EnumC0976b.WRAP_CONTENT;
                    if (enumC0976b7 == enumC0976b8 && i2 > 0 && m22295U() > i2) {
                        this.f5251j1 = r8;
                        this.f5172V[0] = C0974e.EnumC0976b.FIXED;
                        m22286Y0(i2);
                        z2 = true;
                        z3 = true;
                    }
                    C0974e.EnumC0976b[] enumC0976bArr2 = this.f5172V;
                    char c = r8 == true ? 1 : 0;
                    char c2 = r8 == true ? 1 : 0;
                    if (enumC0976bArr2[c] == enumC0976b8 && i > 0 && m22244y() > i) {
                        this.f5252k1 = r8;
                        this.f5172V[r8] = C0974e.EnumC0976b.FIXED;
                        m22241z0(i);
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
            this.f5326N0 = arrayList;
            if (z6) {
                C0974e.EnumC0976b[] enumC0976bArr3 = this.f5172V;
                enumC0976bArr3[0] = enumC0976b3;
                enumC0976bArr3[1] = enumC0976b2;
            }
            mo22102n0(this.f5235T0.m22416v());
            return;
        }
        throw null;
    }

    /* renamed from: i1 */
    public void m22226i1(C0974e c0974e, int i) {
        if (i == 0) {
            m22224k1(c0974e);
        } else if (i != 1) {
        } else {
            m22219p1(c0974e);
        }
    }

    /* renamed from: j1 */
    public boolean m22225j1(C0956d c0956d) {
        boolean m22234G1 = m22234G1(64);
        mo22150g(c0956d, m22234G1);
        int size = this.f5326N0.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            C0974e c0974e = this.f5326N0.get(i);
            c0974e.m22322G0(0, false);
            c0974e.m22322G0(1, false);
            if (c0974e instanceof C0968a) {
                z = true;
            }
        }
        if (z) {
            for (int i2 = 0; i2 < size; i2++) {
                C0974e c0974e2 = this.f5326N0.get(i2);
                if (c0974e2 instanceof C0968a) {
                    ((C0968a) c0974e2).m22365l1();
                }
            }
        }
        for (int i3 = 0; i3 < size; i3++) {
            C0974e c0974e3 = this.f5326N0.get(i3);
            if (c0974e3.m22274f()) {
                c0974e3.mo22150g(c0956d, m22234G1);
            }
        }
        if (C0956d.f5030a) {
            HashSet<C0974e> hashSet = new HashSet<>();
            for (int i4 = 0; i4 < size; i4++) {
                C0974e c0974e4 = this.f5326N0.get(i4);
                if (!c0974e4.m22274f()) {
                    hashSet.add(c0974e4);
                }
            }
            m22276e(this, c0956d, hashSet, m22333B() == C0974e.EnumC0976b.WRAP_CONTENT ? 0 : 1, false);
            Iterator<C0974e> it = hashSet.iterator();
            while (it.hasNext()) {
                C0974e next = it.next();
                C0984k.m22132a(this, c0956d, next);
                next.mo22150g(c0956d, m22234G1);
            }
        } else {
            for (int i5 = 0; i5 < size; i5++) {
                C0974e c0974e5 = this.f5326N0.get(i5);
                if (c0974e5 instanceof C0977f) {
                    C0974e.EnumC0976b[] enumC0976bArr = c0974e5.f5172V;
                    C0974e.EnumC0976b enumC0976b = enumC0976bArr[0];
                    C0974e.EnumC0976b enumC0976b2 = enumC0976bArr[1];
                    C0974e.EnumC0976b enumC0976b3 = C0974e.EnumC0976b.WRAP_CONTENT;
                    if (enumC0976b == enumC0976b3) {
                        c0974e5.m22328D0(C0974e.EnumC0976b.FIXED);
                    }
                    if (enumC0976b2 == enumC0976b3) {
                        c0974e5.m22294U0(C0974e.EnumC0976b.FIXED);
                    }
                    c0974e5.mo22150g(c0956d, m22234G1);
                    if (enumC0976b == enumC0976b3) {
                        c0974e5.m22328D0(enumC0976b);
                    }
                    if (enumC0976b2 == enumC0976b3) {
                        c0974e5.m22294U0(enumC0976b2);
                    }
                } else {
                    C0984k.m22132a(this, c0956d, c0974e5);
                    if (!c0974e5.m22274f()) {
                        c0974e5.mo22150g(c0956d, m22234G1);
                    }
                }
            }
        }
        if (this.f5240Y0 > 0) {
            C0969b.m22360b(this, c0956d, null, 0);
        }
        if (this.f5241Z0 > 0) {
            C0969b.m22360b(this, c0956d, null, 1);
        }
        return true;
    }

    @Override // p006b.p021e.p024b.p025k.C0986m, p006b.p021e.p024b.p025k.C0974e
    /* renamed from: k0 */
    public void mo22103k0() {
        this.f5235T0.m22438D();
        this.f5236U0 = 0;
        this.f5238W0 = 0;
        this.f5237V0 = 0;
        this.f5239X0 = 0;
        this.f5250i1 = false;
        super.mo22103k0();
    }

    /* renamed from: l1 */
    public void m22223l1(C0971d c0971d) {
        WeakReference<C0971d> weakReference = this.f5257p1;
        if (weakReference == null || weakReference.get() == null || c0971d.m22352e() > this.f5257p1.get().m22352e()) {
            this.f5257p1 = new WeakReference<>(c0971d);
        }
    }

    /* renamed from: m1 */
    public void m22222m1(C0971d c0971d) {
        WeakReference<C0971d> weakReference = this.f5255n1;
        if (weakReference == null || weakReference.get() == null || c0971d.m22352e() > this.f5255n1.get().m22352e()) {
            this.f5255n1 = new WeakReference<>(c0971d);
        }
    }

    /* renamed from: q1 */
    public void m22218q1(C0971d c0971d) {
        WeakReference<C0971d> weakReference = this.f5256o1;
        if (weakReference == null || weakReference.get() == null || c0971d.m22352e() > this.f5256o1.get().m22352e()) {
            this.f5256o1 = new WeakReference<>(c0971d);
        }
    }

    /* renamed from: r1 */
    public void m22217r1(C0971d c0971d) {
        WeakReference<C0971d> weakReference = this.f5254m1;
        if (weakReference == null || weakReference.get() == null || c0971d.m22352e() > this.f5254m1.get().m22352e()) {
            this.f5254m1 = new WeakReference<>(c0971d);
        }
    }

    /* renamed from: s1 */
    public boolean m22216s1(boolean z) {
        return this.f5231P0.m22086f(z);
    }

    /* renamed from: t1 */
    public boolean m22215t1(boolean z) {
        return this.f5231P0.m22085g(z);
    }

    /* renamed from: u1 */
    public boolean m22214u1(boolean z, int i) {
        return this.f5231P0.m22084h(z, i);
    }

    /* renamed from: v1 */
    public C0988b.AbstractC0990b m22213v1() {
        return this.f5232Q0;
    }

    /* renamed from: w1 */
    public int m22212w1() {
        return this.f5249h1;
    }

    /* renamed from: x1 */
    public C0956d m22211x1() {
        return this.f5235T0;
    }

    /* renamed from: y1 */
    public boolean m22210y1() {
        return false;
    }

    /* renamed from: z1 */
    public void m22209z1() {
        this.f5231P0.m22082j();
    }
}
