package kotlin.sequences;

import android.support.p014f.C0460a;
import com.umeng.socialize.net.dplus.C16398a;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.AbstractC19741t;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.internal.p510a.AbstractC19550a;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010(\n\u0002\b\u0002\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0002\u0010\bJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\r\u001a\u00020\u0006H\u0016J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH\u0096\u0002J\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\r\u001a\u00020\u0006H\u0016R\u0014\u0010\t\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m10020e = {"Lkotlin/sequences/SubSequence;", C0460a.f1912er, "Lkotlin/sequences/Sequence;", "Lkotlin/sequences/DropTakeSequence;", "sequence", "startIndex", "", "endIndex", "(Lkotlin/sequences/Sequence;II)V", "count", "getCount", "()I", "drop", "n", "iterator", "", "take", "kotlin-stdlib"})
/* renamed from: kotlin.sequences.v */
/* loaded from: classes.dex */
public final class C19731v<T> implements AbstractC19696e<T>, AbstractC19710m<T> {

    /* renamed from: a */
    private final AbstractC19710m<T> f60302a;

    /* renamed from: b */
    private final int f60303b;

    /* renamed from: c */
    private final int f60304c;

    /* JADX WARN: Multi-variable type inference failed */
    public C19731v(@AbstractC21186d AbstractC19710m<? extends T> sequence, int i, int i2) {
        C19563ae.m10736f(sequence, "sequence");
        this.f60302a = sequence;
        this.f60303b = i;
        this.f60304c = i2;
        boolean z = true;
        if (this.f60303b >= 0) {
            if (this.f60304c >= 0) {
                if (!(this.f60304c < this.f60303b ? false : z)) {
                    throw new IllegalArgumentException(("endIndex should be not less than startIndex, but was " + this.f60304c + " < " + this.f60303b).toString());
                }
                return;
            }
            throw new IllegalArgumentException(("endIndex should be non-negative, but is " + this.f60304c).toString());
        }
        throw new IllegalArgumentException(("startIndex should be non-negative, but is " + this.f60303b).toString());
    }

    /* renamed from: b */
    private final int m10055b() {
        return this.f60304c - this.f60303b;
    }

    @Override // kotlin.sequences.AbstractC19696e
    @AbstractC21186d
    /* renamed from: a */
    public AbstractC19710m<T> mo10048a(int i) {
        return i >= m10055b() ? C19713p.m10205b() : new C19731v(this.f60302a, this.f60303b + i, this.f60304c);
    }

    @Override // kotlin.sequences.AbstractC19696e
    @AbstractC21186d
    /* renamed from: b */
    public AbstractC19710m<T> mo10046b(int i) {
        if (i >= m10055b()) {
            return this;
        }
        AbstractC19710m<T> mVar = this.f60302a;
        int i2 = this.f60303b;
        return new C19731v(mVar, i2, i + i2);
    }

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000#\n\u0000\n\u0002\u0010(\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\b\u0010\u000b\u001a\u00020\fH\u0002J\t\u0010\r\u001a\u00020\u000eH\u0096\u0002J\u000e\u0010\u000f\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\u0010R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u0011"}, m10020e = {"kotlin/sequences/SubSequence$iterator$1", "", "iterator", "getIterator", "()Ljava/util/Iterator;", C16398a.f51281O, "", "getPosition", "()I", "setPosition", "(I)V", "drop", "", "hasNext", "", "next", "()Ljava/lang/Object;", "kotlin-stdlib"})
    /* renamed from: kotlin.sequences.v$a */
    /* loaded from: classes.dex */
    public static final class C19732a implements Iterator<T>, AbstractC19550a {
        @AbstractC21186d

        /* renamed from: b */
        private final Iterator<T> f60306b;

        /* renamed from: c */
        private int f60307c;

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        C19732a() {
            this.f60306b = C19731v.this.f60302a.mo9448a();
        }

        @AbstractC21186d
        /* renamed from: a */
        public final Iterator<T> m10052a() {
            return this.f60306b;
        }

        /* renamed from: a */
        public final void m10051a(int i) {
            this.f60307c = i;
        }

        /* renamed from: b */
        public final int m10050b() {
            return this.f60307c;
        }

        /* renamed from: c */
        private final void m10049c() {
            while (this.f60307c < C19731v.this.f60303b && this.f60306b.hasNext()) {
                this.f60306b.next();
                this.f60307c++;
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            m10049c();
            return this.f60307c < C19731v.this.f60304c && this.f60306b.hasNext();
        }

        @Override // java.util.Iterator
        public T next() {
            m10049c();
            if (this.f60307c < C19731v.this.f60304c) {
                this.f60307c++;
                return this.f60306b.next();
            }
            throw new NoSuchElementException();
        }
    }

    @Override // kotlin.sequences.AbstractC19710m
    @AbstractC21186d
    /* renamed from: a */
    public Iterator<T> mo9448a() {
        return new C19732a();
    }
}
