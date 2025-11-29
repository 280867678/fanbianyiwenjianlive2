package kotlin.collections.builders;

import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ListBuilder.kt */
/* loaded from: classes.dex */
public final class ListBuilderKt {
    /* renamed from: c */
    public static final <E> void m4107c(@NotNull E[] resetRange, int i, int i2) {
        Intrinsics.m3923c(resetRange, "$this$resetRange");
        while (i < i2) {
            m4110b(resetRange, i);
            i++;
        }
    }

    /* renamed from: d */
    public static final <T> int m4106d(T[] tArr, int i, int i2) {
        int i3 = 1;
        for (int i4 = 0; i4 < i2; i4++) {
            T t = tArr[i + i4];
            i3 = (i3 * 31) + (t != null ? t.hashCode() : 0);
        }
        return i3;
    }

    /* renamed from: e */
    public static final <T> String m4105e(T[] tArr, int i, int i2) {
        StringBuilder sb = new StringBuilder((i2 * 3) + 2);
        sb.append("[");
        for (int i3 = 0; i3 < i2; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            sb.append(tArr[i + i3]);
        }
        sb.append("]");
        String sb2 = sb.toString();
        Intrinsics.m3926b(sb2, "sb.toString()");
        return sb2;
    }

    /* renamed from: b */
    public static final <T> boolean m4108b(T[] tArr, int i, int i2, List<?> list) {
        if (i2 != list.size()) {
            return false;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            if (true ^ Intrinsics.m3933a(tArr[i + i3], list.get(i3))) {
                return false;
            }
        }
        return true;
    }

    @NotNull
    /* renamed from: a */
    public static final <E> E[] m4114a(int i) {
        if (i >= 0) {
            return (E[]) new Object[i];
        }
        throw new IllegalArgumentException("capacity must be non-negative.");
    }

    /* renamed from: b */
    public static final <E> void m4110b(@NotNull E[] resetAt, int i) {
        Intrinsics.m3923c(resetAt, "$this$resetAt");
        resetAt[i] = null;
    }

    @NotNull
    /* renamed from: a */
    public static final <T> T[] m4113a(@NotNull T[] copyOfUninitializedElements, int i) {
        Intrinsics.m3923c(copyOfUninitializedElements, "$this$copyOfUninitializedElements");
        T[] tArr = (T[]) Arrays.copyOf(copyOfUninitializedElements, i);
        Intrinsics.m3926b(tArr, "java.util.Arrays.copyOf(this, newSize)");
        if (tArr != null) {
            return tArr;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
    }
}
