package android.arch.lifecycle;

import java.util.HashMap;

/* renamed from: android.arch.lifecycle.o */
/* loaded from: classes.dex */
public class ViewModelStore {

    /* renamed from: a */
    private final HashMap<String, ViewModel> f79a = new HashMap<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m26187a(String str, ViewModel mVar) {
        ViewModel put = this.f79a.put(str, mVar);
        if (put != null) {
            put.mo24887a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final ViewModel m26188a(String str) {
        return this.f79a.get(str);
    }

    /* renamed from: a */
    public final void m26189a() {
        for (ViewModel mVar : this.f79a.values()) {
            mVar.mo24887a();
        }
        this.f79a.clear();
    }
}
