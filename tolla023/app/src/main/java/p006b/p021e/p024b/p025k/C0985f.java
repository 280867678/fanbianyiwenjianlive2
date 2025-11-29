package p006b.p021e.p024b.p025k;

import java.io.PrintStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import p006b.p021e.p024b.C0964d;
import p006b.p021e.p024b.C0967e;
import p006b.p021e.p024b.C0973i;
import p006b.p021e.p024b.p025k.C0982e;
import p006b.p021e.p024b.p025k.p026n.C0996b;
import p006b.p021e.p024b.p025k.p026n.C1001e;
import p006b.p021e.p024b.p025k.p026n.C1005h;
import p006b.p021e.p024b.p025k.p026n.C1006i;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: b.e.b.k.f */
/* loaded from: classes.dex */
public class C0985f extends C0994m {

    /* renamed from: S0 */
    public C0967e f5219S0;

    /* renamed from: U0 */
    int f5221U0;

    /* renamed from: V0 */
    int f5222V0;

    /* renamed from: W0 */
    int f5223W0;

    /* renamed from: X0 */
    int f5224X0;

    /* renamed from: O0 */
    C0996b f5215O0 = new C0996b(this);

    /* renamed from: P0 */
    public C1001e f5216P0 = new C1001e(this);

    /* renamed from: Q0 */
    protected C0996b.AbstractC0998b f5217Q0 = null;

    /* renamed from: R0 */
    private boolean f5218R0 = false;

    /* renamed from: T0 */
    protected C0964d f5220T0 = new C0964d();

    /* renamed from: Y0 */
    public int f5225Y0 = 0;

    /* renamed from: Z0 */
    public int f5226Z0 = 0;

    /* renamed from: a1 */
    C0978c[] f5227a1 = new C0978c[4];

    /* renamed from: b1 */
    C0978c[] f5228b1 = new C0978c[4];

    /* renamed from: c1 */
    public boolean f5229c1 = false;

    /* renamed from: d1 */
    public boolean f5230d1 = false;

    /* renamed from: e1 */
    public boolean f5231e1 = false;

    /* renamed from: f1 */
    public int f5232f1 = 0;

    /* renamed from: g1 */
    public int f5233g1 = 0;

    /* renamed from: h1 */
    private int f5234h1 = 257;

    /* renamed from: i1 */
    public boolean f5235i1 = false;

    /* renamed from: j1 */
    private boolean f5236j1 = false;

    /* renamed from: k1 */
    private boolean f5237k1 = false;

    /* renamed from: l1 */
    int f5238l1 = 0;

    /* renamed from: m1 */
    private WeakReference<C0979d> f5239m1 = null;

    /* renamed from: n1 */
    private WeakReference<C0979d> f5240n1 = null;

    /* renamed from: o1 */
    private WeakReference<C0979d> f5241o1 = null;

    /* renamed from: p1 */
    private WeakReference<C0979d> f5242p1 = null;

    /* renamed from: q1 */
    public C0996b.C0997a f5243q1 = new C0996b.C0997a();

