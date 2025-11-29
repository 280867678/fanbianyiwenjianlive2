package com.alipay.sdk.util;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.sdk.app.EnvUtils;
import com.alipay.sdk.cons.a;

/* loaded from: classes2.dex */
public class m {
    public static String a(Context context) {
        if (EnvUtils.isSandBox()) {
            return "https://mobilegw.alipaydev.com/mgw.htm";
        }
        if (context == null) {
            return a.f374a;
        }
        String str = a.f374a;
        return TextUtils.isEmpty(str) ? a.f374a : str;
    }
}
