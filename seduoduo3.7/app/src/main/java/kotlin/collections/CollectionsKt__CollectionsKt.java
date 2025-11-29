package kotlin.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

/* compiled from: Collections.kt */
/* loaded from: classes.dex */
public class CollectionsKt__CollectionsKt extends CollectionsJVM {
    @NotNull
    /* renamed from: a */
    public static final <T> List<T> m4213a() {
        return EmptyList.f40310a;
    }

    @NotNull
    /* renamed from: b */
    public static final <T> List<T> m4207b(@NotNull T... elements) {
        Intrinsics.m3923c(elements, "elements");
        return elements.length > 0 ? _ArraysJvm.m4273a(elements) : m4213a();
    }

    @NotNull
    /* renamed from: c */
    public static final <T> List<T> m4205c(@NotNull T... elements) {
        Intrinsics.m3923c(elements, "elements");
        return elements.length == 0 ? new ArrayList() : new ArrayList(new Collections(elements, true));
    }

    @NotNull
    /* renamed from: a */
    public static final <T> ArrayList<T> m4210a(@NotNull T... elements) {
        Intrinsics.m3923c(elements, "elements");
        return elements.length == 0 ? new ArrayList<>() : new ArrayList<>(new Collections(elements, true));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: b */
    public static final <T> List<T> m4208b(@NotNull List<? extends T> optimizeReadOnlyList) {
        Intrinsics.m3923c(optimizeReadOnlyList, "$this$optimizeReadOnlyList");
        int size = optimizeReadOnlyList.size();
        if (size != 0) {
            return size != 1 ? optimizeReadOnlyList : CollectionsJVM.m4215a(optimizeReadOnlyList.get(0));
        }
        return m4213a();
    }

    @PublishedApi
    /* renamed from: c */
    public static final void m4206c() {
        throw new ArithmeticException("Index overflow has happened.");
    }

    @NotNull
    /* renamed from: a */
    public static final IntRange m4212a(@NotNull Collection<?> indices) {
        Intrinsics.m3923c(indices, "$this$indices");
        return new IntRange(0, indices.size() - 1);
    }

    /* renamed from: a */
    public static final <T> int m4211a(@NotNull List<? extends T> lastIndex) {
        Intrinsics.m3923c(lastIndex, "$this$lastIndex");
        return lastIndex.size() - 1;
    }

    @PublishedApi
    /* renamed from: b */
    public static final void m4209b() {
        throw new ArithmeticException("Count overflow has happened.");
    }
}
