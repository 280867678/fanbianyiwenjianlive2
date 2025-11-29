package p063c.p245l.p246a;

import java.util.concurrent.Exchanger;
import java.util.concurrent.TimeUnit;

/* renamed from: c.l.a.e */
/* loaded from: classes.dex */
public class C3167e<V> extends Exchanger<V> {

    /* renamed from: a */
    private V f13196a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m14906a(V v) {
        this.f13196a = v;
    }

    @Override // java.util.concurrent.Exchanger
    public V exchange(V v) {
        try {
            return this.f13196a;
        } finally {
            this.f13196a = null;
        }
    }

    @Override // java.util.concurrent.Exchanger
    public V exchange(V v, long j, TimeUnit timeUnit) {
        return exchange(this.f13196a);
    }
}
