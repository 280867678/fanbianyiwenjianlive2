package p063c.p249m.p250a;

import java.util.concurrent.Exchanger;
import java.util.concurrent.TimeUnit;

/* renamed from: c.m.a.b */
/* loaded from: classes.dex */
public class C3191b<V> extends Exchanger<V> {

    /* renamed from: a */
    private final long f13238a = Thread.currentThread().getId();

    /* renamed from: b */
    private final String f13239b = Thread.currentThread().getName();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public V m15908a(V v) {
        return (V) super.exchange(v);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public V m15907b(V v, long j, TimeUnit timeUnit) {
        return (V) super.exchange(v, j, timeUnit);
    }

    @Override // java.util.concurrent.Exchanger
    public V exchange(V v) {
        long id = Thread.currentThread().getId();
        if (id == this.f13238a) {
            return (V) super.exchange(v);
        }
        throw new RuntimeException("you must call exchange in the thread id:" + id + " thread name:" + this.f13239b);
    }

    @Override // java.util.concurrent.Exchanger
    public V exchange(V v, long j, TimeUnit timeUnit) {
        long id = Thread.currentThread().getId();
        if (id == this.f13238a) {
            return (V) super.exchange(v, j, timeUnit);
        }
        throw new RuntimeException("you must call exchange in the thread id:" + id + " thread name:" + this.f13239b);
    }
}
