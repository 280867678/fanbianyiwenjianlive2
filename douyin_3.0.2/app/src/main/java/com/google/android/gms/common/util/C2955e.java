package com.google.android.gms.common.util;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.p190e.C2775c;

@KeepForSdk
/* renamed from: com.google.android.gms.common.util.e */
/* loaded from: classes.dex */
public class C2955e {
    private C2955e() {
    }

    @KeepForSdk
    /* renamed from: a */
    public static boolean m18467a() {
        return false;
    }

    @KeepForSdk
    /* renamed from: a */
    public static int m18466a(Context context, String str) {
        Bundle bundle;
        PackageInfo c = m18464c(context, str);
        if (c == null || c.applicationInfo == null || (bundle = c.applicationInfo.metaData) == null) {
            return -1;
        }
        return bundle.getInt("com.google.android.gms.version", -1);
    }

    @Nullable
    /* renamed from: c */
    private static PackageInfo m18464c(Context context, String str) {
        try {
            return C2775c.m19172a(context).m19173b(str, 128);
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static boolean m18465b(Context context, String str) {
        "com.google.android.gms".equals(str);
        try {
            return (C2775c.m19172a(context).m19177a(str, 0).flags & 2097152) != 0;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }
}
