package tencent.p465o7;

import java.util.List;
import java.util.Map;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.o7.m8 */
/* loaded from: classes.dex */
public final class C3855m8 extends C3846m {

    /* renamed from: b */
    public final C3696c f15937b;

    public C3855m8(C3696c cVar) {
        this.f15937b = cVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // tencent.p465o7.C3846m, tencent.p465o7.AbstractC3891p
    /* renamed from: l */
    public final AbstractC3891p mo5674l(String str, C3806j4 j4Var, List list) {
        char c;
        switch (str.hashCode()) {
            case 21624207:
                if (str.equals("getEventName")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 45521504:
                if (str.equals("getTimestamp")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 146575578:
                if (str.equals("getParamValue")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 700587132:
                if (str.equals("getParams")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 920706790:
                if (str.equals("setParamValue")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 1570616835:
                if (str.equals("setEventName")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        if (c == 0) {
            C5817h0.m2461e1("getEventName", 0, list);
            return new C3951t(this.f15937b.f15572b.f15516a);
        } else if (c == 1) {
            C5817h0.m2461e1("getParamValue", 1, list);
            String h = j4Var.m6107b((AbstractC3891p) list.get(0)).mo5676h();
            C3681b bVar = this.f15937b.f15572b;
            return C5817h0.m2512H0(bVar.f15518c.containsKey(h) ? bVar.f15518c.get(h) : null);
        } else if (c == 2) {
            C5817h0.m2461e1("getParams", 0, list);
            Map map = this.f15937b.f15572b.f15518c;
            C3846m mVar = new C3846m();
            for (String str2 : map.keySet()) {
                mVar.mo5983o(str2, C5817h0.m2512H0(map.get(str2)));
            }
            return mVar;
        } else if (c == 3) {
            C5817h0.m2461e1("getTimestamp", 0, list);
            return new C3786i(Double.valueOf(this.f15937b.f15572b.f15517b));
        } else if (c == 4) {
            C5817h0.m2461e1("setEventName", 1, list);
            AbstractC3891p b = j4Var.m6107b((AbstractC3891p) list.get(0));
            if (AbstractC3891p.f15993G.equals(b) || AbstractC3891p.f15994H.equals(b)) {
                throw new IllegalArgumentException("Illegal event name");
            }
            this.f15937b.f15572b.f15516a = b.mo5676h();
            return new C3951t(b.mo5676h());
        } else if (c != 5) {
            return super.mo5674l(str, j4Var, list);
        } else {
            C5817h0.m2461e1("setParamValue", 2, list);
            String h2 = j4Var.m6107b((AbstractC3891p) list.get(0)).mo5676h();
            AbstractC3891p b2 = j4Var.m6107b((AbstractC3891p) list.get(1));
            C3681b bVar2 = this.f15937b.f15572b;
            Object a1 = C5817h0.m2473a1(b2);
            if (a1 == null) {
                bVar2.f15518c.remove(h2);
            } else {
                bVar2.f15518c.put(h2, a1);
            }
            return b2;
        }
    }
}
