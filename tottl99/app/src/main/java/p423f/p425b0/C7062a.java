package p423f.p425b0;

import java.util.Iterator;
import p423f.p437x.p439c.C7234l;
import p423f.p437x.p439c.p440v.AbstractC7245a;

/* renamed from: f.b0.a */
/* loaded from: classes2.dex */
public final class C7062a<T> implements AbstractC7065c<T>, AbstractC7064b<T> {

    /* renamed from: a */
    private final AbstractC7065c<T> f26245a;

    /* renamed from: b */
    private final int f26246b;

    /* renamed from: f.b0.a$a */
    /* loaded from: classes2.dex */
    public static final class C7063a implements Iterator<T>, AbstractC7245a {

        /* renamed from: a */
        private final Iterator<T> f26247a;

        /* renamed from: b */
        private int f26248b;

        C7063a() {
            this.f26247a = C7062a.this.f26245a.iterator();
            this.f26248b = C7062a.this.f26246b;
        }

        /* renamed from: a */
        private final void m30237a() {
            while (this.f26248b > 0 && this.f26247a.hasNext()) {
                this.f26247a.next();
                this.f26248b--;
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            m30237a();
            return this.f26247a.hasNext();
        }

        @Override // java.util.Iterator
        public T next() {
            m30237a();
            return this.f26247a.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C7062a(AbstractC7065c<? extends T> abstractC7065c, int i) {
        C7234l.m30617e(abstractC7065c, "sequence");
        this.f26245a = abstractC7065c;
        this.f26246b = i;
        if (i >= 0) {
            return;
        }
        throw new IllegalArgumentException(("count must be non-negative, but was " + i + '.').toString());
    }

    @Override // p423f.p425b0.AbstractC7064b
    /* renamed from: a */
    public AbstractC7065c<T> mo24796a(int i) {
        int i2 = this.f26246b + i;
        return i2 < 0 ? new C7062a(this, i) : new C7062a(this.f26245a, i2);
    }

    @Override // p423f.p425b0.AbstractC7065c
    public Iterator<T> iterator() {
        return new C7063a();
    }
}
