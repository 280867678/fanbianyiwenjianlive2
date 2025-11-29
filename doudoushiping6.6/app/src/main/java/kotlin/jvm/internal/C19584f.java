package kotlin.jvm.internal;

import com.one.cucumber.constants.C8903d;
import java.util.NoSuchElementException;
import kotlin.AbstractC19741t;
import kotlin.collections.AbstractC19220ap;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\bH\u0096\u0002J\b\u0010\t\u001a\u00020\u0006H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, m10020e = {"Lkotlin/jvm/internal/ArrayIntIterator;", "Lkotlin/collections/IntIterator;", "array", "", "([I)V", C8903d.f28972f, "", "hasNext", "", "nextInt", "kotlin-stdlib"})
/* renamed from: kotlin.jvm.internal.f */
/* loaded from: classes.dex */
final class C19584f extends AbstractC19220ap {

    /* renamed from: a */
    private int f60129a;

    /* renamed from: b */
    private final int[] f60130b;

    public C19584f(@AbstractC21186d int[] array) {
        C19563ae.m10736f(array, "array");
        this.f60130b = array;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f60129a < this.f60130b.length;
    }

    @Override // kotlin.collections.AbstractC19220ap
    /* renamed from: b */
    public int mo10610b() {
        try {
            int[] iArr = this.f60130b;
            int i = this.f60129a;
            this.f60129a = i + 1;
            return iArr[i];
        } catch (ArrayIndexOutOfBoundsException e) {
            this.f60129a--;
            throw new NoSuchElementException(e.getMessage());
        }
    }
}
