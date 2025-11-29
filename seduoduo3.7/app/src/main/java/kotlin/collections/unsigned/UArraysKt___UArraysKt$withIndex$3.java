package kotlin.collections.unsigned;

import java.util.Iterator;
import kotlin.UByte;
import kotlin.UByteArray;
import kotlin.jvm.functions.Functions;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: _UArrays.kt */
/* loaded from: classes.dex */
public final class UArraysKt___UArraysKt$withIndex$3 extends Lambda implements Functions<Iterator<? extends UByte>> {

    /* renamed from: b */
    public final /* synthetic */ byte[] f40387b;

    @Override // kotlin.jvm.functions.Functions
    @NotNull
    /* renamed from: c  reason: avoid collision after fix types in other method */
    public final Iterator<? extends UByte> mo3658c() {
        return UByteArray.m4387d(this.f40387b);
    }
}
