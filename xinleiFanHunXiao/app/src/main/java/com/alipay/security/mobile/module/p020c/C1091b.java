package com.alipay.security.mobile.module.p020c;

import com.alipay.security.mobile.module.p017a.C1081a;
import java.io.File;

/* renamed from: com.alipay.security.mobile.module.c.b */
/* loaded from: classes.dex */
public final class C1091b {
    /* renamed from: a */
    public static String m1932a(String str) {
        String str2;
        try {
            str2 = C1095f.m1926a(str);
        } catch (Throwable unused) {
            str2 = "";
        }
        if (!C1081a.m2018a(str2)) {
            return str2;
        }
        return C1092c.m1930a(".SystemConfig" + File.separator + str);
    }
}
