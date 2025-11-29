package d.b.a.q.p.z;

import d.b.a.q.p.z.m;
import d.b.a.w.l;
import java.util.Queue;

/* compiled from: BaseKeyPool.java */
/* loaded from: classes.dex */
abstract class d<T extends m> {

    /* renamed from: b  reason: collision with root package name */
    private static final int f6759b = 20;

    /* renamed from: a  reason: collision with root package name */
    private final Queue<T> f6760a = l.a(20);

    abstract T a();

    public void a(T t) {
        if (this.f6760a.size() < 20) {
            this.f6760a.offer(t);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public T b() {
        T poll = this.f6760a.poll();
        return poll == null ? a() : poll;
    }
}
