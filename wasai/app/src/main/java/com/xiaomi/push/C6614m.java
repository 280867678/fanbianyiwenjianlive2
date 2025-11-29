package com.xiaomi.push;

import android.content.Context;

/* renamed from: com.xiaomi.push.m */
/* loaded from: classes2.dex */
public class C6614m {
    /* renamed from: a */
    public static boolean m924a(Context context, String str) {
        return context.getPackageManager().checkPermission(str, context.getPackageName()) == 0;
    }
}
