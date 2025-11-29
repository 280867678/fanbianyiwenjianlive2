package okhttp3.internal.platform.android;

import java.lang.reflect.Method;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0000\u0018\u0000 \r2\u00020\u0001:\u0001\rB#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u00012\u0006\u0010\b\u001a\u00020\tJ\u0010\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lokhttp3/internal/platform/android/CloseGuard;", "", "getMethod", "Ljava/lang/reflect/Method;", "openMethod", "warnIfOpenMethod", "(Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;)V", "createAndOpen", "closer", "", "warnIfOpen", "", "closeGuardInstance", "Companion", "okhttp"}, k = 1, mv = {1, 1, 15})
public final class CloseGuard {
    public static final Companion Companion = new Companion();
    private final Method getMethod;
    private final Method openMethod;
    private final Method warnIfOpenMethod;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lokhttp3/internal/platform/android/CloseGuard$Companion;", "", "()V", "get", "Lokhttp3/internal/platform/android/CloseGuard;", "okhttp"}, k = 1, mv = {1, 1, 15})
    public static final class Companion {
        private Companion() {
        }

        @org.jetbrains.annotations.NotNull
        public final okhttp3.internal.platform.android.CloseGuard get() {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r7 = this;
            r0 = 0;
            r1 = "dalvik.system.CloseGuard";	 Catch:{ Exception -> 0x0028 }
            r1 = java.lang.Class.forName(r1);	 Catch:{ Exception -> 0x0028 }
            r2 = "get";	 Catch:{ Exception -> 0x0028 }
            r3 = 0;	 Catch:{ Exception -> 0x0028 }
            r4 = new java.lang.Class[r3];	 Catch:{ Exception -> 0x0028 }
            r2 = r1.getMethod(r2, r4);	 Catch:{ Exception -> 0x0028 }
            r4 = "open";	 Catch:{ Exception -> 0x0028 }
            r5 = 1;	 Catch:{ Exception -> 0x0028 }
            r5 = new java.lang.Class[r5];	 Catch:{ Exception -> 0x0028 }
            r6 = java.lang.String.class;	 Catch:{ Exception -> 0x0028 }
            r5[r3] = r6;	 Catch:{ Exception -> 0x0028 }
            r4 = r1.getMethod(r4, r5);	 Catch:{ Exception -> 0x0028 }
            r5 = "warnIfOpen";	 Catch:{ Exception -> 0x0028 }
            r3 = new java.lang.Class[r3];	 Catch:{ Exception -> 0x0028 }
            r0 = r1.getMethod(r5, r3);	 Catch:{ Exception -> 0x0028 }
            r1 = r0;
            r0 = r2;
            goto L_0x002a;
        L_0x0028:
            r1 = r0;
            r4 = r1;
        L_0x002a:
            r2 = new okhttp3.internal.platform.android.CloseGuard;
            r2.<init>(r0, r4, r1);
            return r2;
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.platform.android.CloseGuard.Companion.get():okhttp3.internal.platform.android.CloseGuard");
        }
    }

    public CloseGuard(@Nullable Method method, @Nullable Method method2, @Nullable Method method3) {
        this.getMethod = method;
        this.openMethod = method2;
        this.warnIfOpenMethod = method3;
    }

    @org.jetbrains.annotations.Nullable
    public final java.lang.Object createAndOpen(@org.jetbrains.annotations.NotNull java.lang.String r6) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r5 = this;
        r0 = "closer";
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r6, r0);
        r0 = r5.getMethod;
        r1 = 0;
        if (r0 == 0) goto L_0x0021;
    L_0x000a:
        r2 = 0;
        r3 = new java.lang.Object[r2];	 Catch:{ Exception -> 0x0021 }
        r0 = r0.invoke(r1, r3);	 Catch:{ Exception -> 0x0021 }
        r3 = r5.openMethod;	 Catch:{ Exception -> 0x0021 }
        if (r3 != 0) goto L_0x0018;	 Catch:{ Exception -> 0x0021 }
    L_0x0015:
        kotlin.jvm.internal.Intrinsics.throwNpe();	 Catch:{ Exception -> 0x0021 }
    L_0x0018:
        r4 = 1;	 Catch:{ Exception -> 0x0021 }
        r4 = new java.lang.Object[r4];	 Catch:{ Exception -> 0x0021 }
        r4[r2] = r6;	 Catch:{ Exception -> 0x0021 }
        r3.invoke(r0, r4);	 Catch:{ Exception -> 0x0021 }
        return r0;
    L_0x0021:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.platform.android.CloseGuard.createAndOpen(java.lang.String):java.lang.Object");
    }

    public final boolean warnIfOpen(@org.jetbrains.annotations.Nullable java.lang.Object r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = 0;
        if (r4 == 0) goto L_0x0010;
    L_0x0003:
        r1 = r3.warnIfOpenMethod;	 Catch:{ Exception -> 0x0010 }
        if (r1 != 0) goto L_0x000a;	 Catch:{ Exception -> 0x0010 }
    L_0x0007:
        kotlin.jvm.internal.Intrinsics.throwNpe();	 Catch:{ Exception -> 0x0010 }
    L_0x000a:
        r2 = new java.lang.Object[r0];	 Catch:{ Exception -> 0x0010 }
        r1.invoke(r4, r2);	 Catch:{ Exception -> 0x0010 }
        r0 = 1;
    L_0x0010:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.platform.android.CloseGuard.warnIfOpen(java.lang.Object):boolean");
    }
}
