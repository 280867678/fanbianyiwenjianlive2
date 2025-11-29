package d.b.a.q.p;

import a.b.a.w0;
import d.b.a.q.h;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Jobs.java */
/* loaded from: classes.dex */
final class r {

    /* renamed from: a  reason: collision with root package name */
    private final Map<h, k<?>> f6712a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private final Map<h, k<?>> f6713b = new HashMap();

    @w0
    Map<h, k<?>> a() {
        return Collections.unmodifiableMap(this.f6712a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(h hVar, k<?> kVar) {
        Map<h, k<?>> a2 = a(kVar.g());
        if (kVar.equals(a2.get(hVar))) {
            a2.remove(hVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public k<?> a(h hVar, boolean z) {
        return a(z).get(hVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(h hVar, k<?> kVar) {
        a(kVar.g()).put(hVar, kVar);
    }

    private Map<h, k<?>> a(boolean z) {
        return z ? this.f6713b : this.f6712a;
    }
}
