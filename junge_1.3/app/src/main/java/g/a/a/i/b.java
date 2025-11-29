package g.a.a.i;

import g.a.a.j.c;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes.dex */
public class b<T> implements a<Long, T> {

    /* renamed from: a  reason: collision with root package name */
    public final c<Reference<T>> f3498a = new c<>();

    /* renamed from: b  reason: collision with root package name */
    public final ReentrantLock f3499b = new ReentrantLock();

    @Override // g.a.a.i.a
    public void a(Long l, Object obj) {
        this.f3498a.b(l.longValue(), new WeakReference(obj));
    }

    @Override // g.a.a.i.a
    public boolean b(Long l, Object obj) {
        boolean z;
        Long l2 = l;
        this.f3499b.lock();
        try {
            if (h(l2.longValue()) != obj || obj == null) {
                z = false;
            } else {
                remove(l2);
                z = true;
            }
            return z;
        } finally {
            this.f3499b.unlock();
        }
    }

    @Override // g.a.a.i.a
    public void c() {
        this.f3499b.unlock();
    }

    @Override // g.a.a.i.a
    public void clear() {
        this.f3499b.lock();
        try {
            c<Reference<T>> cVar = this.f3498a;
            cVar.f3517d = 0;
            Arrays.fill(cVar.f3514a, (Object) null);
        } finally {
            this.f3499b.unlock();
        }
    }

    @Override // g.a.a.i.a
    public void d(Iterable<Long> iterable) {
        this.f3499b.lock();
        try {
            for (Long l : iterable) {
                this.f3498a.c(l.longValue());
            }
        } finally {
            this.f3499b.unlock();
        }
    }

    @Override // g.a.a.i.a
    public void e() {
        this.f3499b.lock();
    }

    @Override // g.a.a.i.a
    public Object f(Long l) {
        Reference<T> a2 = this.f3498a.a(l.longValue());
        if (a2 != null) {
            return a2.get();
        }
        return null;
    }

    @Override // g.a.a.i.a
    public void g(int i) {
        c<Reference<T>> cVar = this.f3498a;
        cVar.getClass();
        cVar.d((i * 5) / 3);
    }

    @Override // g.a.a.i.a
    public Object get(Long l) {
        return h(l.longValue());
    }

    public T h(long j) {
        this.f3499b.lock();
        try {
            Reference<T> a2 = this.f3498a.a(j);
            if (a2 != null) {
                return a2.get();
            }
            return null;
        } finally {
            this.f3499b.unlock();
        }
    }

    public void i(long j, T t) {
        this.f3499b.lock();
        try {
            this.f3498a.b(j, new WeakReference(t));
        } finally {
            this.f3499b.unlock();
        }
    }

    /* renamed from: j */
    public void remove(Long l) {
        this.f3499b.lock();
        try {
            this.f3498a.c(l.longValue());
        } finally {
            this.f3499b.unlock();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // g.a.a.i.a
    public void put(Long l, Object obj) {
        i(l.longValue(), obj);
    }
}
