package com.alipay.security.mobile.module.p328c;

import com.alipay.security.mobile.module.p325a.C2654a;
import java.io.File;

/* renamed from: com.alipay.security.mobile.module.c.b */
/* loaded from: classes.dex */
public final class C2664b {
    /* renamed from: a */
    public static String m35235a(String str) {
        String str2;
        try {
            str2 = C2668f.m35229a(str);
        } catch (Throwable unused) {
            str2 = "";
        }
        if (!C2654a.m35321a(str2)) {
            return str2;
        }
        return C2665c.m35233a(".SystemConfig" + File.separator + str);
    }
}
