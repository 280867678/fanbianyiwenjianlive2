package kotlin.sequences;

import android.support.p014f.C0460a;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.AbstractC19741t;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.internal.C19599u;
import kotlin.jvm.internal.p510a.AbstractC19550a;
import kotlin.jvm.p509a.AbstractC19518b;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010(\n\u0000\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B1\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0002\u0010\bJ\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0096\u0002R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m10020e = {"Lkotlin/sequences/FilteringSequence;", C0460a.f1912er, "Lkotlin/sequences/Sequence;", "sequence", "sendWhen", "", "predicate", "Lkotlin/Function1;", "(Lkotlin/sequences/Sequence;ZLkotlin/jvm/functions/Function1;)V", "iterator", "", "kotlin-stdlib"})
/* renamed from: kotlin.sequences.h */
/* loaded from: classes.dex */
public final class C19700h<T> implements AbstractC19710m<T> {

    /* renamed from: a */
    private final AbstractC19710m<T> f60246a;

    /* renamed from: b */
    private final boolean f60247b;

    /* renamed from: c */
    private final AbstractC19518b<T, Boolean> f60248c;

    /* JADX WARN: Multi-variable type inference failed */
    public C19700h(@AbstractC21186d AbstractC19710m<? extends T> sequence, boolean z, @AbstractC21186d AbstractC19518b<? super T, Boolean> predicate) {
        C19563ae.m10736f(sequence, "sequence");
        C19563ae.m10736f(predicate, "predicate");
        this.f60246a = sequence;
        this.f60247b = z;
        this.f60248c = predicate;
    }

    public /* synthetic */ C19700h(AbstractC19710m mVar, boolean z, AbstractC19518b bVar, int i, C19599u uVar) {
        this(mVar, (i & 2) != 0 ? true : z, bVar);
    }

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000#\n\u0000\n\u0002\u0010(\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\b\u0010\u0011\u001a\u00020\u0012H\u0002J\t\u0010\u0013\u001a\u00020\u0014H\u0096\u0002J\u000e\u0010\u0015\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\u0007R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004R\u001e\u0010\u0005\u001a\u0004\u0018\u00018\u0000X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0016"}, m10020e = {"kotlin/sequences/FilteringSequence$iterator$1", "", "iterator", "getIterator", "()Ljava/util/Iterator;", "nextItem", "getNextItem", "()Ljava/lang/Object;", "setNextItem", "(Ljava/lang/Object;)V", "Ljava/lang/Object;", "nextState", "", "getNextState", "()I", "setNextState", "(I)V", "calcNext", "", "hasNext", "", "next", "kotlin-stdlib"})
    /* renamed from: kotlin.sequences.h$a */
    /* loaded from: classes.dex */
    public static final class C19701a implements Iterator<T>, AbstractC19550a {
        @AbstractC21186d

        /* renamed from: b */
        private final Iterator<T> f60250b;

        /* renamed from: c */
        private int f60251c = -1;
        @AbstractC21187e

        /* renamed from: d */
        private T f60252d;

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        C19701a() {
            this.f60250b = C19700h.this.f60246a.mo9448a();
        }

        @AbstractC21186d
        /* renamed from: a */
        public final Iterator<T> m10257a() {
            return this.f60250b;
        }

        /* renamed from: a */
        public final void m10256a(int i) {
            this.f60251c = i;
        }

        /* renamed from: b */
        public final int m10254b() {
            return this.f60251c;
        }

        /* renamed from: a */
        public final void m10255a(@AbstractC21187e T t) {
            this.f60252d = t;
        }

        @AbstractC21187e
        /* renamed from: c */
        public final T m10253c() {
            return this.f60252d;
        }

        /* renamed from: d */
        private final void m10252d() {
            while (this.f60250b.hasNext()) {
                T next = this.f60250b.next();
                if (((Boolean) C19700h.this.f60248c.invoke(next)).booleanValue() == C19700h.this.f60247b) {
                    this.f60252d = next;
                    this.f60251c = 1;
                    return;
                }
            }
            this.f60251c = 0;
        }

        @Override // java.util.Iterator
        public T next() {
            if (this.f60251c == -1) {
                m10252d();
            }
            if (this.f60251c != 0) {
                T t = this.f60252d;
                this.f60252d = null;
                this.f60251c = -1;
                return t;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f60251c == -1) {
                m10252d();
            }
            return this.f60251c == 1;
        }
    }

    @Override // kotlin.sequences.AbstractC19710m
    @AbstractC21186d
    /* renamed from: a */
    public Iterator<T> mo9448a() {
        return new C19701a();
    }
}
