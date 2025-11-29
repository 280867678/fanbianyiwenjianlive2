package com.google.android.gms.common.util;

import android.content.Context;
import android.os.DropBoxManager;
import android.util.Log;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;

@KeepForSdk
/* loaded from: classes.dex */
public final class CrashUtils {

    /* renamed from: a */
    public static final String[] f20074a = {"android.", "com.android.", "dalvik.", "java.", "javax."};

    /* renamed from: b */
    public static DropBoxManager f20075b = null;

    /* renamed from: c */
    public static boolean f20076c = false;

    /* renamed from: d */
    public static int f20077d = -1;

    /* renamed from: e */
    public static int f20078e = 0;

    /* renamed from: f */
    public static int f20079f = 0;

    @KeepForSdk
    /* renamed from: a */
    public static boolean m24759a(Context context, Throwable th) {
        return m24758a(context, th, 536870912);
    }

    /* renamed from: a */
    public static boolean m24758a(Context context, Throwable th, int i) {
        try {
            Preconditions.m24858a(context);
            Preconditions.m24858a(th);
            return false;
        } catch (Exception e) {
            Log.e("CrashUtils", "Error adding exception to DropBox!", e);
            return false;
        }
    }
}
