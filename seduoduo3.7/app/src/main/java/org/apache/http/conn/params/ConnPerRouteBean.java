package org.apache.http.conn.params;

import java.util.concurrent.ConcurrentHashMap;
import org.apache.http.conn.routing.HttpRoute;
import org.apache.http.util.Args;

@Deprecated
/* loaded from: classes3.dex */
public final class ConnPerRouteBean implements ConnPerRoute {

    /* renamed from: a */
    public final ConcurrentHashMap<HttpRoute, Integer> f42836a;

    /* renamed from: b */
    public volatile int f42837b;

    public ConnPerRouteBean(int i) {
        this.f42836a = new ConcurrentHashMap<>();
        m1851a(i);
    }

    /* renamed from: a */
    public void m1851a(int i) {
        Args.m471b(i, "Default max per route");
        this.f42837b = i;
    }

    public String toString() {
        return this.f42836a.toString();
    }

    @Override // org.apache.http.conn.params.ConnPerRoute
    /* renamed from: a */
    public int mo915a(HttpRoute httpRoute) {
        Args.m475a(httpRoute, "HTTP route");
        Integer num = this.f42836a.get(httpRoute);
        if (num != null) {
            return num.intValue();
        }
        return this.f42837b;
    }

    public ConnPerRouteBean() {
        this(2);
    }
}
