package kotlin.internal;

import java.lang.reflect.Method;
import kotlin.jvm.JvmPlatformAnnotations;
import kotlin.random.FallbackThreadLocalRandom;
import kotlin.random.Random;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: PlatformImplementations.kt */
/* loaded from: classes.dex */
public class PlatformImplementations {

    /* compiled from: PlatformImplementations.kt */
    /* loaded from: classes.dex */
    private static final class ReflectThrowable {
        @JvmPlatformAnnotations
        @Nullable

        /* renamed from: a */
        public static final Method f40464a;
        @JvmPlatformAnnotations
        @Nullable

        /* renamed from: b */
        public static final Method f40465b;
        @NotNull

        /* renamed from: c */
        public static final ReflectThrowable f40466c = new ReflectThrowable();

        /* JADX WARN: Removed duplicated region for block: B:12:0x0046 A[LOOP:0: B:3:0x0015->B:12:0x0046, LOOP_END] */
        /* JADX WARN: Removed duplicated region for block: B:22:0x004a A[EDGE_INSN: B:22:0x004a->B:14:0x004a ?: BREAK  , SYNTHETIC] */
        static {
            /*
                kotlin.internal.PlatformImplementations$ReflectThrowable r0 = new kotlin.internal.PlatformImplementations$ReflectThrowable
                r0.<init>()
                kotlin.internal.PlatformImplementations.ReflectThrowable.f40466c = r0
                java.lang.Class<java.lang.Throwable> r0 = java.lang.Throwable.class
                java.lang.reflect.Method[] r1 = r0.getMethods()
                java.lang.String r2 = "throwableMethods"
                kotlin.jvm.internal.Intrinsics.m3926b(r1, r2)
                int r2 = r1.length
                r3 = 0
                r4 = 0
            L15:
                java.lang.String r5 = "it"
                r6 = 0
                if (r4 >= r2) goto L49
                r7 = r1[r4]
                kotlin.jvm.internal.Intrinsics.m3926b(r7, r5)
                java.lang.String r8 = r7.getName()
                java.lang.String r9 = "addSuppressed"
                boolean r8 = kotlin.jvm.internal.Intrinsics.m3933a(r8, r9)
                if (r8 == 0) goto L42
                java.lang.Class[] r8 = r7.getParameterTypes()
                java.lang.String r9 = "it.parameterTypes"
                kotlin.jvm.internal.Intrinsics.m3926b(r8, r9)
                java.lang.Object r8 = kotlin.collections._Arrays.m4221c(r8)
                java.lang.Class r8 = (java.lang.Class) r8
                boolean r8 = kotlin.jvm.internal.Intrinsics.m3933a(r8, r0)
                if (r8 == 0) goto L42
                r8 = 1
                goto L43
            L42:
                r8 = 0
            L43:
                if (r8 == 0) goto L46
                goto L4a
            L46:
                int r4 = r4 + 1
                goto L15
            L49:
                r7 = r6
            L4a:
                kotlin.internal.PlatformImplementations.ReflectThrowable.f40464a = r7
                int r0 = r1.length
            L4d:
                if (r3 >= r0) goto L64
                r2 = r1[r3]
                kotlin.jvm.internal.Intrinsics.m3926b(r2, r5)
                java.lang.String r4 = r2.getName()
                java.lang.String r7 = "getSuppressed"
                boolean r4 = kotlin.jvm.internal.Intrinsics.m3933a(r4, r7)
                if (r4 == 0) goto L61
                goto L65
            L61:
                int r3 = r3 + 1
                goto L4d
            L64:
                r2 = r6
            L65:
                kotlin.internal.PlatformImplementations.ReflectThrowable.f40465b = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.internal.PlatformImplementations.ReflectThrowable.<clinit>():void");
        }
    }

    @NotNull
    /* renamed from: a */
    public Random m3994a() {
        return new FallbackThreadLocalRandom();
    }
}
