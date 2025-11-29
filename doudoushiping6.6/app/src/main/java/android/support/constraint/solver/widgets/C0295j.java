package android.support.constraint.solver.widgets;

import android.support.constraint.solver.C0275e;
import android.support.constraint.solver.SolverVariable;
import android.support.constraint.solver.widgets.ConstraintAnchor;
import com.xiaomi.mipush.sdk.C16737c;

/* renamed from: android.support.constraint.solver.widgets.j */
/* loaded from: classes3.dex */
public class C0295j extends C0297l {

    /* renamed from: h */
    public static final int f926h = 0;

    /* renamed from: i */
    public static final int f927i = 1;

    /* renamed from: j */
    public static final int f928j = 2;

    /* renamed from: k */
    public static final int f929k = 3;

    /* renamed from: l */
    public static final int f930l = 4;

    /* renamed from: m */
    public static final int f931m = 5;

    /* renamed from: a */
    ConstraintAnchor f932a;

    /* renamed from: b */
    float f933b;

    /* renamed from: c */
    C0295j f934c;

    /* renamed from: d */
    float f935d;

    /* renamed from: e */
    C0295j f936e;

    /* renamed from: f */
    float f937f;

    /* renamed from: s */
    private C0295j f939s;

    /* renamed from: t */
    private float f940t;

    /* renamed from: g */
    int f938g = 0;

    /* renamed from: u */
    private C0296k f941u = null;

    /* renamed from: v */
    private int f942v = 1;

    /* renamed from: w */
    private C0296k f943w = null;

    /* renamed from: x */
    private int f944x = 1;

    /* renamed from: a */
    String m71717a(int i) {
        return i == 1 ? "DIRECT" : i == 2 ? "CENTER" : i == 3 ? "MATCH" : i == 4 ? "CHAIN" : i == 5 ? "BARRIER" : "UNCONNECTED";
    }

    public C0295j(ConstraintAnchor constraintAnchor) {
        this.f932a = constraintAnchor;
    }

    @Override // android.support.constraint.solver.widgets.C0297l
    /* renamed from: a */
    public void mo71703a(C0296k kVar) {
        C0296k kVar2 = this.f941u;
        if (kVar2 == kVar) {
            this.f941u = null;
            this.f935d = this.f942v;
        } else if (kVar2 == this.f943w) {
            this.f943w = null;
            this.f940t = this.f944x;
        }
        mo71704a();
    }

    public String toString() {
        if (this.f950r != 1) {
            return "{ " + this.f932a + " UNRESOLVED} type: " + m71717a(this.f938g);
        } else if (this.f936e == this) {
            return "[" + this.f932a + ", RESOLVED: " + this.f937f + "]  type: " + m71717a(this.f938g);
        } else {
            return "[" + this.f932a + ", RESOLVED: " + this.f936e + C16737c.f52579I + this.f937f + "] type: " + m71717a(this.f938g);
        }
    }

    /* renamed from: a */
    public void m71714a(C0295j jVar, float f) {
        if (this.f950r == 0 || !(this.f936e == jVar || this.f937f == f)) {
            this.f936e = jVar;
            this.f937f = f;
            if (this.f950r == 1) {
                m71700e();
            }
            m71698g();
        }
    }

