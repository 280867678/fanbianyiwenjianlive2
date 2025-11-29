package com.liulishuo.okdownload.p380a.p384d;

import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.OkDownload;
import com.liulishuo.okdownload.StatusUtil;
import com.liulishuo.okdownload.p380a.C3609c;
import com.liulishuo.okdownload.p380a.p381a.DownloadStore;
import com.liulishuo.okdownload.p380a.p382b.EndCause;
import com.liulishuo.okdownload.p380a.p385e.DownloadCall;
import com.zhihu.matisse.filter.Filter;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.liulishuo.okdownload.a.d.b */
/* loaded from: classes.dex */
public class DownloadDispatcher {
    @SuppressFBWarnings(justification = "Not so urgency", value = {"IS"})

    /* renamed from: a */
    int f16789a;

    /* renamed from: b */
    private final List<DownloadCall> f16790b;

    /* renamed from: c */
    private final List<DownloadCall> f16791c;

    /* renamed from: d */
    private final List<DownloadCall> f16792d;

    /* renamed from: e */
    private final List<DownloadCall> f16793e;

    /* renamed from: f */
    private final AtomicInteger f16794f;

    /* renamed from: g */
    private volatile ExecutorService f16795g;

    /* renamed from: h */
    private final AtomicInteger f16796h;
    @SuppressFBWarnings(justification = "Not so urgency", value = {"IS"})

    /* renamed from: i */
    private DownloadStore f16797i;

    public DownloadDispatcher() {
        this(new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList());
    }

    DownloadDispatcher(List<DownloadCall> list, List<DownloadCall> list2, List<DownloadCall> list3, List<DownloadCall> list4) {
        this.f16789a = 5;
        this.f16794f = new AtomicInteger();
        this.f16796h = new AtomicInteger();
        this.f16790b = list;
        this.f16791c = list2;
        this.f16792d = list3;
        this.f16793e = list4;
    }

    /* renamed from: a */
    public void m7228a(DownloadStore eVar) {
        this.f16797i = eVar;
    }

    /* renamed from: a */
    synchronized ExecutorService m7230a() {
        if (this.f16795g == null) {
            this.f16795g = new ThreadPoolExecutor(0, (int) Filter.MAX, 60L, TimeUnit.SECONDS, new SynchronousQueue(), C3609c.m7264a("OkDownload Download", false));
        }
        return this.f16795g;
    }

    /* renamed from: a */
    public void m7226a(DownloadTask cVar) {
        this.f16796h.incrementAndGet();
        m7218d(cVar);
        this.f16796h.decrementAndGet();
    }

    /* renamed from: d */
    private synchronized void m7218d(DownloadTask cVar) {
        C3609c.m7258b("DownloadDispatcher", "enqueueLocked for single task: " + cVar);
        if (!m7219c(cVar)) {
            if (!m7216f(cVar)) {
                int size = this.f16790b.size();
                m7217e(cVar);
                if (size != this.f16790b.size()) {
                    Collections.sort(this.f16790b);
                }
            }
        }
    }

    /* renamed from: e */
    private synchronized void m7217e(DownloadTask cVar) {
        DownloadCall a = DownloadCall.m7160a(cVar, true, this.f16797i);
        if (m7220c() < this.f16789a) {
            this.f16791c.add(a);
            m7230a().execute(a);
        } else {
            this.f16790b.add(a);
        }
    }

    /* renamed from: a */
    public synchronized void m7227a(DownloadCall eVar) {
        List<DownloadCall> list;
        boolean z = eVar.f16831c;
        if (this.f16793e.contains(eVar)) {
            list = this.f16793e;
        } else if (z) {
            list = this.f16791c;
        } else {
            list = this.f16792d;
        }
        if (list.remove(eVar)) {
            if (z && eVar.m7155c()) {
                this.f16794f.decrementAndGet();
            }
            if (z) {
                m7222b();
            }
        } else {
            throw new AssertionError("Call wasn't in-flight!");
        }
    }

