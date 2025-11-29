package androidx.lifecycle;

import android.os.Bundle;
import androidx.lifecycle.AbstractC0618e;
import androidx.savedstate.AbstractC0793b;
import androidx.savedstate.SavedStateRegistry;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class SavedStateHandleController implements AbstractC0621f {

    /* renamed from: a */
    private final String f3313a;

    /* renamed from: b */
    private boolean f3314b = false;

    /* renamed from: c */
    private final C0636q f3315c;

    /* renamed from: androidx.lifecycle.SavedStateHandleController$a */
    /* loaded from: classes.dex */
    public static final class C0611a implements SavedStateRegistry.AbstractC0790a {
        C0611a() {
        }

        @Override // androidx.savedstate.SavedStateRegistry.AbstractC0790a
        /* renamed from: a */
        public void mo24042a(AbstractC0793b abstractC0793b) {
            if (abstractC0793b instanceof AbstractC0647v) {
                C0646u viewModelStore = ((AbstractC0647v) abstractC0793b).getViewModelStore();
                SavedStateRegistry savedStateRegistry = abstractC0793b.getSavedStateRegistry();
                for (String str : viewModelStore.m24947c()) {
                    SavedStateHandleController.m25018h(viewModelStore.m24948b(str), savedStateRegistry, abstractC0793b.getLifecycle());
                }
                if (viewModelStore.m24947c().isEmpty()) {
                    return;
                }
                savedStateRegistry.m24043e(C0611a.class);
                return;
            }
            throw new IllegalStateException("Internal error: OnRecreation should be registered only on componentsthat implement ViewModelStoreOwner");
        }
    }

    SavedStateHandleController(String str, C0636q c0636q) {
        this.f3313a = str;
        this.f3315c = c0636q;
    }

    /* renamed from: h */
    public static void m25018h(AbstractC0639s abstractC0639s, SavedStateRegistry savedStateRegistry, AbstractC0618e abstractC0618e) {
        SavedStateHandleController savedStateHandleController = (SavedStateHandleController) abstractC0639s.m24956c("androidx.lifecycle.savedstate.vm.tag");
        if (savedStateHandleController == null || savedStateHandleController.m25014l()) {
            return;
        }
        savedStateHandleController.m25017i(savedStateRegistry, abstractC0618e);
        m25013m(savedStateRegistry, abstractC0618e);
    }

    /* renamed from: j */
    public static SavedStateHandleController m25016j(SavedStateRegistry savedStateRegistry, AbstractC0618e abstractC0618e, String str, Bundle bundle) {
        SavedStateHandleController savedStateHandleController = new SavedStateHandleController(str, C0636q.m24961a(savedStateRegistry.m24047a(str), bundle));
        savedStateHandleController.m25017i(savedStateRegistry, abstractC0618e);
        m25013m(savedStateRegistry, abstractC0618e);
        return savedStateHandleController;
    }

    /* renamed from: m */
    private static void m25013m(final SavedStateRegistry savedStateRegistry, final AbstractC0618e abstractC0618e) {
        AbstractC0618e.EnumC0620b mo24996b = abstractC0618e.mo24996b();
        if (mo24996b == AbstractC0618e.EnumC0620b.INITIALIZED || mo24996b.isAtLeast(AbstractC0618e.EnumC0620b.STARTED)) {
            savedStateRegistry.m24043e(C0611a.class);
        } else {
            abstractC0618e.mo24997a(new AbstractC0621f() { // from class: androidx.lifecycle.SavedStateHandleController.1
                @Override // androidx.lifecycle.AbstractC0621f
                /* renamed from: c */
                public void mo23871c(AbstractC0623h abstractC0623h, AbstractC0618e.EnumC0619a enumC0619a) {
                    if (enumC0619a == AbstractC0618e.EnumC0619a.ON_START) {
                        abstractC0618e.mo24995c(this);
                        savedStateRegistry.m24043e(C0611a.class);
                    }
                }
            });
        }
    }

    @Override // androidx.lifecycle.AbstractC0621f
    /* renamed from: c */
    public void mo23871c(AbstractC0623h abstractC0623h, AbstractC0618e.EnumC0619a enumC0619a) {
        if (enumC0619a == AbstractC0618e.EnumC0619a.ON_DESTROY) {
            this.f3314b = false;
            abstractC0623h.getLifecycle().mo24995c(this);
        }
    }

    /* renamed from: i */
    void m25017i(SavedStateRegistry savedStateRegistry, AbstractC0618e abstractC0618e) {
        if (!this.f3314b) {
            this.f3314b = true;
            abstractC0618e.mo24997a(this);
            savedStateRegistry.m24044d(this.f3313a, this.f3315c.m24960b());
            return;
        }
        throw new IllegalStateException("Already attached to lifecycleOwner");
    }

    /* renamed from: k */
    public C0636q m25015k() {
        return this.f3315c;
    }

    /* renamed from: l */
    boolean m25014l() {
        return this.f3314b;
    }
}
