package com.alipay.sdk.util;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.sdk.app.EnvUtils;
import com.alipay.sdk.cons.C0951a;

/* renamed from: com.alipay.sdk.util.m */
public class C0997m {
    /* renamed from: a */
    public static String m1354a(Context context) {
        if (EnvUtils.isSandBox()) {
            return "https://mobilegw.alipaydev.com/mgw.htm";
        }
        if (context == null) {
            return C0951a.f972a;
        }
        String str = C0951a.f972a;
        return TextUtils.isEmpty(str) ? C0951a.f972a : str;
    }
}
