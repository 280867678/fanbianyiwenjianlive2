package p063c.p245l.p246a;

import java.util.concurrent.Exchanger;
import java.util.concurrent.TimeUnit;

/* renamed from: c.l.a.b */
/* loaded from: classes.dex */
public class C3162b<V> extends Exchanger<V> {

    /* renamed from: a */
    private final long f13183a = Thread.currentThread().getId();

    /* renamed from: b */
    private final String f13184b = Thread.currentThread().getName();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public V m14921a(V v) {
        return (V) super.exchange(v);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public V m14920b(V v, long j, TimeUnit timeUnit) {
        return (V) super.exchange(v, j, timeUnit);
    }

    @Override // java.util.concurrent.Exchanger
    public V exchange(V v) {
        long id = Thread.currentThread().getId();
        if (id == this.f13183a) {
            return (V) super.exchange(v);
        }
        throw new RuntimeException("you must call exchange in the thread id:" + id + " thread name:" + this.f13184b);
    }

    @Override // java.util.concurrent.Exchanger
    public V exchange(V v, long j, TimeUnit timeUnit) {
        long id = Thread.currentThread().getId();
        if (id == this.f13183a) {
            return (V) super.exchange(v, j, timeUnit);
        }
        throw new RuntimeException("you must call exchange in the thread id:" + id + " thread name:" + this.f13184b);
    }
}
