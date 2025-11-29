package p063c.p118i.p187c.p190y;

import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/* renamed from: c.i.c.y.m */
/* loaded from: classes.dex */
public abstract class AbstractC2854m {

    /* renamed from: c.i.c.y.m$a */
    /* loaded from: classes.dex */
    static class C2855a extends AbstractC2854m {

        /* renamed from: a */
        final /* synthetic */ Method f12314a;

        /* renamed from: b */
        final /* synthetic */ Object f12315b;

        C2855a(Method method, Object obj) {
            this.f12314a = method;
            this.f12315b = obj;
        }

        @Override // p063c.p118i.p187c.p190y.AbstractC2854m
        /* renamed from: c */
        public <T> T mo15909c(Class<T> cls) {
            AbstractC2854m.m15911a(cls);
            return (T) this.f12314a.invoke(this.f12315b, cls);
        }
    }

    /* renamed from: c.i.c.y.m$b */
    /* loaded from: classes.dex */
    static class C2856b extends AbstractC2854m {

        /* renamed from: a */
        final /* synthetic */ Method f12316a;

        /* renamed from: b */
        final /* synthetic */ int f12317b;

        C2856b(Method method, int i) {
            this.f12316a = method;
            this.f12317b = i;
        }

        @Override // p063c.p118i.p187c.p190y.AbstractC2854m
        /* renamed from: c */
        public <T> T mo15909c(Class<T> cls) {
            AbstractC2854m.m15911a(cls);
            return (T) this.f12316a.invoke(null, cls, Integer.valueOf(this.f12317b));
        }
    }

    /* renamed from: c.i.c.y.m$c */
    /* loaded from: classes.dex */
    static class C2857c extends AbstractC2854m {

        /* renamed from: a */
        final /* synthetic */ Method f12318a;

        C2857c(Method method) {
            this.f12318a = method;
        }

        @Override // p063c.p118i.p187c.p190y.AbstractC2854m
        /* renamed from: c */
        public <T> T mo15909c(Class<T> cls) {
            AbstractC2854m.m15911a(cls);
            return (T) this.f12318a.invoke(null, cls, Object.class);
        }
    }

    /* renamed from: c.i.c.y.m$d */
    /* loaded from: classes.dex */
    static class C2858d extends AbstractC2854m {
        C2858d() {
        }

        @Override // p063c.p118i.p187c.p190y.AbstractC2854m
        /* renamed from: c */
        public <T> T mo15909c(Class<T> cls) {
            throw new UnsupportedOperationException("Cannot allocate " + cls);
        }
    }

    /* renamed from: a */
    static void m15911a(Class<?> cls) {
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            throw new UnsupportedOperationException("Interface can't be instantiated! Interface name: " + cls.getName());
        } else if (!Modifier.isAbstract(modifiers)) {
        } else {
            throw new UnsupportedOperationException("Abstract class can't be instantiated! Class name: " + cls.getName());
        }
    }

    /* renamed from: b */
    public static AbstractC2854m m15910b() {
        try {
            Class<?> cls = Class.forName("sun.misc.Unsafe");
            Field declaredField = cls.getDeclaredField("theUnsafe");
            declaredField.setAccessible(true);
            return new C2855a(cls.getMethod("allocateInstance", Class.class), declaredField.get(null));
        } catch (Exception unused) {
            try {
                try {
                    Method declaredMethod = ObjectStreamClass.class.getDeclaredMethod("getConstructorId", Class.class);
                    declaredMethod.setAccessible(true);
                    int intValue = ((Integer) declaredMethod.invoke(null, Object.class)).intValue();
                    Method declaredMethod2 = ObjectStreamClass.class.getDeclaredMethod("newInstance", Class.class, Integer.TYPE);
                    declaredMethod2.setAccessible(true);
                    return new C2856b(declaredMethod2, intValue);
                } catch (Exception unused2) {
                    return new C2858d();
                }
            } catch (Exception unused3) {
                Method declaredMethod3 = ObjectInputStream.class.getDeclaredMethod("newInstance", Class.class, Class.class);
                declaredMethod3.setAccessible(true);
                return new C2857c(declaredMethod3);
            }
        }
    }

    /* renamed from: c */
    public abstract <T> T mo15909c(Class<T> cls);
}
