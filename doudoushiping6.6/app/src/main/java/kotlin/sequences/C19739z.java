package kotlin.sequences;

import android.support.p014f.C0460a;
import java.util.Iterator;
import kotlin.AbstractC19741t;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.internal.p510a.AbstractC19550a;
import kotlin.jvm.p509a.AbstractC19518b;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010(\n\u0002\b\u0002\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\b\u0012\u0004\u0012\u0002H\u00020\u0003B'\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006¢\u0006\u0002\u0010\u0007J3\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\t0\u0003\"\u0004\b\u0002\u0010\t2\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\t0\u000b0\u0006H\u0000¢\u0006\u0002\b\fJ\u000f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\u000bH\u0096\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, m10020e = {"Lkotlin/sequences/TransformingSequence;", C0460a.f1912er, "R", "Lkotlin/sequences/Sequence;", "sequence", "transformer", "Lkotlin/Function1;", "(Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)V", "flatten", "E", "iterator", "", "flatten$kotlin_stdlib", "kotlin-stdlib"})
/* renamed from: kotlin.sequences.z */
/* loaded from: classes.dex */
public final class C19739z<T, R> implements AbstractC19710m<R> {

    /* renamed from: a */
    private final AbstractC19710m<T> f60324a;

    /* renamed from: b */
    private final AbstractC19518b<T, R> f60325b;

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0015\n\u0000\n\u0002\u0010(\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\t\u0010\u0005\u001a\u00020\u0006H\u0096\u0002J\u000e\u0010\u0007\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004¨\u0006\t"}, m10020e = {"kotlin/sequences/TransformingSequence$iterator$1", "", "iterator", "getIterator", "()Ljava/util/Iterator;", "hasNext", "", "next", "()Ljava/lang/Object;", "kotlin-stdlib"})
    /* renamed from: kotlin.sequences.z$a */
    /* loaded from: classes.dex */
    public static final class C19740a implements Iterator<R>, AbstractC19550a {
        @AbstractC21186d

        /* renamed from: b */
        private final Iterator<T> f60327b;

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        C19740a() {
            this.f60327b = C19739z.this.f60324a.mo9448a();
        }

        @AbstractC21186d
        /* renamed from: a */
        public final Iterator<T> m10025a() {
            return this.f60327b;
        }

        @Override // java.util.Iterator
        public R next() {
            return (R) C19739z.this.f60325b.invoke(this.f60327b.next());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f60327b.hasNext();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C19739z(@AbstractC21186d AbstractC19710m<? extends T> sequence, @AbstractC21186d AbstractC19518b<? super T, ? extends R> transformer) {
        C19563ae.m10736f(sequence, "sequence");
        C19563ae.m10736f(transformer, "transformer");
        this.f60324a = sequence;
        this.f60325b = transformer;
    }

    @Override // kotlin.sequences.AbstractC19710m
    @AbstractC21186d
    /* renamed from: a */
    public Iterator<R> mo9448a() {
        return new C19740a();
    }

    @AbstractC21186d
    /* renamed from: a */
    public final <E> AbstractC19710m<E> m10028a(@AbstractC21186d AbstractC19518b<? super R, ? extends Iterator<? extends E>> iterator) {
        C19563ae.m10736f(iterator, "iterator");
        return new C19702i(this.f60324a, this.f60325b, iterator);
    }
}
