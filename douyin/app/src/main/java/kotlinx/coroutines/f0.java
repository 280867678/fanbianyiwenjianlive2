package kotlinx.coroutines;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.internal.k;
import org.jetbrains.annotations.Nullable;

/* compiled from: CompletionHandler.kt */
/* loaded from: classes2.dex */
public abstract class f0 extends k implements Function1<Throwable, Unit> {
    public abstract void e(@Nullable Throwable th);
}
