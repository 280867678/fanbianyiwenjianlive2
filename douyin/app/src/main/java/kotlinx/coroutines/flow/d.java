package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Builders.kt */
/* loaded from: classes2.dex */
final class d implements e {

    /* renamed from: a  reason: collision with root package name */
    public static final d f10063a = new d();

    private d() {
    }

    @Override // kotlinx.coroutines.flow.e
    @Nullable
    public Object a(@NotNull f<?> fVar, @NotNull Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }
}
