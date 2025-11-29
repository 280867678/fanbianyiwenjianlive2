package p063c.p245l.p246a;

import java.util.concurrent.Exchanger;
import java.util.concurrent.TimeUnit;

/* renamed from: c.l.a.b */
/* loaded from: classes.dex */
public class C3144b<V> extends Exchanger<V> {

    /* renamed from: a */
    private final long f13177a = Thread.currentThread().getId();

    /* renamed from: b */
    private final String f13178b = Thread.currentThread().getName();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public V mo10602a(V v) {
        return (V) super.exchange(v);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public V mo10603b(V v, long j, TimeUnit timeUnit) {
        return (V) super.exchange(v, j, timeUnit);
    }

    @Override // java.util.concurrent.Exchanger
    public V exchange(V v) {
        long id = Thread.currentThread().getId();
        if (id == this.f13177a) {
            return (V) super.exchange(v);
        }
        throw new RuntimeException("you must call exchange in the thread id:" + id + " thread name:" + this.f13178b);
    }

    @Override // java.util.concurrent.Exchanger
    public V exchange(V v, long j, TimeUnit timeUnit) {
        long id = Thread.currentThread().getId();
        if (id == this.f13177a) {
            return (V) super.exchange(v, j, timeUnit);
        }
        throw new RuntimeException("you must call exchange in the thread id:" + id + " thread name:" + this.f13178b);
    }
}
