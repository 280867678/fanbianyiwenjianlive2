package com.google.android.gms.internal.measurement;

import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.List;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.cj */
/* loaded from: classes.dex */
final class C3501cj {

    /* renamed from: a */
    private final ConcurrentHashMap<C3500ci, List<Throwable>> f22055a = new ConcurrentHashMap<>(16, 0.75f, 10);

    /* renamed from: b */
    private final ReferenceQueue<Throwable> f22056b = new ReferenceQueue<>();

    /* renamed from: a */
    public final List<Throwable> m20707a(Throwable th, boolean z) {
        Reference<? extends Throwable> poll = this.f22056b.poll();
        while (poll != null) {
            this.f22055a.remove(poll);
            poll = this.f22056b.poll();
        }
        List<Throwable> list = this.f22055a.get(new C3500ci(th, null));
        if (list != null) {
            return list;
        }
        Vector vector = new Vector(2);
        List<Throwable> putIfAbsent = this.f22055a.putIfAbsent(new C3500ci(th, this.f22056b), vector);
        return putIfAbsent == null ? vector : putIfAbsent;
    }
}
