package p426f.p428b0;

import java.util.Iterator;
import p426f.p440x.p441b.AbstractC7578l;
import p426f.p440x.p442c.C7603l;
import p426f.p440x.p442c.p443w.AbstractC7615a;

/* renamed from: f.b0.j */
/* loaded from: classes2.dex */
public final class C7442j<T, R> implements AbstractC7434c<R> {

    /* renamed from: a */
    private final AbstractC7434c<T> f29858a;

    /* renamed from: b */
    private final AbstractC7578l<T, R> f29859b;

    /* renamed from: f.b0.j$a */
    /* loaded from: classes2.dex */
    public static final class C7443a implements Iterator<R>, AbstractC7615a {

        /* renamed from: a */
        private final Iterator<T> f29860a;

        C7443a() {
            this.f29860a = C7442j.this.f29858a.iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f29860a.hasNext();
        }

        @Override // java.util.Iterator
        public R next() {
            return (R) C7442j.this.f29859b.mo368a(this.f29860a.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C7442j(AbstractC7434c<? extends T> abstractC7434c, AbstractC7578l<? super T, ? extends R> abstractC7578l) {
        C7603l.m1980e(abstractC7434c, "sequence");
        C7603l.m1980e(abstractC7578l, "transformer");
        this.f29858a = abstractC7434c;
        this.f29859b = abstractC7578l;
    }

    @Override // p426f.p428b0.AbstractC7434c
    public Iterator<R> iterator() {
        return new C7443a();
    }
}
