package com.google.gson.internal.n;

import com.google.gson.JsonIOException;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;

/* compiled from: UnsafeReflectionAccessor.java */
/* loaded from: classes.dex */
final class c extends b {

    /* renamed from: d  reason: collision with root package name */
    private static Class f7290d;

    /* renamed from: b  reason: collision with root package name */
    private final Object f7291b = c();

    /* renamed from: c  reason: collision with root package name */
    private final Field f7292c = b();

    private static Object c() {
        try {
            f7290d = Class.forName("sun.misc.Unsafe");
            Field declaredField = f7290d.getDeclaredField("theUnsafe");
            declaredField.setAccessible(true);
            return declaredField.get(null);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.google.gson.internal.n.b
    public void a(AccessibleObject accessibleObject) {
        if (!b(accessibleObject)) {
            try {
                accessibleObject.setAccessible(true);
            } catch (SecurityException e) {
                throw new JsonIOException("Gson couldn't modify fields for " + accessibleObject + "\nand sun.misc.Unsafe not found.\nEither write a custom type adapter, or make fields accessible, or include sun.misc.Unsafe.", e);
            }
        }
    }

    boolean b(AccessibleObject accessibleObject) {
        if (!(this.f7291b == null || this.f7292c == null)) {
            try {
                f7290d.getMethod("putBoolean", Object.class, Long.TYPE, Boolean.TYPE).invoke(this.f7291b, accessibleObject, Long.valueOf(((Long) f7290d.getMethod("objectFieldOffset", Field.class).invoke(this.f7291b, this.f7292c)).longValue()), true);
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    private static Field b() {
        try {
            return AccessibleObject.class.getDeclaredField("override");
        } catch (NoSuchFieldException unused) {
            return null;
        }
    }
}
