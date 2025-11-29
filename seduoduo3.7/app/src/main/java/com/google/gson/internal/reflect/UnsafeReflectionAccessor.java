package com.google.gson.internal.reflect;

import com.google.gson.JsonIOException;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;

/* loaded from: classes2.dex */
public final class UnsafeReflectionAccessor extends ReflectionAccessor {

    /* renamed from: b */
    public static Class f27900b;

    /* renamed from: c */
    public final Object f27901c = m15224c();

    /* renamed from: d */
    public final Field f27902d = m15226b();

    /* renamed from: c */
    public static Object m15224c() {
        try {
            f27900b = Class.forName("sun.misc.Unsafe");
            Field declaredField = f27900b.getDeclaredField("theUnsafe");
            declaredField.setAccessible(true);
            return declaredField.get(null);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.google.gson.internal.reflect.ReflectionAccessor
    /* renamed from: a */
    public void mo15227a(AccessibleObject accessibleObject) {
        if (!m15225b(accessibleObject)) {
            try {
                accessibleObject.setAccessible(true);
            } catch (SecurityException e) {
                throw new JsonIOException("Gson couldn't modify fields for " + accessibleObject + "\nand sun.misc.Unsafe not found.\nEither write a custom type adapter, or make fields accessible, or include sun.misc.Unsafe.", e);
            }
        }
    }

    /* renamed from: b */
    public boolean m15225b(AccessibleObject accessibleObject) {
        if (!(this.f27901c == null || this.f27902d == null)) {
            try {
                f27900b.getMethod("putBoolean", Object.class, Long.TYPE, Boolean.TYPE).invoke(this.f27901c, accessibleObject, Long.valueOf(((Long) f27900b.getMethod("objectFieldOffset", Field.class).invoke(this.f27901c, this.f27902d)).longValue()), true);
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    /* renamed from: b */
    public static Field m15226b() {
        try {
            return AccessibleObject.class.getDeclaredField("override");
        } catch (NoSuchFieldException unused) {
            return null;
        }
    }
}
