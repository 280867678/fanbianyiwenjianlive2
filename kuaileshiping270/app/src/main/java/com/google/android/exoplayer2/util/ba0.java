package com.google.android.exoplayer2.util;

/* loaded from: classes6.dex */
public class ba0 {

    /* loaded from: classes6.dex */
    public static class OooO00o implements ga0 {
        public final i90 OooO00o;
        public final da0 OooO0O0;
        public final ea0 OooO0OO;

        public OooO00o(i90 i90Var, da0 da0Var, ea0 ea0Var) {
            this.OooO00o = i90Var;
            this.OooO0O0 = da0Var;
            this.OooO0OO = ea0Var;
        }

        @Override // com.google.android.exoplayer2.util.ga0
        public void OooO00o(m90 m90Var, int i) {
            if (m90Var instanceof i90) {
                i90 i90Var = (i90) m90Var;
                if (this.OooO0OO.OooO00o(this.OooO00o, i90Var)) {
                    this.OooO0O0.add(i90Var);
                }
            }
        }

        @Override // com.google.android.exoplayer2.util.ga0
        public void OooO0O0(m90 m90Var, int i) {
        }
    }

    public static da0 OooO00o(ea0 ea0Var, i90 i90Var) {
        da0 da0Var = new da0();
        fa0.OooO00o(new OooO00o(i90Var, da0Var, ea0Var), i90Var);
        return da0Var;
    }
}
