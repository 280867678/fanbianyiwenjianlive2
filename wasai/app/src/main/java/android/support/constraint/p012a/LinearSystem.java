package android.support.constraint.p012a;

import android.support.constraint.p012a.SolverVariable;
import android.support.constraint.p012a.p013a.ConstraintAnchor;
import android.support.constraint.p012a.p013a.ConstraintWidget;
import java.util.Arrays;
import java.util.HashMap;

/* renamed from: android.support.constraint.a.e */
/* loaded from: classes.dex */
public class LinearSystem {

    /* renamed from: g */
    public static Metrics f468g = null;

    /* renamed from: h */
    private static int f469h = 1000;

    /* renamed from: b */
    ArrayRow[] f471b;

    /* renamed from: l */
    private int f479l;

    /* renamed from: m */
    private boolean[] f480m;

    /* renamed from: n */
    private int f481n;

    /* renamed from: q */
    private ArrayRow[] f484q;

    /* renamed from: a */
    int f470a = 0;

    /* renamed from: i */
    private HashMap<String, SolverVariable> f476i = null;

    /* renamed from: k */
    private int f478k = 32;

    /* renamed from: c */
    public boolean f472c = false;

    /* renamed from: d */
    int f473d = 1;

    /* renamed from: e */
    int f474e = 0;

    /* renamed from: o */
    private SolverVariable[] f482o = new SolverVariable[f469h];

    /* renamed from: p */
    private int f483p = 0;

    /* renamed from: f */
    final Cache f475f = new Cache();

    /* renamed from: j */
    private AbstractC0053a f477j = new GoalRow(this.f475f);

    /* renamed from: r */
    private final AbstractC0053a f485r = new ArrayRow(this.f475f);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LinearSystem.java */
    /* renamed from: android.support.constraint.a.e$a */
    /* loaded from: classes.dex */
    public interface AbstractC0053a {
        /* renamed from: a */
        SolverVariable mo25857a(LinearSystem eVar, boolean[] zArr);

        /* renamed from: a */
        void mo25858a(AbstractC0053a aVar);

        /* renamed from: d */
        void mo25856d(SolverVariable hVar);

        /* renamed from: f */
        void mo25855f();

        /* renamed from: g */
        SolverVariable mo25854g();
    }

    public LinearSystem() {
        int i = this.f478k;
        this.f479l = i;
        this.f471b = null;
        this.f480m = new boolean[i];
        this.f481n = i;
        this.f484q = new ArrayRow[i];
        this.f471b = new ArrayRow[i];
        m25860i();
    }

    /* renamed from: a */
    public void m25883a(Metrics fVar) {
        f468g = fVar;
    }

    /* renamed from: a */
    public static Metrics m25891a() {
        return f468g;
    }

    /* renamed from: h */
    private void m25861h() {
        this.f478k *= 2;
        this.f471b = (ArrayRow[]) Arrays.copyOf(this.f471b, this.f478k);
        Cache cVar = this.f475f;
        cVar.f467c = (SolverVariable[]) Arrays.copyOf(cVar.f467c, this.f478k);
        int i = this.f478k;
        this.f480m = new boolean[i];
        this.f479l = i;
        this.f481n = i;
        Metrics fVar = f468g;
        if (fVar != null) {
            fVar.f493d++;
            Metrics fVar2 = f468g;
            fVar2.f505p = Math.max(fVar2.f505p, this.f478k);
            Metrics fVar3 = f468g;
            fVar3.f489D = fVar3.f505p;
        }
    }

    /* renamed from: i */
    private void m25860i() {
        int i = 0;
        while (true) {
            ArrayRow[] bVarArr = this.f471b;
            if (i < bVarArr.length) {
                ArrayRow bVar = bVarArr[i];
                if (bVar != null) {
                    this.f475f.f465a.mo25852a(bVar);
                }
                this.f471b[i] = null;
                i++;
            } else {
                return;
            }
        }
    }

    /* renamed from: b */
    public void m25875b() {
        for (int i = 0; i < this.f475f.f467c.length; i++) {
            SolverVariable hVar = this.f475f.f467c[i];
            if (hVar != null) {
                hVar.m25847b();
            }
        }
        this.f475f.f466b.mo25851a(this.f482o, this.f483p);
        this.f483p = 0;
        Arrays.fill(this.f475f.f467c, (Object) null);
        HashMap<String, SolverVariable> hashMap = this.f476i;
        if (hashMap != null) {
            hashMap.clear();
        }
        this.f470a = 0;
        this.f477j.mo25855f();
        this.f473d = 1;
        for (int i2 = 0; i2 < this.f474e; i2++) {
            this.f471b[i2].f462c = false;
        }
        m25860i();
        this.f474e = 0;
    }

