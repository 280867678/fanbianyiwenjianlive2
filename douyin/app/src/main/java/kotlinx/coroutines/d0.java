package kotlinx.coroutines;

import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: CancellableContinuationImpl.kt */
/* loaded from: classes2.dex */
final class d0 {
    @JvmField
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    public final Object f9865a;
    @JvmField
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    public final Object f9866b;
    @JvmField
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final s2 f9867c;

    public d0(@Nullable Object obj, @Nullable Object obj2, @NotNull s2 token) {
        Intrinsics.checkParameterIsNotNull(token, "token");
        this.f9865a = obj;
        this.f9866b = obj2;
        this.f9867c = token;
    }

    @NotNull
    public String toString() {
        return "CompletedIdempotentResult[" + this.f9866b + ']';
    }
}
