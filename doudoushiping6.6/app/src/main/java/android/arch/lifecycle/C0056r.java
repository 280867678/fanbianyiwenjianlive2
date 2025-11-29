package android.arch.lifecycle;

import java.util.HashMap;

/* renamed from: android.arch.lifecycle.r */
/* loaded from: classes3.dex */
public class C0056r {

    /* renamed from: a */
    private final HashMap<String, AbstractC0051p> f110a = new HashMap<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m72488a(String str, AbstractC0051p pVar) {
        AbstractC0051p put = this.f110a.put(str, pVar);
        if (put != null) {
            put.onCleared();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final AbstractC0051p m72489a(String str) {
        return this.f110a.get(str);
    }

    /* renamed from: a */
    public final void m72490a() {
        for (AbstractC0051p pVar : this.f110a.values()) {
            pVar.onCleared();
        }
        this.f110a.clear();
    }
}