    /* renamed from: a */
    public SolverVariable m25876a(Object obj) {
        SolverVariable hVar = null;
        if (obj == null) {
            return null;
        }
        if (this.f473d + 1 >= this.f479l) {
            m25861h();
        }
        if (obj instanceof ConstraintAnchor) {
            ConstraintAnchor eVar = (ConstraintAnchor) obj;
            hVar = eVar.m26074b();
            if (hVar == null) {
                eVar.m26075a(this.f475f);
                hVar = eVar.m26074b();
            }
            if (hVar.f523a == -1 || hVar.f523a > this.f470a || this.f475f.f467c[hVar.f523a] == null) {
                if (hVar.f523a != -1) {
                    hVar.m25847b();
                }
                this.f470a++;
                this.f473d++;
                hVar.f523a = this.f470a;
                hVar.f528f = SolverVariable.EnumC0056a.UNRESTRICTED;
                this.f475f.f467c[this.f470a] = hVar;
            }
        }
        return hVar;
    }

    /* renamed from: c */
    public ArrayRow m25869c() {
        ArrayRow a = this.f475f.f465a.mo25853a();
        if (a == null) {
            a = new ArrayRow(this.f475f);
        } else {
            a.m25896c();
        }
        SolverVariable.m25850a();
        return a;
    }

    /* renamed from: d */
    public SolverVariable m25866d() {
        Metrics fVar = f468g;
        if (fVar != null) {
            fVar.f503n++;
        }
        if (this.f473d + 1 >= this.f479l) {
            m25861h();
        }
        SolverVariable a = m25882a(SolverVariable.EnumC0056a.SLACK, (String) null);
        this.f470a++;
        this.f473d++;
        a.f523a = this.f470a;
        this.f475f.f467c[this.f470a] = a;
        return a;
    }

    /* renamed from: e */
    public SolverVariable m25864e() {
        Metrics fVar = f468g;
        if (fVar != null) {
            fVar.f504o++;
        }
        if (this.f473d + 1 >= this.f479l) {
            m25861h();
        }
        SolverVariable a = m25882a(SolverVariable.EnumC0056a.SLACK, (String) null);
        this.f470a++;
        this.f473d++;
        a.f523a = this.f470a;
        this.f475f.f467c[this.f470a] = a;
        return a;
    }

    /* renamed from: b */
    private void m25874b(ArrayRow bVar) {
        bVar.m25909a(this, 0);
    }

    /* renamed from: a */
    void m25887a(ArrayRow bVar, int i, int i2) {
        bVar.m25894c(m25890a(i2, (String) null), i);
    }

    /* renamed from: a */
    public SolverVariable m25890a(int i, String str) {
        Metrics fVar = f468g;
        if (fVar != null) {
            fVar.f502m++;
        }
        if (this.f473d + 1 >= this.f479l) {
            m25861h();
        }
        SolverVariable a = m25882a(SolverVariable.EnumC0056a.ERROR, str);
        this.f470a++;
        this.f473d++;
        a.f523a = this.f470a;
        a.f525c = i;
        this.f475f.f467c[this.f470a] = a;
        this.f477j.mo25856d(a);
        return a;
    }

    /* renamed from: a */
    private SolverVariable m25882a(SolverVariable.EnumC0056a aVar, String str) {
        SolverVariable a = this.f475f.f466b.mo25853a();
        if (a == null) {
            a = new SolverVariable(aVar, str);
            a.m25848a(aVar, str);
        } else {
            a.m25847b();
            a.m25848a(aVar, str);
        }
        int i = this.f483p;
        int i2 = f469h;
        if (i >= i2) {
            f469h = i2 * 2;
            this.f482o = (SolverVariable[]) Arrays.copyOf(this.f482o, f469h);
        }
        SolverVariable[] hVarArr = this.f482o;
        int i3 = this.f483p;
        this.f483p = i3 + 1;
        hVarArr[i3] = a;
        return a;
    }

    /* renamed from: b */
    public int m25870b(Object obj) {
        SolverVariable b = ((ConstraintAnchor) obj).m26074b();
        if (b != null) {
            return (int) (b.f526d + 0.5f);
        }
        return 0;
    }

