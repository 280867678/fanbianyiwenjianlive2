package com.taobao.sophix.p371b.p372a.p374b;

import com.taobao.sophix.p370a.C6338b;
import com.taobao.sophix.p371b.C6360b;
import com.taobao.sophix.p380e.C6378c;
import com.taobao.sophix.p380e.C6380e;
import com.taobao.sophix.p380e.C6384h;
import dalvik.system.DexFile;
import java.io.File;
import java.lang.reflect.Method;
import java.net.URL;

/* renamed from: com.taobao.sophix.b.a.b.a */
/* loaded from: classes.dex */
class C6358a extends ClassLoader {

    /* renamed from: a */
    private Method f23507a;

    /* renamed from: b */
    private Method f23508b;

    /* renamed from: c */
    private ClassLoader f23509c;

    /* renamed from: d */
    private DexFile f23510d;

    public C6358a(ClassLoader classLoader) {
        super(classLoader);
        this.f23509c = classLoader;
        try {
            this.f23508b = C6384h.m27499a(ClassLoader.class, "findLibrary", String.class);
            this.f23507a = C6384h.m27499a(ClassLoader.class, "findResource", String.class);
        } catch (NoSuchMethodException e) {
            throw new C6338b(84, e);
        }
    }

    /* renamed from: a */
    public void mo23322a(DexFile dexFile) {
        this.f23510d = dexFile;
    }

    @Override // java.lang.ClassLoader
    protected String findLibrary(String str) {
        try {
            File file = new File(C6360b.f23517e, "lib" + str + ".so");
            if (!file.exists()) {
                C6378c.m27472a(new File((String) this.f23508b.invoke(getParent(), str)), file);
            }
            return file.getAbsolutePath();
        } catch (Throwable th) {
            C6380e.m27487b("HotClassLoader", "findLibrary", th, new Object[0]);
            return null;
        }
    }

    @Override // java.lang.ClassLoader
    public URL findResource(String str) {
        try {
            return (URL) this.f23507a.invoke(this.f23509c, str);
        } catch (Exception e) {
            C6380e.m27487b("HotClassLoader", "findResource", e, new Object[0]);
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
            Class<?> loadClass = this.f23510d.loadClass(str, this);
            if (loadClass == null) {
                return getParent().loadClass(str);
            }
            C6380e.m27488b("HotClassLoader", "loadClass", "clazzPatch", str);
            return loadClass;
        }
        return findLoadedClass;
    }
}
