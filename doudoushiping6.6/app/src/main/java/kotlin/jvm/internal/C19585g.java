package kotlin.jvm.internal;

import android.support.p014f.C0460a;
import com.one.cucumber.constants.C8903d;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.AbstractC19741t;
import kotlin.jvm.internal.p510a.AbstractC19550a;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010(\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0002\u0010\u0005J\t\u0010\u000b\u001a\u00020\fH\u0096\u0002J\u000e\u0010\r\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\u000eR\u0019\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m10020e = {"Lkotlin/jvm/internal/ArrayIterator;", C0460a.f1912er, "", "array", "", "([Ljava/lang/Object;)V", "getArray", "()[Ljava/lang/Object;", "[Ljava/lang/Object;", C8903d.f28972f, "", "hasNext", "", "next", "()Ljava/lang/Object;", "kotlin-stdlib"})
/* renamed from: kotlin.jvm.internal.g */
/* loaded from: classes.dex */
final class C19585g<T> implements Iterator<T>, AbstractC19550a {

    /* renamed from: a */
    private int f60131a;
    @AbstractC21186d

    /* renamed from: b */
    private final T[] f60132b;

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public C19585g(@AbstractC21186d T[] array) {
        C19563ae.m10736f(array, "array");
        this.f60132b = array;
    }

    @AbstractC21186d
    /* renamed from: a */
    public final T[] m10609a() {
        return this.f60132b;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f60131a < this.f60132b.length;
    }

    @Override // java.util.Iterator
    public T next() {
        try {
            T[] tArr = this.f60132b;
            int i = this.f60131a;
            this.f60131a = i + 1;
            return tArr[i];
        } catch (ArrayIndexOutOfBoundsException e) {
            this.f60131a--;
            throw new NoSuchElementException(e.getMessage());
        }
    }
}