    /* renamed from: f */
    public void m25863f() throws Exception {
        Metrics fVar = f468g;
        if (fVar != null) {
            fVar.f494e++;
        }
        if (this.f472c) {
            Metrics fVar2 = f468g;
            if (fVar2 != null) {
                fVar2.f507r++;
            }
            boolean z = false;
            int i = 0;
            while (true) {
                if (i >= this.f474e) {
                    z = true;
                    break;
                } else if (!this.f471b[i].f464e) {
                    break;
                } else {
                    i++;
                }
            }
            if (!z) {
                m25886a(this.f477j);
                return;
            }
            Metrics fVar3 = f468g;
            if (fVar3 != null) {
                fVar3.f506q++;
            }
            m25859j();
            return;
        }
        m25886a(this.f477j);
    }

    /* renamed from: a */
    void m25886a(AbstractC0053a aVar) throws Exception {
        Metrics fVar = f468g;
        if (fVar != null) {
            fVar.f509t++;
            Metrics fVar2 = f468g;
            fVar2.f510u = Math.max(fVar2.f510u, this.f473d);
            Metrics fVar3 = f468g;
            fVar3.f511v = Math.max(fVar3.f511v, this.f474e);
        }
        m25868c((ArrayRow) aVar);
        m25873b(aVar);
        m25885a(aVar, false);
        m25859j();
    }

    /* renamed from: c */
    private final void m25868c(ArrayRow bVar) {
        if (this.f474e > 0) {
            bVar.f463d.m26109a(bVar, this.f471b);
            if (bVar.f463d.f248a == 0) {
                bVar.f464e = true;
            }
        }
    }

    /* renamed from: a */
    public void m25888a(ArrayRow bVar) {
        SolverVariable b;
        if (bVar != null) {
            Metrics fVar = f468g;
            if (fVar != null) {
                fVar.f495f++;
                if (bVar.f464e) {
                    f468g.f496g++;
                }
            }
            if (this.f474e + 1 >= this.f481n || this.f473d + 1 >= this.f479l) {
                m25861h();
            }
            boolean z = false;
            if (!bVar.f464e) {
                m25868c(bVar);
                if (!bVar.m25892e()) {
                    bVar.m25893d();
                    if (bVar.m25910a(this)) {
                        SolverVariable e = m25864e();
                        bVar.f460a = e;
                        m25865d(bVar);
                        this.f485r.mo25858a(bVar);
                        m25885a(this.f485r, true);
                        if (e.f524b == -1) {
                            if (bVar.f460a == e && (b = bVar.m25900b(e)) != null) {
                                Metrics fVar2 = f468g;
                                if (fVar2 != null) {
                                    fVar2.f499j++;
                                }
                                bVar.m25895c(b);
                            }
                            if (!bVar.f464e) {
                                bVar.f460a.m25845c(bVar);
                            }
                            this.f474e--;
                        }
                        z = true;
                    }
                    if (!bVar.m25912a()) {
                        return;
                    }
                } else {
                    return;
                }
            }
            if (!z) {
                m25865d(bVar);
            }
        }
    }

    /* renamed from: d */
    private final void m25865d(ArrayRow bVar) {
        if (this.f471b[this.f474e] != null) {
            this.f475f.f465a.mo25852a(this.f471b[this.f474e]);
        }
        this.f471b[this.f474e] = bVar;
        SolverVariable hVar = bVar.f460a;
        int i = this.f474e;
        hVar.f524b = i;
        this.f474e = i + 1;
        bVar.f460a.m25845c(bVar);
    }

    /* renamed from: a */
    private final int m25885a(AbstractC0053a aVar, boolean z) {
        Metrics fVar = f468g;
        if (fVar != null) {
            fVar.f497h++;
        }
        for (int i = 0; i < this.f473d; i++) {
            this.f480m[i] = false;
        }
        boolean z2 = false;
        int i2 = 0;
        while (!z2) {
            Metrics fVar2 = f468g;
            if (fVar2 != null) {
                fVar2.f498i++;
            }
            i2++;
            if (i2 >= this.f473d * 2) {
                return i2;
            }
            if (aVar.mo25854g() != null) {
                this.f480m[aVar.mo25854g().f523a] = true;
            }
            SolverVariable a = aVar.mo25857a(this, this.f480m);
            if (a != null) {
                if (this.f480m[a.f523a]) {
                    return i2;
                }
                this.f480m[a.f523a] = true;
            }
            if (a != null) {
                int i3 = -1;
                float f = Float.MAX_VALUE;
                for (int i4 = 0; i4 < this.f474e; i4++) {
                    ArrayRow bVar = this.f471b[i4];
                    if (bVar.f460a.f528f != SolverVariable.EnumC0056a.UNRESTRICTED && !bVar.f464e && bVar.m25908a(a)) {
                        float b = bVar.f463d.m26099b(a);
                        if (b < 0.0f) {
                            float f2 = (-bVar.f461b) / b;
                            if (f2 < f) {
                                i3 = i4;
                                f = f2;
                            }
                        }
                    }
                }
                if (i3 > -1) {
                    ArrayRow bVar2 = this.f471b[i3];
                    bVar2.f460a.f524b = -1;
                    Metrics fVar3 = f468g;
                    if (fVar3 != null) {
                        fVar3.f499j++;
                    }
                    bVar2.m25895c(a);
                    bVar2.f460a.f524b = i3;
                    bVar2.f460a.m25845c(bVar2);
                } else {
                    z2 = true;
                }
            } else {
                z2 = true;
            }
        }
        return i2;
    }

