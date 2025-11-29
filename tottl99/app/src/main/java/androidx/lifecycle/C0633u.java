package androidx.lifecycle;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* renamed from: androidx.lifecycle.u */
/* loaded from: classes.dex */
public class C0633u {

    /* renamed from: a */
    private final HashMap<String, AbstractC0626s> f3359a = new HashMap<>();

    /* renamed from: a */
    public final void mo3619a() {
        for (AbstractC0626s abstractC0626s : this.f3359a.values()) {
            abstractC0626s.mo3614a();
        }
        this.f3359a.clear();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final AbstractC0626s mo3620b(String str) {
        return this.f3359a.get(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public Set<String> mo3621c() {
        return new HashSet(this.f3359a.keySet());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public final void mo3622d(String str, AbstractC0626s abstractC0626s) {
        AbstractC0626s put = this.f3359a.put(str, abstractC0626s);
        if (put != null) {
            put.mo3400d();
        }
    }
}
