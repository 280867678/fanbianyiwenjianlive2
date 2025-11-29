package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class SingleGeneratedAdapterObserver implements LifecycleEventObserver {

    /* renamed from: a */
    private final GeneratedAdapter f5516a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public SingleGeneratedAdapterObserver(GeneratedAdapter fVar) {
        this.f5516a = fVar;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    /* renamed from: a */
    public void mo31869a(LifecycleOwner kVar, Lifecycle.Event event) {
        this.f5516a.m33480a(kVar, event, false, null);
        this.f5516a.m33480a(kVar, event, true, null);
    }
}
