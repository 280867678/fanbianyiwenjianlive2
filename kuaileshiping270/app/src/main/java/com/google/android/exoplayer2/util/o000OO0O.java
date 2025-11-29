package com.google.android.exoplayer2.util;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.core.p003os.TraceCompat;
import java.io.File;

@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes3.dex */
public class o000OO0O {
    public static volatile oO0OoOO0 OooO;
    public static boolean OooO00o;
    public static boolean OooO0O0;
    public static String[] OooO0OO;
    public static long[] OooO0Oo;
    public static int OooO0o;
    public static int OooO0o0;
    public static oO0Ooooo OooO0oO;
    public static oO000O0O OooO0oo;
    public static volatile oO0o0o OooOO0;

    /* loaded from: classes3.dex */
    public class OooO00o implements oO000O0O {
        public final /* synthetic */ Context OooO00o;

        public OooO00o(Context context) {
            this.OooO00o = context;
        }

        @Override // com.google.android.exoplayer2.util.oO000O0O
        @NonNull
        public File OooO00o() {
            return new File(this.OooO00o.getCacheDir(), "lottie_network_cache");
        }
    }

    public static void OooO00o(String str) {
        if (OooO0O0) {
            int i = OooO0o0;
            if (i == 20) {
                OooO0o++;
                return;
            }
            OooO0OO[i] = str;
            OooO0Oo[i] = System.nanoTime();
            TraceCompat.beginSection(str);
            OooO0o0++;
        }
    }

    public static float OooO0O0(String str) {
        int i = OooO0o;
        if (i > 0) {
            OooO0o = i - 1;
            return 0.0f;
        } else if (!OooO0O0) {
            return 0.0f;
        } else {
            int i2 = OooO0o0 - 1;
            OooO0o0 = i2;
            if (i2 == -1) {
                throw new IllegalStateException("Can't end trace section. There are none.");
            } else if (str.equals(OooO0OO[i2])) {
                TraceCompat.endSection();
                return ((float) (System.nanoTime() - OooO0Oo[OooO0o0])) / 1000000.0f;
            } else {
                throw new IllegalStateException("Unbalanced trace call " + str + ". Expected " + OooO0OO[OooO0o0] + ".");
            }
        }
    }

    @NonNull
    public static oO0o0o OooO0OO(@NonNull Context context) {
        Context applicationContext = context.getApplicationContext();
        oO0o0o oo0o0o = OooOO0;
        if (oo0o0o == null) {
            synchronized (oO0o0o.class) {
                oo0o0o = OooOO0;
                if (oo0o0o == null) {
                    oo0o0o = new oO0o0o(OooO0oo != null ? OooO0oo : new OooO00o(applicationContext));
                    OooOO0 = oo0o0o;
                }
            }
        }
        return oo0o0o;
    }

    @NonNull
    public static oO0OoOO0 OooO0Oo(@NonNull Context context) {
        oO0OoOO0 oo0oooo0 = OooO;
        if (oo0oooo0 == null) {
            synchronized (oO0OoOO0.class) {
                oo0oooo0 = OooO;
                if (oo0oooo0 == null) {
                    oo0oooo0 = new oO0OoOO0(OooO0OO(context), OooO0oO != null ? OooO0oO : new oO0000o0());
                    OooO = oo0oooo0;
                }
            }
        }
        return oo0oooo0;
    }
}
