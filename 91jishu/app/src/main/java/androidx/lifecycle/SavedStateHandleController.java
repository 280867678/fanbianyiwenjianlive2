package androidx.lifecycle;

import android.os.Bundle;
import androidx.lifecycle.AbstractC0618e;
import androidx.savedstate.AbstractC0786b;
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
    public static final class C0611a implements SavedStateRegistry.AbstractC0783a {
        C0611a() {
        }

        @Override // androidx.savedstate.SavedStateRegistry.AbstractC0783a
        /* renamed from: a */
        public void mo23040a(AbstractC0786b abstractC0786b) {
            if (abstractC0786b instanceof AbstractC0647v) {
                C0646u viewModelStore = ((AbstractC0647v) abstractC0786b).getViewModelStore();
                SavedStateRegistry savedStateRegistry = abstractC0786b.getSavedStateRegistry();
                for (String str : viewModelStore.m23912c()) {
                    SavedStateHandleController.m23983h(viewModelStore.m23913b(str), savedStateRegistry, abstractC0786b.getLifecycle());
                }
                if (viewModelStore.m23912c().isEmpty()) {
                    return;
                }
                savedStateRegistry.m23041e(C0611a.class);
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
    public static void m23983h(AbstractC0639s abstractC0639s, SavedStateRegistry savedStateRegistry, AbstractC0618e abstractC0618e) {
        SavedStateHandleController savedStateHandleController = (SavedStateHandleController) abstractC0639s.m23921c("androidx.lifecycle.savedstate.vm.tag");
        if (savedStateHandleController == null || savedStateHandleController.m23979l()) {
            return;
        }
        savedStateHandleController.m23982i(savedStateRegistry, abstractC0618e);
        m23978m(savedStateRegistry, abstractC0618e);
    }

    /* renamed from: j */
    public static SavedStateHandleController m23981j(SavedStateRegistry savedStateRegistry, AbstractC0618e abstractC0618e, String str, Bundle bundle) {
        SavedStateHandleController savedStateHandleController = new SavedStateHandleController(str, C0636q.m23926a(savedStateRegistry.m23045a(str), bundle));
        savedStateHandleController.m23982i(savedStateRegistry, abstractC0618e);
        m23978m(savedStateRegistry, abstractC0618e);
        return savedStateHandleController;
    }

    /* renamed from: m */
    private static void m23978m(final SavedStateRegistry savedStateRegistry, final AbstractC0618e abstractC0618e) {
        AbstractC0618e.EnumC0620b mo23961b = abstractC0618e.mo23961b();
        if (mo23961b == AbstractC0618e.EnumC0620b.INITIALIZED || mo23961b.isAtLeast(AbstractC0618e.EnumC0620b.STARTED)) {
            savedStateRegistry.m23041e(C0611a.class);
        } else {
            abstractC0618e.mo23962a(new AbstractC0621f() { // from class: androidx.lifecycle.SavedStateHandleController.1
                @Override // androidx.lifecycle.AbstractC0621f
                /* renamed from: c */
                public void mo22826c(AbstractC0623h abstractC0623h, AbstractC0618e.EnumC0619a enumC0619a) {
                    if (enumC0619a == AbstractC0618e.EnumC0619a.ON_START) {
                        abstractC0618e.mo23960c(this);
                        savedStateRegistry.m23041e(C0611a.class);
                    }
                }
            });
        }
    }

    @Override // androidx.lifecycle.AbstractC0621f
    /* renamed from: c */
    public void mo22826c(AbstractC0623h abstractC0623h, AbstractC0618e.EnumC0619a enumC0619a) {
        if (enumC0619a == AbstractC0618e.EnumC0619a.ON_DESTROY) {
            this.f3314b = false;
            abstractC0623h.getLifecycle().mo23960c(this);
        }
    }

    /* renamed from: i */
    void m23982i(SavedStateRegistry savedStateRegistry, AbstractC0618e abstractC0618e) {
        if (!this.f3314b) {
            this.f3314b = true;
            abstractC0618e.mo23962a(this);
            savedStateRegistry.m23042d(this.f3313a, this.f3315c.m23925b());
            return;
        }
        throw new IllegalStateException("Already attached to lifecycleOwner");
    }

    /* renamed from: k */
    public C0636q m23980k() {
        return this.f3315c;
    }

    /* renamed from: l */
    boolean m23979l() {
        return this.f3314b;
    }
}
