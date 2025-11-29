package com.huawei.hms.p329g;

import android.content.Context;
import android.text.TextUtils;

/* renamed from: com.huawei.hms.g.bg */
/* loaded from: classes.dex */
public abstract class AbstractC3366bg {
    /* renamed from: a */
    public static String m8573a(Context context, String str, String str2) {
        if (!TextUtils.isEmpty(AbstractC3326a.m8750c(str, str2))) {
            return AbstractC3326a.m8750c(str, str2);
        }
        C3385g.m8415b("hmsSdk", "getAndroidId(): to getConfigByType()");
        return m8571c(context, str, str2);
    }

    /* renamed from: b */
    public static String m8572b(Context context, String str, String str2) {
        if (!str2.equals("oper") && !str2.equals("maint") && !str2.equals("diffprivacy") && !str2.equals("preins")) {
            C3385g.m8413c("hmsSdk", "getChannel(): Invalid type: " + str2);
            return "";
        }
        return m8570d(context, str, str2);
    }

    /* renamed from: c */
    private static String m8571c(Context context, String str, String str2) {
        if (!AbstractC3326a.m8744i(str, str2)) {
            return "";
        }
        if (TextUtils.isEmpty(AbstractC3328ab.m8732c())) {
            C3368bi.m8567a().m8563c().m8505f(C3338ak.m8575f(context));
        }
        return AbstractC3328ab.m8732c();
    }

    /* renamed from: d */
    private static String m8570d(Context context, String str, String str2) {
        if (!TextUtils.isEmpty(AbstractC3353ax.m8624b(str, str2))) {
            return AbstractC3353ax.m8624b(str, str2);
        }
        C3371bl c = C3368bi.m8567a().m8563c();
        if (TextUtils.isEmpty(c.m8508e())) {
            String g = C3338ak.m8574g(context);
            if (!C3327aa.m8740a("channel", g, 256)) {
                g = "";
            }
            c.m8513b(g);
        }
        return c.m8508e();
    }
}
