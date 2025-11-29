package androidx.lifecycle;

import android.app.Application;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import java.lang.reflect.InvocationTargetException;

/* renamed from: androidx.lifecycle.x */
/* loaded from: classes.dex */
public class ViewModelProvider {

    /* renamed from: a */
    private static final String f5579a = "androidx.lifecycle.ViewModelProvider.DefaultKey";

    /* renamed from: b */
    private final AbstractC0698b f5580b;

    /* renamed from: c */
    private final ViewModelStore f5581c;

    /* compiled from: ViewModelProvider.java */
    /* renamed from: androidx.lifecycle.x$b */
    /* loaded from: classes.dex */
    public interface AbstractC0698b {
        @NonNull
        /* renamed from: a */
        <T extends ViewModel> T mo33370a(@NonNull Class<T> cls);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ViewModelProvider.java */
    /* renamed from: androidx.lifecycle.x$c */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0699c implements AbstractC0698b {
        @NonNull
        /* renamed from: a */
        public abstract <T extends ViewModel> T m33416a(@NonNull String str, @NonNull Class<T> cls);

        AbstractC0699c() {
        }

        @Override // androidx.lifecycle.ViewModelProvider.AbstractC0698b
        @NonNull
        /* renamed from: a */
        public <T extends ViewModel> T mo33370a(@NonNull Class<T> cls) {
            throw new UnsupportedOperationException("create(String, Class<?>) must be called on implementaions of KeyedFactory");
        }
    }

    public ViewModelProvider(@NonNull ViewModelStoreOwner aaVar, @NonNull AbstractC0698b bVar) {
        this(aaVar.getViewModelStore(), bVar);
    }

    public ViewModelProvider(@NonNull ViewModelStore zVar, @NonNull AbstractC0698b bVar) {
        this.f5580b = bVar;
        this.f5581c = zVar;
    }

    @NonNull
    @MainThread
    /* renamed from: a */
    public <T extends ViewModel> T m33419a(@NonNull Class<T> cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return (T) m33418a("androidx.lifecycle.ViewModelProvider.DefaultKey:" + canonicalName, cls);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @NonNull
    @MainThread
    /* renamed from: a */
    public <T extends ViewModel> T m33418a(@NonNull String str, @NonNull Class<T> cls) {
        T t;
        T t2 = (T) this.f5581c.m33408a(str);
        if (cls.isInstance(t2)) {
            return t2;
        }
        AbstractC0698b bVar = this.f5580b;
        if (bVar instanceof AbstractC0699c) {
            t = (T) ((AbstractC0699c) bVar).m33416a(str, cls);
        } else {
            t = (T) bVar.mo33370a(cls);
        }
        this.f5581c.m33407a(str, t);
        return t;
    }

    /* compiled from: ViewModelProvider.java */
    /* renamed from: androidx.lifecycle.x$d */
    /* loaded from: classes.dex */
    public static class C0700d implements AbstractC0698b {
        @Override // androidx.lifecycle.ViewModelProvider.AbstractC0698b
        @NonNull
        /* renamed from: a */
        public <T extends ViewModel> T mo33370a(@NonNull Class<T> cls) {
            try {
                return cls.newInstance();
            } catch (IllegalAccessException e) {
                throw new RuntimeException("Cannot create an instance of " + cls, e);
            } catch (InstantiationException e2) {
                throw new RuntimeException("Cannot create an instance of " + cls, e2);
            }
        }
    }

    /* compiled from: ViewModelProvider.java */
    /* renamed from: androidx.lifecycle.x$a */
    /* loaded from: classes.dex */
    public static class C0697a extends C0700d {

        /* renamed from: a */
        private static C0697a f5582a;

        /* renamed from: b */
        private Application f5583b;

        @NonNull
        /* renamed from: a */
        public static C0697a m33417a(@NonNull Application application) {
            if (f5582a == null) {
                f5582a = new C0697a(application);
            }
            return f5582a;
        }

        public C0697a(@NonNull Application application) {
            this.f5583b = application;
        }

        @Override // androidx.lifecycle.ViewModelProvider.C0700d, androidx.lifecycle.ViewModelProvider.AbstractC0698b
        @NonNull
        /* renamed from: a */
        public <T extends ViewModel> T mo33370a(@NonNull Class<T> cls) {
            if (!AndroidViewModel.class.isAssignableFrom(cls)) {
                return (T) super.mo33370a(cls);
            }
            try {
                return cls.getConstructor(Application.class).newInstance(this.f5583b);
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
