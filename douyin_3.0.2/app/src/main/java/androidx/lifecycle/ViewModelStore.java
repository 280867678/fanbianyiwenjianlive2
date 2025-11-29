package androidx.lifecycle;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* renamed from: androidx.lifecycle.z */
/* loaded from: classes.dex */
public class ViewModelStore {

    /* renamed from: a */
    private final HashMap<String, ViewModel> f5584a = new HashMap<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m33407a(String str, ViewModel wVar) {
        ViewModel put = this.f5584a.put(str, wVar);
        if (put != null) {
            put.mo33381a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final ViewModel m33408a(String str) {
        return this.f5584a.get(str);
    }

    /* renamed from: a */
    Set<String> m33409a() {
        return new HashSet(this.f5584a.keySet());
    }

    /* renamed from: b */
    public final void m33406b() {
        for (ViewModel wVar : this.f5584a.values()) {
            wVar.m33420e();
        }
        this.f5584a.clear();
    }
}
