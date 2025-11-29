package kotlin.sequences;

import java.util.Iterator;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.RestrictsSuspension;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: SequenceBuilder.kt */
@RestrictsSuspension
/* loaded from: classes.dex */
public abstract class SequenceScope<T> {
    @Nullable
    /* renamed from: a */
    public abstract Object mo3779a(T t, @NotNull Continuation<? super Unit> continuation);

    @Nullable
    /* renamed from: a */
    public abstract Object mo3778a(@NotNull Iterator<? extends T> it, @NotNull Continuation<? super Unit> continuation);

    @Nullable
    /* renamed from: a */
    public final Object m3777a(@NotNull Sequence<? extends T> sequence, @NotNull Continuation<? super Unit> continuation) {
        Object a = mo3778a((Iterator) sequence.iterator(), continuation);
        return a == IntrinsicsKt__IntrinsicsKt.m4014a() ? a : Unit.f40224a;
    }
}
