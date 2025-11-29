package androidx.lifecycle;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public class ViewModelStore {

    /* renamed from: a */
    public final HashMap<String, ViewModel> f4685a = new HashMap<>();

    /* renamed from: a */
    public final void m38174a(String str, ViewModel viewModel) {
        ViewModel put = this.f4685a.put(str, viewModel);
        if (put != null) {
            put.mo38153b();
        }
    }

    /* renamed from: b */
    public Set<String> m38173b() {
        return new HashSet(this.f4685a.keySet());
    }

    /* renamed from: a */
    public final ViewModel m38175a(String str) {
        return this.f4685a.get(str);
    }

    /* renamed from: a */
    public final void m38176a() {
        for (ViewModel viewModel : this.f4685a.values()) {
            viewModel.m38186a();
        }
        this.f4685a.clear();
    }
}
