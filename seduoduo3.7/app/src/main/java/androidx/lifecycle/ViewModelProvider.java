package androidx.lifecycle;

import android.app.Application;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public class ViewModelProvider {

    /* renamed from: a */
    public final Factory f4680a;

    /* renamed from: b */
    public final ViewModelStore f4681b;

    /* loaded from: classes.dex */
    public interface Factory {
        @NonNull
        /* renamed from: a */
        <T extends ViewModel> T mo38151a(@NonNull Class<T> cls);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static abstract class KeyedFactory extends OnRequeryFactory implements Factory {
        @NonNull
        /* renamed from: a */
        public <T extends ViewModel> T mo38151a(@NonNull Class<T> cls) {
            throw new UnsupportedOperationException("create(String, Class<?>) must be called on implementaions of KeyedFactory");
        }

        @NonNull
        /* renamed from: a */
        public abstract <T extends ViewModel> T mo38179a(@NonNull String str, @NonNull Class<T> cls);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class OnRequeryFactory {
        /* renamed from: a */
        public void mo38177a(@NonNull ViewModel viewModel) {
        }
    }

    public ViewModelProvider(@NonNull ViewModelStore viewModelStore, @NonNull Factory factory) {
        this.f4680a = factory;
        this.f4681b = viewModelStore;
    }

    @NonNull
    @MainThread
    /* renamed from: a */
    public <T extends ViewModel> T m38182a(@NonNull Class<T> cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return (T) m38181a("androidx.lifecycle.ViewModelProvider.DefaultKey:" + canonicalName, cls);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    /* loaded from: classes.dex */
    public static class AndroidViewModelFactory extends NewInstanceFactory {

        /* renamed from: b */
        public static AndroidViewModelFactory f4682b;

        /* renamed from: c */
        public Application f4683c;

        public AndroidViewModelFactory(@NonNull Application application) {
            this.f4683c = application;
        }

        @NonNull
        /* renamed from: a */
        public static AndroidViewModelFactory m38180a(@NonNull Application application) {
            if (f4682b == null) {
                f4682b = new AndroidViewModelFactory(application);
            }
            return f4682b;
        }

        @Override // androidx.lifecycle.ViewModelProvider.NewInstanceFactory, androidx.lifecycle.ViewModelProvider.Factory
        @NonNull
        /* renamed from: a */
        public <T extends ViewModel> T mo38151a(@NonNull Class<T> cls) {
            if (!AndroidViewModel.class.isAssignableFrom(cls)) {
                return (T) super.mo38151a(cls);
            }
            try {
                return cls.getConstructor(Application.class).newInstance(this.f4683c);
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

    /* loaded from: classes.dex */
    public static class NewInstanceFactory implements Factory {

        /* renamed from: a */
        public static NewInstanceFactory f4684a;

        @NonNull
        /* renamed from: a */
        public static NewInstanceFactory m38178a() {
            if (f4684a == null) {
                f4684a = new NewInstanceFactory();
            }
            return f4684a;
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        @NonNull
        /* renamed from: a */
        public <T extends ViewModel> T mo38151a(@NonNull Class<T> cls) {
            try {
                return cls.newInstance();
            } catch (IllegalAccessException e) {
                throw new RuntimeException("Cannot create an instance of " + cls, e);
            } catch (InstantiationException e2) {
                throw new RuntimeException("Cannot create an instance of " + cls, e2);
            }
        }
    }

    @NonNull
    @MainThread
    /* renamed from: a */
    public <T extends ViewModel> T m38181a(@NonNull String str, @NonNull Class<T> cls) {
        T t;
        T t2 = (T) this.f4681b.m38175a(str);
        if (cls.isInstance(t2)) {
            Factory factory = this.f4680a;
            if (factory instanceof OnRequeryFactory) {
                ((OnRequeryFactory) factory).mo38177a(t2);
            }
            return t2;
        }
        Factory factory2 = this.f4680a;
        if (factory2 instanceof KeyedFactory) {
            t = (T) ((KeyedFactory) factory2).mo38179a(str, cls);
        } else {
            t = (T) factory2.mo38151a(cls);
        }
        this.f4681b.m38174a(str, t);
        return t;
    }
}
