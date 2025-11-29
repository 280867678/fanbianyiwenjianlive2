package androidx.savedstate;

import android.os.Bundle;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;

/* renamed from: androidx.savedstate.c */
/* loaded from: classes.dex */
public final class SavedStateRegistryController {

    /* renamed from: a */
    private final SavedStateRegistryOwner f6954a;

    /* renamed from: b */
    private final SavedStateRegistry f6955b = new SavedStateRegistry();

    private SavedStateRegistryController(SavedStateRegistryOwner dVar) {
        this.f6954a = dVar;
    }

    @NonNull
    /* renamed from: a */
    public SavedStateRegistry m31859a() {
        return this.f6955b;
    }

    @MainThread
    /* renamed from: a */
    public void m31858a(@Nullable Bundle bundle) {
        Lifecycle lifecycle = this.f6954a.getLifecycle();
        if (lifecycle.mo33478a() == Lifecycle.State.INITIALIZED) {
            lifecycle.mo33474a(new Recreator(this.f6954a));
            this.f6955b.m31866a(lifecycle, bundle);
            return;
        }
        throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
    }

    @MainThread
    /* renamed from: b */
    public void m31856b(@NonNull Bundle bundle) {
        this.f6955b.m31867a(bundle);
    }

    @NonNull
    /* renamed from: a */
    public static SavedStateRegistryController m31857a(@NonNull SavedStateRegistryOwner dVar) {
        return new SavedStateRegistryController(dVar);
    }
}
