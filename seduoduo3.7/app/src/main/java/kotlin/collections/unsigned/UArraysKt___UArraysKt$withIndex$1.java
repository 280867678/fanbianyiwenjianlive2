package kotlin.collections.unsigned;

import java.util.Iterator;
import kotlin.UInt;
import kotlin.UIntArray;
import kotlin.jvm.functions.Functions;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: _UArrays.kt */
/* loaded from: classes.dex */
public final class UArraysKt___UArraysKt$withIndex$1 extends Lambda implements Functions<Iterator<? extends UInt>> {

    /* renamed from: b */
    public final /* synthetic */ int[] f40385b;

    @Override // kotlin.jvm.functions.Functions
    @NotNull
    /* renamed from: c  reason: avoid collision after fix types in other method */
    public final Iterator<? extends UInt> mo3658c() {
        return UIntArray.m4367d(this.f40385b);
    }
}
