package tencent.p465o7;

import java.util.Arrays;
import java.util.Comparator;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.o7.b0 */
/* loaded from: classes.dex */
public final class C3682b0 implements Comparator {

    /* renamed from: a */
    public final /* synthetic */ AbstractC3801j f15519a;

    /* renamed from: b */
    public final /* synthetic */ C3806j4 f15520b;

    public C3682b0(AbstractC3801j jVar, C3806j4 j4Var) {
        this.f15519a = jVar;
        this.f15520b = j4Var;
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        AbstractC3891p pVar = (AbstractC3891p) obj;
        AbstractC3891p pVar2 = (AbstractC3891p) obj2;
        AbstractC3801j jVar = this.f15519a;
        C3806j4 j4Var = this.f15520b;
        if (pVar instanceof C3966u) {
            return !(pVar2 instanceof C3966u) ? 1 : 0;
        }
        if (pVar2 instanceof C3966u) {
            return -1;
        }
        if (jVar == null) {
            return pVar.mo5676h().compareTo(pVar2.mo5676h());
        }
        return (int) C5817h0.m2427q0(jVar.mo5609a(j4Var, Arrays.asList(pVar, pVar2)).mo5679b().doubleValue());
    }
}
