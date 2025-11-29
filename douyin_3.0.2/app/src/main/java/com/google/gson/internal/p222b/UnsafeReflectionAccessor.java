package com.google.gson.internal.p222b;

import com.google.gson.JsonIOException;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;

/* renamed from: com.google.gson.internal.b.c */
/* loaded from: classes.dex */
final class UnsafeReflectionAccessor extends ReflectionAccessor {

    /* renamed from: a */
    private static Class f23503a;

    /* renamed from: b */
    private final Object f23504b = m13595b();

    /* renamed from: c */
    private final Field f23505c = m13593c();

    @Override // com.google.gson.internal.p222b.ReflectionAccessor
    /* renamed from: a */
    public void mo13596a(AccessibleObject accessibleObject) {
        if (!m13594b(accessibleObject)) {
            try {
                accessibleObject.setAccessible(true);
            } catch (SecurityException e) {
                throw new JsonIOException("Gson couldn't modify fields for " + accessibleObject + "\nand sun.misc.Unsafe not found.\nEither write a custom type adapter, or make fields accessible, or include sun.misc.Unsafe.", e);
            }
        }
    }

    /* renamed from: b */
    boolean m13594b(AccessibleObject accessibleObject) {
        if (!(this.f23504b == null || this.f23505c == null)) {
            try {
                f23503a.getMethod("putBoolean", Object.class, Long.TYPE, Boolean.TYPE).invoke(this.f23504b, accessibleObject, Long.valueOf(((Long) f23503a.getMethod("objectFieldOffset", Field.class).invoke(this.f23504b, this.f23505c)).longValue()), true);
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    /* renamed from: b */
    private static Object m13595b() {
        try {
            f23503a = Class.forName("sun.misc.Unsafe");
            Field declaredField = f23503a.getDeclaredField("theUnsafe");
            declaredField.setAccessible(true);
            return declaredField.get(null);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: c */
    private static Field m13593c() {
        try {
            return AccessibleObject.class.getDeclaredField("override");
        } catch (NoSuchFieldException unused) {
            return null;
        }
    }
}