    /* renamed from: b */
    private int m25873b(AbstractC0053a aVar) throws Exception {
        float f;
        boolean z;
        int i = 0;
        while (true) {
            f = 0.0f;
            if (i >= this.f474e) {
                z = false;
                break;
            } else if (this.f471b[i].f460a.f528f != SolverVariable.EnumC0056a.UNRESTRICTED && this.f471b[i].f461b < 0.0f) {
                z = true;
                break;
            } else {
                i++;
            }
        }
        if (!z) {
            return 0;
        }
        boolean z2 = false;
        int i2 = 0;
        while (!z2) {
            Metrics fVar = f468g;
            if (fVar != null) {
                fVar.f500k++;
            }
            i2++;
            int i3 = 0;
            int i4 = -1;
            int i5 = -1;
            float f2 = Float.MAX_VALUE;
            int i6 = 0;
            while (i3 < this.f474e) {
                ArrayRow bVar = this.f471b[i3];
                if (bVar.f460a.f528f != SolverVariable.EnumC0056a.UNRESTRICTED && !bVar.f464e && bVar.f461b < f) {
                    int i7 = 1;
                    while (i7 < this.f473d) {
                        SolverVariable hVar = this.f475f.f467c[i7];
                        float b = bVar.f463d.m26099b(hVar);
                        if (b > f) {
                            int i8 = i6;
                            float f3 = f2;
                            int i9 = i5;
                            int i10 = i4;
                            for (int i11 = 0; i11 < 7; i11++) {
                                float f4 = hVar.f527e[i11] / b;
                                if ((f4 < f3 && i11 == i8) || i11 > i8) {
                                    i9 = i7;
                                    i10 = i3;
                                    f3 = f4;
                                    i8 = i11;
                                }
                            }
                            i4 = i10;
                            i5 = i9;
                            f2 = f3;
                            i6 = i8;
                        }
                        i7++;
                        f = 0.0f;
                    }
                }
                i3++;
                f = 0.0f;
            }
            if (i4 != -1) {
                ArrayRow bVar2 = this.f471b[i4];
                bVar2.f460a.f524b = -1;
                Metrics fVar2 = f468g;
                if (fVar2 != null) {
                    fVar2.f499j++;
                }
                bVar2.m25895c(this.f475f.f467c[i5]);
                bVar2.f460a.f524b = i4;
                bVar2.f460a.m25845c(bVar2);
            } else {
                z2 = true;
            }
            if (i2 > this.f473d / 2) {
                z2 = true;
            }
            f = 0.0f;
        }
        return i2;
    }

    /* renamed from: j */
    private void m25859j() {
        for (int i = 0; i < this.f474e; i++) {
            ArrayRow bVar = this.f471b[i];
            bVar.f460a.f526d = bVar.f461b;
        }
    }

    /* renamed from: g */
    public Cache m25862g() {
        return this.f475f;
    }

    /* renamed from: a */
    public void m25879a(SolverVariable hVar, SolverVariable hVar2, int i, int i2) {
        ArrayRow c = m25869c();
        SolverVariable d = m25866d();
        d.f525c = 0;
        c.m25903a(hVar, hVar2, d, i);
        if (i2 != 6) {
            m25887a(c, (int) (c.f463d.m26099b(d) * (-1.0f)), i2);
        }
        m25888a(c);
    }

    /* renamed from: a */
    public void m25877a(SolverVariable hVar, SolverVariable hVar2, boolean z) {
        ArrayRow c = m25869c();
        SolverVariable d = m25866d();
        d.f525c = 0;
        c.m25903a(hVar, hVar2, d, 0);
        if (z) {
            m25887a(c, (int) (c.f463d.m26099b(d) * (-1.0f)), 1);
        }
        m25888a(c);
    }

