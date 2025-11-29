package kotlinx.coroutines.sync;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Semaphore.kt */
/* loaded from: classes2.dex */
public interface e {
    int a();

    @Nullable
    Object a(@NotNull Continuation<? super Unit> continuation);

    boolean b();

    void release();
}
