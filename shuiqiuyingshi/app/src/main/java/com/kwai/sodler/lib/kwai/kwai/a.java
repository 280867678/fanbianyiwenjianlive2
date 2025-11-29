package com.kwai.sodler.lib.kwai.kwai;

import android.app.Activity;
import dalvik.system.BaseDexClassLoader;
import dalvik.system.PathClassLoader;
import java.io.InputStream;
import java.net.URL;
import java.util.Enumeration;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes6.dex */
public final class a extends PathClassLoader {

    /* renamed from: a  reason: collision with root package name */
    public static a f4014a;
    private static List<ClassLoader> c = new CopyOnWriteArrayList();

    /* renamed from: b  reason: collision with root package name */
    private final BaseDexClassLoader f4015b;

    private a(BaseDexClassLoader baseDexClassLoader) {
        super("", baseDexClassLoader);
        this.f4015b = baseDexClassLoader;
    }

    public static void a(BaseDexClassLoader baseDexClassLoader) {
        if (f4014a == null) {
            f4014a = new a(baseDexClassLoader);
        }
    }

    @Override // dalvik.system.BaseDexClassLoader, java.lang.ClassLoader
    protected final Class<?> findClass(String str) {
        Class<?> loadClass;
        Class<?> loadClass2;
        Class<?> cls = null;
        try {
            loadClass2 = this.f4015b.loadClass(str);
        } catch (Throwable th) {
            th = th;
        }
        if (Activity.class.isAssignableFrom(loadClass2)) {
            return loadClass2;
        }
        th = null;
        cls = loadClass2;
        if (cls != null) {
            return cls;
        }
        for (ClassLoader classLoader : c) {
            try {
                loadClass = classLoader.loadClass(str);
            } catch (Throwable unused) {
            }
            if (loadClass != null) {
                return loadClass;
            }
        }
        if (!(th instanceof ClassNotFoundException)) {
            throw new ClassNotFoundException(str, th);
        }
        throw th;
    }

    @Override // dalvik.system.BaseDexClassLoader, java.lang.ClassLoader
    public final String findLibrary(String str) {
        return this.f4015b.findLibrary(str);
    }

    @Override // java.lang.ClassLoader
    public final URL getResource(String str) {
        return this.f4015b.getResource(str);
    }

    @Override // java.lang.ClassLoader
    public final InputStream getResourceAsStream(String str) {
        return this.f4015b.getResourceAsStream(str);
    }

    @Override // java.lang.ClassLoader
    public final Enumeration<URL> getResources(String str) {
        return this.f4015b.getResources(str);
    }

    @Override // java.lang.ClassLoader
    public final Class<?> loadClass(String str) {
        return findClass(str);
    }

    @Override // dalvik.system.BaseDexClassLoader
    public final String toString() {
        return this.f4015b.toString();
    }
}
