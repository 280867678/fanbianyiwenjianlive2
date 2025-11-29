package com.app.hubert.guide;

import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import com.app.hubert.guide.core.C3214a;

/* renamed from: com.app.hubert.guide.a */
/* loaded from: classes2.dex */
public class C3200a {

    /* renamed from: a */
    public static final String f9592a = "NewbieGuide";

    /* renamed from: b */
    public static final int f9593b = 1;

    /* renamed from: c */
    public static final int f9594c = -1;

    /* renamed from: a */
    public static C3214a m61420a(Activity activity) {
        return new C3214a(activity);
    }

    /* renamed from: a */
    public static C3214a m61419a(Fragment fragment) {
        return new C3214a(fragment);
    }

    /* renamed from: a */
    public static C3214a m61417a(android.support.p019v4.app.Fragment fragment) {
        return new C3214a(fragment);
    }

    /* renamed from: a */
    public static void m61418a(Context context, String str) {
        context.getSharedPreferences(f9592a, 0).edit().putInt(str, 0).apply();
    }
}
