package com.alipay.security.mobile.module.p049c;

import com.alipay.security.mobile.module.p046a.C1027a;
import java.io.File;

/* renamed from: com.alipay.security.mobile.module.c.b */
public final class C1037b {
    /* renamed from: a */
    public static String m1550a(String str) {
        String str2;
        try {
            str2 = C1041f.m1556a(str);
        } catch (Throwable unused) {
            str2 = "";
        }
        if (!C1027a.m1466a(str2)) {
            return str2;
        }
        return C1038c.m1551a(".SystemConfig" + File.separator + str);
    }
}
