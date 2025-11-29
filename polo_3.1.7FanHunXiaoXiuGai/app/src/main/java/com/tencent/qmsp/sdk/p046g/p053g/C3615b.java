package com.tencent.qmsp.sdk.p046g.p053g;

import android.content.Context;

/* renamed from: com.tencent.qmsp.sdk.g.g.b */
/* loaded from: classes2.dex */
public class C3615b {
    /* renamed from: a */
    public static String m12030a(Context context) {
        if (C3614a.f10701a) {
            return C3621e.f10707f.m12022a(C3614a.m12032a(context), "AUID");
        }
        throw new RuntimeException("SDK Need Init First!");
    }

    /* renamed from: a */
    public static boolean m12031a() {
        if (C3614a.f10701a) {
            return C3614a.f10702b;
        }
        throw new RuntimeException("SDK Need Init First!");
    }

    /* renamed from: b */
    public static String m12029b(Context context) {
        if (C3614a.f10701a) {
            return C3621e.f10707f.m12022a(C3614a.m12032a(context), "OUID");
        }
        throw new RuntimeException("SDK Need Init First!");
    }

    /* renamed from: c */
    public static void m12028c(Context context) {
        C3614a.f10702b = C3621e.f10707f.m12023a(C3614a.m12032a(context));
        C3614a.f10701a = true;
    }
}
