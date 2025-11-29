package com.huawei.hms.p331i;

import android.content.Context;

/* renamed from: com.huawei.hms.i.j */
/* loaded from: classes.dex */
public abstract class ResourceLoaderUtil {

    /* renamed from: a */
    private static Context f16040a;

    /* renamed from: b */
    private static String f16041b;

    /* renamed from: a */
    public static Context m8242a() {
        return f16040a;
    }

    /* renamed from: a */
    public static void m8241a(Context context) {
        f16040a = context;
        f16041b = context.getPackageName();
    }

    /* renamed from: a */
    public static int m8240a(String str) {
        return f16040a.getResources().getIdentifier(str, "layout", f16041b);
    }

    /* renamed from: b */
    public static int m8238b(String str) {
        return f16040a.getResources().getIdentifier(str, "id", f16041b);
    }

    /* renamed from: c */
    public static int m8237c(String str) {
        return f16040a.getResources().getIdentifier(str, "string", f16041b);
    }

    /* renamed from: d */
    public static String m8236d(String str) {
        return f16040a.getResources().getString(m8237c(str));
    }

    /* renamed from: a */
    public static String m8239a(String str, Object... objArr) {
        return f16040a.getResources().getString(m8237c(str), objArr);
    }
}
