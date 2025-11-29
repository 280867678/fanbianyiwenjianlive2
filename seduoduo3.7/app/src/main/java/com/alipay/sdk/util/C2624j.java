package com.alipay.sdk.util;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.sdk.app.EnvUtils;
import com.alipay.sdk.cons.C2575a;

/* renamed from: com.alipay.sdk.util.j */
/* loaded from: classes.dex */
public class C2624j {
    /* renamed from: a */
    public static String m35427a(Context context) {
        if (EnvUtils.m35714a()) {
            return "https://mobilegw.alipaydev.com/mgw.htm";
        }
        if (context == null) {
            return C2575a.f8841a;
        }
        String str = C2575a.f8841a;
        return TextUtils.isEmpty(str) ? C2575a.f8841a : str;
    }
}
