package i.b.a;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: EventBusBuilder.java */
/* loaded from: classes.dex */
public class d {
    private static final ExecutorService l = Executors.newCachedThreadPool();

    /* renamed from: e  reason: collision with root package name */
    boolean f12618e;

    /* renamed from: g  reason: collision with root package name */
    boolean f12620g;

    /* renamed from: h  reason: collision with root package name */
    boolean f12621h;

    /* renamed from: j  reason: collision with root package name */
    List<Class<?>> f12623j;

    /* renamed from: k  reason: collision with root package name */
    List<i.b.a.p.d> f12624k;

    /* renamed from: a  reason: collision with root package name */
    boolean f12614a = true;

    /* renamed from: b  reason: collision with root package name */
    boolean f12615b = true;

    /* renamed from: c  reason: collision with root package name */
    boolean f12616c = true;

    /* renamed from: d  reason: collision with root package name */
    boolean f12617d = true;

    /* renamed from: f  reason: collision with root package name */
    boolean f12619f = true;

    /* renamed from: i  reason: collision with root package name */
    ExecutorService f12622i = l;

    public d a(boolean z) {
        this.f12619f = z;
        return this;
    }

    public d b(boolean z) {
        this.f12620g = z;
        return this;
    }

    public d c(boolean z) {
        this.f12615b = z;
        return this;
    }

    public d d(boolean z) {
        this.f12614a = z;
        return this;
    }

    public d e(boolean z) {
        this.f12617d = z;
        return this;
    }

    public d f(boolean z) {
        this.f12616c = z;
        return this;
    }

    public d g(boolean z) {
        this.f12621h = z;
        return this;
    }

    public d h(boolean z) {
        this.f12618e = z;
        return this;
    }

    public d a(ExecutorService executorService) {
        this.f12622i = executorService;
        return this;
    }

    public c b() {
        c cVar;
        synchronized (c.class) {
            if (c.q == null) {
                c.q = a();
                cVar = c.q;
            } else {
                throw new e("Default instance already exists. It may be only set once before it's used the first time to ensure consistent behavior.");
            }
        }
        return cVar;
    }

    public d a(Class<?> cls) {
        if (this.f12623j == null) {
            this.f12623j = new ArrayList();
        }
        this.f12623j.add(cls);
        return this;
    }

    public d a(i.b.a.p.d dVar) {
        if (this.f12624k == null) {
            this.f12624k = new ArrayList();
        }
        this.f12624k.add(dVar);
        return this;
    }

    public c a() {
        return new c(this);
    }
}
