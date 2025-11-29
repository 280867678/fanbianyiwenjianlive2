package g.k0.h;

import g.g0;
import java.util.LinkedHashSet;
import java.util.Set;

/* compiled from: RouteDatabase.java */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    private final Set<g0> f11981a = new LinkedHashSet();

    public synchronized void a(g0 g0Var) {
        this.f11981a.remove(g0Var);
    }

    public synchronized void b(g0 g0Var) {
        this.f11981a.add(g0Var);
    }

    public synchronized boolean c(g0 g0Var) {
        return this.f11981a.contains(g0Var);
    }
}
