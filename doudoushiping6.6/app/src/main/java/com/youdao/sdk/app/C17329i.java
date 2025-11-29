package com.youdao.sdk.app;

import android.content.Context;
import android.text.TextUtils;

/* renamed from: com.youdao.sdk.app.i */
/* loaded from: classes5.dex */
public class C17329i {

    /* renamed from: a */
    public static String f55093a;

    /* renamed from: b */
    private static C17329i f55094b;

    /* renamed from: c */
    private static boolean f55095c;

    /* renamed from: d */
    private static Context f55096d;

    /* renamed from: a */
    public static boolean m18727a() {
        return f55095c;
    }

    static {
        System.loadLibrary("dict-parser");
    }

    private C17329i(Context context, String str) {
        f55096d = context.getApplicationContext();
        f55093a = str;
        if (!C17324e.f55079d.equals(C17324e.f55076a)) {
            m18722e();
        }
    }

    /* renamed from: e */
    private void m18722e() {
        C17325f.m18751a(f55096d);
        C17325f.m18752a();
        C17319a.m18778a(f55096d);
    }

    /* renamed from: b */
    public static boolean m18725b() {
        return (f55094b == null || f55096d == null || TextUtils.isEmpty(f55093a)) ? false : true;
    }

    /* renamed from: a */
    public static void m18726a(Context context, String str) {
        if (f55094b == null || f55096d == null || TextUtils.isEmpty(str)) {
            f55094b = new C17329i(context, str);
        }
    }

    /* renamed from: c */
    public String m18724c() {
        return f55093a;
    }

    /* renamed from: d */
    public static Context m18723d() {
        return f55096d;
    }
}
