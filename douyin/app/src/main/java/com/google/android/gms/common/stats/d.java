package com.google.android.gms.common.stats;

import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.common.util.e0;
import java.util.Arrays;
import java.util.List;

@KeepForSdk
/* loaded from: classes.dex */
public class d {

    /* renamed from: b  reason: collision with root package name */
    private static Boolean f6079b;

    /* renamed from: a  reason: collision with root package name */
    private static d f6078a = new d();
    @VisibleForTesting

    /* renamed from: c  reason: collision with root package name */
    private static boolean f6080c = false;

    @KeepForSdk
    public static d a() {
        return f6078a;
    }

    private static boolean b() {
        if (f6079b == null) {
            f6079b = false;
        }
        return f6079b.booleanValue();
    }

    @KeepForSdk
    public void a(Context context, Intent intent, String str, String str2, String str3, int i, String str4) {
        a(context, intent.getStringExtra(b.i), 7, str, str2, str3, i, Arrays.asList(str4));
    }

    @KeepForSdk
    public void a(Context context, Intent intent) {
        a(context, intent.getStringExtra(b.i), 8, (String) null, (String) null, (String) null, 0, (List<String>) null);
    }

    @KeepForSdk
    public void a(Context context, String str, int i, String str2, String str3, String str4, int i2, List<String> list) {
        a(context, str, i, str2, str3, str4, i2, list, 0L);
    }

    @KeepForSdk
    public void a(Context context, String str, int i, String str2, String str3, String str4, int i2, List<String> list, long j) {
        if (b()) {
            if (TextUtils.isEmpty(str)) {
                String valueOf = String.valueOf(str);
                Log.e("WakeLockTracker", valueOf.length() != 0 ? "missing wakeLock key. ".concat(valueOf) : new String("missing wakeLock key. "));
            } else if (7 == i || 8 == i || 10 == i || 11 == i) {
                a(context, new WakeLockEvent(System.currentTimeMillis(), i, str2, i2, c.a(list), str, SystemClock.elapsedRealtime(), e0.a(context), str3, c.a(context.getPackageName()), e0.b(context), j, str4, false));
            }
        }
    }

    @KeepForSdk
    public void a(Context context, String str, String str2, String str3, int i, List<String> list, boolean z, long j) {
        if (b()) {
            a(context, new WakeLockEvent(System.currentTimeMillis(), 16, str, i, c.a(list), null, j, e0.a(context), str2, c.a(context.getPackageName()), e0.b(context), 0L, str3, z));
        }
    }

    private static void a(Context context, WakeLockEvent wakeLockEvent) {
        try {
            context.startService(new Intent().setComponent(b.f6074a).putExtra("com.google.android.gms.common.stats.EXTRA_LOG_EVENT", wakeLockEvent));
        } catch (Exception e) {
            Log.wtf("WakeLockTracker", e);
        }
    }
}
