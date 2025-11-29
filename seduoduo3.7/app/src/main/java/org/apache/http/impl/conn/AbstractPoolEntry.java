package org.apache.http.impl.conn;

import java.io.IOException;
import java.io.InterruptedIOException;
import org.apache.http.HttpHost;
import org.apache.http.conn.ClientConnectionOperator;
import org.apache.http.conn.OperatedClientConnection;
import org.apache.http.conn.routing.HttpRoute;
import org.apache.http.conn.routing.RouteTracker;
import org.apache.http.params.HttpParams;
import org.apache.http.protocol.HttpContext;
import org.apache.http.util.Args;
import org.apache.http.util.Asserts;

@Deprecated
/* loaded from: classes3.dex */
public abstract class AbstractPoolEntry {

    /* renamed from: a */
    public final ClientConnectionOperator f43628a;

    /* renamed from: b */
    public final OperatedClientConnection f43629b;

    /* renamed from: c */
    public volatile HttpRoute f43630c;

    /* renamed from: d */
    public volatile Object f43631d;

    /* renamed from: e */
    public volatile RouteTracker f43632e = null;

    public AbstractPoolEntry(ClientConnectionOperator clientConnectionOperator, HttpRoute httpRoute) {
        Args.m475a(clientConnectionOperator, "Connection operator");
        this.f43628a = clientConnectionOperator;
        this.f43629b = clientConnectionOperator.mo1064a();
        this.f43630c = httpRoute;
    }

    /* renamed from: a */
    public Object m1100a() {
        return this.f43631d;
    }

    /* renamed from: b */
    public void mo953b() {
        this.f43632e = null;
        this.f43631d = null;
    }

    /* renamed from: a */
    public void m1099a(Object obj) {
        this.f43631d = obj;
    }

    /* renamed from: a */
    public void m1097a(HttpRoute httpRoute, HttpContext httpContext, HttpParams httpParams) throws IOException {
        Args.m475a(httpRoute, "Route");
        Args.m475a(httpParams, "HTTP parameters");
        if (this.f43632e != null) {
            Asserts.m467a(!this.f43632e.m1828g(), "Connection already open");
        }
        this.f43632e = new RouteTracker(httpRoute);
        HttpHost d = httpRoute.mo1831d();
        this.f43628a.mo1061a(this.f43629b, d != null ? d : httpRoute.mo1830e(), httpRoute.getLocalAddress(), httpContext, httpParams);
        RouteTracker routeTracker = this.f43632e;
        if (routeTracker == null) {
            throw new InterruptedIOException("Request aborted");
        } else if (d == null) {
            routeTracker.m1836a(this.f43629b.mo1071A());
        } else {
            routeTracker.m1837a(d, this.f43629b.mo1071A());
        }
    }

    /* renamed from: a */
    public void m1095a(boolean z, HttpParams httpParams) throws IOException {
        Args.m475a(httpParams, "HTTP parameters");
        Asserts.m468a(this.f43632e, "Route tracker");
        Asserts.m467a(this.f43632e.m1828g(), "Connection not open");
        Asserts.m467a(!this.f43632e.mo1833c(), "Connection is already tunnelled");
        this.f43629b.mo1068a(null, this.f43632e.mo1830e(), z, httpParams);
        this.f43632e.m1832c(z);
    }

    /* renamed from: a */
    public void m1098a(HttpHost httpHost, boolean z, HttpParams httpParams) throws IOException {
        Args.m475a(httpHost, "Next proxy");
        Args.m475a(httpParams, "Parameters");
        Asserts.m468a(this.f43632e, "Route tracker");
        Asserts.m467a(this.f43632e.m1828g(), "Connection not open");
        this.f43629b.mo1068a(null, httpHost, z, httpParams);
        this.f43632e.m1835b(httpHost, z);
    }

    /* renamed from: a */
    public void m1096a(HttpContext httpContext, HttpParams httpParams) throws IOException {
        Args.m475a(httpParams, "HTTP parameters");
        Asserts.m468a(this.f43632e, "Route tracker");
        Asserts.m467a(this.f43632e.m1828g(), "Connection not open");
        Asserts.m467a(this.f43632e.mo1833c(), "Protocol layering without a tunnel not supported");
        Asserts.m467a(!this.f43632e.mo1829f(), "Multiple protocol layering not supported");
        this.f43628a.mo1060a(this.f43629b, this.f43632e.mo1830e(), httpContext, httpParams);
        this.f43632e.m1834b(this.f43629b.mo1071A());
    }
}
