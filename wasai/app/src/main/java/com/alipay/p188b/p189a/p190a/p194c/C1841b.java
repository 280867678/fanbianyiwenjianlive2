package com.alipay.p188b.p189a.p190a.p194c;

import com.alipay.p188b.p189a.p190a.p191a.C1831a;
import java.io.File;

/* renamed from: com.alipay.b.a.a.c.b */
/* loaded from: classes.dex */
public final class C1841b {
    /* renamed from: a */
    public static String m16529a(String str) {
        String str2 = "";
        try {
            str2 = C1845f.m16523a(str);
        } catch (Throwable unused) {
        }
        if (!C1831a.m16621a(str2)) {
            return str2;
        }
        return C1842c.m16527a(".SystemConfig" + File.separator + str);
    }
}
