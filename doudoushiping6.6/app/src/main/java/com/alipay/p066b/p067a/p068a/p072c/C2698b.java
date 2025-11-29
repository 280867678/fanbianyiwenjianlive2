package com.alipay.p066b.p067a.p068a.p072c;

import com.alipay.p066b.p067a.p068a.p069a.C2688a;
import java.io.File;

/* renamed from: com.alipay.b.a.a.c.b */
/* loaded from: classes2.dex */
public final class C2698b {
    /* renamed from: a */
    public static String m66918a(String str) {
        String str2;
        try {
            str2 = C2702f.m66912a(str);
        } catch (Throwable unused) {
            str2 = "";
        }
        if (!C2688a.m67004a(str2)) {
            return str2;
        }
        return C2699c.m66916a(".SystemConfig" + File.separator + str);
    }
}
