package p063c.p118i.p187c.p190y.p193o;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import p063c.p118i.p187c.C2778m;

/* renamed from: c.i.c.y.o.c */
/* loaded from: classes.dex */
final class C2911c extends AbstractC2910b {

    /* renamed from: b */
    private static Class f12445b;

    /* renamed from: c */
    private final Object f12446c = m13930d();

    /* renamed from: d */
    private final Field f12447d = m13929c();

    /* renamed from: c */
    private static Field m13929c() {
        try {
            return AccessibleObject.class.getDeclaredField("override");
        } catch (NoSuchFieldException unused) {
            return null;
        }
    }

    /* renamed from: d */
    private static Object m13930d() {
        try {
            Class<?> cls = Class.forName("sun.misc.Unsafe");
            f12445b = cls;
            Field declaredField = cls.getDeclaredField("theUnsafe");
            declaredField.setAccessible(true);
            return declaredField.get(null);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // p063c.p118i.p187c.p190y.p193o.AbstractC2910b
    /* renamed from: b */
    public void mo10108b(AccessibleObject accessibleObject) {
        if (!mo10109e(accessibleObject)) {
            try {
                accessibleObject.setAccessible(true);
            } catch (SecurityException e) {
                throw new C2778m("Gson couldn't modify fields for " + accessibleObject + "\nand sun.misc.Unsafe not found.\nEither write a custom type adapter, or make fields accessible, or include sun.misc.Unsafe.", e);
            }
        }
    }

    /* renamed from: e */
    boolean mo10109e(AccessibleObject accessibleObject) {
        if (this.f12446c != null && this.f12447d != null) {
            try {
                f12445b.getMethod("putBoolean", Object.class, Long.TYPE, Boolean.TYPE).invoke(this.f12446c, accessibleObject, Long.valueOf(((Long) f12445b.getMethod("objectFieldOffset", Field.class).invoke(this.f12446c, this.f12447d)).longValue()), Boolean.TRUE);
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }
}
