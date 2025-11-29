package kotlin.collections;

import java.util.Iterator;
import kotlin.jvm.functions.Functions;
import kotlin.jvm.internal.ArrayIteratorsKt;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: _Arrays.kt */
/* loaded from: classes.dex */
public final class ArraysKt___ArraysKt$withIndex$5 extends Lambda implements Functions<Iterator<? extends Long>> {

    /* renamed from: b */
    public final /* synthetic */ long[] f40300b;

    @Override // kotlin.jvm.functions.Functions
    @NotNull
    /* renamed from: c  reason: avoid collision after fix types in other method */
    public final Iterator<? extends Long> mo3658c() {
        return ArrayIteratorsKt.m3952a(this.f40300b);
    }
}
