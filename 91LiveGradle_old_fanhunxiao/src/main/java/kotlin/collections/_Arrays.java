package kotlin.collections;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.Ranges;

/* access modifiers changed from: package-private */
/* renamed from: kotlin.collections.ArraysKt___ArraysKt */
public class _Arrays extends _ArraysJvm {
    public static final <T> boolean contains(T[] tArr, T t) {
        Intrinsics.checkParameterIsNotNull(tArr, "$this$contains");
        return indexOf(tArr, t) >= 0;
    }

    public static final boolean contains(byte[] bArr, byte b) {
        Intrinsics.checkParameterIsNotNull(bArr, "$this$contains");
        return indexOf(bArr, b) >= 0;
    }

    public static final <T> int indexOf(T[] tArr, T t) {
        Intrinsics.checkParameterIsNotNull(tArr, "$this$indexOf");
        int i = 0;
        if (t == null) {
            int length = tArr.length;
            while (i < length) {
                if (tArr[i] == null) {
                    return i;
                }
                i++;
            }
            return -1;
        }
        int length2 = tArr.length;
        while (i < length2) {
            if (Intrinsics.areEqual(t, tArr[i])) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static final int indexOf(byte[] bArr, byte b) {
        Intrinsics.checkParameterIsNotNull(bArr, "$this$indexOf");
        int length = bArr.length;
        for (int i = 0; i < length; i++) {
            if (b == bArr[i]) {
                return i;
            }
        }
        return -1;
    }

    public static final int lastIndexOf(byte[] bArr, byte b) {
        Intrinsics.checkParameterIsNotNull(bArr, "$this$lastIndexOf");
        for (int length = bArr.length - 1; length >= 0; length--) {
            if (b == bArr[length]) {
                return length;
            }
        }
        return -1;
    }

    public static char single(char[] cArr) {
        Intrinsics.checkParameterIsNotNull(cArr, "$this$single");
        int length = cArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        } else if (length == 1) {
            return cArr[0];
        } else {
            throw new IllegalArgumentException("Array has more than one element.");
        }
    }

    public static <T> T singleOrNull(T[] tArr) {
        Intrinsics.checkParameterIsNotNull(tArr, "$this$singleOrNull");
        if (tArr.length == 1) {
            return tArr[0];
        }
        return null;
    }

    public static List<Byte> slice(byte[] bArr, Ranges intRange) {
        Intrinsics.checkParameterIsNotNull(bArr, "$this$slice");
        Intrinsics.checkParameterIsNotNull(intRange, "indices");
        if (intRange.isEmpty()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return _ArraysJvm.asList(_ArraysJvm.copyOfRange(bArr, intRange.getStart().intValue(), intRange.getEndInclusive().intValue() + 1));
    }

    public static final <T, C extends Collection<? super T>> C toCollection(T[] tArr, C c) {
        Intrinsics.checkParameterIsNotNull(tArr, "$this$toCollection");
        Intrinsics.checkParameterIsNotNull(c, "destination");
        for (T t : tArr) {
            c.add(t);
        }
        return c;
    }

    public static final <T> Set<T> toSet(T[] tArr) {
        Intrinsics.checkParameterIsNotNull(tArr, "$this$toSet");
        int length = tArr.length;
        if (length == 0) {
            return SetsKt__SetsKt.emptySet();
        }
        if (length == 1) {
            return SetsJVM.setOf(tArr[0]);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(MapsKt.mapCapacity(tArr.length));
        toCollection(tArr, linkedHashSet);
        return linkedHashSet;
    }
}
