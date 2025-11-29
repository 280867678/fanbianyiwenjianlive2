package com.google.common.base.internal;

import java.lang.ref.PhantomReference;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public class Finalizer implements Runnable {

    /* renamed from: a */
    public static final Logger f24544a = Logger.getLogger(Finalizer.class.getName());

    /* renamed from: b */
    public static final Constructor<Thread> f24545b = m18939a();

    /* renamed from: c */
    public static final Field f24546c;

    /* renamed from: d */
    public final WeakReference<Class<?>> f24547d;

    /* renamed from: e */
    public final PhantomReference<Object> f24548e;

    /* renamed from: f */
    public final ReferenceQueue<Object> f24549f;

    static {
        f24546c = f24545b == null ? m18936c() : null;
    }

    /* renamed from: c */
    public static Field m18936c() {
        try {
            Field declaredField = Thread.class.getDeclaredField("inheritableThreadLocals");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            f24544a.log(Level.INFO, "Couldn't access Thread.inheritableThreadLocals. Reference finalizer threads will inherit thread local values.");
            return null;
        }
    }

    /* renamed from: a */
    public final boolean m18938a(Reference<?> reference) {
        Method b = m18937b();
        if (b == null) {
            return false;
        }
        do {
            reference.clear();
            if (reference == this.f24548e) {
                return false;
            }
            try {
                b.invoke(reference, new Object[0]);
            } catch (Throwable th) {
                f24544a.log(Level.SEVERE, "Error cleaning up after reference.", th);
            }
            reference = this.f24549f.poll();
        } while (reference != null);
        return true;
    }

    /* renamed from: b */
    public final Method m18937b() {
        Class<?> cls = this.f24547d.get();
        if (cls == null) {
            return null;
        }
        try {
            return cls.getMethod("finalizeReferent", new Class[0]);
        } catch (NoSuchMethodException e) {
            throw new AssertionError(e);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        while (m18938a(this.f24549f.remove())) {
        }
    }

    /* renamed from: a */
    public static Constructor<Thread> m18939a() {
        try {
            return Thread.class.getConstructor(ThreadGroup.class, Runnable.class, String.class, Long.TYPE, Boolean.TYPE);
        } catch (Throwable unused) {
            return null;
        }
    }
}
