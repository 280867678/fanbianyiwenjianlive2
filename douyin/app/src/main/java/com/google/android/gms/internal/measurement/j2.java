package com.google.android.gms.internal.measurement;

import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.List;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* loaded from: classes.dex */
final class j2 {

    /* renamed from: a  reason: collision with root package name */
    private final ConcurrentHashMap<i2, List<Throwable>> f6246a = new ConcurrentHashMap<>(16, 0.75f, 10);

    /* renamed from: b  reason: collision with root package name */
    private final ReferenceQueue<Throwable> f6247b = new ReferenceQueue<>();

    public final List<Throwable> a(Throwable th, boolean z) {
        Reference<? extends Throwable> poll = this.f6247b.poll();
        while (poll != null) {
            this.f6246a.remove(poll);
            poll = this.f6247b.poll();
        }
        List<Throwable> list = this.f6246a.get(new i2(th, null));
        if (list != null) {
            return list;
        }
        Vector vector = new Vector(2);
        List<Throwable> putIfAbsent = this.f6246a.putIfAbsent(new i2(th, this.f6247b), vector);
        return putIfAbsent == null ? vector : putIfAbsent;
    }
}
