package kotlin.jvm.internal;

import com.one.cucumber.constants.C8903d;
import java.util.NoSuchElementException;
import kotlin.AbstractC19741t;
import kotlin.collections.AbstractC19221aq;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0016\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\bH\u0096\u0002J\b\u0010\t\u001a\u00020\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m10020e = {"Lkotlin/jvm/internal/ArrayLongIterator;", "Lkotlin/collections/LongIterator;", "array", "", "([J)V", C8903d.f28972f, "", "hasNext", "", "nextLong", "", "kotlin-stdlib"})
/* renamed from: kotlin.jvm.internal.j */
/* loaded from: classes.dex */
final class C19588j extends AbstractC19221aq {

    /* renamed from: a */
    private int f60133a;

    /* renamed from: b */
    private final long[] f60134b;

    public C19588j(@AbstractC21186d long[] array) {
        C19563ae.m10736f(array, "array");
        this.f60134b = array;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f60133a < this.f60134b.length;
    }

    @Override // kotlin.collections.AbstractC19221aq
    /* renamed from: b */
    public long mo10599b() {
        try {
            long[] jArr = this.f60134b;
            int i = this.f60133a;
            this.f60133a = i + 1;
            return jArr[i];
        } catch (ArrayIndexOutOfBoundsException e) {
            this.f60133a--;
            throw new NoSuchElementException(e.getMessage());
        }
    }
}
