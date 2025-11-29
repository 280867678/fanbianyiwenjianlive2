package com.google.android.exoplayer2.util;

/* renamed from: com.google.android.exoplayer2.util.xy */
/* loaded from: classes5.dex */
public final /* synthetic */ class C2055xy {
    public static final c10 OooO00o(AbstractC2056xz xzVar, AbstractC1582ku kuVar, a00 a00Var, AbstractC1227aw<? super AbstractC2056xz, ? super AbstractC1476hu<? super C2122zs>, ? extends Object> awVar) {
        AbstractC1909ty tyVar;
        AbstractC1582ku OooO0OO = C1838rz.OooO0OO(xzVar, kuVar);
        if (a00Var.OooO0O0()) {
            tyVar = new l10(OooO0OO, awVar);
        } else {
            tyVar = new r10(OooO0OO, true);
        }
        tyVar.o00o0O(a00Var, tyVar, awVar);
        return tyVar;
    }

    public static /* synthetic */ c10 OooO0O0(AbstractC2056xz xzVar, AbstractC1582ku kuVar, a00 a00Var, AbstractC1227aw awVar, int i, Object obj) {
        if ((i & 1) != 0) {
            kuVar = C1617lu.OooO0Oo;
        }
        if ((i & 2) != 0) {
            a00Var = a00.DEFAULT;
        }
        return C2018wy.OooO00o(xzVar, kuVar, a00Var, awVar);
    }

    /* JADX WARN: Finally extract failed */
    public static final <T> Object OooO0OO(AbstractC1582ku kuVar, AbstractC1227aw<? super AbstractC2056xz, ? super AbstractC1476hu<? super T>, ? extends Object> awVar, AbstractC1476hu<? super T> huVar) {
        Object obj;
        AbstractC1582ku context = huVar.getContext();
        AbstractC1582ku plus = context.plus(kuVar);
        b20.OooO00o(plus);
        if (plus == context) {
            k30 k30Var = new k30(plus, huVar);
            obj = v30.OooO0O0(k30Var, k30Var, awVar);
        } else if (C1907tw.OooO00o((AbstractC1511iu) plus.get(AbstractC1511iu.OooO00o), (AbstractC1511iu) context.get(AbstractC1511iu.OooO00o))) {
            z10 z10Var = new z10(plus, huVar);
            Object OooO0OO = q30.OooO0OO(plus, null);
            try {
                Object OooO0O0 = v30.OooO0O0(z10Var, z10Var, awVar);
                q30.OooO00o(plus, OooO0OO);
                obj = OooO0O0;
            } catch (Throwable th) {
                q30.OooO00o(plus, OooO0OO);
                throw th;
            }
        } else {
            i00 i00Var = new i00(plus, huVar);
            i00Var.ooOO();
            u30.OooO0OO(awVar, i00Var, i00Var, null, 4, null);
            obj = i00Var.oo000o();
        }
        if (obj == C1726ou.OooO0OO()) {
            C2014wu.OooO0OO(huVar);
        }
        return obj;
    }
}
