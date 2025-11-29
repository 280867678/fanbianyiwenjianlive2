package com.hex.wanshiwu.v2.nidongde.xiongmao.util;

import com.hex.wanshiwu.v2.util.RandomStringGenerator;
import java.util.UUID;

/* renamed from: com.hex.wanshiwu.v2.nidongde.xiongmao.util.XiongMaoDeviceUtil */
/* loaded from: classes2.dex */
public class XiongMaoDeviceUtil {
    /* renamed from: a */
    public static String m9762a(String str) {
        return "2" + UUID.nameUUIDFromBytes(str.getBytes()).toString().replace("-", "");
    }

    /* renamed from: b */
    public static String m9761b() {
        return RandomStringGenerator.m8912c() + System.currentTimeMillis();
    }

    /* renamed from: c */
    public static String m9760c() {
        return UUID.randomUUID().toString().replace("-", "").toUpperCase();
    }

    /* renamed from: d */
    public static String m9759d() {
        return RandomStringGenerator.m8912c();
    }

    /* renamed from: a */
    public static String m9763a() {
        return RandomStringGenerator.m8916a(16);
    }
}
