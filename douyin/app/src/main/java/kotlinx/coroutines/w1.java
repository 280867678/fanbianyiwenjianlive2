package kotlinx.coroutines;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import org.jetbrains.annotations.NotNull;

/* compiled from: CoroutineScope.kt */
/* loaded from: classes2.dex */
public final class w1 implements p0 {
    public static final w1 o0 = new w1();

    private w1() {
    }

    @Override // kotlinx.coroutines.p0
    @NotNull
    public CoroutineContext f() {
        return EmptyCoroutineContext.INSTANCE;
    }
}
