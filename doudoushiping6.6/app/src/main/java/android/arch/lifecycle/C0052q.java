package android.arch.lifecycle;

import android.app.Application;
import android.support.annotation.AbstractC0205ac;
import android.support.annotation.AbstractC0208af;
import java.lang.reflect.InvocationTargetException;

/* renamed from: android.arch.lifecycle.q */
/* loaded from: classes3.dex */
public class C0052q {

    /* renamed from: a */
    private static final String f105a = "android.arch.lifecycle.ViewModelProvider.DefaultKey";

    /* renamed from: b */
    private final AbstractC0054b f106b;

    /* renamed from: c */
    private final C0056r f107c;

    /* renamed from: android.arch.lifecycle.q$b */
    /* loaded from: classes3.dex */
    public interface AbstractC0054b {
        @AbstractC0208af
        <T extends AbstractC0051p> T create(@AbstractC0208af Class<T> cls);
    }

    public C0052q(@AbstractC0208af AbstractC0057s sVar, @AbstractC0208af AbstractC0054b bVar) {
        this(sVar.getViewModelStore(), bVar);
    }

    public C0052q(@AbstractC0208af C0056r rVar, @AbstractC0208af AbstractC0054b bVar) {
        this.f106b = bVar;
        this.f107c = rVar;
    }

    @AbstractC0205ac
    @AbstractC0208af
    /* renamed from: a */
    public <T extends AbstractC0051p> T m72493a(@AbstractC0208af Class<T> cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return (T) m72492a("android.arch.lifecycle.ViewModelProvider.DefaultKey:" + canonicalName, cls);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @AbstractC0205ac
    @AbstractC0208af
    /* renamed from: a */
    public <T extends AbstractC0051p> T m72492a(@AbstractC0208af String str, @AbstractC0208af Class<T> cls) {
        T t = (T) this.f107c.m72489a(str);
        if (cls.isInstance(t)) {
            return t;
        }
        T t2 = (T) this.f106b.create(cls);
        this.f107c.m72488a(str, t2);
        return t2;
    }

    /* renamed from: android.arch.lifecycle.q$c */
    /* loaded from: classes3.dex */
    public static class C0055c implements AbstractC0054b {
        @Override // android.arch.lifecycle.C0052q.AbstractC0054b
        @AbstractC0208af
        public <T extends AbstractC0051p> T create(@AbstractC0208af Class<T> cls) {
            try {
                return cls.newInstance();
            } catch (IllegalAccessException e) {
                throw new RuntimeException("Cannot create an instance of " + cls, e);
            } catch (InstantiationException e2) {
                throw new RuntimeException("Cannot create an instance of " + cls, e2);
            }
        }
    }

    /* renamed from: android.arch.lifecycle.q$a */
    /* loaded from: classes3.dex */
    public static class C0053a extends C0055c {

        /* renamed from: a */
        private static C0053a f108a;

        /* renamed from: b */
        private Application f109b;

        @AbstractC0208af
        /* renamed from: a */
        public static C0053a m72491a(@AbstractC0208af Application application) {
            if (f108a == null) {
                f108a = new C0053a(application);
            }
            return f108a;
        }

        public C0053a(@AbstractC0208af Application application) {
            this.f109b = application;
        }

        @Override // android.arch.lifecycle.C0052q.C0055c, android.arch.lifecycle.C0052q.AbstractC0054b
        @AbstractC0208af
        public <T extends AbstractC0051p> T create(@AbstractC0208af Class<T> cls) {
            if (!AndroidViewModel.class.isAssignableFrom(cls)) {
                return (T) super.create(cls);
            }
            try {
                return cls.getConstructor(Application.class).newInstance(this.f109b);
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
    }
}
