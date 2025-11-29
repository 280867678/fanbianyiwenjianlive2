package org.nanohttpd.protocols.http.p594d;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.nanohttpd.protocols.http.RunnableC21417a;

/* renamed from: org.nanohttpd.protocols.http.d.a */
/* loaded from: classes.dex */
public class C21431a implements AbstractC21432b {

    /* renamed from: a */
    protected long f66227a;

    /* renamed from: b */
    private final List<RunnableC21417a> f66228b = Collections.synchronizedList(new ArrayList());

    /* renamed from: a */
    public List<RunnableC21417a> m1566a() {
        return this.f66228b;
    }

    @Override // org.nanohttpd.protocols.http.p594d.AbstractC21432b
    /* renamed from: b */
    public void mo1563b() {
        Iterator it2 = new ArrayList(this.f66228b).iterator();
        while (it2.hasNext()) {
            ((RunnableC21417a) it2.next()).m1614a();
        }
    }

    @Override // org.nanohttpd.protocols.http.p594d.AbstractC21432b
    /* renamed from: a */
    public void mo1564a(RunnableC21417a aVar) {
        this.f66228b.remove(aVar);
    }

    @Override // org.nanohttpd.protocols.http.p594d.AbstractC21432b
    /* renamed from: b */
    public void mo1562b(RunnableC21417a aVar) {
        this.f66227a++;
        this.f66228b.add(aVar);
        m1565c(aVar).start();
    }

    /* renamed from: c */
    protected Thread m1565c(RunnableC21417a aVar) {
        Thread thread = new Thread(aVar);
        thread.setDaemon(true);
        thread.setName("NanoHttpd Request Processor (#" + this.f66227a + ")");
        return thread;
    }
}
