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
import okhttp3.a0;
import okhttp3.i0.c;

/* compiled from: Dispatcher.java */
/* loaded from: classes2.dex */
public final class p {
    static final /* synthetic */ boolean h = false;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private Runnable f10533c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private ExecutorService f10534d;

    /* renamed from: a  reason: collision with root package name */
    private int f10531a = 64;

    /* renamed from: b  reason: collision with root package name */
    private int f10532b = 5;
    private final Deque<a0.b> e = new ArrayDeque();
    private final Deque<a0.b> f = new ArrayDeque();
    private final Deque<a0> g = new ArrayDeque();

    public p(ExecutorService executorService) {
        this.f10534d = executorService;
    }

    private boolean i() {
        int i;
        boolean z;
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            Iterator<a0.b> it = this.e.iterator();
            while (it.hasNext()) {
                a0.b next = it.next();
                if (this.f.size() >= this.f10531a) {
                    break;
                } else if (c(next) < this.f10532b) {
                    it.remove();
                    arrayList.add(next);
                    this.f.add(next);
                }
            }
            z = h() > 0;
        }
        int size = arrayList.size();
        for (i = 0; i < size; i++) {
            ((a0.b) arrayList.get(i)).a(b());
        }
        return z;
    }

    public void a(int i) {
        if (i >= 1) {
            synchronized (this) {
                this.f10531a = i;
            }
            i();
            return;
        }
        throw new IllegalArgumentException("max < 1: " + i);
    }

    public synchronized ExecutorService b() {
        if (this.f10534d == null) {
            this.f10534d = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), c.a("OkHttp Dispatcher", false));
        }
        return this.f10534d;
    }

    public synchronized int c() {
        return this.f10531a;
    }

    public synchronized int d() {
        return this.f10532b;
    }

    public synchronized List<e> e() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (a0.b bVar : this.e) {
            arrayList.add(bVar.c());
        }
        return Collections.unmodifiableList(arrayList);
    }

    public synchronized int f() {
        return this.e.size();
    }

    public synchronized List<e> g() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        arrayList.addAll(this.g);
        for (a0.b bVar : this.f) {
            arrayList.add(bVar.c());
        }
        return Collections.unmodifiableList(arrayList);
    }

    public synchronized int h() {
        return this.f.size() + this.g.size();
    }

    private int c(a0.b bVar) {
        int i = 0;
        for (a0.b bVar2 : this.f) {
            if (!bVar2.c().t0 && bVar2.d().equals(bVar.d())) {
                i++;
            }
        }
        return i;
    }

    public void b(int i) {
        if (i >= 1) {
            synchronized (this) {
                this.f10532b = i;
            }
            i();
            return;
        }
        throw new IllegalArgumentException("max < 1: " + i);
    }

    public synchronized void a(@Nullable Runnable runnable) {
        this.f10533c = runnable;
    }

    public p() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(a0.b bVar) {
        synchronized (this) {
            this.e.add(bVar);
        }
        i();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(a0.b bVar) {
        a(this.f, bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(a0 a0Var) {
        a(this.g, a0Var);
    }

    public synchronized void a() {
        for (a0.b bVar : this.e) {
            bVar.c().cancel();
        }
        for (a0.b bVar2 : this.f) {
            bVar2.c().cancel();
        }
        for (a0 a0Var : this.g) {
            a0Var.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void a(a0 a0Var) {
        this.g.add(a0Var);
    }

    private <T> void a(Deque<T> deque, T t) {
        Runnable runnable;
        synchronized (this) {
            if (deque.remove(t)) {
                runnable = this.f10533c;
            } else {
                throw new AssertionError("Call wasn't in-flight!");
            }
        }
        if (!i() && runnable != null) {
            runnable.run();
        }
    }
}
