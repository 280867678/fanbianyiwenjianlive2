package com.alipay.p101b.p102a.p103a.p107c;

import com.alipay.p101b.p102a.p103a.p104a.C1603a;
import java.io.File;

/* renamed from: com.alipay.b.a.a.c.b */
/* loaded from: classes.dex */
public final class C1613b {
    /* renamed from: a */
    public static String m32872a(String str) {
        String str2 = "";
        try {
            str2 = C1617f.m32866a(str);
        } catch (Throwable unused) {
        }
        if (!C1603a.m32958a(str2)) {
            return str2;
        }
        return C1614c.m32870a(".SystemConfig" + File.separator + str);
    }
}
