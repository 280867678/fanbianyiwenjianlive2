package org.apache.http.conn.routing;

import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class BasicRouteDirector implements HttpRouteDirector {
    @Override // org.apache.http.conn.routing.HttpRouteDirector
    /* renamed from: a */
    public int mo1841a(RouteInfo routeInfo, RouteInfo routeInfo2) {
        Args.m475a(routeInfo, "Planned route");
        if (routeInfo2 == null || routeInfo2.mo1839a() < 1) {
            return m1847a(routeInfo);
        }
        if (routeInfo.mo1839a() > 1) {
            return m1845c(routeInfo, routeInfo2);
        }
        return m1846b(routeInfo, routeInfo2);
    }

    /* renamed from: b */
    public int m1846b(RouteInfo routeInfo, RouteInfo routeInfo2) {
        if (routeInfo2.mo1839a() <= 1 && routeInfo.mo1830e().equals(routeInfo2.mo1830e()) && routeInfo.mo1840A() == routeInfo2.mo1840A()) {
            return (routeInfo.getLocalAddress() == null || routeInfo.getLocalAddress().equals(routeInfo2.getLocalAddress())) ? 0 : -1;
        }
        return -1;
    }

    /* renamed from: c */
    public int m1845c(RouteInfo routeInfo, RouteInfo routeInfo2) {
        int a;
        int a2;
        if (routeInfo2.mo1839a() <= 1 || !routeInfo.mo1830e().equals(routeInfo2.mo1830e()) || (a = routeInfo.mo1839a()) < (a2 = routeInfo2.mo1839a())) {
            return -1;
        }
        for (int i = 0; i < a2 - 1; i++) {
            if (!routeInfo.mo1838a(i).equals(routeInfo2.mo1838a(i))) {
                return -1;
            }
        }
        if (a > a2) {
            return 4;
        }
        if ((routeInfo2.mo1833c() && !routeInfo.mo1833c()) || (routeInfo2.mo1829f() && !routeInfo.mo1829f())) {
            return -1;
        }
        if (routeInfo.mo1833c() && !routeInfo2.mo1833c()) {
            return 3;
        }
        if (!routeInfo.mo1829f() || routeInfo2.mo1829f()) {
            return routeInfo.mo1840A() != routeInfo2.mo1840A() ? -1 : 0;
        }
        return 5;
    }

    /* renamed from: a */
    public int m1847a(RouteInfo routeInfo) {
        return routeInfo.mo1839a() > 1 ? 2 : 1;
    }
}
