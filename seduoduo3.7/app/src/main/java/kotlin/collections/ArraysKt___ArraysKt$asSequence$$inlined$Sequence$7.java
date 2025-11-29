package kotlin.collections;

import java.util.Iterator;
import kotlin.jvm.internal.ArrayIteratorsKt;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;

/* compiled from: Sequences.kt */
/* loaded from: classes.dex */
public final class ArraysKt___ArraysKt$asSequence$$inlined$Sequence$7 implements Sequence<Double> {

    /* renamed from: a */
    public final /* synthetic */ double[] f40293a;

    @Override // kotlin.sequences.Sequence
    @NotNull
    public Iterator<Double> iterator() {
        return ArrayIteratorsKt.m3955a(this.f40293a);
    }
}
