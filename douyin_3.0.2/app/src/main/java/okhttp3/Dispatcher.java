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
import okhttp3.internal.C6448c;

/* renamed from: okhttp3.p */
/* loaded from: classes2.dex */
public final class Dispatcher {

    /* renamed from: a */
    static final /* synthetic */ boolean f33768a = !Dispatcher.class.desiredAssertionStatus();
    @Nullable

    /* renamed from: d */
    private Runnable f33771d;
    @Nullable

    /* renamed from: e */
    private ExecutorService f33772e;

    /* renamed from: b */
    private int f33769b = 64;

    /* renamed from: c */
    private int f33770c = 5;

    /* renamed from: f */
    private final Deque<RealCall.C6409a> f33773f = new ArrayDeque();

    /* renamed from: g */
    private final Deque<RealCall.C6409a> f33774g = new ArrayDeque();

    /* renamed from: h */
    private final Deque<RealCall> f33775h = new ArrayDeque();

    public Dispatcher(ExecutorService executorService) {
        this.f33772e = executorService;
    }

    public Dispatcher() {
    }

    /* renamed from: a */
    public synchronized ExecutorService m1123a() {
        if (this.f33772e == null) {
            this.f33772e = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), C6448c.m1631a("OkHttp Dispatcher", false));
        }
        return this.f33772e;
    }

    /* renamed from: a */
    public void m1122a(int i) {
        if (i >= 1) {
            synchronized (this) {
                this.f33769b = i;
            }
            m1106i();
            return;
        }
        throw new IllegalArgumentException("max < 1: " + i);
    }

    /* renamed from: b */
    public synchronized int m1117b() {
        return this.f33769b;
    }

    /* renamed from: b */
    public void m1116b(int i) {
        if (i >= 1) {
            synchronized (this) {
                this.f33770c = i;
            }
            m1106i();
            return;
        }
        throw new IllegalArgumentException("max < 1: " + i);
    }

    /* renamed from: c */
    public synchronized int m1113c() {
        return this.f33770c;
    }

    /* renamed from: a */
    public synchronized void m1121a(@Nullable Runnable runnable) {
        this.f33771d = runnable;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m1119a(RealCall.C6409a aVar) {
        synchronized (this) {
            this.f33773f.add(aVar);
        }
        m1106i();
    }

    /* renamed from: d */
    public synchronized void m1111d() {
        for (RealCall.C6409a aVar : this.f33773f) {
            aVar.m1893c().mo1743c();
        }
        for (RealCall.C6409a aVar2 : this.f33774g) {
            aVar2.m1893c().mo1743c();
        }
        for (RealCall aaVar : this.f33775h) {
            aaVar.mo1743c();
        }
    }

    /* renamed from: i */
    private boolean m1106i() {
        int i;
        boolean z;
        if (f33768a || !Thread.holdsLock(this)) {
            ArrayList arrayList = new ArrayList();
            synchronized (this) {
                Iterator<RealCall.C6409a> it = this.f33773f.iterator();
                while (it.hasNext()) {
                    RealCall.C6409a next = it.next();
                    if (this.f33774g.size() >= this.f33769b) {
                        break;
                    } else if (m1112c(next) < this.f33770c) {
                        it.remove();
                        arrayList.add(next);
                        this.f33774g.add(next);
                    }
                }
                z = m1107h() > 0;
            }
            int size = arrayList.size();
            for (i = 0; i < size; i++) {
                ((RealCall.C6409a) arrayList.get(i)).m1895a(m1123a());
            }
            return z;
        }
        throw new AssertionError();
    }

    /* renamed from: c */
    private int m1112c(RealCall.C6409a aVar) {
        int i = 0;
        for (RealCall.C6409a aVar2 : this.f33774g) {
            if (!aVar2.m1893c().f32866e && aVar2.m1896a().equals(aVar.m1896a())) {
                i++;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized void m1118a(RealCall aaVar) {
        this.f33775h.add(aaVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m1115b(RealCall.C6409a aVar) {
        m1120a(this.f33774g, aVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m1114b(RealCall aaVar) {
        m1120a(this.f33775h, aaVar);
    }

    /* renamed from: a */
    private <T> void m1120a(Deque<T> deque, T t) {
        Runnable runnable;
        synchronized (this) {
            if (deque.remove(t)) {
                runnable = this.f33771d;
            } else {
                throw new AssertionError("Call wasn't in-flight!");
            }
        }
        if (!m1106i() && runnable != null) {
            runnable.run();
        }
    }

    /* renamed from: e */
    public synchronized List<AbstractC6431e> m1110e() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (RealCall.C6409a aVar : this.f33773f) {
            arrayList.add(aVar.m1893c());
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* renamed from: f */
    public synchronized List<AbstractC6431e> m1109f() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        arrayList.addAll(this.f33775h);
        for (RealCall.C6409a aVar : this.f33774g) {
            arrayList.add(aVar.m1893c());
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* renamed from: g */
    public synchronized int m1108g() {
        return this.f33773f.size();
    }

    /* renamed from: h */
    public synchronized int m1107h() {
        return this.f33774g.size() + this.f33775h.size();
    }
}
