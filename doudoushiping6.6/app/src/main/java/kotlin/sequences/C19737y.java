package kotlin.sequences;

import android.support.p014f.C0460a;
import com.one.cucumber.constants.C8903d;
import java.util.Iterator;
import kotlin.AbstractC19741t;
import kotlin.collections.C19309u;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.internal.p510a.AbstractC19550a;
import kotlin.jvm.p509a.AbstractC19529m;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010(\n\u0000\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\b\u0012\u0004\u0012\u0002H\u00020\u0003B-\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0018\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006¢\u0006\u0002\u0010\bJ\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\nH\u0096\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m10020e = {"Lkotlin/sequences/TransformingIndexedSequence;", C0460a.f1912er, "R", "Lkotlin/sequences/Sequence;", "sequence", "transformer", "Lkotlin/Function2;", "", "(Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function2;)V", "iterator", "", "kotlin-stdlib"})
/* renamed from: kotlin.sequences.y */
/* loaded from: classes.dex */
public final class C19737y<T, R> implements AbstractC19710m<R> {

    /* renamed from: a */
    private final AbstractC19710m<T> f60319a;

    /* renamed from: b */
    private final AbstractC19529m<Integer, T, R> f60320b;

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u001b\n\u0000\n\u0002\u0010(\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\t\u0010\u000b\u001a\u00020\fH\u0096\u0002J\u000e\u0010\r\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\u000eR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000f"}, m10020e = {"kotlin/sequences/TransformingIndexedSequence$iterator$1", "", C8903d.f28972f, "", "getIndex", "()I", "setIndex", "(I)V", "iterator", "getIterator", "()Ljava/util/Iterator;", "hasNext", "", "next", "()Ljava/lang/Object;", "kotlin-stdlib"})
    /* renamed from: kotlin.sequences.y$a */
    /* loaded from: classes.dex */
    public static final class C19738a implements Iterator<R>, AbstractC19550a {
        @AbstractC21186d

        /* renamed from: b */
        private final Iterator<T> f60322b;

        /* renamed from: c */
        private int f60323c;

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        C19738a() {
            this.f60322b = C19737y.this.f60319a.mo9448a();
        }

        @AbstractC21186d
        /* renamed from: a */
        public final Iterator<T> m10031a() {
            return this.f60322b;
        }

        /* renamed from: a */
        public final void m10030a(int i) {
            this.f60323c = i;
        }

        /* renamed from: b */
        public final int m10029b() {
            return this.f60323c;
        }

        @Override // java.util.Iterator
        public R next() {
            AbstractC19529m mVar = C19737y.this.f60320b;
            int i = this.f60323c;
            this.f60323c = i + 1;
            if (i < 0) {
                C19309u.m11533b();
            }
            return (R) mVar.invoke(Integer.valueOf(i), this.f60322b.next());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f60322b.hasNext();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C19737y(@AbstractC21186d AbstractC19710m<? extends T> sequence, @AbstractC21186d AbstractC19529m<? super Integer, ? super T, ? extends R> transformer) {
        C19563ae.m10736f(sequence, "sequence");
        C19563ae.m10736f(transformer, "transformer");
        this.f60319a = sequence;
        this.f60320b = transformer;
    }

    @Override // kotlin.sequences.AbstractC19710m
    @AbstractC21186d
    /* renamed from: a */
    public Iterator<R> mo9448a() {
        return new C19738a();
    }
}
