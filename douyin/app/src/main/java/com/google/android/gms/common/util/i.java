package com.google.android.gms.common.util;

import android.content.Context;
import android.os.DropBoxManager;
import android.util.Log;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.a0;
import javax.annotation.concurrent.GuardedBy;

@KeepForSdk
/* loaded from: classes.dex */
public final class i {

    /* renamed from: a  reason: collision with root package name */
    private static final String[] f6098a = {"android.", "com.android.", "dalvik.", "java.", "javax."};

    /* renamed from: b  reason: collision with root package name */
    private static DropBoxManager f6099b = null;

    /* renamed from: c  reason: collision with root package name */
    private static boolean f6100c = false;

    /* renamed from: d  reason: collision with root package name */
    private static int f6101d = -1;
    @GuardedBy("CrashUtils.class")
    private static int e = 0;
    @GuardedBy("CrashUtils.class")
    private static int f = 0;

    @KeepForSdk
    public static boolean a(Context context, Throwable th) {
        return a(context, th, 536870912);
    }

    private static boolean a(Context context, Throwable th, int i) {
        try {
            a0.a(context);
            a0.a(th);
            return false;
        } catch (Exception e2) {
            Log.e("CrashUtils", "Error adding exception to DropBox!", e2);
            return false;
        }
    }
}
