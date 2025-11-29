package kotlinx.coroutines.scheduling;

import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Tasks.kt */
/* loaded from: classes2.dex */
public abstract class h implements Runnable {
    @JvmField
    public long o0;
    @JvmField
    @NotNull
    public i p0;

    public h(long j, @NotNull i taskContext) {
        Intrinsics.checkParameterIsNotNull(taskContext, "taskContext");
        this.o0 = j;
        this.p0 = taskContext;
    }

    @NotNull
    public final TaskMode b() {
        return this.p0.a0();
    }

    public h() {
        this(0L, g.p0);
    }
}
