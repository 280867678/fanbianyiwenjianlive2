package kotlin.jvm.internal;

import kotlin.collections.ByteIterator;
import kotlin.collections.CharIterator;
import kotlin.collections.DoubleIterator;
import kotlin.collections.FloatIterator;
import kotlin.collections.IntIterator;
import kotlin.collections.Iterators;
import kotlin.collections.LongIterator;
import kotlin.collections.ShortIterator;
import org.jetbrains.annotations.NotNull;

/* compiled from: ArrayIterators.kt */
/* loaded from: classes.dex */
public final class ArrayIteratorsKt {
    @NotNull
    /* renamed from: a */
    public static final ByteIterator m3957a(@NotNull byte[] array) {
        Intrinsics.m3923c(array, "array");
        return new ArrayByteIterator(array);
    }

    @NotNull
    /* renamed from: a */
    public static final CharIterator m3956a(@NotNull char[] array) {
        Intrinsics.m3923c(array, "array");
        return new ArrayCharIterator(array);
    }

    @NotNull
    /* renamed from: a */
    public static final ShortIterator m3951a(@NotNull short[] array) {
        Intrinsics.m3923c(array, "array");
        return new ArrayShortIterator(array);
    }

    @NotNull
    /* renamed from: a */
    public static final IntIterator m3953a(@NotNull int[] array) {
        Intrinsics.m3923c(array, "array");
        return new ArrayIntIterator(array);
    }

    @NotNull
    /* renamed from: a */
    public static final LongIterator m3952a(@NotNull long[] array) {
        Intrinsics.m3923c(array, "array");
        return new ArrayLongIterator(array);
    }

    @NotNull
    /* renamed from: a */
    public static final FloatIterator m3954a(@NotNull float[] array) {
        Intrinsics.m3923c(array, "array");
        return new ArrayFloatIterator(array);
    }

    @NotNull
    /* renamed from: a */
    public static final DoubleIterator m3955a(@NotNull double[] array) {
        Intrinsics.m3923c(array, "array");
        return new ArrayDoubleIterator(array);
    }

    @NotNull
    /* renamed from: a */
    public static final Iterators m3950a(@NotNull boolean[] array) {
        Intrinsics.m3923c(array, "array");
        return new ArrayIterators(array);
    }
}
