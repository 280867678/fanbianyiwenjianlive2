package kotlin.collections;

import java.util.Iterator;
import kotlin.jvm.internal.ArrayIteratorsKt;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;

/* compiled from: Sequences.kt */
/* loaded from: classes.dex */
public final class ArraysKt___ArraysKt$asSequence$$inlined$Sequence$5 implements Sequence<Long> {

    /* renamed from: a */
    public final /* synthetic */ long[] f40291a;

    @Override // kotlin.sequences.Sequence
    @NotNull
    public Iterator<Long> iterator() {
        return ArrayIteratorsKt.m3952a(this.f40291a);
    }
}
