package kotlin.jvm.internal;

import java.util.NoSuchElementException;
import kotlin.collections.LongIterator;
import org.jetbrains.annotations.NotNull;

/* compiled from: ArrayIterators.kt */
/* loaded from: classes.dex */
public final class ArrayLongIterator extends LongIterator {

    /* renamed from: a */
    public int f40541a;

    /* renamed from: b */
    public final long[] f40542b;

    public ArrayLongIterator(@NotNull long[] array) {
        Intrinsics.m3923c(array, "array");
        this.f40542b = array;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f40541a < this.f40542b.length;
    }

    @Override // kotlin.collections.LongIterator
    public long nextLong() {
        try {
            long[] jArr = this.f40542b;
            int i = this.f40541a;
            this.f40541a = i + 1;
            return jArr[i];
        } catch (ArrayIndexOutOfBoundsException e) {
            this.f40541a--;
            throw new NoSuchElementException(e.getMessage());
        }
    }
}
