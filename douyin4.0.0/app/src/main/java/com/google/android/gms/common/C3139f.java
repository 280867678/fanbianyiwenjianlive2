package com.google.android.gms.common;

import android.app.Activity;
import android.app.Dialog;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import androidx.fragment.app.Fragment;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.AbstractDialogInterface$OnClickListenerC3233i;
import com.google.android.gms.common.internal.HideFirstParty;
import com.google.android.gms.common.util.VisibleForTesting;

/* renamed from: com.google.android.gms.common.f */
/* loaded from: classes.dex */
public final class C3139f extends C3140g {

    /* renamed from: a */
    public static final String f21354a = "GooglePlayServicesErrorDialog";
    @Deprecated

    /* renamed from: b */
    public static final int f21355b = C3140g.f21362e;
    @Deprecated

    /* renamed from: c */
    public static final String f21356c = "com.google.android.gms";

    /* renamed from: d */
    public static final String f21357d = "com.android.vending";

    private C3139f() {
    }

    @Deprecated
    /* renamed from: a */
    public static Dialog m21754a(int i, Activity activity, int i2) {
        return m21753a(i, activity, i2, null);
    }

    @Deprecated
    /* renamed from: a */
    public static Dialog m21753a(int i, Activity activity, int i2, DialogInterface.OnCancelListener onCancelListener) {
        if (C3140g.m21729e(activity, i)) {
            i = 18;
        }
        return C3115d.m21884a().m21881a(activity, i, i2, onCancelListener);
    }

    @Deprecated
    /* renamed from: b */
    public static boolean m21745b(int i, Activity activity, int i2, DialogInterface.OnCancelListener onCancelListener) {
        return m21752a(i, activity, null, i2, onCancelListener);
    }

    /* renamed from: a */
    public static boolean m21752a(int i, Activity activity, Fragment fragment, int i2, DialogInterface.OnCancelListener onCancelListener) {
        if (C3140g.m21729e(activity, i)) {
            i = 18;
        }
        C3115d a = C3115d.m21884a();
        if (fragment == null) {
            return a.m21868b(activity, i, i2, onCancelListener);
        }
        Dialog a2 = C3115d.m21876a(activity, i, AbstractDialogInterface$OnClickListenerC3233i.m21480a(fragment, C3115d.m21884a().mo21780a(activity, i, "d"), i2), onCancelListener);
        if (a2 == null) {
            return false;
        }
        C3115d.m21880a(activity, a2, f21354a, onCancelListener);
        return true;
    }

    @Deprecated
    /* renamed from: a */
    public static void m21751a(int i, Context context) {
        C3115d a = C3115d.m21884a();
        if (C3140g.m21729e(context, i) || C3140g.m21727f(context, i)) {
            a.m21865c(context);
        } else {
            a.m21877a(context, i);
        }
    }

    @Deprecated
    /* renamed from: b */
    public static boolean m21746b(int i, Activity activity, int i2) {
        return m21745b(i, activity, i2, null);
    }

    @VisibleForTesting
    @Deprecated
    /* renamed from: a */
    public static String m21755a(int i) {
        return C3140g.m21736c(i);
    }

    @HideFirstParty
    @Deprecated
    /* renamed from: a */
    public static int m21749a(Context context) {
        return C3140g.m21733d(context);
    }

    @KeepForSdk
    @Deprecated
    /* renamed from: a */
    public static int m21748a(Context context, int i) {
        return C3140g.m21737b(context, i);
    }

    @Deprecated
    /* renamed from: a */
    public static PendingIntent m21750a(int i, Context context, int i2) {
        return C3140g.m21738b(i, context, i2);
    }

    @Deprecated
    /* renamed from: b */
    public static boolean m21747b(int i) {
        return C3140g.m21731e(i);
    }

    /* renamed from: b */
    public static Resources m21744b(Context context) {
        return C3140g.m21726g(context);
    }

    /* renamed from: c */
    public static Context m21743c(Context context) {
        return C3140g.m21725h(context);
    }
}
