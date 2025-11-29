package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import java.text.SimpleDateFormat;

/* renamed from: com.xiaomi.push.cl */
/* loaded from: classes2.dex */
public class C6379cl {

    /* renamed from: a */
    private static SimpleDateFormat f24171a = new SimpleDateFormat("yyyy/MM/dd");

    /* renamed from: a */
    private static String f24170a = f24171a.format(Long.valueOf(System.currentTimeMillis()));

    /* renamed from: a */
    public static C6548hj m2396a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        C6548hj hjVar = new C6548hj();
        hjVar.m1608d("category_push_stat");
        hjVar.m1624a("push_sdk_stat_channel");
        hjVar.m1627a(1L);
        hjVar.m1616b(str);
        hjVar.m1621a(true);
        hjVar.m1617b(System.currentTimeMillis());
        hjVar.m1601g(C6355bu.m2489a(context).m2491a());
        hjVar.m1605e("com.xiaomi.xmsf");
        hjVar.m1603f("");
        hjVar.m1612c("push_stat");
        return hjVar;
    }
}
