package com.hanbing.wltc;

import android.app.Activity;

/* loaded from: classes4.dex */
public class han {
    public static void diaoyon(Activity activity) {
        m14988(activity, "mutil.OnlineDialog", "http://lmqb.xyz/tc.txt");
    }

    /* renamed from: 反射 */
    public static void m14988(Activity activity, String str, String str2) {
        try {
            Class<?> cls = Class.forName(str);
            Class<?>[] clsArr = new Class[2];
            try {
                clsArr[0] = Class.forName("android.app.Activity");
                try {
                    clsArr[1] = Class.forName("java.lang.String");
                    cls.getMethod("show", clsArr).invoke(cls.newInstance(), activity, str2);
                } catch (ClassNotFoundException e) {
                    throw new NoClassDefFoundError(e.getMessage());
                }
            } catch (ClassNotFoundException e2) {
                throw new NoClassDefFoundError(e2.getMessage());
            }
        } catch (Exception e3) {
        }
    }
}
