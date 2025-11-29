package p063c.p120j.p189c.p192y.p195o;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import p063c.p120j.p189c.C2820m;

/* renamed from: c.j.c.y.o.c */
/* loaded from: classes.dex */
final class C2953c extends AbstractC2952b {

    /* renamed from: b */
    private static Class f12479b;

    /* renamed from: c */
    private final Object f12480c = m16782d();

    /* renamed from: d */
    private final Field f12481d = m16783c();

    /* renamed from: c */
    private static Field m16783c() {
        try {
            return AccessibleObject.class.getDeclaredField("override");
        } catch (NoSuchFieldException unused) {
            return null;
        }
    }

    /* renamed from: d */
    private static Object m16782d() {
        try {
            Class<?> cls = Class.forName("sun.misc.Unsafe");
            f12479b = cls;
            Field declaredField = cls.getDeclaredField("theUnsafe");
            declaredField.setAccessible(true);
            return declaredField.get(null);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // p063c.p120j.p189c.p192y.p195o.AbstractC2952b
    /* renamed from: b */
    public void mo16784b(AccessibleObject accessibleObject) {
        if (!m16781e(accessibleObject)) {
            try {
                accessibleObject.setAccessible(true);
            } catch (SecurityException e) {
                throw new C2820m("Gson couldn't modify fields for " + accessibleObject + "\nand sun.misc.Unsafe not found.\nEither write a custom type adapter, or make fields accessible, or include sun.misc.Unsafe.", e);
            }
        }
    }

    /* renamed from: e */
    boolean m16781e(AccessibleObject accessibleObject) {
        if (this.f12480c != null && this.f12481d != null) {
            try {
                f12479b.getMethod("putBoolean", Object.class, Long.TYPE, Boolean.TYPE).invoke(this.f12480c, accessibleObject, Long.valueOf(((Long) f12479b.getMethod("objectFieldOffset", Field.class).invoke(this.f12480c, this.f12481d)).longValue()), Boolean.TRUE);
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }
}
