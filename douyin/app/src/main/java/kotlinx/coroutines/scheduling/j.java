package kotlinx.coroutines.scheduling;

import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.t0;
import org.jetbrains.annotations.NotNull;

/* compiled from: Tasks.kt */
/* loaded from: classes2.dex */
public final class j extends h {
    @JvmField
    @NotNull
    public final Runnable q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(@NotNull Runnable block, long j, @NotNull i taskContext) {
        super(j, taskContext);
        Intrinsics.checkParameterIsNotNull(block, "block");
        Intrinsics.checkParameterIsNotNull(taskContext, "taskContext");
        this.q0 = block;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.q0.run();
        } finally {
            this.p0.Z();
        }
    }

    @NotNull
    public String toString() {
        return "Task[" + t0.a(this.q0) + '@' + t0.b(this.q0) + ", " + this.o0 + ", " + this.p0 + ']';
    }
}
