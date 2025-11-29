package com.xiaomi.push.service;

import android.text.TextUtils;
import com.xiaomi.push.C16800as;

/* renamed from: com.xiaomi.push.service.v */
/* loaded from: classes3.dex */
public class C17223v {

    /* renamed from: a */
    private static long f54815a = 0;

    /* renamed from: b */
    private static String f54816b = "";

    /* renamed from: a */
    public static String m19084a() {
        if (TextUtils.isEmpty(f54816b)) {
            f54816b = C16800as.m21355a(4);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(f54816b);
        long j = f54815a;
        f54815a = 1 + j;
        sb.append(j);
        return sb.toString();
    }
}
