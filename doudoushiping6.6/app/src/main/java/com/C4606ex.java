package com;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;

/* compiled from: ۢۖۖۢۢۖۖۢۖۢۢۢۖۢۢۢۢۖۢۖۢۖۢۢۖۖۖۢۢۖ */
/* renamed from: com.ex */
/* loaded from: classes6.dex */
public final class C4606ex extends AbstractC3959cZ {

    /* renamed from: d */
    public static Class f13338d;

    /* renamed from: b */
    public final Object f13339b;

    /* renamed from: c */
    public final Field f13340c;

    public C4606ex() {
        Object obj;
        Field field = null;
        try {
            Class<?> cls = Class.forName("sun.misc.Unsafe");
            f13338d = cls;
            Field declaredField = cls.getDeclaredField("theUnsafe");
            declaredField.setAccessible(true);
            obj = declaredField.get(null);
        } catch (Exception unused) {
            obj = null;
        }
        this.f13339b = obj;
        try {
            field = AccessibleObject.class.getDeclaredField("override");
        } catch (NoSuchFieldException unused2) {
        }
        this.f13340c = field;
    }

    @Override // com.AbstractC3959cZ
    /* renamed from: a */
    public void mo55340a(AccessibleObject accessibleObject) {
        boolean z = false;
        if (!(this.f13339b == null || this.f13340c == null)) {
            try {
                f13338d.getMethod("putBoolean", Object.class, Long.TYPE, Boolean.TYPE).invoke(this.f13339b, accessibleObject, Long.valueOf(((Long) f13338d.getMethod("objectFieldOffset", Field.class).invoke(this.f13339b, this.f13340c)).longValue()), true);
                z = true;
            } catch (Exception unused) {
            }
        }
        if (!z) {
            try {
                accessibleObject.setAccessible(true);
            } catch (SecurityException e) {
                throw new C11217pN("Gson couldn't modify fields for " + accessibleObject + "\nand sun.misc.Unsafe not found.\nEither write a custom type adapter, or make fields accessible, or include sun.misc.Unsafe.", e);
            }
        }
    }
}
