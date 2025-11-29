package kotlin.collections;

import java.util.Iterator;
import kotlin.jvm.functions.Functions;
import kotlin.jvm.internal.ArrayIteratorsKt;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: _Arrays.kt */
/* loaded from: classes.dex */
public final class ArraysKt___ArraysKt$withIndex$9 extends Lambda implements Functions<Iterator<? extends Character>> {

    /* renamed from: b */
    public final /* synthetic */ char[] f40304b;

    @Override // kotlin.jvm.functions.Functions
    @NotNull
    /* renamed from: c  reason: avoid collision after fix types in other method */
    public final Iterator<? extends Character> mo3658c() {
        return ArrayIteratorsKt.m3956a(this.f40304b);
    }
}
