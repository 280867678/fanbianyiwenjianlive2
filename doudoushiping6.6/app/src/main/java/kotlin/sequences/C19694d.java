package kotlin.sequences;

import android.support.p014f.C0460a;
import com.google.android.exoplayer2.text.p214f.C6639b;
import java.util.Iterator;
import kotlin.AbstractC19741t;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.internal.p510a.AbstractC19550a;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010(\n\u0002\b\u0002\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u001b\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\t\u001a\u00020\u0006H\u0016J\u000f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bH\u0096\u0002J\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\t\u001a\u00020\u0006H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, m10020e = {"Lkotlin/sequences/DropSequence;", C0460a.f1912er, "Lkotlin/sequences/Sequence;", "Lkotlin/sequences/DropTakeSequence;", "sequence", "count", "", "(Lkotlin/sequences/Sequence;I)V", "drop", "n", "iterator", "", "take", "kotlin-stdlib"})
/* renamed from: kotlin.sequences.d */
/* loaded from: classes.dex */
public final class C19694d<T> implements AbstractC19696e<T>, AbstractC19710m<T> {

    /* renamed from: a */
    private final AbstractC19710m<T> f60234a;

    /* renamed from: b */
    private final int f60235b;

    /* JADX WARN: Multi-variable type inference failed */
    public C19694d(@AbstractC21186d AbstractC19710m<? extends T> sequence, int i) {
        C19563ae.m10736f(sequence, "sequence");
        this.f60234a = sequence;
        this.f60235b = i;
        if (!(this.f60235b >= 0)) {
            throw new IllegalArgumentException(("count must be non-negative, but was " + this.f60235b + '.').toString());
        }
    }

    @Override // kotlin.sequences.AbstractC19696e
    @AbstractC21186d
    /* renamed from: a */
    public AbstractC19710m<T> mo10048a(int i) {
        int i2 = this.f60235b + i;
        return i2 < 0 ? new C19694d(this, i) : new C19694d(this.f60234a, i2);
    }

    @Override // kotlin.sequences.AbstractC19696e
    @AbstractC21186d
    /* renamed from: b */
    public AbstractC19710m<T> mo10046b(int i) {
        int i2 = this.f60235b;
        int i3 = i2 + i;
        return i3 < 0 ? new C19733w(this, i) : new C19731v(this.f60234a, i2, i3);
    }

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000#\n\u0000\n\u0002\u0010(\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\b\u0010\u000b\u001a\u00020\fH\u0002J\t\u0010\r\u001a\u00020\u000eH\u0096\u0002J\u000e\u0010\u000f\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\u0010R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u0011"}, m10020e = {"kotlin/sequences/DropSequence$iterator$1", "", "iterator", "getIterator", "()Ljava/util/Iterator;", C6639b.f21500I, "", "getLeft", "()I", "setLeft", "(I)V", "drop", "", "hasNext", "", "next", "()Ljava/lang/Object;", "kotlin-stdlib"})
    /* renamed from: kotlin.sequences.d$a */
    /* loaded from: classes.dex */
    public static final class C19695a implements Iterator<T>, AbstractC19550a {
        @AbstractC21186d

        /* renamed from: b */
        private final Iterator<T> f60237b;

        /* renamed from: c */
        private int f60238c;

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        C19695a() {
            this.f60237b = C19694d.this.f60234a.mo9448a();
            this.f60238c = C19694d.this.f60235b;
        }

        @AbstractC21186d
        /* renamed from: a */
        public final Iterator<T> m10274a() {
            return this.f60237b;
        }

        /* renamed from: a */
        public final void m10273a(int i) {
            this.f60238c = i;
        }

        /* renamed from: b */
        public final int m10272b() {
            return this.f60238c;
        }

        /* renamed from: c */
        private final void m10271c() {
            while (this.f60238c > 0 && this.f60237b.hasNext()) {
                this.f60237b.next();
                this.f60238c--;
            }
        }

        @Override // java.util.Iterator
        public T next() {
            m10271c();
            return this.f60237b.next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            m10271c();
            return this.f60237b.hasNext();
        }
    }

    @Override // kotlin.sequences.AbstractC19710m
    @AbstractC21186d
    /* renamed from: a */
    public Iterator<T> mo9448a() {
        return new C19695a();
    }
}
