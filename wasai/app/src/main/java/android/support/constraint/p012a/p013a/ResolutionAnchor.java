package android.support.constraint.p012a.p013a;

import android.support.constraint.p012a.LinearSystem;
import android.support.constraint.p012a.SolverVariable;
import android.support.constraint.p012a.p013a.ConstraintAnchor;

/* renamed from: android.support.constraint.a.a.m */
/* loaded from: classes.dex */
public class ResolutionAnchor extends ResolutionNode {

    /* renamed from: a */
    ConstraintAnchor f433a;

    /* renamed from: b */
    float f434b;

    /* renamed from: c */
    ResolutionAnchor f435c;

    /* renamed from: d */
    float f436d;

    /* renamed from: e */
    ResolutionAnchor f437e;

    /* renamed from: f */
    float f438f;

    /* renamed from: j */
    private ResolutionAnchor f440j;

    /* renamed from: k */
    private float f441k;

    /* renamed from: g */
    int f439g = 0;

    /* renamed from: l */
    private ResolutionDimension f442l = null;

    /* renamed from: m */
    private int f443m = 1;

    /* renamed from: n */
    private ResolutionDimension f444n = null;

    /* renamed from: o */
    private int f445o = 1;

    /* renamed from: a */
    String m25944a(int i) {
        return i == 1 ? "DIRECT" : i == 2 ? "CENTER" : i == 3 ? "MATCH" : i == 4 ? "CHAIN" : i == 5 ? "BARRIER" : "UNCONNECTED";
    }

    public ResolutionAnchor(ConstraintAnchor eVar) {
        this.f433a = eVar;
    }

    public String toString() {
        if (this.f448i != 1) {
            return "{ " + this.f433a + " UNRESOLVED} type: " + m25944a(this.f439g);
        } else if (this.f437e == this) {
            return "[" + this.f433a + ", RESOLVED: " + this.f438f + "]  type: " + m25944a(this.f439g);
        } else {
            return "[" + this.f433a + ", RESOLVED: " + this.f437e + ":" + this.f438f + "] type: " + m25944a(this.f439g);
        }
    }

    /* renamed from: a */
    public void m25942a(ResolutionAnchor mVar, float f) {
        if (this.f448i == 0 || !(this.f437e == mVar || this.f438f == f)) {
            this.f437e = mVar;
            this.f438f = f;
            if (this.f448i == 1) {
                m25928e();
            }
            m25927f();
        }
    }

    @Override // android.support.constraint.p012a.p013a.ResolutionNode
    /* renamed from: a */
    public void mo25931a() {
        ResolutionAnchor mVar;
        ResolutionAnchor mVar2;
        ResolutionAnchor mVar3;
        ResolutionAnchor mVar4;
        ResolutionAnchor mVar5;
        ResolutionAnchor mVar6;
        float f;
        float f2;
        float f3;
        ResolutionAnchor mVar7;
        boolean z = true;
        if (this.f448i != 1 && this.f439g != 4) {
            ResolutionDimension nVar = this.f442l;
            if (nVar != null) {
                if (nVar.f448i == 1) {
                    this.f436d = this.f443m * this.f442l.f446a;
                } else {
                    return;
                }
            }
            ResolutionDimension nVar2 = this.f444n;
            if (nVar2 != null) {
                if (nVar2.f448i == 1) {
                    this.f441k = this.f445o * this.f444n.f446a;
                } else {
                    return;
                }
            }
            if (this.f439g == 1 && ((mVar7 = this.f435c) == null || mVar7.f448i == 1)) {
                ResolutionAnchor mVar8 = this.f435c;
                if (mVar8 == null) {
                    this.f437e = this;
                    this.f438f = this.f436d;
                } else {
                    this.f437e = mVar8.f437e;
                    this.f438f = mVar8.f438f + this.f436d;
                }
                m25927f();
            } else if (this.f439g == 2 && (mVar4 = this.f435c) != null && mVar4.f448i == 1 && (mVar5 = this.f440j) != null && (mVar6 = mVar5.f435c) != null && mVar6.f448i == 1) {
                if (LinearSystem.m25891a() != null) {
                    LinearSystem.m25891a().f512w++;
                }
                this.f437e = this.f435c.f437e;
                ResolutionAnchor mVar9 = this.f440j;
                mVar9.f437e = mVar9.f435c.f437e;
                int i = 0;
                if (!(this.f433a.f280b == ConstraintAnchor.EnumC0048c.RIGHT || this.f433a.f280b == ConstraintAnchor.EnumC0048c.BOTTOM)) {
                    z = false;
                }
                if (z) {
                    f = this.f435c.f438f - this.f440j.f435c.f438f;
                } else {
                    f = this.f440j.f435c.f438f - this.f435c.f438f;
                }
                if (this.f433a.f280b == ConstraintAnchor.EnumC0048c.LEFT || this.f433a.f280b == ConstraintAnchor.EnumC0048c.RIGHT) {
                    f3 = f - this.f433a.f279a.m26005p();
                    f2 = this.f433a.f279a.f325S;
                } else {
                    f3 = f - this.f433a.f279a.m26001r();
                    f2 = this.f433a.f279a.f326T;
                }
                i = this.f433a.m26071e();
                int e = this.f440j.f433a.m26071e();
                if (this.f433a.m26069g() == this.f440j.f433a.m26069g()) {
                    f2 = 0.5f;
                    e = 0;
                }
                float f4 = i;
                float f5 = e;
                float f6 = (f3 - f4) - f5;
                if (z) {
                    ResolutionAnchor mVar10 = this.f440j;
                    mVar10.f438f = mVar10.f435c.f438f + f5 + (f6 * f2);
                    this.f438f = (this.f435c.f438f - f4) - (f6 * (1.0f - f2));
                } else {
                    this.f438f = this.f435c.f438f + f4 + (f6 * f2);
                    ResolutionAnchor mVar11 = this.f440j;
                    mVar11.f438f = (mVar11.f435c.f438f - f5) - (f6 * (1.0f - f2));
                }
                m25927f();
                this.f440j.m25927f();
            } else if (this.f439g == 3 && (mVar = this.f435c) != null && mVar.f448i == 1 && (mVar2 = this.f440j) != null && (mVar3 = mVar2.f435c) != null && mVar3.f448i == 1) {
                if (LinearSystem.m25891a() != null) {
                    LinearSystem.m25891a().f513x++;
                }
                ResolutionAnchor mVar12 = this.f435c;
                this.f437e = mVar12.f437e;
                ResolutionAnchor mVar13 = this.f440j;
                ResolutionAnchor mVar14 = mVar13.f435c;
                mVar13.f437e = mVar14.f437e;
                this.f438f = mVar12.f438f + this.f436d;
                mVar13.f438f = mVar14.f438f + mVar13.f436d;
                m25927f();
                this.f440j.m25927f();
            } else if (this.f439g == 5) {
                this.f433a.f279a.mo26036c();
            }
        }
    }

