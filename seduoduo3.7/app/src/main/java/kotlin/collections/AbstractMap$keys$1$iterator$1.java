package kotlin.collections;

import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.markers.KMarkers;

/* compiled from: AbstractMap.kt */
/* loaded from: classes.dex */
public final class AbstractMap$keys$1$iterator$1 implements Iterator<K>, KMarkers {

    /* renamed from: a */
    public final /* synthetic */ Iterator f40260a;

    public AbstractMap$keys$1$iterator$1(Iterator it) {
        this.f40260a = it;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f40260a.hasNext();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, K] */
    @Override // java.util.Iterator
    public K next() {
        return ((Map.Entry) this.f40260a.next()).getKey();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
