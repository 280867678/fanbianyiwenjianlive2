package kotlinx.coroutines;

import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.f0;
import kotlinx.coroutines.scheduling.b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: CoroutineContext.kt */
/* loaded from: classes2.dex */
public final class j0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final String f10212a = "kotlinx.coroutines.scheduler";

    /* renamed from: b  reason: collision with root package name */
    private static final boolean f10213b;

    /* renamed from: c  reason: collision with root package name */
    private static final String f10214c = " @";

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0028, code lost:
        if (r0.equals(kotlinx.coroutines.s0.f10238d) != false) goto L_0x0033;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0031, code lost:
        if (r0.equals("") != false) goto L_0x0033;
     */
    static {
        /*
            java.lang.String r0 = "kotlinx.coroutines.scheduler"
            java.lang.String r0 = kotlinx.coroutines.internal.c0.a(r0)
            if (r0 != 0) goto L_0x0009
            goto L_0x0033
        L_0x0009:
            int r1 = r0.hashCode()
            if (r1 == 0) goto L_0x002b
            r2 = 3551(0xddf, float:4.976E-42)
            if (r1 == r2) goto L_0x0022
            r2 = 109935(0x1ad6f, float:1.54052E-40)
            if (r1 != r2) goto L_0x0037
            java.lang.String r1 = "off"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L_0x0037
            r0 = 0
            goto L_0x0034
        L_0x0022:
            java.lang.String r1 = "on"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L_0x0037
            goto L_0x0033
        L_0x002b:
            java.lang.String r1 = ""
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L_0x0037
        L_0x0033:
            r0 = 1
        L_0x0034:
            kotlinx.coroutines.j0.f10213b = r0
            return
        L_0x0037:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "System property 'kotlinx.coroutines.scheduler' has unrecognized value '"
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
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.j0.<clinit>():void");
    }

    @NotNull
    public static final k0 a() {
        return f10213b ? b.u0 : w.r0;
    }

    public static final boolean b() {
        return f10213b;
    }

    @ExperimentalCoroutinesApi
    @NotNull
    public static final CoroutineContext a(@NotNull p0 newCoroutineContext, @NotNull CoroutineContext context) {
        Intrinsics.checkParameterIsNotNull(newCoroutineContext, "$this$newCoroutineContext");
        Intrinsics.checkParameterIsNotNull(context, "context");
        CoroutineContext plus = newCoroutineContext.f().plus(context);
        CoroutineContext plus2 = s0.c() ? plus.plus(new n0(s0.b().incrementAndGet())) : plus;
        return (plus == f1.e() || plus.get(ContinuationInterceptor.Key) != null) ? plus2 : plus2.plus(f1.e());
    }

    public static final <T> T a(@NotNull CoroutineContext context, @Nullable Object obj, @NotNull Function0<? extends T> block) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(block, "block");
        Object b2 = f0.b(context, obj);
        try {
            return (T) block.invoke();
        } finally {
            InlineMarker.finallyStart(1);
            f0.a(context, b2);
            InlineMarker.finallyEnd(1);
        }
    }

    @Nullable
    public static final String a(@NotNull CoroutineContext coroutineName) {
        n0 n0Var;
        String str;
        Intrinsics.checkParameterIsNotNull(coroutineName, "$this$coroutineName");
        if (!s0.c() || (n0Var = (n0) coroutineName.get(n0.p0)) == null) {
            return null;
        }
        o0 o0Var = (o0) coroutineName.get(o0.p0);
        if (o0Var == null || (str = o0Var.c0()) == null) {
            str = "coroutine";
        }
        return str + '#' + n0Var.c0();
    }
}
