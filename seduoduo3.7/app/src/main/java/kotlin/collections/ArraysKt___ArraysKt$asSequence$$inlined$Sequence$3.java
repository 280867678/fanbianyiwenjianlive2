package kotlin.collections;

import java.util.Iterator;
import kotlin.jvm.internal.ArrayIteratorsKt;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;

/* compiled from: Sequences.kt */
/* loaded from: classes.dex */
public final class ArraysKt___ArraysKt$asSequence$$inlined$Sequence$3 implements Sequence<Short> {

    /* renamed from: a */
    public final /* synthetic */ short[] f40289a;

    @Override // kotlin.sequences.Sequence
    @NotNull
    public Iterator<Short> iterator() {
        return ArrayIteratorsKt.m3951a(this.f40289a);
    }
}
