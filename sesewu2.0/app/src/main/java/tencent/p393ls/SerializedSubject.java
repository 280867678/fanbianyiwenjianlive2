package tencent.p393ls;

import tencent.p300is.AppendOnlyLinkedArrayList;
import tencent.p300is.NotificationLite;
import tencent.p331js.RxJavaPlugins;
import tencent.p578rr.AbstractC5236i;
import tencent.p640tr.Disposable;

/* renamed from: tencent.ls.b */
/* loaded from: classes.dex */
public final class SerializedSubject<T> extends Subject<T> implements Object<Object> {

    /* renamed from: a */
    public final Subject<T> f13562a;

    /* renamed from: b */
    public boolean f13563b;

    /* renamed from: c */
    public AppendOnlyLinkedArrayList<Object> f13564c;

    /* renamed from: d */
    public volatile boolean f13565d;

    public SerializedSubject(Subject<T> cVar) {
        this.f13562a = cVar;
    }

    @Override // tencent.p578rr.AbstractC5236i
    /* renamed from: a */
    public void mo25a(Throwable th) {
        if (this.f13565d) {
            RxJavaPlugins.m7678m(th);
            return;
        }
        synchronized (this) {
            boolean z = false;
            if (this.f13565d) {
                z = true;
            } else {
                this.f13565d = true;
                if (this.f13563b) {
                    AppendOnlyLinkedArrayList<Object> aVar = this.f13564c;
                    if (aVar == null) {
                        aVar = new AppendOnlyLinkedArrayList<>(4);
                        this.f13564c = aVar;
                    }
                    aVar.f10991a[0] = new NotificationLite.C2495b(th);
                    return;
                }
                this.f13563b = true;
            }
            if (z) {
                RxJavaPlugins.m7678m(th);
            } else {
                this.f13562a.mo25a(th);
            }
        }
    }

    @Override // tencent.p578rr.AbstractC5236i
    /* renamed from: b */
    public void mo24b() {
        if (!this.f13565d) {
            synchronized (this) {
                if (!this.f13565d) {
                    this.f13565d = true;
                    if (this.f13563b) {
                        AppendOnlyLinkedArrayList<Object> aVar = this.f13564c;
                        if (aVar == null) {
                            aVar = new AppendOnlyLinkedArrayList<>(4);
                            this.f13564c = aVar;
                        }
                        aVar.m8072a(NotificationLite.COMPLETE);
                        return;
                    }
                    this.f13563b = true;
                    this.f13562a.mo24b();
                }
            }
        }
    }

    @Override // tencent.p578rr.AbstractC5236i
    /* renamed from: c */
    public void mo23c(Disposable bVar) {
        boolean z = true;
        if (!this.f13565d) {
            synchronized (this) {
                if (!this.f13565d) {
                    if (this.f13563b) {
                        AppendOnlyLinkedArrayList<Object> aVar = this.f13564c;
                        if (aVar == null) {
                            aVar = new AppendOnlyLinkedArrayList<>(4);
                            this.f13564c = aVar;
                        }
                        aVar.m8072a(new NotificationLite.C2494a(bVar));
                        return;
                    }
                    this.f13563b = true;
                    z = false;
                }
            }
        }
        if (z) {
            bVar.mo21f();
            return;
        }
        this.f13562a.mo23c(bVar);
        m7114n();
    }

    @Override // tencent.p578rr.AbstractC5236i
    /* renamed from: d */
    public void mo22d(T t) {
        if (!this.f13565d) {
            synchronized (this) {
                if (!this.f13565d) {
                    if (this.f13563b) {
                        AppendOnlyLinkedArrayList<Object> aVar = this.f13564c;
                        if (aVar == null) {
                            aVar = new AppendOnlyLinkedArrayList<>(4);
                            this.f13564c = aVar;
                        }
                        aVar.m8072a(t);
                        return;
                    }
                    this.f13563b = true;
                    this.f13562a.mo22d(t);
                    m7114n();
                }
            }
        }
    }

    /* renamed from: e */
    public boolean m7115e(Object obj) {
        Subject<T> cVar = this.f13562a;
        boolean z = true;
        if (obj == NotificationLite.COMPLETE) {
            cVar.mo24b();
        } else if (obj instanceof NotificationLite.C2495b) {
            cVar.mo25a(((NotificationLite.C2495b) obj).f10997e);
        } else {
            z = false;
            if (obj instanceof NotificationLite.C2494a) {
                cVar.mo23c(((NotificationLite.C2494a) obj).upstream);
            } else {
                cVar.mo22d(obj);
            }
        }
        return z;
    }

    @Override // tencent.p578rr.Observable
    /* renamed from: k */
    public void mo3720k(AbstractC5236i<? super T> iVar) {
        this.f13562a.mo3717f(iVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0025, code lost:
        continue;
     */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m7114n() {
        /*
            r5 = this;
        L0:
            monitor-enter(r5)
            tencent.is.a<java.lang.Object> r0 = r5.f13564c     // Catch: java.lang.Throwable -> L2a
            r1 = 0
            if (r0 != 0) goto La
            r5.f13563b = r1     // Catch: java.lang.Throwable -> L2a
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L2a
            return
        La:
            r2 = 0
            r5.f13564c = r2     // Catch: java.lang.Throwable -> L2a
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L2a
            java.lang.Object[] r0 = r0.f10991a
            r2 = 4
        L11:
            if (r0 == 0) goto L0
            r3 = r1
        L14:
            if (r3 >= r2) goto L25
            r4 = r0[r3]
            if (r4 != 0) goto L1b
            goto L25
        L1b:
            boolean r4 = r5.m7115e(r4)
            if (r4 == 0) goto L22
            goto L0
        L22:
            int r3 = r3 + 1
            goto L14
        L25:
            r0 = r0[r2]
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            goto L11
        L2a:
            r0 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L2a
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p393ls.SerializedSubject.m7114n():void");
    }
}
