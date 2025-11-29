package tencent.p304j1;

import android.os.Bundle;
import androidx.savedstate.Recreator;
import java.util.Map;
import java.util.Objects;
import tencent.p052b1.Lifecycle;
import tencent.p052b1.LifecycleEventObserver;
import tencent.p052b1.LifecycleOwner;
import tencent.p052b1.LifecycleRegistry;
import tencent.p304j1.SavedStateRegistry;
import tencent.p550r.SafeIterableMap;

/* renamed from: tencent.j1.b */
/* loaded from: classes.dex */
public final class SavedStateRegistryController {

    /* renamed from: a */
    public final SavedStateRegistryOwner f11150a;

    /* renamed from: b */
    public final SavedStateRegistry f11151b = new SavedStateRegistry();

    public SavedStateRegistryController(SavedStateRegistryOwner cVar) {
        this.f11150a = cVar;
    }

    /* renamed from: a */
    public void m7953a(Bundle bundle) {
        Lifecycle e = this.f11150a.mo839e();
        if (((LifecycleRegistry) e).f5703b == Lifecycle.EnumC0984b.INITIALIZED) {
            e.mo9812a(new Recreator(this.f11150a));
            final SavedStateRegistry aVar = this.f11151b;
            if (!aVar.f11147c) {
                if (bundle != null) {
                    aVar.f11146b = bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
                }
                e.mo9812a(new LifecycleEventObserver() { // from class: androidx.savedstate.SavedStateRegistry$1
                    @Override // tencent.p052b1.LifecycleEventObserver
                    public void onStateChanged(LifecycleOwner gVar, Lifecycle.EnumC0983a aVar2) {
                        if (aVar2 == Lifecycle.EnumC0983a.ON_START) {
                            SavedStateRegistry.this.f11149e = true;
                        } else if (aVar2 == Lifecycle.EnumC0983a.ON_STOP) {
                            SavedStateRegistry.this.f11149e = false;
                        }
                    }
                });
                aVar.f11147c = true;
                return;
            }
            throw new IllegalStateException("SavedStateRegistry was already restored.");
        }
        throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
    }

    /* renamed from: b */
    public void m7952b(Bundle bundle) {
        SavedStateRegistry aVar = this.f11151b;
        Objects.requireNonNull(aVar);
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = aVar.f11146b;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        SafeIterableMap<String, SavedStateRegistry.AbstractC2532b>.C4721d g = aVar.f11145a.m4466g();
        while (g.hasNext()) {
            Map.Entry entry = (Map.Entry) g.next();
            bundle2.putBundle((String) entry.getKey(), ((SavedStateRegistry.AbstractC2532b) entry.getValue()).saveState());
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
    }
}
