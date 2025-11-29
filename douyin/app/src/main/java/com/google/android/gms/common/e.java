package com.google.android.gms.common;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.HideFirstParty;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.d1;
import com.google.android.gms.common.p.c;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.common.util.l;

@ShowFirstParty
@KeepForSdk
/* loaded from: classes.dex */
public class e {
    @KeepForSdk

    /* renamed from: b  reason: collision with root package name */
    public static final String f5945b = "com.google.android.gms";
    @KeepForSdk

    /* renamed from: c  reason: collision with root package name */
    public static final String f5946c = "com.android.vending";
    @KeepForSdk

    /* renamed from: d  reason: collision with root package name */
    static final String f5947d = "d";
    @KeepForSdk
    static final String e = "n";
    @KeepForSdk

    /* renamed from: a  reason: collision with root package name */
    public static final int f5944a = g.f5948a;
    private static final e f = new e();

    @KeepForSdk
    public static e a() {
        return f;
    }

    @ShowFirstParty
    @KeepForSdk
    public int b(Context context) {
        return g.b(context);
    }

    @KeepForSdk
    public boolean c(int i) {
        return g.c(i);
    }

    @HideFirstParty
    @KeepForSdk
    public int d(Context context) {
        return a(context, f5944a);
    }

    @KeepForSdk
    public int a(Context context, int i) {
        int b2 = g.b(context, i);
        if (g.d(context, b2)) {
            return 18;
        }
        return b2;
    }

    @ShowFirstParty
    @KeepForSdk
    public boolean b(Context context, int i) {
        return g.d(context, i);
    }

    @ShowFirstParty
    @KeepForSdk
    public int c(Context context) {
        return g.c(context);
    }

    @KeepForSdk
    public void d(Context context, int i) throws GooglePlayServicesRepairableException, GooglePlayServicesNotAvailableException {
        g.a(context, i);
    }

    @KeepForSdk
    public String b(int i) {
        return g.a(i);
    }

    @ShowFirstParty
    @KeepForSdk
    public boolean c(Context context, int i) {
        return g.e(context, i);
    }

    @VisibleForTesting
    private static String b(@Nullable Context context, @Nullable String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("gcore_");
        sb.append(f5944a);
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
                sb.append(c.a(context).b(context.getPackageName(), 0).versionCode);
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        return sb.toString();
    }

    @Deprecated
    @Nullable
    @ShowFirstParty
    @KeepForSdk
    public Intent a(int i) {
        return a((Context) null, i, (String) null);
    }

    @Nullable
    @ShowFirstParty
    @KeepForSdk
    public Intent a(Context context, int i, @Nullable String str) {
        if (i == 1 || i == 2) {
            if (context == null || !l.f(context)) {
                return d1.a("com.google.android.gms", b(context, str));
            }
            return d1.a();
        } else if (i != 3) {
            return null;
        } else {
            return d1.a("com.google.android.gms");
        }
    }

    @Nullable
    @KeepForSdk
    public PendingIntent a(Context context, int i, int i2) {
        return a(context, i, i2, null);
    }

    @Nullable
    @ShowFirstParty
    @KeepForSdk
    public PendingIntent a(Context context, int i, int i2, @Nullable String str) {
        Intent a2 = a(context, i, str);
        if (a2 == null) {
            return null;
        }
        return PendingIntent.getActivity(context, i2, a2, 134217728);
    }

    @KeepForSdk
    public void a(Context context) {
        g.a(context);
    }

    @KeepForSdk
    public boolean a(Context context, String str) {
        return g.a(context, str);
    }
}
