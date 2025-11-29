package p509g.p520l;

import java.util.Iterator;
import p509g.p514i.p515a.AbstractC6237b;
import p509g.p514i.p516b.Intrinsics;
import p509g.p514i.p516b.p517h.KMarkers;

/* compiled from: Sequences.kt */
/* renamed from: g.l.g */
/* loaded from: classes2.dex */
public final class C6257g<T, R> implements Sequence<R> {

    /* renamed from: a */
    public final Sequence<T> f20906a;

    /* renamed from: b */
    public final AbstractC6237b<T, R> f20907b;

    /* compiled from: Sequences.kt */
    /* renamed from: g.l.g$a */
    /* loaded from: classes2.dex */
    public static final class C6258a implements Iterator<R>, KMarkers {

        /* renamed from: b */
        public final Iterator<T> f20908b;

        public C6258a() {
            this.f20908b = C6257g.this.f20906a.iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f20908b.hasNext();
        }

        @Override // java.util.Iterator
        public R next() {
            return (R) C6257g.this.f20907b.invoke(this.f20908b.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C6257g(Sequence<? extends T> aVar, AbstractC6237b<? super T, ? extends R> bVar) {
        Intrinsics.m373b(aVar, "sequence");
        Intrinsics.m373b(bVar, "transformer");
        this.f20906a = aVar;
        this.f20907b = bVar;
    }

    @Override // p509g.p520l.Sequence
    public Iterator<R> iterator() {
        return new C6258a();
    }
}
