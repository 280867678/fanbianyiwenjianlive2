package androidx.savedstate;

import android.os.Bundle;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;

/* loaded from: classes.dex */
public final class SavedStateRegistryController {

    /* renamed from: a */
    public final SavedStateRegistryOwner f5768a;

    /* renamed from: b */
    public final SavedStateRegistry f5769b = new SavedStateRegistry();

    public SavedStateRegistryController(SavedStateRegistryOwner savedStateRegistryOwner) {
        this.f5768a = savedStateRegistryOwner;
    }

    @NonNull
    /* renamed from: a */
    public SavedStateRegistry m36797a() {
        return this.f5769b;
    }

    @MainThread
    /* renamed from: b */
    public void m36794b(@NonNull Bundle bundle) {
        this.f5769b.m36804a(bundle);
    }

    @MainThread
    /* renamed from: a */
    public void m36796a(@Nullable Bundle bundle) {
        Lifecycle lifecycle = this.f5768a.getLifecycle();
        if (lifecycle.mo38246a() == Lifecycle.State.INITIALIZED) {
            lifecycle.mo38242a(new Recreator(this.f5768a));
            this.f5769b.m36803a(lifecycle, bundle);
            return;
        }
        throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
    }

    @NonNull
    /* renamed from: a */
    public static SavedStateRegistryController m36795a(@NonNull SavedStateRegistryOwner savedStateRegistryOwner) {
        return new SavedStateRegistryController(savedStateRegistryOwner);
    }
}
