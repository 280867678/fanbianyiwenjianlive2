package com.xiaomi.push.service;

import android.text.TextUtils;
import com.xiaomi.push.C6347bm;

/* renamed from: com.xiaomi.push.service.at */
/* loaded from: classes2.dex */
public class C6669at {

    /* renamed from: a */
    private static long f25883a = 0;

    /* renamed from: a */
    private static String f25884a = "";

    /* renamed from: a */
    public static String m663a() {
        if (TextUtils.isEmpty(f25884a)) {
            f25884a = C6347bm.m2522a(4);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(f25884a);
        long j = f25883a;
        f25883a = 1 + j;
        sb.append(j);
        return sb.toString();
    }
}
