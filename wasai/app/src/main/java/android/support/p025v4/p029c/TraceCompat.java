package android.support.p025v4.p029c;

import android.os.Build;
import android.os.Trace;

/* renamed from: android.support.v4.c.h */
/* loaded from: classes.dex */
public final class TraceCompat {
    /* renamed from: a */
    public static void m24471a(String str) {
        if (Build.VERSION.SDK_INT >= 18) {
            Trace.beginSection(str);
        }
    }

    /* renamed from: a */
    public static void m24472a() {
        if (Build.VERSION.SDK_INT >= 18) {
            Trace.endSection();
        }
    }
}
