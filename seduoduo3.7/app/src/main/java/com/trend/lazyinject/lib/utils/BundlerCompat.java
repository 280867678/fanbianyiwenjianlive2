package com.trend.lazyinject.lib.utils;

import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import com.trend.lazyinject.lib.reflection.BundleMirro;

/* loaded from: classes2.dex */
public class BundlerCompat {
    /* renamed from: a */
    public static IBinder m7399a(Bundle bundle, String str) {
        return Build.VERSION.SDK_INT >= 18 ? bundle.getBinder(str) : BundleMirro.f34007b.m7403a(bundle, str);
    }

    /* renamed from: a */
    public static void m7398a(Bundle bundle, String str, IBinder iBinder) {
        if (Build.VERSION.SDK_INT >= 18) {
            bundle.putBinder(str, iBinder);
        } else {
            BundleMirro.f34006a.m7403a(bundle, str, iBinder);
        }
    }
}
