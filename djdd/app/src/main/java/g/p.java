package g;

import g.b0;
import g.k0.c;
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

/* compiled from: Dispatcher.java */
/* loaded from: classes.dex */
public final class p {

    /* renamed from: h  reason: collision with root package name */
    static final /* synthetic */ boolean f12368h = false;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private Runnable f12371c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private ExecutorService f12372d;

    /* renamed from: a  reason: collision with root package name */
    private int f12369a = 64;

    /* renamed from: b  reason: collision with root package name */
    private int f12370b = 5;

    /* renamed from: e  reason: collision with root package name */
    private final Deque<b0.b> f12373e = new ArrayDeque();

    /* renamed from: f  reason: collision with root package name */
    private final Deque<b0.b> f12374f = new ArrayDeque();

    /* renamed from: g  reason: collision with root package name */
    private final Deque<b0> f12375g = new ArrayDeque();

    public p(ExecutorService executorService) {
        this.f12372d = executorService;
    }

    private boolean i() {
        int i2;
        boolean z;
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            Iterator<b0.b> it = this.f12373e.iterator();
            while (it.hasNext()) {
                b0.b next = it.next();
                if (this.f12374f.size() >= this.f12369a) {
                    break;
                } else if (c(next) < this.f12370b) {
                    it.remove();
                    arrayList.add(next);
                    this.f12374f.add(next);
                }
            }
            z = h() > 0;
        }
        int size = arrayList.size();
        for (i2 = 0; i2 < size; i2++) {
            ((b0.b) arrayList.get(i2)).a(b());
        }
        return z;
    }

    public void a(int i2) {
        if (i2 >= 1) {
            synchronized (this) {
                this.f12369a = i2;
            }
            i();
            return;
        }
        throw new IllegalArgumentException("max < 1: " + i2);
    }

    public synchronized ExecutorService b() {
        if (this.f12372d == null) {
            this.f12372d = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), c.a("OkHttp Dispatcher", false));
        }
        return this.f12372d;
    }

    public synchronized int c() {
        return this.f12369a;
    }

    public synchronized int d() {
        return this.f12370b;
    }

    public synchronized List<e> e() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (b0.b bVar : this.f12373e) {
            arrayList.add(bVar.c());
        }
        return Collections.unmodifiableList(arrayList);
    }

    public synchronized int f() {
        return this.f12373e.size();
    }

    public synchronized List<e> g() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        arrayList.addAll(this.f12375g);
        for (b0.b bVar : this.f12374f) {
            arrayList.add(bVar.c());
        }
        return Collections.unmodifiableList(arrayList);
    }

    public synchronized int h() {
        return this.f12374f.size() + this.f12375g.size();
    }

    private int c(b0.b bVar) {
        int i2 = 0;
        for (b0.b bVar2 : this.f12374f) {
            if (!bVar2.c().f11735f && bVar2.d().equals(bVar.d())) {
                i2++;
            }
        }
        return i2;
    }

    public void b(int i2) {
        if (i2 >= 1) {
            synchronized (this) {
                this.f12370b = i2;
            }
            i();
            return;
        }
        throw new IllegalArgumentException("max < 1: " + i2);
    }

    public synchronized void a(@Nullable Runnable runnable) {
        this.f12371c = runnable;
    }

    public p() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(b0.b bVar) {
        synchronized (this) {
            this.f12373e.add(bVar);
        }
        i();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(b0.b bVar) {
        a(this.f12374f, bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(b0 b0Var) {
        a(this.f12375g, b0Var);
    }

    public synchronized void a() {
        for (b0.b bVar : this.f12373e) {
            bVar.c().cancel();
        }
        for (b0.b bVar2 : this.f12374f) {
            bVar2.c().cancel();
        }
        for (b0 b0Var : this.f12375g) {
            b0Var.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void a(b0 b0Var) {
        this.f12375g.add(b0Var);
    }

    private <T> void a(Deque<T> deque, T t) {
        Runnable runnable;
        synchronized (this) {
            if (deque.remove(t)) {
                runnable = this.f12371c;
            } else {
                throw new AssertionError("Call wasn't in-flight!");
            }
        }
        if (!i() && runnable != null) {
            runnable.run();
        }
    }
}
