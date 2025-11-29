package com.google.android.gms.common.util;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.p210e.C3138c;

@KeepForSdk
/* renamed from: com.google.android.gms.common.util.e */
/* loaded from: classes.dex */
public class C3318e {
    private C3318e() {
    }

    @KeepForSdk
    /* renamed from: a */
    public static boolean m21052a() {
        return false;
    }

    @KeepForSdk
    /* renamed from: a */
    public static int m21051a(Context context, String str) {
        Bundle bundle;
        PackageInfo c = m21049c(context, str);
        if (c == null || c.applicationInfo == null || (bundle = c.applicationInfo.metaData) == null) {
            return -1;
        }
        return bundle.getInt("com.google.android.gms.version", -1);
    }

    @Nullable
    /* renamed from: c */
    private static PackageInfo m21049c(Context context, String str) {
        try {
            return C3138c.m21757a(context).m21758b(str, 128);
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static boolean m21050b(Context context, String str) {
        "com.google.android.gms".equals(str);
        try {
            return (C3138c.m21757a(context).m21762a(str, 0).flags & 2097152) != 0;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }
}
