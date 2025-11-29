package tencent.p092c9;

import java.util.Iterator;

/* renamed from: tencent.c9.u */
/* loaded from: classes.dex */
public class ImmutableMultimap extends UnmodifiableIterator<V> {

    /* renamed from: a */
    public Iterator<? extends ImmutableCollection<V>> f6755a;

    /* renamed from: b */
    public Iterator<V> f6756b = C1336y.f6770e;
    public final /* synthetic */ AbstractC1330v this$0;

    public ImmutableMultimap(AbstractC1330v vVar) {
        this.this$0 = vVar;
        this.f6755a = vVar.f6759d.values().iterator();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f6756b.hasNext() || this.f6755a.hasNext();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [V, java.lang.Object] */
    @Override // java.util.Iterator
    public V next() {
        if (!this.f6756b.hasNext()) {
            this.f6756b = ((ImmutableCollection) this.f6755a.next()).iterator();
        }
        return this.f6756b.next();
    }
}
