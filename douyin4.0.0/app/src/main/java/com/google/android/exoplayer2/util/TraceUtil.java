package com.google.android.exoplayer2.util;

import android.annotation.TargetApi;
import android.os.Trace;

/* renamed from: com.google.android.exoplayer2.util.z */
/* loaded from: classes.dex */
public final class TraceUtil {
    private TraceUtil() {
    }

    /* renamed from: a */
    public static void m22696a(String str) {
        if (C2855ab.f20360a >= 18) {
            m22694b(str);
        }
    }

    /* renamed from: a */
    public static void m22697a() {
        if (C2855ab.f20360a >= 18) {
            m22695b();
        }
    }

    @TargetApi(18)
    /* renamed from: b */
    private static void m22694b(String str) {
        Trace.beginSection(str);
    }

    @TargetApi(18)
    /* renamed from: b */
    private static void m22695b() {
        Trace.endSection();
    }
}
