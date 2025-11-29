package com.alexii.j2v8debugger;

import com.alexii.j2v8debugger.Protocol;
import com.alexii.j2v8debugger.utils.Logger;
import com.alexii.j2v8debugger.utils.LoggerKt;
import com.alipay.sdk.packet.AbstractC1022e;
import com.alipay.sdk.util.C1050l;
import com.eclipsesource.p029v8.C1745V8;
import com.eclipsesource.p029v8.inspector.V8Inspector;
import com.eclipsesource.p029v8.inspector.V8InspectorDelegate;
import com.facebook.stetho.inspector.network.NetworkPeerManager;
import com.facebook.stetho.json.ObjectMapper;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.api.ApiConstant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.collections.MapsKt___MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000 12\u00020\u0001:\u0003123B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001c\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00072\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\tH\u0002J\u001a\u0010!\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u001f\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\tJ\u001c\u0010\"\u001a\u00020\u001e2\b\u0010#\u001a\u0004\u0018\u00010\t2\b\u0010$\u001a\u0004\u0018\u00010\u0007H\u0002J\u001c\u0010%\u001a\u00020\u001e2\b\u0010#\u001a\u0004\u0018\u00010\t2\b\u0010$\u001a\u0004\u0018\u00010\u0007H\u0002J\b\u0010&\u001a\u00020\u001eH\u0002J\u0012\u0010'\u001a\u00020\u001e2\b\u0010#\u001a\u0004\u0018\u00010\tH\u0002J\u0012\u0010(\u001a\u00020\u001e2\b\u0010)\u001a\u0004\u0018\u00010\u0007H\u0016J$\u0010*\u001a\u00020\u001e2\u0006\u0010+\u001a\u00020\u00072\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010,\u001a\u00020-J\u000e\u0010.\u001a\u00020\u001e2\u0006\u0010/\u001a\u00020-J\b\u00100\u001a\u00020\u001eH\u0016RN\u0010\u0005\u001aB\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00070\u0007\u0012\f\u0012\n \b*\u0004\u0018\u00010\t0\t \b* \u0012\f\u0012\n \b*\u0004\u0018\u00010\u00070\u0007\u0012\f\u0012\n \b*\u0004\u0018\u00010\t0\t\u0018\u00010\n0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R2\u0010\u0011\u001a&\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00130\u0013 \b*\u0012\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00130\u0013\u0018\u00010\u00140\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\u0015\u001a\n \b*\u0004\u0018\u00010\u00160\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018RB\u0010\u001b\u001a6\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00070\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t \b*\u001a\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00070\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\n0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00064"}, m104d2 = {"Lcom/alexii/j2v8debugger/V8Messenger;", "Lcom/eclipsesource/v8/inspector/V8InspectorDelegate;", "v8", "Lcom/eclipsesource/v8/V8;", "(Lcom/eclipsesource/v8/V8;)V", "chromeMessageQueue", "", "", "kotlin.jvm.PlatformType", "Lorg/json/JSONObject;", "", "debuggerState", "Lcom/alexii/j2v8debugger/V8Messenger$DebuggerState;", "dtoMapper", "Lcom/facebook/stetho/json/ObjectMapper;", "nextDispatchId", "Ljava/util/concurrent/atomic/AtomicInteger;", "pendingMessageQueue", "", "Lcom/alexii/j2v8debugger/V8Messenger$PendingResponse;", "", "v8Inspector", "Lcom/eclipsesource/v8/inspector/V8Inspector;", "getV8Inspector", "()Lcom/eclipsesource/v8/inspector/V8Inspector;", "v8Inspector$delegate", "Lkotlin/Lazy;", "v8MessageQueue", "v8ScriptMap", "dispatchMessage", "", AbstractC1022e.f549q, "params", "getV8Result", "handleBreakpointResolvedEvent", "responseParams", "responseMethod", "handleDebuggerPausedEvent", "handleDebuggerResumedEvent", "handleScriptParsedEvent", "onResponse", "p0", "sendMessage", EventBusHub.RED.MESSAGE, "runOnlyWhenPaused", "", "setDebuggerConnected", "isConnected", "waitFrontendMessageOnPause", "Companion", "DebuggerState", "PendingResponse", "j2v8-debugger_release"}, m103k = 1, m102mv = {1, 1, 16})
/* loaded from: classes.dex */
public final class V8Messenger implements V8InspectorDelegate {
    public static final Companion Companion = new Companion(null);
    @NotNull
    public static final String TAG = "V8Messenger";
    private final Lazy v8Inspector$delegate;
    private final ObjectMapper dtoMapper = new ObjectMapper();
    private final Map<String, JSONObject> chromeMessageQueue = Collections.synchronizedMap(new LinkedHashMap());
    private final Map<String, String> v8ScriptMap = new LinkedHashMap();
    private final Map<String, JSONObject> v8MessageQueue = Collections.synchronizedMap(new LinkedHashMap());
    private final List<PendingResponse> pendingMessageQueue = Collections.synchronizedList(new ArrayList());
    private final AtomicInteger nextDispatchId = new AtomicInteger(0);
    private DebuggerState debuggerState = DebuggerState.Disconnected;

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m104d2 = {"Lcom/alexii/j2v8debugger/V8Messenger$DebuggerState;", "", "(Ljava/lang/String;I)V", "Disconnected", "Paused", "Connected", "j2v8-debugger_release"}, m103k = 1, m102mv = {1, 1, 16})
    /* loaded from: classes.dex */
    public enum DebuggerState {
        Disconnected,
        Paused,
        Connected
    }

    private final V8Inspector getV8Inspector() {
        return (V8Inspector) this.v8Inspector$delegate.getValue();
    }

    public V8Messenger(@NotNull C1745V8 v8) {
        Lazy lazy;
        Intrinsics.checkParameterIsNotNull(v8, "v8");
        lazy = LazyKt__LazyJVMKt.lazy(new V8Messenger$v8Inspector$2(this, v8));
        this.v8Inspector$delegate = lazy;
    }

    @Nullable
    public final String getV8Result(@NotNull String method, @Nullable JSONObject jSONObject) {
        boolean z;
        boolean isBlank;
        Intrinsics.checkParameterIsNotNull(method, "method");
        PendingResponse pendingResponse = new PendingResponse(method, this.nextDispatchId.incrementAndGet());
        this.pendingMessageQueue.add(pendingResponse);
        Map<String, JSONObject> v8MessageQueue = this.v8MessageQueue;
        Intrinsics.checkExpressionValueIsNotNull(v8MessageQueue, "v8MessageQueue");
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        v8MessageQueue.put(method, jSONObject);
        do {
            String response = pendingResponse.getResponse();
            if (response != null) {
                isBlank = StringsKt__StringsJVMKt.isBlank(response);
                if (!isBlank) {
                    z = false;
                    continue;
                }
            }
            z = true;
            continue;
        } while (z);
        this.pendingMessageQueue.remove(pendingResponse);
        return pendingResponse.getResponse();
    }

    @Override // com.eclipsesource.p029v8.inspector.V8InspectorDelegate
    public void waitFrontendMessageOnPause() {
        boolean any;
        boolean any2;
        if (this.debuggerState != DebuggerState.Paused) {
            LoggerKt.getLogger().m2517d(TAG, "Debugger paused without connection.  Resuming J2V8");
            dispatchMessage$default(this, Protocol.Debugger.INSTANCE.getResume(), null, 2, null);
            return;
        }
        Map<String, JSONObject> v8MessageQueue = this.v8MessageQueue;
        Intrinsics.checkExpressionValueIsNotNull(v8MessageQueue, "v8MessageQueue");
        any = MapsKt___MapsKt.any(v8MessageQueue);
        if (any) {
            Map<String, JSONObject> v8MessageQueue2 = this.v8MessageQueue;
            Intrinsics.checkExpressionValueIsNotNull(v8MessageQueue2, "v8MessageQueue");
            for (Map.Entry<String, JSONObject> entry : v8MessageQueue2.entrySet()) {
                String k = entry.getKey();
                JSONObject value = entry.getValue();
                Logger logger = LoggerKt.getLogger();
                logger.m2517d(TAG, "Sending v8 " + k + " with " + value);
                Intrinsics.checkExpressionValueIsNotNull(k, "k");
                dispatchMessage(k, value);
            }
            this.v8MessageQueue.clear();
        }
        Map<String, JSONObject> chromeMessageQueue = this.chromeMessageQueue;
        Intrinsics.checkExpressionValueIsNotNull(chromeMessageQueue, "chromeMessageQueue");
        any2 = MapsKt___MapsKt.any(chromeMessageQueue);
        if (any2) {
            NetworkPeerManager instanceOrNull = NetworkPeerManager.getInstanceOrNull();
            if (instanceOrNull == null || !instanceOrNull.hasRegisteredPeers()) {
                dispatchMessage$default(this, Protocol.Debugger.INSTANCE.getResume(), null, 2, null);
            } else {
                Map<String, JSONObject> chromeMessageQueue2 = this.chromeMessageQueue;
                Intrinsics.checkExpressionValueIsNotNull(chromeMessageQueue2, "chromeMessageQueue");
                for (Map.Entry<String, JSONObject> entry2 : chromeMessageQueue2.entrySet()) {
                    String key = entry2.getKey();
                    JSONObject value2 = entry2.getValue();
                    Logger logger2 = LoggerKt.getLogger();
                    logger2.m2517d(TAG, "Sending chrome " + key + " with " + value2);
                    instanceOrNull.sendNotificationToPeers(key, value2);
                }
            }
            this.chromeMessageQueue.clear();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0064 A[EDGE_INSN: B:36:0x0064->B:17:0x0064 ?: BREAK  , SYNTHETIC] */
    @Override // com.eclipsesource.p029v8.inspector.V8InspectorDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onResponse(@Nullable String str) {
        String str2;
        Object obj;
        boolean z;
        LoggerKt.getLogger().m2517d(TAG, "onResponse " + str);
        V8Response v8Response = (V8Response) this.dtoMapper.convertValue(new JSONObject(str), V8Response.class);
        if (v8Response.isResponse()) {
            List<PendingResponse> pendingMessageQueue = this.pendingMessageQueue;
            Intrinsics.checkExpressionValueIsNotNull(pendingMessageQueue, "pendingMessageQueue");
            Iterator<T> it2 = pendingMessageQueue.iterator();
            while (true) {
                str2 = null;
                if (!it2.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it2.next();
                PendingResponse pendingResponse = (PendingResponse) obj;
                if (pendingResponse.getPending()) {
                    int messageId = pendingResponse.getMessageId();
                    Integer num = v8Response.f87id;
                    if (num != null && messageId == num.intValue()) {
                        z = true;
                        continue;
                        if (z) {
                            break;
                        }
                    }
                }
                z = false;
                continue;
                if (z) {
                }
            }
            PendingResponse pendingResponse2 = (PendingResponse) obj;
            if (pendingResponse2 != null) {
                JSONObject jSONObject = v8Response.result;
                if (jSONObject != null) {
                    str2 = jSONObject.optString(C1050l.f661c);
                }
                pendingResponse2.setResponse(str2);
                return;
            }
            return;
        }
        JSONObject jSONObject2 = v8Response.params;
        String str3 = v8Response.method;
        if (Intrinsics.areEqual(str3, Protocol.Debugger.INSTANCE.getScriptParsed())) {
            handleScriptParsedEvent(jSONObject2);
        } else if (Intrinsics.areEqual(str3, Protocol.Debugger.INSTANCE.getBreakpointResolved())) {
            handleBreakpointResolvedEvent(jSONObject2, str3);
        } else if (Intrinsics.areEqual(str3, Protocol.Debugger.INSTANCE.getPaused())) {
            handleDebuggerPausedEvent(jSONObject2, str3);
        } else if (Intrinsics.areEqual(str3, Protocol.Debugger.INSTANCE.getResumed())) {
            handleDebuggerResumedEvent();
        }
    }

    private final void handleDebuggerResumedEvent() {
        if (this.debuggerState == DebuggerState.Paused) {
            this.debuggerState = DebuggerState.Connected;
        }
    }

    private final void handleDebuggerPausedEvent(JSONObject jSONObject, String str) {
        if (this.debuggerState == DebuggerState.Disconnected) {
            dispatchMessage$default(this, Protocol.Debugger.INSTANCE.getResume(), null, 2, null);
        } else if (jSONObject != null) {
            this.debuggerState = DebuggerState.Paused;
            JSONObject replaceScriptId = MappersKt.replaceScriptId(jSONObject, this.v8ScriptMap);
            Map<String, JSONObject> chromeMessageQueue = this.chromeMessageQueue;
            Intrinsics.checkExpressionValueIsNotNull(chromeMessageQueue, "chromeMessageQueue");
            chromeMessageQueue.put(str, replaceScriptId);
        }
    }

    private final void handleScriptParsedEvent(JSONObject jSONObject) {
        ScriptParsedEventRequest scriptParsedEventRequest = (ScriptParsedEventRequest) this.dtoMapper.convertValue(jSONObject, ScriptParsedEventRequest.class);
        if (scriptParsedEventRequest.url.length() > 0) {
            this.v8ScriptMap.put(scriptParsedEventRequest.scriptId, scriptParsedEventRequest.url);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void handleBreakpointResolvedEvent(JSONObject jSONObject, String str) {
        BreakpointResolvedEvent breakpointResolvedEvent = (BreakpointResolvedEvent) this.dtoMapper.convertValue(jSONObject, BreakpointResolvedEvent.class);
        LocationResponse locationResponse = breakpointResolvedEvent.location;
        BreakpointResolvedEvent breakpointResolvedEvent2 = new BreakpointResolvedEvent();
        breakpointResolvedEvent2.breakpointId = breakpointResolvedEvent.breakpointId;
        LocationResponse locationResponse2 = new LocationResponse();
        Integer num = null;
        locationResponse2.scriptId = this.v8ScriptMap.get(locationResponse != null ? locationResponse.scriptId : null);
        locationResponse2.lineNumber = locationResponse != null ? locationResponse.lineNumber : null;
        if (locationResponse != null) {
            num = locationResponse.columnNumber;
        }
        locationResponse2.columnNumber = num;
        breakpointResolvedEvent2.location = locationResponse2;
        Map<String, JSONObject> chromeMessageQueue = this.chromeMessageQueue;
        Intrinsics.checkExpressionValueIsNotNull(chromeMessageQueue, "chromeMessageQueue");
        chromeMessageQueue.put(str, this.dtoMapper.convertValue(breakpointResolvedEvent2, JSONObject.class));
    }

    public static /* synthetic */ void sendMessage$default(V8Messenger v8Messenger, String str, JSONObject jSONObject, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            jSONObject = null;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        v8Messenger.sendMessage(str, jSONObject, z);
    }

    public final void sendMessage(@NotNull String message, @Nullable JSONObject jSONObject, boolean z) {
        Intrinsics.checkParameterIsNotNull(message, "message");
        if (this.debuggerState == DebuggerState.Paused) {
            Map<String, JSONObject> v8MessageQueue = this.v8MessageQueue;
            Intrinsics.checkExpressionValueIsNotNull(v8MessageQueue, "v8MessageQueue");
            v8MessageQueue.put(message, jSONObject);
        } else if (!z) {
            dispatchMessage(message, jSONObject);
        }
    }

    public final void setDebuggerConnected(boolean z) {
        this.debuggerState = z ? DebuggerState.Connected : DebuggerState.Disconnected;
    }

    static /* synthetic */ void dispatchMessage$default(V8Messenger v8Messenger, String str, JSONObject jSONObject, int i, Object obj) {
        if ((i & 2) != 0) {
            jSONObject = null;
        }
        v8Messenger.dispatchMessage(str, jSONObject);
    }

    private final void dispatchMessage(String str, JSONObject jSONObject) {
        Object obj;
        int i;
        boolean z;
        List<PendingResponse> pendingMessageQueue = this.pendingMessageQueue;
        Intrinsics.checkExpressionValueIsNotNull(pendingMessageQueue, "pendingMessageQueue");
        Iterator<T> it2 = pendingMessageQueue.iterator();
        while (true) {
            if (!it2.hasNext()) {
                obj = null;
                break;
            }
            obj = it2.next();
            PendingResponse pendingResponse = (PendingResponse) obj;
            if (!Intrinsics.areEqual(pendingResponse.getMethod(), str) || pendingResponse.getPending()) {
                z = false;
                continue;
            } else {
                z = true;
                continue;
            }
            if (z) {
                break;
            }
        }
        PendingResponse pendingResponse2 = (PendingResponse) obj;
        if (pendingResponse2 != null) {
            pendingResponse2.setPending(true);
            i = pendingResponse2.getMessageId();
        } else {
            i = this.nextDispatchId.incrementAndGet();
        }
        JSONObject put = new JSONObject().put("id", i).put(AbstractC1022e.f549q, str).put("params", jSONObject);
        Logger logger = LoggerKt.getLogger();
        logger.m2517d(TAG, "dispatching " + put);
        V8Inspector v8Inspector = getV8Inspector();
        if (v8Inspector != null) {
            v8Inspector.dispatchProtocolMessage(put.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0082\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u000e2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\f\"\u0004\b\u0015\u0010\u0016¨\u0006\u001e"}, m104d2 = {"Lcom/alexii/j2v8debugger/V8Messenger$PendingResponse;", "", AbstractC1022e.f549q, "", "messageId", "", "(Ljava/lang/String;I)V", "getMessageId", "()I", "setMessageId", "(I)V", "getMethod", "()Ljava/lang/String;", "pending", "", "getPending", "()Z", "setPending", "(Z)V", "response", "getResponse", "setResponse", "(Ljava/lang/String;)V", "component1", "component2", "copy", "equals", ApiConstant.SEARCH_RESULT.OTHER, "hashCode", "toString", "j2v8-debugger_release"}, m103k = 1, m102mv = {1, 1, 16})
    /* loaded from: classes.dex */
    public static final class PendingResponse {
        private int messageId;
        @NotNull
        private final String method;
        private boolean pending;
        @Nullable
        private String response;

        public static /* synthetic */ PendingResponse copy$default(PendingResponse pendingResponse, String str, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = pendingResponse.method;
            }
            if ((i2 & 2) != 0) {
                i = pendingResponse.messageId;
            }
            return pendingResponse.copy(str, i);
        }

        @NotNull
        public final String component1() {
            return this.method;
        }

        public final int component2() {
            return this.messageId;
        }

        @NotNull
        public final PendingResponse copy(@NotNull String method, int i) {
            Intrinsics.checkParameterIsNotNull(method, "method");
            return new PendingResponse(method, i);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PendingResponse)) {
                return false;
            }
            PendingResponse pendingResponse = (PendingResponse) obj;
            return Intrinsics.areEqual(this.method, pendingResponse.method) && this.messageId == pendingResponse.messageId;
        }

        public int hashCode() {
            String str = this.method;
            return ((str != null ? str.hashCode() : 0) * 31) + this.messageId;
        }

        @NotNull
        public String toString() {
            return "PendingResponse(method=" + this.method + ", messageId=" + this.messageId + ")";
        }

        public PendingResponse(@NotNull String method, int i) {
            Intrinsics.checkParameterIsNotNull(method, "method");
            this.method = method;
            this.messageId = i;
        }

        public final int getMessageId() {
            return this.messageId;
        }

        @NotNull
        public final String getMethod() {
            return this.method;
        }

        public final void setMessageId(int i) {
            this.messageId = i;
        }

        @Nullable
        public final String getResponse() {
            return this.response;
        }

        public final void setResponse(@Nullable String str) {
            this.response = str;
        }

        public final boolean getPending() {
            return this.pending;
        }

        public final void setPending(boolean z) {
            this.pending = z;
        }
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, m104d2 = {"Lcom/alexii/j2v8debugger/V8Messenger$Companion;", "", "()V", "TAG", "", "j2v8-debugger_release"}, m103k = 1, m102mv = {1, 1, 16})
    /* loaded from: classes.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }
}
