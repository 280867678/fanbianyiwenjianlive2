package com.google.gson.internal.p242b;

import com.google.gson.JsonIOException;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;

/* renamed from: com.google.gson.internal.b.c */
/* loaded from: classes2.dex */
final class UnsafeReflectionAccessor extends ReflectionAccessor {

    /* renamed from: a */
    private static Class f25529a;

    /* renamed from: b */
    private final Object f25530b = m16180b();

    /* renamed from: c */
    private final Field f25531c = m16178c();

    @Override // com.google.gson.internal.p242b.ReflectionAccessor
    /* renamed from: a */
    public void mo16181a(AccessibleObject accessibleObject) {
        if (!m16179b(accessibleObject)) {
            try {
                accessibleObject.setAccessible(true);
            } catch (SecurityException e) {
                throw new JsonIOException("Gson couldn't modify fields for " + accessibleObject + "\nand sun.misc.Unsafe not found.\nEither write a custom type adapter, or make fields accessible, or include sun.misc.Unsafe.", e);
            }
        }
    }

    /* renamed from: b */
    boolean m16179b(AccessibleObject accessibleObject) {
        if (!(this.f25530b == null || this.f25531c == null)) {
            try {
                f25529a.getMethod("putBoolean", Object.class, Long.TYPE, Boolean.TYPE).invoke(this.f25530b, accessibleObject, Long.valueOf(((Long) f25529a.getMethod("objectFieldOffset", Field.class).invoke(this.f25530b, this.f25531c)).longValue()), true);
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    /* renamed from: b */
    private static Object m16180b() {
        try {
            f25529a = Class.forName("sun.misc.Unsafe");
            Field declaredField = f25529a.getDeclaredField("theUnsafe");
            declaredField.setAccessible(true);
            return declaredField.get(null);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: c */
    private static Field m16178c() {
        try {
            return AccessibleObject.class.getDeclaredField("override");
        } catch (NoSuchFieldException unused) {
            return null;
        }
    }
}
