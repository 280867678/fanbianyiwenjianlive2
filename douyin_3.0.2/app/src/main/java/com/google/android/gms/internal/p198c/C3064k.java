package com.google.android.gms.internal.p198c;

import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.List;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.google.android.gms.internal.c.k */
/* loaded from: classes.dex */
final class C3064k {

    /* renamed from: a */
    private final ConcurrentHashMap<C3063j, List<Throwable>> f19907a = new ConcurrentHashMap<>(16, 0.75f, 10);

    /* renamed from: b */
    private final ReferenceQueue<Throwable> f19908b = new ReferenceQueue<>();

    /* renamed from: a */
    public final List<Throwable> m18231a(Throwable th, boolean z) {
        Reference<? extends Throwable> poll = this.f19908b.poll();
        while (poll != null) {
            this.f19907a.remove(poll);
            poll = this.f19908b.poll();
        }
        List<Throwable> list = this.f19907a.get(new C3063j(th, null));
        if (list != null) {
            return list;
        }
        Vector vector = new Vector(2);
        List<Throwable> putIfAbsent = this.f19907a.putIfAbsent(new C3063j(th, this.f19908b), vector);
        return putIfAbsent == null ? vector : putIfAbsent;
    }
}
