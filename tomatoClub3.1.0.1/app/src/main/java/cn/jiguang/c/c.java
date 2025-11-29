package cn.jiguang.c;

import android.content.Context;
import android.text.TextUtils;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public final class c {
    private static String a = "";

    public static String a(Context context) {
        return !TextUtils.isEmpty("") ? "" : b(context);
    }

    private static String b(Context context) {
        Method declaredMethod;
        Object invoke;
        String str = null;
        int i = -1;
        if (context != null) {
            try {
                Object systemService = context.getApplicationContext().getSystemService("country_detector");
                if (!(systemService == null || (declaredMethod = systemService.getClass().getDeclaredMethod("detectCountry", new Class[0])) == null || (invoke = declaredMethod.invoke(systemService, new Object[0])) == null)) {
                    str = (String) invoke.getClass().getDeclaredMethod("getCountryIso", new Class[0]).invoke(invoke, new Object[0]);
                    try {
                        i = ((Integer) invoke.getClass().getDeclaredMethod("getSource", new Class[0]).invoke(invoke, new Object[0])).intValue();
                    } catch (Throwable unused) {
                    }
                }
            } catch (Throwable unused2) {
            }
        }
        return (i == 0 || i == 1) ? str : "";
    }
}
