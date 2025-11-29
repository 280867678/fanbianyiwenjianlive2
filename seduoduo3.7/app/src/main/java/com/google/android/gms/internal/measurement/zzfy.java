package com.google.android.gms.internal.measurement;

import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.List;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public final class zzfy {

    /* renamed from: a */
    public final ConcurrentHashMap<zzgb, List<Throwable>> f20497a = new ConcurrentHashMap<>(16, 0.75f, 10);

    /* renamed from: b */
    public final ReferenceQueue<Throwable> f20498b = new ReferenceQueue<>();

    /* renamed from: a */
    public final List<Throwable> m23815a(Throwable th, boolean z) {
        Reference<? extends Throwable> poll = this.f20498b.poll();
        while (poll != null) {
            this.f20497a.remove(poll);
            poll = this.f20498b.poll();
        }
        List<Throwable> list = this.f20497a.get(new zzgb(th, null));
        if (list != null) {
            return list;
        }
        Vector vector = new Vector(2);
        List<Throwable> putIfAbsent = this.f20497a.putIfAbsent(new zzgb(th, this.f20498b), vector);
        return putIfAbsent == null ? vector : putIfAbsent;
    }
}
