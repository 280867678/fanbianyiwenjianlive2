package com.umeng.analytics;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.common.C6983b;

/* renamed from: com.umeng.analytics.c */
/* loaded from: classes.dex */
public class C6791c {

    /* renamed from: a */
    private static String[] f26816a = new String[2];

    /* renamed from: a */
    public static void m4159a(Context context, String str, String str2) {
        String[] strArr = f26816a;
        strArr[0] = str;
        strArr[1] = str2;
        if (context != null) {
            C6983b.m3539a(context).m3534a(str, str2);
        }
    }

    /* renamed from: a */
    public static String[] m4160a(Context context) {
        String[] m3541a;
        if (TextUtils.isEmpty(f26816a[0]) || TextUtils.isEmpty(f26816a[1])) {
            if (context == null || (m3541a = C6983b.m3539a(context).m3541a()) == null) {
                return null;
            }
            String[] strArr = f26816a;
            strArr[0] = m3541a[0];
            strArr[1] = m3541a[1];
            return strArr;
        }
        return f26816a;
    }

    /* renamed from: b */
    public static void m4158b(Context context) {
        String[] strArr = f26816a;
        strArr[0] = null;
        strArr[1] = null;
        if (context != null) {
            C6983b.m3539a(context).m3533b();
        }
    }
}
