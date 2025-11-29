package kotlin.collections;

import java.util.Collection;
import java.util.HashSet;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Appendable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: kotlin.collections.ArraysKt___ArraysKt */
/* loaded from: classes.dex */
public class _Arrays extends _ArraysJvm {
    /* renamed from: a */
    public static final <T> boolean m4237a(@NotNull T[] contains, T t) {
        Intrinsics.m3923c(contains, "$this$contains");
        return m4228b(contains, t) >= 0;
    }

    /* renamed from: b */
    public static final <T> int m4228b(@NotNull T[] indexOf, T t) {
        Intrinsics.m3923c(indexOf, "$this$indexOf");
        int i = 0;
        if (t == null) {
            int length = indexOf.length;
            while (i < length) {
                if (indexOf[i] == null) {
                    return i;
                }
                i++;
            }
            return -1;
        }
        int length2 = indexOf.length;
        while (i < length2) {
            if (Intrinsics.m3933a(t, indexOf[i])) {
                return i;
            }
            i++;
        }
        return -1;
    }

    /* renamed from: c */
    public static final int m4225c(@NotNull byte[] lastIndexOf, byte b) {
        Intrinsics.m3923c(lastIndexOf, "$this$lastIndexOf");
        for (int length = lastIndexOf.length - 1; length >= 0; length--) {
            if (b == lastIndexOf[length]) {
                return length;
            }
        }
        return -1;
    }

    @NotNull
    /* renamed from: d */
    public static final <T> HashSet<T> m4218d(@NotNull T[] toHashSet) {
        Intrinsics.m3923c(toHashSet, "$this$toHashSet");
        HashSet<T> hashSet = new HashSet<>(MapsJVM.m4160a(toHashSet.length));
        m4236a((Object[]) toHashSet, hashSet);
        return hashSet;
    }

    /* renamed from: a */
    public static final boolean m4244a(@NotNull byte[] contains, byte b) {
        Intrinsics.m3923c(contains, "$this$contains");
        return m4233b(contains, b) >= 0;
    }

    /* renamed from: a */
    public static final boolean m4235a(@NotNull short[] contains, short s) {
        Intrinsics.m3923c(contains, "$this$contains");
        return m4227b(contains, s) >= 0;
    }

    /* renamed from: c */
    public static final int m4220c(@NotNull short[] lastIndexOf, short s) {
        Intrinsics.m3923c(lastIndexOf, "$this$lastIndexOf");
        for (int length = lastIndexOf.length - 1; length >= 0; length--) {
            if (s == lastIndexOf[length]) {
                return length;
            }
        }
        return -1;
    }

    /* renamed from: a */
    public static final boolean m4241a(@NotNull int[] contains, int i) {
        Intrinsics.m3923c(contains, "$this$contains");
        return m4231b(contains, i) >= 0;
    }

    /* renamed from: a */
    public static final boolean m4240a(@NotNull long[] contains, long j) {
        Intrinsics.m3923c(contains, "$this$contains");
        return m4230b(contains, j) >= 0;
    }

    /* renamed from: b */
    public static final int m4233b(@NotNull byte[] indexOf, byte b) {
        Intrinsics.m3923c(indexOf, "$this$indexOf");
        int length = indexOf.length;
        for (int i = 0; i < length; i++) {
            if (b == indexOf[i]) {
                return i;
            }
        }
        return -1;
    }

    /* renamed from: c */
    public static final int m4223c(@NotNull int[] lastIndexOf, int i) {
        Intrinsics.m3923c(lastIndexOf, "$this$lastIndexOf");
        for (int length = lastIndexOf.length - 1; length >= 0; length--) {
            if (i == lastIndexOf[length]) {
                return length;
            }
        }
        return -1;
    }

    /* renamed from: a */
    public static final boolean m4234a(@NotNull boolean[] contains, boolean z) {
        Intrinsics.m3923c(contains, "$this$contains");
        return m4226b(contains, z) >= 0;
    }

    /* renamed from: a */
    public static final boolean m4242a(@NotNull char[] contains, char c) {
        Intrinsics.m3923c(contains, "$this$contains");
        return m4232b(contains, c) >= 0;
    }

    /* renamed from: b */
    public static final int m4227b(@NotNull short[] indexOf, short s) {
        Intrinsics.m3923c(indexOf, "$this$indexOf");
        int length = indexOf.length;
        for (int i = 0; i < length; i++) {
            if (s == indexOf[i]) {
                return i;
            }
        }
        return -1;
    }

    /* renamed from: c */
    public static final int m4222c(@NotNull long[] lastIndexOf, long j) {
        Intrinsics.m3923c(lastIndexOf, "$this$lastIndexOf");
        for (int length = lastIndexOf.length - 1; length >= 0; length--) {
            if (j == lastIndexOf[length]) {
                return length;
            }
        }
        return -1;
    }

