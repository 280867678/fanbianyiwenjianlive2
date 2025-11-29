package androidx.lifecycle;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.lifecycle.ViewModelProvider;
import androidx.savedstate.SavedStateRegistry;

/* loaded from: classes.dex */
public abstract class AbstractSavedStateViewModelFactory extends ViewModelProvider.KeyedFactory {

    /* renamed from: a */
    public final SavedStateRegistry f4588a;

    /* renamed from: b */
    public final Lifecycle f4589b;

    /* renamed from: c */
    public final Bundle f4590c;

    @Override // androidx.lifecycle.ViewModelProvider.KeyedFactory
    @NonNull
    /* renamed from: a */
    public final <T extends ViewModel> T mo38179a(@NonNull String str, @NonNull Class<T> cls) {
        SavedStateHandleController a = SavedStateHandleController.m38190a(this.f4588a, this.f4589b, str, this.f4590c);
        T t = (T) m38265a(str, cls, a.m38193a());
        t.m38183a("androidx.lifecycle.savedstate.vm.tag", a);
        return t;
    }

    @NonNull
    /* renamed from: a */
    public abstract <T extends ViewModel> T m38265a(@NonNull String str, @NonNull Class<T> cls, @NonNull SavedStateHandle savedStateHandle);

    @Override // androidx.lifecycle.ViewModelProvider.KeyedFactory, androidx.lifecycle.ViewModelProvider.Factory
    @NonNull
    /* renamed from: a */
    public final <T extends ViewModel> T mo38151a(@NonNull Class<T> cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return (T) mo38179a(canonicalName, cls);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @Override // androidx.lifecycle.ViewModelProvider.OnRequeryFactory
    /* renamed from: a */
    public void mo38177a(@NonNull ViewModel viewModel) {
        SavedStateHandleController.m38192a(viewModel, this.f4588a, this.f4589b);
    }
}
