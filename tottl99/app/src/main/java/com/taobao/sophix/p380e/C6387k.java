package com.taobao.sophix.p380e;

import android.os.Build;
import android.text.TextUtils;
import com.taobao.sophix.p371b.C6360b;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.taobao.sophix.e.k */
/* loaded from: classes.dex */
public class C6387k {

    /* renamed from: a */
    private static boolean f23577a = false;

    /* renamed from: b */
    private static List<C6388a> f23578b = new ArrayList();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.taobao.sophix.e.k$a */
    /* loaded from: classes.dex */
    public static class C6388a {

        /* renamed from: a */
        String f23579a;

        /* renamed from: b */
        int f23580b;

        C6388a(String str, int i) {
            this.f23579a = str;
            this.f23580b = i;
        }
    }

    /* renamed from: a */
    public static void m27515a(String str, int i) {
        C6380e.m27488b("SupportUtils", "addModelToBlackList", "modelName", str, "sdkVersion", Integer.valueOf(i));
        f23578b.add(new C6388a(str, i));
    }

    /* renamed from: a */
    public static boolean m27516a() {
        return f23577a || !m27517b();
    }

    /* renamed from: b */
    private static boolean m27517b() {
        String str = Build.MODEL;
        int i = Build.VERSION.SDK_INT;
        if (i < 14) {
            C6380e.m27492e("SupportUtils", "isInBlackList", "don't support sdk " + i);
            return true;
        }
        for (C6388a c6388a : f23578b) {
            int i2 = c6388a.f23580b;
            if (i == i2 || i2 == 0) {
                if (str.equals(c6388a.f23579a)) {
                    return true;
                }
            }
        }
        try {
            Method m27499a = C6384h.m27499a(Class.forName("android.os.SystemProperties"), "get", String.class);
            String str2 = (String) m27499a.invoke(null, "ro.yunos.version");
            if (!TextUtils.isEmpty(str2)) {
                C6380e.m27490c("SupportUtils", "isInBlackList", "yun os version", str2);
                if (Build.VERSION.SDK_INT < 21) {
                    C6380e.m27492e("SupportUtils", "isInBlackList", "don't support this yun os device");
                    return true;
                }
            }
            if (Build.VERSION.SDK_INT == 23 && !C6360b.f23518f) {
                String str3 = (String) m27499a.invoke(null, "dalvik.vm.usejit");
                if (!TextUtils.isEmpty(str3) && str3.equals("true")) {
                    C6380e.m27492e("SupportUtils", "isInBlackList", "don't support art device with jit enabled of low version");
                    return true;
                }
            }
        } catch (Exception e) {
            C6380e.m27487b("SupportUtils", "isInBlackList", e, new Object[0]);
        }
        return false;
    }
}
