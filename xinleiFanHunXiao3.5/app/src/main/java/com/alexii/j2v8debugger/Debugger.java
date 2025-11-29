package com.alexii.j2v8debugger;

import androidx.exifinterface.media.ExifInterface;
import com.alexii.j2v8debugger.Protocol;
import com.alexii.j2v8debugger.utils.LogUtils;
import com.alexii.j2v8debugger.utils.Logger;
import com.alexii.j2v8debugger.utils.LoggerKt;
import com.coremedia.iso.boxes.FreeSpaceBox;
import com.facebook.stetho.inspector.jsonrpc.JsonRpcPeer;
import com.facebook.stetho.inspector.jsonrpc.JsonRpcResult;
import com.facebook.stetho.inspector.protocol.ChromeDevtoolsMethod;
import com.facebook.stetho.json.ObjectMapper;
import com.shuyu.gsyvideoplayer.model.PlayRecord;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 22\u00020\u0001:\u00012B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001a\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0017J\u001a\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0017J\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0016\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0007J\u001a\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0018H\u0007J\u0016\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\b\u0010\u001e\u001a\u00020\u0015H\u0002J\r\u0010\u001f\u001a\u00020\u0015H\u0000¢\u0006\u0002\b J\u001a\u0010!\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0007J\u0018\u0010\"\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0018H\u0007J\u001a\u0010#\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0007J#\u0010$\u001a\u0004\u0018\u0001H%\"\u0004\b\u0000\u0010%2\f\u0010&\u001a\b\u0012\u0004\u0012\u0002H%0'H\u0002¢\u0006\u0002\u0010(J#\u0010)\u001a\u0004\u0018\u0001H%\"\u0004\b\u0000\u0010%2\f\u0010&\u001a\b\u0012\u0004\u0012\u0002H%0'H\u0002¢\u0006\u0002\u0010(J\u001a\u0010*\u001a\u0004\u0018\u00010+2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0018H\u0007J\u0018\u0010,\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0018H\u0007J\u001a\u0010-\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0007J\u001a\u0010.\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0007J\u001a\u0010/\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0007J\u001a\u00100\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0007J\b\u00101\u001a\u00020\u0015H\u0002R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00063"}, m104d2 = {"Lcom/alexii/j2v8debugger/Debugger;", "Lcom/facebook/stetho/inspector/protocol/module/Debugger;", "scriptSourceProvider", "Lcom/alexii/j2v8debugger/ScriptSourceProvider;", "(Lcom/alexii/j2v8debugger/ScriptSourceProvider;)V", "breakpointsAdded", "", "", "connectedPeer", "Lcom/facebook/stetho/inspector/jsonrpc/JsonRpcPeer;", "dtoMapper", "Lcom/facebook/stetho/json/ObjectMapper;", "getDtoMapper", "()Lcom/facebook/stetho/json/ObjectMapper;", "setDtoMapper", "(Lcom/facebook/stetho/json/ObjectMapper;)V", "v8Executor", "Ljava/util/concurrent/ExecutorService;", "v8Messenger", "Lcom/alexii/j2v8debugger/V8Messenger;", "disable", "", "peer", "params", "Lorg/json/JSONObject;", "enable", "evaluateOnCallFrame", "Lcom/facebook/stetho/inspector/jsonrpc/JsonRpcResult;", "getScriptSource", "initialize", "onDisconnect", "onScriptsChanged", "onScriptsChanged$j2v8_debugger_release", PlayRecord.FLOW_TAG_PAUSE, "removeBreakpoint", "resume", "runStethoAndV8Safely", ExifInterface.GPS_DIRECTION_TRUE, "action", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "runStethoSafely", "setBreakpointByUrl", "Lcom/alexii/j2v8debugger/SetBreakpointByUrlResponse;", "setBreakpointsActive", "setSkipAllPauses", "stepInto", "stepOut", "stepOver", "validateV8Initialized", "Companion", "j2v8-debugger_release"}, m103k = 1, m102mv = {1, 1, 16})
/* loaded from: classes.dex */
public final class Debugger extends com.facebook.stetho.inspector.protocol.module.Debugger {
    public static final Companion Companion = new Companion(null);
    @NotNull
    public static final String TAG = "Debugger";
    private JsonRpcPeer connectedPeer;
    private final ScriptSourceProvider scriptSourceProvider;
    private ExecutorService v8Executor;
    private V8Messenger v8Messenger;
    @NotNull
    private ObjectMapper dtoMapper = new ObjectMapper();
    private final List<String> breakpointsAdded = new ArrayList();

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

