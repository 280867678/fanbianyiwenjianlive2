package com.alexii.j2v8debugger;

import com.alexii.j2v8debugger.utils.LogUtils;
import com.eclipsesource.v8.V8;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/alexii/j2v8debugger/V8Debugger;", "", "()V", "MAX_DEPTH", "", "MAX_SCRIPT_CACHE_SIZE", "createDebuggableV8Runtime", "Ljava/util/concurrent/Future;", "Lcom/eclipsesource/v8/V8;", "v8Executor", "Ljava/util/concurrent/ExecutorService;", "globalAlias", "", "enableLogging", "", "j2v8-debugger_release"}, k = 1, mv = {1, 1, 16})
public final class V8Debugger {
    public static final V8Debugger INSTANCE = new V8Debugger();
    private static final int MAX_DEPTH = 32;
    private static final int MAX_SCRIPT_CACHE_SIZE = 10000000;

    private V8Debugger() {
    }

    public static /* synthetic */ Future createDebuggableV8Runtime$default(V8Debugger v8Debugger, ExecutorService executorService, String str, boolean z, int i, Object obj) {
        if ((i & 2) != null) {
            str = "global";
        }
        if ((i & 4) != 0) {
            z = true;
        }
        return v8Debugger.createDebuggableV8Runtime(executorService, str, z);
    }

    @NotNull
    public final Future<V8> createDebuggableV8Runtime(@NotNull ExecutorService executorService, @NotNull String str, boolean z) {
        Intrinsics.checkParameterIsNotNull(executorService, "v8Executor");
        Intrinsics.checkParameterIsNotNull(str, "globalAlias");
        LogUtils.setEnabled(z);
        executorService = executorService.submit(new V8Debugger$createDebuggableV8Runtime$1(str, executorService));
        Intrinsics.checkExpressionValueIsNotNull(executorService, "v8Executor.submit(Callab…       runtime\n        })");
        return executorService;
    }
}
