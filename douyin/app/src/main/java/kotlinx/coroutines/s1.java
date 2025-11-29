package kotlinx.coroutines;

import java.io.Closeable;
import java.util.concurrent.Executor;
import org.jetbrains.annotations.NotNull;

/* compiled from: Executors.kt */
/* loaded from: classes2.dex */
public abstract class s1 extends k0 implements Closeable {
    @NotNull
    public abstract Executor b0();

    public abstract void close();
}
