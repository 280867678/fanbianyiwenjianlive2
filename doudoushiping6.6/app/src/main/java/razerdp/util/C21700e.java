package razerdp.util;

import java.lang.reflect.Field;

/* renamed from: razerdp.util.e */
/* loaded from: classes.dex */
public class C21700e {

    /* renamed from: a */
    private static Object f67381a;

    static {
        m455b();
    }

    private C21700e() {
    }

    /* renamed from: b */
    private static void m455b() {
        try {
            Field declaredField = Class.forName("sun.misc.Unsafe").getDeclaredField("theUnsafe");
            declaredField.setAccessible(true);
            f67381a = declaredField.get(null);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: c */
    private static void m451c() throws NullPointerException {
        if (f67381a == null) {
            throw new NullPointerException("unsafe对象为空");
        }
    }

    /* renamed from: a */
    public static long m456a(Field field) throws Exception {
        m451c();
        return ((Long) f67381a.getClass().getMethod("objectFieldOffset", Field.class).invoke(f67381a, field)).longValue();
    }

    /* renamed from: a */
    public static Object m458a(Object obj, long j) throws Exception {
        m451c();
        return f67381a.getClass().getMethod("getObject", Object.class, Long.TYPE).invoke(f67381a, obj, Long.valueOf(j));
    }

    /* renamed from: a */
    public static void m457a(Object obj, long j, Object obj2) throws Exception {
        m451c();
        f67381a.getClass().getMethod("putObject", Object.class, Long.TYPE, Object.class).invoke(f67381a, obj, Long.valueOf(j), obj2);
    }

    /* renamed from: a */
    public static int m460a(Class<?> cls) throws Exception {
        m451c();
        return ((Integer) f67381a.getClass().getMethod("arrayBaseOffset", Class.class).invoke(f67381a, cls)).intValue();
    }

    /* renamed from: a */
    public static int m462a() throws Exception {
        m451c();
        return ((Integer) f67381a.getClass().getMethod("addressSize", new Class[0]).invoke(f67381a, new Object[0])).intValue();
    }

    /* renamed from: a */
    public static int m461a(long j) throws Exception {
        m451c();
        return ((Integer) f67381a.getClass().getMethod("getInt", Long.TYPE).invoke(f67381a, Long.valueOf(j))).intValue();
    }

    /* renamed from: b */
    public static int m453b(Object obj, long j) throws Exception {
        m451c();
        return ((Integer) f67381a.getClass().getMethod("getInt", Object.class, Long.TYPE).invoke(f67381a, obj, Long.valueOf(j))).intValue();
    }

    /* renamed from: b */
    public static int m454b(long j) throws Exception {
        m451c();
        return ((Integer) f67381a.getClass().getMethod("getLong", Long.TYPE).invoke(f67381a, Long.valueOf(j))).intValue();
    }

    /* renamed from: c */
    public static int m450c(Object obj, long j) throws Exception {
        m451c();
        return ((Integer) f67381a.getClass().getMethod("getLong", Object.class, Long.TYPE).invoke(f67381a, obj, Long.valueOf(j))).intValue();
    }

    /* renamed from: a */
    public static long m459a(Object obj) throws Exception {
        int i;
        m451c();
        Object[] objArr = {obj};
        long a = m460a((Class<?>) Object[].class);
        int a2 = m462a();
        if (a2 == 4) {
            i = m453b(objArr, a);
        } else if (a2 == 8) {
            i = m450c(objArr, a);
        } else {
            throw new Error("unsupported address size: " + a2);
        }
        return i;
    }

    /* renamed from: d */
    public static Object m449d(Object obj, long j) throws Exception {
        m451c();
        return f67381a.getClass().getMethod("getObjectVolatile", Object.class, Long.TYPE).invoke(f67381a, obj, Long.valueOf(j));
    }

    /* renamed from: b */
    public static void m452b(Object obj, long j, Object obj2) throws Exception {
        m451c();
        f67381a.getClass().getMethod("putObjectVolatile", Object.class, Long.TYPE, Object.class).invoke(f67381a, obj, Long.valueOf(j), obj2);
    }
}
