package kotlinx.coroutines;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: CompletableDeferred.kt */
/* loaded from: classes2.dex */
public final class z {
    @NotNull
    public static final <T> x<T> a(@Nullable d2 d2Var) {
        return new y(d2Var);
    }

    public static /* synthetic */ x a(d2 d2Var, int i, Object obj) {
        if ((i & 1) != 0) {
            d2Var = null;
        }
        return a(d2Var);
    }

    @NotNull
    public static final <T> x<T> a(T t) {
        y yVar = new y(null);
        yVar.b((y) t);
        return yVar;
    }
}
