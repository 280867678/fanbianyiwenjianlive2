package kotlinx.coroutines.scheduling;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: Tasks.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0007\u001a\u00020\bH\u0016R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, m3936d2 = {"Lkotlinx/coroutines/scheduling/NonBlockingContext;", "Lkotlinx/coroutines/scheduling/TaskContext;", "()V", "taskMode", "Lkotlinx/coroutines/scheduling/TaskMode;", "getTaskMode", "()Lkotlinx/coroutines/scheduling/TaskMode;", "afterTask", "", "kotlinx-coroutines-core"}, m3935k = 1, m3934mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.scheduling.g  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class NonBlockingContext implements TaskContext {

    /* renamed from: a */
    public static final NonBlockingContext f32680a = new NonBlockingContext();
    @NotNull

    /* renamed from: b */
    private static final Tasks f32681b = Tasks.NON_BLOCKING;

    @Override // kotlinx.coroutines.scheduling.TaskContext
    /* renamed from: b */
    public void mo2110b() {
    }

    private NonBlockingContext() {
    }

    @Override // kotlinx.coroutines.scheduling.TaskContext
    @NotNull
    /* renamed from: e */
    public Tasks mo2109e() {
        return f32681b;
    }
}
