package com.google.android.gms.common.util;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
import com.google.android.gms.common.C2778h;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.p190e.C2775c;

@KeepForSdk
/* renamed from: com.google.android.gms.common.util.ab */
/* loaded from: classes.dex */
public final class C2946ab {
    private C2946ab() {
    }

    @KeepForSdk
    /* renamed from: a */
    public static boolean m18514a(Context context, int i) {
        if (!m18513a(context, i, "com.google.android.gms")) {
            return false;
        }
        try {
            return C2778h.m19134a(context).m19133a(context.getPackageManager().getPackageInfo("com.google.android.gms", 64));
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
    public static boolean m18513a(Context context, int i, String str) {
        return C2775c.m19172a(context).m19179a(i, str);
    }
}
