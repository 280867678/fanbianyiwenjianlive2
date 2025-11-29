package d.l;

import d.j.a.b;
import d.j.b.d;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class e<T, R> implements c<R> {

    /* renamed from: a  reason: collision with root package name */
    public final c<T> f2924a;

    /* renamed from: b  reason: collision with root package name */
    public final b<T, R> f2925b;

    /* loaded from: classes.dex */
    public static final class a implements Iterator<R>, d.j.b.k.a {

        /* renamed from: b  reason: collision with root package name */
        public final Iterator<T> f2926b;

        public a() {
            this.f2926b = e.this.f2924a.iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f2926b.hasNext();
        }

        @Override // java.util.Iterator
        public R next() {
            return e.this.f2925b.c(this.f2926b.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public e(c<? extends T> cVar, b<? super T, ? extends R> bVar) {
        d.d(cVar, "sequence");
        d.d(bVar, "transformer");
        this.f2924a = cVar;
        this.f2925b = bVar;
    }

    @Override // d.l.c
    public Iterator<R> iterator() {
        return new a();
    }
}
