package androidx.lifecycle;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* compiled from: ViewModelStore.java */
/* loaded from: classes.dex */
public class u {

    /* renamed from: a  reason: collision with root package name */
    private final HashMap<String, s> f1417a = new HashMap<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(String str, s sVar) {
        s put = this.f1417a.put(str, sVar);
        if (put != null) {
            put.b();
        }
    }

    Set<String> b() {
        return new HashSet(this.f1417a.keySet());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final s a(String str) {
        return this.f1417a.get(str);
    }

    public final void a() {
        for (s sVar : this.f1417a.values()) {
            sVar.a();
        }
        this.f1417a.clear();
    }
}
