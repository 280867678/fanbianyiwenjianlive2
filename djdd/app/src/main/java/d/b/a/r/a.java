package d.b.a.r;

import a.b.a.g0;
import d.b.a.w.l;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* compiled from: ActivityFragmentLifecycle.java */
/* loaded from: classes.dex */
class a implements h {

    /* renamed from: a  reason: collision with root package name */
    private final Set<i> f7087a = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: b  reason: collision with root package name */
    private boolean f7088b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f7089c;

    @Override // d.b.a.r.h
    public void a(@g0 i iVar) {
        this.f7087a.add(iVar);
        if (this.f7089c) {
            iVar.onDestroy();
        } else if (this.f7088b) {
            iVar.b();
        } else {
            iVar.a();
        }
    }

    @Override // d.b.a.r.h
    public void b(@g0 i iVar) {
        this.f7087a.remove(iVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c() {
        this.f7088b = false;
        for (i iVar : l.a(this.f7087a)) {
            iVar.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b() {
        this.f7088b = true;
        for (i iVar : l.a(this.f7087a)) {
            iVar.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        this.f7089c = true;
        for (i iVar : l.a(this.f7087a)) {
            iVar.onDestroy();
        }
    }
}
