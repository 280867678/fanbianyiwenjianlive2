package kotlin.sequences;

import android.support.p014f.C0460a;
import com.one.cucumber.constants.C8903d;
import java.util.Iterator;
import kotlin.AbstractC19741t;
import kotlin.collections.C19217am;
import kotlin.collections.C19309u;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.internal.p510a.AbstractC19550a;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010(\n\u0000\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00030\u0002B\u0013\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0002\u0010\u0005J\u0015\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0007H\u0096\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, m10020e = {"Lkotlin/sequences/IndexingSequence;", C0460a.f1912er, "Lkotlin/sequences/Sequence;", "Lkotlin/collections/IndexedValue;", "sequence", "(Lkotlin/sequences/Sequence;)V", "iterator", "", "kotlin-stdlib"})
/* renamed from: kotlin.sequences.k */
/* loaded from: classes.dex */
public final class C19706k<T> implements AbstractC19710m<C19217am<? extends T>> {

    /* renamed from: a */
    private final AbstractC19710m<T> f60264a;

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u001f\n\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0001J\t\u0010\f\u001a\u00020\rH\u0096\u0002J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u000f"}, m10020e = {"kotlin/sequences/IndexingSequence$iterator$1", "", "Lkotlin/collections/IndexedValue;", C8903d.f28972f, "", "getIndex", "()I", "setIndex", "(I)V", "iterator", "getIterator", "()Ljava/util/Iterator;", "hasNext", "", "next", "kotlin-stdlib"})
    /* renamed from: kotlin.sequences.k$a */
    /* loaded from: classes.dex */
    public static final class C19707a implements Iterator<C19217am<? extends T>>, AbstractC19550a {
        @AbstractC21186d

        /* renamed from: b */
        private final Iterator<T> f60266b;

        /* renamed from: c */
        private int f60267c;

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        C19707a() {
            this.f60266b = C19706k.this.f60264a.mo9448a();
        }

        @AbstractC21186d
        /* renamed from: a */
        public final Iterator<T> m10236a() {
            return this.f60266b;
        }

        /* renamed from: a */
        public final void m10235a(int i) {
            this.f60267c = i;
        }

        /* renamed from: b */
        public final int m10234b() {
            return this.f60267c;
        }

        @AbstractC21186d
        /* renamed from: c */
        public C19217am<T> next() {
            int i = this.f60267c;
            this.f60267c = i + 1;
            if (i < 0) {
                C19309u.m11533b();
            }
            return new C19217am<>(i, this.f60266b.next());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f60266b.hasNext();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C19706k(@AbstractC21186d AbstractC19710m<? extends T> sequence) {
        C19563ae.m10736f(sequence, "sequence");
        this.f60264a = sequence;
    }

    @Override // kotlin.sequences.AbstractC19710m
    @AbstractC21186d
    /* renamed from: a */
    public Iterator<C19217am<T>> mo9448a() {
        return new C19707a();
    }
}
