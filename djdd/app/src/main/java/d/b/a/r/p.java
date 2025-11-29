package d.b.a.r;

import a.b.a.g0;
import d.b.a.u.k.n;
import d.b.a.w.l;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* compiled from: TargetTracker.java */
/* loaded from: classes.dex */
public final class p implements i {

    /* renamed from: a  reason: collision with root package name */
    private final Set<n<?>> f7123a = Collections.newSetFromMap(new WeakHashMap());

    public void a(@g0 n<?> nVar) {
        this.f7123a.add(nVar);
    }

    public void b(@g0 n<?> nVar) {
        this.f7123a.remove(nVar);
    }

    public void d() {
        this.f7123a.clear();
    }

    @g0
    public List<n<?>> e() {
        return l.a(this.f7123a);
    }

    @Override // d.b.a.r.i
    public void onDestroy() {
        for (n nVar : l.a(this.f7123a)) {
            nVar.onDestroy();
        }
    }

    @Override // d.b.a.r.i
    public void a() {
        for (n nVar : l.a(this.f7123a)) {
            nVar.a();
        }
    }

    @Override // d.b.a.r.i
    public void b() {
        for (n nVar : l.a(this.f7123a)) {
            nVar.b();
        }
    }
}
