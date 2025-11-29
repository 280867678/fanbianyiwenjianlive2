package kotlin.sequences;

import kotlin.internal.LowPriorityInOverloadResolution;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Sequences.kt */
/* loaded from: classes.dex */
public class SequencesKt__SequencesKt extends SequencesKt__SequencesJVMKt {
    @LowPriorityInOverloadResolution
    @NotNull
    /* renamed from: a */
    public static final <T> Sequence<T> m3775a(@Nullable T t, @NotNull Function1<? super T, ? extends T> nextFunction) {
        Intrinsics.m3923c(nextFunction, "nextFunction");
        if (t == null) {
            return EmptySequence.f40723a;
        }
        return new GeneratorSequence(new SequencesKt__SequencesKt$generateSequence$2(t), nextFunction);
    }
}
