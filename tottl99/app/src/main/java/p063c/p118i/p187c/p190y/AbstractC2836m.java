package p063c.p118i.p187c.p190y;

import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/* renamed from: c.i.c.y.m */
/* loaded from: classes.dex */
public abstract class AbstractC2836m {

    /* renamed from: c.i.c.y.m$a */
    /* loaded from: classes.dex */
    static class C2837a extends AbstractC2836m {

        /* renamed from: a */
        final /* synthetic */ Method f12308a;

        /* renamed from: b */
        final /* synthetic */ Object f12309b;

        C2837a(Method method, Object obj) {
            this.f12308a = method;
            this.f12309b = obj;
        }

        @Override // p063c.p118i.p187c.p190y.AbstractC2836m
        /* renamed from: c */
        public <T> T mo10021c(Class<T> cls) {
            AbstractC2836m.m13692a(cls);
            return (T) this.f12308a.invoke(this.f12309b, cls);
        }
    }

    /* renamed from: c.i.c.y.m$b */
    /* loaded from: classes.dex */
    static class C2838b extends AbstractC2836m {

        /* renamed from: a */
        final /* synthetic */ Method f12310a;

        /* renamed from: b */
        final /* synthetic */ int f12311b;

        C2838b(Method method, int i) {
            this.f12310a = method;
            this.f12311b = i;
        }

        @Override // p063c.p118i.p187c.p190y.AbstractC2836m
        /* renamed from: c */
        public <T> T mo10021c(Class<T> cls) {
            AbstractC2836m.m13692a(cls);
            return (T) this.f12310a.invoke(null, cls, Integer.valueOf(this.f12311b));
        }
    }

    /* renamed from: c.i.c.y.m$c */
    /* loaded from: classes.dex */
    static class C2839c extends AbstractC2836m {

        /* renamed from: a */
        final /* synthetic */ Method f12312a;

        C2839c(Method method) {
            this.f12312a = method;
        }

        @Override // p063c.p118i.p187c.p190y.AbstractC2836m
        /* renamed from: c */
        public <T> T mo10021c(Class<T> cls) {
            AbstractC2836m.m13692a(cls);
            return (T) this.f12312a.invoke(null, cls, Object.class);
        }
    }

    /* renamed from: c.i.c.y.m$d */
    /* loaded from: classes.dex */
    static class C2840d extends AbstractC2836m {
        C2840d() {
        }

        @Override // p063c.p118i.p187c.p190y.AbstractC2836m
        /* renamed from: c */
        public <T> T mo10021c(Class<T> cls) {
            throw new UnsupportedOperationException("Cannot allocate " + cls);
        }
    }

    /* renamed from: a */
    static void m13692a(Class<?> cls) {
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            throw new UnsupportedOperationException("Interface can't be instantiated! Interface name: " + cls.getName());
        } else if (!Modifier.isAbstract(modifiers)) {
        } else {
            throw new UnsupportedOperationException("Abstract class can't be instantiated! Class name: " + cls.getName());
        }
    }

    /* renamed from: b */
    public static AbstractC2836m m13693b() {
        try {
            Class<?> cls = Class.forName("sun.misc.Unsafe");
            Field declaredField = cls.getDeclaredField("theUnsafe");
            declaredField.setAccessible(true);
            return new C2837a(cls.getMethod("allocateInstance", Class.class), declaredField.get(null));
        } catch (Exception unused) {
            try {
                try {
                    Method declaredMethod = ObjectStreamClass.class.getDeclaredMethod("getConstructorId", Class.class);
                    declaredMethod.setAccessible(true);
                    int intValue = ((Integer) declaredMethod.invoke(null, Object.class)).intValue();
                    Method declaredMethod2 = ObjectStreamClass.class.getDeclaredMethod("newInstance", Class.class, Integer.TYPE);
                    declaredMethod2.setAccessible(true);
                    return new C2838b(declaredMethod2, intValue);
                } catch (Exception unused2) {
                    return new C2840d();
                }
            } catch (Exception unused3) {
                Method declaredMethod3 = ObjectInputStream.class.getDeclaredMethod("newInstance", Class.class, Class.class);
                declaredMethod3.setAccessible(true);
                return new C2839c(declaredMethod3);
            }
        }
    }

    /* renamed from: c */
    public abstract <T> T mo10021c(Class<T> cls);
}
