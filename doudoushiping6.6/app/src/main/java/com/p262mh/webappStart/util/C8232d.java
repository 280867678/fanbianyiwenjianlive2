package com.p262mh.webappStart.util;

import com.gen.p172mh.webapp_extensions.WebApplication;

/* renamed from: com.mh.webappStart.util.d */
/* loaded from: classes4.dex */
public final class C8232d {

    /* renamed from: a */
    private static float f26459a = -1.0f;

    /* renamed from: b */
    private static int f26460b = -1;

    /* renamed from: c */
    private static int f26461c = -1;

    /* renamed from: a */
    public static float m43383a() {
        if (f26459a <= 0.0f) {
            f26459a = WebApplication.getInstance().getApplication().getResources().getDisplayMetrics().density;
        }
        return f26459a;
    }

    /* renamed from: a */
    public static int m43382a(float f) {
        return (int) ((f * m43383a()) + 0.5f);
    }
}
