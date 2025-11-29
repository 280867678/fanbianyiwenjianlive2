package kotlin.collections;

import android.support.p014f.C0460a;
import com.one.cucumber.constants.C8903d;
import java.util.Arrays;
import java.util.Iterator;
import java.util.RandomAccess;
import kotlin.AbstractC19741t;
import kotlin.TypeCastException;
import kotlin.jvm.internal.C19563ae;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010(\n\u0002\b\b\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\u00060\u0003j\u0002`\u0004B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0013\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00028\u0000¢\u0006\u0002\u0010\u0015J\u0016\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u0017\u001a\u00020\u0006H\u0096\u0002¢\u0006\u0002\u0010\u0018J\u0006\u0010\u0019\u001a\u00020\u001aJ\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u001cH\u0096\u0002J\u000e\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u0006J\u0015\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\tH\u0014¢\u0006\u0002\u0010 J'\u0010\u001f\u001a\b\u0012\u0004\u0012\u0002H\u00010\t\"\u0004\b\u0001\u0010\u00012\f\u0010!\u001a\b\u0012\u0004\u0012\u0002H\u00010\tH\u0014¢\u0006\u0002\u0010\"J\u0015\u0010#\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u0006H\u0082\bR\u0018\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001e\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006@RX\u0096\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u000e\u0010\u0011\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006$"}, m10020e = {"Lkotlin/collections/RingBuffer;", C0460a.f1912er, "Lkotlin/collections/AbstractList;", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "capacity", "", "(I)V", "buffer", "", "", "[Ljava/lang/Object;", "getCapacity", "()I", "<set-?>", "size", "getSize", "startIndex", "add", "", "element", "(Ljava/lang/Object;)V", "get", C8903d.f28972f, "(I)Ljava/lang/Object;", "isFull", "", "iterator", "", "removeFirst", "n", "toArray", "()[Ljava/lang/Object;", "array", "([Ljava/lang/Object;)[Ljava/lang/Object;", "forward", "kotlin-stdlib"})
/* renamed from: kotlin.collections.be */
/* loaded from: classes.dex */
final class C19236be<T> extends AbstractC19255d<T> implements RandomAccess {

    /* renamed from: b */
    private final Object[] f59836b;

    /* renamed from: c */
    private int f59837c;

    /* renamed from: d */
    private int f59838d;

    /* renamed from: e */
    private final int f59839e;

    public C19236be(int i) {
        this.f59839e = i;
        if (this.f59839e >= 0) {
            this.f59836b = new Object[this.f59839e];
            return;
        }
        throw new IllegalArgumentException(("ring buffer capacity should not be negative but it is " + this.f59839e).toString());
    }

    /* renamed from: c */
    public final int m13655c() {
        return this.f59839e;
    }

    @Override // kotlin.collections.AbstractC19255d, kotlin.collections.AbstractC19202a
    /* renamed from: a */
    public int mo9908a() {
        return this.f59838d;
    }

    @Override // kotlin.collections.AbstractC19255d, java.util.List
    public T get(int i) {
        AbstractC19255d.f59850a.m13573a(i, size());
        return (T) this.f59836b[(this.f59837c + i) % m13655c()];
    }

    /* renamed from: b */
    public final boolean m13658b() {
        return size() == this.f59839e;
    }

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\b\u0010\u0005\u001a\u00020\u0006H\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m10020e = {"kotlin/collections/RingBuffer$iterator$1", "Lkotlin/collections/AbstractIterator;", "count", "", C8903d.f28972f, "computeNext", "", "kotlin-stdlib"})
    /* renamed from: kotlin.collections.be$a */
    /* loaded from: classes.dex */
    public static final class C19237a extends AbstractC19231b<T> {

        /* renamed from: b */
        private int f59841b;

        /* renamed from: c */
        private int f59842c;

        C19237a() {
            this.f59841b = C19236be.this.size();
            this.f59842c = C19236be.this.f59837c;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.collections.AbstractC19231b
        /* renamed from: a */
        protected void mo10277a() {
            if (this.f59841b == 0) {
                m13672b();
                return;
            }
            m13673a(C19236be.this.f59836b[this.f59842c]);
            this.f59842c = (this.f59842c + 1) % C19236be.this.m13655c();
            this.f59841b--;
        }
    }

    @Override // kotlin.collections.AbstractC19255d, kotlin.collections.AbstractC19202a, java.util.Collection, java.lang.Iterable
    @AbstractC21186d
    public Iterator<T> iterator() {
        return new C19237a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.collections.AbstractC19202a, java.util.Collection
    @AbstractC21186d
    public <T> T[] toArray(@AbstractC21186d T[] array) {
        C19563ae.m10736f(array, "array");
        if (array.length < size()) {
            array = (T[]) Arrays.copyOf(array, size());
            C19563ae.m10749b(array, "java.util.Arrays.copyOf(this, newSize)");
        }
        int size = size();
        int i = 0;
        int i2 = 0;
        for (int i3 = this.f59837c; i2 < size && i3 < this.f59839e; i3++) {
            array[i2] = this.f59836b[i3];
            i2++;
        }
        while (i2 < size) {
            array[i2] = this.f59836b[i];
            i2++;
            i++;
        }
        if (array.length > size()) {
            array[size()] = null;
        }
        if (array != null) {
            return array;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.collections.AbstractC19202a, java.util.Collection
    @AbstractC21186d
    public Object[] toArray() {
        return toArray(new Object[size()]);
    }

    /* renamed from: a */
    public final void m13662a(T t) {
        if (!m13658b()) {
            this.f59836b[(this.f59837c + size()) % m13655c()] = t;
            this.f59838d = size() + 1;
            return;
        }
        throw new IllegalStateException("ring buffer is full");
    }

    /* renamed from: a */
    public final void m13664a(int i) {
        boolean z = true;
        if (i >= 0) {
            if (i > size()) {
                z = false;
            }
            if (!z) {
                throw new IllegalArgumentException(("n shouldn't be greater than the buffer size: n = " + i + ", size = " + size()).toString());
            } else if (i > 0) {
                int i2 = this.f59837c;
                int c = (i2 + i) % m13655c();
                if (i2 > c) {
                    C19273l.m13385b(this.f59836b, (Object) null, i2, this.f59839e);
                    C19273l.m13385b(this.f59836b, (Object) null, 0, c);
                } else {
                    C19273l.m13385b(this.f59836b, (Object) null, i2, c);
                }
                this.f59837c = c;
                this.f59838d = size() - i;
            }
        } else {
            throw new IllegalArgumentException(("n shouldn't be negative but it is " + i).toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final int m13663a(int i, int i2) {
        return (i + i2) % m13655c();
    }
}
