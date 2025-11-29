package kotlin.jvm.internal;

import java.util.Iterator;
import org.jetbrains.annotations.NotNull;

/* compiled from: ArrayIterator.kt */
/* loaded from: classes.dex */
public final class ArrayIteratorKt {
    @NotNull
    /* renamed from: a */
    public static final <T> Iterator<T> m3958a(@NotNull T[] array) {
        Intrinsics.m3923c(array, "array");
        return new ArrayIterator(array);
    }
}
