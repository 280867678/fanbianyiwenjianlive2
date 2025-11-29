package cn.jiguang.p095ba;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.p093az.C1001b;
import java.lang.reflect.Field;
import java.util.Map;

/* renamed from: cn.jiguang.ba.f */
/* loaded from: classes.dex */
public class C1021f {

    /* renamed from: a */
    private static Boolean f5544a;

    /* renamed from: b */
    private static Boolean f5545b;

    /* renamed from: c */
    private static String f5546c;

    /* renamed from: a */
    public static long m20448a(Context context) {
        Object a = m20447a(context, null, 20, null, null, new Object[0]);
        if (a instanceof Long) {
            return ((Long) a).longValue();
        }
        return 0L;
    }

    /* renamed from: a */
    public static Object m20447a(Context context, String str, int i, String str2, Bundle bundle, Object... objArr) {
        try {
            return Class.forName("cn.jiguang.api.JCoreManager").getDeclaredMethod("onEvent", Context.class, String.class, Integer.TYPE, String.class, Bundle.class, Object[].class).invoke(null, context, str, Integer.valueOf(i), str2, bundle, objArr);
        } catch (Throwable th) {
            C1001b.m20547b("JCoreBridge", "error occured when invokeOnEvent." + th.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    public static Map<Integer, Bundle> m20449a() {
        try {
            Class<?> cls = Class.forName("cn.jiguang.internal.ActionManager");
            Object invoke = cls.getDeclaredMethod("loadPInfo", new Class[0]).invoke(cls.getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]), new Object[0]);
            if (invoke instanceof Map) {
                return (Map) invoke;
            }
        } catch (Throwable th) {
            C1001b.m20547b("JCoreBridge", "error occured when getUid." + th.getMessage());
        }
        return null;
    }

    /* renamed from: b */
    public static int m20446b() {
        try {
            Field declaredField = Class.forName("cn.jiguang.internal.JConstants").getDeclaredField("SDK_VERSION_INT");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(null);
            if (obj instanceof Integer) {
                return ((Integer) obj).intValue();
            }
            return 0;
        } catch (Throwable th) {
            C1001b.m20547b("JCoreBridge", "error occured when getJCoreSDKVersion." + th.getMessage());
            return 0;
        }
    }

    /* renamed from: b */
    public static String m20445b(Context context) {
        Object a = m20447a(context, null, 6, null, null, new Object[0]);
        if (a instanceof String) {
            return (String) a;
        }
        return null;
    }

    /* renamed from: c */
    public static boolean m20444c() {
        try {
            if (f5544a != null) {
                return f5544a.booleanValue();
            }
            Field field = Class.forName("cn.jiguang.internal.JConstants").getField("INTERNAL_USE");
            field.setAccessible(true);
            Object obj = field.get(null);
            if (obj instanceof Boolean) {
                f5544a = Boolean.valueOf(((Boolean) obj).booleanValue());
            }
            return f5544a.booleanValue();
        } catch (Throwable th) {
            C1001b.m20547b("JCoreBridge", "error occured when isInternalUse." + th.getMessage());
            return false;
        }
    }

    /* renamed from: d */
    public static boolean m20443d() {
        try {
            if (f5545b != null && f5545b.booleanValue()) {
                return f5545b.booleanValue();
            }
            Field field = Class.forName("cn.jiguang.internal.JConstants").getField("DEBUG_MODE");
            field.setAccessible(true);
            Object obj = field.get(null);
            if (obj instanceof Boolean) {
                f5545b = Boolean.valueOf(((Boolean) obj).booleanValue());
            }
            return f5545b.booleanValue();
        } catch (Throwable th) {
            C1001b.m20547b("JCoreBridge", "error occured when isDebugModel." + th.getMessage());
            return false;
        }
    }

    /* renamed from: e */
    public static String m20442e() {
        try {
            if (!TextUtils.isEmpty(f5546c)) {
                return f5546c;
            }
            Field declaredField = Class.forName("cn.jiguang.internal.JConstants").getDeclaredField("TUU");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(null);
            if (obj instanceof String) {
                f5546c = (String) obj;
            }
            return f5546c;
        } catch (Throwable th) {
            C1001b.m20547b("JCoreBridge", "error occured when isDebugModel." + th.getMessage());
            return "";
        }
    }
}
