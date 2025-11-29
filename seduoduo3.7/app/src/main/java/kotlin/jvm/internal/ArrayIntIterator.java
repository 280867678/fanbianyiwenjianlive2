package kotlin.jvm.internal;

import java.util.NoSuchElementException;
import kotlin.collections.IntIterator;
import org.jetbrains.annotations.NotNull;

/* compiled from: ArrayIterators.kt */
/* loaded from: classes.dex */
public final class ArrayIntIterator extends IntIterator {

    /* renamed from: a */
    public int f40537a;

    /* renamed from: b */
    public final int[] f40538b;

    public ArrayIntIterator(@NotNull int[] array) {
        Intrinsics.m3923c(array, "array");
        this.f40538b = array;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f40537a < this.f40538b.length;
    }

    @Override // kotlin.collections.IntIterator
    public int nextInt() {
        try {
            int[] iArr = this.f40538b;
            int i = this.f40537a;
            this.f40537a = i + 1;
            return iArr[i];
        } catch (ArrayIndexOutOfBoundsException e) {
            this.f40537a--;
            throw new NoSuchElementException(e.getMessage());
        }
    }
}
