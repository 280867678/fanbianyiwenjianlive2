package com.taobao.sophix.p384e;

import android.os.Build;
import android.text.TextUtils;
import com.taobao.sophix.p375b.C6729b;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.taobao.sophix.e.k */
/* loaded from: classes.dex */
public class C6756k {

    /* renamed from: a */
    private static boolean f26492a = false;

    /* renamed from: b */
    private static List<C6757a> f26493b = new ArrayList();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.taobao.sophix.e.k$a */
    /* loaded from: classes.dex */
    public static class C6757a {

        /* renamed from: a */
        String f26494a;

        /* renamed from: b */
        int f26495b;

        C6757a(String str, int i) {
            this.f26494a = str;
            this.f26495b = i;
        }
    }

    /* renamed from: a */
    public static void m4717a(String str, int i) {
        C6749e.m4744b("SupportUtils", "addModelToBlackList", "modelName", str, "sdkVersion", Integer.valueOf(i));
        f26493b.add(new C6757a(str, i));
    }

    /* renamed from: a */
    public static boolean m4718a() {
        return f26492a || !m4716b();
    }

    /* renamed from: b */
    private static boolean m4716b() {
        String str = Build.MODEL;
        int i = Build.VERSION.SDK_INT;
        if (i < 14) {
            C6749e.m4741e("SupportUtils", "isInBlackList", "don't support sdk " + i);
            return true;
        }
        for (C6757a c6757a : f26493b) {
            int i2 = c6757a.f26495b;
            if (i == i2 || i2 == 0) {
                if (str.equals(c6757a.f26494a)) {
                    return true;
                }
            }
        }
        try {
            Method m4736a = C6753h.m4736a(Class.forName("android.os.SystemProperties"), "get", String.class);
            String str2 = (String) m4736a.invoke(null, "ro.yunos.version");
            if (!TextUtils.isEmpty(str2)) {
                C6749e.m4743c("SupportUtils", "isInBlackList", "yun os version", str2);
                if (Build.VERSION.SDK_INT < 21) {
                    C6749e.m4741e("SupportUtils", "isInBlackList", "don't support this yun os device");
                    return true;
                }
            }
            if (Build.VERSION.SDK_INT == 23 && !C6729b.f26433f) {
                String str3 = (String) m4736a.invoke(null, "dalvik.vm.usejit");
                if (!TextUtils.isEmpty(str3) && str3.equals("true")) {
                    C6749e.m4741e("SupportUtils", "isInBlackList", "don't support art device with jit enabled of low version");
                    return true;
                }
            }
        } catch (Exception e) {
            C6749e.m4745b("SupportUtils", "isInBlackList", e, new Object[0]);
        }
        return false;
    }
}
