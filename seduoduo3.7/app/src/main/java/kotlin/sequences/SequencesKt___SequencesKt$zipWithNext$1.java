package kotlin.sequences;

import kotlin.Tuples;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: _Sequences.kt */
/* loaded from: classes.dex */
public final class SequencesKt___SequencesKt$zipWithNext$1 extends Lambda implements Function2<T, T, Tuples<? extends T, ? extends T>> {

    /* renamed from: b */
    public static final SequencesKt___SequencesKt$zipWithNext$1 f40820b = new SequencesKt___SequencesKt$zipWithNext$1();

    public SequencesKt___SequencesKt$zipWithNext$1() {
        super(2);
    }

    @Override // kotlin.jvm.functions.Function2
    @NotNull
    /* renamed from: b */
    public final Tuples<T, T> mo3665b(T t, T t2) {
        return TuplesKt.m4405a(t, t2);
    }
}
