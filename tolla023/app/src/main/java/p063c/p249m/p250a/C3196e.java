package p063c.p249m.p250a;

import java.util.concurrent.Exchanger;
import java.util.concurrent.TimeUnit;

/* renamed from: c.m.a.e */
/* loaded from: classes.dex */
public class C3196e<V> extends Exchanger<V> {

    /* renamed from: a */
    private V f13251a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m15893a(V v) {
        this.f13251a = v;
    }

    @Override // java.util.concurrent.Exchanger
    public V exchange(V v) {
        try {
            return this.f13251a;
        } finally {
            this.f13251a = null;
        }
    }

    @Override // java.util.concurrent.Exchanger
    public V exchange(V v, long j, TimeUnit timeUnit) {
        return exchange(this.f13251a);
    }
}
