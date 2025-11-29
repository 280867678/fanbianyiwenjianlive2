package kotlin.sequences;

import android.support.p014f.C0460a;
import java.util.Iterator;
import kotlin.AbstractC19741t;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.internal.p510a.AbstractC19550a;
import kotlin.jvm.p509a.AbstractC19529m;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010(\n\u0000\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\b\u0012\u0004\u0012\u0002H\u00030\u0004B;\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\b¢\u0006\u0002\u0010\tJ\u000f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00020\u000bH\u0096\u0002R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m10020e = {"Lkotlin/sequences/MergingSequence;", "T1", "T2", C0460a.f1906el, "Lkotlin/sequences/Sequence;", "sequence1", "sequence2", "transform", "Lkotlin/Function2;", "(Lkotlin/sequences/Sequence;Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function2;)V", "iterator", "", "kotlin-stdlib"})
/* renamed from: kotlin.sequences.l */
/* loaded from: classes.dex */
public final class C19708l<T1, T2, V> implements AbstractC19710m<V> {

    /* renamed from: a */
    private final AbstractC19710m<T1> f60268a;

    /* renamed from: b */
    private final AbstractC19710m<T2> f60269b;

    /* renamed from: c */
    private final AbstractC19529m<T1, T2, V> f60270c;

    /* JADX WARN: Multi-variable type inference failed */
    public C19708l(@AbstractC21186d AbstractC19710m<? extends T1> sequence1, @AbstractC21186d AbstractC19710m<? extends T2> sequence2, @AbstractC21186d AbstractC19529m<? super T1, ? super T2, ? extends V> transform) {
        C19563ae.m10736f(sequence1, "sequence1");
        C19563ae.m10736f(sequence2, "sequence2");
        C19563ae.m10736f(transform, "transform");
        this.f60268a = sequence1;
        this.f60269b = sequence2;
        this.f60270c = transform;
    }

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0015\n\u0000\n\u0002\u0010(\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\t\u0010\u0007\u001a\u00020\bH\u0096\u0002J\u000e\u0010\t\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\nR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0004¨\u0006\u000b"}, m10020e = {"kotlin/sequences/MergingSequence$iterator$1", "", "iterator1", "getIterator1", "()Ljava/util/Iterator;", "iterator2", "getIterator2", "hasNext", "", "next", "()Ljava/lang/Object;", "kotlin-stdlib"})
    /* renamed from: kotlin.sequences.l$a */
    /* loaded from: classes.dex */
    public static final class C19709a implements Iterator<V>, AbstractC19550a {
        @AbstractC21186d

        /* renamed from: b */
        private final Iterator<T1> f60272b;
        @AbstractC21186d

        /* renamed from: c */
        private final Iterator<T2> f60273c;

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        C19709a() {
            this.f60272b = C19708l.this.f60268a.mo9448a();
            this.f60273c = C19708l.this.f60269b.mo9448a();
        }

        @AbstractC21186d
        /* renamed from: a */
        public final Iterator<T1> m10229a() {
            return this.f60272b;
        }

        @AbstractC21186d
        /* renamed from: b */
        public final Iterator<T2> m10228b() {
            return this.f60273c;
        }

        @Override // java.util.Iterator
        public V next() {
            return (V) C19708l.this.f60270c.invoke(this.f60272b.next(), this.f60273c.next());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f60272b.hasNext() && this.f60273c.hasNext();
        }
    }

    @Override // kotlin.sequences.AbstractC19710m
    @AbstractC21186d
    /* renamed from: a */
    public Iterator<V> mo9448a() {
        return new C19709a();
    }
}
