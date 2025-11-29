package okhttp3;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import okhttp3.C19968aa;
import okhttp3.internal.C20026c;

/* renamed from: okhttp3.p */
/* loaded from: classes3.dex */
public final class C20144p {

    /* renamed from: a */
    static final /* synthetic */ boolean f62240a = !C20144p.class.desiredAssertionStatus();
    @Nullable

    /* renamed from: d */
    private Runnable f62243d;
    @Nullable

    /* renamed from: e */
    private ExecutorService f62244e;

    /* renamed from: b */
    private int f62241b = 64;

    /* renamed from: c */
    private int f62242c = 5;

    /* renamed from: f */
    private final Deque<C19968aa.C19970a> f62245f = new ArrayDeque();

    /* renamed from: g */
    private final Deque<C19968aa.C19970a> f62246g = new ArrayDeque();

    /* renamed from: h */
    private final Deque<C19968aa> f62247h = new ArrayDeque();

    public C20144p(ExecutorService executorService) {
        this.f62244e = executorService;
    }

    public C20144p() {
    }

    /* renamed from: a */
    public synchronized ExecutorService m7808a() {
        if (this.f62244e == null) {
            this.f62244e = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), C20026c.m8326a("OkHttp Dispatcher", false));
        }
        return this.f62244e;
    }

    /* renamed from: a */
    public void m7807a(int i) {
        if (i >= 1) {
            synchronized (this) {
                this.f62241b = i;
            }
            m7791i();
            return;
        }
        throw new IllegalArgumentException("max < 1: " + i);
    }

    /* renamed from: b */
    public synchronized int m7802b() {
        return this.f62241b;
    }

    /* renamed from: b */
    public void m7801b(int i) {
        if (i >= 1) {
            synchronized (this) {
                this.f62242c = i;
            }
            m7791i();
            return;
        }
        throw new IllegalArgumentException("max < 1: " + i);
    }

    /* renamed from: c */
    public synchronized int m7798c() {
        return this.f62242c;
    }

    /* renamed from: a */
    public synchronized void m7806a(@Nullable Runnable runnable) {
        this.f62243d = runnable;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m7804a(C19968aa.C19970a aVar) {
        synchronized (this) {
            this.f62245f.add(aVar);
        }
        m7791i();
    }

    /* renamed from: d */
    public synchronized void m7796d() {
        for (C19968aa.C19970a aVar : this.f62245f) {
            aVar.m8573c().mo8428c();
        }
        for (C19968aa.C19970a aVar2 : this.f62246g) {
            aVar2.m8573c().mo8428c();
        }
        for (C19968aa aaVar : this.f62247h) {
            aaVar.mo8428c();
        }
    }

    /* renamed from: i */
    private boolean m7791i() {
        int i;
        boolean z;
        if (f62240a || !Thread.holdsLock(this)) {
            ArrayList arrayList = new ArrayList();
            synchronized (this) {
                Iterator<C19968aa.C19970a> it2 = this.f62245f.iterator();
                while (it2.hasNext()) {
                    C19968aa.C19970a next = it2.next();
                    if (this.f62246g.size() >= this.f62241b) {
                        break;
                    } else if (m7797c(next) < this.f62242c) {
                        it2.remove();
                        arrayList.add(next);
                        this.f62246g.add(next);
                    }
                }
                z = m7792h() > 0;
            }
            int size = arrayList.size();
            for (i = 0; i < size; i++) {
                ((C19968aa.C19970a) arrayList.get(i)).m8575a(m7808a());
            }
            return z;
        }
        throw new AssertionError();
    }

    /* renamed from: c */
    private int m7797c(C19968aa.C19970a aVar) {
        int i = 0;
        for (C19968aa.C19970a aVar2 : this.f62246g) {
            if (!aVar2.m8573c().f61333e && aVar2.m8576a().equals(aVar.m8576a())) {
                i++;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized void m7803a(C19968aa aaVar) {
        this.f62247h.add(aaVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m7800b(C19968aa.C19970a aVar) {
        m7805a(this.f62246g, aVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m7799b(C19968aa aaVar) {
        m7805a(this.f62247h, aaVar);
    }

    /* renamed from: a */
    private <T> void m7805a(Deque<T> deque, T t) {
        Runnable runnable;
        synchronized (this) {
            if (deque.remove(t)) {
                runnable = this.f62243d;
            } else {
                throw new AssertionError("Call wasn't in-flight!");
            }
        }
        if (!m7791i() && runnable != null) {
            runnable.run();
        }
    }

    /* renamed from: e */
    public synchronized List<AbstractC19999e> m7795e() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (C19968aa.C19970a aVar : this.f62245f) {
            arrayList.add(aVar.m8573c());
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* renamed from: f */
    public synchronized List<AbstractC19999e> m7794f() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        arrayList.addAll(this.f62247h);
        for (C19968aa.C19970a aVar : this.f62246g) {
            arrayList.add(aVar.m8573c());
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* renamed from: g */
    public synchronized int m7793g() {
        return this.f62245f.size();
    }

    /* renamed from: h */
    public synchronized int m7792h() {
        return this.f62246g.size() + this.f62247h.size();
    }
}
