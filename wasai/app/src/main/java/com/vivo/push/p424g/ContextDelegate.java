package com.vivo.push.p424g;

import android.content.Context;
import java.lang.reflect.Method;

/* renamed from: com.vivo.push.g.c */
/* loaded from: classes2.dex */
public class ContextDelegate {

    /* renamed from: a */
    private static Method f19212a = null;

    /* renamed from: b */
    private static Method f19213b = null;

    /* renamed from: c */
    private static Boolean f19214c = null;

    /* renamed from: d */
    private static boolean f19215d = false;

    /* renamed from: e */
    private static Context f19216e;

    /* renamed from: a */
    public static Context m5205a(Context context) {
        if (!m5206a() || context == null) {
            return context;
        }
        Context context2 = f19216e;
        if (context2 != null) {
            return context2;
        }
        m5204b(context);
        return f19216e;
    }

    /* renamed from: b */
    private static void m5204b(Context context) {
        if (!f19215d) {
            f19216e = m5202d(context);
        } else {
            f19216e = m5203c(context);
        }
    }

    /* renamed from: c */
    private static Context m5203c(Context context) {
        try {
            if (f19212a == null) {
                f19212a = Context.class.getMethod("createDeviceProtectedStorageContext", new Class[0]);
            }
            return (Context) f19212a.invoke(context, new Object[0]);
        } catch (Exception e) {
            e.printStackTrace();
            return context;
        }
    }

    /* renamed from: d */
    private static Context m5202d(Context context) {
        try {
            if (f19213b == null) {
                f19213b = Context.class.getMethod("createCredentialProtectedStorageContext", new Class[0]);
            }
            return (Context) f19213b.invoke(context, new Object[0]);
        } catch (Exception e) {
            e.printStackTrace();
            return context;
        }
    }

    /* renamed from: a */
    public static boolean m5206a() {
        if (f19214c == null) {
            try {
                f19214c = Boolean.valueOf("file".equals(Device.m5153a("ro.crypto.type", "unknow")));
                C4598s.m5126b("ContextDelegate", "mIsFbeProject = " + f19214c.toString());
            } catch (Exception e) {
                C4598s.m5133a("ContextDelegate", "mIsFbeProject = " + e.getMessage());
            }
        }
        Boolean bool = f19214c;
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }
}
