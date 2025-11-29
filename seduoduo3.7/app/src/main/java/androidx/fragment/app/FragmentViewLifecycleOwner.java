package androidx.fragment.app;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.savedstate.SavedStateRegistry;
import androidx.savedstate.SavedStateRegistryController;
import androidx.savedstate.SavedStateRegistryOwner;

/* loaded from: classes.dex */
public class FragmentViewLifecycleOwner implements HasDefaultViewModelProviderFactory, SavedStateRegistryOwner, ViewModelStoreOwner {

    /* renamed from: a */
    public final Fragment f4523a;

    /* renamed from: b */
    public final ViewModelStore f4524b;

    /* renamed from: c */
    public LifecycleRegistry f4525c = null;

    /* renamed from: d */
    public SavedStateRegistryController f4526d = null;

    public FragmentViewLifecycleOwner(@NonNull Fragment fragment, @NonNull ViewModelStore viewModelStore) {
        this.f4523a = fragment;
        this.f4524b = viewModelStore;
    }

    /* renamed from: a */
    public void m38321a() {
        if (this.f4525c == null) {
            this.f4525c = new LifecycleRegistry(this);
            this.f4526d = SavedStateRegistryController.m36795a(this);
        }
    }

    /* renamed from: b */
    public boolean m38317b() {
        return this.f4525c != null;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    @NonNull
    public Lifecycle getLifecycle() {
        m38321a();
        return this.f4525c;
    }

    @Override // androidx.savedstate.SavedStateRegistryOwner
    @NonNull
    public SavedStateRegistry getSavedStateRegistry() {
        m38321a();
        return this.f4526d.m36797a();
    }

    @Override // androidx.lifecycle.ViewModelStoreOwner
    @NonNull
    public ViewModelStore getViewModelStore() {
        m38321a();
        return this.f4524b;
    }

    /* renamed from: b */
    public void m38316b(@NonNull Bundle bundle) {
        this.f4526d.m36794b(bundle);
    }

    /* renamed from: a */
    public void m38318a(@NonNull Lifecycle.State state) {
        this.f4525c.m38231d(state);
    }

    /* renamed from: a */
    public void m38319a(@NonNull Lifecycle.Event event) {
        this.f4525c.m38245a(event);
    }

    /* renamed from: a */
    public void m38320a(@Nullable Bundle bundle) {
        this.f4526d.m36796a(bundle);
    }
}
