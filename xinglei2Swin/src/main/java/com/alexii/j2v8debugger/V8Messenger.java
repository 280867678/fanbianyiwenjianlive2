package com.alexii.j2v8debugger;

import com.alexii.j2v8debugger.Protocol.Debugger;
import com.alexii.j2v8debugger.utils.Logger;
import com.alexii.j2v8debugger.utils.LoggerKt;
import com.alipay.sdk.packet.e;
import com.alipay.sdk.util.l;
import com.eclipsesource.v8.V8;
import com.eclipsesource.v8.inspector.V8Inspector;
import com.eclipsesource.v8.inspector.V8InspectorDelegate;
import com.facebook.stetho.inspector.helper.ChromePeerManager;
import com.facebook.stetho.inspector.network.NetworkPeerManager;
import com.facebook.stetho.json.ObjectMapper;
import com.seven.movie.commonsdk.core.EventBusHub.RED;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000 12\u00020\u0001:\u0003123B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001c\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00072\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\tH\u0002J\u001a\u0010!\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u001f\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\tJ\u001c\u0010\"\u001a\u00020\u001e2\b\u0010#\u001a\u0004\u0018\u00010\t2\b\u0010$\u001a\u0004\u0018\u00010\u0007H\u0002J\u001c\u0010%\u001a\u00020\u001e2\b\u0010#\u001a\u0004\u0018\u00010\t2\b\u0010$\u001a\u0004\u0018\u00010\u0007H\u0002J\b\u0010&\u001a\u00020\u001eH\u0002J\u0012\u0010'\u001a\u00020\u001e2\b\u0010#\u001a\u0004\u0018\u00010\tH\u0002J\u0012\u0010(\u001a\u00020\u001e2\b\u0010)\u001a\u0004\u0018\u00010\u0007H\u0016J$\u0010*\u001a\u00020\u001e2\u0006\u0010+\u001a\u00020\u00072\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010,\u001a\u00020-J\u000e\u0010.\u001a\u00020\u001e2\u0006\u0010/\u001a\u00020-J\b\u00100\u001a\u00020\u001eH\u0016RN\u0010\u0005\u001aB\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00070\u0007\u0012\f\u0012\n \b*\u0004\u0018\u00010\t0\t \b* \u0012\f\u0012\n \b*\u0004\u0018\u00010\u00070\u0007\u0012\f\u0012\n \b*\u0004\u0018\u00010\t0\t\u0018\u00010\n0\u0006X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0004¢\u0006\u0002\n\u0000R2\u0010\u0011\u001a&\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00130\u0013 \b*\u0012\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00130\u0013\u0018\u00010\u00140\u0012X\u0004¢\u0006\u0002\n\u0000R#\u0010\u0015\u001a\n \b*\u0004\u0018\u00010\u00160\u00168BX\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018RB\u0010\u001b\u001a6\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00070\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t \b*\u001a\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00070\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\n0\u0006X\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006X\u0004¢\u0006\u0002\n\u0000¨\u00064"}, d2 = {"Lcom/alexii/j2v8debugger/V8Messenger;", "Lcom/eclipsesource/v8/inspector/V8InspectorDelegate;", "v8", "Lcom/eclipsesource/v8/V8;", "(Lcom/eclipsesource/v8/V8;)V", "chromeMessageQueue", "", "", "kotlin.jvm.PlatformType", "Lorg/json/JSONObject;", "", "debuggerState", "Lcom/alexii/j2v8debugger/V8Messenger$DebuggerState;", "dtoMapper", "Lcom/facebook/stetho/json/ObjectMapper;", "nextDispatchId", "Ljava/util/concurrent/atomic/AtomicInteger;", "pendingMessageQueue", "", "Lcom/alexii/j2v8debugger/V8Messenger$PendingResponse;", "", "v8Inspector", "Lcom/eclipsesource/v8/inspector/V8Inspector;", "getV8Inspector", "()Lcom/eclipsesource/v8/inspector/V8Inspector;", "v8Inspector$delegate", "Lkotlin/Lazy;", "v8MessageQueue", "v8ScriptMap", "dispatchMessage", "", "method", "params", "getV8Result", "handleBreakpointResolvedEvent", "responseParams", "responseMethod", "handleDebuggerPausedEvent", "handleDebuggerResumedEvent", "handleScriptParsedEvent", "onResponse", "p0", "sendMessage", "message", "runOnlyWhenPaused", "", "setDebuggerConnected", "isConnected", "waitFrontendMessageOnPause", "Companion", "DebuggerState", "PendingResponse", "j2v8-debugger_release"}, k = 1, mv = {1, 1, 16})
public final class V8Messenger implements V8InspectorDelegate {
    public static final Companion Companion = new Companion();
    @NotNull
    public static final String TAG = "V8Messenger";
    private final Map<String, JSONObject> chromeMessageQueue = Collections.synchronizedMap(new LinkedHashMap());
    private DebuggerState debuggerState = DebuggerState.Disconnected;
    private final ObjectMapper dtoMapper = new ObjectMapper();
    private final AtomicInteger nextDispatchId = new AtomicInteger(0);
    private final List<PendingResponse> pendingMessageQueue = Collections.synchronizedList(new ArrayList());
    private final Lazy v8Inspector$delegate;
    private final Map<String, JSONObject> v8MessageQueue = Collections.synchronizedMap(new LinkedHashMap());
    private final Map<String, String> v8ScriptMap = new LinkedHashMap();

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/alexii/j2v8debugger/V8Messenger$Companion;", "", "()V", "TAG", "", "j2v8-debugger_release"}, k = 1, mv = {1, 1, 16})
    public static final class Companion {
        private Companion() {
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/alexii/j2v8debugger/V8Messenger$DebuggerState;", "", "(Ljava/lang/String;I)V", "Disconnected", "Paused", "Connected", "j2v8-debugger_release"}, k = 1, mv = {1, 1, 16})
    public enum DebuggerState {
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0010\b\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u000e2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u000eX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\f\"\u0004\b\u0015\u0010\u0016¨\u0006\u001e"}, d2 = {"Lcom/alexii/j2v8debugger/V8Messenger$PendingResponse;", "", "method", "", "messageId", "", "(Ljava/lang/String;I)V", "getMessageId", "()I", "setMessageId", "(I)V", "getMethod", "()Ljava/lang/String;", "pending", "", "getPending", "()Z", "setPending", "(Z)V", "response", "getResponse", "setResponse", "(Ljava/lang/String;)V", "component1", "component2", "copy", "equals", "other", "hashCode", "toString", "j2v8-debugger_release"}, k = 1, mv = {1, 1, 16})
    private static final class PendingResponse {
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
        public final PendingResponse copy(@NotNull String str, int i) {
            Intrinsics.checkParameterIsNotNull(str, e.q);
            return new PendingResponse(str, i);
        }

