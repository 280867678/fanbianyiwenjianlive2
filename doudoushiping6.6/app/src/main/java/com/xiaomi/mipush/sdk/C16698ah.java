package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.C16723bd;
import com.xiaomi.push.C16793an;

/* renamed from: com.xiaomi.mipush.sdk.ah */
/* loaded from: classes3.dex */
public class C16698ah {
    /* renamed from: a */
    public static AbstractC16690a m21865a(Context context, EnumC16739e eVar) {
        return m21864b(context, eVar);
    }

    /* renamed from: b */
    private static AbstractC16690a m21864b(Context context, EnumC16739e eVar) {
        C16723bd.C16724a a = C16723bd.m21703a(eVar);
        if (a == null || TextUtils.isEmpty(a.f52555a) || TextUtils.isEmpty(a.f52556b)) {
            return null;
        }
        return (AbstractC16690a) C16793an.m21380a(a.f52555a, a.f52556b, context);
    }
}
