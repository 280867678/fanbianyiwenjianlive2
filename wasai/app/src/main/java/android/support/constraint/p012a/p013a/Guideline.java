package android.support.constraint.p012a.p013a;

import android.support.constraint.p012a.LinearSystem;
import android.support.constraint.p012a.SolverVariable;
import android.support.constraint.p012a.p013a.ConstraintAnchor;
import android.support.constraint.p012a.p013a.ConstraintWidget;
import java.util.ArrayList;

/* renamed from: android.support.constraint.a.a.i */
/* loaded from: classes.dex */
public class Guideline extends ConstraintWidget {

    /* renamed from: ai */
    protected float f420ai = -1.0f;

    /* renamed from: aj */
    protected int f421aj = -1;

    /* renamed from: ak */
    protected int f422ak = -1;

    /* renamed from: al */
    private ConstraintAnchor f423al = this.f373t;

    /* renamed from: am */
    private int f424am = 0;

    /* renamed from: an */
    private boolean f425an = false;

    /* renamed from: ao */
    private int f426ao = 0;

    /* renamed from: ap */
    private Rectangle f427ap = new Rectangle();

    /* renamed from: aq */
    private int f428aq = 8;

    @Override // android.support.constraint.p012a.p013a.ConstraintWidget
    /* renamed from: a */
    public boolean mo25960a() {
        return true;
    }

    public Guideline() {
        this.f309B.clear();
        this.f309B.add(this.f423al);
        int length = this.f308A.length;
        for (int i = 0; i < length; i++) {
            this.f308A[i] = this.f423al;
        }
    }

    /* renamed from: a */
    public void m25959a(int i) {
        if (this.f424am != i) {
            this.f424am = i;
            this.f309B.clear();
            if (this.f424am == 1) {
                this.f423al = this.f372s;
            } else {
                this.f423al = this.f373t;
            }
            this.f309B.add(this.f423al);
            int length = this.f308A.length;
            for (int i2 = 0; i2 < length; i2++) {
                this.f308A[i2] = this.f423al;
            }
        }
    }

    /* renamed from: J */
    public int m25961J() {
        return this.f424am;
    }

    @Override // android.support.constraint.p012a.p013a.ConstraintWidget
    /* renamed from: a */
    public ConstraintAnchor mo25958a(ConstraintAnchor.EnumC0048c cVar) {
        switch (cVar) {
            case LEFT:
            case RIGHT:
                if (this.f424am == 1) {
                    return this.f423al;
                }
                break;
            case TOP:
            case BOTTOM:
                if (this.f424am == 0) {
                    return this.f423al;
                }
                break;
            case BASELINE:
            case CENTER:
            case CENTER_X:
            case CENTER_Y:
            case NONE:
                return null;
        }
        throw new AssertionError(cVar.name());
    }

    @Override // android.support.constraint.p012a.p013a.ConstraintWidget
    /* renamed from: C */
    public ArrayList<ConstraintAnchor> mo25962C() {
        return this.f309B;
    }

    /* renamed from: e */
    public void m25954e(float f) {
        if (f > -1.0f) {
            this.f420ai = f;
            this.f421aj = -1;
            this.f422ak = -1;
        }
    }

    /* renamed from: u */
    public void m25953u(int i) {
        if (i > -1) {
            this.f420ai = -1.0f;
            this.f421aj = i;
            this.f422ak = -1;
        }
    }

    /* renamed from: v */
    public void m25952v(int i) {
        if (i > -1) {
            this.f420ai = -1.0f;
            this.f421aj = -1;
            this.f422ak = i;
        }
    }

