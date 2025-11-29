package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Collect.kt */
/* loaded from: classes2.dex */
public final class k implements f<R> {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ f f10110a;

    public k(f fVar) {
        this.f10110a = fVar;
    }

    @Override // kotlinx.coroutines.flow.f
    @Nullable
    public Object a(Object obj, @NotNull Continuation continuation) {
        return this.f10110a.a(obj, continuation);
    }
}
