package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.internal.InlineOnly;
import kotlin.jvm.functions.Functions;
import org.jetbrains.annotations.NotNull;

/* compiled from: Debug.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000(\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0017\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u0015H\u0081\b\u001a\b\u0010\u0016\u001a\u00020\u0013H\u0000\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0014\u0010\b\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0003\"\u000e\u0010\n\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000\"\u0014\u0010\u000f\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0003\"\u000e\u0010\u0011\u001a\u00020\u000bX\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, m3940d2 = {"ASSERTIONS_ENABLED", "", "getASSERTIONS_ENABLED", "()Z", "COROUTINE_ID", "Ljava/util/concurrent/atomic/AtomicLong;", "getCOROUTINE_ID", "()Ljava/util/concurrent/atomic/AtomicLong;", "DEBUG", "getDEBUG", "DEBUG_PROPERTY_NAME", "", "DEBUG_PROPERTY_VALUE_AUTO", "DEBUG_PROPERTY_VALUE_OFF", "DEBUG_PROPERTY_VALUE_ON", "RECOVER_STACK_TRACES", "getRECOVER_STACK_TRACES", "STACKTRACE_RECOVERY_PROPERTY_NAME", "assert", "", "value", "Lkotlin/Function0;", "resetCoroutineId", "kotlinx-coroutines-core"}, m3939k = 2, m3938mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.as */
/* loaded from: classes2.dex */
public final class C7025as {
    @NotNull

    /* renamed from: a */
    public static final String f35420a = "kotlinx.coroutines.debug";
    @NotNull

    /* renamed from: b */
    public static final String f35421b = "kotlinx.coroutines.stacktrace.recovery";
    @NotNull

    /* renamed from: c */
    public static final String f35422c = "auto";
    @NotNull

    /* renamed from: d */
    public static final String f35423d = "on";
    @NotNull

    /* renamed from: e */
    public static final String f35424e = "off";

    /* renamed from: f */
    private static final boolean f35425f = CoroutineId.class.desiredAssertionStatus();

    /* renamed from: g */
    private static final boolean f35426g;

    /* renamed from: h */
    private static final boolean f35427h;
    @NotNull

    /* renamed from: i */
    private static final AtomicLong f35428i;

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002d, code lost:
        if (r0.equals(kotlinx.coroutines.C7025as.f35422c) != false) goto L_0x002f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0042, code lost:
        if (r0.equals(kotlinx.coroutines.C7025as.f35423d) != false) goto L_0x004d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
        if (r0.equals("") != false) goto L_0x004d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004d, code lost:
        r0 = true;
     */
    static {
        /*
            java.lang.Class<kotlinx.coroutines.an> r0 = kotlinx.coroutines.CoroutineId.class
            boolean r0 = r0.desiredAssertionStatus()
            kotlinx.coroutines.C7025as.f35425f = r0
            java.lang.String r0 = "kotlinx.coroutines.debug"
            java.lang.String r0 = kotlinx.coroutines.internal.C7400ad.m2433a(r0)
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L_0x0013
            goto L_0x002f
        L_0x0013:
            int r3 = r0.hashCode()
            if (r3 == 0) goto L_0x0045
            r4 = 3551(0xddf, float:4.976E-42)
            if (r3 == r4) goto L_0x003c
            r4 = 109935(0x1ad6f, float:1.54052E-40)
            if (r3 == r4) goto L_0x0032
            r4 = 3005871(0x2dddaf, float:4.212122E-39)
            if (r3 != r4) goto L_0x0069
            java.lang.String r3 = "auto"
            boolean r3 = r0.equals(r3)
            if (r3 == 0) goto L_0x0069
        L_0x002f:
            boolean r0 = kotlinx.coroutines.C7025as.f35425f
            goto L_0x004e
        L_0x0032:
            java.lang.String r3 = "off"
            boolean r3 = r0.equals(r3)
            if (r3 == 0) goto L_0x0069
            r0 = 0
            goto L_0x004e
        L_0x003c:
            java.lang.String r3 = "on"
            boolean r3 = r0.equals(r3)
            if (r3 == 0) goto L_0x0069
            goto L_0x004d
        L_0x0045:
            java.lang.String r3 = ""
            boolean r3 = r0.equals(r3)
            if (r3 == 0) goto L_0x0069
        L_0x004d:
            r0 = 1
        L_0x004e:
            kotlinx.coroutines.C7025as.f35426g = r0
            boolean r0 = kotlinx.coroutines.C7025as.f35426g
            if (r0 == 0) goto L_0x005d
            java.lang.String r0 = "kotlinx.coroutines.stacktrace.recovery"
            boolean r0 = kotlinx.coroutines.internal.C7400ad.m2428a(r0, r2)
            if (r0 == 0) goto L_0x005d
            r1 = 1
        L_0x005d:
            kotlinx.coroutines.C7025as.f35427h = r1
            java.util.concurrent.atomic.AtomicLong r0 = new java.util.concurrent.atomic.AtomicLong
            r1 = 0
            r0.<init>(r1)
            kotlinx.coroutines.C7025as.f35428i = r0
            return
        L_0x0069:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "System property 'kotlinx.coroutines.debug' has unrecognized value '"
            r1.append(r2)
            r1.append(r0)
            r0 = 39
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.C7025as.<clinit>():void");
    }

    /* renamed from: a */
    public static final boolean m3837a() {
        return f35425f;
    }

    /* renamed from: b */
    public static final boolean m3835b() {
        return f35426g;
    }

    /* renamed from: c */
    public static final boolean m3834c() {
        return f35427h;
    }

    @NotNull
    /* renamed from: d */
    public static final AtomicLong m3833d() {
        return f35428i;
    }

    /* renamed from: e */
    public static final void m3832e() {
        f35428i.set(0L);
    }

    @InlineOnly
    /* renamed from: a */
    private static final void m3836a(Functions<Boolean> function0) {
        if (m3837a() && !function0.invoke().booleanValue()) {
            throw new AssertionError();
        }
    }
}
