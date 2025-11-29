package kotlin.sequences;

import android.support.p014f.C0460a;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.AbstractC19741t;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.internal.p510a.AbstractC19550a;
import kotlin.jvm.p509a.AbstractC19518b;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010(\n\u0002\b\u0002\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\b\u0012\u0004\u0012\u0002H\u00030\u0004BA\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\u0012\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\t0\u0007¢\u0006\u0002\u0010\nJ\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00020\tH\u0096\u0002R \u0010\b\u001a\u0014\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m10020e = {"Lkotlin/sequences/FlatteningSequence;", C0460a.f1912er, "R", "E", "Lkotlin/sequences/Sequence;", "sequence", "transformer", "Lkotlin/Function1;", "iterator", "", "(Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "kotlin-stdlib"})
/* renamed from: kotlin.sequences.i */
/* loaded from: classes.dex */
public final class C19702i<T, R, E> implements AbstractC19710m<E> {

    /* renamed from: a */
    private final AbstractC19710m<T> f60253a;

    /* renamed from: b */
    private final AbstractC19518b<T, R> f60254b;

    /* renamed from: c */
    private final AbstractC19518b<R, Iterator<E>> f60255c;

    /* JADX WARN: Multi-variable type inference failed */
    public C19702i(@AbstractC21186d AbstractC19710m<? extends T> sequence, @AbstractC21186d AbstractC19518b<? super T, ? extends R> transformer, @AbstractC21186d AbstractC19518b<? super R, ? extends Iterator<? extends E>> iterator) {
        C19563ae.m10736f(sequence, "sequence");
        C19563ae.m10736f(transformer, "transformer");
        C19563ae.m10736f(iterator, "iterator");
        this.f60253a = sequence;
        this.f60254b = transformer;
        this.f60255c = iterator;
    }

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0015\n\u0000\n\u0002\u0010(\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\b\u0010\t\u001a\u00020\nH\u0002J\t\u0010\u000b\u001a\u00020\nH\u0096\u0002J\u000e\u0010\f\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\rR\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0001X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0004¨\u0006\u000e"}, m10020e = {"kotlin/sequences/FlatteningSequence$iterator$1", "", "itemIterator", "getItemIterator", "()Ljava/util/Iterator;", "setItemIterator", "(Ljava/util/Iterator;)V", "iterator", "getIterator", "ensureItemIterator", "", "hasNext", "next", "()Ljava/lang/Object;", "kotlin-stdlib"})
    /* renamed from: kotlin.sequences.i$a */
    /* loaded from: classes.dex */
    public static final class C19703a implements Iterator<E>, AbstractC19550a {
        @AbstractC21186d

        /* renamed from: b */
        private final Iterator<T> f60257b;
        @AbstractC21187e

        /* renamed from: c */
        private Iterator<? extends E> f60258c;

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        C19703a() {
            this.f60257b = C19702i.this.f60253a.mo9448a();
        }

        @AbstractC21186d
        /* renamed from: a */
        public final Iterator<T> m10248a() {
            return this.f60257b;
        }

        /* renamed from: a */
        public final void m10247a(@AbstractC21187e Iterator<? extends E> it2) {
            this.f60258c = it2;
        }

        @AbstractC21187e
        /* renamed from: b */
        public final Iterator<E> m10246b() {
            return (Iterator<? extends E>) this.f60258c;
        }

        @Override // java.util.Iterator
        public E next() {
            if (m10245c()) {
                Iterator<? extends E> it2 = this.f60258c;
                if (it2 == null) {
                    C19563ae.m10770a();
                }
                return it2.next();
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return m10245c();
        }

        /* renamed from: c */
        private final boolean m10245c() {
            Iterator<? extends E> it2 = this.f60258c;
            if (it2 != null && !it2.hasNext()) {
                this.f60258c = null;
            }
            while (true) {
                if (this.f60258c == null) {
                    if (this.f60257b.hasNext()) {
                        Iterator<? extends E> it3 = (Iterator) C19702i.this.f60255c.invoke(C19702i.this.f60254b.invoke(this.f60257b.next()));
                        if (it3.hasNext()) {
                            this.f60258c = it3;
                            break;
                        }
                    } else {
                        return false;
                    }
                } else {
                    break;
                }
            }
            return true;
        }
    }

    @Override // kotlin.sequences.AbstractC19710m
    @AbstractC21186d
    /* renamed from: a */
    public Iterator<E> mo9448a() {
        return new C19703a();
    }
}
