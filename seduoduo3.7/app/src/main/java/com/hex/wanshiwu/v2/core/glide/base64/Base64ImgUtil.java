package com.hex.wanshiwu.v2.core.glide.base64;

/* renamed from: com.hex.wanshiwu.v2.core.glide.base64.Base64ImgUtil */
/* loaded from: classes2.dex */
public class Base64ImgUtil {

    /* renamed from: a */
    public static final int f29031a = 15;

    /* renamed from: a */
    public static boolean m14599a(String str) {
        return str.contains("BASE6420211125:");
    }

    /* renamed from: b */
    public static String m14598b(String str) {
        return "BASE6420211125:" + str;
    }

    /* renamed from: c */
    public static String m14597c(String str) {
        return str.substring(f29031a);
    }
}
