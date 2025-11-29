package com.google.android.exoplayer2.util;

import java.util.Objects;

/* loaded from: classes6.dex */
public class ta0 extends RuntimeException {
    public ta0(db0<?> db0Var) {
        super(OooO00o(db0Var));
        db0Var.OooO0O0();
        db0Var.OooO0o0();
    }

    public static String OooO00o(db0<?> db0Var) {
        Objects.requireNonNull(db0Var, "response == null");
        return "HTTP " + db0Var.OooO0O0() + " " + db0Var.OooO0o0();
    }
}