    @Override // android.support.constraint.p012a.p013a.ConstraintWidget
    /* renamed from: b */
    public void mo25956b(int i) {
        ConstraintWidget k = m26015k();
        if (k != null) {
            if (m25961J() == 1) {
                this.f373t.m26079a().m25943a(1, k.f373t.m26079a(), 0);
                this.f375v.m26079a().m25943a(1, k.f373t.m26079a(), 0);
                if (this.f421aj != -1) {
                    this.f372s.m26079a().m25943a(1, k.f372s.m26079a(), this.f421aj);
                    this.f374u.m26079a().m25943a(1, k.f372s.m26079a(), this.f421aj);
                } else if (this.f422ak != -1) {
                    this.f372s.m26079a().m25943a(1, k.f374u.m26079a(), -this.f422ak);
                    this.f374u.m26079a().m25943a(1, k.f374u.m26079a(), -this.f422ak);
                } else if (this.f420ai != -1.0f && k.m26062F() == ConstraintWidget.EnumC0050a.FIXED) {
                    int i2 = (int) (k.f312E * this.f420ai);
                    this.f372s.m26079a().m25943a(1, k.f372s.m26079a(), i2);
                    this.f374u.m26079a().m25943a(1, k.f372s.m26079a(), i2);
                }
            } else {
                this.f372s.m26079a().m25943a(1, k.f372s.m26079a(), 0);
                this.f374u.m26079a().m25943a(1, k.f372s.m26079a(), 0);
                if (this.f421aj != -1) {
                    this.f373t.m26079a().m25943a(1, k.f373t.m26079a(), this.f421aj);
                    this.f375v.m26079a().m25943a(1, k.f373t.m26079a(), this.f421aj);
                } else if (this.f422ak != -1) {
                    this.f373t.m26079a().m25943a(1, k.f375v.m26079a(), -this.f422ak);
                    this.f375v.m26079a().m25943a(1, k.f375v.m26079a(), -this.f422ak);
                } else if (this.f420ai != -1.0f && k.m26061G() == ConstraintWidget.EnumC0050a.FIXED) {
                    int i3 = (int) (k.f313F * this.f420ai);
                    this.f373t.m26079a().m25943a(1, k.f373t.m26079a(), i3);
                    this.f375v.m26079a().m25943a(1, k.f373t.m26079a(), i3);
                }
            }
        }
    }

    @Override // android.support.constraint.p012a.p013a.ConstraintWidget
    /* renamed from: a */
    public void mo25957a(LinearSystem eVar) {
        ConstraintWidgetContainer gVar = (ConstraintWidgetContainer) m26015k();
        if (gVar != null) {
            ConstraintAnchor a = gVar.mo25958a(ConstraintAnchor.EnumC0048c.LEFT);
            ConstraintAnchor a2 = gVar.mo25958a(ConstraintAnchor.EnumC0048c.RIGHT);
            boolean z = this.f311D != null && this.f311D.f310C[0] == ConstraintWidget.EnumC0050a.WRAP_CONTENT;
            if (this.f424am == 0) {
                a = gVar.mo25958a(ConstraintAnchor.EnumC0048c.TOP);
                a2 = gVar.mo25958a(ConstraintAnchor.EnumC0048c.BOTTOM);
                z = this.f311D != null && this.f311D.f310C[1] == ConstraintWidget.EnumC0050a.WRAP_CONTENT;
            }
            if (this.f421aj != -1) {
                SolverVariable a3 = eVar.m25876a(this.f423al);
                eVar.m25867c(a3, eVar.m25876a(a), this.f421aj, 6);
                if (z) {
                    eVar.m25879a(eVar.m25876a(a2), a3, 0, 5);
                }
            } else if (this.f422ak != -1) {
                SolverVariable a4 = eVar.m25876a(this.f423al);
                SolverVariable a5 = eVar.m25876a(a2);
                eVar.m25867c(a4, a5, -this.f422ak, 6);
                if (z) {
                    eVar.m25879a(a4, eVar.m25876a(a), 0, 5);
                    eVar.m25879a(a5, a4, 0, 5);
                }
            } else if (this.f420ai != -1.0f) {
                eVar.m25888a(LinearSystem.m25884a(eVar, eVar.m25876a(this.f423al), eVar.m25876a(a), eVar.m25876a(a2), this.f420ai, this.f425an));
            }
        }
    }

    @Override // android.support.constraint.p012a.p013a.ConstraintWidget
    /* renamed from: c */
    public void mo25955c(LinearSystem eVar) {
        if (m26015k() != null) {
            int b = eVar.m25870b(this.f423al);
            if (this.f424am == 1) {
                m26020h(b);
                m26018i(0);
                m26014k(m26015k().m26001r());
                m26016j(0);
                return;
            }
            m26020h(0);
            m26018i(b);
            m26016j(m26015k().m26005p());
            m26014k(0);
        }
    }
}
