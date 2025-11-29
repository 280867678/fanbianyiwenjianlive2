package org.apache.http.impl.conn.tsccm;

import java.util.LinkedList;
import java.util.Queue;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.conn.params.ConnPerRoute;
import org.apache.http.conn.routing.HttpRoute;
import org.apache.http.util.Args;
import org.apache.http.util.Asserts;

@Deprecated
/* loaded from: classes3.dex */
public class RouteSpecificPool {

    /* renamed from: b */
    public final HttpRoute f43798b;

    /* renamed from: c */
    public final int f43799c;

    /* renamed from: d */
    public final ConnPerRoute f43800d;

    /* renamed from: a */
    public final Log f43797a = LogFactory.m2191c(RouteSpecificPool.class);

    /* renamed from: e */
    public final LinkedList<BasicPoolEntry> f43801e = new LinkedList<>();

    /* renamed from: f */
    public final Queue<WaitingThread> f43802f = new LinkedList();

    /* renamed from: g */
    public int f43803g = 0;

    /* renamed from: org.apache.http.impl.conn.tsccm.RouteSpecificPool$1 */
    /* loaded from: classes3.dex */
    public class C53361 implements ConnPerRoute {
        public final /* synthetic */ RouteSpecificPool this$0;

        @Override // org.apache.http.conn.params.ConnPerRoute
        /* renamed from: a */
        public int mo915a(HttpRoute httpRoute) {
            return this.this$0.f43799c;
        }
    }

    public RouteSpecificPool(HttpRoute httpRoute, ConnPerRoute connPerRoute) {
        this.f43798b = httpRoute;
        this.f43800d = connPerRoute;
        this.f43799c = connPerRoute.mo915a(httpRoute);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.apache.http.impl.conn.tsccm.BasicPoolEntry m927a(java.lang.Object r4) {
        /*
            r3 = this;
            java.util.LinkedList<org.apache.http.impl.conn.tsccm.BasicPoolEntry> r0 = r3.f43801e
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L32
            java.util.LinkedList<org.apache.http.impl.conn.tsccm.BasicPoolEntry> r0 = r3.f43801e
            int r1 = r0.size()
            java.util.ListIterator r0 = r0.listIterator(r1)
        L12:
            boolean r1 = r0.hasPrevious()
            if (r1 == 0) goto L32
            java.lang.Object r1 = r0.previous()
            org.apache.http.impl.conn.tsccm.BasicPoolEntry r1 = (org.apache.http.impl.conn.tsccm.BasicPoolEntry) r1
            java.lang.Object r2 = r1.m1100a()
            if (r2 == 0) goto L2e
            java.lang.Object r2 = r1.m1100a()
            boolean r2 = org.apache.http.util.LangUtils.m430a(r4, r2)
            if (r2 == 0) goto L12
        L2e:
            r0.remove()
            return r1
        L32:
            int r4 = r3.m924b()
            if (r4 != 0) goto L5c
            java.util.LinkedList<org.apache.http.impl.conn.tsccm.BasicPoolEntry> r4 = r3.f43801e
            boolean r4 = r4.isEmpty()
            if (r4 != 0) goto L5c
            java.util.LinkedList<org.apache.http.impl.conn.tsccm.BasicPoolEntry> r4 = r3.f43801e
            java.lang.Object r4 = r4.remove()
            org.apache.http.impl.conn.tsccm.BasicPoolEntry r4 = (org.apache.http.impl.conn.tsccm.BasicPoolEntry) r4
            r4.mo953b()
            org.apache.http.conn.OperatedClientConnection r0 = r4.m952c()
            r0.close()     // Catch: java.io.IOException -> L53
            goto L5b
        L53:
            r0 = move-exception
            org.apache.commons.logging.Log r1 = r3.f43797a
            java.lang.String r2 = "I/O error closing connection"
            r1.mo2135b(r2, r0)
        L5b:
            return r4
        L5c:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.http.impl.conn.tsccm.RouteSpecificPool.m927a(java.lang.Object):org.apache.http.impl.conn.tsccm.BasicPoolEntry");
    }

    /* renamed from: b */
    public int m924b() {
        return this.f43800d.mo915a(this.f43798b) - this.f43803g;
    }

    /* renamed from: c */
    public final int m921c() {
        return this.f43799c;
    }

    /* renamed from: d */
    public final HttpRoute m919d() {
        return this.f43798b;
    }

    /* renamed from: e */
    public boolean m918e() {
        return !this.f43802f.isEmpty();
    }

    /* renamed from: f */
    public boolean m917f() {
        return this.f43803g < 1 && this.f43802f.isEmpty();
    }

    /* renamed from: g */
    public WaitingThread m916g() {
        return this.f43802f.peek();
    }

    /* renamed from: b */
    public boolean m923b(BasicPoolEntry basicPoolEntry) {
        boolean remove = this.f43801e.remove(basicPoolEntry);
        if (remove) {
            this.f43803g--;
        }
        return remove;
    }

    /* renamed from: c */
    public void m920c(BasicPoolEntry basicPoolEntry) {
        int i = this.f43803g;
        if (i < 1) {
            throw new IllegalStateException("No entry created for this pool. " + this.f43798b);
        } else if (i > this.f43801e.size()) {
            this.f43801e.add(basicPoolEntry);
        } else {
            throw new IllegalStateException("No entry allocated from this pool. " + this.f43798b);
        }
    }

    /* renamed from: b */
    public void m922b(WaitingThread waitingThread) {
        if (waitingThread != null) {
            this.f43802f.remove(waitingThread);
        }
    }

    /* renamed from: a */
    public void m926a(BasicPoolEntry basicPoolEntry) {
        Args.m473a(this.f43798b.equals(basicPoolEntry.m951d()), "Entry not planned for this pool");
        this.f43803g++;
    }

    /* renamed from: a */
    public void m928a() {
        Asserts.m467a(this.f43803g > 0, "There is no entry that could be dropped");
        this.f43803g--;
    }

    /* renamed from: a */
    public void m925a(WaitingThread waitingThread) {
        Args.m475a(waitingThread, "Waiting thread");
        this.f43802f.add(waitingThread);
    }
}
