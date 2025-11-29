package android.support.constraint.p012a.p013a;

import android.support.constraint.p012a.LinearSystem;
import android.support.constraint.p012a.SolverVariable;
import android.support.constraint.p012a.p013a.ConstraintWidget;
import java.util.ArrayList;

/* compiled from: Barrier.java */
/* renamed from: android.support.constraint.a.a.b */
/* loaded from: classes.dex */
public class C0044b extends Helper {

    /* renamed from: ak */
    private int f259ak = 0;

    /* renamed from: al */
    private ArrayList<ResolutionAnchor> f260al = new ArrayList<>(4);

    /* renamed from: am */
    private boolean f261am = true;

    @Override // android.support.constraint.p012a.p013a.ConstraintWidget
    /* renamed from: a */
    public boolean mo25960a() {
        return true;
    }

    /* renamed from: a */
    public void m26086a(int i) {
        this.f259ak = i;
    }

    /* renamed from: a */
    public void m26085a(boolean z) {
        this.f261am = z;
    }

    @Override // android.support.constraint.p012a.p013a.ConstraintWidget
    /* renamed from: b */
    public void mo26043b() {
        super.mo26043b();
        this.f260al.clear();
    }

    @Override // android.support.constraint.p012a.p013a.ConstraintWidget
    /* renamed from: b */
    public void mo25956b(int i) {
        ResolutionAnchor mVar;
        ResolutionAnchor mVar2;
        if (this.f311D != null && ((ConstraintWidgetContainer) this.f311D).m25970u(2)) {
            switch (this.f259ak) {
                case 0:
                    mVar = this.f372s.m26079a();
                    break;
                case 1:
                    mVar = this.f374u.m26079a();
                    break;
                case 2:
                    mVar = this.f373t.m26079a();
                    break;
                case 3:
                    mVar = this.f375v.m26079a();
                    break;
                default:
                    return;
            }
            mVar.m25938b(5);
            int i2 = this.f259ak;
            if (i2 == 0 || i2 == 1) {
                this.f373t.m26079a().m25942a((ResolutionAnchor) null, 0.0f);
                this.f375v.m26079a().m25942a((ResolutionAnchor) null, 0.0f);
            } else {
                this.f372s.m26079a().m25942a((ResolutionAnchor) null, 0.0f);
                this.f374u.m26079a().m25942a((ResolutionAnchor) null, 0.0f);
            }
            this.f260al.clear();
            for (int i3 = 0; i3 < this.f431aj; i3++) {
                ConstraintWidget fVar = this.f430ai[i3];
                if (this.f261am || fVar.mo25960a()) {
                    switch (this.f259ak) {
                        case 0:
                            mVar2 = fVar.f372s.m26079a();
                            break;
                        case 1:
                            mVar2 = fVar.f374u.m26079a();
                            break;
                        case 2:
                            mVar2 = fVar.f373t.m26079a();
                            break;
                        case 3:
                            mVar2 = fVar.f375v.m26079a();
                            break;
                        default:
                            mVar2 = null;
                            break;
                    }
                    if (mVar2 != null) {
                        this.f260al.add(mVar2);
                        mVar2.m25930a(mVar);
                    }
                }
            }
        }
    }

    @Override // android.support.constraint.p012a.p013a.ConstraintWidget
    /* renamed from: c */
    public void mo26036c() {
        ResolutionAnchor mVar;
        float f = Float.MAX_VALUE;
        switch (this.f259ak) {
            case 0:
                mVar = this.f372s.m26079a();
                break;
            case 1:
                mVar = this.f374u.m26079a();
                f = 0.0f;
                break;
            case 2:
                mVar = this.f373t.m26079a();
                break;
            case 3:
                mVar = this.f375v.m26079a();
                f = 0.0f;
                break;
            default:
                return;
        }
        int size = this.f260al.size();
        ResolutionAnchor mVar2 = null;
        for (int i = 0; i < size; i++) {
            ResolutionAnchor mVar3 = this.f260al.get(i);
            if (mVar3.f448i == 1) {
                int i2 = this.f259ak;
                if (i2 == 0 || i2 == 2) {
                    if (mVar3.f438f < f) {
                        f = mVar3.f438f;
                        mVar2 = mVar3.f437e;
                    }
                } else if (mVar3.f438f > f) {
                    f = mVar3.f438f;
                    mVar2 = mVar3.f437e;
                }
            } else {
                return;
            }
        }
        if (LinearSystem.m25891a() != null) {
            LinearSystem.m25891a().f515z++;
        }
        mVar.f437e = mVar2;
        mVar.f438f = f;
        mVar.m25927f();
        switch (this.f259ak) {
            case 0:
                this.f374u.m26079a().m25942a(mVar2, f);
                return;
            case 1:
                this.f372s.m26079a().m25942a(mVar2, f);
                return;
            case 2:
                this.f375v.m26079a().m25942a(mVar2, f);
                return;
            case 3:
                this.f373t.m26079a().m25942a(mVar2, f);
                return;
            default:
                return;
        }
    }

