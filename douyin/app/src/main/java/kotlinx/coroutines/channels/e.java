package kotlinx.coroutines.channels;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.ObsoleteCoroutinesApi;
import kotlinx.coroutines.a;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.k2;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Actor.kt */
/* loaded from: classes2.dex */
public final class e {
    public static /* synthetic */ g0 a(p0 p0Var, CoroutineContext coroutineContext, int i, CoroutineStart coroutineStart, Function1 function1, Function2 function2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        int i3 = (i2 & 2) != 0 ? 0 : i;
        if ((i2 & 4) != 0) {
            coroutineStart = CoroutineStart.DEFAULT;
        }
        if ((i2 & 8) != 0) {
            function1 = null;
        }
        return a(p0Var, coroutineContext, i3, coroutineStart, function1, function2);
    }

    @ObsoleteCoroutinesApi
    @NotNull
    public static final <E> g0<E> a(@NotNull p0 actor, @NotNull CoroutineContext context, int i, @NotNull CoroutineStart start, @Nullable Function1<? super Throwable, Unit> function1, @NotNull Function2<? super f<E>, ? super Continuation<? super Unit>, ? extends Object> block) {
        d dVar;
        Intrinsics.checkParameterIsNotNull(actor, "$this$actor");
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(start, "start");
        Intrinsics.checkParameterIsNotNull(block, "block");
        CoroutineContext a2 = j0.a(actor, context);
        m a3 = p.a(i);
        if (start.isLazy()) {
            dVar = new v(a2, a3, block);
        } else {
            dVar = new d(a2, a3, true);
        }
        if (function1 != null) {
            ((k2) dVar).b(function1);
        }
        ((a) dVar).a(start, (CoroutineStart) dVar, (Function2<? super CoroutineStart, ? super Continuation<? super T>, ? extends Object>) block);
        return dVar;
    }
}
