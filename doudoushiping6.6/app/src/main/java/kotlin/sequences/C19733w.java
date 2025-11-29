package kotlin.sequences;

import android.support.p014f.C0460a;
import com.google.android.exoplayer2.text.p214f.C6639b;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.AbstractC19741t;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.internal.p510a.AbstractC19550a;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010(\n\u0002\b\u0002\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u001b\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\t\u001a\u00020\u0006H\u0016J\u000f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bH\u0096\u0002J\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\t\u001a\u00020\u0006H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, m10020e = {"Lkotlin/sequences/TakeSequence;", C0460a.f1912er, "Lkotlin/sequences/Sequence;", "Lkotlin/sequences/DropTakeSequence;", "sequence", "count", "", "(Lkotlin/sequences/Sequence;I)V", "drop", "n", "iterator", "", "take", "kotlin-stdlib"})
/* renamed from: kotlin.sequences.w */
/* loaded from: classes.dex */
public final class C19733w<T> implements AbstractC19696e<T>, AbstractC19710m<T> {

    /* renamed from: a */
    private final AbstractC19710m<T> f60308a;

    /* renamed from: b */
    private final int f60309b;

    /* JADX WARN: Multi-variable type inference failed */
    public C19733w(@AbstractC21186d AbstractC19710m<? extends T> sequence, int i) {
        C19563ae.m10736f(sequence, "sequence");
        this.f60308a = sequence;
        this.f60309b = i;
        if (!(this.f60309b >= 0)) {
            throw new IllegalArgumentException(("count must be non-negative, but was " + this.f60309b + '.').toString());
        }
    }

    @Override // kotlin.sequences.AbstractC19696e
    @AbstractC21186d
    /* renamed from: a */
    public AbstractC19710m<T> mo10048a(int i) {
        int i2 = this.f60309b;
        return i >= i2 ? C19713p.m10205b() : new C19731v(this.f60308a, i, i2);
    }

    @Override // kotlin.sequences.AbstractC19696e
    @AbstractC21186d
    /* renamed from: b */
    public AbstractC19710m<T> mo10046b(int i) {
        return i >= this.f60309b ? this : new C19733w(this.f60308a, i);
    }

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u001d\n\u0000\n\u0002\u0010(\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\t\u0010\u000b\u001a\u00020\fH\u0096\u0002J\u000e\u0010\r\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\u000eR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000f"}, m10020e = {"kotlin/sequences/TakeSequence$iterator$1", "", "iterator", "getIterator", "()Ljava/util/Iterator;", C6639b.f21500I, "", "getLeft", "()I", "setLeft", "(I)V", "hasNext", "", "next", "()Ljava/lang/Object;", "kotlin-stdlib"})
    /* renamed from: kotlin.sequences.w$a */
    /* loaded from: classes.dex */
    public static final class C19734a implements Iterator<T>, AbstractC19550a {

        /* renamed from: b */
        private int f60311b;
        @AbstractC21186d

        /* renamed from: c */
        private final Iterator<T> f60312c;

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        C19734a() {
            this.f60311b = C19733w.this.f60309b;
            this.f60312c = C19733w.this.f60308a.mo9448a();
        }

        /* renamed from: a */
        public final int m10044a() {
            return this.f60311b;
        }

        /* renamed from: a */
        public final void m10043a(int i) {
            this.f60311b = i;
        }

        @AbstractC21186d
        /* renamed from: b */
        public final Iterator<T> m10042b() {
            return this.f60312c;
        }

        @Override // java.util.Iterator
        public T next() {
            int i = this.f60311b;
            if (i != 0) {
                this.f60311b = i - 1;
                return this.f60312c.next();
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f60311b > 0 && this.f60312c.hasNext();
        }
    }

    @Override // kotlin.sequences.AbstractC19710m
    @AbstractC21186d
    /* renamed from: a */
    public Iterator<T> mo9448a() {
        return new C19734a();
    }
}
