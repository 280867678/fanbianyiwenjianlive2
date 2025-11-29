package d.l;

import d.j.b.d;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class a<T> implements c<T>, b<T> {

    /* renamed from: a  reason: collision with root package name */
    public final c<T> f2919a;

    /* renamed from: b  reason: collision with root package name */
    public final int f2920b;

    /* renamed from: d.l.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0064a implements Iterator<T>, d.j.b.k.a {

        /* renamed from: b  reason: collision with root package name */
        public final Iterator<T> f2921b;

        /* renamed from: c  reason: collision with root package name */
        public int f2922c;

        public C0064a(a aVar) {
            this.f2921b = aVar.f2919a.iterator();
            this.f2922c = aVar.f2920b;
        }

        public final void a() {
            while (this.f2922c > 0 && this.f2921b.hasNext()) {
                this.f2921b.next();
                this.f2922c--;
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            a();
            return this.f2921b.hasNext();
        }

        @Override // java.util.Iterator
        public T next() {
            a();
            return this.f2921b.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a(c<? extends T> cVar, int i) {
        d.d(cVar, "sequence");
        this.f2919a = cVar;
        this.f2920b = i;
        if (!(i >= 0)) {
            throw new IllegalArgumentException(("count must be non-negative, but was " + i + '.').toString());
        }
    }

    @Override // d.l.b
    public c<T> a(int i) {
        int i2 = this.f2920b + i;
        return i2 < 0 ? new a(this, i) : new a(this.f2919a, i2);
    }

    @Override // d.l.c
    public Iterator<T> iterator() {
        return new C0064a(this);
    }
}