    @Override // android.support.constraint.p012a.p013a.ConstraintWidget
    /* renamed from: a */
    public void mo25957a(LinearSystem eVar) {
        boolean z;
        this.f308A[0] = this.f372s;
        this.f308A[2] = this.f373t;
        this.f308A[1] = this.f374u;
        this.f308A[3] = this.f375v;
        for (int i = 0; i < this.f308A.length; i++) {
            this.f308A[i].f284f = eVar.m25876a(this.f308A[i]);
        }
        int i2 = this.f259ak;
        if (i2 >= 0 && i2 < 4) {
            ConstraintAnchor eVar2 = this.f308A[this.f259ak];
            int i3 = 0;
            while (true) {
                if (i3 >= this.f431aj) {
                    z = false;
                    break;
                }
                ConstraintWidget fVar = this.f430ai[i3];
                if (this.f261am || fVar.mo25960a()) {
                    int i4 = this.f259ak;
                    if ((i4 != 0 && i4 != 1) || fVar.m26062F() != ConstraintWidget.EnumC0050a.MATCH_CONSTRAINT) {
                        int i5 = this.f259ak;
                        if ((i5 == 2 || i5 == 3) && fVar.m26061G() == ConstraintWidget.EnumC0050a.MATCH_CONSTRAINT) {
                            z = true;
                            break;
                        }
                    } else {
                        z = true;
                        break;
                    }
                }
                i3++;
            }
            int i6 = this.f259ak;
            if (i6 == 0 || i6 == 1) {
                if (m26015k().m26062F() == ConstraintWidget.EnumC0050a.WRAP_CONTENT) {
                    z = false;
                }
            } else if (m26015k().m26061G() == ConstraintWidget.EnumC0050a.WRAP_CONTENT) {
                z = false;
            }
            for (int i7 = 0; i7 < this.f431aj; i7++) {
                ConstraintWidget fVar2 = this.f430ai[i7];
                if (this.f261am || fVar2.mo25960a()) {
                    SolverVariable a = eVar.m25876a(fVar2.f308A[this.f259ak]);
                    ConstraintAnchor[] eVarArr = fVar2.f308A;
                    int i8 = this.f259ak;
                    eVarArr[i8].f284f = a;
                    if (i8 == 0 || i8 == 2) {
                        eVar.m25871b(eVar2.f284f, a, z);
                    } else {
                        eVar.m25877a(eVar2.f284f, a, z);
                    }
                }
            }
            int i9 = this.f259ak;
            if (i9 == 0) {
                eVar.m25867c(this.f374u.f284f, this.f372s.f284f, 0, 6);
                if (!z) {
                    eVar.m25867c(this.f372s.f284f, this.f311D.f374u.f284f, 0, 5);
                }
            } else if (i9 == 1) {
                eVar.m25867c(this.f372s.f284f, this.f374u.f284f, 0, 6);
                if (!z) {
                    eVar.m25867c(this.f372s.f284f, this.f311D.f372s.f284f, 0, 5);
                }
            } else if (i9 == 2) {
                eVar.m25867c(this.f375v.f284f, this.f373t.f284f, 0, 6);
                if (!z) {
                    eVar.m25867c(this.f373t.f284f, this.f311D.f375v.f284f, 0, 5);
                }
            } else if (i9 == 3) {
                eVar.m25867c(this.f373t.f284f, this.f375v.f284f, 0, 6);
                if (!z) {
                    eVar.m25867c(this.f373t.f284f, this.f311D.f373t.f284f, 0, 5);
                }
            }
        }
    }
}
