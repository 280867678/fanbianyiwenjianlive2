package org.apache.http.impl.client;

import java.util.Map;
import org.apache.http.client.BackoffManager;
import org.apache.http.conn.routing.HttpRoute;
import org.apache.http.pool.ConnPoolControl;

/* loaded from: classes3.dex */
public class AIMDBackoffManager implements BackoffManager {

    /* renamed from: a */
    public final ConnPoolControl<HttpRoute> f43213a;

    /* renamed from: b */
    public final Clock f43214b;

    /* renamed from: c */
    public final Map<HttpRoute, Long> f43215c;

    /* renamed from: d */
    public final Map<HttpRoute, Long> f43216d;

    /* renamed from: e */
    public long f43217e;

    /* renamed from: f */
    public double f43218f;

    /* renamed from: g */
    public int f43219g;

    /* renamed from: a */
    public final int m1525a(int i) {
        if (i <= 1) {
            return 1;
        }
        return (int) Math.floor(this.f43218f * i);
    }

    @Override // org.apache.http.client.BackoffManager
    /* renamed from: b */
    public void mo1522b(HttpRoute httpRoute) {
        synchronized (this.f43213a) {
            int b = this.f43213a.mo575b(httpRoute);
            Long a = m1524a(this.f43216d, httpRoute);
            long a2 = this.f43214b.mo1424a();
            if (a2 - a.longValue() >= this.f43217e) {
                this.f43213a.mo576a(httpRoute, m1525a(b));
                this.f43216d.put(httpRoute, Long.valueOf(a2));
            }
        }
    }

    @Override // org.apache.http.client.BackoffManager
    /* renamed from: a */
    public void mo1523a(HttpRoute httpRoute) {
        synchronized (this.f43213a) {
            int b = this.f43213a.mo575b(httpRoute);
            int i = b >= this.f43219g ? this.f43219g : b + 1;
            Long a = m1524a(this.f43215c, httpRoute);
            Long a2 = m1524a(this.f43216d, httpRoute);
            long a3 = this.f43214b.mo1424a();
            if (a3 - a.longValue() >= this.f43217e && a3 - a2.longValue() >= this.f43217e) {
                this.f43213a.mo576a(httpRoute, i);
                this.f43215c.put(httpRoute, Long.valueOf(a3));
            }
        }
    }

    /* renamed from: a */
    public final Long m1524a(Map<HttpRoute, Long> map, HttpRoute httpRoute) {
        Long l = map.get(httpRoute);
        if (l == null) {
            return 0L;
        }
        return l;
    }
}
