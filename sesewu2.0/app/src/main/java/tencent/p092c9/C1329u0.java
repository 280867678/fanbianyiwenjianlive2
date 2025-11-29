package tencent.p092c9;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;

/* compiled from: Sets.java */
/* renamed from: tencent.c9.u0 */
/* loaded from: classes.dex */
public final class C1329u0 extends AbstractC1335w0<E> {

    /* renamed from: a */
    public final /* synthetic */ Set f6757a;

    /* renamed from: b */
    public final /* synthetic */ Set f6758b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1329u0(Set set, Set set2) {
        super(null);
        this.f6757a = set;
        this.f6758b = set2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return this.f6757a.contains(obj) && this.f6758b.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection<?> collection) {
        return this.f6757a.containsAll(collection) && this.f6758b.containsAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return Collections.disjoint(this.f6758b, this.f6757a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return new C1328t0(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        int i = 0;
        for (Object obj : this.f6757a) {
            if (this.f6758b.contains(obj)) {
                i++;
            }
        }
        return i;
    }
}
