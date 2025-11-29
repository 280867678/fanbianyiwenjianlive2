package com.taobao.sophix.p379e;

import android.os.Build;
import android.text.TextUtils;
import com.taobao.sophix.p370b.C6387b;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.taobao.sophix.e.k */
/* loaded from: classes.dex */
public class C6414k {

    /* renamed from: a */
    private static boolean f25734a = false;

    /* renamed from: b */
    private static List<C6415a> f25735b = new ArrayList();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.taobao.sophix.e.k$a */
    /* loaded from: classes.dex */
    public static class C6415a {

        /* renamed from: a */
        String f25736a;

        /* renamed from: b */
        int f25737b;

        C6415a(String str, int i) {
            this.f25736a = str;
            this.f25737b = i;
        }
    }

    /* renamed from: a */
    public static void m4588a(String str, int i) {
        C6407e.m4615b("SupportUtils", "addModelToBlackList", "modelName", str, "sdkVersion", Integer.valueOf(i));
        f25735b.add(new C6415a(str, i));
    }

    /* renamed from: a */
    public static boolean m4589a() {
        return f25734a || !m4587b();
    }

    /* renamed from: b */
    private static boolean m4587b() {
        String str = Build.MODEL;
        int i = Build.VERSION.SDK_INT;
        if (i < 14) {
            C6407e.m4612e("SupportUtils", "isInBlackList", "don't support sdk " + i);
            return true;
        }
        for (C6415a c6415a : f25735b) {
            int i2 = c6415a.f25737b;
            if (i == i2 || i2 == 0) {
                if (str.equals(c6415a.f25736a)) {
                    return true;
                }
            }
        }
        try {
            Method m4607a = C6411h.m4607a(Class.forName("android.os.SystemProperties"), "get", String.class);
            String str2 = (String) m4607a.invoke(null, "ro.yunos.version");
            if (!TextUtils.isEmpty(str2)) {
                C6407e.m4614c("SupportUtils", "isInBlackList", "yun os version", str2);
                if (Build.VERSION.SDK_INT < 21) {
                    C6407e.m4612e("SupportUtils", "isInBlackList", "don't support this yun os device");
                    return true;
                }
            }
            if (Build.VERSION.SDK_INT == 23 && !C6387b.f25675f) {
                String str3 = (String) m4607a.invoke(null, "dalvik.vm.usejit");
                if (!TextUtils.isEmpty(str3) && str3.equals("true")) {
                    C6407e.m4612e("SupportUtils", "isInBlackList", "don't support art device with jit enabled of low version");
                    return true;
                }
            }
        } catch (Exception e) {
            C6407e.m4616b("SupportUtils", "isInBlackList", e, new Object[0]);
        }
        return false;
    }
}
