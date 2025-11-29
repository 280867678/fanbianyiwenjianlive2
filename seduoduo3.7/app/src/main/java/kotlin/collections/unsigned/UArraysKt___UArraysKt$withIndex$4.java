package kotlin.collections.unsigned;

import java.util.Iterator;
import kotlin.UShort;
import kotlin.UShortArray;
import kotlin.jvm.functions.Functions;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: _UArrays.kt */
/* loaded from: classes.dex */
public final class UArraysKt___UArraysKt$withIndex$4 extends Lambda implements Functions<Iterator<? extends UShort>> {

    /* renamed from: b */
    public final /* synthetic */ short[] f40388b;

    @Override // kotlin.jvm.functions.Functions
    @NotNull
    /* renamed from: c  reason: avoid collision after fix types in other method */
    public final Iterator<? extends UShort> mo3658c() {
        return UShortArray.m4327d(this.f40388b);
    }
}
