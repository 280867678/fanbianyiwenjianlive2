package com.alipay.sdk.p210j;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.sdk.app.C1867a;
import com.alipay.sdk.p201b.C1892a;

/* renamed from: com.alipay.sdk.j.j */
/* loaded from: classes.dex */
public final class C1929j {
    /* renamed from: a */
    public static String m16366a(Context context) {
        if (C1867a.m16490a()) {
            return "https://mobilegw.alipaydev.com/mgw.htm";
        }
        if (context == null) {
            return C1892a.f8250a;
        }
        String str = C1892a.f8250a;
        return TextUtils.isEmpty(str) ? C1892a.f8250a : str;
    }
}
