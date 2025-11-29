package p423f.p425b0;

import java.util.Iterator;
import p423f.p437x.p438b.AbstractC7209l;
import p423f.p437x.p439c.C7234l;
import p423f.p437x.p439c.p440v.AbstractC7245a;

/* renamed from: f.b0.j */
/* loaded from: classes2.dex */
public final class C7073j<T, R> implements AbstractC7065c<R> {

    /* renamed from: a */
    private final AbstractC7065c<T> f26251a;

    /* renamed from: b */
    private final AbstractC7209l<T, R> f26252b;

    /* renamed from: f.b0.j$a */
    /* loaded from: classes2.dex */
    public static final class C7074a implements Iterator<R>, AbstractC7245a {

        /* renamed from: a */
        private final Iterator<T> f26253a;

        C7074a() {
            this.f26253a = C7073j.this.f26251a.iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f26253a.hasNext();
        }

        @Override // java.util.Iterator
        public R next() {
            return (R) C7073j.this.f26252b.mo21298a(this.f26253a.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C7073j(AbstractC7065c<? extends T> abstractC7065c, AbstractC7209l<? super T, ? extends R> abstractC7209l) {
        C7234l.m30617e(abstractC7065c, "sequence");
        C7234l.m30617e(abstractC7209l, "transformer");
        this.f26251a = abstractC7065c;
        this.f26252b = abstractC7209l;
    }

    @Override // p423f.p425b0.AbstractC7065c
    public Iterator<R> iterator() {
        return new C7074a();
    }
}
