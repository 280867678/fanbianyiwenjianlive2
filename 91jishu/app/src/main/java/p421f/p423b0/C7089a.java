package p421f.p423b0;

import java.util.Iterator;
import p421f.p435x.p437c.C7261l;
import p421f.p435x.p437c.p438v.AbstractC7272a;

/* renamed from: f.b0.a */
/* loaded from: classes2.dex */
public final class C7089a<T> implements AbstractC7092c<T>, AbstractC7091b<T> {

    /* renamed from: a */
    private final AbstractC7092c<T> f29094a;

    /* renamed from: b */
    private final int f29095b;

    /* renamed from: f.b0.a$a */
    /* loaded from: classes2.dex */
    public static final class C7090a implements Iterator<T>, AbstractC7272a {

        /* renamed from: a */
        private final Iterator<T> f29096a;

        /* renamed from: b */
        private int f29097b;

        C7090a() {
            this.f29096a = C7089a.this.f29094a.iterator();
            this.f29097b = C7089a.this.f29095b;
        }

        /* renamed from: a */
        private final void m2221a() {
            while (this.f29097b > 0 && this.f29096a.hasNext()) {
                this.f29096a.next();
                this.f29097b--;
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            m2221a();
            return this.f29096a.hasNext();
        }

        @Override // java.util.Iterator
        public T next() {
            m2221a();
            return this.f29096a.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C7089a(AbstractC7092c<? extends T> abstractC7092c, int i) {
        C7261l.m1863e(abstractC7092c, "sequence");
        this.f29094a = abstractC7092c;
        this.f29095b = i;
        if (i >= 0) {
            return;
        }
        throw new IllegalArgumentException(("count must be non-negative, but was " + i + '.').toString());
    }

    @Override // p421f.p423b0.AbstractC7091b
    /* renamed from: a */
    public AbstractC7092c<T> mo2220a(int i) {
        int i2 = this.f29095b + i;
        return i2 < 0 ? new C7089a(this, i) : new C7089a(this.f29094a, i2);
    }

    @Override // p421f.p423b0.AbstractC7092c
    public Iterator<T> iterator() {
        return new C7090a();
    }
}
