package kotlin.collections;

import java.util.Iterator;
import kotlin.jvm.functions.Functions;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: _Arrays.kt */
/* loaded from: classes.dex */
public final class ArraysKt___ArraysKt$withIndex$1 extends Lambda implements Functions<Iterator<? extends T>> {

    /* renamed from: b */
    public final /* synthetic */ Object[] f40296b;

    @Override // kotlin.jvm.functions.Functions
    @NotNull
    /* renamed from: c */
    public final Iterator<T> mo3658c() {
        return ArrayIteratorKt.m3958a(this.f40296b);
    }
}
