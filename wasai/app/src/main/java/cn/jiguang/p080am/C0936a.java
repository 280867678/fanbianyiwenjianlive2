package cn.jiguang.p080am;

import android.content.Context;
import android.os.Build;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p125o.C1232d;
import java.lang.reflect.Method;
import org.json.JSONObject;

/* renamed from: cn.jiguang.am.a */
/* loaded from: classes.dex */
public class C0936a {
    /* renamed from: a */
    private static Class<?> m20804a(Context context, String str) {
        if (str == null || str.trim().length() == 0) {
            throw new ClassNotFoundException("class is empty");
        }
        boolean z = context != null;
        if (z && Build.VERSION.SDK_INT >= 29) {
            try {
                return context.getClassLoader().loadClass(str);
            } catch (ClassNotFoundException e) {
                C0972a.m20675e("IdProvider", "loadClass error, " + e.getMessage());
            }
        }
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e2) {
            C0972a.m20675e("IdProvider", String.format("loadClass fail hasContext= %s, errMsg = %s", Boolean.valueOf(z), e2.getLocalizedMessage()));
            throw new ClassNotFoundException("loadClass fail ", e2);
        }
    }

    /* renamed from: a */
    public static String m20805a(Context context) {
        try {
            Class<?> a = m20804a(context, C1232d.m19086h("KIHhQylffktk79IAY9r8iabG5YlYSM/WswW6fWtc2r2WbTdKR65l5atPPp2u96wd"));
            Object newInstance = a.newInstance();
            Method method = a.getMethod(C1232d.m19086h("Oi3ZFT8+schQHSyFZbsdUg=="), Context.class);
            Method method2 = a.getMethod(C1232d.m19086h("fIdCW1auJ/CZh7w78TbJVQ=="), Context.class);
            Object invoke = a.getMethod(C1232d.m19086h("cBEuCuv+AtdlTcgTe9OgSQ=="), Context.class).invoke(newInstance, context);
            Object invoke2 = method2.invoke(newInstance, context);
            Object invoke3 = method.invoke(newInstance, context);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("joad", invoke3);
            jSONObject.put("jvad", invoke2);
            jSONObject.put("jaad", invoke);
            return jSONObject.toString();
        } catch (Throwable th) {
            C0972a.m20674f("IdProvider", "getIds failed:" + th.getMessage());
            return "";
        }
    }
}
