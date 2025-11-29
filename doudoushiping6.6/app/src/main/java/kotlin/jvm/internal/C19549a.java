package kotlin.jvm.internal;

import com.one.cucumber.constants.C8903d;
import java.util.NoSuchElementException;
import kotlin.AbstractC19741t;
import kotlin.collections.AbstractC19306r;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0018\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\bH\u0096\u0002J\b\u0010\t\u001a\u00020\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, m10020e = {"Lkotlin/jvm/internal/ArrayBooleanIterator;", "Lkotlin/collections/BooleanIterator;", "array", "", "([Z)V", C8903d.f28972f, "", "hasNext", "", "nextBoolean", "kotlin-stdlib"})
/* renamed from: kotlin.jvm.internal.a */
/* loaded from: classes.dex */
final class C19549a extends AbstractC19306r {

    /* renamed from: a */
    private int f60086a;

    /* renamed from: b */
    private final boolean[] f60087b;

    public C19549a(@AbstractC21186d boolean[] array) {
        C19563ae.m10736f(array, "array");
        this.f60087b = array;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f60086a < this.f60087b.length;
    }

    @Override // kotlin.collections.AbstractC19306r
    /* renamed from: b */
    public boolean mo10780b() {
        try {
            boolean[] zArr = this.f60087b;
            int i = this.f60086a;
            this.f60086a = i + 1;
            return zArr[i];
        } catch (ArrayIndexOutOfBoundsException e) {
            this.f60086a--;
            throw new NoSuchElementException(e.getMessage());
        }
    }
}
