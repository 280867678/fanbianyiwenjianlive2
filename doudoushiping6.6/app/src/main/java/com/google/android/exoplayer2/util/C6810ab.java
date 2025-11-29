package com.google.android.exoplayer2.util;

import android.annotation.TargetApi;
import android.os.Trace;

/* renamed from: com.google.android.exoplayer2.util.ab */
/* loaded from: classes4.dex */
public final class C6810ab {
    private C6810ab() {
    }

    /* renamed from: a */
    public static void m47809a(String str) {
        if (C6812ad.f22479a >= 18) {
            m47807b(str);
        }
    }

    /* renamed from: a */
    public static void m47810a() {
        if (C6812ad.f22479a >= 18) {
            m47808b();
        }
    }

    @TargetApi(18)
    /* renamed from: b */
    private static void m47807b(String str) {
        Trace.beginSection(str);
    }

    @TargetApi(18)
    /* renamed from: b */
    private static void m47808b() {
        Trace.endSection();
    }
}
