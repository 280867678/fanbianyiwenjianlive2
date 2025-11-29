package com.p232b;

import android.content.Context;
import android.text.TextUtils;
import java.io.File;
import java.lang.reflect.Constructor;

/* compiled from: InstanceFactory.java */
/* renamed from: com.b.x */
/* loaded from: classes.dex */
public final class C2684x {
    /* renamed from: a */
    public static Class m11593a(Context context, C2651dn dnVar, String str) {
        AbstractC2686y c = m11584c(context, dnVar);
        try {
            if (m11589a(c)) {
                return c.loadClass(str);
            }
            return null;
        } catch (Throwable th) {
            C2660h.m11693a(th, "InstanceFactory", "loadpn");
            return null;
        }
    }

    /* renamed from: a */
    public static <T> T m11592a(Context context, C2651dn dnVar, String str, Class cls, Class[] clsArr, Object[] objArr) throws C2626dc {
        T t = (T) m11588a(m11584c(context, dnVar), str, clsArr, objArr);
        if (t != null) {
            return t;
        }
        T t2 = (T) m11587a(cls, clsArr, objArr);
        if (t2 != null) {
            return t2;
        }
        throw new C2626dc("获取对象错误");
    }

    /* renamed from: a */
    private static <T> T m11588a(AbstractC2686y yVar, String str, Class[] clsArr, Object[] objArr) {
        Class<?> loadClass;
        try {
            if (!m11589a(yVar) || (loadClass = yVar.loadClass(str)) == null) {
                return null;
            }
            Constructor<?> declaredConstructor = loadClass.getDeclaredConstructor(clsArr);
            declaredConstructor.setAccessible(true);
            return (T) declaredConstructor.newInstance(objArr);
        } catch (Throwable th) {
            C2660h.m11693a(th, "IFactory", "getWrap");
            return null;
        }
    }

    /* renamed from: a */
    private static <T> T m11587a(Class cls, Class[] clsArr, Object[] objArr) {
        if (cls == null) {
            return null;
        }
        try {
            Constructor<T> declaredConstructor = cls.getDeclaredConstructor(clsArr);
            declaredConstructor.setAccessible(true);
            return declaredConstructor.newInstance(objArr);
        } catch (Throwable th) {
            C2660h.m11693a(th, "IFactory", "gIns2()");
            return null;
        }
    }

    /* renamed from: a */
    public static String m11594a(Context context, C2651dn dnVar) {
        try {
            if (!new File(C2510aa.m12593a(context)).exists()) {
                return null;
            }
            File file = new File(C2510aa.m12581b(context, dnVar.m11754a(), dnVar.m11750b()));
            if (file.exists()) {
                return file.getAbsolutePath();
            }
            C2510aa.m12588a(context, file, dnVar);
            return null;
        } catch (Throwable th) {
            C2660h.m11693a(th, "IFactory", "isdowned");
            return null;
        }
    }

    /* renamed from: a */
    public static void m11590a(final Context context, final String str) {
        try {
            C2519ag.m12542b().m12545a().submit(new Runnable() { // from class: com.b.x.1
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        C2510aa.m12585a(new C2674p(context, C2514ad.m12570b()), context, str);
                    } catch (Throwable th) {
                        C2660h.m11693a(th, "InstanceFactory", "rollBack");
                    }
                }
            });
        } catch (Throwable th) {
            C2660h.m11693a(th, "InstanceFactory", "rollBack");
        }
    }

    /* renamed from: a */
    public static boolean m11591a(Context context, C2683w wVar, C2651dn dnVar) {
        boolean z = wVar != null && wVar.m11596c();
        try {
            if (!C2522ah.m12536a(dnVar, wVar) || !C2522ah.m12533a(wVar) || !C2522ah.m12537a(context, z) || C2522ah.m12538a(context, wVar, dnVar)) {
                return false;
            }
            C2510aa.m12582b(context, dnVar.m11754a());
            return true;
        } catch (Throwable th) {
            C2660h.m11693a(th, "dDownLoad", "isNeedDownload()");
            return false;
        }
    }

    /* renamed from: a */
    private static boolean m11589a(AbstractC2686y yVar) {
        return yVar != null && yVar.m11583a() && yVar.f13357d;
    }

    /* renamed from: b */
    public static void m11585b(Context context, C2683w wVar, C2651dn dnVar) {
        if (wVar != null) {
            try {
                if (!TextUtils.isEmpty(wVar.m11599a()) && !TextUtils.isEmpty(wVar.m11597b()) && !TextUtils.isEmpty(wVar.f13344c)) {
                    new C2681v(context, wVar, dnVar).m11610a();
                }
            } catch (Throwable th) {
                C2660h.m11693a(th, "IFactory", "dDownload()");
            }
        }
    }

    /* renamed from: b */
    public static boolean m11586b(Context context, C2651dn dnVar) {
        try {
            if (!new File(C2510aa.m12593a(context)).exists()) {
                return false;
            }
            File file = new File(C2510aa.m12581b(context, dnVar.m11754a(), dnVar.m11750b()));
            if (file.exists()) {
                return true;
            }
            C2510aa.m12588a(context, file, dnVar);
            return false;
        } catch (Throwable th) {
            C2660h.m11693a(th, "IFactory", "isdowned");
            return false;
        }
    }

    /* renamed from: c */
    private static AbstractC2686y m11584c(Context context, C2651dn dnVar) {
        if (context == null) {
            return null;
        }
        try {
            if (m11586b(context, dnVar)) {
                return C2519ag.m12542b().m12544a(context, dnVar);
            }
            return null;
        } catch (Throwable th) {
            C2660h.m11693a(th, "IFactory", "gIns1");
            return null;
        }
    }
}
