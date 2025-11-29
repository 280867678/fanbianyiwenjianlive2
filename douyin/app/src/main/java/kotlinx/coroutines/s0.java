package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicLong;
import kotlin.internal.InlineOnly;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* compiled from: Debug.kt */
/* loaded from: classes2.dex */
public final class s0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final String f10235a = "kotlinx.coroutines.debug";
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final String f10236b = "kotlinx.coroutines.stacktrace.recovery";
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final String f10237c = "auto";
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final String f10238d = "on";
    @NotNull
    public static final String e = "off";
    private static final boolean f = n0.class.desiredAssertionStatus();
    private static final boolean g;
    private static final boolean h;
    @NotNull
    private static final AtomicLong i;

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002d, code lost:
        if (r0.equals(kotlinx.coroutines.s0.f10237c) != false) goto L_0x002f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0042, code lost:
        if (r0.equals(kotlinx.coroutines.s0.f10238d) != false) goto L_0x004d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
        if (r0.equals("") != false) goto L_0x004d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004d, code lost:
        r0 = true;
     */
    static {
        /*
            java.lang.Class<kotlinx.coroutines.n0> r0 = kotlinx.coroutines.n0.class
            boolean r0 = r0.desiredAssertionStatus()
            kotlinx.coroutines.s0.f = r0
            java.lang.String r0 = "kotlinx.coroutines.debug"
            java.lang.String r0 = kotlinx.coroutines.internal.c0.a(r0)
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
            boolean r0 = kotlinx.coroutines.s0.f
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
            kotlinx.coroutines.s0.g = r0
            boolean r0 = kotlinx.coroutines.s0.g
            if (r0 == 0) goto L_0x005d
            java.lang.String r0 = "kotlinx.coroutines.stacktrace.recovery"
            boolean r0 = kotlinx.coroutines.internal.c0.a(r0, r2)
            if (r0 == 0) goto L_0x005d
            r1 = 1
        L_0x005d:
            kotlinx.coroutines.s0.h = r1
            java.util.concurrent.atomic.AtomicLong r0 = new java.util.concurrent.atomic.AtomicLong
            r1 = 0
            r0.<init>(r1)
            kotlinx.coroutines.s0.i = r0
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
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.s0.<clinit>():void");
    }

    public static final boolean a() {
        return f;
    }

    @NotNull
    public static final AtomicLong b() {
        return i;
    }

    public static final boolean c() {
        return g;
    }

    public static final boolean d() {
        return h;
    }

    public static final void e() {
        i.set(0L);
    }

    @InlineOnly
    private static final void a(Function0<Boolean> function0) {
        if (a() && !function0.invoke().booleanValue()) {
            throw new AssertionError();
        }
    }
}
