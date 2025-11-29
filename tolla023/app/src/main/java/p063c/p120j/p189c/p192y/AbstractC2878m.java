package p063c.p120j.p189c.p192y;

import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/* renamed from: c.j.c.y.m */
/* loaded from: classes.dex */
public abstract class AbstractC2878m {

    /* renamed from: c.j.c.y.m$a */
    /* loaded from: classes.dex */
    static class C2879a extends AbstractC2878m {

        /* renamed from: a */
        final /* synthetic */ Method f12342a;

        /* renamed from: b */
        final /* synthetic */ Object f12343b;

        C2879a(Method method, Object obj) {
            this.f12342a = method;
            this.f12343b = obj;
        }

        @Override // p063c.p120j.p189c.p192y.AbstractC2878m
        /* renamed from: c */
        public <T> T mo16916c(Class<T> cls) {
            AbstractC2878m.m16918a(cls);
            return (T) this.f12342a.invoke(this.f12343b, cls);
        }
    }

    /* renamed from: c.j.c.y.m$b */
    /* loaded from: classes.dex */
    static class C2880b extends AbstractC2878m {

        /* renamed from: a */
        final /* synthetic */ Method f12344a;

        /* renamed from: b */
        final /* synthetic */ int f12345b;

        C2880b(Method method, int i) {
            this.f12344a = method;
            this.f12345b = i;
        }

        @Override // p063c.p120j.p189c.p192y.AbstractC2878m
        /* renamed from: c */
        public <T> T mo16916c(Class<T> cls) {
            AbstractC2878m.m16918a(cls);
            return (T) this.f12344a.invoke(null, cls, Integer.valueOf(this.f12345b));
        }
    }

    /* renamed from: c.j.c.y.m$c */
    /* loaded from: classes.dex */
    static class C2881c extends AbstractC2878m {

        /* renamed from: a */
        final /* synthetic */ Method f12346a;

        C2881c(Method method) {
            this.f12346a = method;
        }

        @Override // p063c.p120j.p189c.p192y.AbstractC2878m
        /* renamed from: c */
        public <T> T mo16916c(Class<T> cls) {
            AbstractC2878m.m16918a(cls);
            return (T) this.f12346a.invoke(null, cls, Object.class);
        }
    }

    /* renamed from: c.j.c.y.m$d */
    /* loaded from: classes.dex */
    static class C2882d extends AbstractC2878m {
        C2882d() {
        }

        @Override // p063c.p120j.p189c.p192y.AbstractC2878m
        /* renamed from: c */
        public <T> T mo16916c(Class<T> cls) {
            throw new UnsupportedOperationException("Cannot allocate " + cls);
        }
    }

    /* renamed from: a */
    static void m16918a(Class<?> cls) {
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            throw new UnsupportedOperationException("Interface can't be instantiated! Interface name: " + cls.getName());
        } else if (!Modifier.isAbstract(modifiers)) {
        } else {
            throw new UnsupportedOperationException("Abstract class can't be instantiated! Class name: " + cls.getName());
        }
    }

    /* renamed from: b */
    public static AbstractC2878m m16917b() {
        try {
            Class<?> cls = Class.forName("sun.misc.Unsafe");
            Field declaredField = cls.getDeclaredField("theUnsafe");
            declaredField.setAccessible(true);
            return new C2879a(cls.getMethod("allocateInstance", Class.class), declaredField.get(null));
        } catch (Exception unused) {
            try {
                try {
                    Method declaredMethod = ObjectStreamClass.class.getDeclaredMethod("getConstructorId", Class.class);
                    declaredMethod.setAccessible(true);
                    int intValue = ((Integer) declaredMethod.invoke(null, Object.class)).intValue();
                    Method declaredMethod2 = ObjectStreamClass.class.getDeclaredMethod("newInstance", Class.class, Integer.TYPE);
                    declaredMethod2.setAccessible(true);
                    return new C2880b(declaredMethod2, intValue);
                } catch (Exception unused2) {
                    return new C2882d();
                }
            } catch (Exception unused3) {
                Method declaredMethod3 = ObjectInputStream.class.getDeclaredMethod("newInstance", Class.class, Class.class);
                declaredMethod3.setAccessible(true);
                return new C2881c(declaredMethod3);
            }
        }
    }

    /* renamed from: c */
    public abstract <T> T mo16916c(Class<T> cls);
}
