package com.taobao.sophix.p371b.p372a.p373a;

import android.annotation.TargetApi;
import android.app.Application;
import android.os.Build;
import com.taobao.sophix.SophixManager;
import com.taobao.sophix.core.dex.ILibPathLoader;
import com.taobao.sophix.core.dex.SophixNative;
import com.taobao.sophix.p370a.C6338b;
import com.taobao.sophix.p370a.C6343e;
import com.taobao.sophix.p371b.C6360b;
import com.taobao.sophix.p380e.C6377b;
import com.taobao.sophix.p380e.C6380e;
import com.taobao.sophix.p380e.C6384h;
import com.umeng.analytics.pro.C6448am;
import dalvik.system.BaseDexClassLoader;
import dalvik.system.DexFile;
import dalvik.system.PathClassLoader;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.URL;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import java.util.zip.ZipFile;

/* JADX INFO: Access modifiers changed from: package-private */
@TargetApi(14)
/* renamed from: com.taobao.sophix.b.a.a.a */
/* loaded from: classes.dex */
public class C6354a extends PathClassLoader implements ILibPathLoader {

    /* renamed from: a */
    private final boolean f23491a;

    /* renamed from: b */
    private final Method f23492b;

    /* renamed from: c */
    private final Method f23493c;

    /* renamed from: d */
    private final Method f23494d;

    /* renamed from: e */
    private final Method f23495e;

    /* renamed from: f */
    private final Method f23496f;

    /* renamed from: g */
    private final Method f23497g;

    /* renamed from: h */
    private ClassLoader f23498h;

    /* renamed from: i */
    private ClassLoader f23499i;

    /* renamed from: j */
    private List<DexFile> f23500j = new ArrayList();

    /* JADX INFO: Access modifiers changed from: package-private */
    public C6354a(ClassLoader classLoader) {
        super("", classLoader.getParent());
        try {
            synchronized (classLoader) {
                C6384h.m27498a(ClassLoader.class, "parent").set(classLoader, this);
            }
            this.f23498h = classLoader;
            boolean z = true;
            this.f23493c = C6384h.m27499a(ClassLoader.class, "findLibrary", String.class);
            this.f23494d = C6384h.m27499a(ClassLoader.class, "findClass", String.class);
            this.f23492b = C6384h.m27499a(ClassLoader.class, "findResource", String.class);
            this.f23495e = C6384h.m27499a(ClassLoader.class, "findLoadedClass", String.class);
            this.f23497g = C6384h.m27499a(ClassLoader.class, "getPackage", String.class);
            this.f23496f = C6384h.m27499a(ClassLoader.class, "findResources", String.class);
            boolean z2 = Build.BRAND.equals("zaszun#".replace(C6448am.f23973aB, "m").replace(C6448am.f23975aD, C6448am.f23973aB).replace("#", "g")) && Build.VERSION.SDK_INT == 21;
            boolean z3 = Build.VERSION.SDK_INT >= 24;
            if (C6377b.m27466b() || (!z3 && !z2 && !C6360b.f23518f)) {
                z = false;
            }
            this.f23491a = z;
            this.f23499i = z ? this : this.f23498h;
            if (!z) {
                return;
            }
            Object obj = C6384h.m27498a(C6384h.f23575a, "mPackageInfo").get(C6360b.f23514b.getBaseContext());
            C6384h.m27498a(obj.getClass(), "mClassLoader").set(obj, this);
            Thread.currentThread().setContextClassLoader(this);
            if (z3) {
                if (!C6355b.m27365b()) {
                    return;
                }
                m27352b(m27347a(C6360b.f23514b));
            } else if (!z2) {
                return;
            } else {
                m27349a(m27347a(C6360b.f23514b));
            }
            m27348a();
        } catch (IllegalAccessException e) {
            throw new C6338b(86, e);
        } catch (NoSuchFieldException e2) {
            throw new C6338b(85, e2);
        } catch (NoSuchMethodException e3) {
            throw new C6338b(84, e3);
        }
    }

    /* renamed from: a */
    private Object m27347a(Application application) {
        return C6384h.m27498a(Class.class.getClass(), "dexCache").get(application.getClass());
    }

    /* renamed from: a */
    private void m27348a() {
        Field m27498a = C6384h.m27498a(Class.class.getClass(), "classLoader");
        for (Class cls : C6355b.m27356a()) {
            m27498a.set(cls, this);
        }
    }

    /* renamed from: a */
    private void m27349a(Object obj) {
        try {
            Object[] objArr = (Object[]) C6384h.m27498a(obj.getClass(), "resolvedTypes").get(obj);
            List<Class> m27356a = C6355b.m27356a();
            for (int i = 0; i < objArr.length; i++) {
                if (m27350a((Class) objArr[i], m27356a)) {
                    objArr[i] = null;
                }
            }
        } catch (IllegalAccessException e) {
            throw new C6338b(86, e);
        } catch (NoSuchFieldException e2) {
            throw new C6338b(85, e2);
        }
    }

    /* renamed from: a */
    private boolean m27350a(Class cls, List<Class> list) {
        return cls != null && cls.getClassLoader() != null && cls.getClassLoader().equals(getClass().getClassLoader()) && !list.contains(cls) && !m27351a(cls.getName());
    }

