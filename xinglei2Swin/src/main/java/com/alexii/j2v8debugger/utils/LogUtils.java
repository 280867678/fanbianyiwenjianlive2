package com.alexii.j2v8debugger.utils;

import com.alexii.j2v8debugger.Debugger;
import com.alipay.sdk.packet.e;
import com.facebook.stetho.inspector.protocol.ChromeDevtoolsDomain;
import com.facebook.stetho.inspector.protocol.ChromeDevtoolsMethod;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\n\u001a\u00020\u000bJ\u0014\u0010\f\u001a\u00020\u00042\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\u000eH\u0002J\u001e\u0010\u000f\u001a\u00020\u00042\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000bH\u0002J\u0006\u0010\u0011\u001a\u00020\u0012R$\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/alexii/j2v8debugger/utils/LogUtils;", "", "()V", "enabled", "", "enabled$annotations", "getEnabled", "()Z", "setEnabled", "(Z)V", "getChromeDevToolsMethodName", "", "isChromeDevToolsClass", "clazz", "Ljava/lang/Class;", "isChromeDevToolsMethod", "methodName", "logChromeDevToolsCalled", "", "j2v8-debugger_release"}, k = 1, mv = {1, 1, 16})
public final class LogUtils {
    public static final LogUtils INSTANCE = new LogUtils();
    private static boolean enabled;

    @JvmStatic
    public static /* synthetic */ void enabled$annotations() {
    }

    private LogUtils() {
    }

    public static final boolean getEnabled() {
        return enabled;
    }

    public static final void setEnabled(boolean z) {
        enabled = z;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @org.jetbrains.annotations.NotNull
    public final java.lang.String getChromeDevToolsMethodName() {
        /*
        r9 = this;
        r0 = new java.lang.Throwable;
        r0.<init>();
        r0 = r0.getStackTrace();
        r1 = "stackTraceElements";
        kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r0, r1);
        r1 = r0.length;
        r2 = 0;
        r3 = 0;
    L_0x0011:
        r4 = 0;
        if (r3 >= r1) goto L_0x0045;
    L_0x0014:
        r5 = r0[r3];
        r6 = "it";
        kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r5, r6);
        r6 = r5.getClassName();
        r6 = java.lang.Class.forName(r6);
        r7 = INSTANCE;
        r8 = "clazz";
        kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r6, r8);
        r7 = r7.isChromeDevToolsClass(r6);
        if (r7 == 0) goto L_0x003e;
    L_0x0030:
        r7 = INSTANCE;
        r8 = r5.getMethodName();
        r6 = r7.isChromeDevToolsMethod(r6, r8);
        if (r6 == 0) goto L_0x003e;
    L_0x003c:
        r6 = 1;
        goto L_0x003f;
    L_0x003e:
        r6 = 0;
    L_0x003f:
        if (r6 == 0) goto L_0x0042;
    L_0x0041:
        goto L_0x0046;
    L_0x0042:
        r3 = r3 + 1;
        goto L_0x0011;
    L_0x0045:
        r5 = r4;
    L_0x0046:
        if (r5 == 0) goto L_0x004c;
    L_0x0048:
        r4 = r5.getMethodName();
    L_0x004c:
        if (r4 == 0) goto L_0x004f;
    L_0x004e:
        goto L_0x0051;
    L_0x004f:
        r4 = "";
    L_0x0051:
        return r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alexii.j2v8debugger.utils.LogUtils.getChromeDevToolsMethodName():java.lang.String");
    }

    private final boolean isChromeDevToolsClass(Class<?> cls) {
        return ChromeDevtoolsDomain.class.isAssignableFrom(cls);
    }

    private final boolean isChromeDevToolsMethod(Class<?> cls, String str) {
        cls = cls.getMethods();
        Intrinsics.checkExpressionValueIsNotNull(cls, "clazz.methods");
        for (Method method : cls) {
            Intrinsics.checkExpressionValueIsNotNull(method, e.q);
            if (Intrinsics.areEqual(method.getName(), str)) {
                break;
            }
        }
        Method method2 = null;
        if (method2 != null) {
            return method2.isAnnotationPresent(ChromeDevtoolsMethod.class);
        }
        return false;
    }

    public final void logChromeDevToolsCalled() {
        String str = Debugger.TAG;
        if (enabled) {
            try {
                Logger logger = LoggerKt.getLogger();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Calling ");
                stringBuilder.append(getChromeDevToolsMethodName());
                logger.i(str, stringBuilder.toString());
            } catch (Throwable e) {
                LoggerKt.getLogger().e(str, "Unable to log called method", e);
            }
        }
    }
}
