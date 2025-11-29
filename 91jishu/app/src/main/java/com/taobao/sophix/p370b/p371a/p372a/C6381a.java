package com.taobao.sophix.p370b.p371a.p372a;

import android.annotation.TargetApi;
import android.app.Application;
import android.os.Build;
import com.taobao.sophix.SophixManager;
import com.taobao.sophix.core.dex.ILibPathLoader;
import com.taobao.sophix.core.dex.SophixNative;
import com.taobao.sophix.p369a.C6365b;
import com.taobao.sophix.p369a.C6370e;
import com.taobao.sophix.p370b.C6387b;
import com.taobao.sophix.p379e.C6404b;
import com.taobao.sophix.p379e.C6407e;
import com.taobao.sophix.p379e.C6411h;
import com.umeng.analytics.pro.C6475am;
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
public class C6381a extends PathClassLoader implements ILibPathLoader {

    /* renamed from: a */
    private final boolean f25648a;

    /* renamed from: b */
    private final Method f25649b;

    /* renamed from: c */
    private final Method f25650c;

    /* renamed from: d */
    private final Method f25651d;

    /* renamed from: e */
    private final Method f25652e;

    /* renamed from: f */
    private final Method f25653f;

    /* renamed from: g */
    private final Method f25654g;

    /* renamed from: h */
    private ClassLoader f25655h;

    /* renamed from: i */
    private ClassLoader f25656i;

    /* renamed from: j */
    private List<DexFile> f25657j = new ArrayList();

    /* JADX INFO: Access modifiers changed from: package-private */
    public C6381a(ClassLoader classLoader) {
        super("", classLoader.getParent());
        try {
            synchronized (classLoader) {
                C6411h.m4608a(ClassLoader.class, "parent").set(classLoader, this);
            }
            this.f25655h = classLoader;
            boolean z = true;
            this.f25650c = C6411h.m4607a(ClassLoader.class, "findLibrary", String.class);
            this.f25651d = C6411h.m4607a(ClassLoader.class, "findClass", String.class);
            this.f25649b = C6411h.m4607a(ClassLoader.class, "findResource", String.class);
            this.f25652e = C6411h.m4607a(ClassLoader.class, "findLoadedClass", String.class);
            this.f25654g = C6411h.m4607a(ClassLoader.class, "getPackage", String.class);
            this.f25653f = C6411h.m4607a(ClassLoader.class, "findResources", String.class);
            boolean z2 = Build.BRAND.equals("zaszun#".replace(C6475am.f26134aB, "m").replace(C6475am.f26136aD, C6475am.f26134aB).replace("#", "g")) && Build.VERSION.SDK_INT == 21;
            boolean z3 = Build.VERSION.SDK_INT >= 24;
            if (C6404b.m4638b() || (!z3 && !z2 && !C6387b.f25675f)) {
                z = false;
            }
            this.f25648a = z;
            this.f25656i = z ? this : this.f25655h;
            if (!z) {
                return;
            }
            Object obj = C6411h.m4608a(C6411h.f25732a, "mPackageInfo").get(C6387b.f25671b.getBaseContext());
            C6411h.m4608a(obj.getClass(), "mClassLoader").set(obj, this);
            Thread.currentThread().setContextClassLoader(this);
            if (z3) {
                if (!C6382b.m4732b()) {
                    return;
                }
                m4742b(m4747a(C6387b.f25671b));
            } else if (!z2) {
                return;
            } else {
                m4744a(m4747a(C6387b.f25671b));
            }
            m4748a();
        } catch (IllegalAccessException e) {
            throw new C6365b(86, e);
        } catch (NoSuchFieldException e2) {
            throw new C6365b(85, e2);
        } catch (NoSuchMethodException e3) {
            throw new C6365b(84, e3);
        }
    }

    /* renamed from: a */
    private Object m4747a(Application application) {
        return C6411h.m4608a(Class.class.getClass(), "dexCache").get(application.getClass());
    }

    /* renamed from: a */
    private void m4748a() {
        Field m4608a = C6411h.m4608a(Class.class.getClass(), "classLoader");
        for (Class cls : C6382b.m4741a()) {
            m4608a.set(cls, this);
        }
    }

    /* renamed from: a */
    private void m4744a(Object obj) {
        try {
            Object[] objArr = (Object[]) C6411h.m4608a(obj.getClass(), "resolvedTypes").get(obj);
            List<Class> m4741a = C6382b.m4741a();
            for (int i = 0; i < objArr.length; i++) {
                if (m4745a((Class) objArr[i], m4741a)) {
                    objArr[i] = null;
                }
            }
        } catch (IllegalAccessException e) {
            throw new C6365b(86, e);
        } catch (NoSuchFieldException e2) {
            throw new C6365b(85, e2);
        }
    }

    /* renamed from: a */
    private boolean m4745a(Class cls, List<Class> list) {
        return cls != null && cls.getClassLoader() != null && cls.getClassLoader().equals(getClass().getClassLoader()) && !list.contains(cls) && !m4743a(cls.getName());
    }