    /* renamed from: F1 */
    public static boolean m23280F1(C0982e c0982e, C0996b.AbstractC0998b abstractC0998b, C0996b.C0997a c0997a, int i) {
        int i2;
        int i3;
        if (abstractC0998b == null) {
            return false;
        }
        c0997a.f5318d = c0982e.m23378B();
        c0997a.f5319e = c0982e.m23346R();
        c0997a.f5320f = c0982e.m23340U();
        c0997a.f5321g = c0982e.m23289y();
        c0997a.f5326l = false;
        c0997a.f5327m = i;
        C0982e.EnumC0984b enumC0984b = c0997a.f5318d;
        C0982e.EnumC0984b enumC0984b2 = C0982e.EnumC0984b.MATCH_CONSTRAINT;
        boolean z = enumC0984b == enumC0984b2;
        boolean z2 = c0997a.f5319e == enumC0984b2;
        boolean z3 = z && c0982e.f5161Z > 0.0f;
        boolean z4 = z2 && c0982e.f5161Z > 0.0f;
        if (z && c0982e.m23332Y(0) && c0982e.f5193q == 0 && !z3) {
            c0997a.f5318d = C0982e.EnumC0984b.WRAP_CONTENT;
            if (z2 && c0982e.f5195r == 0) {
                c0997a.f5318d = C0982e.EnumC0984b.FIXED;
            }
            z = false;
        }
        if (z2 && c0982e.m23332Y(1) && c0982e.f5195r == 0 && !z4) {
            c0997a.f5319e = C0982e.EnumC0984b.WRAP_CONTENT;
            if (z && c0982e.f5193q == 0) {
                c0997a.f5319e = C0982e.EnumC0984b.FIXED;
            }
            z2 = false;
        }
        if (c0982e.mo23192h0()) {
            c0997a.f5318d = C0982e.EnumC0984b.FIXED;
            z = false;
        }
        if (c0982e.mo23190i0()) {
            c0997a.f5319e = C0982e.EnumC0984b.FIXED;
            z2 = false;
        }
        if (z3) {
            if (c0982e.f5197s[0] == 4) {
                c0997a.f5318d = C0982e.EnumC0984b.FIXED;
            } else if (!z2) {
                C0982e.EnumC0984b enumC0984b3 = c0997a.f5319e;
                C0982e.EnumC0984b enumC0984b4 = C0982e.EnumC0984b.FIXED;
                if (enumC0984b3 == enumC0984b4) {
                    i3 = c0997a.f5321g;
                } else {
                    c0997a.f5318d = C0982e.EnumC0984b.WRAP_CONTENT;
                    abstractC0998b.mo23140b(c0982e, c0997a);
                    i3 = c0997a.f5323i;
                }
                c0997a.f5318d = enumC0984b4;
                int i4 = c0982e.f5162a0;
                c0997a.f5320f = (int) ((i4 == 0 || i4 == -1) ? c0982e.m23293w() * i3 : c0982e.m23293w() / i3);
            }
        }
        if (z4) {
            if (c0982e.f5197s[1] == 4) {
                c0997a.f5319e = C0982e.EnumC0984b.FIXED;
            } else if (!z) {
                C0982e.EnumC0984b enumC0984b5 = c0997a.f5318d;
                C0982e.EnumC0984b enumC0984b6 = C0982e.EnumC0984b.FIXED;
                if (enumC0984b5 == enumC0984b6) {
                    i2 = c0997a.f5320f;
                } else {
                    c0997a.f5319e = C0982e.EnumC0984b.WRAP_CONTENT;
                    abstractC0998b.mo23140b(c0982e, c0997a);
                    i2 = c0997a.f5322h;
                }
                c0997a.f5319e = enumC0984b6;
                int i5 = c0982e.f5162a0;
                c0997a.f5321g = (int) ((i5 == 0 || i5 == -1) ? i2 / c0982e.m23293w() : i2 * c0982e.m23293w());
            }
        }
        abstractC0998b.mo23140b(c0982e, c0997a);
        c0982e.m23331Y0(c0997a.f5322h);
        c0982e.m23286z0(c0997a.f5323i);
        c0982e.m23288y0(c0997a.f5325k);
        c0982e.m23307o0(c0997a.f5324j);
        c0997a.f5327m = C0996b.C0997a.f5315a;
        return c0997a.f5326l;
    }

    /* renamed from: H1 */
    private void m23278H1() {
        this.f5225Y0 = 0;
        this.f5226Z0 = 0;
    }

    /* renamed from: k1 */
    private void m23269k1(C0982e c0982e) {
        int i = this.f5225Y0 + 1;
        C0978c[] c0978cArr = this.f5228b1;
        if (i >= c0978cArr.length) {
            this.f5228b1 = (C0978c[]) Arrays.copyOf(c0978cArr, c0978cArr.length * 2);
        }
        this.f5228b1[this.f5225Y0] = new C0978c(c0982e, 0, m23283C1());
        this.f5225Y0++;
    }

    /* renamed from: n1 */
    private void m23266n1(C0979d c0979d, C0973i c0973i) {
        this.f5220T0.m23475h(c0973i, this.f5220T0.m23466q(c0979d), 0, 5);
    }

    /* renamed from: o1 */
    private void m23265o1(C0979d c0979d, C0973i c0973i) {
        this.f5220T0.m23475h(this.f5220T0.m23466q(c0979d), c0973i, 0, 5);
    }

    /* renamed from: p1 */
    private void m23264p1(C0982e c0982e) {
        int i = this.f5226Z0 + 1;
        C0978c[] c0978cArr = this.f5227a1;
        if (i >= c0978cArr.length) {
            this.f5227a1 = (C0978c[]) Arrays.copyOf(c0978cArr, c0978cArr.length * 2);
        }
        this.f5227a1[this.f5226Z0] = new C0978c(c0982e, 1, m23283C1());
        this.f5226Z0++;
    }

