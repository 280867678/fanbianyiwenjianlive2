package tencent.p623ta;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import tencent.p468oa.JsonIOException;

/* renamed from: tencent.ta.c */
/* loaded from: classes.dex */
public final class UnsafeReflectionAccessor extends ReflectionAccessor {

    /* renamed from: d */
    public static Class f20595d;

    /* renamed from: b */
    public final Object f20596b;

    /* renamed from: c */
    public final Field f20597c;

    public UnsafeReflectionAccessor() {
        Object obj;
        Field field = null;
        try {
            Class<?> cls = Class.forName("sun.misc.Unsafe");
            f20595d = cls;
            Field declaredField = cls.getDeclaredField("theUnsafe");
            declaredField.setAccessible(true);
            obj = declaredField.get(null);
        } catch (Exception unused) {
            obj = null;
        }
        this.f20596b = obj;
        try {
            field = AccessibleObject.class.getDeclaredField("override");
        } catch (NoSuchFieldException unused2) {
        }
        this.f20597c = field;
    }

    @Override // tencent.p623ta.ReflectionAccessor
    /* renamed from: a */
    public void mo3345a(AccessibleObject accessibleObject) {
        boolean z = false;
        if (!(this.f20596b == null || this.f20597c == null)) {
            try {
                f20595d.getMethod("putBoolean", Object.class, Long.TYPE, Boolean.TYPE).invoke(this.f20596b, accessibleObject, Long.valueOf(((Long) f20595d.getMethod("objectFieldOffset", Field.class).invoke(this.f20596b, this.f20597c)).longValue()), Boolean.TRUE);
                z = true;
            } catch (Exception unused) {
            }
        }
        if (!z) {
            try {
                accessibleObject.setAccessible(true);
            } catch (SecurityException e) {
                throw new JsonIOException("Gson couldn't modify fields for " + accessibleObject + "\nand sun.misc.Unsafe not found.\nEither write a custom type adapter, or make fields accessible, or include sun.misc.Unsafe.", e);
            }
        }
    }
}
