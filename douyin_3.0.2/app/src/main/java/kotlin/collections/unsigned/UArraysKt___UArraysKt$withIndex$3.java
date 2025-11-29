package kotlin.collections.unsigned;

import kotlin.Metadata;
import kotlin.UByteArray;
import kotlin.collections.UIterators;
import kotlin.jvm.functions.Functions;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: _UArrays.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m3936d2 = {"<anonymous>", "Lkotlin/collections/UByteIterator;", "invoke"}, m3935k = 3, m3934mv = {1, 1, 15})
/* loaded from: classes2.dex */
final class UArraysKt___UArraysKt$withIndex$3 extends Lambda implements Functions<UIterators> {
    final /* synthetic */ byte[] $this_withIndex;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UArraysKt___UArraysKt$withIndex$3(byte[] bArr) {
        super(0);
        this.$this_withIndex = bArr;
    }

    @Override // kotlin.jvm.functions.Functions
    @NotNull
    public final UIterators invoke() {
        return UByteArray.m39079iteratorimpl(this.$this_withIndex);
    }
}