    /* renamed from: A1 */
    public void m23285A1() {
        this.f5216P0.m23126k();
    }

    /* renamed from: B1 */
    public boolean m23284B1() {
        return this.f5237k1;
    }

    /* renamed from: C1 */
    public boolean m23283C1() {
        return this.f5218R0;
    }

    /* renamed from: D1 */
    public boolean m23282D1() {
        return this.f5236j1;
    }

    /* renamed from: E1 */
    public long m23281E1(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        this.f5221U0 = i8;
        this.f5222V0 = i9;
        return this.f5215O0.m23143d(this, i, i8, i9, i2, i3, i4, i5, i6, i7);
    }

    /* renamed from: G1 */
    public boolean m23279G1(int i) {
        return (this.f5234h1 & i) == i;
    }

    /* renamed from: I1 */
    public void m23277I1(C0996b.AbstractC0998b abstractC0998b) {
        this.f5217Q0 = abstractC0998b;
        this.f5216P0.m23123n(abstractC0998b);
    }

    /* renamed from: J1 */
    public void m23276J1(int i) {
        this.f5234h1 = i;
        C0964d.f5015a = m23279G1(IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED);
    }

    /* renamed from: K1 */
    public void m23275K1(boolean z) {
        this.f5218R0 = z;
    }

    /* renamed from: L1 */
    public void m23274L1(C0964d c0964d, boolean[] zArr) {
        zArr[2] = false;
        boolean m23279G1 = m23279G1(64);
        mo23198d1(c0964d, m23279G1);
        int size = this.f5311N0.size();
        for (int i = 0; i < size; i++) {
            this.f5311N0.get(i).mo23198d1(c0964d, m23279G1);
        }
    }

    /* renamed from: M1 */
    public void m23273M1() {
        this.f5215O0.m23142e(this);
    }

