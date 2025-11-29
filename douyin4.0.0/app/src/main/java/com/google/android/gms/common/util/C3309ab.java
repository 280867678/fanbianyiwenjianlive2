package com.google.android.gms.common.util;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
import com.google.android.gms.common.C3141h;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.p210e.C3138c;

@KeepForSdk
/* renamed from: com.google.android.gms.common.util.ab */
/* loaded from: classes.dex */
public final class C3309ab {
    private C3309ab() {
    }

    @KeepForSdk
    /* renamed from: a */
    public static boolean m21099a(Context context, int i) {
        if (!m21098a(context, i, "com.google.android.gms")) {
            return false;
        }
        try {
            return C3141h.m21719a(context).m21718a(context.getPackageManager().getPackageInfo("com.google.android.gms", 64));
        } catch (PackageManager.NameNotFoundException unused) {
            if (Log.isLoggable("UidVerifier", 3)) {
                Log.d("UidVerifier", "Package manager can't find google play services package, defaulting to false");
            }
            return false;
        }
    }

    @KeepForSdk
    @TargetApi(19)
    /* renamed from: a */
    public static boolean m21098a(Context context, int i, String str) {
        return C3138c.m21757a(context).m21764a(i, str);
    }
}
