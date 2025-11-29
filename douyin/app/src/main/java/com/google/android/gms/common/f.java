package com.google.android.gms.common;

import android.app.Activity;
import android.app.Dialog;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import androidx.fragment.app.Fragment;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.HideFirstParty;
import com.google.android.gms.common.internal.i;
import com.google.android.gms.common.util.VisibleForTesting;

/* loaded from: classes.dex */
public final class f extends g {
    public static final String m = "GooglePlayServicesErrorDialog";
    @Deprecated
    public static final int n = g.f5948a;
    @Deprecated
    public static final String o = "com.google.android.gms";
    public static final String p = "com.android.vending";

    private f() {
    }

    @Deprecated
    public static Dialog a(int i, Activity activity, int i2) {
        return a(i, activity, i2, null);
    }

    @Deprecated
    public static boolean b(int i, Activity activity, int i2, DialogInterface.OnCancelListener onCancelListener) {
        return a(i, activity, null, i2, onCancelListener);
    }

    @Deprecated
    public static boolean c(int i) {
        return g.c(i);
    }

    public static Context d(Context context) {
        return g.d(context);
    }

    public static Resources e(Context context) {
        return g.e(context);
    }

    @HideFirstParty
    @Deprecated
    public static int g(Context context) {
        return g.g(context);
    }

    @Deprecated
    public static Dialog a(int i, Activity activity, int i2, DialogInterface.OnCancelListener onCancelListener) {
        if (g.d(activity, i)) {
            i = 18;
        }
        return d.a().a(activity, i, i2, onCancelListener);
    }

    @Deprecated
    public static boolean b(int i, Activity activity, int i2) {
        return b(i, activity, i2, null);
    }

    @KeepForSdk
    @Deprecated
    public static int b(Context context, int i) {
        return g.b(context, i);
    }

    public static boolean a(int i, Activity activity, Fragment fragment, int i2, DialogInterface.OnCancelListener onCancelListener) {
        if (g.d(activity, i)) {
            i = 18;
        }
        d a2 = d.a();
        if (fragment == null) {
            return a2.b(activity, i, i2, onCancelListener);
        }
        Dialog a3 = d.a(activity, i, i.a(fragment, d.a().a(activity, i, "d"), i2), onCancelListener);
        if (a3 == null) {
            return false;
        }
        d.a(activity, a3, m, onCancelListener);
        return true;
    }

    @Deprecated
    public static void a(int i, Context context) {
        d a2 = d.a();
        if (g.d(context, i) || g.e(context, i)) {
            a2.e(context);
        } else {
            a2.e(context, i);
        }
    }

    @VisibleForTesting
    @Deprecated
    public static String a(int i) {
        return g.a(i);
    }

    @Deprecated
    public static PendingIntent a(int i, Context context, int i2) {
        return g.a(i, context, i2);
    }
}
