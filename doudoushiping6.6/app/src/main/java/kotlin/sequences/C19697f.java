package kotlin.sequences;

import android.support.p014f.C0460a;
import java.util.Iterator;
import kotlin.AbstractC19741t;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.internal.p510a.AbstractC19550a;
import kotlin.jvm.p509a.AbstractC19518b;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010(\n\u0000\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B'\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0096\u0002R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, m10020e = {"Lkotlin/sequences/DropWhileSequence;", C0460a.f1912er, "Lkotlin/sequences/Sequence;", "sequence", "predicate", "Lkotlin/Function1;", "", "(Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)V", "iterator", "", "kotlin-stdlib"})
/* renamed from: kotlin.sequences.f */
/* loaded from: classes.dex */
public final class C19697f<T> implements AbstractC19710m<T> {

    /* renamed from: a */
    private final AbstractC19710m<T> f60239a;

    /* renamed from: b */
    private final AbstractC19518b<T, Boolean> f60240b;

    /* JADX WARN: Multi-variable type inference failed */
    public C19697f(@AbstractC21186d AbstractC19710m<? extends T> sequence, @AbstractC21186d AbstractC19518b<? super T, Boolean> predicate) {
        C19563ae.m10736f(sequence, "sequence");
        C19563ae.m10736f(predicate, "predicate");
        this.f60239a = sequence;
        this.f60240b = predicate;
    }

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000!\n\u0000\n\u0002\u0010(\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\b\u0010\u0011\u001a\u00020\u0012H\u0002J\t\u0010\u0013\u001a\u00020\u0014H\u0096\u0002J\u000e\u0010\u0015\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\rR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001e\u0010\u000b\u001a\u0004\u0018\u00018\u0000X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0016"}, m10020e = {"kotlin/sequences/DropWhileSequence$iterator$1", "", "dropState", "", "getDropState", "()I", "setDropState", "(I)V", "iterator", "getIterator", "()Ljava/util/Iterator;", "nextItem", "getNextItem", "()Ljava/lang/Object;", "setNextItem", "(Ljava/lang/Object;)V", "Ljava/lang/Object;", "drop", "", "hasNext", "", "next", "kotlin-stdlib"})
    /* renamed from: kotlin.sequences.f$a */
    /* loaded from: classes.dex */
    public static final class C19698a implements Iterator<T>, AbstractC19550a {
        @AbstractC21186d

        /* renamed from: b */
        private final Iterator<T> f60242b;

        /* renamed from: c */
        private int f60243c = -1;
        @AbstractC21187e

        /* renamed from: d */
        private T f60244d;

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        C19698a() {
            this.f60242b = C19697f.this.f60239a.mo9448a();
        }

        @AbstractC21186d
        /* renamed from: a */
        public final Iterator<T> m10268a() {
            return this.f60242b;
        }

        /* renamed from: a */
        public final void m10267a(int i) {
            this.f60243c = i;
        }

        /* renamed from: b */
        public final int m10265b() {
            return this.f60243c;
        }

        /* renamed from: a */
        public final void m10266a(@AbstractC21187e T t) {
            this.f60244d = t;
        }

        @AbstractC21187e
        /* renamed from: c */
        public final T m10264c() {
            return this.f60244d;
        }

        /* renamed from: d */
        private final void m10263d() {
            while (this.f60242b.hasNext()) {
                T next = this.f60242b.next();
                if (!((Boolean) C19697f.this.f60240b.invoke(next)).booleanValue()) {
                    this.f60244d = next;
                    this.f60243c = 1;
                    return;
                }
            }
            this.f60243c = 0;
        }

        @Override // java.util.Iterator
        public T next() {
            if (this.f60243c == -1) {
                m10263d();
            }
            if (this.f60243c != 1) {
                return this.f60242b.next();
            }
            T t = this.f60244d;
            this.f60244d = null;
            this.f60243c = 0;
            return t;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f60243c == -1) {
                m10263d();
            }
            return this.f60243c == 1 || this.f60242b.hasNext();
        }
    }

    @Override // kotlin.sequences.AbstractC19710m
    @AbstractC21186d
    /* renamed from: a */
    public Iterator<T> mo9448a() {
        return new C19698a();
    }
}
