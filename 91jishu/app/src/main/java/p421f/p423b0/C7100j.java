package p421f.p423b0;

import java.util.Iterator;
import p421f.p435x.p436b.AbstractC7236l;
import p421f.p435x.p437c.C7261l;
import p421f.p435x.p437c.p438v.AbstractC7272a;

/* renamed from: f.b0.j */
/* loaded from: classes2.dex */
public final class C7100j<T, R> implements AbstractC7092c<R> {

    /* renamed from: a */
    private final AbstractC7092c<T> f29100a;

    /* renamed from: b */
    private final AbstractC7236l<T, R> f29101b;

    /* renamed from: f.b0.j$a */
    /* loaded from: classes2.dex */
    public static final class C7101a implements Iterator<R>, AbstractC7272a {

        /* renamed from: a */
        private final Iterator<T> f29102a;

        C7101a() {
            this.f29102a = C7100j.this.f29100a.iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f29102a.hasNext();
        }

        @Override // java.util.Iterator
        public R next() {
            return (R) C7100j.this.f29101b.mo336a(this.f29102a.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C7100j(AbstractC7092c<? extends T> abstractC7092c, AbstractC7236l<? super T, ? extends R> abstractC7236l) {
        C7261l.m1863e(abstractC7092c, "sequence");
        C7261l.m1863e(abstractC7236l, "transformer");
        this.f29100a = abstractC7092c;
        this.f29101b = abstractC7236l;
    }

    @Override // p421f.p423b0.AbstractC7092c
    public Iterator<R> iterator() {
        return new C7101a();
    }
}
