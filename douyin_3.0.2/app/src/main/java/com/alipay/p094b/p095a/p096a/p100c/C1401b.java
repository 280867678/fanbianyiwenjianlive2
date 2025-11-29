package com.alipay.p094b.p095a.p096a.p100c;

import com.alipay.p094b.p095a.p096a.p097a.C1391a;
import java.io.File;

/* renamed from: com.alipay.b.a.a.c.b */
/* loaded from: classes.dex */
public final class C1401b {
    /* renamed from: a */
    public static String m29028a(String str) {
        String str2 = "";
        try {
            str2 = C1405f.m29022a(str);
        } catch (Throwable unused) {
        }
        if (!C1391a.m29114a(str2)) {
            return str2;
        }
        return C1402c.m29026a(".SystemConfig" + File.separator + str);
    }
}
