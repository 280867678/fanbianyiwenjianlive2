package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.internal.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Builders.kt */
/* loaded from: classes2.dex */
public final class x<T> implements e<T> {

    /* renamed from: a  reason: collision with root package name */
    private final Function2<f<? super T>, Continuation<? super Unit>, Object> f10148a;

    /* JADX WARN: Multi-variable type inference failed */
    public x(@NotNull Function2<? super f<? super T>, ? super Continuation<? super Unit>, ? extends Object> block) {
        Intrinsics.checkParameterIsNotNull(block, "block");
        this.f10148a = block;
    }

    @Override // kotlinx.coroutines.flow.e
    @Nullable
    public Object a(@NotNull f<? super T> fVar, @NotNull Continuation<? super Unit> continuation) {
        return this.f10148a.invoke(new q(fVar, continuation.getContext()), continuation);
    }
}
