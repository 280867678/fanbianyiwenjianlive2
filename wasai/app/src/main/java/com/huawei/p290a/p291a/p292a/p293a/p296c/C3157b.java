package com.huawei.p290a.p291a.p292a.p293a.p296c;

import java.security.SecureRandom;

/* renamed from: com.huawei.a.a.a.a.c.b */
/* loaded from: classes.dex */
public class C3157b {
    /* renamed from: a */
    public static byte[] m9549a(int i) {
        try {
            byte[] bArr = new byte[i];
            new SecureRandom().nextBytes(bArr);
            return bArr;
        } catch (Exception e) {
            C3161f.m9537b("EncryptUtil", "generate secure random error" + e.getMessage());
            return new byte[0];
        }
    }
}
