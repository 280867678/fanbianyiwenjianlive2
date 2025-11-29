package android.arch.lifecycle;

import java.util.HashMap;

/* compiled from: ViewModelStore.java */
/* loaded from: classes.dex */
public class n {
    private final HashMap<String, l> a = new HashMap<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(String str, l lVar) {
        l put = this.a.put(str, lVar);
        if (put != null) {
            put.onCleared();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final l a(String str) {
        return this.a.get(str);
    }

    public final void a() {
        for (l lVar : this.a.values()) {
            lVar.onCleared();
        }
        this.a.clear();
    }
}
