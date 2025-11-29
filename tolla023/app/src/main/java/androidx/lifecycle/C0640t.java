package androidx.lifecycle;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;

/* renamed from: androidx.lifecycle.t */
/* loaded from: classes.dex */
public class C0640t {

    /* renamed from: a */
    private final AbstractC0642b f3356a;

    /* renamed from: b */
    private final C0646u f3357b;

    /* renamed from: androidx.lifecycle.t$a */
    /* loaded from: classes.dex */
    public static class C0641a extends C0644d {

        /* renamed from: a */
        private static C0641a f3358a;

        /* renamed from: b */
        private Application f3359b;

        public C0641a(Application application) {
            this.f3359b = application;
        }

        /* renamed from: b */
        public static C0641a m24952b(Application application) {
            if (f3358a == null) {
                f3358a = new C0641a(application);
            }
            return f3358a;
        }

        @Override // androidx.lifecycle.C0640t.C0644d, androidx.lifecycle.C0640t.AbstractC0642b
        /* renamed from: a */
        public <T extends AbstractC0639s> T mo22249a(Class<T> cls) {
            if (C0612a.class.isAssignableFrom(cls)) {
                try {
                    return cls.getConstructor(Application.class).newInstance(this.f3359b);
                } catch (IllegalAccessException e) {
                    throw new RuntimeException("Cannot create an instance of " + cls, e);
                } catch (InstantiationException e2) {
                    throw new RuntimeException("Cannot create an instance of " + cls, e2);
                } catch (NoSuchMethodException e3) {
                    throw new RuntimeException("Cannot create an instance of " + cls, e3);
                } catch (InvocationTargetException e4) {
                    throw new RuntimeException("Cannot create an instance of " + cls, e4);
                }
            }
            return (T) super.mo22249a(cls);
        }
    }

    /* renamed from: androidx.lifecycle.t$b */
    /* loaded from: classes.dex */
    public interface AbstractC0642b {
        /* renamed from: a */
        <T extends AbstractC0639s> T mo22249a(Class<T> cls);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.lifecycle.t$c */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0643c extends C0645e implements AbstractC0642b {
        /* renamed from: a */
        public <T extends AbstractC0639s> T mo22249a(Class<T> cls) {
            throw new UnsupportedOperationException("create(String, Class<?>) must be called on implementaions of KeyedFactory");
        }

        /* renamed from: c */
        public abstract <T extends AbstractC0639s> T mo24951c(String str, Class<T> cls);
    }

    /* renamed from: androidx.lifecycle.t$d */
    /* loaded from: classes.dex */
    public static class C0644d implements AbstractC0642b {
        @Override // androidx.lifecycle.C0640t.AbstractC0642b
        /* renamed from: a */
        public <T extends AbstractC0639s> T mo22249a(Class<T> cls) {
            try {
                return cls.newInstance();
            } catch (IllegalAccessException e) {
                throw new RuntimeException("Cannot create an instance of " + cls, e);
            } catch (InstantiationException e2) {
                throw new RuntimeException("Cannot create an instance of " + cls, e2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.lifecycle.t$e */
    /* loaded from: classes.dex */
    public static class C0645e {
        C0645e() {
        }

        /* renamed from: b */
        void mo24950b(AbstractC0639s abstractC0639s) {
        }
    }

    public C0640t(C0646u c0646u, AbstractC0642b abstractC0642b) {
        this.f3356a = abstractC0642b;
        this.f3357b = c0646u;
    }

    /* renamed from: a */
    public <T extends AbstractC0639s> T m24954a(Class<T> cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return (T) m24953b("androidx.lifecycle.ViewModelProvider.DefaultKey:" + canonicalName, cls);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    /* renamed from: b */
    public <T extends AbstractC0639s> T m24953b(String str, Class<T> cls) {
        T t = (T) this.f3357b.m24948b(str);
        if (cls.isInstance(t)) {
            AbstractC0642b abstractC0642b = this.f3356a;
            if (abstractC0642b instanceof C0645e) {
                ((C0645e) abstractC0642b).mo24950b(t);
            }
            return t;
        }
        AbstractC0642b abstractC0642b2 = this.f3356a;
        T t2 = abstractC0642b2 instanceof AbstractC0643c ? (T) ((AbstractC0643c) abstractC0642b2).mo24951c(str, cls) : (T) abstractC0642b2.mo22249a(cls);
        this.f3357b.m24946d(str, t2);
        return t2;
    }
}
