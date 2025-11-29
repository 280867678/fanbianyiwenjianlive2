package com.amap.api.p215b.p216a;

import android.content.Context;
import java.io.File;
import java.lang.reflect.Constructor;

/* compiled from: InstanceFactory.java */
/* renamed from: com.amap.api.b.a.ar */
/* loaded from: classes.dex */
public class C2245ar {
    /* renamed from: a */
    public static <T> T m13579a(Context context, C2366r rVar, String str, Class cls, Class[] clsArr, Object[] objArr) throws C2343i {
        T t = (T) m13576a(m13574b(context, rVar), str, clsArr, objArr);
        if (t != null) {
            return t;
        }
        T t2 = (T) m13575a(cls, clsArr, objArr);
        if (t2 != null) {
            return t2;
        }
        throw new C2343i("获取对象错误");
    }

    /* renamed from: a */
    public static void m13578a(final Context context, final String str) {
        try {
            C2258az.m13510b().m13513a().submit(new Runnable() { // from class: com.amap.api.b.a.ar.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        C2249au.m13562a(new C2236aj(context, C2253aw.m13546c()), context, str);
                    } catch (Throwable th) {
                        C2261ba.m13494a(th, "InstanceFactory", "rollBack");
                    }
                }
            });
        } catch (Throwable th) {
            C2261ba.m13494a(th, "InstanceFactory", "rollBack");
        }
    }

    /* renamed from: a */
    public static boolean m13581a(Context context, C2366r rVar) {
        try {
            if (!new File(C2249au.m13571a(context)).exists()) {
                return false;
            }
            File file = new File(C2249au.m13558b(context, rVar.m13116a(), rVar.m13112b()));
            if (file.exists()) {
                return true;
            }
            C2249au.m13566a(context, file, rVar);
            return false;
        } catch (Throwable th) {
            C2261ba.m13494a(th, "IFactory", "isdowned");
            return false;
        }
    }

    /* renamed from: a */
    public static Class m13580a(Context context, C2366r rVar, String str) {
        AbstractC2247as b = m13574b(context, rVar);
        try {
            if (m13577a(b)) {
                return b.loadClass(str);
            }
            return null;
        } catch (Throwable th) {
            C2261ba.m13494a(th, "InstanceFactory", "loadpn");
            return null;
        }
    }

    /* renamed from: b */
    private static AbstractC2247as m13574b(Context context, C2366r rVar) {
        if (context == null) {
            return null;
        }
        try {
            if (m13581a(context, rVar)) {
                return C2258az.m13510b().m13512a(context, rVar);
            }
            return null;
        } catch (Throwable th) {
            C2261ba.m13494a(th, "IFactory", "gIns1");
            return null;
        }
    }

    /* renamed from: a */
    private static boolean m13577a(AbstractC2247as asVar) {
        return asVar != null && asVar.m13573a() && asVar.f11040d;
    }

    /* renamed from: a */
    private static <T> T m13576a(AbstractC2247as asVar, String str, Class[] clsArr, Object[] objArr) {
        Class<?> loadClass;
        try {
            if (!m13577a(asVar) || (loadClass = asVar.loadClass(str)) == null) {
                return null;
            }
            Constructor<?> declaredConstructor = loadClass.getDeclaredConstructor(clsArr);
            declaredConstructor.setAccessible(true);
            return (T) declaredConstructor.newInstance(objArr);
        } catch (Throwable th) {
            C2261ba.m13494a(th, "IFactory", "getWrap");
            return null;
        }
    }

    /* renamed from: a */
    private static <T> T m13575a(Class cls, Class[] clsArr, Object[] objArr) {
        if (cls == null) {
            return null;
        }
        try {
            Constructor<T> declaredConstructor = cls.getDeclaredConstructor(clsArr);
            declaredConstructor.setAccessible(true);
            return declaredConstructor.newInstance(objArr);
        } catch (Throwable th) {
            C2261ba.m13494a(th, "IFactory", "gIns2()");
            return null;
        }
    }
}
