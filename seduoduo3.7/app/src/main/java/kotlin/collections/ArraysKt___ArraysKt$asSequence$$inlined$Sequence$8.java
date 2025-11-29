package kotlin.collections;

import java.util.Iterator;
import kotlin.jvm.internal.ArrayIteratorsKt;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;

/* compiled from: Sequences.kt */
/* loaded from: classes.dex */
public final class ArraysKt___ArraysKt$asSequence$$inlined$Sequence$8 implements Sequence<Boolean> {

    /* renamed from: a */
    public final /* synthetic */ boolean[] f40294a;

    @Override // kotlin.sequences.Sequence
    @NotNull
    public Iterator<Boolean> iterator() {
        return ArrayIteratorsKt.m3950a(this.f40294a);
    }
}
