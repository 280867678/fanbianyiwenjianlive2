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
import okhttp3.RealCall;
import okhttp3.internal.C7516c;

/* renamed from: okhttp3.p */
/* loaded from: classes2.dex */
public final class Dispatcher {

    /* renamed from: a */
    static final /* synthetic */ boolean f37286a = !Dispatcher.class.desiredAssertionStatus();
    @Nullable

    /* renamed from: d */
    private Runnable f37289d;
    @Nullable

    /* renamed from: e */
    private ExecutorService f37290e;

    /* renamed from: b */
    private int f37287b = 64;

    /* renamed from: c */
    private int f37288c = 5;

    /* renamed from: f */
    private final Deque<RealCall.C7477a> f37291f = new ArrayDeque();

    /* renamed from: g */
    private final Deque<RealCall.C7477a> f37292g = new ArrayDeque();

    /* renamed from: h */
    private final Deque<RealCall> f37293h = new ArrayDeque();

    public Dispatcher(ExecutorService executorService) {
        this.f37290e = executorService;
    }

    public Dispatcher() {
    }

    /* renamed from: a */
    public synchronized ExecutorService m1123a() {
        if (this.f37290e == null) {
            this.f37290e = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), C7516c.m1631a("OkHttp Dispatcher", false));
        }
        return this.f37290e;
    }

    /* renamed from: a */
    public void m1122a(int i) {
        if (i >= 1) {
            synchronized (this) {
                this.f37287b = i;
            }
            m1106i();
            return;
        }
        throw new IllegalArgumentException("max < 1: " + i);
    }

    /* renamed from: b */
    public synchronized int m1117b() {
        return this.f37287b;
    }

    /* renamed from: b */
    public void m1116b(int i) {
        if (i >= 1) {
            synchronized (this) {
                this.f37288c = i;
            }
            m1106i();
            return;
        }
        throw new IllegalArgumentException("max < 1: " + i);
    }

    /* renamed from: c */
    public synchronized int m1113c() {
        return this.f37288c;
    }

    /* renamed from: a */
    public synchronized void m1121a(@Nullable Runnable runnable) {
        this.f37289d = runnable;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m1119a(RealCall.C7477a aVar) {
        synchronized (this) {
            this.f37291f.add(aVar);
        }
        m1106i();
    }

    /* renamed from: d */
    public synchronized void m1111d() {
        for (RealCall.C7477a aVar : this.f37291f) {
            aVar.m1893c().mo1743c();
        }
        for (RealCall.C7477a aVar2 : this.f37292g) {
            aVar2.m1893c().mo1743c();
        }
        for (RealCall aaVar : this.f37293h) {
            aaVar.mo1743c();
        }
    }

    /* renamed from: i */
    private boolean m1106i() {
        int i;
        boolean z;
        if (f37286a || !Thread.holdsLock(this)) {
            ArrayList arrayList = new ArrayList();
            synchronized (this) {
                Iterator<RealCall.C7477a> it = this.f37291f.iterator();
                while (it.hasNext()) {
                    RealCall.C7477a next = it.next();
                    if (this.f37292g.size() >= this.f37287b) {
                        break;
                    } else if (m1112c(next) < this.f37288c) {
                        it.remove();
                        arrayList.add(next);
                        this.f37292g.add(next);
                    }
                }
                z = m1107h() > 0;
            }
            int size = arrayList.size();
            for (i = 0; i < size; i++) {
                ((RealCall.C7477a) arrayList.get(i)).m1895a(m1123a());
            }
            return z;
        }
        throw new AssertionError();
    }

    /* renamed from: c */
    private int m1112c(RealCall.C7477a aVar) {
        int i = 0;
        for (RealCall.C7477a aVar2 : this.f37292g) {
            if (!aVar2.m1893c().f36384e && aVar2.m1896a().equals(aVar.m1896a())) {
                i++;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized void m1118a(RealCall aaVar) {
        this.f37293h.add(aaVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m1115b(RealCall.C7477a aVar) {
        m1120a(this.f37292g, aVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m1114b(RealCall aaVar) {
        m1120a(this.f37293h, aaVar);
    }

    /* renamed from: a */
    private <T> void m1120a(Deque<T> deque, T t) {
        Runnable runnable;
        synchronized (this) {
            if (deque.remove(t)) {
                runnable = this.f37289d;
            } else {
                throw new AssertionError("Call wasn't in-flight!");
            }
        }
        if (!m1106i() && runnable != null) {
            runnable.run();
        }
    }

    /* renamed from: e */
    public synchronized List<AbstractC7499e> m1110e() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (RealCall.C7477a aVar : this.f37291f) {
            arrayList.add(aVar.m1893c());
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* renamed from: f */
    public synchronized List<AbstractC7499e> m1109f() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        arrayList.addAll(this.f37293h);
        for (RealCall.C7477a aVar : this.f37292g) {
            arrayList.add(aVar.m1893c());
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* renamed from: g */
    public synchronized int m1108g() {
        return this.f37291f.size();
    }

    /* renamed from: h */
    public synchronized int m1107h() {
        return this.f37292g.size() + this.f37293h.size();
    }
}
