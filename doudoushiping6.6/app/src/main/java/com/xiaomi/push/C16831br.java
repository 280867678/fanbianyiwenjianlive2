package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import java.text.SimpleDateFormat;

/* renamed from: com.xiaomi.push.br */
/* loaded from: classes3.dex */
public class C16831br {

    /* renamed from: a */
    private static SimpleDateFormat f52827a = new SimpleDateFormat("yyyy/MM/dd");

    /* renamed from: b */
    private static String f52828b = f52827a.format(Long.valueOf(System.currentTimeMillis()));

    /* renamed from: a */
    public static C17026hj m21272a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        C17026hj hjVar = new C17026hj();
        hjVar.m20274d("category_push_stat");
        hjVar.m20290a("push_sdk_stat_channel");
        hjVar.m20293a(1L);
        hjVar.m20282b(str);
        hjVar.m20287a(true);
        hjVar.m20283b(System.currentTimeMillis());
        hjVar.m20267g(C16809ba.m21318a(context).m21319a());
        hjVar.m20271e("com.xiaomi.xmsf");
        hjVar.m20269f("");
        hjVar.m20278c("push_stat");
        return hjVar;
    }
}
