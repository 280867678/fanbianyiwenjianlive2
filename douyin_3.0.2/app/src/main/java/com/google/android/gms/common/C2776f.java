package com.google.android.gms.common;

import android.app.Activity;
import android.app.Dialog;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import androidx.fragment.app.Fragment;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.AbstractDialogInterface$OnClickListenerC2870i;
import com.google.android.gms.common.internal.HideFirstParty;
import com.google.android.gms.common.util.VisibleForTesting;

/* renamed from: com.google.android.gms.common.f */
/* loaded from: classes.dex */
public final class C2776f extends C2777g {

    /* renamed from: a */
    public static final String f19328a = "GooglePlayServicesErrorDialog";
    @Deprecated

    /* renamed from: b */
    public static final int f19329b = C2777g.f19336e;
    @Deprecated

    /* renamed from: c */
    public static final String f19330c = "com.google.android.gms";

    /* renamed from: d */
    public static final String f19331d = "com.android.vending";

    private C2776f() {
    }

    @Deprecated
    /* renamed from: a */
    public static Dialog m19169a(int i, Activity activity, int i2) {
        return m19168a(i, activity, i2, null);
    }

    @Deprecated
    /* renamed from: a */
    public static Dialog m19168a(int i, Activity activity, int i2, DialogInterface.OnCancelListener onCancelListener) {
        if (C2777g.m19144e(activity, i)) {
            i = 18;
        }
        return C2752d.m19299a().m19296a(activity, i, i2, onCancelListener);
    }

    @Deprecated
    /* renamed from: b */
    public static boolean m19160b(int i, Activity activity, int i2, DialogInterface.OnCancelListener onCancelListener) {
        return m19167a(i, activity, null, i2, onCancelListener);
    }

    /* renamed from: a */
    public static boolean m19167a(int i, Activity activity, Fragment fragment, int i2, DialogInterface.OnCancelListener onCancelListener) {
        if (C2777g.m19144e(activity, i)) {
            i = 18;
        }
        C2752d a = C2752d.m19299a();
        if (fragment == null) {
            return a.m19283b(activity, i, i2, onCancelListener);
        }
        Dialog a2 = C2752d.m19291a(activity, i, AbstractDialogInterface$OnClickListenerC2870i.m18895a(fragment, C2752d.m19299a().mo19195a(activity, i, "d"), i2), onCancelListener);
        if (a2 == null) {
            return false;
        }
        C2752d.m19295a(activity, a2, f19328a, onCancelListener);
        return true;
    }

    @Deprecated
    /* renamed from: a */
    public static void m19166a(int i, Context context) {
        C2752d a = C2752d.m19299a();
        if (C2777g.m19144e(context, i) || C2777g.m19142f(context, i)) {
            a.m19280c(context);
        } else {
            a.m19292a(context, i);
        }
    }

    @Deprecated
    /* renamed from: b */
    public static boolean m19161b(int i, Activity activity, int i2) {
        return m19160b(i, activity, i2, null);
    }

    @VisibleForTesting
    @Deprecated
    /* renamed from: a */
    public static String m19170a(int i) {
        return C2777g.m19151c(i);
    }

    @HideFirstParty
    @Deprecated
    /* renamed from: a */
    public static int m19164a(Context context) {
        return C2777g.m19148d(context);
    }

    @KeepForSdk
    @Deprecated
    /* renamed from: a */
    public static int m19163a(Context context, int i) {
        return C2777g.m19152b(context, i);
    }

    @Deprecated
    /* renamed from: a */
    public static PendingIntent m19165a(int i, Context context, int i2) {
        return C2777g.m19153b(i, context, i2);
    }

    @Deprecated
    /* renamed from: b */
    public static boolean m19162b(int i) {
        return C2777g.m19146e(i);
    }

    /* renamed from: b */
    public static Resources m19159b(Context context) {
        return C2777g.m19141g(context);
    }

    /* renamed from: c */
    public static Context m19158c(Context context) {
        return C2777g.m19140h(context);
    }
}
