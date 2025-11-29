package kotlin.collections;

import java.util.Iterator;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;

/* renamed from: kotlin.collections.ArraysKt___ArraysKt$asSequence$$inlined$Sequence$1 */
/* loaded from: classes.dex */
public final class Sequences implements Sequence<T> {

    /* renamed from: a */
    public final /* synthetic */ Object[] f40287a;

    @Override // kotlin.sequences.Sequence
    @NotNull
    public Iterator<T> iterator() {
        return ArrayIteratorKt.m3958a(this.f40287a);
    }
}
