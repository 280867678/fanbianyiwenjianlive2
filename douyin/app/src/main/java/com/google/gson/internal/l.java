package com.google.gson.internal;

import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/* compiled from: UnsafeAllocator.java */
/* loaded from: classes.dex */
public abstract class l {

    /* compiled from: UnsafeAllocator.java */
    /* loaded from: classes.dex */
    static class a extends l {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Method f7235a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Object f7236b;

        a(Method method, Object obj) {
            this.f7235a = method;
            this.f7236b = obj;
        }

        @Override // com.google.gson.internal.l
        public <T> T a(Class<T> cls) throws Exception {
            l.b(cls);
            return (T) this.f7235a.invoke(this.f7236b, cls);
        }
    }

    /* compiled from: UnsafeAllocator.java */
    /* loaded from: classes.dex */
    static class b extends l {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Method f7237a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f7238b;

        b(Method method, int i) {
            this.f7237a = method;
            this.f7238b = i;
        }

        @Override // com.google.gson.internal.l
        public <T> T a(Class<T> cls) throws Exception {
            l.b(cls);
            return (T) this.f7237a.invoke(null, cls, Integer.valueOf(this.f7238b));
        }
    }

    /* compiled from: UnsafeAllocator.java */
    /* loaded from: classes.dex */
    static class c extends l {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Method f7239a;

        c(Method method) {
            this.f7239a = method;
        }

        @Override // com.google.gson.internal.l
        public <T> T a(Class<T> cls) throws Exception {
            l.b(cls);
            return (T) this.f7239a.invoke(null, cls, Object.class);
        }
    }

    /* compiled from: UnsafeAllocator.java */
    /* loaded from: classes.dex */
    static class d extends l {
        d() {
        }

        @Override // com.google.gson.internal.l
        public <T> T a(Class<T> cls) {
            throw new UnsupportedOperationException("Cannot allocate " + cls);
        }
    }

    public static l a() {
        try {
            Class<?> cls = Class.forName("sun.misc.Unsafe");
            Field declaredField = cls.getDeclaredField("theUnsafe");
            declaredField.setAccessible(true);
            return new a(cls.getMethod("allocateInstance", Class.class), declaredField.get(null));
        } catch (Exception unused) {
            try {
                try {
                    Method declaredMethod = ObjectStreamClass.class.getDeclaredMethod("getConstructorId", Class.class);
                    declaredMethod.setAccessible(true);
                    int intValue = ((Integer) declaredMethod.invoke(null, Object.class)).intValue();
                    Method declaredMethod2 = ObjectStreamClass.class.getDeclaredMethod("newInstance", Class.class, Integer.TYPE);
                    declaredMethod2.setAccessible(true);
                    return new b(declaredMethod2, intValue);
                } catch (Exception unused2) {
                    return new d();
                }
            } catch (Exception unused3) {
                Method declaredMethod3 = ObjectInputStream.class.getDeclaredMethod("newInstance", Class.class, Class.class);
                declaredMethod3.setAccessible(true);
                return new c(declaredMethod3);
            }
        }
    }

    static void b(Class<?> cls) {
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            throw new UnsupportedOperationException("Interface can't be instantiated! Interface name: " + cls.getName());
        } else if (Modifier.isAbstract(modifiers)) {
            throw new UnsupportedOperationException("Abstract class can't be instantiated! Class name: " + cls.getName());
        }
    }

    public abstract <T> T a(Class<T> cls) throws Exception;
}
