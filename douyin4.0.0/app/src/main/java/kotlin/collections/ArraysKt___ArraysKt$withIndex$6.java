package kotlin.collections;

import kotlin.Metadata;
import kotlin.jvm.functions.Functions;
import kotlin.jvm.internal.ArrayIteratorsKt;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: _Arrays.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m3940d2 = {"<anonymous>", "Lkotlin/collections/FloatIterator;", "invoke"}, m3939k = 3, m3938mv = {1, 1, 16})
/* loaded from: classes2.dex */
final class ArraysKt___ArraysKt$withIndex$6 extends Lambda implements Functions<FloatIterator> {
    final /* synthetic */ float[] $this_withIndex;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ArraysKt___ArraysKt$withIndex$6(float[] fArr) {
        super(0);
        this.$this_withIndex = fArr;
    }

    @Override // kotlin.jvm.functions.Functions
    @NotNull
    public final FloatIterator invoke() {
        return ArrayIteratorsKt.iterator(this.$this_withIndex);
    }
}
