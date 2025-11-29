package com.google.android.gms.internal.measurement;

import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.List;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.cj */
/* loaded from: classes.dex */
final class C3138cj {

    /* renamed from: a */
    private final ConcurrentHashMap<C3137ci, List<Throwable>> f20029a = new ConcurrentHashMap<>(16, 0.75f, 10);

    /* renamed from: b */
    private final ReferenceQueue<Throwable> f20030b = new ReferenceQueue<>();

    /* renamed from: a */
    public final List<Throwable> m18122a(Throwable th, boolean z) {
        Reference<? extends Throwable> poll = this.f20030b.poll();
        while (poll != null) {
            this.f20029a.remove(poll);
            poll = this.f20030b.poll();
        }
        List<Throwable> list = this.f20029a.get(new C3137ci(th, null));
        if (list != null) {
            return list;
        }
        Vector vector = new Vector(2);
        List<Throwable> putIfAbsent = this.f20029a.putIfAbsent(new C3137ci(th, this.f20030b), vector);
        return putIfAbsent == null ? vector : putIfAbsent;
    }
}
