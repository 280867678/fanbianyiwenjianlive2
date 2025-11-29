package tencent.p312j9;

import java.util.Collection;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import tencent.p220ga.Provider;

/* renamed from: tencent.j9.b0 */
/* loaded from: classes.dex */
public class LazySet<T> implements Provider<Set<T>> {

    /* renamed from: b */
    public volatile Set<T> f11678b = null;

    /* renamed from: a */
    public volatile Set<Provider<T>> f11677a = Collections.newSetFromMap(new ConcurrentHashMap());

    public LazySet(Collection<Provider<T>> collection) {
        this.f11677a.addAll(collection);
    }

    @Override // tencent.p220ga.Provider
    public Object get() {
        if (this.f11678b == null) {
            synchronized (this) {
                if (this.f11678b == null) {
                    this.f11678b = Collections.newSetFromMap(new ConcurrentHashMap());
                    synchronized (this) {
                        for (Provider<T> bVar : this.f11677a) {
                            this.f11678b.add(bVar.get());
                        }
                        this.f11677a = null;
                    }
                }
            }
        }
        return Collections.unmodifiableSet(this.f11678b);
    }
}
