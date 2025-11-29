package com.alexii.j2v8debugger;

import com.alexii.j2v8debugger.utils.LogUtils;
import com.alexii.j2v8debugger.utils.Logger;
import com.alexii.j2v8debugger.utils.LoggerKt;
import com.coremedia.iso.boxes.FreeSpaceBox;
import com.facebook.stetho.inspector.jsonrpc.JsonRpcPeer;
import com.facebook.stetho.inspector.jsonrpc.JsonRpcResult;
import com.facebook.stetho.inspector.protocol.ChromeDevtoolsMethod;
import com.facebook.stetho.json.ObjectMapper;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 22\u00020\u0001:\u00012B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001a\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0017J\u001a\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0017J\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0016\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0007J\u001a\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0018H\u0007J\u0016\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\b\u0010\u001e\u001a\u00020\u0015H\u0002J\r\u0010\u001f\u001a\u00020\u0015H\u0000¢\u0006\u0002\b J\u001a\u0010!\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0007J\u0018\u0010\"\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0018H\u0007J\u001a\u0010#\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0007J#\u0010$\u001a\u0004\u0018\u0001H%\"\u0004\b\u0000\u0010%2\f\u0010&\u001a\b\u0012\u0004\u0012\u0002H%0'H\u0002¢\u0006\u0002\u0010(J#\u0010)\u001a\u0004\u0018\u0001H%\"\u0004\b\u0000\u0010%2\f\u0010&\u001a\b\u0012\u0004\u0012\u0002H%0'H\u0002¢\u0006\u0002\u0010(J\u001a\u0010*\u001a\u0004\u0018\u00010+2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0018H\u0007J\u0018\u0010,\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0018H\u0007J\u001a\u0010-\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0007J\u001a\u0010.\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0007J\u001a\u0010/\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0007J\u001a\u00100\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0007J\b\u00101\u001a\u00020\u0015H\u0002R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u00020\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u000e¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/alexii/j2v8debugger/Debugger;", "Lcom/facebook/stetho/inspector/protocol/module/Debugger;", "scriptSourceProvider", "Lcom/alexii/j2v8debugger/ScriptSourceProvider;", "(Lcom/alexii/j2v8debugger/ScriptSourceProvider;)V", "breakpointsAdded", "", "", "connectedPeer", "Lcom/facebook/stetho/inspector/jsonrpc/JsonRpcPeer;", "dtoMapper", "Lcom/facebook/stetho/json/ObjectMapper;", "getDtoMapper", "()Lcom/facebook/stetho/json/ObjectMapper;", "setDtoMapper", "(Lcom/facebook/stetho/json/ObjectMapper;)V", "v8Executor", "Ljava/util/concurrent/ExecutorService;", "v8Messenger", "Lcom/alexii/j2v8debugger/V8Messenger;", "disable", "", "peer", "params", "Lorg/json/JSONObject;", "enable", "evaluateOnCallFrame", "Lcom/facebook/stetho/inspector/jsonrpc/JsonRpcResult;", "getScriptSource", "initialize", "onDisconnect", "onScriptsChanged", "onScriptsChanged$j2v8_debugger_release", "pause", "removeBreakpoint", "resume", "runStethoAndV8Safely", "T", "action", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "runStethoSafely", "setBreakpointByUrl", "Lcom/alexii/j2v8debugger/SetBreakpointByUrlResponse;", "setBreakpointsActive", "setSkipAllPauses", "stepInto", "stepOut", "stepOver", "validateV8Initialized", "Companion", "j2v8-debugger_release"}, k = 1, mv = {1, 1, 16})
public final class Debugger extends com.facebook.stetho.inspector.protocol.module.Debugger {
    public static final Companion Companion = new Companion();
    @NotNull
    public static final String TAG = "Debugger";
    private final List<String> breakpointsAdded = new ArrayList();
    private JsonRpcPeer connectedPeer;
    @NotNull
    private ObjectMapper dtoMapper = new ObjectMapper();
    private final ScriptSourceProvider scriptSourceProvider;
    private ExecutorService v8Executor;
    private V8Messenger v8Messenger;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/alexii/j2v8debugger/Debugger$Companion;", "", "()V", "TAG", "", "j2v8-debugger_release"}, k = 1, mv = {1, 1, 16})
    public static final class Companion {
        private Companion() {
        }
    }

    public Debugger(@NotNull ScriptSourceProvider scriptSourceProvider) {
        Intrinsics.checkParameterIsNotNull(scriptSourceProvider, "scriptSourceProvider");
        this.scriptSourceProvider = scriptSourceProvider;
    }

    @NotNull
    public final ObjectMapper getDtoMapper() {
        return this.dtoMapper;
    }

    public final void setDtoMapper(@NotNull ObjectMapper objectMapper) {
        Intrinsics.checkParameterIsNotNull(objectMapper, "<set-?>");
        this.dtoMapper = objectMapper;
    }

