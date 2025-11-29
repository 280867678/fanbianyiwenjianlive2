package kotlinx.coroutines.flow.internal;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.InternalCoroutinesApi;
import kotlinx.coroutines.channels.g0;
import kotlinx.coroutines.flow.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: SendingCollector.kt */
@InternalCoroutinesApi
/* loaded from: classes2.dex */
public final class r<T> implements f<T> {

    /* renamed from: a  reason: collision with root package name */
    private final g0<T> f10105a;

    /* JADX WARN: Multi-variable type inference failed */
    public r(@NotNull g0<? super T> channel) {
        Intrinsics.checkParameterIsNotNull(channel, "channel");
        this.f10105a = channel;
    }

    @Override // kotlinx.coroutines.flow.f
    @Nullable
    public Object a(T t, @NotNull Continuation<? super Unit> continuation) {
        return this.f10105a.a(t, continuation);
    }
}
