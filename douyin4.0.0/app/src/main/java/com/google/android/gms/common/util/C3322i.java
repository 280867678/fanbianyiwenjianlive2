package com.google.android.gms.common.util;

import android.content.Context;
import android.os.DropBoxManager;
import android.util.Log;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.C3156aa;
import javax.annotation.concurrent.GuardedBy;

@KeepForSdk
/* renamed from: com.google.android.gms.common.util.i */
/* loaded from: classes.dex */
public final class C3322i {

    /* renamed from: a */
    private static final String[] f21793a = {"android.", "com.android.", "dalvik.", "java.", "javax."};

    /* renamed from: b */
    private static DropBoxManager f21794b = null;

    /* renamed from: c */
    private static boolean f21795c = false;

    /* renamed from: d */
    private static int f21796d = -1;
    @GuardedBy("CrashUtils.class")

    /* renamed from: e */
    private static int f21797e = 0;
    @GuardedBy("CrashUtils.class")

    /* renamed from: f */
    private static int f21798f = 0;

    @KeepForSdk
    /* renamed from: a */
    public static boolean m21035a(Context context, Throwable th) {
        return m21034a(context, th, 536870912);
    }

    /* renamed from: a */
    private static boolean m21034a(Context context, Throwable th, int i) {
        try {
            C3156aa.m21635a(context);
            C3156aa.m21635a(th);
            return false;
        } catch (Exception e) {
            Log.e("CrashUtils", "Error adding exception to DropBox!", e);
            return false;
        }
    }
}
