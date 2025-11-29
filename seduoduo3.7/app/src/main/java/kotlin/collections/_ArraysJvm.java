package kotlin.collections;

import java.util.Arrays;
import java.util.List;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* renamed from: kotlin.collections.ArraysKt___ArraysJvmKt */
/* loaded from: classes.dex */
public class _ArraysJvm extends Arrays {
    @NotNull
    /* renamed from: a */
    public static final <T> List<T> m4273a(@NotNull T[] asList) {
        Intrinsics.m3923c(asList, "$this$asList");
        List<T> a = ArraysUtilJVM.m4217a(asList);
        Intrinsics.m3926b(a, "ArraysUtilJVM.asList(this)");
        return a;
    }

    /* renamed from: a */
    public static /* synthetic */ Object[] m4269a(Object[] objArr, Object[] objArr2, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = objArr.length;
        }
        m4270a(objArr, objArr2, i, i2, i3);
        return objArr2;
    }

    @NotNull
    /* renamed from: a */
    public static final <T> T[] m4270a(@NotNull T[] copyInto, @NotNull T[] destination, int i, int i2, int i3) {
        Intrinsics.m3923c(copyInto, "$this$copyInto");
        Intrinsics.m3923c(destination, "destination");
        System.arraycopy(copyInto, i2, destination, i, i3 - i2);
        return destination;
    }

    @PublishedApi
    @NotNull
    /* renamed from: a */
    public static final <T> T[] m4272a(@NotNull T[] copyOfRangeImpl, int i, int i2) {
        Intrinsics.m3923c(copyOfRangeImpl, "$this$copyOfRangeImpl");
        ArraysJVM.m4276a(i2, copyOfRangeImpl.length);
        T[] tArr = (T[]) Arrays.copyOfRange(copyOfRangeImpl, i, i2);
        Intrinsics.m3926b(tArr, "java.util.Arrays.copyOfR…this, fromIndex, toIndex)");
        return tArr;
    }

    /* renamed from: a */
    public static final <T> void m4271a(@NotNull T[] fill, T t, int i, int i2) {
        Intrinsics.m3923c(fill, "$this$fill");
        Arrays.fill(fill, i, i2, t);
    }

    /* renamed from: a */
    public static final void m4274a(@NotNull int[] fill, int i, int i2, int i3) {
        Intrinsics.m3923c(fill, "$this$fill");
        Arrays.fill(fill, i2, i3, i);
    }
}
