package kotlin.collections.unsigned;

import java.util.Iterator;
import kotlin.ULong;
import kotlin.ULongArray;
import kotlin.jvm.functions.Functions;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: _UArrays.kt */
/* loaded from: classes.dex */
public final class UArraysKt___UArraysKt$withIndex$2 extends Lambda implements Functions<Iterator<? extends ULong>> {

    /* renamed from: b */
    public final /* synthetic */ long[] f40386b;

    @Override // kotlin.jvm.functions.Functions
    @NotNull
    /* renamed from: c  reason: avoid collision after fix types in other method */
    public final Iterator<? extends ULong> mo3658c() {
        return ULongArray.m4347d(this.f40386b);
    }
}
