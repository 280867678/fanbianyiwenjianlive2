package com.umeng.analytics;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.common.C6641b;

/* renamed from: com.umeng.analytics.c */
/* loaded from: classes.dex */
public class C6449c {

    /* renamed from: a */
    private static String[] f26058a = new String[2];

    /* renamed from: a */
    public static void m4030a(Context context, String str, String str2) {
        String[] strArr = f26058a;
        strArr[0] = str;
        strArr[1] = str2;
        if (context != null) {
            C6641b.m3410a(context).m3405a(str, str2);
        }
    }

    /* renamed from: a */
    public static String[] m4031a(Context context) {
        String[] m3412a;
        if (TextUtils.isEmpty(f26058a[0]) || TextUtils.isEmpty(f26058a[1])) {
            if (context == null || (m3412a = C6641b.m3410a(context).m3412a()) == null) {
                return null;
            }
            String[] strArr = f26058a;
            strArr[0] = m3412a[0];
            strArr[1] = m3412a[1];
            return strArr;
        }
        return f26058a;
    }

    /* renamed from: b */
    public static void m4029b(Context context) {
        String[] strArr = f26058a;
        strArr[0] = null;
        strArr[1] = null;
        if (context != null) {
            C6641b.m3410a(context).m3404b();
        }
    }
}