    public final void initialize(@NotNull ExecutorService executorService, @NotNull V8Messenger v8Messenger) {
        Intrinsics.checkParameterIsNotNull(executorService, "v8Executor");
        Intrinsics.checkParameterIsNotNull(v8Messenger, "v8Messenger");
        this.v8Executor = executorService;
        this.v8Messenger = v8Messenger;
    }

    private final void validateV8Initialized() {
        if (this.v8Executor == null) {
            throw new IllegalStateException("Unable to call method before v8 has been initialized");
        }
    }

    public final void onScriptsChanged$j2v8_debugger_release() {
        Iterable<String> allScriptIds = this.scriptSourceProvider.getAllScriptIds();
        Iterable<ScriptParsedEvent> arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(allScriptIds, 10));
        for (String scriptParsedEvent : allScriptIds) {
            arrayList.add(new ScriptParsedEvent(scriptParsedEvent, null, 2, null));
        }
        for (ScriptParsedEvent scriptParsedEvent2 : arrayList) {
            JsonRpcPeer jsonRpcPeer = this.connectedPeer;
            if (jsonRpcPeer != null) {
                jsonRpcPeer.invokeMethod(com.alexii.j2v8debugger.Protocol.Debugger.INSTANCE.getScriptParsed(), scriptParsedEvent2, null);
            }
        }
    }

    @ChromeDevtoolsMethod
    public void enable(@NotNull JsonRpcPeer jsonRpcPeer, @Nullable JSONObject jSONObject) {
        Intrinsics.checkParameterIsNotNull(jsonRpcPeer, "peer");
        runStethoSafely(new Debugger$enable$1(this, jsonRpcPeer));
        jsonRpcPeer = this.v8Messenger;
        if (jsonRpcPeer != null) {
            jsonRpcPeer.setDebuggerConnected(true);
        }
    }

    private final void onDisconnect() {
        LoggerKt.getLogger().d(TAG, "Disconnecting from Chrome");
        runStethoSafely(new Debugger$onDisconnect$1(this));
    }

    @ChromeDevtoolsMethod
    @Nullable
    public final JsonRpcResult evaluateOnCallFrame(@NotNull JsonRpcPeer jsonRpcPeer, @Nullable JSONObject jSONObject) {
        Intrinsics.checkParameterIsNotNull(jsonRpcPeer, "peer");
        jsonRpcPeer = com.alexii.j2v8debugger.Protocol.Debugger.INSTANCE.getEvaluateOnCallFrame();
        V8Messenger v8Messenger = this.v8Messenger;
        return new EvaluateOnCallFrameResult(new JSONObject(v8Messenger != null ? v8Messenger.getV8Result(jsonRpcPeer, jSONObject) : null));
    }

    @ChromeDevtoolsMethod
    public final void setSkipAllPauses(@NotNull JsonRpcPeer jsonRpcPeer, @Nullable JSONObject jSONObject) {
        Intrinsics.checkParameterIsNotNull(jsonRpcPeer, "peer");
        jsonRpcPeer = this.v8Messenger;
        if (jsonRpcPeer != null) {
            jsonRpcPeer.sendMessage(com.alexii.j2v8debugger.Protocol.Debugger.INSTANCE.getSetSkipAllPauses(), new JSONObject().put(FreeSpaceBox.TYPE, jSONObject != null ? Boolean.valueOf(jSONObject.getBoolean("skipped")) : null), true);
        }
    }

    @ChromeDevtoolsMethod
    public void disable(@NotNull JsonRpcPeer jsonRpcPeer, @Nullable JSONObject jSONObject) {
        Intrinsics.checkParameterIsNotNull(jsonRpcPeer, "peer");
        jsonRpcPeer = this.v8Messenger;
        if (jsonRpcPeer != null) {
            jsonRpcPeer.setDebuggerConnected(null);
        }
    }

    @ChromeDevtoolsMethod
    @Nullable
    public final JsonRpcResult getScriptSource(@NotNull JsonRpcPeer jsonRpcPeer, @NotNull JSONObject jSONObject) {
        Intrinsics.checkParameterIsNotNull(jsonRpcPeer, "peer");
        Intrinsics.checkParameterIsNotNull(jSONObject, "params");
        return (JsonRpcResult) runStethoAndV8Safely(new Debugger$getScriptSource$1(this, jSONObject));
    }

    @ChromeDevtoolsMethod
    @Nullable
    public final SetBreakpointByUrlResponse setBreakpointByUrl(@NotNull JsonRpcPeer jsonRpcPeer, @NotNull JSONObject jSONObject) {
        Intrinsics.checkParameterIsNotNull(jsonRpcPeer, "peer");
        Intrinsics.checkParameterIsNotNull(jSONObject, "params");
        SetBreakpointByUrlRequest setBreakpointByUrlRequest = (SetBreakpointByUrlRequest) this.dtoMapper.convertValue(jSONObject, SetBreakpointByUrlRequest.class);
        setBreakpointByUrlRequest.url = setBreakpointByUrlRequest.getScriptId();
        runStethoAndV8Safely(new Debugger$setBreakpointByUrl$1(this, setBreakpointByUrlRequest));
        Intrinsics.checkExpressionValueIsNotNull(setBreakpointByUrlRequest, "request");
        jSONObject = new SetBreakpointByUrlResponse(setBreakpointByUrlRequest);
        this.breakpointsAdded.add(jSONObject.breakpointId);
        return jSONObject;
    }

    @ChromeDevtoolsMethod
    public final void removeBreakpoint(@NotNull JsonRpcPeer jsonRpcPeer, @NotNull JSONObject jSONObject) {
        Intrinsics.checkParameterIsNotNull(jsonRpcPeer, "peer");
        Intrinsics.checkParameterIsNotNull(jSONObject, "params");
        runStethoAndV8Safely(new Debugger$removeBreakpoint$1(this, jSONObject));
        this.breakpointsAdded.remove(jSONObject.getString("breakpointId"));
    }

    @ChromeDevtoolsMethod
    public final void setBreakpointsActive(@NotNull JsonRpcPeer jsonRpcPeer, @NotNull JSONObject jSONObject) {
        Intrinsics.checkParameterIsNotNull(jsonRpcPeer, "peer");
        Intrinsics.checkParameterIsNotNull(jSONObject, "params");
        runStethoAndV8Safely(new Debugger$setBreakpointsActive$1(this, jSONObject));
    }

    @ChromeDevtoolsMethod
    public final void resume(@NotNull JsonRpcPeer jsonRpcPeer, @Nullable JSONObject jSONObject) {
        Intrinsics.checkParameterIsNotNull(jsonRpcPeer, "peer");
        jsonRpcPeer = this.v8Messenger;
        if (jsonRpcPeer != null) {
            jsonRpcPeer.sendMessage(com.alexii.j2v8debugger.Protocol.Debugger.INSTANCE.getResume(), jSONObject, true);
        }
    }

    @ChromeDevtoolsMethod
    public final void pause(@NotNull JsonRpcPeer jsonRpcPeer, @Nullable JSONObject jSONObject) {
        Intrinsics.checkParameterIsNotNull(jsonRpcPeer, "peer");
        jsonRpcPeer = this.v8Messenger;
        if (jsonRpcPeer != null) {
            jsonRpcPeer.sendMessage(com.alexii.j2v8debugger.Protocol.Debugger.INSTANCE.getPause(), jSONObject, true);
        }
    }

    @ChromeDevtoolsMethod
    public final void stepOver(@NotNull JsonRpcPeer jsonRpcPeer, @Nullable JSONObject jSONObject) {
        Intrinsics.checkParameterIsNotNull(jsonRpcPeer, "peer");
        jsonRpcPeer = this.v8Messenger;
        if (jsonRpcPeer != null) {
            jsonRpcPeer.sendMessage(com.alexii.j2v8debugger.Protocol.Debugger.INSTANCE.getStepOver(), jSONObject, true);
        }
    }

    @ChromeDevtoolsMethod
    public final void stepInto(@NotNull JsonRpcPeer jsonRpcPeer, @Nullable JSONObject jSONObject) {
        Intrinsics.checkParameterIsNotNull(jsonRpcPeer, "peer");
        jsonRpcPeer = this.v8Messenger;
        if (jsonRpcPeer != null) {
            jsonRpcPeer.sendMessage(com.alexii.j2v8debugger.Protocol.Debugger.INSTANCE.getStepInto(), jSONObject, true);
        }
    }

    @ChromeDevtoolsMethod
    public final void stepOut(@NotNull JsonRpcPeer jsonRpcPeer, @Nullable JSONObject jSONObject) {
        Intrinsics.checkParameterIsNotNull(jsonRpcPeer, "peer");
        jsonRpcPeer = this.v8Messenger;
        if (jsonRpcPeer != null) {
            jsonRpcPeer.sendMessage(com.alexii.j2v8debugger.Protocol.Debugger.INSTANCE.getStepOut(), jSONObject, true);
        }
    }

    private final <T> T runStethoSafely(Function0<? extends T> function0) {
        LogUtils.INSTANCE.logChromeDevToolsCalled();
        try {
            return function0.invoke();
        } catch (Function0<? extends T> function02) {
            Logger logger = LoggerKt.getLogger();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unable to perform ");
            stringBuilder.append(LogUtils.INSTANCE.getChromeDevToolsMethodName());
            logger.w(TAG, stringBuilder.toString(), function02);
            return null;
        }
    }

    private final <T> T runStethoAndV8Safely(Function0<? extends T> function0) {
        return runStethoSafely(new Debugger$runStethoAndV8Safely$1(this, function0));
    }
}
