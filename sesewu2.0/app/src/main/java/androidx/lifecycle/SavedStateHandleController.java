package androidx.lifecycle;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import tencent.p052b1.Lifecycle;
import tencent.p052b1.LifecycleEventObserver;
import tencent.p052b1.LifecycleOwner;
import tencent.p052b1.LifecycleRegistry;
import tencent.p052b1.ViewModel;
import tencent.p052b1.ViewModelStore;
import tencent.p052b1.ViewModelStoreOwner;
import tencent.p304j1.SavedStateRegistry;
import tencent.p304j1.SavedStateRegistryOwner;

/* loaded from: classes.dex */
public final class SavedStateHandleController implements LifecycleEventObserver {

    /* renamed from: a */
    public boolean f962a;

    /* renamed from: androidx.lifecycle.SavedStateHandleController$1 */
    /* loaded from: classes.dex */
    public class C01381 implements LifecycleEventObserver {

        /* renamed from: a */
        public final /* synthetic */ Lifecycle f963a;

        /* renamed from: b */
        public final /* synthetic */ SavedStateRegistry f964b;

        @Override // tencent.p052b1.LifecycleEventObserver
        public void onStateChanged(LifecycleOwner gVar, Lifecycle.EnumC0983a aVar) {
            if (aVar == Lifecycle.EnumC0983a.ON_START) {
                LifecycleRegistry hVar = (LifecycleRegistry) this.f963a;
                hVar.m9809d("removeObserver");
                hVar.f5702a.mo4463j(this);
                this.f964b.m7955c(C0139a.class);
            }
        }
    }

    /* renamed from: androidx.lifecycle.SavedStateHandleController$a */
    /* loaded from: classes.dex */
    public static final class C0139a implements SavedStateRegistry.AbstractC2531a {
        @Override // tencent.p304j1.SavedStateRegistry.AbstractC2531a
        /* renamed from: a */
        public void mo7954a(SavedStateRegistryOwner cVar) {
            Object obj;
            boolean z;
            if (cVar instanceof ViewModelStoreOwner) {
                ViewModelStore s = ((ViewModelStoreOwner) cVar).mo837s();
                SavedStateRegistry h = cVar.mo838h();
                Objects.requireNonNull(s);
                Iterator it = new HashSet(s.f5715a.keySet()).iterator();
                while (it.hasNext()) {
                    ViewModel pVar = s.f5715a.get((String) it.next());
                    Lifecycle e = cVar.mo839e();
                    Map<String, Object> map = pVar.f5714a;
                    if (map == null) {
                        obj = null;
                    } else {
                        synchronized (map) {
                            obj = pVar.f5714a.get("androidx.lifecycle.savedstate.vm.tag");
                        }
                    }
                    SavedStateHandleController savedStateHandleController = (SavedStateHandleController) obj;
                    if (savedStateHandleController != null && !(z = savedStateHandleController.f962a)) {
                        if (z) {
                            throw new IllegalStateException("Already attached to lifecycleOwner");
                        }
                        savedStateHandleController.f962a = true;
                        e.mo9812a(savedStateHandleController);
                        throw null;
                    }
                }
                if (!new HashSet(s.f5715a.keySet()).isEmpty()) {
                    h.m7955c(C0139a.class);
                    return;
                }
                return;
            }
            throw new IllegalStateException("Internal error: OnRecreation should be registered only on componentsthat implement ViewModelStoreOwner");
        }
    }

    @Override // tencent.p052b1.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner gVar, Lifecycle.EnumC0983a aVar) {
        if (aVar == Lifecycle.EnumC0983a.ON_DESTROY) {
            this.f962a = false;
            LifecycleRegistry hVar = (LifecycleRegistry) gVar.mo839e();
            hVar.m9809d("removeObserver");
            hVar.f5702a.mo4463j(this);
        }
    }
}
