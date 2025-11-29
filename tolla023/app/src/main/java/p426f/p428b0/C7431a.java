package p426f.p428b0;

import java.util.Iterator;
import p426f.p440x.p442c.C7603l;
import p426f.p440x.p442c.p443w.AbstractC7615a;

/* renamed from: f.b0.a */
/* loaded from: classes2.dex */
public final class C7431a<T> implements AbstractC7434c<T>, AbstractC7433b<T> {

    /* renamed from: a */
    private final AbstractC7434c<T> f29852a;

    /* renamed from: b */
    private final int f29853b;

    /* renamed from: f.b0.a$a */
    /* loaded from: classes2.dex */
    public static final class C7432a implements Iterator<T>, AbstractC7615a {

        /* renamed from: a */
        private final Iterator<T> f29854a;

        /* renamed from: b */
        private int f29855b;

        C7432a() {
            this.f29854a = C7431a.this.f29852a.iterator();
            this.f29855b = C7431a.this.f29853b;
        }

        /* renamed from: a */
        private final void m2350a() {
            while (this.f29855b > 0 && this.f29854a.hasNext()) {
                this.f29854a.next();
                this.f29855b--;
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            m2350a();
            return this.f29854a.hasNext();
        }

        @Override // java.util.Iterator
        public T next() {
            m2350a();
            return this.f29854a.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C7431a(AbstractC7434c<? extends T> abstractC7434c, int i) {
        C7603l.m1980e(abstractC7434c, "sequence");
        this.f29852a = abstractC7434c;
        this.f29853b = i;
        if (i >= 0) {
            return;
        }
        throw new IllegalArgumentException(("count must be non-negative, but was " + i + '.').toString());
    }

    @Override // p426f.p428b0.AbstractC7433b
    /* renamed from: a */
    public AbstractC7434c<T> mo2349a(int i) {
        int i2 = this.f29853b + i;
        return i2 < 0 ? new C7431a(this, i) : new C7431a(this.f29852a, i2);
    }

    @Override // p426f.p428b0.AbstractC7434c
    public Iterator<T> iterator() {
        return new C7432a();
    }
}
