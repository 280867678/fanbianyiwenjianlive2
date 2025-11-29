package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.InlineMarker;
import kotlinx.coroutines.internal.ThreadContextKt;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\b\u0010\u000b\u001a\u00020\fH\u0000\u001a4\u0010\r\u001a\u0002H\u000e\"\u0004\b\u0000\u0010\u000e2\u0006\u0010\u000f\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u0013H\b¢\u0006\u0002\u0010\u0014\u001a\u0014\u0010\u0015\u001a\u00020\b*\u00020\u00162\u0006\u0010\u000f\u001a\u00020\bH\u0007\"\u000e\u0010\u0000\u001a\u00020\u0001XT¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001XT¢\u0006\u0002\n\u0000\"\u0014\u0010\u0003\u001a\u00020\u0004X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u0001*\u00020\b8@X\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u0017"}, d2 = {"COROUTINES_SCHEDULER_PROPERTY_NAME", "", "DEBUG_THREAD_NAME_SEPARATOR", "useCoroutinesScheduler", "", "getUseCoroutinesScheduler", "()Z", "coroutineName", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineName", "(Lkotlin/coroutines/CoroutineContext;)Ljava/lang/String;", "createDefaultDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "withCoroutineContext", "T", "context", "countOrElement", "", "block", "Lkotlin/Function0;", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "newCoroutineContext", "Lkotlinx/coroutines/CoroutineScope;", "kotlinx-coroutines-core"}, k = 2, mv = {1, 1, 16})
public final class CoroutineContextKt {
    @NotNull
    public static final String COROUTINES_SCHEDULER_PROPERTY_NAME = "kotlinx.coroutines.scheduler";
    private static final String DEBUG_THREAD_NAME_SEPARATOR = " @";
    private static final boolean useCoroutinesScheduler;

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static {
        /*
        r0 = "kotlinx.coroutines.scheduler";
        r0 = kotlinx.coroutines.internal.SystemPropsKt.systemProp(r0);
        if (r0 != 0) goto L_0x0009;
    L_0x0008:
        goto L_0x0033;
    L_0x0009:
        r1 = r0.hashCode();
        if (r1 == 0) goto L_0x002b;
    L_0x000f:
        r2 = 3551; // 0xddf float:4.976E-42 double:1.7544E-320;
        if (r1 == r2) goto L_0x0022;
    L_0x0013:
        r2 = 109935; // 0x1ad6f float:1.54052E-40 double:5.4315E-319;
        if (r1 != r2) goto L_0x0037;
    L_0x0018:
        r1 = "off";
        r1 = r0.equals(r1);
        if (r1 == 0) goto L_0x0037;
    L_0x0020:
        r0 = 0;
        goto L_0x0034;
    L_0x0022:
        r1 = "on";
        r1 = r0.equals(r1);
        if (r1 == 0) goto L_0x0037;
    L_0x002a:
        goto L_0x0033;
    L_0x002b:
        r1 = "";
        r1 = r0.equals(r1);
        if (r1 == 0) goto L_0x0037;
    L_0x0033:
        r0 = 1;
    L_0x0034:
        useCoroutinesScheduler = r0;
        return;
    L_0x0037:
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "System property 'kotlinx.coroutines.scheduler' has unrecognized value '";
        r1.append(r2);
        r1.append(r0);
        r0 = 39;
        r1.append(r0);
        r0 = r1.toString();
        r1 = new java.lang.IllegalStateException;
        r0 = r0.toString();
        r1.<init>(r0);
        throw r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.CoroutineContextKt.<clinit>():void");
    }

    public static final boolean getUseCoroutinesScheduler() {
        return useCoroutinesScheduler;
    }

    @NotNull
    public static final CoroutineDispatcher createDefaultDispatcher() {
        return useCoroutinesScheduler ? DefaultScheduler.INSTANCE : CommonPool.INSTANCE;
    }

    @NotNull
    @ExperimentalCoroutinesApi
    public static final CoroutineContext newCoroutineContext(@NotNull CoroutineScope coroutineScope, @NotNull CoroutineContext coroutineContext) {
        coroutineScope = coroutineScope.getCoroutineContext().plus(coroutineContext);
        coroutineContext = DebugKt.getDEBUG() != null ? coroutineScope.plus(new CoroutineId(DebugKt.getCOROUTINE_ID().incrementAndGet())) : coroutineScope;
        return (coroutineScope == Dispatchers.getDefault() || coroutineScope.get(ContinuationInterceptor.Key) != null) ? coroutineContext : coroutineContext.plus(Dispatchers.getDefault());
    }

    public static final <T> T withCoroutineContext(@NotNull CoroutineContext coroutineContext, @Nullable Object obj, @NotNull Function0<? extends T> function0) {
        obj = ThreadContextKt.updateThreadContext(coroutineContext, obj);
        try {
            function0 = function0.invoke();
            return function0;
        } finally {
            InlineMarker.finallyStart(1);
            ThreadContextKt.restoreThreadContext(coroutineContext, obj);
            InlineMarker.finallyEnd(1);
        }
    }

    @Nullable
    public static final String getCoroutineName(@NotNull CoroutineContext coroutineContext) {
        if (!DebugKt.getDEBUG()) {
            return null;
        }
        CoroutineId coroutineId = (CoroutineId) coroutineContext.get(CoroutineId.Key);
        if (coroutineId == null) {
            return null;
        }
        StringBuilder stringBuilder;
        CoroutineName coroutineName = (CoroutineName) coroutineContext.get(CoroutineName.Key);
        if (coroutineName != null) {
            coroutineContext = coroutineName.getName();
            if (coroutineContext != null) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(coroutineContext);
                stringBuilder.append('#');
                stringBuilder.append(coroutineId.getId());
                return stringBuilder.toString();
            }
        }
        coroutineContext = "coroutine";
        stringBuilder = new StringBuilder();
        stringBuilder.append(coroutineContext);
        stringBuilder.append('#');
        stringBuilder.append(coroutineId.getId());
        return stringBuilder.toString();
    }
}