    /* renamed from: a */
    private boolean m27351a(String str) {
        return str.startsWith("com.taobao.sophix.") || str.startsWith("com.ali.fixHelper");
    }

    /* renamed from: b */
    private void m27352b(Object obj) {
        if (SophixNative.clearResolvedCache(new File(C6360b.f23516d, "sophix.mkbm").getPath(), obj)) {
            return;
        }
        throw new C6338b(78, "fail to clear cache! abort cold fix");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo23314a(File file) {
        C6380e.m27481a("ColdClassLoader", "addDexFile", file.getName());
        try {
            this.f23500j.add(DexFile.loadDex(file.getPath(), C6355b.m27355a(file.getPath()), 0));
        } catch (IOException e) {
            throw new C6338b(81, e);
        }
    }

    @Override // dalvik.system.BaseDexClassLoader, java.lang.ClassLoader
    public Class<?> findClass(String str) {
        boolean m27351a = m27351a(str);
        if (this.f23491a) {
            try {
                Class<?> cls = (Class) this.f23495e.invoke(this.f23498h, str);
                if (cls != null) {
                    if (m27351a) {
                        return cls;
                    }
                    for (Class cls2 : C6355b.m27356a()) {
                        if (cls2.equals(cls)) {
                            return cls;
                        }
                    }
                }
            } catch (Exception e) {
                if (((C6343e) SophixManager.getInstance()).mo23301a()) {
                    C6380e.m27488b("ColdClassLoader", "findClass fail to find loaded class: " + str, e);
                }
            }
        }
        if (m27351a) {
            try {
                return (Class) this.f23494d.invoke(this.f23498h, str);
            } catch (Exception e2) {
                if (((C6343e) SophixManager.getInstance()).mo23301a()) {
                    C6380e.m27480a("ColdClassLoader", "findClass fail to find kept class: " + str, e2, new Object[0]);
                }
            }
        }
        for (DexFile dexFile : this.f23500j) {
            Class<?> loadClass = dexFile.loadClass(str, this.f23499i);
            if (loadClass != null) {
                return loadClass;
            }
        }
        try {
            Class<?> cls3 = (Class) this.f23494d.invoke(this.f23498h, str);
            if (cls3 != null) {
                return cls3;
            }
        } catch (Exception e3) {
            if (((C6343e) SophixManager.getInstance()).mo23301a()) {
                C6380e.m27480a("ColdClassLoader", "findClass fail to find: " + str, e3, new Object[0]);
            }
        }
        throw new ClassNotFoundException();
    }

    @Override // dalvik.system.BaseDexClassLoader, java.lang.ClassLoader
    public String findLibrary(String str) {
        try {
            return (String) this.f23493c.invoke(this.f23498h, str);
        } catch (Exception e) {
            C6380e.m27487b("ColdClassLoader", "findLibrary", e, new Object[0]);
            return null;
        }
    }

    @Override // dalvik.system.BaseDexClassLoader, java.lang.ClassLoader
    public URL findResource(String str) {
        try {
        } catch (Exception e) {
            C6380e.m27480a("ColdClassLoader", "findResource", e, new Object[0]);
        }
        if (new ZipFile(C6360b.f23515c.getPath()).getEntry(str) != null) {
            return new URL("jar:" + C6360b.f23515c.toURI().toURL() + "!/" + str);
        }
        URL url = (URL) this.f23492b.invoke(this.f23498h, str);
        if (url != null) {
            return url;
        }
        C6380e.m27491d("ColdClassLoader", "findResource don't find " + str, new Object[0]);
        return null;
    }

    @Override // dalvik.system.BaseDexClassLoader, java.lang.ClassLoader
    protected Enumeration<URL> findResources(String str) {
        Enumeration<URL> findResources = super.findResources(str);
        if (findResources == null || !findResources.hasMoreElements()) {
            try {
                Enumeration<URL> enumeration = (Enumeration) this.f23496f.invoke(this.f23498h, str);
                if (enumeration != null) {
                    if (enumeration.hasMoreElements()) {
                        return enumeration;
                    }
                }
            } catch (Exception e) {
                C6380e.m27487b("ColdClassLoader", "getResources appClassLoader name:" + str, e, new Object[0]);
            }
            return findResources;
        }
        return findResources;
    }

    @Override // com.taobao.sophix.core.dex.ILibPathLoader
    public String getLdLibraryPath() {
        if (this.f23498h instanceof BaseDexClassLoader) {
            try {
                return (String) C6384h.m27499a(BaseDexClassLoader.class, "getLdLibraryPath", new Class[0]).invoke(this.f23498h, new Object[0]);
            } catch (Exception e) {
                C6380e.m27487b("ColdClassLoader", "getLdLibraryPath", e, new Object[0]);
                return null;
            }
        }
        return null;
    }

    @Override // dalvik.system.BaseDexClassLoader, java.lang.ClassLoader
    public Package getPackage(String str) {
        try {
            return (Package) this.f23497g.invoke(this.f23498h, str);
        } catch (Exception e) {
            C6380e.m27487b("ColdClassLoader", "getPackage", e, new Object[0]);
            return null;
        }
    }
}
