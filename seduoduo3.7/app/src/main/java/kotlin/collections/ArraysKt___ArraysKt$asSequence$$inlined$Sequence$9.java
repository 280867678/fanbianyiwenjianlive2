package kotlin.collections;

import java.util.Iterator;
import kotlin.jvm.internal.ArrayIteratorsKt;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;

/* compiled from: Sequences.kt */
/* loaded from: classes.dex */
public final class ArraysKt___ArraysKt$asSequence$$inlined$Sequence$9 implements Sequence<Character> {

    /* renamed from: a */
    public final /* synthetic */ char[] f40295a;

    @Override // kotlin.sequences.Sequence
    @NotNull
    public Iterator<Character> iterator() {
        return ArrayIteratorsKt.m3956a(this.f40295a);
    }
}
