package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.FlowKt__TransformKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Collect.kt */
/* loaded from: classes2.dex */
public final class u implements f<T> {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ f f10144a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ FlowKt__TransformKt.a f10145b;

    public u(f fVar, FlowKt__TransformKt.a aVar) {
        this.f10144a = fVar;
        this.f10145b = aVar;
    }

    @Override // kotlinx.coroutines.flow.f
    @Nullable
    public Object a(Object obj, @NotNull Continuation continuation) {
        f fVar = this.f10144a;
        if (obj != null) {
            return fVar.a(obj, continuation);
        }
        return Unit.INSTANCE;
    }
}
