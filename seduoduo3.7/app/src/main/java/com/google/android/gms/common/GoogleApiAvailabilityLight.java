package com.google.android.gms.common;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.HideFirstParty;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.zzg;
import com.google.android.gms.common.util.DeviceProperties;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.common.wrappers.Wrappers;

@ShowFirstParty
@KeepForSdk
/* loaded from: classes.dex */
public class GoogleApiAvailabilityLight {
    @KeepForSdk

    /* renamed from: a */
    public static final int f19881a = GooglePlayServicesUtilLight.f19885a;

    /* renamed from: b */
    public static final GoogleApiAvailabilityLight f19882b = new GoogleApiAvailabilityLight();

    @KeepForSdk
    /* renamed from: a */
    public static GoogleApiAvailabilityLight m24985a() {
        return f19882b;
    }

    @HideFirstParty
    @KeepForSdk
    /* renamed from: b */
    public int m24980b(Context context) {
        return m24983a(context, f19881a);
    }

    @KeepForSdk
    /* renamed from: a */
    public int m24983a(Context context, int i) {
        int b = GooglePlayServicesUtilLight.m24971b(context, i);
        if (GooglePlayServicesUtilLight.m24969c(context, b)) {
            return 18;
        }
        return b;
    }

    @KeepForSdk
    /* renamed from: b */
    public void m24979b(Context context, int i) throws GooglePlayServicesRepairableException, GooglePlayServicesNotAvailableException {
        GooglePlayServicesUtilLight.m24976a(context, i);
    }

    @Nullable
    @ShowFirstParty
    @KeepForSdk
    /* renamed from: a */
    public Intent m24982a(Context context, int i, @Nullable String str) {
        if (i == 1 || i == 2) {
            if (context == null || !DeviceProperties.m24750c(context)) {
                return zzg.m24785a("com.google.android.gms", m24981a(context, str));
            }
            return zzg.m24787a();
        } else if (i != 3) {
            return null;
        } else {
            return zzg.m24786a("com.google.android.gms");
        }
    }

    @ShowFirstParty
    @KeepForSdk
    /* renamed from: a */
    public int m24984a(Context context) {
        return GooglePlayServicesUtilLight.m24977a(context);
    }

    @VisibleForTesting
    /* renamed from: a */
    public static String m24981a(@Nullable Context context, @Nullable String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("gcore_");
        sb.append(f19881a);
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
                sb.append(Wrappers.m24714a(context).m24715b(context.getPackageName(), 0).versionCode);
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        return sb.toString();
    }
}
