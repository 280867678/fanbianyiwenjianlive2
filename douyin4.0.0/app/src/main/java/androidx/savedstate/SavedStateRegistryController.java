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
    private final SavedStateRegistryOwner f8340a;

    /* renamed from: b */
    private final SavedStateRegistry f8341b = new SavedStateRegistry();

    private SavedStateRegistryController(SavedStateRegistryOwner dVar) {
        this.f8340a = dVar;
    }

    @NonNull
    /* renamed from: a */
    public SavedStateRegistry m35845a() {
        return this.f8341b;
    }

    @MainThread
    /* renamed from: a */
    public void m35844a(@Nullable Bundle bundle) {
        Lifecycle lifecycle = this.f8340a.getLifecycle();
        if (lifecycle.mo37159a() == Lifecycle.State.INITIALIZED) {
            lifecycle.mo37155a(new Recreator(this.f8340a));
            this.f8341b.m35852a(lifecycle, bundle);
            return;
        }
        throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
    }

    @MainThread
    /* renamed from: b */
    public void m35842b(@NonNull Bundle bundle) {
        this.f8341b.m35853a(bundle);
    }

    @NonNull
    /* renamed from: a */
    public static SavedStateRegistryController m35843a(@NonNull SavedStateRegistryOwner dVar) {
        return new SavedStateRegistryController(dVar);
    }
}
