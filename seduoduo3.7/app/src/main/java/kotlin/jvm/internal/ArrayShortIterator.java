package kotlin.jvm.internal;

import java.util.NoSuchElementException;
import kotlin.collections.ShortIterator;
import org.jetbrains.annotations.NotNull;

/* compiled from: ArrayIterators.kt */
/* loaded from: classes.dex */
public final class ArrayShortIterator extends ShortIterator {

    /* renamed from: a */
    public int f40543a;

    /* renamed from: b */
    public final short[] f40544b;

    public ArrayShortIterator(@NotNull short[] array) {
        Intrinsics.m3923c(array, "array");
        this.f40544b = array;
    }

    @Override // kotlin.collections.ShortIterator
    /* renamed from: a */
    public short mo3949a() {
        try {
            short[] sArr = this.f40544b;
            int i = this.f40543a;
            this.f40543a = i + 1;
            return sArr[i];
        } catch (ArrayIndexOutOfBoundsException e) {
            this.f40543a--;
            throw new NoSuchElementException(e.getMessage());
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f40543a < this.f40544b.length;
    }
}
