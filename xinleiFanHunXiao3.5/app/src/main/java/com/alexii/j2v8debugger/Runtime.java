package com.alexii.j2v8debugger;

import com.alexii.j2v8debugger.Protocol;
import com.alipay.sdk.util.C1050l;
import com.facebook.stetho.inspector.console.RuntimeReplFactory;
import com.facebook.stetho.inspector.jsonrpc.JsonRpcPeer;
import com.facebook.stetho.inspector.jsonrpc.JsonRpcResult;
import com.facebook.stetho.inspector.protocol.ChromeDevtoolsDomain;
import com.facebook.stetho.inspector.protocol.ChromeDevtoolsMethod;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u001e\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0007J\u001c\u0010\u000f\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0007J\u001c\u0010\u0010\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0007J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\bJ\u001c\u0010\u0013\u001a\u00020\u00122\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0007J\u001c\u0010\u0014\u001a\u00020\u00122\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0007R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, m104d2 = {"Lcom/alexii/j2v8debugger/Runtime;", "Lcom/facebook/stetho/inspector/protocol/ChromeDevtoolsDomain;", "replFactory", "Lcom/facebook/stetho/inspector/console/RuntimeReplFactory;", "(Lcom/facebook/stetho/inspector/console/RuntimeReplFactory;)V", "adaptee", "Lcom/facebook/stetho/inspector/protocol/module/Runtime;", "v8Messenger", "Lcom/alexii/j2v8debugger/V8Messenger;", "callFunctionOn", "Lcom/facebook/stetho/inspector/jsonrpc/JsonRpcResult;", "peer", "Lcom/facebook/stetho/inspector/jsonrpc/JsonRpcPeer;", "params", "Lorg/json/JSONObject;", "evaluate", "getProperties", "initialize", "", "releaseObject", "releaseObjectGroup", "j2v8-debugger_release"}, m103k = 1, m102mv = {1, 1, 16})
/* loaded from: classes.dex */
public final class Runtime implements ChromeDevtoolsDomain {
    private final com.facebook.stetho.inspector.protocol.module.Runtime adaptee;
    private V8Messenger v8Messenger;

    public Runtime(@Nullable RuntimeReplFactory runtimeReplFactory) {
        this.adaptee = new com.facebook.stetho.inspector.protocol.module.Runtime(runtimeReplFactory);
    }

    public final void initialize(@NotNull V8Messenger v8Messenger) {
        Intrinsics.checkParameterIsNotNull(v8Messenger, "v8Messenger");
        this.v8Messenger = v8Messenger;
    }

    @ChromeDevtoolsMethod
    @NotNull
    public final JsonRpcResult getProperties(@Nullable JsonRpcPeer jsonRpcPeer, @Nullable JSONObject jSONObject) {
        String getProperties = Protocol.Runtime.INSTANCE.getGetProperties();
        V8Messenger v8Messenger = this.v8Messenger;
        JSONObject put = new GetPropertiesResult().put(C1050l.f661c, new JSONArray(v8Messenger != null ? v8Messenger.getV8Result(getProperties, jSONObject) : null));
        if (put != null) {
            return (JsonRpcResult) put;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.facebook.stetho.inspector.jsonrpc.JsonRpcResult");
    }

    @ChromeDevtoolsMethod
    public final void releaseObject(@Nullable JsonRpcPeer jsonRpcPeer, @Nullable JSONObject jSONObject) {
        this.adaptee.releaseObject(jsonRpcPeer, jSONObject);
    }

    @ChromeDevtoolsMethod
    public final void releaseObjectGroup(@Nullable JsonRpcPeer jsonRpcPeer, @Nullable JSONObject jSONObject) {
        this.adaptee.releaseObjectGroup(jsonRpcPeer, jSONObject);
    }

    @ChromeDevtoolsMethod
    @Nullable
    public final JsonRpcResult callFunctionOn(@Nullable JsonRpcPeer jsonRpcPeer, @Nullable JSONObject jSONObject) {
        return this.adaptee.callFunctionOn(jsonRpcPeer, jSONObject);
    }

    @ChromeDevtoolsMethod
    @NotNull
    public final JsonRpcResult evaluate(@Nullable JsonRpcPeer jsonRpcPeer, @Nullable JSONObject jSONObject) {
        JsonRpcResult evaluate = this.adaptee.evaluate(jsonRpcPeer, jSONObject);
        Intrinsics.checkExpressionValueIsNotNull(evaluate, "adaptee.evaluate(peer, params)");
        return evaluate;
    }
}
