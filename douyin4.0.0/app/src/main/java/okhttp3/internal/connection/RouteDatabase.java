package okhttp3.internal.connection;

import java.util.LinkedHashSet;
import java.util.Set;
import okhttp3.Route;

/* renamed from: okhttp3.internal.connection.d */
/* loaded from: classes2.dex */
public final class RouteDatabase {

    /* renamed from: a */
    private final Set<Route> f36826a = new LinkedHashSet();

    /* renamed from: a */
    public synchronized void m1534a(Route afVar) {
        this.f36826a.add(afVar);
    }

    /* renamed from: b */
    public synchronized void m1533b(Route afVar) {
        this.f36826a.remove(afVar);
    }

    /* renamed from: c */
    public synchronized boolean m1532c(Route afVar) {
        return this.f36826a.contains(afVar);
    }
}
