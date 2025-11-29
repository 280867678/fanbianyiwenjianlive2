package com.xiaomi.push;

import android.content.Context;

/* renamed from: com.xiaomi.push.iu */
/* loaded from: classes3.dex */
public class C17064iu {
    /* renamed from: a */
    public static boolean m19697a(Context context, String str) {
        return context.getPackageManager().checkPermission(str, context.getPackageName()) == 0;
    }
}