    /* renamed from: b */
    public void m25938b(int i) {
        this.f439g = i;
    }

    @Override // android.support.constraint.p012a.p013a.ResolutionNode
    /* renamed from: b */
    public void mo25929b() {
        super.mo25929b();
        this.f435c = null;
        this.f436d = 0.0f;
        this.f442l = null;
        this.f443m = 1;
        this.f444n = null;
        this.f445o = 1;
        this.f437e = null;
        this.f438f = 0.0f;
        this.f434b = 0.0f;
        this.f440j = null;
        this.f441k = 0.0f;
        this.f439g = 0;
    }

    /* renamed from: c */
    public void m25935c() {
        ConstraintAnchor g = this.f433a.m26069g();
        if (g != null) {
            if (g.m26069g() == this.f433a) {
                this.f439g = 4;
                g.m26079a().f439g = 4;
            }
            int e = this.f433a.m26071e();
            if (this.f433a.f280b == ConstraintAnchor.EnumC0048c.RIGHT || this.f433a.f280b == ConstraintAnchor.EnumC0048c.BOTTOM) {
                e = -e;
            }
            m25941a(g.m26079a(), e);
        }
    }

    /* renamed from: a */
    public void m25943a(int i, ResolutionAnchor mVar, int i2) {
        this.f439g = i;
        this.f435c = mVar;
        this.f436d = i2;
        this.f435c.m25930a(this);
    }

    /* renamed from: a */
    public void m25941a(ResolutionAnchor mVar, int i) {
        this.f435c = mVar;
        this.f436d = i;
        this.f435c.m25930a(this);
    }

    /* renamed from: a */
    public void m25940a(ResolutionAnchor mVar, int i, ResolutionDimension nVar) {
        this.f435c = mVar;
        this.f435c.m25930a(this);
        this.f442l = nVar;
        this.f443m = i;
        this.f442l.m25930a(this);
    }

    /* renamed from: b */
    public void m25937b(ResolutionAnchor mVar, float f) {
        this.f440j = mVar;
        this.f441k = f;
    }

    /* renamed from: b */
    public void m25936b(ResolutionAnchor mVar, int i, ResolutionDimension nVar) {
        this.f440j = mVar;
        this.f444n = nVar;
        this.f445o = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m25939a(LinearSystem eVar) {
        SolverVariable b = this.f433a.m26074b();
        ResolutionAnchor mVar = this.f437e;
        if (mVar == null) {
            eVar.m25881a(b, (int) (this.f438f + 0.5f));
        } else {
            eVar.m25867c(b, eVar.m25876a(mVar.f433a), (int) (this.f438f + 0.5f), 6);
        }
    }

    /* renamed from: d */
    public float m25934d() {
        return this.f438f;
    }
}
