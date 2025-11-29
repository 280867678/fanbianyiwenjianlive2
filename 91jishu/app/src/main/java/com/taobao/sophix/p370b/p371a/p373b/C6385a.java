package com.taobao.sophix.p370b.p371a.p373b;

import com.taobao.sophix.p369a.C6365b;
import com.taobao.sophix.p370b.C6387b;
import com.taobao.sophix.p379e.C6405c;
import com.taobao.sophix.p379e.C6407e;
import com.taobao.sophix.p379e.C6411h;
import dalvik.system.DexFile;
import java.io.File;
import java.lang.reflect.Method;
import java.net.URL;

/* renamed from: com.taobao.sophix.b.a.b.a */
/* loaded from: classes.dex */
class C6385a extends ClassLoader {

    /* renamed from: a */
    private Method f25664a;

    /* renamed from: b */
    private Method f25665b;

    /* renamed from: c */
    private ClassLoader f25666c;

    /* renamed from: d */
    private DexFile f25667d;

    public C6385a(ClassLoader classLoader) {
        super(classLoader);
        this.f25666c = classLoader;
        try {
            this.f25665b = C6411h.m4607a(ClassLoader.class, "findLibrary", String.class);
            this.f25664a = C6411h.m4607a(ClassLoader.class, "findResource", String.class);
        } catch (NoSuchMethodException e) {
            throw new C6365b(84, e);
        }
    }

    /* renamed from: a */
    public void m4710a(DexFile dexFile) {
        this.f25667d = dexFile;
    }

    @Override // java.lang.ClassLoader
    protected String findLibrary(String str) {
        try {
            File file = new File(C6387b.f25674e, "lib" + str + ".so");
            if (!file.exists()) {
                C6405c.m4633a(new File((String) this.f25665b.invoke(getParent(), str)), file);
            }
            return file.getAbsolutePath();
        } catch (Throwable th) {
            C6407e.m4616b("HotClassLoader", "findLibrary", th, new Object[0]);
            return null;
        }
    }

    @Override // java.lang.ClassLoader
    public URL findResource(String str) {
        try {
            return (URL) this.f25664a.invoke(this.f25666c, str);
        } catch (Exception e) {
            C6407e.m4616b("HotClassLoader", "findResource", e, new Object[0]);
            return null;
        }
    }

    @Override // java.lang.ClassLoader
    public Package getPackage(String str) {
        Package r0;
        if (str == null || str.isEmpty()) {
            return null;
        }
        synchronized (this) {
            r0 = super.getPackage(str);
            if (r0 == null) {
                r0 = definePackage(str, "Unknown", "0.0", "Unknown", "Unknown", "0.0", "Unknown", null);
            }
        }
        return r0;
    }

    @Override // java.lang.ClassLoader
    public Class<?> loadClass(String str) {
        Class<?> findLoadedClass = findLoadedClass(str);
        if (findLoadedClass == null || findLoadedClass.getClassLoader() != this) {
            Class<?> loadClass = this.f25667d.loadClass(str, this);
            if (loadClass == null) {
                return getParent().loadClass(str);
            }
            C6407e.m4615b("HotClassLoader", "loadClass", "clazzPatch", str);
            return loadClass;
        }
        return findLoadedClass;
    }
}
