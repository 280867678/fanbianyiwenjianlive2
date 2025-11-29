package kotlin.collections;

import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.markers.KMarkers;

/* compiled from: AbstractMap.kt */
/* loaded from: classes.dex */
public final class AbstractMap$values$1$iterator$1 implements Iterator<V>, KMarkers {

    /* renamed from: a */
    public final /* synthetic */ Iterator f40261a;

    public AbstractMap$values$1$iterator$1(Iterator it) {
        this.f40261a = it;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f40261a.hasNext();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [V, java.lang.Object] */
    @Override // java.util.Iterator
    public V next() {
        return ((Map.Entry) this.f40261a.next()).getValue();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
