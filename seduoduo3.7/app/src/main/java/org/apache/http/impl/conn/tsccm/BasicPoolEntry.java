package org.apache.http.impl.conn.tsccm;

import java.util.concurrent.TimeUnit;
import org.apache.http.conn.ClientConnectionOperator;
import org.apache.http.conn.OperatedClientConnection;
import org.apache.http.conn.routing.HttpRoute;
import org.apache.http.impl.conn.AbstractPoolEntry;
import org.apache.http.util.Args;

@Deprecated
/* loaded from: classes3.dex */
public class BasicPoolEntry extends AbstractPoolEntry {

    /* renamed from: f */
    public final long f43777f = System.currentTimeMillis();

    /* renamed from: g */
    public long f43778g;

    /* renamed from: h */
    public final long f43779h;

    /* renamed from: i */
    public long f43780i;

    public BasicPoolEntry(ClientConnectionOperator clientConnectionOperator, HttpRoute httpRoute, long j, TimeUnit timeUnit) {
        super(clientConnectionOperator, httpRoute);
        Args.m475a(httpRoute, "HTTP route");
        if (j > 0) {
            this.f43779h = this.f43777f + timeUnit.toMillis(j);
        } else {
            this.f43779h = Long.MAX_VALUE;
        }
        this.f43780i = this.f43779h;
    }

    /* renamed from: a */
    public void m954a(long j, TimeUnit timeUnit) {
        this.f43778g = System.currentTimeMillis();
        this.f43780i = Math.min(this.f43779h, j > 0 ? this.f43778g + timeUnit.toMillis(j) : Long.MAX_VALUE);
    }

    @Override // org.apache.http.impl.conn.AbstractPoolEntry
    /* renamed from: b */
    public void mo953b() {
        super.mo953b();
    }

    /* renamed from: c */
    public final OperatedClientConnection m952c() {
        return this.f43629b;
    }

    /* renamed from: d */
    public final HttpRoute m951d() {
        return this.f43630c;
    }

    /* renamed from: a */
    public boolean m955a(long j) {
        return j >= this.f43780i;
    }
}
