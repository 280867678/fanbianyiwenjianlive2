package androidx.lifecycle;

import android.annotation.SuppressLint;
import android.app.Application;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProvider;
import androidx.savedstate.SavedStateRegistry;
import androidx.savedstate.SavedStateRegistryOwner;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class SavedStateViewModelFactory extends ViewModelProvider.KeyedFactory {

    /* renamed from: a */
    public static final Class<?>[] f4665a = {Application.class, SavedStateHandle.class};

    /* renamed from: b */
    public static final Class<?>[] f4666b = {SavedStateHandle.class};

    /* renamed from: c */
    public final Application f4667c;

    /* renamed from: d */
    public final ViewModelProvider.Factory f4668d;

    /* renamed from: e */
    public final Bundle f4669e;

    /* renamed from: f */
    public final Lifecycle f4670f;

    /* renamed from: g */
    public final SavedStateRegistry f4671g;

    @SuppressLint({"LambdaLast"})
    public SavedStateViewModelFactory(@Nullable Application application, @NonNull SavedStateRegistryOwner savedStateRegistryOwner, @Nullable Bundle bundle) {
        ViewModelProvider.Factory factory;
        this.f4671g = savedStateRegistryOwner.getSavedStateRegistry();
        this.f4670f = savedStateRegistryOwner.getLifecycle();
        this.f4669e = bundle;
        this.f4667c = application;
        if (application != null) {
            factory = ViewModelProvider.AndroidViewModelFactory.m38180a(application);
        } else {
            factory = ViewModelProvider.NewInstanceFactory.m38178a();
        }
        this.f4668d = factory;
    }

    @Override // androidx.lifecycle.ViewModelProvider.KeyedFactory
    @NonNull
    /* renamed from: a */
    public <T extends ViewModel> T mo38179a(@NonNull String str, @NonNull Class<T> cls) {
        Constructor constructor;
        T t;
        boolean isAssignableFrom = AndroidViewModel.class.isAssignableFrom(cls);
        if (!isAssignableFrom || this.f4667c == null) {
            constructor = m38187a(cls, f4666b);
        } else {
            constructor = m38187a(cls, f4665a);
        }
        if (constructor == null) {
            return (T) this.f4668d.mo38151a(cls);
        }
        SavedStateHandleController a = SavedStateHandleController.m38190a(this.f4671g, this.f4670f, str, this.f4669e);
        if (isAssignableFrom) {
            try {
                if (this.f4667c != null) {
                    t = (T) constructor.newInstance(this.f4667c, a.m38193a());
                    t.m38183a("androidx.lifecycle.savedstate.vm.tag", a);
                    return t;
                }
            } catch (IllegalAccessException e) {
                throw new RuntimeException("Failed to access " + cls, e);
            } catch (InstantiationException e2) {
                throw new RuntimeException("A " + cls + " cannot be instantiated.", e2);
            } catch (InvocationTargetException e3) {
                throw new RuntimeException("An exception happened in constructor of " + cls, e3.getCause());
            }
        }
        t = (T) constructor.newInstance(a.m38193a());
        t.m38183a("androidx.lifecycle.savedstate.vm.tag", a);
        return t;
    }

    @Override // androidx.lifecycle.ViewModelProvider.KeyedFactory, androidx.lifecycle.ViewModelProvider.Factory
    @NonNull
    /* renamed from: a */
    public <T extends ViewModel> T mo38151a(@NonNull Class<T> cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return (T) mo38179a(canonicalName, cls);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    /* renamed from: a */
    public static <T> Constructor<T> m38187a(Class<T> cls, Class<?>[] clsArr) {
        for (Constructor<?> constructor : cls.getConstructors()) {
            Constructor<T> constructor2 = (Constructor<T>) constructor;
            if (Arrays.equals(clsArr, constructor2.getParameterTypes())) {
                return constructor2;
            }
        }
        return null;
    }

    @Override // androidx.lifecycle.ViewModelProvider.OnRequeryFactory
    /* renamed from: a */
    public void mo38177a(@NonNull ViewModel viewModel) {
        SavedStateHandleController.m38192a(viewModel, this.f4671g, this.f4670f);
    }
}
