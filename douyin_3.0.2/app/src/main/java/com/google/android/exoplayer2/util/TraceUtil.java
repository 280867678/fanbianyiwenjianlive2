package com.google.android.exoplayer2.util;

import android.annotation.TargetApi;
import android.os.Trace;

/* renamed from: com.google.android.exoplayer2.util.z */
/* loaded from: classes.dex */
public final class TraceUtil {
    private TraceUtil() {
    }

    /* renamed from: a */
    public static void m20111a(String str) {
        if (C2493ab.f18334a >= 18) {
            m20109b(str);
        }
    }

    /* renamed from: a */
    public static void m20112a() {
        if (C2493ab.f18334a >= 18) {
            m20110b();
        }
    }

    @TargetApi(18)
    /* renamed from: b */
    private static void m20109b(String str) {
        Trace.beginSection(str);
    }

    @TargetApi(18)
    /* renamed from: b */
    private static void m20110b() {
        Trace.endSection();
    }
}
