package kotlinx.coroutines.scheduling;

import org.jetbrains.annotations.NotNull;

/* compiled from: Tasks.kt */
/* loaded from: classes2.dex */
public final class g implements i {
    public static final g p0 = new g();
    @NotNull
    private static final TaskMode o0 = TaskMode.NON_BLOCKING;

    private g() {
    }

    @Override // kotlinx.coroutines.scheduling.i
    public void Z() {
    }

    @Override // kotlinx.coroutines.scheduling.i
    @NotNull
    public TaskMode a0() {
        return o0;
    }
}
