package kotlin.jvm.internal;

import java.util.NoSuchElementException;
import kotlin.collections.DoubleIterator;
import org.jetbrains.annotations.NotNull;

/* compiled from: ArrayIterators.kt */
/* loaded from: classes.dex */
public final class ArrayDoubleIterator extends DoubleIterator {

    /* renamed from: a */
    public int f40533a;

    /* renamed from: b */
    public final double[] f40534b;

    public ArrayDoubleIterator(@NotNull double[] array) {
        Intrinsics.m3923c(array, "array");
        this.f40534b = array;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f40533a < this.f40534b.length;
    }

    @Override // kotlin.collections.DoubleIterator
    public double nextDouble() {
        try {
            double[] dArr = this.f40534b;
            int i = this.f40533a;
            this.f40533a = i + 1;
            return dArr[i];
        } catch (ArrayIndexOutOfBoundsException e) {
            this.f40533a--;
            throw new NoSuchElementException(e.getMessage());
        }
    }
}
