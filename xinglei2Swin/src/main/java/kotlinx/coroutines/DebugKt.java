package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.internal.InlineOnly;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0017\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u0015H\b\u001a\b\u0010\u0016\u001a\u00020\u0013H\u0000\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u0014\u0010\u0004\u001a\u00020\u0005X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0014\u0010\b\u001a\u00020\u0001X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0003\"\u000e\u0010\n\u001a\u00020\u000bXT¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\u000bXT¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\u000bXT¢\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\u000bXT¢\u0006\u0002\n\u0000\"\u0014\u0010\u000f\u001a\u00020\u0001X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0003\"\u000e\u0010\u0011\u001a\u00020\u000bXT¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"ASSERTIONS_ENABLED", "", "getASSERTIONS_ENABLED", "()Z", "COROUTINE_ID", "Ljava/util/concurrent/atomic/AtomicLong;", "getCOROUTINE_ID", "()Ljava/util/concurrent/atomic/AtomicLong;", "DEBUG", "getDEBUG", "DEBUG_PROPERTY_NAME", "", "DEBUG_PROPERTY_VALUE_AUTO", "DEBUG_PROPERTY_VALUE_OFF", "DEBUG_PROPERTY_VALUE_ON", "RECOVER_STACK_TRACES", "getRECOVER_STACK_TRACES", "STACKTRACE_RECOVERY_PROPERTY_NAME", "assert", "", "value", "Lkotlin/Function0;", "resetCoroutineId", "kotlinx-coroutines-core"}, k = 2, mv = {1, 1, 16})
public final class DebugKt {
    private static final boolean ASSERTIONS_ENABLED = CoroutineId.class.desiredAssertionStatus();
    @NotNull
    private static final AtomicLong COROUTINE_ID = new AtomicLong(0);
    private static final boolean DEBUG;
    @NotNull
    public static final String DEBUG_PROPERTY_NAME = "kotlinx.coroutines.debug";
    @NotNull
    public static final String DEBUG_PROPERTY_VALUE_AUTO = "auto";
    @NotNull
    public static final String DEBUG_PROPERTY_VALUE_OFF = "off";
    @NotNull
    public static final String DEBUG_PROPERTY_VALUE_ON = "on";
    private static final boolean RECOVER_STACK_TRACES;
    @NotNull
    public static final String STACKTRACE_RECOVERY_PROPERTY_NAME = "kotlinx.coroutines.stacktrace.recovery";

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static {
        /*
        r0 = kotlinx.coroutines.CoroutineId.class;
        r0 = r0.desiredAssertionStatus();
        ASSERTIONS_ENABLED = r0;
        r0 = "kotlinx.coroutines.debug";
        r0 = kotlinx.coroutines.internal.SystemPropsKt.systemProp(r0);
        r1 = 0;
        r2 = 1;
        if (r0 != 0) goto L_0x0013;
    L_0x0012:
        goto L_0x002f;
    L_0x0013:
        r3 = r0.hashCode();
        if (r3 == 0) goto L_0x0045;
    L_0x0019:
        r4 = 3551; // 0xddf float:4.976E-42 double:1.7544E-320;
        if (r3 == r4) goto L_0x003c;
    L_0x001d:
        r4 = 109935; // 0x1ad6f float:1.54052E-40 double:5.4315E-319;
        if (r3 == r4) goto L_0x0032;
    L_0x0022:
        r4 = 3005871; // 0x2dddaf float:4.212122E-39 double:1.4850976E-317;
        if (r3 != r4) goto L_0x0069;
    L_0x0027:
        r3 = "auto";
        r3 = r0.equals(r3);
        if (r3 == 0) goto L_0x0069;
    L_0x002f:
        r0 = ASSERTIONS_ENABLED;
        goto L_0x004e;
    L_0x0032:
        r3 = "off";
        r3 = r0.equals(r3);
        if (r3 == 0) goto L_0x0069;
    L_0x003a:
        r0 = 0;
        goto L_0x004e;
    L_0x003c:
        r3 = "on";
        r3 = r0.equals(r3);
        if (r3 == 0) goto L_0x0069;
    L_0x0044:
        goto L_0x004d;
    L_0x0045:
        r3 = "";
        r3 = r0.equals(r3);
        if (r3 == 0) goto L_0x0069;
    L_0x004d:
        r0 = 1;
    L_0x004e:
        DEBUG = r0;
        r0 = DEBUG;
        if (r0 == 0) goto L_0x005d;
    L_0x0054:
        r0 = "kotlinx.coroutines.stacktrace.recovery";
        r0 = kotlinx.coroutines.internal.SystemPropsKt.systemProp(r0, r2);
        if (r0 == 0) goto L_0x005d;
    L_0x005c:
        r1 = 1;
    L_0x005d:
        RECOVER_STACK_TRACES = r1;
        r0 = new java.util.concurrent.atomic.AtomicLong;
        r1 = 0;
        r0.<init>(r1);
        COROUTINE_ID = r0;
        return;
    L_0x0069:
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "System property 'kotlinx.coroutines.debug' has unrecognized value '";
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
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.DebugKt.<clinit>():void");
    }

    public static final boolean getASSERTIONS_ENABLED() {
        return ASSERTIONS_ENABLED;
    }

    public static final boolean getDEBUG() {
        return DEBUG;
    }

    public static final boolean getRECOVER_STACK_TRACES() {
        return RECOVER_STACK_TRACES;
    }

    @NotNull
    public static final AtomicLong getCOROUTINE_ID() {
        return COROUTINE_ID;
    }

    public static final void resetCoroutineId() {
        COROUTINE_ID.set(0);
    }

    @InlineOnly
    private static final void assert(Function0<Boolean> function0) {
        if (!getASSERTIONS_ENABLED()) {
            return;
        }
        if (((Boolean) function0.invoke()).booleanValue() == null) {
            throw new AssertionError();
        }
    }
}
