package androidx.lifecycle;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* renamed from: androidx.lifecycle.v */
/* loaded from: classes.dex */
public class ViewModelStore {

    /* renamed from: a */
    private final HashMap<String, ViewModel> f7027a = new HashMap<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m37105a(String str, ViewModel tVar) {
        ViewModel put = this.f7027a.put(str, tVar);
        if (put != null) {
            put.mo37079a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final ViewModel m37106a(String str) {
        return this.f7027a.get(str);
    }

    /* renamed from: a */
    Set<String> m37107a() {
        return new HashSet(this.f7027a.keySet());
    }

    /* renamed from: b */
    public final void m37104b() {
        for (ViewModel tVar : this.f7027a.values()) {
            tVar.m37112e();
        }
        this.f7027a.clear();
    }
}
