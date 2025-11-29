package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.C6243ay;
import com.xiaomi.push.C6340bh;

/* renamed from: com.xiaomi.mipush.sdk.ab */
/* loaded from: classes2.dex */
public class C6218ab {
    /* renamed from: a */
    public static AbstractC6216a m3044a(Context context, EnumC6236ar arVar) {
        return m3043b(context, arVar);
    }

    /* renamed from: b */
    private static AbstractC6216a m3043b(Context context, EnumC6236ar arVar) {
        C6243ay.C6244a a = C6243ay.m2908a(arVar);
        if (a == null || TextUtils.isEmpty(a.f23882a) || TextUtils.isEmpty(a.f23883b)) {
            return null;
        }
        return (AbstractC6216a) C6340bh.m2547a(a.f23882a, a.f23883b, context);
    }
}