    /* renamed from: b */
    public void m25872b(SolverVariable hVar, SolverVariable hVar2, int i, int i2) {
        ArrayRow c = m25869c();
        SolverVariable d = m25866d();
        d.f525c = 0;
        c.m25898b(hVar, hVar2, d, i);
        if (i2 != 6) {
            m25887a(c, (int) (c.f463d.m26099b(d) * (-1.0f)), i2);
        }
        m25888a(c);
    }

    /* renamed from: b */
    public void m25871b(SolverVariable hVar, SolverVariable hVar2, boolean z) {
        ArrayRow c = m25869c();
        SolverVariable d = m25866d();
        d.f525c = 0;
        c.m25898b(hVar, hVar2, d, 0);
        if (z) {
            m25887a(c, (int) (c.f463d.m26099b(d) * (-1.0f)), 1);
        }
        m25888a(c);
    }

    /* renamed from: a */
    public void m25880a(SolverVariable hVar, SolverVariable hVar2, int i, float f, SolverVariable hVar3, SolverVariable hVar4, int i2, int i3) {
        ArrayRow c = m25869c();
        c.m25905a(hVar, hVar2, i, f, hVar3, hVar4, i2);
        if (i3 != 6) {
            c.m25909a(this, i3);
        }
        m25888a(c);
    }

    /* renamed from: a */
    public void m25878a(SolverVariable hVar, SolverVariable hVar2, SolverVariable hVar3, SolverVariable hVar4, float f, int i) {
        ArrayRow c = m25869c();
        c.m25902a(hVar, hVar2, hVar3, hVar4, f);
        if (i != 6) {
            c.m25909a(this, i);
        }
        m25888a(c);
    }

    /* renamed from: c */
    public ArrayRow m25867c(SolverVariable hVar, SolverVariable hVar2, int i, int i2) {
        ArrayRow c = m25869c();
        c.m25906a(hVar, hVar2, i);
        if (i2 != 6) {
            c.m25909a(this, i2);
        }
        m25888a(c);
        return c;
    }

    /* renamed from: a */
    public void m25881a(SolverVariable hVar, int i) {
        int i2 = hVar.f524b;
        if (hVar.f524b != -1) {
            ArrayRow bVar = this.f471b[i2];
            if (bVar.f464e) {
                bVar.f461b = i;
            } else if (bVar.f463d.f248a == 0) {
                bVar.f464e = true;
                bVar.f461b = i;
            } else {
                ArrayRow c = m25869c();
                c.m25899b(hVar, i);
                m25888a(c);
            }
        } else {
            ArrayRow c2 = m25869c();
            c2.m25907a(hVar, i);
            m25888a(c2);
        }
    }

    /* renamed from: a */
    public static ArrayRow m25884a(LinearSystem eVar, SolverVariable hVar, SolverVariable hVar2, SolverVariable hVar3, float f, boolean z) {
        ArrayRow c = eVar.m25869c();
        if (z) {
            eVar.m25874b(c);
        }
        return c.m25904a(hVar, hVar2, hVar3, f);
    }

    /* renamed from: a */
    public void m25889a(ConstraintWidget fVar, ConstraintWidget fVar2, float f, int i) {
        SolverVariable a = m25876a(fVar.mo25958a(ConstraintAnchor.EnumC0048c.LEFT));
        SolverVariable a2 = m25876a(fVar.mo25958a(ConstraintAnchor.EnumC0048c.TOP));
        SolverVariable a3 = m25876a(fVar.mo25958a(ConstraintAnchor.EnumC0048c.RIGHT));
        SolverVariable a4 = m25876a(fVar.mo25958a(ConstraintAnchor.EnumC0048c.BOTTOM));
        SolverVariable a5 = m25876a(fVar2.mo25958a(ConstraintAnchor.EnumC0048c.LEFT));
        SolverVariable a6 = m25876a(fVar2.mo25958a(ConstraintAnchor.EnumC0048c.TOP));
        SolverVariable a7 = m25876a(fVar2.mo25958a(ConstraintAnchor.EnumC0048c.RIGHT));
        SolverVariable a8 = m25876a(fVar2.mo25958a(ConstraintAnchor.EnumC0048c.BOTTOM));
        ArrayRow c = m25869c();
        double d = f;
        double d2 = i;
        c.m25897b(a2, a4, a6, a8, (float) (Math.sin(d) * d2));
        m25888a(c);
        ArrayRow c2 = m25869c();
        c2.m25897b(a, a3, a5, a7, (float) (Math.cos(d) * d2));
        m25888a(c2);
    }
}
