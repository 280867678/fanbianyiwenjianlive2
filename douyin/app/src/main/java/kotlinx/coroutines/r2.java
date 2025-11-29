package kotlinx.coroutines;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Job.kt */
@InternalCoroutinesApi
/* loaded from: classes2.dex */
public final class r2 implements i1, t {
    public static final r2 o0 = new r2();

    private r2() {
    }

    @Override // kotlinx.coroutines.i1
    public void b() {
    }

    @Override // kotlinx.coroutines.t
    public boolean c(@NotNull Throwable cause) {
        Intrinsics.checkParameterIsNotNull(cause, "cause");
        return false;
    }

    @NotNull
    public String toString() {
        return "NonDisposableHandle";
    }
}