    public final void initialize(@NotNull ExecutorService v8Executor, @NotNull V8Messenger v8Messenger) {
        Intrinsics.checkParameterIsNotNull(v8Executor, "v8Executor");
        Intrinsics.checkParameterIsNotNull(v8Messenger, "v8Messenger");
        this.v8Executor = v8Executor;
        this.v8Messenger = v8Messenger;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void validateV8Initialized() {
        if (this.v8Executor == null) {
            throw new IllegalStateException("Unable to call method before v8 has been initialized");
        }
    }

    public final void onScriptsChanged$j2v8_debugger_release() {
        int collectionSizeOrDefault;
        Collection<String> allScriptIds = this.scriptSourceProvider.getAllScriptIds();
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(allScriptIds, 10);
        ArrayList<ScriptParsedEvent> arrayList = new ArrayList(collectionSizeOrDefault);
        for (String str : allScriptIds) {
            arrayList.add(new ScriptParsedEvent(str, null, 2, null));
        }
        for (ScriptParsedEvent scriptParsedEvent : arrayList) {
            JsonRpcPeer jsonRpcPeer = this.connectedPeer;
            if (jsonRpcPeer != null) {
                jsonRpcPeer.invokeMethod(Protocol.Debugger.INSTANCE.getScriptParsed(), scriptParsedEvent, null);
            }
        }
    }

    @Override // com.facebook.stetho.inspector.protocol.module.Debugger
    @ChromeDevtoolsMethod
    public void enable(@NotNull JsonRpcPeer peer, @Nullable JSONObject jSONObject) {
        Intrinsics.checkParameterIsNotNull(peer, "peer");
        runStethoSafely(new Debugger$enable$1(this, peer));
        V8Messenger v8Messenger = this.v8Messenger;
        if (v8Messenger != null) {
            v8Messenger.setDebuggerConnected(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onDisconnect() {
        LoggerKt.getLogger().m2517d(TAG, "Disconnecting from Chrome");
        runStethoSafely(new Debugger$onDisconnect$1(this));
    }

    @ChromeDevtoolsMethod
    @Nullable
    public final JsonRpcResult evaluateOnCallFrame(@NotNull JsonRpcPeer peer, @Nullable JSONObject jSONObject) {
        Intrinsics.checkParameterIsNotNull(peer, "peer");
        String evaluateOnCallFrame = Protocol.Debugger.INSTANCE.getEvaluateOnCallFrame();
        V8Messenger v8Messenger = this.v8Messenger;
        return new EvaluateOnCallFrameResult(new JSONObject(v8Messenger != null ? v8Messenger.getV8Result(evaluateOnCallFrame, jSONObject) : null));
    }

    @ChromeDevtoolsMethod
    public final void setSkipAllPauses(@NotNull JsonRpcPeer peer, @Nullable JSONObject jSONObject) {
        Intrinsics.checkParameterIsNotNull(peer, "peer");
        V8Messenger v8Messenger = this.v8Messenger;
        if (v8Messenger != null) {
            v8Messenger.sendMessage(Protocol.Debugger.INSTANCE.getSetSkipAllPauses(), new JSONObject().put(FreeSpaceBox.TYPE, jSONObject != null ? Boolean.valueOf(jSONObject.getBoolean("skipped")) : null), true);
        }
    }

    @Override // com.facebook.stetho.inspector.protocol.module.Debugger
    @ChromeDevtoolsMethod
    public void disable(@NotNull JsonRpcPeer peer, @Nullable JSONObject jSONObject) {
        Intrinsics.checkParameterIsNotNull(peer, "peer");
        V8Messenger v8Messenger = this.v8Messenger;
        if (v8Messenger != null) {
            v8Messenger.setDebuggerConnected(false);
        }
    }

    @ChromeDevtoolsMethod
    @Nullable
    public final JsonRpcResult getScriptSource(@NotNull JsonRpcPeer peer, @NotNull JSONObject params) {
        Intrinsics.checkParameterIsNotNull(peer, "peer");
        Intrinsics.checkParameterIsNotNull(params, "params");
        return (JsonRpcResult) runStethoAndV8Safely(new Debugger$getScriptSource$1(this, params));
    }

    @ChromeDevtoolsMethod
    @Nullable
    public final SetBreakpointByUrlResponse setBreakpointByUrl(@NotNull JsonRpcPeer peer, @NotNull JSONObject params) {
        Intrinsics.checkParameterIsNotNull(peer, "peer");
        Intrinsics.checkParameterIsNotNull(params, "params");
        SetBreakpointByUrlRequest request = (SetBreakpointByUrlRequest) this.dtoMapper.convertValue(params, SetBreakpointByUrlRequest.class);
        request.url = request.getScriptId();
        runStethoAndV8Safely(new Debugger$setBreakpointByUrl$1(this, request));
        Intrinsics.checkExpressionValueIsNotNull(request, "request");
        SetBreakpointByUrlResponse setBreakpointByUrlResponse = new SetBreakpointByUrlResponse(request);
        this.breakpointsAdded.add(setBreakpointByUrlResponse.breakpointId);
        return setBreakpointByUrlResponse;
    }

    @ChromeDevtoolsMethod
    public final void removeBreakpoint(@NotNull JsonRpcPeer peer, @NotNull JSONObject params) {
        Intrinsics.checkParameterIsNotNull(peer, "peer");
        Intrinsics.checkParameterIsNotNull(params, "params");
        runStethoAndV8Safely(new Debugger$removeBreakpoint$1(this, params));
        this.breakpointsAdded.remove(params.getString("breakpointId"));
    }

    @ChromeDevtoolsMethod
    public final void setBreakpointsActive(@NotNull JsonRpcPeer peer, @NotNull JSONObject params) {
        Intrinsics.checkParameterIsNotNull(peer, "peer");
        Intrinsics.checkParameterIsNotNull(params, "params");
        runStethoAndV8Safely(new Debugger$setBreakpointsActive$1(this, params));
    }

    @ChromeDevtoolsMethod
    public final void resume(@NotNull JsonRpcPeer peer, @Nullable JSONObject jSONObject) {
        Intrinsics.checkParameterIsNotNull(peer, "peer");
        V8Messenger v8Messenger = this.v8Messenger;
        if (v8Messenger != null) {
            v8Messenger.sendMessage(Protocol.Debugger.INSTANCE.getResume(), jSONObject, true);
        }
    }

    @ChromeDevtoolsMethod
    public final void pause(@NotNull JsonRpcPeer peer, @Nullable JSONObject jSONObject) {
        Intrinsics.checkParameterIsNotNull(peer, "peer");
        V8Messenger v8Messenger = this.v8Messenger;
        if (v8Messenger != null) {
            v8Messenger.sendMessage(Protocol.Debugger.INSTANCE.getPause(), jSONObject, true);
        }
    }

    @ChromeDevtoolsMethod
    public final void stepOver(@NotNull JsonRpcPeer peer, @Nullable JSONObject jSONObject) {
        Intrinsics.checkParameterIsNotNull(peer, "peer");
        V8Messenger v8Messenger = this.v8Messenger;
        if (v8Messenger != null) {
            v8Messenger.sendMessage(Protocol.Debugger.INSTANCE.getStepOver(), jSONObject, true);
        }
    }

    @ChromeDevtoolsMethod
    public final void stepInto(@NotNull JsonRpcPeer peer, @Nullable JSONObject jSONObject) {
        Intrinsics.checkParameterIsNotNull(peer, "peer");
        V8Messenger v8Messenger = this.v8Messenger;
        if (v8Messenger != null) {
            v8Messenger.sendMessage(Protocol.Debugger.INSTANCE.getStepInto(), jSONObject, true);
        }
    }

    @ChromeDevtoolsMethod
    public final void stepOut(@NotNull JsonRpcPeer peer, @Nullable JSONObject jSONObject) {
        Intrinsics.checkParameterIsNotNull(peer, "peer");
        V8Messenger v8Messenger = this.v8Messenger;
        if (v8Messenger != null) {
            v8Messenger.sendMessage(Protocol.Debugger.INSTANCE.getStepOut(), jSONObject, true);
        }
    }

    private final <T> T runStethoSafely(Function0<? extends T> function0) {
        LogUtils.INSTANCE.logChromeDevToolsCalled();
        try {
            return (T) function0.invoke();
        } catch (Throwable th) {
            Logger logger = LoggerKt.getLogger();
            logger.m2513w(TAG, "Unable to perform " + LogUtils.INSTANCE.getChromeDevToolsMethodName(), th);
            return null;
        }
    }

    private final <T> T runStethoAndV8Safely(Function0<? extends T> function0) {
        return (T) runStethoSafely(new Debugger$runStethoAndV8Safely$1(this, function0));
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, m104d2 = {"Lcom/alexii/j2v8debugger/Debugger$Companion;", "", "()V", "TAG", "", "j2v8-debugger_release"}, m103k = 1, m102mv = {1, 1, 16})
    /* loaded from: classes.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }
}
