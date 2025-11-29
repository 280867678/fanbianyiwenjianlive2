package com.google.android.gms.common.util;

import android.content.Context;
import android.os.DropBoxManager;
import android.util.Log;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.C2793aa;
import javax.annotation.concurrent.GuardedBy;

@KeepForSdk
/* renamed from: com.google.android.gms.common.util.i */
/* loaded from: classes.dex */
public final class C2959i {

    /* renamed from: a */
    private static final String[] f19767a = {"android.", "com.android.", "dalvik.", "java.", "javax."};

    /* renamed from: b */
    private static DropBoxManager f19768b = null;

    /* renamed from: c */
    private static boolean f19769c = false;

    /* renamed from: d */
    private static int f19770d = -1;
    @GuardedBy("CrashUtils.class")

    /* renamed from: e */
    private static int f19771e = 0;
    @GuardedBy("CrashUtils.class")

    /* renamed from: f */
    private static int f19772f = 0;

    @KeepForSdk
    /* renamed from: a */
    public static boolean m18450a(Context context, Throwable th) {
        return m18449a(context, th, 536870912);
    }

    /* renamed from: a */
    private static boolean m18449a(Context context, Throwable th, int i) {
        try {
            C2793aa.m19050a(context);
            C2793aa.m19050a(th);
            return false;
        } catch (Exception e) {
            Log.e("CrashUtils", "Error adding exception to DropBox!", e);
            return false;
        }
    }
}
