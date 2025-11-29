package com.google.android.exoplayer2.util;

/* loaded from: classes6.dex */
public class fa0 {
    public static void OooO00o(ga0 ga0Var, m90 m90Var) {
        m90 m90Var2 = m90Var;
        int i = 0;
        while (m90Var2 != null) {
            ga0Var.OooO00o(m90Var2, i);
            if (m90Var2.OooOOO() > 0) {
                m90Var2 = m90Var2.OooOOO0(0);
                i++;
            } else {
                while (m90Var2.OooOoO0() == null && i > 0) {
                    ga0Var.OooO0O0(m90Var2, i);
                    m90Var2 = m90Var2.Oooo00o();
                    i--;
                }
                ga0Var.OooO0O0(m90Var2, i);
                if (m90Var2 != m90Var) {
                    m90Var2 = m90Var2.OooOoO0();
                } else {
                    return;
                }
            }
        }
    }
}
