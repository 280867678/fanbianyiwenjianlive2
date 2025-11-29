package kotlinx.coroutines;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.scheduling.h;
import kotlinx.coroutines.scheduling.i;
import org.jetbrains.annotations.NotNull;

/* compiled from: SchedulerTask.kt */
/* loaded from: classes2.dex */
public final class b3 {
    @NotNull
    public static final i a(@NotNull h taskContext) {
        Intrinsics.checkParameterIsNotNull(taskContext, "$this$taskContext");
        return taskContext.p0;
    }

    public static /* synthetic */ void b(h hVar) {
    }

    public static final void a(@NotNull i afterTask) {
        Intrinsics.checkParameterIsNotNull(afterTask, "$this$afterTask");
        afterTask.Z();
    }
}
