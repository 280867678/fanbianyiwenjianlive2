package com.huawei.hms.p329g;

import android.content.Context;
import java.util.LinkedHashMap;

/* renamed from: com.huawei.hms.g.au */
/* loaded from: classes.dex */
public abstract class AbstractC3349au {

    /* renamed from: a */
    private static C3347as f15833a;

    /* renamed from: a */
    public static void m8641a() {
        if (m8637c() != null && C3332af.m8706a().m8705b()) {
            f15833a.m8648a(-1);
        }
    }

    /* renamed from: a */
    public static void m8640a(int i, String str, LinkedHashMap<String, String> linkedHashMap) {
        if (m8637c() != null && C3332af.m8706a().m8705b()) {
            if (i == 1 || i == 0) {
                f15833a.m8647a(i, str, linkedHashMap);
                return;
            }
            C3385g.m8415b("hmsSdk", "Data type no longer collects range.type: " + i);
        }
    }

    @Deprecated
    /* renamed from: a */
    public static void m8639a(Context context, String str, String str2) {
        if (m8637c() != null) {
            f15833a.m8646a(context, str, str2);
        }
    }

    /* renamed from: b */
    public static boolean m8638b() {
        return C3352aw.m8630a().m8627c();
    }

    /* renamed from: c */
    private static synchronized C3347as m8637c() {
        C3347as asVar;
        synchronized (AbstractC3349au.class) {
            if (f15833a == null) {
                f15833a = C3352aw.m8630a().m8628b();
            }
            asVar = f15833a;
        }
        return asVar;
    }
}
