package com.taobao.sophix.p375b.p376a.p378b;

import com.taobao.sophix.p374a.C6707b;
import com.taobao.sophix.p375b.C6729b;
import com.taobao.sophix.p384e.C6747c;
import com.taobao.sophix.p384e.C6749e;
import com.taobao.sophix.p384e.C6753h;
import dalvik.system.DexFile;
import java.io.File;
import java.lang.reflect.Method;
import java.net.URL;

/* renamed from: com.taobao.sophix.b.a.b.a */
/* loaded from: classes.dex */
class C6727a extends ClassLoader {

    /* renamed from: a */
    private Method f26422a;

    /* renamed from: b */
    private Method f26423b;

    /* renamed from: c */
    private ClassLoader f26424c;

    /* renamed from: d */
    private DexFile f26425d;

    public C6727a(ClassLoader classLoader) {
        super(classLoader);
        this.f26424c = classLoader;
        try {
            this.f26423b = C6753h.m4736a(ClassLoader.class, "findLibrary", String.class);
            this.f26422a = C6753h.m4736a(ClassLoader.class, "findResource", String.class);
        } catch (NoSuchMethodException e) {
            throw new C6707b(84, e);
        }
    }

    /* renamed from: a */
    public void m4839a(DexFile dexFile) {
        this.f26425d = dexFile;
    }

    @Override // java.lang.ClassLoader
    protected String findLibrary(String str) {
        try {
            File file = new File(C6729b.f26432e, "lib" + str + ".so");
            if (!file.exists()) {
                C6747c.m4762a(new File((String) this.f26423b.invoke(getParent(), str)), file);
            }
            return file.getAbsolutePath();
        } catch (Throwable th) {
            C6749e.m4745b("HotClassLoader", "findLibrary", th, new Object[0]);
            return null;
        }
    }

    @Override // java.lang.ClassLoader
    public URL findResource(String str) {
        try {
            return (URL) this.f26422a.invoke(this.f26424c, str);
        } catch (Exception e) {
            C6749e.m4745b("HotClassLoader", "findResource", e, new Object[0]);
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
            Class<?> loadClass = this.f26425d.loadClass(str, this);
            if (loadClass == null) {
                return getParent().loadClass(str);
            }
            C6749e.m4744b("HotClassLoader", "loadClass", "clazzPatch", str);
            return loadClass;
        }
        return findLoadedClass;
    }
}
