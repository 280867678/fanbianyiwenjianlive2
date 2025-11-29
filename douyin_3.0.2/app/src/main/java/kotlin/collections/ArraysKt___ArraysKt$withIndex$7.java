package kotlin.collections;

import kotlin.Metadata;
import kotlin.jvm.functions.Functions;
import kotlin.jvm.internal.ArrayIteratorsKt;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: _Arrays.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m3936d2 = {"<anonymous>", "Lkotlin/collections/DoubleIterator;", "invoke"}, m3935k = 3, m3934mv = {1, 1, 15})
/* loaded from: classes2.dex */
final class ArraysKt___ArraysKt$withIndex$7 extends Lambda implements Functions<DoubleIterator> {
    final /* synthetic */ double[] $this_withIndex;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ArraysKt___ArraysKt$withIndex$7(double[] dArr) {
        super(0);
        this.$this_withIndex = dArr;
    }

    @Override // kotlin.jvm.functions.Functions
    @NotNull
    public final DoubleIterator invoke() {
        return ArrayIteratorsKt.iterator(this.$this_withIndex);
    }
}
