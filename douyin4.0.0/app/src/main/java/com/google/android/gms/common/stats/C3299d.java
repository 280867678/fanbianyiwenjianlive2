package com.google.android.gms.common.stats;

import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.util.C3311ad;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.Arrays;
import java.util.List;

@KeepForSdk
/* renamed from: com.google.android.gms.common.stats.d */
/* loaded from: classes.dex */
public class C3299d {

    /* renamed from: b */
    private static Boolean f21763b;

    /* renamed from: a */
    private static C3299d f21762a = new C3299d();
    @VisibleForTesting

    /* renamed from: c */
    private static boolean f21764c = false;

    @KeepForSdk
    /* renamed from: a */
    public static C3299d m21113a() {
        return f21762a;
    }

    @KeepForSdk
    /* renamed from: a */
    public void m21111a(Context context, Intent intent, String str, String str2, String str3, int i, String str4) {
        m21109a(context, intent.getStringExtra(C3297b.f21753b), 7, str, str2, str3, i, Arrays.asList(str4));
    }

    @KeepForSdk
    /* renamed from: a */
    public void m21112a(Context context, Intent intent) {
        m21109a(context, intent.getStringExtra(C3297b.f21753b), 8, (String) null, (String) null, (String) null, 0, (List<String>) null);
    }

    @KeepForSdk
    /* renamed from: a */
    public void m21109a(Context context, String str, int i, String str2, String str3, String str4, int i2, List<String> list) {
        m21108a(context, str, i, str2, str3, str4, i2, list, 0L);
    }

    @KeepForSdk
    /* renamed from: a */
    public void m21108a(Context context, String str, int i, String str2, String str3, String str4, int i2, List<String> list, long j) {
        if (m21106b()) {
            if (TextUtils.isEmpty(str)) {
                String valueOf = String.valueOf(str);
                Log.e("WakeLockTracker", valueOf.length() != 0 ? "missing wakeLock key. ".concat(valueOf) : new String("missing wakeLock key. "));
            } else if (7 == i || 8 == i || 10 == i || 11 == i) {
                m21110a(context, new WakeLockEvent(System.currentTimeMillis(), i, str2, i2, C3298c.m21114a(list), str, SystemClock.elapsedRealtime(), C3311ad.m21081a(context), str3, C3298c.m21115a(context.getPackageName()), C3311ad.m21080b(context), j, str4, false));
            }
        }
    }

    @KeepForSdk
    /* renamed from: a */
    public void m21107a(Context context, String str, String str2, String str3, int i, List<String> list, boolean z, long j) {
        if (m21106b()) {
            m21110a(context, new WakeLockEvent(System.currentTimeMillis(), 16, str, i, C3298c.m21114a(list), null, j, C3311ad.m21081a(context), str2, C3298c.m21115a(context.getPackageName()), C3311ad.m21080b(context), 0L, str3, z));
        }
    }

    /* renamed from: a */
    private static void m21110a(Context context, WakeLockEvent wakeLockEvent) {
        try {
            context.startService(new Intent().setComponent(C3297b.f21752a).putExtra("com.google.android.gms.common.stats.EXTRA_LOG_EVENT", wakeLockEvent));
        } catch (Exception e) {
            Log.wtf("WakeLockTracker", e);
        }
    }

    /* renamed from: b */
    private static boolean m21106b() {
        if (f21763b == null) {
            f21763b = false;
        }
        return f21763b.booleanValue();
    }
}