    /* renamed from: a */
    public static final char m4243a(@NotNull char[] single) {
        Intrinsics.m3923c(single, "$this$single");
        int length = single.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        } else if (length == 1) {
            return single[0];
        } else {
            throw new IllegalArgumentException("Array has more than one element.");
        }
    }

    /* renamed from: b */
    public static final int m4231b(@NotNull int[] indexOf, int i) {
        Intrinsics.m3923c(indexOf, "$this$indexOf");
        int length = indexOf.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (i == indexOf[i2]) {
                return i2;
            }
        }
        return -1;
    }

    /* renamed from: c */
    public static final int m4219c(@NotNull boolean[] lastIndexOf, boolean z) {
        Intrinsics.m3923c(lastIndexOf, "$this$lastIndexOf");
        for (int length = lastIndexOf.length - 1; length >= 0; length--) {
            if (z == lastIndexOf[length]) {
                return length;
            }
        }
        return -1;
    }

    /* renamed from: b */
    public static final int m4230b(@NotNull long[] indexOf, long j) {
        Intrinsics.m3923c(indexOf, "$this$indexOf");
        int length = indexOf.length;
        for (int i = 0; i < length; i++) {
            if (j == indexOf[i]) {
                return i;
            }
        }
        return -1;
    }

    /* renamed from: c */
    public static final int m4224c(@NotNull char[] lastIndexOf, char c) {
        Intrinsics.m3923c(lastIndexOf, "$this$lastIndexOf");
        for (int length = lastIndexOf.length - 1; length >= 0; length--) {
            if (c == lastIndexOf[length]) {
                return length;
            }
        }
        return -1;
    }

    @NotNull
    /* renamed from: a */
    public static final <T, C extends Collection<? super T>> C m4236a(@NotNull T[] toCollection, @NotNull C destination) {
        Intrinsics.m3923c(toCollection, "$this$toCollection");
        Intrinsics.m3923c(destination, "destination");
        for (T t : toCollection) {
            destination.add(t);
        }
        return destination;
    }

    /* renamed from: b */
    public static final int m4226b(@NotNull boolean[] indexOf, boolean z) {
        Intrinsics.m3923c(indexOf, "$this$indexOf");
        int length = indexOf.length;
        for (int i = 0; i < length; i++) {
            if (z == indexOf[i]) {
                return i;
            }
        }
        return -1;
    }

    @Nullable
    /* renamed from: c */
    public static final <T> T m4221c(@NotNull T[] singleOrNull) {
        Intrinsics.m3923c(singleOrNull, "$this$singleOrNull");
        if (singleOrNull.length == 1) {
            return singleOrNull[0];
        }
        return null;
    }

    /* renamed from: a */
    public static /* synthetic */ Appendable m4238a(Object[] objArr, Appendable appendable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, Function1 function1, int i2, Object obj) {
        String str = (i2 & 2) != 0 ? ", " : charSequence;
        CharSequence charSequence5 = "";
        CharSequence charSequence6 = (i2 & 4) != 0 ? charSequence5 : charSequence2;
        if ((i2 & 8) == 0) {
            charSequence5 = charSequence3;
        }
        m4239a(objArr, appendable, str, charSequence6, charSequence5, (i2 & 16) != 0 ? -1 : i, (i2 & 32) != 0 ? "..." : charSequence4, (i2 & 64) != 0 ? null : function1);
        return appendable;
    }

    @NotNull
    /* renamed from: a */
    public static final <T, A extends Appendable> A m4239a(@NotNull T[] joinTo, @NotNull A buffer, @NotNull CharSequence separator, @NotNull CharSequence prefix, @NotNull CharSequence postfix, int i, @NotNull CharSequence truncated, @Nullable Function1<? super T, ? extends CharSequence> function1) {
        Intrinsics.m3923c(joinTo, "$this$joinTo");
        Intrinsics.m3923c(buffer, "buffer");
        Intrinsics.m3923c(separator, "separator");
        Intrinsics.m3923c(prefix, "prefix");
        Intrinsics.m3923c(postfix, "postfix");
        Intrinsics.m3923c(truncated, "truncated");
        buffer.append(prefix);
        int i2 = 0;
        for (T t : joinTo) {
            i2++;
            if (i2 > 1) {
                buffer.append(separator);
            }
            if (i >= 0 && i2 > i) {
                break;
            }
            Appendable.m3715a(buffer, t, function1);
        }
        if (i >= 0 && i2 > i) {
            buffer.append(truncated);
        }
        buffer.append(postfix);
        return buffer;
    }

    /* renamed from: b */
    public static final int m4232b(@NotNull char[] indexOf, char c) {
        Intrinsics.m3923c(indexOf, "$this$indexOf");
        int length = indexOf.length;
        for (int i = 0; i < length; i++) {
            if (c == indexOf[i]) {
                return i;
            }
        }
        return -1;
    }

    /* renamed from: b */
    public static final <T> int m4229b(@NotNull T[] lastIndex) {
        Intrinsics.m3923c(lastIndex, "$this$lastIndex");
        return lastIndex.length - 1;
    }
}
