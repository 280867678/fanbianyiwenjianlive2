package tencent.p465o7;

import java.util.List;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.o7.y */
/* loaded from: classes.dex */
public final class C4025y extends AbstractC3996w {
    public C4025y() {
        this.f16117a.add(EnumC3832l0.EQUALS);
        this.f16117a.add(EnumC3832l0.GREATER_THAN);
        this.f16117a.add(EnumC3832l0.GREATER_THAN_EQUALS);
        this.f16117a.add(EnumC3832l0.IDENTITY_EQUALS);
        this.f16117a.add(EnumC3832l0.IDENTITY_NOT_EQUALS);
        this.f16117a.add(EnumC3832l0.LESS_THAN);
        this.f16117a.add(EnumC3832l0.LESS_THAN_EQUALS);
        this.f16117a.add(EnumC3832l0.NOT_EQUALS);
    }

    /* renamed from: c */
    public static boolean m5553c(AbstractC3891p pVar, AbstractC3891p pVar2) {
        if (pVar.getClass().equals(pVar2.getClass())) {
            if ((pVar instanceof C3966u) || (pVar instanceof C3861n)) {
                return true;
            }
            if (pVar instanceof C3786i) {
                return !Double.isNaN(pVar.mo5679b().doubleValue()) && !Double.isNaN(pVar2.mo5679b().doubleValue()) && pVar.mo5679b().doubleValue() == pVar2.mo5679b().doubleValue();
            }
            if (pVar instanceof C3951t) {
                return pVar.mo5676h().equals(pVar2.mo5676h());
            }
            if (pVar instanceof C3756g) {
                return pVar.mo5677g().equals(pVar2.mo5677g());
            }
            return pVar == pVar2;
        } else if (((pVar instanceof C3966u) || (pVar instanceof C3861n)) && ((pVar2 instanceof C3966u) || (pVar2 instanceof C3861n))) {
            return true;
        } else {
            boolean z = pVar instanceof C3786i;
            if (z && (pVar2 instanceof C3951t)) {
                return m5553c(pVar, new C3786i(pVar2.mo5679b()));
            }
            boolean z2 = pVar instanceof C3951t;
            if (z2 && (pVar2 instanceof C3786i)) {
                return m5553c(new C3786i(pVar.mo5679b()), pVar2);
            }
            if (pVar instanceof C3756g) {
                return m5553c(new C3786i(pVar.mo5679b()), pVar2);
            }
            if (pVar2 instanceof C3756g) {
                return m5553c(pVar, new C3786i(pVar2.mo5679b()));
            }
            if ((z2 || z) && (pVar2 instanceof AbstractC3831l)) {
                return m5553c(pVar, new C3951t(pVar2.mo5676h()));
            }
            if (!(pVar instanceof AbstractC3831l) || (!(pVar2 instanceof C3951t) && !(pVar2 instanceof C3786i))) {
                return false;
            }
            return m5553c(new C3951t(pVar.mo5676h()), pVar2);
        }
    }

    /* renamed from: d */
    public static boolean m5552d(AbstractC3891p pVar, AbstractC3891p pVar2) {
        int i;
        if (pVar instanceof AbstractC3831l) {
            pVar = new C3951t(pVar.mo5676h());
        }
        if (pVar2 instanceof AbstractC3831l) {
            pVar2 = new C3951t(pVar2.mo5676h());
        }
        if ((pVar instanceof C3951t) && (pVar2 instanceof C3951t)) {
            return pVar.mo5676h().compareTo(pVar2.mo5676h()) < 0;
        }
        double doubleValue = pVar.mo5679b().doubleValue();
        double doubleValue2 = pVar2.mo5679b().doubleValue();
        return !Double.isNaN(doubleValue) && !Double.isNaN(doubleValue2) && !(doubleValue == 0.0d && doubleValue2 == 0.0d) && (!(i == 0 && doubleValue2 == 0.0d) && Double.compare(doubleValue, doubleValue2) < 0);
    }

    /* renamed from: e */
    public static boolean m5551e(AbstractC3891p pVar, AbstractC3891p pVar2) {
        if (pVar instanceof AbstractC3831l) {
            pVar = new C3951t(pVar.mo5676h());
        }
        if (pVar2 instanceof AbstractC3831l) {
            pVar2 = new C3951t(pVar2.mo5676h());
        }
        return (((pVar instanceof C3951t) && (pVar2 instanceof C3951t)) || (!Double.isNaN(pVar.mo5679b().doubleValue()) && !Double.isNaN(pVar2.mo5679b().doubleValue()))) && !m5552d(pVar2, pVar);
    }

    @Override // tencent.p465o7.AbstractC3996w
    /* renamed from: a */
    public final AbstractC3891p mo5510a(String str, C3806j4 j4Var, List list) {
        boolean z;
        boolean z2;
        C5817h0.m2461e1(C5817h0.m2480X0(str).name(), 2, list);
        AbstractC3891p b = j4Var.m6107b((AbstractC3891p) list.get(0));
        AbstractC3891p b2 = j4Var.m6107b((AbstractC3891p) list.get(1));
        int ordinal = C5817h0.m2480X0(str).ordinal();
        if (ordinal != 23) {
            if (ordinal == 48) {
                z2 = m5553c(b, b2);
            } else if (ordinal == 42) {
                z = m5552d(b, b2);
            } else if (ordinal != 43) {
                switch (ordinal) {
                    case 37:
                        z = m5552d(b2, b);
                        break;
                    case 38:
                        z = m5551e(b2, b);
                        break;
                    case 39:
                        z = C5817h0.m2437m1(b, b2);
                        break;
                    case 40:
                        z2 = C5817h0.m2437m1(b, b2);
                        break;
                    default:
                        m5608b(str);
                        throw null;
                }
            } else {
                z = m5551e(b, b2);
            }
            z = !z2;
        } else {
            z = m5553c(b, b2);
        }
        return z ? AbstractC3891p.f15998L : AbstractC3891p.f15999M;
    }
}
