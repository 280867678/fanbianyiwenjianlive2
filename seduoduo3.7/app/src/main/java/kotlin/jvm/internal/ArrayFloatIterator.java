package kotlin.jvm.internal;

import java.util.NoSuchElementException;
import kotlin.collections.FloatIterator;
import org.jetbrains.annotations.NotNull;

/* compiled from: ArrayIterators.kt */
/* loaded from: classes.dex */
public final class ArrayFloatIterator extends FloatIterator {

    /* renamed from: a */
    public int f40535a;

    /* renamed from: b */
    public final float[] f40536b;

    public ArrayFloatIterator(@NotNull float[] array) {
        Intrinsics.m3923c(array, "array");
        this.f40536b = array;
    }

    @Override // kotlin.collections.FloatIterator
    /* renamed from: a */
    public float mo3959a() {
        try {
            float[] fArr = this.f40536b;
            int i = this.f40535a;
            this.f40535a = i + 1;
            return fArr[i];
        } catch (ArrayIndexOutOfBoundsException e) {
            this.f40535a--;
            throw new NoSuchElementException(e.getMessage());
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f40535a < this.f40536b.length;
    }
}
