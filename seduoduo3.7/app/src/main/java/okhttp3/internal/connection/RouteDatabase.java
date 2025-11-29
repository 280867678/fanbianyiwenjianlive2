package okhttp3.internal.connection;

import java.util.LinkedHashSet;
import java.util.Set;
import okhttp3.Route;

/* loaded from: classes3.dex */
public final class RouteDatabase {

    /* renamed from: a */
    public final Set<Route> f41831a = new LinkedHashSet();

    /* renamed from: a */
    public synchronized void m2920a(Route route) {
        this.f41831a.remove(route);
    }

    /* renamed from: b */
    public synchronized void m2919b(Route route) {
        this.f41831a.add(route);
    }

    /* renamed from: c */
    public synchronized boolean m2918c(Route route) {
        return this.f41831a.contains(route);
    }
}
