package com.google.android.gms.internal.p218c;

import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.List;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.google.android.gms.internal.c.k */
/* loaded from: classes.dex */
final class C3427k {

    /* renamed from: a */
    private final ConcurrentHashMap<C3426j, List<Throwable>> f21933a = new ConcurrentHashMap<>(16, 0.75f, 10);

    /* renamed from: b */
    private final ReferenceQueue<Throwable> f21934b = new ReferenceQueue<>();

    /* renamed from: a */
    public final List<Throwable> m20816a(Throwable th, boolean z) {
        Reference<? extends Throwable> poll = this.f21934b.poll();
        while (poll != null) {
            this.f21933a.remove(poll);
            poll = this.f21934b.poll();
        }
        List<Throwable> list = this.f21933a.get(new C3426j(th, null));
        if (list != null) {
            return list;
        }
        Vector vector = new Vector(2);
        List<Throwable> putIfAbsent = this.f21933a.putIfAbsent(new C3426j(th, this.f21934b), vector);
        return putIfAbsent == null ? vector : putIfAbsent;
    }
}