    /* renamed from: b */
    public synchronized boolean m7221b(DownloadTask cVar) {
        File m;
        File m2;
        C3609c.m7258b("DownloadDispatcher", "is file conflict after run: " + cVar.mo7037c());
        File m3 = cVar.m7052m();
        if (m3 == null) {
            return false;
        }
        for (DownloadCall eVar : this.f16792d) {
            if (!eVar.m7155c() && eVar.f16830b != cVar && (m2 = eVar.f16830b.m7052m()) != null && m3.equals(m2)) {
                return true;
            }
        }
        for (DownloadCall eVar2 : this.f16791c) {
            if (!eVar2.m7155c() && eVar2.f16830b != cVar && (m = eVar2.f16830b.m7052m()) != null && m3.equals(m)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    private boolean m7216f(DownloadTask cVar) {
        return m7224a(cVar, null, null);
    }

    /* renamed from: a */
    private boolean m7224a(DownloadTask cVar, Collection<DownloadTask> collection, Collection<DownloadTask> collection2) {
        return m7223a(cVar, this.f16790b, collection, collection2) || m7223a(cVar, this.f16791c, collection, collection2) || m7223a(cVar, this.f16792d, collection, collection2);
    }

    /* renamed from: c */
    boolean m7219c(DownloadTask cVar) {
        return m7225a(cVar, null);
    }

    /* renamed from: a */
    boolean m7225a(DownloadTask cVar, Collection<DownloadTask> collection) {
        if (!cVar.m7057e() || !StatusUtil.m7013a(cVar)) {
            return false;
        }
        if (cVar.mo7036d() == null && !OkDownload.m7017j().m7020g().m7125a(cVar)) {
            return false;
        }
        OkDownload.m7017j().m7020g().m7122a(cVar, this.f16797i);
        if (collection != null) {
            collection.add(cVar);
            return true;
        }
        OkDownload.m7017j().m7025b().m7236a().taskEnd(cVar, EndCause.COMPLETED, null);
        return true;
    }

    /* renamed from: a */
    boolean m7223a(DownloadTask cVar, Collection<DownloadCall> collection, Collection<DownloadTask> collection2, Collection<DownloadTask> collection3) {
        CallbackDispatcher b = OkDownload.m7017j().m7025b();
        Iterator<DownloadCall> it2 = collection.iterator();
        while (it2.hasNext()) {
            DownloadCall next = it2.next();
            if (!next.m7155c()) {
                if (!next.m7161a(cVar)) {
                    File f = next.m7151f();
                    File m = cVar.m7052m();
                    if (!(f == null || m == null || !f.equals(m))) {
                        if (collection3 != null) {
                            collection3.add(cVar);
                        } else {
                            b.m7236a().taskEnd(cVar, EndCause.FILE_BUSY, null);
                        }
                        return true;
                    }
                } else if (next.m7153d()) {
                    C3609c.m7258b("DownloadDispatcher", "task: " + cVar.mo7037c() + " is finishing, move it to finishing list");
                    this.f16793e.add(next);
                    it2.remove();
                    return false;
                } else {
                    if (collection2 != null) {
                        collection2.add(cVar);
                    } else {
                        b.m7236a().taskEnd(cVar, EndCause.SAME_TASK_BUSY, null);
                    }
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: b */
    private synchronized void m7222b() {
        if (this.f16796h.get() <= 0) {
            if (m7220c() < this.f16789a) {
                if (!this.f16790b.isEmpty()) {
                    Iterator<DownloadCall> it2 = this.f16790b.iterator();
                    while (it2.hasNext()) {
                        DownloadCall next = it2.next();
                        it2.remove();
                        DownloadTask cVar = next.f16830b;
                        if (m7221b(cVar)) {
                            OkDownload.m7017j().m7025b().m7236a().taskEnd(cVar, EndCause.FILE_BUSY, null);
                        } else {
                            this.f16791c.add(next);
                            m7230a().execute(next);
                            if (m7220c() >= this.f16789a) {
                                return;
                            }
                        }
                    }
                }
            }
        }
    }

    /* renamed from: c */
    private int m7220c() {
        return this.f16791c.size() - this.f16794f.get();
    }

    /* renamed from: a */
    public static void m7229a(int i) {
        DownloadDispatcher a = OkDownload.m7017j().m7027a();
        if (a.getClass() == DownloadDispatcher.class) {
            a.f16789a = Math.max(1, i);
            return;
        }
        throw new IllegalStateException("The current dispatcher is " + a + " not DownloadDispatcher exactly!");
    }
}
