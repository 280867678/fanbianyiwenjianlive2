package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: FlowCollector.kt */
/* loaded from: classes2.dex */
public interface f<T> {
    @Nullable
    Object a(T t, @NotNull Continuation<? super Unit> continuation);
}
