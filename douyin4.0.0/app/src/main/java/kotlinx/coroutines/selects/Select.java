package kotlinx.coroutines.selects;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbes;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.InlineMarker;
import kotlinx.coroutines.internal.Symbol;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a8\u0010\n\u001a\u0002H\u000b\"\u0004\b\u0000\u0010\u000b2\u001f\b\u0004\u0010\f\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u000b0\u000e\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\u0002\b\u0010H\u0086Hø\u0001\u0000¢\u0006\u0002\u0010\u0011\"\u001c\u0010\u0000\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005\"\u0016\u0010\u0006\u001a\u00020\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0007\u0010\u0003\"\u0016\u0010\b\u001a\u00020\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\t\u0010\u0003\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0012"}, m3940d2 = {"ALREADY_SELECTED", "", "ALREADY_SELECTED$annotations", "()V", "getALREADY_SELECTED", "()Ljava/lang/Object;", "RESUMED", "RESUMED$annotations", "UNDECIDED", "UNDECIDED$annotations", "select", "R", "builder", "Lkotlin/Function1;", "Lkotlinx/coroutines/selects/SelectBuilder;", "", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m3939k = 2, m3938mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.selects.g */
/* loaded from: classes2.dex */
public final class Select {
    @NotNull

    /* renamed from: a */
    private static final Object f36227a = new Symbol("ALREADY_SELECTED");

    /* renamed from: b */
    private static final Object f36228b = new Symbol("UNDECIDED");

    /* renamed from: c */
    private static final Object f36229c = new Symbol("RESUMED");

    /* renamed from: a */
    public static /* synthetic */ void m2074a() {
    }

    /* renamed from: e */
    private static /* synthetic */ void m2068e() {
    }

    /* renamed from: f */
    private static /* synthetic */ void m2067f() {
    }

    @Nullable
    /* renamed from: b */
    private static final Object m2071b(@NotNull Function1 function1, @NotNull Continuation continuation) {
        InlineMarker.mark(0);
        SelectBuilderImpl bVar = new SelectBuilderImpl(continuation);
        try {
            function1.invoke(bVar);
        } catch (Throwable th) {
            bVar.m2088b(th);
        }
        Object b = bVar.m2089b();
        if (b == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbes.probeCoroutineSuspended(continuation);
        }
        InlineMarker.mark(1);
        return b;
    }

    @Nullable
    /* renamed from: a */
    public static final <R> Object m2073a(@NotNull Function1<? super SelectBuilder<? super R>, Unit> function1, @NotNull Continuation<? super R> continuation) {
        SelectBuilderImpl bVar = new SelectBuilderImpl(continuation);
        try {
            function1.invoke(bVar);
        } catch (Throwable th) {
            bVar.m2088b(th);
        }
        Object b = bVar.m2089b();
        if (b == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbes.probeCoroutineSuspended(continuation);
        }
        return b;
    }

    @NotNull
    /* renamed from: b */
    public static final Object m2072b() {
        return f36227a;
    }
}
