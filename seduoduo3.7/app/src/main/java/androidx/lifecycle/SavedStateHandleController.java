package androidx.lifecycle;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.savedstate.SavedStateRegistry;
import androidx.savedstate.SavedStateRegistryOwner;

/* loaded from: classes.dex */
public final class SavedStateHandleController implements LifecycleEventObserver {

    /* renamed from: a */
    public final String f4660a;

    /* renamed from: b */
    public boolean f4661b = false;

    /* renamed from: c */
    public final SavedStateHandle f4662c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class OnRecreation implements SavedStateRegistry.AutoRecreated {
        @Override // androidx.savedstate.SavedStateRegistry.AutoRecreated
        /* renamed from: a */
        public void mo36799a(@NonNull SavedStateRegistryOwner savedStateRegistryOwner) {
            if (savedStateRegistryOwner instanceof ViewModelStoreOwner) {
                ViewModelStore viewModelStore = ((ViewModelStoreOwner) savedStateRegistryOwner).getViewModelStore();
                SavedStateRegistry savedStateRegistry = savedStateRegistryOwner.getSavedStateRegistry();
                for (String str : viewModelStore.m38173b()) {
                    SavedStateHandleController.m38192a(viewModelStore.m38175a(str), savedStateRegistry, savedStateRegistryOwner.getLifecycle());
                }
                if (!viewModelStore.m38173b().isEmpty()) {
                    savedStateRegistry.m36802a(OnRecreation.class);
                    return;
                }
                return;
            }
            throw new IllegalStateException("Internal error: OnRecreation should be registered only on componentsthat implement ViewModelStoreOwner");
        }
    }

    public SavedStateHandleController(String str, SavedStateHandle savedStateHandle) {
        this.f4660a = str;
        this.f4662c = savedStateHandle;
    }

    /* renamed from: a */
    public void m38191a(SavedStateRegistry savedStateRegistry, Lifecycle lifecycle) {
        if (!this.f4661b) {
            this.f4661b = true;
            lifecycle.mo38242a(this);
            savedStateRegistry.m36800a(this.f4660a, this.f4662c.m38197a());
            return;
        }
        throw new IllegalStateException("Already attached to lifecycleOwner");
    }

    /* renamed from: b */
    public boolean m38189b() {
        return this.f4661b;
    }

    /* renamed from: b */
    public static void m38188b(final SavedStateRegistry savedStateRegistry, final Lifecycle lifecycle) {
        Lifecycle.State a = lifecycle.mo38246a();
        if (a == Lifecycle.State.INITIALIZED || a.m38247a(Lifecycle.State.STARTED)) {
            savedStateRegistry.m36802a(OnRecreation.class);
        } else {
            lifecycle.mo38242a(new LifecycleEventObserver() { // from class: androidx.lifecycle.SavedStateHandleController.1
                @Override // androidx.lifecycle.LifecycleEventObserver
                /* renamed from: a */
                public void mo36196a(@NonNull LifecycleOwner lifecycleOwner, @NonNull Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_START) {
                        Lifecycle.this.mo38237b(this);
                        savedStateRegistry.m36802a(OnRecreation.class);
                    }
                }
            });
        }
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    /* renamed from: a */
    public void mo36196a(@NonNull LifecycleOwner lifecycleOwner, @NonNull Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            this.f4661b = false;
            lifecycleOwner.getLifecycle().mo38237b(this);
        }
    }

    /* renamed from: a */
    public SavedStateHandle m38193a() {
        return this.f4662c;
    }

    /* renamed from: a */
    public static SavedStateHandleController m38190a(SavedStateRegistry savedStateRegistry, Lifecycle lifecycle, String str, Bundle bundle) {
        SavedStateHandleController savedStateHandleController = new SavedStateHandleController(str, SavedStateHandle.m38196a(savedStateRegistry.m36801a(str), bundle));
        savedStateHandleController.m38191a(savedStateRegistry, lifecycle);
        m38188b(savedStateRegistry, lifecycle);
        return savedStateHandleController;
    }

    /* renamed from: a */
    public static void m38192a(ViewModel viewModel, SavedStateRegistry savedStateRegistry, Lifecycle lifecycle) {
        SavedStateHandleController savedStateHandleController = (SavedStateHandleController) viewModel.m38184a("androidx.lifecycle.savedstate.vm.tag");
        if (savedStateHandleController != null && !savedStateHandleController.m38189b()) {
            savedStateHandleController.m38191a(savedStateRegistry, lifecycle);
            m38188b(savedStateRegistry, lifecycle);
        }
    }
}
