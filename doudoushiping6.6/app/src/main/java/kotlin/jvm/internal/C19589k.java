package kotlin.jvm.internal;

import com.one.cucumber.constants.C8903d;
import java.util.NoSuchElementException;
import kotlin.AbstractC19741t;
import kotlin.collections.AbstractC19242bj;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0017\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\n\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\bH\u0096\u0002J\b\u0010\t\u001a\u00020\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m10020e = {"Lkotlin/jvm/internal/ArrayShortIterator;", "Lkotlin/collections/ShortIterator;", "array", "", "([S)V", C8903d.f28972f, "", "hasNext", "", "nextShort", "", "kotlin-stdlib"})
/* renamed from: kotlin.jvm.internal.k */
/* loaded from: classes.dex */
final class C19589k extends AbstractC19242bj {

    /* renamed from: a */
    private int f60135a;

    /* renamed from: b */
    private final short[] f60136b;

    public C19589k(@AbstractC21186d short[] array) {
        C19563ae.m10736f(array, "array");
        this.f60136b = array;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f60135a < this.f60136b.length;
    }

    @Override // kotlin.collections.AbstractC19242bj
    /* renamed from: b */
    public short mo10598b() {
        try {
            short[] sArr = this.f60136b;
            int i = this.f60135a;
            this.f60135a = i + 1;
            return sArr[i];
        } catch (ArrayIndexOutOfBoundsException e) {
            this.f60135a--;
            throw new NoSuchElementException(e.getMessage());
        }
    }
}
