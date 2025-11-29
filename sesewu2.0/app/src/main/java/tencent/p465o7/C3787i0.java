package tencent.p465o7;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p681v6.C5817h0;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.o7.i0 */
/* loaded from: classes.dex */
public final class C3787i0 extends AbstractC3996w {
    public C3787i0() {
        this.f16117a.add(EnumC3832l0.ADD);
        this.f16117a.add(EnumC3832l0.DIVIDE);
        this.f16117a.add(EnumC3832l0.MODULUS);
        this.f16117a.add(EnumC3832l0.MULTIPLY);
        this.f16117a.add(EnumC3832l0.NEGATE);
        this.f16117a.add(EnumC3832l0.POST_DECREMENT);
        this.f16117a.add(EnumC3832l0.POST_INCREMENT);
        this.f16117a.add(EnumC3832l0.PRE_DECREMENT);
        this.f16117a.add(EnumC3832l0.PRE_INCREMENT);
        this.f16117a.add(EnumC3832l0.SUBTRACT);
    }

    @Override // tencent.p465o7.AbstractC3996w
    /* renamed from: a */
    public final AbstractC3891p mo5510a(String str, C3806j4 j4Var, List list) {
        EnumC3832l0 l0Var = EnumC3832l0.ADD;
        int ordinal = C5817h0.m2480X0(str).ordinal();
        if (ordinal == 0) {
            AbstractC3891p b = j4Var.m6107b((AbstractC3891p) outline.m3611o(l0Var, 2, list, 0));
            AbstractC3891p b2 = j4Var.m6107b((AbstractC3891p) list.get(1));
            if ((b instanceof AbstractC3831l) || (b instanceof C3951t) || (b2 instanceof AbstractC3831l) || (b2 instanceof C3951t)) {
                return new C3951t(String.valueOf(b.mo5676h()).concat(String.valueOf(b2.mo5676h())));
            }
            return new C3786i(Double.valueOf(b2.mo5679b().doubleValue() + b.mo5679b().doubleValue()));
        } else if (ordinal == 21) {
            return new C3786i(Double.valueOf(j4Var.m6107b((AbstractC3891p) outline.m3611o(EnumC3832l0.DIVIDE, 2, list, 0)).mo5679b().doubleValue() / j4Var.m6107b((AbstractC3891p) list.get(1)).mo5679b().doubleValue()));
        } else {
            if (ordinal == 59) {
                AbstractC3891p b3 = j4Var.m6107b((AbstractC3891p) outline.m3611o(EnumC3832l0.SUBTRACT, 2, list, 0));
                C3786i iVar = new C3786i(Double.valueOf(-j4Var.m6107b((AbstractC3891p) list.get(1)).mo5679b().doubleValue()));
                return new C3786i(Double.valueOf(iVar.f15696a.doubleValue() + b3.mo5679b().doubleValue()));
            } else if (ordinal == 52 || ordinal == 53) {
                C5817h0.m2461e1(str, 2, list);
                AbstractC3891p b4 = j4Var.m6107b((AbstractC3891p) list.get(0));
                j4Var.m6107b((AbstractC3891p) list.get(1));
                return b4;
            } else if (ordinal == 55 || ordinal == 56) {
                C5817h0.m2461e1(str, 1, list);
                return j4Var.m6107b((AbstractC3891p) list.get(0));
            } else {
                switch (ordinal) {
                    case IjkMediaMeta.FF_PROFILE_H264_CAVLC_444 /* 44 */:
                        return new C3786i(Double.valueOf(j4Var.m6107b((AbstractC3891p) outline.m3611o(EnumC3832l0.MODULUS, 2, list, 0)).mo5679b().doubleValue() % j4Var.m6107b((AbstractC3891p) list.get(1)).mo5679b().doubleValue()));
                    case 45:
                        return new C3786i(Double.valueOf(j4Var.m6107b((AbstractC3891p) outline.m3611o(EnumC3832l0.MULTIPLY, 2, list, 0)).mo5679b().doubleValue() * j4Var.m6107b((AbstractC3891p) list.get(1)).mo5679b().doubleValue()));
                    case 46:
                        return new C3786i(Double.valueOf(-j4Var.m6107b((AbstractC3891p) outline.m3611o(EnumC3832l0.NEGATE, 1, list, 0)).mo5679b().doubleValue()));
                    default:
                        m5608b(str);
                        throw null;
                }
            }
        }
    }
}
