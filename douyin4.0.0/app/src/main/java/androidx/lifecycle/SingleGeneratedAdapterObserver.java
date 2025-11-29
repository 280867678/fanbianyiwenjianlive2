package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class SingleGeneratedAdapterObserver implements LifecycleEventObserver {

    /* renamed from: a */
    private final GeneratedAdapter f6971a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public SingleGeneratedAdapterObserver(GeneratedAdapter eVar) {
        this.f6971a = eVar;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner iVar, Lifecycle.Event event) {
        this.f6971a.m37160a(iVar, event, false, null);
        this.f6971a.m37160a(iVar, event, true, null);
    }
}
