package androidx.lifecycle;

import android.os.Bundle;
import androidx.lifecycle.AbstractC0605e;
import androidx.savedstate.AbstractC0769b;
import androidx.savedstate.SavedStateRegistry;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class SavedStateHandleController implements AbstractC0608f {

    /* renamed from: a */
    private final String f3312a;

    /* renamed from: b */
    private boolean f3313b = false;

    /* renamed from: c */
    private final C0623q f3314c;

    /* renamed from: androidx.lifecycle.SavedStateHandleController$a */
    /* loaded from: classes.dex */
    public static final class C0598a implements SavedStateRegistry.AbstractC0766a {
        C0598a() {
        }

        @Override // androidx.savedstate.SavedStateRegistry.AbstractC0766a
        /* renamed from: a */
        public void mo3564a(AbstractC0769b abstractC0769b) {
            if (abstractC0769b instanceof AbstractC0634v) {
                C0633u viewModelStore = ((AbstractC0634v) abstractC0769b).getViewModelStore();
                SavedStateRegistry savedStateRegistry = abstractC0769b.getSavedStateRegistry();
                for (String str : viewModelStore.mo3621c()) {
                    SavedStateHandleController.m3245h(viewModelStore.mo3620b(str), savedStateRegistry, abstractC0769b.getLifecycle());
                }
                if (viewModelStore.mo3621c().isEmpty()) {
                    return;
                }
                savedStateRegistry.mo4607e(C0598a.class);
                return;
            }
            throw new IllegalStateException("Internal error: OnRecreation should be registered only on componentsthat implement ViewModelStoreOwner");
        }
    }

    SavedStateHandleController(String str, C0623q c0623q) {
        this.f3312a = str;
        this.f3314c = c0623q;
    }

    /* renamed from: h */
    public static void m3245h(AbstractC0626s abstractC0626s, SavedStateRegistry savedStateRegistry, AbstractC0605e abstractC0605e) {
        SavedStateHandleController savedStateHandleController = (SavedStateHandleController) abstractC0626s.mo3615c("androidx.lifecycle.savedstate.vm.tag");
        if (savedStateHandleController == null || savedStateHandleController.mo3563l()) {
            return;
        }
        savedStateHandleController.mo3561i(savedStateRegistry, abstractC0605e);
        m3247m(savedStateRegistry, abstractC0605e);
    }

    /* renamed from: j */
    public static SavedStateHandleController m3246j(SavedStateRegistry savedStateRegistry, AbstractC0605e abstractC0605e, String str, Bundle bundle) {
        SavedStateHandleController savedStateHandleController = new SavedStateHandleController(str, C0623q.m3311a(savedStateRegistry.mo4603a(str), bundle));
        savedStateHandleController.mo3561i(savedStateRegistry, abstractC0605e);
        m3247m(savedStateRegistry, abstractC0605e);
        return savedStateHandleController;
    }

    /* renamed from: m */
    private static void m3247m(final SavedStateRegistry savedStateRegistry, final AbstractC0605e abstractC0605e) {
        AbstractC0605e.EnumC0607b mo3579b = abstractC0605e.mo3579b();
        if (mo3579b == AbstractC0605e.EnumC0607b.INITIALIZED || mo3579b.isAtLeast(AbstractC0605e.EnumC0607b.STARTED)) {
            savedStateRegistry.mo4607e(C0598a.class);
        } else {
            abstractC0605e.mo3578a(new AbstractC0608f() { // from class: androidx.lifecycle.SavedStateHandleController.1
                @Override // androidx.lifecycle.AbstractC0608f
                /* renamed from: c */
                public void mo140c(AbstractC0610h abstractC0610h, AbstractC0605e.EnumC0606a enumC0606a) {
                    if (enumC0606a == AbstractC0605e.EnumC0606a.ON_START) {
                        abstractC0605e.mo3580c(this);
                        savedStateRegistry.mo4607e(C0598a.class);
                    }
                }
            });
        }
    }

    @Override // androidx.lifecycle.AbstractC0608f
    /* renamed from: c */
    public void mo140c(AbstractC0610h abstractC0610h, AbstractC0605e.EnumC0606a enumC0606a) {
        if (enumC0606a == AbstractC0605e.EnumC0606a.ON_DESTROY) {
            this.f3313b = false;
            abstractC0610h.getLifecycle().mo3580c(this);
        }
    }

    /* renamed from: i */
    void mo3561i(SavedStateRegistry savedStateRegistry, AbstractC0605e abstractC0605e) {
        if (!this.f3313b) {
            this.f3313b = true;
            abstractC0605e.mo3578a(this);
            savedStateRegistry.mo4606d(this.f3312a, this.f3314c.mo3610b());
            return;
        }
        throw new IllegalStateException("Already attached to lifecycleOwner");
    }

    /* renamed from: k */
    public C0623q mo3562k() {
        return this.f3314c;
    }

    /* renamed from: l */
    boolean mo3563l() {
        return this.f3313b;
    }
}
