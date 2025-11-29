package p054c.p055a.p057b;

import java.util.LinkedHashSet;
import java.util.Set;
import p054c.Route;

/* renamed from: c.a.b.d */
/* loaded from: classes.dex */
public final class RouteDatabase {

    /* renamed from: a */
    private final Set<Route> f4492a = new LinkedHashSet();

    /* renamed from: a */
    public synchronized void m21517a(Route aeVar) {
        this.f4492a.add(aeVar);
    }

    /* renamed from: b */
    public synchronized void m21516b(Route aeVar) {
        this.f4492a.remove(aeVar);
    }

    /* renamed from: c */
    public synchronized boolean m21515c(Route aeVar) {
        return this.f4492a.contains(aeVar);
    }
}
