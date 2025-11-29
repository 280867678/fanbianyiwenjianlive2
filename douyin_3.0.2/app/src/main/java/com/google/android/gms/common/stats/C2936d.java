package com.google.android.gms.common.stats;

import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.util.C2948ad;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.Arrays;
import java.util.List;

@KeepForSdk
/* renamed from: com.google.android.gms.common.stats.d */
/* loaded from: classes.dex */
public class C2936d {

    /* renamed from: b */
    private static Boolean f19737b;

    /* renamed from: a */
    private static C2936d f19736a = new C2936d();
    @VisibleForTesting

    /* renamed from: c */
    private static boolean f19738c = false;

    @KeepForSdk
    /* renamed from: a */
    public static C2936d m18528a() {
        return f19736a;
    }

    @KeepForSdk
    /* renamed from: a */
    public void m18526a(Context context, Intent intent, String str, String str2, String str3, int i, String str4) {
        m18524a(context, intent.getStringExtra(C2934b.f19727b), 7, str, str2, str3, i, Arrays.asList(str4));
    }

    @KeepForSdk
    /* renamed from: a */
    public void m18527a(Context context, Intent intent) {
        m18524a(context, intent.getStringExtra(C2934b.f19727b), 8, (String) null, (String) null, (String) null, 0, (List<String>) null);
    }

    @KeepForSdk
    /* renamed from: a */
    public void m18524a(Context context, String str, int i, String str2, String str3, String str4, int i2, List<String> list) {
        m18523a(context, str, i, str2, str3, str4, i2, list, 0L);
    }

    @KeepForSdk
    /* renamed from: a */
    public void m18523a(Context context, String str, int i, String str2, String str3, String str4, int i2, List<String> list, long j) {
        if (m18521b()) {
            if (TextUtils.isEmpty(str)) {
                String valueOf = String.valueOf(str);
                Log.e("WakeLockTracker", valueOf.length() != 0 ? "missing wakeLock key. ".concat(valueOf) : new String("missing wakeLock key. "));
            } else if (7 == i || 8 == i || 10 == i || 11 == i) {
                m18525a(context, new WakeLockEvent(System.currentTimeMillis(), i, str2, i2, C2935c.m18529a(list), str, SystemClock.elapsedRealtime(), C2948ad.m18496a(context), str3, C2935c.m18530a(context.getPackageName()), C2948ad.m18495b(context), j, str4, false));
            }
        }
    }

    @KeepForSdk
    /* renamed from: a */
    public void m18522a(Context context, String str, String str2, String str3, int i, List<String> list, boolean z, long j) {
        if (m18521b()) {
            m18525a(context, new WakeLockEvent(System.currentTimeMillis(), 16, str, i, C2935c.m18529a(list), null, j, C2948ad.m18496a(context), str2, C2935c.m18530a(context.getPackageName()), C2948ad.m18495b(context), 0L, str3, z));
        }
    }

    /* renamed from: a */
    private static void m18525a(Context context, WakeLockEvent wakeLockEvent) {
        try {
            context.startService(new Intent().setComponent(C2934b.f19726a).putExtra("com.google.android.gms.common.stats.EXTRA_LOG_EVENT", wakeLockEvent));
        } catch (Exception e) {
            Log.wtf("WakeLockTracker", e);
        }
    }

    /* renamed from: b */
    private static boolean m18521b() {
        if (f19737b == null) {
            f19737b = false;
        }
        return f19737b.booleanValue();
    }
}