        public boolean equals(@Nullable Object obj) {
            if (this != obj) {
                if (obj instanceof PendingResponse) {
                    PendingResponse pendingResponse = (PendingResponse) obj;
                    if (Intrinsics.areEqual(this.method, pendingResponse.method) && this.messageId == pendingResponse.messageId) {
                    }
                }
                return false;
            }
            return true;
        }

        public int hashCode() {
            String str = this.method;
            return ((str != null ? str.hashCode() : 0) * 31) + this.messageId;
        }

        @NotNull
        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("PendingResponse(method=");
            stringBuilder.append(this.method);
            stringBuilder.append(", messageId=");
            stringBuilder.append(this.messageId);
            stringBuilder.append(")");
            return stringBuilder.toString();
        }

        public PendingResponse(@NotNull String str, int i) {
            Intrinsics.checkParameterIsNotNull(str, e.q);
            this.method = str;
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

    private final V8Inspector getV8Inspector() {
        return (V8Inspector) this.v8Inspector$delegate.getValue();
    }

    public V8Messenger(@NotNull V8 v8) {
        Intrinsics.checkParameterIsNotNull(v8, "v8");
        this.v8Inspector$delegate = LazyKt.lazy(new V8Messenger$v8Inspector$2(this, v8));
    }

    @Nullable
    public final String getV8Result(@NotNull String str, @Nullable JSONObject jSONObject) {
        Intrinsics.checkParameterIsNotNull(str, e.q);
        PendingResponse pendingResponse = new PendingResponse(str, this.nextDispatchId.incrementAndGet());
        this.pendingMessageQueue.add(pendingResponse);
        Map map = this.v8MessageQueue;
        Intrinsics.checkExpressionValueIsNotNull(map, "v8MessageQueue");
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        map.put(str, jSONObject);
        while (true) {
            str = pendingResponse.getResponse();
            if (str != null) {
                if (StringsKt.isBlank(str) == null) {
                    str = null;
                    if (str != null) {
                        this.pendingMessageQueue.remove(pendingResponse);
                        return pendingResponse.getResponse();
                    }
                }
            }
            str = true;
            if (str != null) {
                this.pendingMessageQueue.remove(pendingResponse);
                return pendingResponse.getResponse();
            }
        }
    }

    public void waitFrontendMessageOnPause() {
        DebuggerState debuggerState = this.debuggerState;
        DebuggerState debuggerState2 = DebuggerState.Paused;
        String str = TAG;
        if (debuggerState != debuggerState2) {
            LoggerKt.getLogger().d(str, "Debugger paused without connection.  Resuming J2V8");
            dispatchMessage$default(this, Debugger.INSTANCE.getResume(), null, 2, null);
            return;
        }
        Map map = this.v8MessageQueue;
        String str2 = "v8MessageQueue";
        Intrinsics.checkExpressionValueIsNotNull(map, str2);
        String str3 = " with ";
        if (MapsKt.any(map)) {
            map = this.v8MessageQueue;
            Intrinsics.checkExpressionValueIsNotNull(map, str2);
            for (Entry entry : map.entrySet()) {
                String str4 = (String) entry.getKey();
                JSONObject jSONObject = (JSONObject) entry.getValue();
                Logger logger = LoggerKt.getLogger();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Sending v8 ");
                stringBuilder.append(str4);
                stringBuilder.append(str3);
                stringBuilder.append(jSONObject);
                logger.d(str, stringBuilder.toString());
                Intrinsics.checkExpressionValueIsNotNull(str4, "k");
                dispatchMessage(str4, jSONObject);
            }
            this.v8MessageQueue.clear();
        }
        map = this.chromeMessageQueue;
        str2 = "chromeMessageQueue";
        Intrinsics.checkExpressionValueIsNotNull(map, str2);
        if (MapsKt.any(map)) {
            ChromePeerManager instanceOrNull = NetworkPeerManager.getInstanceOrNull();
            if (instanceOrNull != null) {
                if (instanceOrNull.hasRegisteredPeers()) {
                    Map map2 = this.chromeMessageQueue;
                    Intrinsics.checkExpressionValueIsNotNull(map2, str2);
                    for (Entry entry2 : map2.entrySet()) {
                        String str5 = (String) entry2.getKey();
                        JSONObject jSONObject2 = (JSONObject) entry2.getValue();
                        Logger logger2 = LoggerKt.getLogger();
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("Sending chrome ");
                        stringBuilder2.append(str5);
                        stringBuilder2.append(str3);
                        stringBuilder2.append(jSONObject2);
                        logger2.d(str, stringBuilder2.toString());
                        instanceOrNull.sendNotificationToPeers(str5, jSONObject2);
                    }
                    this.chromeMessageQueue.clear();
                }
            }
            dispatchMessage$default(this, Debugger.INSTANCE.getResume(), null, 2, null);
            this.chromeMessageQueue.clear();
        }
    }

    public void onResponse(@Nullable String str) {
        Logger logger = LoggerKt.getLogger();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onResponse ");
        stringBuilder.append(str);
        logger.d(TAG, stringBuilder.toString());
        V8Response v8Response = (V8Response) this.dtoMapper.convertValue(new JSONObject(str), V8Response.class);
        if (v8Response.isResponse()) {
            String str2;
            Object obj;
            Iterable iterable = this.pendingMessageQueue;
            Intrinsics.checkExpressionValueIsNotNull(iterable, "pendingMessageQueue");
            Iterator it = iterable.iterator();
            Object obj2;
            do {
                str2 = null;
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                PendingResponse pendingResponse = (PendingResponse) obj;
                if (pendingResponse.getPending()) {
                    int messageId = pendingResponse.getMessageId();
                    Integer num = v8Response.id;
                    if (num != null) {
                        if (messageId == num.intValue()) {
                            obj2 = 1;
                            continue;
                        }
                    }
                }
                obj2 = null;
                continue;
            } while (obj2 == null);
            PendingResponse pendingResponse2 = (PendingResponse) obj;
            if (pendingResponse2 != null) {
                str = v8Response.result;
                if (str != null) {
                    str2 = str.optString(l.c);
                }
                pendingResponse2.setResponse(str2);
                return;
            }
            return;
        }
        JSONObject jSONObject = v8Response.params;
        str = v8Response.method;
        if (Intrinsics.areEqual(str, Debugger.INSTANCE.getScriptParsed())) {
            handleScriptParsedEvent(jSONObject);
        } else if (Intrinsics.areEqual(str, Debugger.INSTANCE.getBreakpointResolved())) {
            handleBreakpointResolvedEvent(jSONObject, str);
        } else if (Intrinsics.areEqual(str, Debugger.INSTANCE.getPaused())) {
            handleDebuggerPausedEvent(jSONObject, str);
        } else if (Intrinsics.areEqual(str, Debugger.INSTANCE.getResumed()) != null) {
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
            dispatchMessage$default(this, Debugger.INSTANCE.getResume(), null, 2, null);
        } else if (jSONObject != null) {
            this.debuggerState = DebuggerState.Paused;
            jSONObject = MappersKt.replaceScriptId(jSONObject, this.v8ScriptMap);
            Map map = this.chromeMessageQueue;
            Intrinsics.checkExpressionValueIsNotNull(map, "chromeMessageQueue");
            map.put(str, jSONObject);
        }
    }

    private final void handleScriptParsedEvent(JSONObject jSONObject) {
        ScriptParsedEventRequest scriptParsedEventRequest = (ScriptParsedEventRequest) this.dtoMapper.convertValue(jSONObject, ScriptParsedEventRequest.class);
        if ((scriptParsedEventRequest.url.length() > 0 ? 1 : null) != null) {
            this.v8ScriptMap.put(scriptParsedEventRequest.scriptId, scriptParsedEventRequest.url);
        }
    }

    private final void handleBreakpointResolvedEvent(JSONObject jSONObject, String str) {
        BreakpointResolvedEvent breakpointResolvedEvent = (BreakpointResolvedEvent) this.dtoMapper.convertValue(jSONObject, BreakpointResolvedEvent.class);
        LocationResponse locationResponse = breakpointResolvedEvent.location;
        BreakpointResolvedEvent breakpointResolvedEvent2 = new BreakpointResolvedEvent();
        breakpointResolvedEvent2.breakpointId = breakpointResolvedEvent.breakpointId;
        jSONObject = new LocationResponse();
        Integer num = null;
        jSONObject.scriptId = (String) this.v8ScriptMap.get(locationResponse != null ? locationResponse.scriptId : null);
        jSONObject.lineNumber = locationResponse != null ? locationResponse.lineNumber : null;
        if (locationResponse != null) {
            num = locationResponse.columnNumber;
        }
        jSONObject.columnNumber = num;
        breakpointResolvedEvent2.location = jSONObject;
        jSONObject = this.chromeMessageQueue;
        Intrinsics.checkExpressionValueIsNotNull(jSONObject, "chromeMessageQueue");
        jSONObject.put(str, this.dtoMapper.convertValue(breakpointResolvedEvent2, JSONObject.class));
    }

    public static /* synthetic */ void sendMessage$default(V8Messenger v8Messenger, String str, JSONObject jSONObject, boolean z, int i, Object obj) {
        if ((i & 2) != null) {
            jSONObject = null;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        v8Messenger.sendMessage(str, jSONObject, z);
    }

    public final void sendMessage(@NotNull String str, @Nullable JSONObject jSONObject, boolean z) {
        Intrinsics.checkParameterIsNotNull(str, RED.MESSAGE);
        if (this.debuggerState == DebuggerState.Paused) {
            z = this.v8MessageQueue;
            Intrinsics.checkExpressionValueIsNotNull(z, "v8MessageQueue");
            z.put(str, jSONObject);
        } else if (!z) {
            dispatchMessage(str, jSONObject);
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
        int messageId;
        Iterable iterable = this.pendingMessageQueue;
        Intrinsics.checkExpressionValueIsNotNull(iterable, "pendingMessageQueue");
        for (Object next : iterable) {
            Object obj;
            PendingResponse pendingResponse = (PendingResponse) next;
            if (!Intrinsics.areEqual(pendingResponse.getMethod(), str) || pendingResponse.getPending()) {
                obj = null;
                continue;
            } else {
                obj = 1;
                continue;
            }
            if (obj != null) {
                break;
            }
        }
        Object next2 = null;
        PendingResponse pendingResponse2 = (PendingResponse) next2;
        if (pendingResponse2 != null) {
            pendingResponse2.setPending(true);
            messageId = pendingResponse2.getMessageId();
        } else {
            messageId = this.nextDispatchId.incrementAndGet();
        }
        str = new JSONObject().put("id", messageId).put(e.q, str).put("params", jSONObject);
        jSONObject = LoggerKt.getLogger();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("dispatching ");
        stringBuilder.append(str);
        jSONObject.d(TAG, stringBuilder.toString());
        jSONObject = getV8Inspector();
        if (jSONObject != null) {
            jSONObject.dispatchProtocolMessage(str.toString());
        }
    }
}
