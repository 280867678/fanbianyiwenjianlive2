package cn.jiguang.p116f;

/* renamed from: cn.jiguang.f.f */
/* loaded from: classes.dex */
public class C1188f {
    /* renamed from: a */
    public static Object m19428a(Class<?> cls, String str, Object[] objArr, Class[] clsArr) {
        m19427a(cls);
        m19425a(clsArr, objArr);
        return cls.getMethod(str, clsArr).invoke(cls, objArr);
    }

    /* renamed from: a */
    public static Object m19426a(Object obj, String str, Object[] objArr, Class[] clsArr) {
        m19427a(obj);
        m19425a(clsArr, objArr);
        return obj.getClass().getMethod(str, clsArr).invoke(obj, objArr);
    }

    /* renamed from: a */
    private static void m19427a(Object obj) {
        if (obj == null) {
            throw new Exception("owner can not be null");
        }
    }

    /* renamed from: a */
    private static void m19425a(Class<?>[] clsArr, Object[] objArr) {
        int i = 0;
        int length = objArr != null ? objArr.length : 0;
        if (clsArr != null) {
            i = clsArr.length;
        }
        if (length != i) {
            throw new Exception("argClasses' size is not equal to args' size");
        }
    }
}
