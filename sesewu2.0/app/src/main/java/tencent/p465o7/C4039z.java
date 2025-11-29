package tencent.p465o7;

import java.util.ArrayList;
import java.util.List;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.o7.z */
/* loaded from: classes.dex */
public final class C4039z extends AbstractC3996w {
    public C4039z() {
        this.f16117a.add(EnumC3832l0.APPLY);
        this.f16117a.add(EnumC3832l0.BLOCK);
        this.f16117a.add(EnumC3832l0.BREAK);
        this.f16117a.add(EnumC3832l0.CASE);
        this.f16117a.add(EnumC3832l0.DEFAULT);
        this.f16117a.add(EnumC3832l0.CONTINUE);
        this.f16117a.add(EnumC3832l0.DEFINE_FUNCTION);
        this.f16117a.add(EnumC3832l0.FN);
        this.f16117a.add(EnumC3832l0.IF);
        this.f16117a.add(EnumC3832l0.QUOTE);
        this.f16117a.add(EnumC3832l0.RETURN);
        this.f16117a.add(EnumC3832l0.SWITCH);
        this.f16117a.add(EnumC3832l0.TERNARY);
    }

    /* renamed from: c */
    public static AbstractC3891p m5509c(C3806j4 j4Var, List list) {
        C5817h0.m2455g1(EnumC3832l0.FN.name(), 2, list);
        AbstractC3891p b = j4Var.m6107b((AbstractC3891p) list.get(0));
        AbstractC3891p b2 = j4Var.m6107b((AbstractC3891p) list.get(1));
        if (b2 instanceof C3741f) {
            List u = ((C3741f) b2).m6243u();
            List arrayList = new ArrayList();
            if (list.size() > 2) {
                arrayList = list.subList(2, list.size());
            }
            return new C3876o(b.mo5676h(), u, arrayList, j4Var);
        }
        throw new IllegalArgumentException(String.format("FN requires an ArrayValue of parameter names found %s", b2.getClass().getCanonicalName()));
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x011e, code lost:
        if (r9.equals("continue") == false) goto L62;
     */
    @Override // tencent.p465o7.AbstractC3996w
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final tencent.p465o7.AbstractC3891p mo5510a(java.lang.String r9, tencent.p465o7.C3806j4 r10, java.util.List r11) {
        /*
            Method dump skipped, instructions count: 602
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p465o7.C4039z.mo5510a(java.lang.String, tencent.o7.j4, java.util.List):tencent.o7.p");
    }
}
