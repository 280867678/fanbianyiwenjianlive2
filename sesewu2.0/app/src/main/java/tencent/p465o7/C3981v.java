package tencent.p465o7;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.o7.v */
/* loaded from: classes.dex */
public final class C3981v extends AbstractC3996w {
    public C3981v() {
        this.f16117a.add(EnumC3832l0.BITWISE_AND);
        this.f16117a.add(EnumC3832l0.BITWISE_LEFT_SHIFT);
        this.f16117a.add(EnumC3832l0.BITWISE_NOT);
        this.f16117a.add(EnumC3832l0.BITWISE_OR);
        this.f16117a.add(EnumC3832l0.BITWISE_RIGHT_SHIFT);
        this.f16117a.add(EnumC3832l0.BITWISE_UNSIGNED_RIGHT_SHIFT);
        this.f16117a.add(EnumC3832l0.BITWISE_XOR);
    }

    @Override // tencent.p465o7.AbstractC3996w
    /* renamed from: a */
    public final AbstractC3891p mo5510a(String str, C3806j4 j4Var, List list) {
        EnumC3832l0 l0Var = EnumC3832l0.ADD;
        switch (C5817h0.m2480X0(str).ordinal()) {
            case 4:
                return new C3786i(Double.valueOf(C5817h0.m2518E0(j4Var.m6107b((AbstractC3891p) outline.m3611o(EnumC3832l0.BITWISE_AND, 2, list, 0)).mo5679b().doubleValue()) & C5817h0.m2518E0(j4Var.m6107b((AbstractC3891p) list.get(1)).mo5679b().doubleValue())));
            case 5:
                return new C3786i(Double.valueOf(C5817h0.m2518E0(j4Var.m6107b((AbstractC3891p) outline.m3611o(EnumC3832l0.BITWISE_LEFT_SHIFT, 2, list, 0)).mo5679b().doubleValue()) << ((int) (C5817h0.m2488T0(j4Var.m6107b((AbstractC3891p) list.get(1)).mo5679b().doubleValue()) & 31))));
            case 6:
                return new C3786i(Double.valueOf(~C5817h0.m2518E0(j4Var.m6107b((AbstractC3891p) outline.m3611o(EnumC3832l0.BITWISE_NOT, 1, list, 0)).mo5679b().doubleValue())));
            case 7:
                return new C3786i(Double.valueOf(C5817h0.m2518E0(j4Var.m6107b((AbstractC3891p) outline.m3611o(EnumC3832l0.BITWISE_OR, 2, list, 0)).mo5679b().doubleValue()) | C5817h0.m2518E0(j4Var.m6107b((AbstractC3891p) list.get(1)).mo5679b().doubleValue())));
            case 8:
                return new C3786i(Double.valueOf(C5817h0.m2518E0(j4Var.m6107b((AbstractC3891p) outline.m3611o(EnumC3832l0.BITWISE_RIGHT_SHIFT, 2, list, 0)).mo5679b().doubleValue()) >> ((int) (C5817h0.m2488T0(j4Var.m6107b((AbstractC3891p) list.get(1)).mo5679b().doubleValue()) & 31))));
            case 9:
                return new C3786i(Double.valueOf(C5817h0.m2488T0(j4Var.m6107b((AbstractC3891p) outline.m3611o(EnumC3832l0.BITWISE_UNSIGNED_RIGHT_SHIFT, 2, list, 0)).mo5679b().doubleValue()) >>> ((int) (C5817h0.m2488T0(j4Var.m6107b((AbstractC3891p) list.get(1)).mo5679b().doubleValue()) & 31))));
            case 10:
                return new C3786i(Double.valueOf(C5817h0.m2518E0(j4Var.m6107b((AbstractC3891p) outline.m3611o(EnumC3832l0.BITWISE_XOR, 2, list, 0)).mo5679b().doubleValue()) ^ C5817h0.m2518E0(j4Var.m6107b((AbstractC3891p) list.get(1)).mo5679b().doubleValue())));
            default:
                m5608b(str);
                throw null;
        }
    }
}
