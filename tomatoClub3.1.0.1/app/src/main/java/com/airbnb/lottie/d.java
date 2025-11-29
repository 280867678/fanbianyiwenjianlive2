package com.airbnb.lottie;

import android.support.annotation.RestrictTo;
import android.support.v4.os.TraceCompat;
import android.util.Log;
import com.amazonaws.services.s3.model.InstructionFileId;

/* compiled from: L.java */
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes.dex */
public class d {
    private static boolean a = false;
    private static String[] b;
    private static long[] c;
    private static int d;
    private static int e;

    public static void a(String str) {
        if (a) {
            int i = d;
            if (i == 20) {
                e++;
                return;
            }
            b[i] = str;
            c[i] = System.nanoTime();
            TraceCompat.beginSection(str);
            d++;
        }
    }

    public static float b(String str) {
        int i = e;
        if (i > 0) {
            e = i - 1;
            return 0.0f;
        } else if (!a) {
            return 0.0f;
        } else {
            d--;
            int i2 = d;
            if (i2 == -1) {
                throw new IllegalStateException("Can't end trace section. There are none.");
            } else if (str.equals(b[i2])) {
                TraceCompat.endSection();
                return ((float) (System.nanoTime() - c[d])) / 1000000.0f;
            } else {
                throw new IllegalStateException("Unbalanced trace call " + str + ". Expected " + b[d] + InstructionFileId.DOT);
            }
        }
    }

    public static void c(String str) {
        Log.w("LOTTIE", str);
    }
}