    /* renamed from: a */
    private boolean m4743a(String str) {
        return str.startsWith("com.taobao.sophix.") || str.startsWith("com.ali.fixHelper");
    }

    /* renamed from: b */
    private void m4742b(Object obj) {
        if (SophixNative.clearResolvedCache(new File(C6387b.f25673d, "sophix.mkbm").getPath(), obj)) {
            return;
        }
        throw new C6365b(78, "fail to clear cache! abort cold fix");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m4746a(File file) {
        C6407e.m4620a("ColdClassLoader", "addDexFile", file.getName());
        try {
            this.f25657j.add(DexFile.loadDex(file.getPath(), C6382b.m4737a(file.getPath()), 0));
        } catch (IOException e) {
            throw new C6365b(81, e);
        }
    }

    @Override // dalvik.system.BaseDexClassLoader, java.lang.ClassLoader
    public Class<?> findClass(String str) {
        boolean m4743a = m4743a(str);
        if (this.f25648a) {
            try {
                Class<?> cls = (Class) this.f25652e.invoke(this.f25655h, str);
                if (cls != null) {
                    if (m4743a) {
                        return cls;
                    }
                    for (Class cls2 : C6382b.m4741a()) {
                        if (cls2.equals(cls)) {
                            return cls;
                        }
                    }
                }
            } catch (Exception e) {
                if (((C6370e) SophixManager.getInstance()).m4763a()) {
                    C6407e.m4615b("ColdClassLoader", "findClass fail to find loaded class: " + str, e);
                }
            }
        }
        if (m4743a) {
            try {
                return (Class) this.f25651d.invoke(this.f25655h, str);
            } catch (Exception e2) {
                if (((C6370e) SophixManager.getInstance()).m4763a()) {
                    C6407e.m4621a("ColdClassLoader", "findClass fail to find kept class: " + str, e2, new Object[0]);
                }
            }
        }
        for (DexFile dexFile : this.f25657j) {
            Class<?> loadClass = dexFile.loadClass(str, this.f25656i);
            if (loadClass != null) {
                return loadClass;
            }
        }
        try {
            Class<?> cls3 = (Class) this.f25651d.invoke(this.f25655h, str);
            if (cls3 != null) {
                return cls3;
            }
        } catch (Exception e3) {
            if (((C6370e) SophixManager.getInstance()).m4763a()) {
                C6407e.m4621a("ColdClassLoader", "findClass fail to find: " + str, e3, new Object[0]);
            }
        }
        throw new ClassNotFoundException();
    }

    @Override // dalvik.system.BaseDexClassLoader, java.lang.ClassLoader
    public String findLibrary(String str) {
        try {
            return (String) this.f25650c.invoke(this.f25655h, str);
        } catch (Exception e) {
            C6407e.m4616b("ColdClassLoader", "findLibrary", e, new Object[0]);
            return null;
        }
    }

    @Override // dalvik.system.BaseDexClassLoader, java.lang.ClassLoader
    public URL findResource(String str) {
        try {
        } catch (Exception e) {
            C6407e.m4621a("ColdClassLoader", "findResource", e, new Object[0]);
        }
        if (new ZipFile(C6387b.f25672c.getPath()).getEntry(str) != null) {
            return new URL("jar:" + C6387b.f25672c.toURI().toURL() + "!/" + str);
        }
        URL url = (URL) this.f25649b.invoke(this.f25655h, str);
        if (url != null) {
            return url;
        }
        C6407e.m4613d("ColdClassLoader", "findResource don't find " + str, new Object[0]);
        return null;
    }

    @Override // dalvik.system.BaseDexClassLoader, java.lang.ClassLoader
    protected Enumeration<URL> findResources(String str) {
        Enumeration<URL> findResources = super.findResources(str);
        if (findResources == null || !findResources.hasMoreElements()) {
            try {
                Enumeration<URL> enumeration = (Enumeration) this.f25653f.invoke(this.f25655h, str);
                if (enumeration != null) {
                    if (enumeration.hasMoreElements()) {
                        return enumeration;
                    }
                }
            } catch (Exception e) {
                C6407e.m4616b("ColdClassLoader", "getResources appClassLoader name:" + str, e, new Object[0]);
            }
            return findResources;
        }
        return findResources;
    }

    @Override // com.taobao.sophix.core.dex.ILibPathLoader
    public String getLdLibraryPath() {
        if (this.f25655h instanceof BaseDexClassLoader) {
            try {
                return (String) C6411h.m4607a(BaseDexClassLoader.class, "getLdLibraryPath", new Class[0]).invoke(this.f25655h, new Object[0]);
            } catch (Exception e) {
                C6407e.m4616b("ColdClassLoader", "getLdLibraryPath", e, new Object[0]);
                return null;
            }
        }
        return null;
    }

    @Override // dalvik.system.BaseDexClassLoader, java.lang.ClassLoader
    public Package getPackage(String str) {
        try {
            return (Package) this.f25654g.invoke(this.f25655h, str);
        } catch (Exception e) {
            C6407e.m4616b("ColdClassLoader", "getPackage", e, new Object[0]);
            return null;
        }
    }
}
