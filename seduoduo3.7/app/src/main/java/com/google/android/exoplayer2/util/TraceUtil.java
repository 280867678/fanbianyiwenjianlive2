package com.google.android.exoplayer2.util;

import android.os.Trace;

/* loaded from: classes.dex */
public final class TraceUtil {
    /* renamed from: a */
    public static void m25372a(String str) {
        if (Util.f19577a >= 18) {
            m25370b(str);
        }
    }

    /* renamed from: b */
    public static void m25370b(String str) {
        Trace.beginSection(str);
    }

    /* renamed from: b */
    public static void m25371b() {
        Trace.endSection();
    }

    /* renamed from: a */
    public static void m25373a() {
        if (Util.f19577a >= 18) {
            m25371b();
        }
    }
}