    @Override // android.support.constraint.solver.widgets.C0297l
    /* renamed from: a */
    public void mo71704a() {
        C0295j jVar;
        C0295j jVar2;
        C0295j jVar3;
        C0295j jVar4;
        C0295j jVar5;
        C0295j jVar6;
        float f;
        float f2;
        float f3;
        float f4;
        C0295j jVar7;
        boolean z = true;
        if (this.f950r != 1 && this.f938g != 4) {
            C0296k kVar = this.f941u;
            if (kVar != null) {
                if (kVar.f950r == 1) {
                    this.f935d = this.f942v * this.f941u.f945a;
                } else {
                    return;
                }
            }
            C0296k kVar2 = this.f943w;
            if (kVar2 != null) {
                if (kVar2.f950r == 1) {
                    this.f940t = this.f944x * this.f943w.f945a;
                } else {
                    return;
                }
            }
            if (this.f938g == 1 && ((jVar7 = this.f934c) == null || jVar7.f950r == 1)) {
                C0295j jVar8 = this.f934c;
                if (jVar8 == null) {
                    this.f936e = this;
                    this.f937f = this.f935d;
                } else {
                    this.f936e = jVar8.f936e;
                    this.f937f = jVar8.f937f + this.f935d;
                }
                m71698g();
            } else if (this.f938g == 2 && (jVar4 = this.f934c) != null && jVar4.f950r == 1 && (jVar5 = this.f939s) != null && (jVar6 = jVar5.f934c) != null && jVar6.f950r == 1) {
                if (C0275e.m72037a() != null) {
                    C0275e.m72037a().f694w++;
                }
                this.f936e = this.f934c.f936e;
                C0295j jVar9 = this.f939s;
                jVar9.f936e = jVar9.f934c.f936e;
                int i = 0;
                if (!(this.f932a.f707e == ConstraintAnchor.Type.RIGHT || this.f932a.f707e == ConstraintAnchor.Type.BOTTOM)) {
                    z = false;
                }
                if (z) {
                    f2 = this.f934c.f937f;
                    f = this.f939s.f934c.f937f;
                } else {
                    f2 = this.f939s.f934c.f937f;
                    f = this.f934c.f937f;
                }
                float f5 = f2 - f;
                if (this.f932a.f707e == ConstraintAnchor.Type.LEFT || this.f932a.f707e == ConstraintAnchor.Type.RIGHT) {
                    f4 = f5 - this.f932a.f706d.m71927M();
                    f3 = this.f932a.f706d.f804aq;
                } else {
                    f4 = f5 - this.f932a.f706d.m71923Q();
                    f3 = this.f932a.f706d.f805ar;
                }
                i = this.f932a.m71951e();
                int e = this.f939s.f932a.m71951e();
                if (this.f932a.m71949g() == this.f939s.f932a.m71949g()) {
                    f3 = 0.5f;
                    e = 0;
                }
                float f6 = i;
                float f7 = e;
                float f8 = (f4 - f6) - f7;
                if (z) {
                    C0295j jVar10 = this.f939s;
                    jVar10.f937f = jVar10.f934c.f937f + f7 + (f8 * f3);
                    this.f937f = (this.f934c.f937f - f6) - (f8 * (1.0f - f3));
                } else {
                    this.f937f = this.f934c.f937f + f6 + (f8 * f3);
                    C0295j jVar11 = this.f939s;
                    jVar11.f937f = (jVar11.f934c.f937f - f7) - (f8 * (1.0f - f3));
                }
                m71698g();
                this.f939s.m71698g();
            } else if (this.f938g == 3 && (jVar = this.f934c) != null && jVar.f950r == 1 && (jVar2 = this.f939s) != null && (jVar3 = jVar2.f934c) != null && jVar3.f950r == 1) {
                if (C0275e.m72037a() != null) {
                    C0275e.m72037a().f695x++;
                }
                C0295j jVar12 = this.f934c;
                this.f936e = jVar12.f936e;
                C0295j jVar13 = this.f939s;
                C0295j jVar14 = jVar13.f934c;
                jVar13.f936e = jVar14.f936e;
                this.f937f = jVar12.f937f + this.f935d;
                jVar13.f937f = jVar14.f937f + jVar13.f935d;
                m71698g();
                this.f939s.m71698g();
            } else if (this.f938g == 5) {
                this.f932a.f706d.mo71814c();
            }
        }
    }

    /* renamed from: b */
    public void m71711b(int i) {
        this.f938g = i;
    }

    @Override // android.support.constraint.solver.widgets.C0297l
    /* renamed from: b */
    public void mo71701b() {
        super.mo71701b();
        this.f934c = null;
        this.f935d = 0.0f;
        this.f941u = null;
        this.f942v = 1;
        this.f943w = null;
        this.f944x = 1;
        this.f936e = null;
        this.f937f = 0.0f;
        this.f933b = 0.0f;
        this.f939s = null;
        this.f940t = 0.0f;
        this.f938g = 0;
    }

    /* renamed from: c */
    public void m71708c() {
        ConstraintAnchor g = this.f932a.m71949g();
        if (g != null) {
            if (g.m71949g() == this.f932a) {
                this.f938g = 4;
                g.m71971a().f938g = 4;
            }
            int e = this.f932a.m71951e();
            if (this.f932a.f707e == ConstraintAnchor.Type.RIGHT || this.f932a.f707e == ConstraintAnchor.Type.BOTTOM) {
                e = -e;
            }
            m71713a(g.m71971a(), e);
        }
    }

    /* renamed from: a */
    public void m71716a(int i, C0295j jVar, int i2) {
        this.f938g = i;
        this.f934c = jVar;
        this.f935d = i2;
        this.f934c.m71702a(this);
    }

    /* renamed from: a */
    public void m71713a(C0295j jVar, int i) {
        this.f934c = jVar;
        this.f935d = i;
        this.f934c.m71702a(this);
    }

    /* renamed from: a */
    public void m71712a(C0295j jVar, int i, C0296k kVar) {
        this.f934c = jVar;
        this.f934c.m71702a(this);
        this.f941u = kVar;
        this.f942v = i;
        this.f941u.m71702a(this);
    }

    /* renamed from: b */
    public void m71710b(C0295j jVar, float f) {
        this.f939s = jVar;
        this.f940t = f;
    }

    /* renamed from: b */
    public void m71709b(C0295j jVar, int i, C0296k kVar) {
        this.f939s = jVar;
        this.f943w = kVar;
        this.f944x = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m71715a(C0275e eVar) {
        SolverVariable b = this.f932a.m71958b();
        C0295j jVar = this.f936e;
        if (jVar == null) {
            eVar.m72012b(b, (int) this.f937f);
        } else {
            eVar.m72002c(b, eVar.m72017a(jVar.f932a), (int) this.f937f, 6);
        }
    }

    /* renamed from: d */
    public float m71707d() {
        return this.f937f;
    }
}
