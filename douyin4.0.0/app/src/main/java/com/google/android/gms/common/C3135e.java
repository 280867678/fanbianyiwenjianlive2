package com.google.android.gms.common;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.C3201bb;
import com.google.android.gms.common.internal.HideFirstParty;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.p210e.C3138c;
import com.google.android.gms.common.util.C3325l;
import com.google.android.gms.common.util.VisibleForTesting;

@ShowFirstParty
@KeepForSdk
/* renamed from: com.google.android.gms.common.e */
/* loaded from: classes.dex */
public class C3135e {
    @KeepForSdk

    /* renamed from: d */
    public static final String f21345d = "com.google.android.gms";
    @KeepForSdk

    /* renamed from: e */
    public static final String f21346e = "com.android.vending";
    @KeepForSdk

    /* renamed from: f */
    static final String f21347f = "d";
    @KeepForSdk

    /* renamed from: g */
    static final String f21348g = "n";
    @KeepForSdk

    /* renamed from: c */
    public static final int f21344c = C3140g.f21362e;

    /* renamed from: a */
    private static final C3135e f21343a = new C3135e();

    @KeepForSdk
    /* renamed from: b */
    public static C3135e m21778b() {
        return f21343a;
    }

    @HideFirstParty
    @KeepForSdk
    /* renamed from: a */
    public int mo21783a(Context context) {
        return mo21775b(context, f21344c);
    }

    @KeepForSdk
    /* renamed from: b */
    public int mo21775b(Context context, int i) {
        int b = C3140g.m21737b(context, i);
        if (C3140g.m21729e(context, b)) {
            return 18;
        }
        return b;
    }

    @KeepForSdk
    /* renamed from: c */
    public void m21772c(Context context, int i) throws GooglePlayServicesRepairableException, GooglePlayServicesNotAvailableException {
        C3140g.m21735c(context, i);
    }

    @KeepForSdk
    /* renamed from: a */
    public boolean mo21784a(int i) {
        return C3140g.m21731e(i);
    }

    @Deprecated
    @Nullable
    @ShowFirstParty
    @KeepForSdk
    /* renamed from: c */
    public Intent m21773c(int i) {
        return mo21780a((Context) null, i, (String) null);
    }

    @Nullable
    @ShowFirstParty
    @KeepForSdk
    /* renamed from: a */
    public Intent mo21780a(Context context, int i, @Nullable String str) {
        switch (i) {
            case 1:
            case 2:
                if (context == null || !C3325l.m21023b(context)) {
                    return C3201bb.m21594a("com.google.android.gms", m21779a(context, str));
                }
                return C3201bb.m21596a();
            case 3:
                return C3201bb.m21595a("com.google.android.gms");
            default:
                return null;
        }
    }

    @Nullable
    @KeepForSdk
    /* renamed from: a */
    public PendingIntent mo21782a(Context context, int i, int i2) {
        return m21781a(context, i, i2, null);
    }

    @Nullable
    @ShowFirstParty
    @KeepForSdk
    /* renamed from: a */
    public PendingIntent m21781a(Context context, int i, int i2, @Nullable String str) {
        Intent a = mo21780a(context, i, str);
        if (a == null) {
            return null;
        }
        return PendingIntent.getActivity(context, i2, a, 134217728);
    }

    @KeepForSdk
    /* renamed from: d */
    public void m21771d(Context context) {
        C3140g.m21728f(context);
    }

    @ShowFirstParty
    @KeepForSdk
    /* renamed from: b */
    public int mo21776b(Context context) {
        return C3140g.m21724i(context);
    }

    @ShowFirstParty
    @KeepForSdk
    /* renamed from: e */
    public int m21769e(Context context) {
        return C3140g.m21723j(context);
    }

    @ShowFirstParty
    @KeepForSdk
    /* renamed from: d */
    public boolean m21770d(Context context, int i) {
        return C3140g.m21729e(context, i);
    }

    @ShowFirstParty
    @KeepForSdk
    /* renamed from: e */
    public boolean m21768e(Context context, int i) {
        return C3140g.m21727f(context, i);
    }

    @KeepForSdk
    /* renamed from: b */
    public boolean m21774b(Context context, String str) {
        return C3140g.m21740a(context, str);
    }

    @KeepForSdk
    /* renamed from: b */
    public String mo21777b(int i) {
        return C3140g.m21736c(i);
    }

    @VisibleForTesting
    /* renamed from: a */
    private static String m21779a(@Nullable Context context, @Nullable String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("gcore_");
        sb.append(f21344c);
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
                sb.append(C3138c.m21757a(context).m21758b(context.getPackageName(), 0).versionCode);
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        return sb.toString();
    }
}
