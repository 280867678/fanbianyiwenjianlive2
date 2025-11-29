package com.alexii.j2v8debugger.utils;

import com.alexii.j2v8debugger.Debugger;
import com.facebook.stetho.inspector.protocol.ChromeDevtoolsDomain;
import com.facebook.stetho.inspector.protocol.ChromeDevtoolsMethod;
import com.seven.movie.hotfix.pack.axmleditor.utils.NodeValue;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\n\u001a\u00020\u000bJ\u0014\u0010\f\u001a\u00020\u00042\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\u000eH\u0002J\u001e\u0010\u000f\u001a\u00020\u00042\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000bH\u0002J\u0006\u0010\u0011\u001a\u00020\u0012R$\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/alexii/j2v8debugger/utils/LogUtils;", "", "()V", NodeValue.Application.enabled, "", "enabled$annotations", "getEnabled", "()Z", "setEnabled", "(Z)V", "getChromeDevToolsMethodName", "", "isChromeDevToolsClass", "clazz", "Ljava/lang/Class;", "isChromeDevToolsMethod", "methodName", "logChromeDevToolsCalled", "", "j2v8-debugger_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes.dex */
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

    @NotNull
    public final String getChromeDevToolsMethodName() {
        String str;
        StackTraceElement it2;
        StackTraceElement[] stackTraceElements = new Throwable().getStackTrace();
        Intrinsics.checkExpressionValueIsNotNull(stackTraceElements, "stackTraceElements");
        int length = stackTraceElements.length;
        int i = 0;
        while (true) {
            str = null;
            if (i >= length) {
                it2 = null;
                break;
            }
            it2 = stackTraceElements[i];
            Intrinsics.checkExpressionValueIsNotNull(it2, "it");
            Class<?> clazz = Class.forName(it2.getClassName());
            LogUtils logUtils = INSTANCE;
            Intrinsics.checkExpressionValueIsNotNull(clazz, "clazz");
            if (logUtils.isChromeDevToolsClass(clazz) && INSTANCE.isChromeDevToolsMethod(clazz, it2.getMethodName())) {
                break;
            }
            i++;
        }
        if (it2 != null) {
            str = it2.getMethodName();
        }
        return str != null ? str : "";
    }

    private final boolean isChromeDevToolsClass(Class<?> cls) {
        return ChromeDevtoolsDomain.class.isAssignableFrom(cls);
    }

    private final boolean isChromeDevToolsMethod(Class<?> cls, String str) {
        Method method;
        Method[] methods = cls.getMethods();
        Intrinsics.checkExpressionValueIsNotNull(methods, "clazz.methods");
        int length = methods.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                method = null;
                break;
            }
            method = methods[i];
            Intrinsics.checkExpressionValueIsNotNull(method, "method");
            if (Intrinsics.areEqual(method.getName(), str)) {
                break;
            }
            i++;
        }
        if (method != null) {
            return method.isAnnotationPresent(ChromeDevtoolsMethod.class);
        }
        return false;
    }

    public final void logChromeDevToolsCalled() {
        if (enabled) {
            try {
                Logger logger = LoggerKt.getLogger();
                logger.i(Debugger.TAG, "Calling " + getChromeDevToolsMethodName());
            } catch (Exception e) {
                LoggerKt.getLogger().e(Debugger.TAG, "Unable to log called method", e);
            }
        }
    }
}
