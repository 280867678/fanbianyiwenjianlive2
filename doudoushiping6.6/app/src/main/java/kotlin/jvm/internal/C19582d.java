package kotlin.jvm.internal;

import com.one.cucumber.constants.C8903d;
import java.util.NoSuchElementException;
import kotlin.AbstractC19741t;
import kotlin.collections.AbstractC19210af;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0013\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\bH\u0096\u0002J\b\u0010\t\u001a\u00020\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m10020e = {"Lkotlin/jvm/internal/ArrayDoubleIterator;", "Lkotlin/collections/DoubleIterator;", "array", "", "([D)V", C8903d.f28972f, "", "hasNext", "", "nextDouble", "", "kotlin-stdlib"})
/* renamed from: kotlin.jvm.internal.d */
/* loaded from: classes.dex */
final class C19582d extends AbstractC19210af {

    /* renamed from: a */
    private int f60125a;

    /* renamed from: b */
    private final double[] f60126b;

    public C19582d(@AbstractC21186d double[] array) {
        C19563ae.m10736f(array, "array");
        this.f60126b = array;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f60125a < this.f60126b.length;
    }

    @Override // kotlin.collections.AbstractC19210af
    /* renamed from: b */
    public double mo10612b() {
        try {
            double[] dArr = this.f60126b;
            int i = this.f60125a;
            this.f60125a = i + 1;
            return dArr[i];
        } catch (ArrayIndexOutOfBoundsException e) {
            this.f60125a--;
            throw new NoSuchElementException(e.getMessage());
        }
    }
}
