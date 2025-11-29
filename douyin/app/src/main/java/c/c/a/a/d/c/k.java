package c.c.a.a.d.c;

import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.List;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
final class k {

    /* renamed from: a  reason: collision with root package name */
    private final ConcurrentHashMap<j, List<Throwable>> f2721a = new ConcurrentHashMap<>(16, 0.75f, 10);

    /* renamed from: b  reason: collision with root package name */
    private final ReferenceQueue<Throwable> f2722b = new ReferenceQueue<>();

    public final List<Throwable> a(Throwable th, boolean z) {
        Reference<? extends Throwable> poll = this.f2722b.poll();
        while (poll != null) {
            this.f2721a.remove(poll);
            poll = this.f2722b.poll();
        }
        List<Throwable> list = this.f2721a.get(new j(th, null));
        if (list != null) {
            return list;
        }
        Vector vector = new Vector(2);
        List<Throwable> putIfAbsent = this.f2721a.putIfAbsent(new j(th, this.f2722b), vector);
        return putIfAbsent == null ? vector : putIfAbsent;
    }
}
