package kotlin.collections;

import java.util.Iterator;
import kotlin.jvm.internal.ArrayIteratorsKt;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;

/* compiled from: Sequences.kt */
/* loaded from: classes.dex */
public final class ArraysKt___ArraysKt$asSequence$$inlined$Sequence$6 implements Sequence<Float> {

    /* renamed from: a */
    public final /* synthetic */ float[] f40292a;

    @Override // kotlin.sequences.Sequence
    @NotNull
    public Iterator<Float> iterator() {
        return ArrayIteratorsKt.m3954a(this.f40292a);
    }
}