    @Override // p006b.p021e.p024b.p025k.C0982e
    /* renamed from: c1 */
    public void mo23272c1(boolean z, boolean z2) {
        super.mo23272c1(z, z2);
        int size = this.f5311N0.size();
        for (int i = 0; i < size; i++) {
            this.f5311N0.get(i).mo23272c1(z, z2);
        }
    }

    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v13 */
    @Override // p006b.p021e.p024b.p025k.C0994m
    /* renamed from: f1 */
    public void mo23151f1() {
        int i;
        int i2;
        boolean z;
        boolean z2;
        ?? r8;
        boolean z3;
        C0982e.EnumC0984b enumC0984b;
        this.f5164b0 = 0;
        this.f5166c0 = 0;
        this.f5236j1 = false;
        this.f5237k1 = false;
        int size = this.f5311N0.size();
        int max = Math.max(0, m23340U());
        int max2 = Math.max(0, m23289y());
        C0982e.EnumC0984b[] enumC0984bArr = this.f5157V;
        C0982e.EnumC0984b enumC0984b2 = enumC0984bArr[1];
        C0982e.EnumC0984b enumC0984b3 = enumC0984bArr[0];
        WeakReference<C0979d> weakReference = null;
        if (this.f5219S0 == null) {
            if (C0992k.m23176b(this.f5234h1, 1)) {
                C1005h.m23112h(this, m23258v1());
                for (int i3 = 0; i3 < size; i3++) {
                    C0982e c0982e = this.f5311N0.get(i3);
                    if (c0982e.m23317g0() && !(c0982e instanceof C0988h) && !(c0982e instanceof C0976a) && !(c0982e instanceof C0993l) && !c0982e.m23318f0()) {
                        C0982e.EnumC0984b m23295v = c0982e.m23295v(0);
                        C0982e.EnumC0984b m23295v2 = c0982e.m23295v(1);
                        C0982e.EnumC0984b enumC0984b4 = C0982e.EnumC0984b.MATCH_CONSTRAINT;
                        if (!(m23295v == enumC0984b4 && c0982e.f5193q != 1 && m23295v2 == enumC0984b4 && c0982e.f5195r != 1)) {
                            m23280F1(c0982e, this.f5217Q0, new C0996b.C0997a(), C0996b.C0997a.f5315a);
                        }
                    }
                }
            }
            if (size <= 2 || (!(enumC0984b3 == (enumC0984b = C0982e.EnumC0984b.WRAP_CONTENT) || enumC0984b2 == enumC0984b) || !C0992k.m23176b(this.f5234h1, 1024) || !C1006i.m23108c(this, m23258v1()))) {
                i = max2;
                i2 = max;
                z = false;
            } else {
                if (enumC0984b3 == enumC0984b) {
                    if (max >= m23340U() || max <= 0) {
                        max = m23340U();
                    } else {
                        m23331Y0(max);
                        this.f5236j1 = true;
                    }
                }
                if (enumC0984b2 == enumC0984b) {
                    if (max2 >= m23289y() || max2 <= 0) {
                        max2 = m23289y();
                    } else {
                        m23286z0(max2);
                        this.f5237k1 = true;
                    }
                }
                i = max2;
                i2 = max;
                z = true;
            }
            boolean z4 = m23279G1(64) || m23279G1(128);
            C0964d c0964d = this.f5220T0;
            c0964d.f5031q = false;
            c0964d.f5032r = false;
            if (this.f5234h1 != 0 && z4) {
                c0964d.f5032r = true;
            }
            ArrayList<C0982e> arrayList = this.f5311N0;
            C0982e.EnumC0984b m23378B = m23378B();
            C0982e.EnumC0984b enumC0984b5 = C0982e.EnumC0984b.WRAP_CONTENT;
            boolean z5 = m23378B == enumC0984b5 || m23346R() == enumC0984b5;
            m23278H1();
            for (int i4 = 0; i4 < size; i4++) {
                C0982e c0982e2 = this.f5311N0.get(i4);
                if (c0982e2 instanceof C0994m) {
                    ((C0994m) c0982e2).mo23151f1();
                }
            }
            boolean m23279G1 = m23279G1(64);
            boolean z6 = z;
            int i5 = 0;
            boolean z7 = true;
            while (z7) {
                int i6 = i5 + 1;
                try {
                    this.f5220T0.m23483D();
                    m23278H1();
                    m23309n(this.f5220T0);
                    for (int i7 = 0; i7 < size; i7++) {
                        this.f5311N0.get(i7).m23309n(this.f5220T0);
                    }
                    z7 = m23270j1(this.f5220T0);
                    WeakReference<C0979d> weakReference2 = this.f5239m1;
                    if (weakReference2 != null && weakReference2.get() != null) {
                        m23265o1(this.f5239m1.get(), this.f5220T0.m23466q(this.f5145L));
                        this.f5239m1 = weakReference;
                    }
                    WeakReference<C0979d> weakReference3 = this.f5241o1;
                    if (weakReference3 != null && weakReference3.get() != null) {
                        m23266n1(this.f5241o1.get(), this.f5220T0.m23466q(this.f5149N));
                        this.f5241o1 = weakReference;
                    }
                    WeakReference<C0979d> weakReference4 = this.f5240n1;
                    if (weakReference4 != null && weakReference4.get() != null) {
                        m23265o1(this.f5240n1.get(), this.f5220T0.m23466q(this.f5143K));
                        this.f5240n1 = weakReference;
                    }
                    WeakReference<C0979d> weakReference5 = this.f5242p1;
                    if (weakReference5 != null && weakReference5.get() != null) {
                        m23266n1(this.f5242p1.get(), this.f5220T0.m23466q(this.f5147M));
                        this.f5242p1 = weakReference;
                    }
                    if (z7) {
                        this.f5220T0.m23457z();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    PrintStream printStream = System.out;
                    printStream.println("EXCEPTION : " + e);
                }
                C0964d c0964d2 = this.f5220T0;
                if (z7) {
                    m23274L1(c0964d2, C0992k.f5297a);
                } else {
                    mo23198d1(c0964d2, m23279G1);
                    for (int i8 = 0; i8 < size; i8++) {
                        this.f5311N0.get(i8).mo23198d1(this.f5220T0, m23279G1);
                    }
                }
                if (!z5 || i6 >= 8 || !C0992k.f5297a[2]) {
                    z2 = false;
                } else {
                    int i9 = 0;
                    int i10 = 0;
                    for (int i11 = 0; i11 < size; i11++) {
                        C0982e c0982e3 = this.f5311N0.get(i11);
                        i9 = Math.max(i9, c0982e3.f5164b0 + c0982e3.m23340U());
                        i10 = Math.max(i10, c0982e3.f5166c0 + c0982e3.m23289y());
                    }
                    int max3 = Math.max(this.f5178i0, i9);
                    int max4 = Math.max(this.f5180j0, i10);
                    C0982e.EnumC0984b enumC0984b6 = C0982e.EnumC0984b.WRAP_CONTENT;
                    if (enumC0984b3 != enumC0984b6 || m23340U() >= max3) {
                        z2 = false;
                    } else {
                        m23331Y0(max3);
                        this.f5157V[0] = enumC0984b6;
                        z2 = true;
                        z6 = true;
                    }
                    if (enumC0984b2 == enumC0984b6 && m23289y() < max4) {
                        m23286z0(max4);
                        this.f5157V[1] = enumC0984b6;
                        z2 = true;
                        z6 = true;
                    }
                }
                int max5 = Math.max(this.f5178i0, m23340U());
                if (max5 > m23340U()) {
                    m23331Y0(max5);
                    this.f5157V[0] = C0982e.EnumC0984b.FIXED;
                    z2 = true;
                    z6 = true;
                }
                int max6 = Math.max(this.f5180j0, m23289y());
                if (max6 > m23289y()) {
                    m23286z0(max6);
                    r8 = 1;
                    this.f5157V[1] = C0982e.EnumC0984b.FIXED;
                    z2 = true;
                    z3 = true;
                } else {
                    r8 = 1;
                    z3 = z6;
                }
                if (!z3) {
                    C0982e.EnumC0984b enumC0984b7 = this.f5157V[0];
                    C0982e.EnumC0984b enumC0984b8 = C0982e.EnumC0984b.WRAP_CONTENT;
                    if (enumC0984b7 == enumC0984b8 && i2 > 0 && m23340U() > i2) {
                        this.f5236j1 = r8;
                        this.f5157V[0] = C0982e.EnumC0984b.FIXED;
                        m23331Y0(i2);
                        z2 = true;
                        z3 = true;
                    }
                    C0982e.EnumC0984b[] enumC0984bArr2 = this.f5157V;
                    char c = r8 == true ? 1 : 0;
                    char c2 = r8 == true ? 1 : 0;
                    if (enumC0984bArr2[c] == enumC0984b8 && i > 0 && m23289y() > i) {
                        this.f5237k1 = r8;
                        this.f5157V[r8] = C0982e.EnumC0984b.FIXED;
                        m23286z0(i);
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
            this.f5311N0 = arrayList;
            if (z6) {
                C0982e.EnumC0984b[] enumC0984bArr3 = this.f5157V;
                enumC0984bArr3[0] = enumC0984b3;
                enumC0984bArr3[1] = enumC0984b2;
            }
            mo23147n0(this.f5220T0.m23461v());
            return;
        }
        throw null;
    }

    /* renamed from: i1 */
    public void m23271i1(C0982e c0982e, int i) {
        if (i == 0) {
            m23269k1(c0982e);
        } else if (i != 1) {
        } else {
            m23264p1(c0982e);
        }
    }

    /* renamed from: j1 */
    public boolean m23270j1(C0964d c0964d) {
        boolean m23279G1 = m23279G1(64);
        mo23195g(c0964d, m23279G1);
        int size = this.f5311N0.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            C0982e c0982e = this.f5311N0.get(i);
            c0982e.m23367G0(0, false);
            c0982e.m23367G0(1, false);
            if (c0982e instanceof C0976a) {
                z = true;
            }
        }
        if (z) {
            for (int i2 = 0; i2 < size; i2++) {
                C0982e c0982e2 = this.f5311N0.get(i2);
                if (c0982e2 instanceof C0976a) {
                    ((C0976a) c0982e2).m23410l1();
                }
            }
        }
        for (int i3 = 0; i3 < size; i3++) {
            C0982e c0982e3 = this.f5311N0.get(i3);
            if (c0982e3.m23319f()) {
                c0982e3.mo23195g(c0964d, m23279G1);
            }
        }
        if (C0964d.f5015a) {
            HashSet<C0982e> hashSet = new HashSet<>();
            for (int i4 = 0; i4 < size; i4++) {
                C0982e c0982e4 = this.f5311N0.get(i4);
                if (!c0982e4.m23319f()) {
                    hashSet.add(c0982e4);
                }
            }
            m23321e(this, c0964d, hashSet, m23378B() == C0982e.EnumC0984b.WRAP_CONTENT ? 0 : 1, false);
            Iterator<C0982e> it = hashSet.iterator();
            while (it.hasNext()) {
                C0982e next = it.next();
                C0992k.m23177a(this, c0964d, next);
                next.mo23195g(c0964d, m23279G1);
            }
        } else {
            for (int i5 = 0; i5 < size; i5++) {
                C0982e c0982e5 = this.f5311N0.get(i5);
                if (c0982e5 instanceof C0985f) {
                    C0982e.EnumC0984b[] enumC0984bArr = c0982e5.f5157V;
                    C0982e.EnumC0984b enumC0984b = enumC0984bArr[0];
                    C0982e.EnumC0984b enumC0984b2 = enumC0984bArr[1];
                    C0982e.EnumC0984b enumC0984b3 = C0982e.EnumC0984b.WRAP_CONTENT;
                    if (enumC0984b == enumC0984b3) {
                        c0982e5.m23373D0(C0982e.EnumC0984b.FIXED);
                    }
                    if (enumC0984b2 == enumC0984b3) {
                        c0982e5.m23339U0(C0982e.EnumC0984b.FIXED);
                    }
                    c0982e5.mo23195g(c0964d, m23279G1);
                    if (enumC0984b == enumC0984b3) {
                        c0982e5.m23373D0(enumC0984b);
                    }
                    if (enumC0984b2 == enumC0984b3) {
                        c0982e5.m23339U0(enumC0984b2);
                    }
                } else {
                    C0992k.m23177a(this, c0964d, c0982e5);
                    if (!c0982e5.m23319f()) {
                        c0982e5.mo23195g(c0964d, m23279G1);
                    }
                }
            }
        }
        if (this.f5225Y0 > 0) {
            C0977b.m23405b(this, c0964d, null, 0);
        }
        if (this.f5226Z0 > 0) {
            C0977b.m23405b(this, c0964d, null, 1);
        }
        return true;
    }

    @Override // p006b.p021e.p024b.p025k.C0994m, p006b.p021e.p024b.p025k.C0982e
    /* renamed from: k0 */
    public void mo23148k0() {
        this.f5220T0.m23483D();
        this.f5221U0 = 0;
        this.f5223W0 = 0;
        this.f5222V0 = 0;
        this.f5224X0 = 0;
        this.f5235i1 = false;
        super.mo23148k0();
    }

    /* renamed from: l1 */
    public void m23268l1(C0979d c0979d) {
        WeakReference<C0979d> weakReference = this.f5242p1;
        if (weakReference == null || weakReference.get() == null || c0979d.m23397e() > this.f5242p1.get().m23397e()) {
            this.f5242p1 = new WeakReference<>(c0979d);
        }
    }

    /* renamed from: m1 */
    public void m23267m1(C0979d c0979d) {
        WeakReference<C0979d> weakReference = this.f5240n1;
        if (weakReference == null || weakReference.get() == null || c0979d.m23397e() > this.f5240n1.get().m23397e()) {
            this.f5240n1 = new WeakReference<>(c0979d);
        }
    }

    /* renamed from: q1 */
    public void m23263q1(C0979d c0979d) {
        WeakReference<C0979d> weakReference = this.f5241o1;
        if (weakReference == null || weakReference.get() == null || c0979d.m23397e() > this.f5241o1.get().m23397e()) {
            this.f5241o1 = new WeakReference<>(c0979d);
        }
    }

    /* renamed from: r1 */
    public void m23262r1(C0979d c0979d) {
        WeakReference<C0979d> weakReference = this.f5239m1;
        if (weakReference == null || weakReference.get() == null || c0979d.m23397e() > this.f5239m1.get().m23397e()) {
            this.f5239m1 = new WeakReference<>(c0979d);
        }
    }

    /* renamed from: s1 */
    public boolean m23261s1(boolean z) {
        return this.f5216P0.m23131f(z);
    }

    /* renamed from: t1 */
    public boolean m23260t1(boolean z) {
        return this.f5216P0.m23130g(z);
    }

    /* renamed from: u1 */
    public boolean m23259u1(boolean z, int i) {
        return this.f5216P0.m23129h(z, i);
    }

    /* renamed from: v1 */
    public C0996b.AbstractC0998b m23258v1() {
        return this.f5217Q0;
    }

    /* renamed from: w1 */
    public int m23257w1() {
        return this.f5234h1;
    }

    /* renamed from: x1 */
    public C0964d m23256x1() {
        return this.f5220T0;
    }

    /* renamed from: y1 */
    public boolean m23255y1() {
        return false;
    }

    /* renamed from: z1 */
    public void m23254z1() {
        this.f5216P0.m23127j();
    }
}
