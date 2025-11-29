package p063c.p118i.p187c.p190y.p193o;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import p063c.p118i.p187c.C2796m;

/* renamed from: c.i.c.y.o.c */
/* loaded from: classes.dex */
final class C2929c extends AbstractC2928b {

    /* renamed from: b */
    private static Class f12451b;

    /* renamed from: c */
    private final Object f12452c = m15775d();

    /* renamed from: d */
    private final Field f12453d = m15776c();

    /* renamed from: c */
    private static Field m15776c() {
        try {
            return AccessibleObject.class.getDeclaredField("override");
        } catch (NoSuchFieldException unused) {
            return null;
        }
    }

    /* renamed from: d */
    private static Object m15775d() {
        try {
            Class<?> cls = Class.forName("sun.misc.Unsafe");
            f12451b = cls;
            Field declaredField = cls.getDeclaredField("theUnsafe");
            declaredField.setAccessible(true);
            return declaredField.get(null);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // p063c.p118i.p187c.p190y.p193o.AbstractC2928b
    /* renamed from: b */
    public void mo15777b(AccessibleObject accessibleObject) {
        if (!m15774e(accessibleObject)) {
            try {
                accessibleObject.setAccessible(true);
            } catch (SecurityException e) {
                throw new C2796m("Gson couldn't modify fields for " + accessibleObject + "\nand sun.misc.Unsafe not found.\nEither write a custom type adapter, or make fields accessible, or include sun.misc.Unsafe.", e);
            }
        }
    }

    /* renamed from: e */
    boolean m15774e(AccessibleObject accessibleObject) {
        if (this.f12452c != null && this.f12453d != null) {
            try {
                f12451b.getMethod("putBoolean", Object.class, Long.TYPE, Boolean.TYPE).invoke(this.f12452c, accessibleObject, Long.valueOf(((Long) f12451b.getMethod("objectFieldOffset", Field.class).invoke(this.f12452c, this.f12453d)).longValue()), Boolean.TRUE);
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }
}
