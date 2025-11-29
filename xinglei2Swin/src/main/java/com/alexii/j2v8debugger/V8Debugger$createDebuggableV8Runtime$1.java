package com.alexii.j2v8debugger;

import com.alexii.j2v8debugger.Protocol.Debugger;
import com.alexii.j2v8debugger.Protocol.Runtime;
import com.eclipsesource.v8.V8;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lcom/eclipsesource/v8/V8;", "kotlin.jvm.PlatformType", "call"}, k = 3, mv = {1, 1, 16})
final class V8Debugger$createDebuggableV8Runtime$1<V> implements Callable<V8> {
    final /* synthetic */ String $globalAlias;
    final /* synthetic */ ExecutorService $v8Executor;

    V8Debugger$createDebuggableV8Runtime$1(String str, ExecutorService executorService) {
        this.$globalAlias = str;
        this.$v8Executor = executorService;
    }

    public final V8 call() {
        V8 createV8Runtime = V8.createV8Runtime(this.$globalAlias);
        Intrinsics.checkExpressionValueIsNotNull(createV8Runtime, "runtime");
        V8Messenger v8Messenger = new V8Messenger(createV8Runtime);
        V8Messenger.sendMessage$default(v8Messenger, Runtime.INSTANCE.getEnable(), null, false, 6, null);
        V8Messenger.sendMessage$default(v8Messenger, Debugger.INSTANCE.getEnable(), new JSONObject().put("maxScriptsCacheSize", 10000000), false, 4, null);
        V8Messenger.sendMessage$default(v8Messenger, Debugger.INSTANCE.getSetAsyncCallStackDepth(), new JSONObject().put("maxDepth", 32), false, 4, null);
        V8Messenger.sendMessage$default(v8Messenger, Runtime.INSTANCE.getRunIfWaitingForDebugger(), null, false, 6, null);
        StethoHelper.INSTANCE.initializeWithV8Messenger(v8Messenger, this.$v8Executor);
        return createV8Runtime;
    }
}
