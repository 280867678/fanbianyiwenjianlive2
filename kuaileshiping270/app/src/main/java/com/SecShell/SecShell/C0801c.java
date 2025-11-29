package com.SecShell.SecShell;

import dalvik.system.PathClassLoader;

/* renamed from: com.SecShell.SecShell.c */
/* loaded from: classes2.dex */
class C0801c extends PathClassLoader {

    /* renamed from: a */
    private final ClassLoader f86a;

    public C0801c(String str, ClassLoader classLoader) {
        super(str, classLoader.getParent());
        this.f86a = classLoader;
    }

    @Override // dalvik.system.BaseDexClassLoader, java.lang.ClassLoader
    public Class<?> findClass(String str) throws ClassNotFoundException {
        try {
            int[] iArr = new int[0];
            return ((str == null || !str.equals(C0794H.class.getName())) && (str == null || !str.equals(H1.class.getName()))) ? super.findClass(str) : this.f86a.loadClass(str);
        } catch (Exception ex1) {
            throw ex1;
        }
    }
}
