package kotlin.jvm.internal;

import java.util.NoSuchElementException;
import kotlin.collections.Iterators;
import org.jetbrains.annotations.NotNull;

/* renamed from: kotlin.jvm.internal.ArrayBooleanIterator */
/* loaded from: classes.dex */
public final class ArrayIterators extends Iterators {

    /* renamed from: a */
    public int f40527a;

    /* renamed from: b */
    public final boolean[] f40528b;

    public ArrayIterators(@NotNull boolean[] array) {
        Intrinsics.m3923c(array, "array");
        this.f40528b = array;
    }

    @Override // kotlin.collections.Iterators
    /* renamed from: a */
    public boolean mo3961a() {
        try {
            boolean[] zArr = this.f40528b;
            int i = this.f40527a;
            this.f40527a = i + 1;
            return zArr[i];
        } catch (ArrayIndexOutOfBoundsException e) {
            this.f40527a--;
            throw new NoSuchElementException(e.getMessage());
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f40527a < this.f40528b.length;
    }
}
