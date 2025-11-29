package com.ta.utdid2.a.a;

import android.os.Build.VERSION;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;

public class c {
    public static boolean a() {
        if (VERSION.SDK_INT >= 29) {
            return true;
        }
        if (VERSION.CODENAME.length() != 1 || VERSION.CODENAME.charAt(0) < 'Q' || VERSION.CODENAME.charAt(0) > Matrix.MATRIX_TYPE_ZERO) {
            return false;
        }
        return true;
    }
}
