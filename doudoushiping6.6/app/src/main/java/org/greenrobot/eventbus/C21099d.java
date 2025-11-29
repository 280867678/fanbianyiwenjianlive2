package org.greenrobot.eventbus;

import android.os.Looper;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.greenrobot.eventbus.AbstractC21101f;
import org.greenrobot.eventbus.AbstractC21105g;
import org.greenrobot.eventbus.p581a.AbstractC21091d;

/* renamed from: org.greenrobot.eventbus.d */
/* loaded from: classes3.dex */
public class C21099d {

    /* renamed from: n */
    private static final ExecutorService f65515n = Executors.newCachedThreadPool();

    /* renamed from: e */
    boolean f65520e;

    /* renamed from: g */
    boolean f65522g;

    /* renamed from: h */
    boolean f65523h;

    /* renamed from: j */
    List<Class<?>> f65525j;

    /* renamed from: k */
    List<AbstractC21091d> f65526k;

    /* renamed from: l */
    AbstractC21101f f65527l;

    /* renamed from: m */
    AbstractC21105g f65528m;

    /* renamed from: a */
    boolean f65516a = true;

    /* renamed from: b */
    boolean f65517b = true;

    /* renamed from: c */
    boolean f65518c = true;

    /* renamed from: d */
    boolean f65519d = true;

    /* renamed from: f */
    boolean f65521f = true;

    /* renamed from: i */
    ExecutorService f65524i = f65515n;

    /* renamed from: a */
    public C21099d m2872a(boolean z) {
        this.f65516a = z;
        return this;
    }

    /* renamed from: b */
    public C21099d m2870b(boolean z) {
        this.f65517b = z;
        return this;
    }

    /* renamed from: c */
    public C21099d m2868c(boolean z) {
        this.f65518c = z;
        return this;
    }

    /* renamed from: d */
    public C21099d m2866d(boolean z) {
        this.f65519d = z;
        return this;
    }

    /* renamed from: e */
    public C21099d m2864e(boolean z) {
        this.f65520e = z;
        return this;
    }

    /* renamed from: f */
    public C21099d m2863f(boolean z) {
        this.f65521f = z;
        return this;
    }

    /* renamed from: a */
    public C21099d m2875a(ExecutorService executorService) {
        this.f65524i = executorService;
        return this;
    }

    /* renamed from: a */
    public C21099d m2876a(Class<?> cls) {
        if (this.f65525j == null) {
            this.f65525j = new ArrayList();
        }
        this.f65525j.add(cls);
        return this;
    }

    /* renamed from: g */
    public C21099d m2862g(boolean z) {
        this.f65522g = z;
        return this;
    }

    /* renamed from: h */
    public C21099d m2861h(boolean z) {
        this.f65523h = z;
        return this;
    }

    /* renamed from: a */
    public C21099d m2874a(AbstractC21091d dVar) {
        if (this.f65526k == null) {
            this.f65526k = new ArrayList();
        }
        this.f65526k.add(dVar);
        return this;
    }

    /* renamed from: a */
    public C21099d m2873a(AbstractC21101f fVar) {
        this.f65527l = fVar;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public AbstractC21101f m2877a() {
        AbstractC21101f fVar = this.f65527l;
        return fVar != null ? fVar : (!AbstractC21101f.C21102a.m2860a() || m2869c() == null) ? new AbstractC21101f.C21104c() : new AbstractC21101f.C21102a("EventBus");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public AbstractC21105g m2871b() {
        Object c;
        AbstractC21105g gVar = this.f65528m;
        if (gVar != null) {
            return gVar;
        }
        if (!AbstractC21101f.C21102a.m2860a() || (c = m2869c()) == null) {
            return null;
        }
        return new AbstractC21105g.C21106a((Looper) c);
    }

    /* renamed from: c */
    Object m2869c() {
        try {
            return Looper.getMainLooper();
        } catch (RuntimeException unused) {
            return null;
        }
    }

    /* renamed from: d */
    public C21094c m2867d() {
        C21094c cVar;
        synchronized (C21094c.class) {
            if (C21094c.f65486b == null) {
                C21094c.f65486b = m2865e();
                cVar = C21094c.f65486b;
            } else {
                throw new EventBusException("Default instance already exists. It may be only set once before it's used the first time to ensure consistent behavior.");
            }
        }
        return cVar;
    }

    /* renamed from: e */
    public C21094c m2865e() {
        return new C21094c(this);
    }
}
