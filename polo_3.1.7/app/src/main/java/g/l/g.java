package g.l;

import g.i.a.b;
import g.i.b.d;
import java.util.Iterator;

/* compiled from: Sequences.kt */
/* loaded from: classes2.dex */
public final class g<T, R> implements g.l.a<R> {

    /* renamed from: a  reason: collision with root package name */
    public final g.l.a<T> f14626a;

    /* renamed from: b  reason: collision with root package name */
    public final b<T, R> f14627b;

    /* compiled from: Sequences.kt */
    /* loaded from: classes2.dex */
    public static final class a implements Iterator<R>, g.i.b.h.a {

        /* renamed from: b  reason: collision with root package name */
        public final Iterator<T> f14628b;

        public a() {
            this.f14628b = g.this.f14626a.iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f14628b.hasNext();
        }

        @Override // java.util.Iterator
        public R next() {
            return (R) g.this.f14627b.invoke(this.f14628b.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public g(g.l.a<? extends T> aVar, b<? super T, ? extends R> bVar) {
        d.b(aVar, "sequence");
        d.b(bVar, "transformer");
        this.f14626a = aVar;
        this.f14627b = bVar;
    }

    @Override // g.l.a
    public Iterator<R> iterator() {
        return new a();
    }
}
