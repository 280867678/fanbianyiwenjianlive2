package androidx.lifecycle;

import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;

/* loaded from: classes.dex */
public class SingleGeneratedAdapterObserver implements LifecycleEventObserver {

    /* renamed from: a */
    public final GeneratedAdapter f4672a;

    public SingleGeneratedAdapterObserver(GeneratedAdapter generatedAdapter) {
        this.f4672a = generatedAdapter;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    /* renamed from: a */
    public void mo36196a(@NonNull LifecycleOwner lifecycleOwner, @NonNull Lifecycle.Event event) {
        this.f4672a.m38251a(lifecycleOwner, event, false, null);
        this.f4672a.m38251a(lifecycleOwner, event, true, null);
    }
}
