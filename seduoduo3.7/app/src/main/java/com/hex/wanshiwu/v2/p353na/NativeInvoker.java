package com.hex.wanshiwu.v2.p353na;

import com.android.baidu.Helper;

/* renamed from: com.hex.wanshiwu.v2.na.NativeInvoker */
/* loaded from: classes2.dex */
public class NativeInvoker {
    /* renamed from: a */
    public static void m14377a(String str, String str2) {
        Helper.init(str, str2);
    }

    /* renamed from: b */
    public static String m14375b() {
        return Helper.getHeader();
    }

    /* renamed from: a */
    public static String m14379a() {
        return Helper.getDevId();
    }

    /* renamed from: a */
    public static byte[] m14378a(String str) {
        return Helper.makeRequest(str);
    }

    /* renamed from: a */
    public static String m14376a(byte[] bArr) {
        return Helper.makeResponse(bArr);
    }
}
