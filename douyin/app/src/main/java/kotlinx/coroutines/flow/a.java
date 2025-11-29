package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.FlowPreview;
import kotlinx.coroutines.InternalCoroutinesApi;
import kotlinx.coroutines.flow.internal.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Flow.kt */
@FlowPreview
/* loaded from: classes2.dex */
public abstract class a<T> implements e<T> {
    @Override // kotlinx.coroutines.flow.e
    @InternalCoroutinesApi
    @Nullable
    public final Object a(@NotNull f<? super T> fVar, @NotNull Continuation<? super Unit> continuation) {
        return b(new q(fVar, continuation.getContext()), continuation);
    }

    @Nullable
    public abstract Object b(@NotNull f<? super T> fVar, @NotNull Continuation<? super Unit> continuation);
}
