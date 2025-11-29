package com.amap.api.p213a.p214a;

import android.content.Context;
import java.io.File;
import java.lang.reflect.Constructor;

/* renamed from: com.amap.api.a.a.hn */
/* loaded from: classes.dex */
public class InstanceFactory {
    /* renamed from: a */
    public static <T> T m14702a(Context context, SDKInfo glVar, String str, Class cls, Class[] clsArr, Object[] objArr) throws AMapCoreException {
        T t = (T) m14699a(m14697b(context, glVar), str, clsArr, objArr);
        if (t != null) {
            return t;
        }
        T t2 = (T) m14698a(cls, clsArr, objArr);
        if (t2 != null) {
            return t2;
        }
        throw new AMapCoreException("获取对象错误");
    }

    /* renamed from: a */
    public static void m14701a(final Context context, final String str) {
        try {
            LoaderFactory.m14633b().m14636a().submit(new Runnable() { // from class: com.amap.api.a.a.hn.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        DexFileManager.m14685a(new DBOperation(context, DynamicFileDBCreator.m14673a()), context, str);
                    } catch (Throwable th) {
                        C2127hw.m14617a(th, "InstanceFactory", "rollBack");
                    }
                }
            });
        } catch (Throwable th) {
            C2127hw.m14617a(th, "InstanceFactory", "rollBack");
        }
    }

    /* renamed from: a */
    public static boolean m14704a(Context context, SDKInfo glVar) {
        try {
            if (!new File(DexFileManager.m14694a(context)).exists()) {
                return false;
            }
            File file = new File(DexFileManager.m14681b(context, glVar.m14913a(), glVar.m14909b()));
            if (file.exists()) {
                return true;
            }
            DexFileManager.m14689a(context, file, glVar);
            return false;
        } catch (Throwable th) {
            C2127hw.m14617a(th, "IFactory", "isdowned");
            return false;
        }
    }

    /* renamed from: a */
    public static Class m14703a(Context context, SDKInfo glVar, String str) {
        BaseLoader b = m14697b(context, glVar);
        try {
            if (m14700a(b)) {
                return b.loadClass(str);
            }
            return null;
        } catch (Throwable th) {
            C2127hw.m14617a(th, "InstanceFactory", "loadpn");
            return null;
        }
    }

    /* renamed from: b */
    private static BaseLoader m14697b(Context context, SDKInfo glVar) {
        if (context == null) {
            return null;
        }
        try {
            if (m14704a(context, glVar)) {
                return LoaderFactory.m14633b().m14635a(context, glVar);
            }
            return null;
        } catch (Throwable th) {
            C2127hw.m14617a(th, "IFactory", "gIns1");
            return null;
        }
    }

    /* renamed from: a */
    private static boolean m14700a(BaseLoader hoVar) {
        return hoVar != null && hoVar.m14696a() && hoVar.f10084d;
    }

    /* renamed from: a */
    private static <T> T m14699a(BaseLoader hoVar, String str, Class[] clsArr, Object[] objArr) {
        Class<?> loadClass;
        try {
            if (!m14700a(hoVar) || (loadClass = hoVar.loadClass(str)) == null) {
                return null;
            }
            Constructor<?> declaredConstructor = loadClass.getDeclaredConstructor(clsArr);
            declaredConstructor.setAccessible(true);
            return (T) declaredConstructor.newInstance(objArr);
        } catch (Throwable th) {
            C2127hw.m14617a(th, "IFactory", "getWrap");
            return null;
        }
    }

    /* renamed from: a */
    private static <T> T m14698a(Class cls, Class[] clsArr, Object[] objArr) {
        if (cls == null) {
            return null;
        }
        try {
            Constructor<T> declaredConstructor = cls.getDeclaredConstructor(clsArr);
            declaredConstructor.setAccessible(true);
            return declaredConstructor.newInstance(objArr);
        } catch (Throwable th) {
            C2127hw.m14617a(th, "IFactory", "gIns2()");
            return null;
        }
    }
}
