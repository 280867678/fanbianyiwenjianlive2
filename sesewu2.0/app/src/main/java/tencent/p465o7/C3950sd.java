package tencent.p465o7;

import java.util.List;
import java.util.Objects;
import java.util.TreeMap;
import tencent.p681v6.C5817h0;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.o7.sd */
/* loaded from: classes.dex */
public final class C3950sd extends AbstractC3801j {

    /* renamed from: c */
    public final C4010wd f16080c;

    public C3950sd(C4010wd wdVar) {
        super("internal.registerCallback");
        this.f16080c = wdVar;
    }

    @Override // tencent.p465o7.AbstractC3801j
    /* renamed from: a */
    public final AbstractC3891p mo5609a(C3806j4 j4Var, List list) {
        TreeMap treeMap;
        C5817h0.m2461e1(this.f15729a, 3, list);
        j4Var.m6107b((AbstractC3891p) list.get(0)).mo5676h();
        AbstractC3891p b = j4Var.m6107b((AbstractC3891p) list.get(1));
        if (b instanceof C3876o) {
            AbstractC3891p b2 = j4Var.m6107b((AbstractC3891p) list.get(2));
            if (b2 instanceof C3846m) {
                C3846m mVar = (C3846m) b2;
                if (mVar.f15874a.containsKey("type")) {
                    String h = mVar.mo5984m("type").mo5676h();
                    int E0 = mVar.f15874a.containsKey("priority") ? C5817h0.m2518E0(mVar.mo5984m("priority").mo5679b().doubleValue()) : IjkMediaCodecInfo.RANK_MAX;
                    C4010wd wdVar = this.f16080c;
                    C3876o oVar = (C3876o) b;
                    Objects.requireNonNull(wdVar);
                    if ("create".equals(h)) {
                        treeMap = wdVar.f16131b;
                    } else if ("edit".equals(h)) {
                        treeMap = wdVar.f16130a;
                    } else {
                        throw new IllegalStateException("Unknown callback type: ".concat(String.valueOf(h)));
                    }
                    if (treeMap.containsKey(Integer.valueOf(E0))) {
                        E0 = ((Integer) treeMap.lastKey()).intValue() + 1;
                    }
                    treeMap.put(Integer.valueOf(E0), oVar);
                    return AbstractC3891p.f15993G;
                }
                throw new IllegalArgumentException("Undefined rule type");
            }
            throw new IllegalArgumentException("Invalid callback params");
        }
        throw new IllegalArgumentException("Invalid callback type");
    }
}
