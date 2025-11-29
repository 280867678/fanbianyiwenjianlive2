package tencent.p827zs;

import java.util.Iterator;
import tencent.p672us.AbstractC5675l;
import tencent.p703vs.C5964j;

/* renamed from: tencent.zs.c */
/* loaded from: classes.dex */
public final class Sequences<T, R> implements Sequence<R> {

    /* renamed from: a */
    public final Sequence<T> f27628a;

    /* renamed from: b */
    public final AbstractC5675l<T, R> f27629b;

    /* compiled from: Sequences.kt */
    /* renamed from: tencent.zs.c$a */
    /* loaded from: classes.dex */
    public static final class C7292a implements Iterator<R> {

        /* renamed from: a */
        public final Iterator<T> f27630a;
        public final /* synthetic */ Sequences<T, R> this$0;

        public C7292a(Sequences<T, R> cVar) {
            this.this$0 = cVar;
            this.f27630a = cVar.f27628a.iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f27630a.hasNext();
        }

        @Override // java.util.Iterator
        public R next() {
            return this.this$0.f27629b.mo49a(this.f27630a.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Sequences(Sequence<? extends T> aVar, AbstractC5675l<? super T, ? extends R> lVar) {
        C5964j.m2153e(aVar, "sequence");
        C5964j.m2153e(lVar, "transformer");
        this.f27628a = aVar;
        this.f27629b = lVar;
    }

    @Override // tencent.p827zs.Sequence
    public Iterator<R> iterator() {
        return new C7292a(this);
    }
}
