package com.blankj.utilcode.util;

import android.app.Activity;
import android.os.Build;

/* renamed from: com.blankj.utilcode.util.a */
/* loaded from: classes.dex */
public final class C3346a {
    /* renamed from: a */
    public static boolean m15346a(Activity activity) {
        return activity != null && !activity.isFinishing() && (Build.VERSION.SDK_INT < 17 || !activity.isDestroyed());
    }
}
