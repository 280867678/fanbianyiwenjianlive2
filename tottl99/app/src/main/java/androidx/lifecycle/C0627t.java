package androidx.lifecycle;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;

/* renamed from: androidx.lifecycle.t */
/* loaded from: classes.dex */
public class C0627t {

    /* renamed from: a */
    private final AbstractC0629b f3355a;

    /* renamed from: b */
    private final C0633u f3356b;

    /* renamed from: androidx.lifecycle.t$a */
    /* loaded from: classes.dex */
    public static class C0628a extends C0631d {

        /* renamed from: a */
        private static C0628a f3357a;

        /* renamed from: b */
        private Application f3358b;

        public C0628a(Application application) {
            this.f3358b = application;
        }

        /* renamed from: b */
        public static C0628a m3325b(Application application) {
            if (f3357a == null) {
                f3357a = new C0628a(application);
            }
            return f3357a;
        }

        @Override // androidx.lifecycle.C0627t.C0631d, androidx.lifecycle.C0627t.AbstractC0629b
        /* renamed from: a */
        public <T extends AbstractC0626s> T mo3413a(Class<T> cls) {
            if (C0599a.class.isAssignableFrom(cls)) {
                try {
                    return cls.getConstructor(Application.class).newInstance(this.f3358b);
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
            return (T) super.mo3413a(cls);
        }
    }

    /* renamed from: androidx.lifecycle.t$b */
    /* loaded from: classes.dex */
    public interface AbstractC0629b {
        /* renamed from: a */
        <T extends AbstractC0626s> T mo3413a(Class<T> cls);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.lifecycle.t$c */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0630c extends C0632e implements AbstractC0629b {
        /* renamed from: a */
        public <T extends AbstractC0626s> T mo3413a(Class<T> cls) {
            throw new UnsupportedOperationException("create(String, Class<?>) must be called on implementaions of KeyedFactory");
        }

        /* renamed from: c */
        public abstract <T extends AbstractC0626s> T mo3613c(String str, Class<T> cls);
    }

    /* renamed from: androidx.lifecycle.t$d */
    /* loaded from: classes.dex */
    public static class C0631d implements AbstractC0629b {
        @Override // androidx.lifecycle.C0627t.AbstractC0629b
        /* renamed from: a */
        public <T extends AbstractC0626s> T mo3413a(Class<T> cls) {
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
    public static class C0632e {
        C0632e() {
        }

        /* renamed from: b */
        void mo3612b(AbstractC0626s abstractC0626s) {
        }
    }

    public C0627t(C0633u c0633u, AbstractC0629b abstractC0629b) {
        this.f3355a = abstractC0629b;
        this.f3356b = c0633u;
    }

    /* renamed from: a */
    public <T extends AbstractC0626s> T mo3617a(Class<T> cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return (T) mo3618b("androidx.lifecycle.ViewModelProvider.DefaultKey:" + canonicalName, cls);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    /* renamed from: b */
    public <T extends AbstractC0626s> T mo3618b(String str, Class<T> cls) {
        T t = (T) this.f3356b.mo3620b(str);
        if (cls.isInstance(t)) {
            AbstractC0629b abstractC0629b = this.f3355a;
            if (abstractC0629b instanceof C0632e) {
                ((C0632e) abstractC0629b).mo3612b(t);
            }
            return t;
        }
        AbstractC0629b abstractC0629b2 = this.f3355a;
        T t2 = abstractC0629b2 instanceof AbstractC0630c ? (T) ((AbstractC0630c) abstractC0629b2).mo3613c(str, cls) : (T) abstractC0629b2.mo3413a(cls);
        this.f3356b.mo3622d(str, t2);
        return t2;
    }
}
