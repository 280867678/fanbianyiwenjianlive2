package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.AbstractC1582ku;

/* loaded from: classes5.dex */
public final class q20 {

    /* loaded from: classes5.dex */
    public static final class OooO00o extends AbstractC1943uw implements AbstractC1227aw<Integer, AbstractC1582ku.OooO0O0, Integer> {
        public final /* synthetic */ o20 OooO0Oo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO00o(o20 o20Var) {
            super(2);
            this.OooO0Oo = o20Var;
        }

        public final int OooO0O0(int i, AbstractC1582ku.OooO0O0 oooO0O0) {
            AbstractC1582ku.OooO0OO<?> key = oooO0O0.getKey();
            AbstractC1582ku.OooO0O0 oooO0O02 = this.OooO0Oo.OooO0oo.get(key);
            if (key == c10.OooO0OO) {
                c10 c10Var = (c10) oooO0O02;
                if (oooO0O0 != null) {
                    c10 OooO0O0 = q20.OooO0O0((c10) oooO0O0, c10Var);
                    if (OooO0O0 == c10Var) {
                        return c10Var == null ? i : i + 1;
                    }
                    throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + OooO0O0 + ", expected child of " + c10Var + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.Job");
            } else if (oooO0O0 != oooO0O02) {
                return Integer.MIN_VALUE;
            } else {
                return i + 1;
            }
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1227aw
        public /* bridge */ /* synthetic */ Integer invoke(Integer num, AbstractC1582ku.OooO0O0 oooO0O0) {
            return Integer.valueOf(OooO0O0(num.intValue(), oooO0O0));
        }
    }

    public static final void OooO00o(o20<?> o20Var, AbstractC1582ku kuVar) {
        if (((Number) kuVar.fold(0, new OooO00o(o20Var))).intValue() != o20Var.OooO0Oo) {
            throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + o20Var.OooO0oo + ",\n\t\tbut emission happened in " + kuVar + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
        }
    }

    public static final c10 OooO0O0(c10 c10Var, c10 c10Var2) {
        while (c10Var != null) {
            if (c10Var == c10Var2 || !(c10Var instanceof k30)) {
                return c10Var;
            }
            c10Var = ((k30) c10Var).o00ooo();
        }
        return null;
    }
}
