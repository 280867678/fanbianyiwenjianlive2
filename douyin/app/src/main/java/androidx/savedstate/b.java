package androidx.savedstate;

import android.os.Bundle;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;

/* compiled from: SavedStateRegistryController.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private final c f1942a;

    /* renamed from: b  reason: collision with root package name */
    private final SavedStateRegistry f1943b = new SavedStateRegistry();

    private b(c cVar) {
        this.f1942a = cVar;
    }

    @NonNull
    public SavedStateRegistry a() {
        return this.f1943b;
    }

    @MainThread
    public void b(@NonNull Bundle bundle) {
        this.f1943b.a(bundle);
    }

    @MainThread
    public void a(@Nullable Bundle bundle) {
        Lifecycle lifecycle = this.f1942a.getLifecycle();
        if (lifecycle.a() == Lifecycle.State.INITIALIZED) {
            lifecycle.a(new Recreator(this.f1942a));
            this.f1943b.a(lifecycle, bundle);
            return;
        }
        throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
    }

    @NonNull
    public static b a(@NonNull c cVar) {
        return new b(cVar);
    }
}
