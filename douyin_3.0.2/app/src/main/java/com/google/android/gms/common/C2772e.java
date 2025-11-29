package com.google.android.gms.common;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.C2838bb;
import com.google.android.gms.common.internal.HideFirstParty;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.p190e.C2775c;
import com.google.android.gms.common.util.C2962l;
import com.google.android.gms.common.util.VisibleForTesting;

@ShowFirstParty
@KeepForSdk
/* renamed from: com.google.android.gms.common.e */
/* loaded from: classes.dex */
public class C2772e {
    @KeepForSdk

    /* renamed from: d */
    public static final String f19319d = "com.google.android.gms";
    @KeepForSdk

    /* renamed from: e */
    public static final String f19320e = "com.android.vending";
    @KeepForSdk

    /* renamed from: f */
    static final String f19321f = "d";
    @KeepForSdk

    /* renamed from: g */
    static final String f19322g = "n";
    @KeepForSdk

    /* renamed from: c */
    public static final int f19318c = C2777g.f19336e;

    /* renamed from: a */
    private static final C2772e f19317a = new C2772e();

    @KeepForSdk
    /* renamed from: b */
    public static C2772e m19193b() {
        return f19317a;
    }

    @HideFirstParty
    @KeepForSdk
    /* renamed from: a */
    public int mo19198a(Context context) {
        return mo19190b(context, f19318c);
    }

    @KeepForSdk
    /* renamed from: b */
    public int mo19190b(Context context, int i) {
        int b = C2777g.m19152b(context, i);
        if (C2777g.m19144e(context, b)) {
            return 18;
        }
        return b;
    }

    @KeepForSdk
    /* renamed from: c */
    public void m19187c(Context context, int i) throws GooglePlayServicesRepairableException, GooglePlayServicesNotAvailableException {
        C2777g.m19150c(context, i);
    }

    @KeepForSdk
    /* renamed from: a */
    public boolean mo19199a(int i) {
        return C2777g.m19146e(i);
    }

    @Deprecated
    @Nullable
    @ShowFirstParty
    @KeepForSdk
    /* renamed from: c */
    public Intent m19188c(int i) {
        return mo19195a((Context) null, i, (String) null);
    }

    @Nullable
    @ShowFirstParty
    @KeepForSdk
    /* renamed from: a */
    public Intent mo19195a(Context context, int i, @Nullable String str) {
        switch (i) {
            case 1:
            case 2:
                if (context == null || !C2962l.m18438b(context)) {
                    return C2838bb.m19009a("com.google.android.gms", m19194a(context, str));
                }
                return C2838bb.m19011a();
            case 3:
                return C2838bb.m19010a("com.google.android.gms");
            default:
                return null;
        }
    }

    @Nullable
    @KeepForSdk
    /* renamed from: a */
    public PendingIntent mo19197a(Context context, int i, int i2) {
        return m19196a(context, i, i2, null);
    }

    @Nullable
    @ShowFirstParty
    @KeepForSdk
    /* renamed from: a */
    public PendingIntent m19196a(Context context, int i, int i2, @Nullable String str) {
        Intent a = mo19195a(context, i, str);
        if (a == null) {
            return null;
        }
        return PendingIntent.getActivity(context, i2, a, 134217728);
    }

    @KeepForSdk
    /* renamed from: d */
    public void m19186d(Context context) {
        C2777g.m19143f(context);
    }

    @ShowFirstParty
    @KeepForSdk
    /* renamed from: b */
    public int mo19191b(Context context) {
        return C2777g.m19139i(context);
    }

    @ShowFirstParty
    @KeepForSdk
    /* renamed from: e */
    public int m19184e(Context context) {
        return C2777g.m19138j(context);
    }

    @ShowFirstParty
    @KeepForSdk
    /* renamed from: d */
    public boolean m19185d(Context context, int i) {
        return C2777g.m19144e(context, i);
    }

    @ShowFirstParty
    @KeepForSdk
    /* renamed from: e */
    public boolean m19183e(Context context, int i) {
        return C2777g.m19142f(context, i);
    }

    @KeepForSdk
    /* renamed from: b */
    public boolean m19189b(Context context, String str) {
        return C2777g.m19155a(context, str);
    }

    @KeepForSdk
    /* renamed from: b */
    public String mo19192b(int i) {
        return C2777g.m19151c(i);
    }

    @VisibleForTesting
    /* renamed from: a */
    private static String m19194a(@Nullable Context context, @Nullable String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("gcore_");
        sb.append(f19318c);
        sb.append("-");
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
        }
        sb.append("-");
        if (context != null) {
            sb.append(context.getPackageName());
        }
        sb.append("-");
        if (context != null) {
            try {
                sb.append(C2775c.m19172a(context).m19173b(context.getPackageName(), 0).versionCode);
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        return sb.toString();
    }
}
