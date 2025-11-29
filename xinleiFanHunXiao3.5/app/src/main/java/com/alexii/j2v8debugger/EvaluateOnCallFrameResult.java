package com.alexii.j2v8debugger;

import com.alipay.sdk.util.C1050l;
import com.facebook.stetho.inspector.jsonrpc.JsonRpcResult;
import com.facebook.stetho.json.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004R\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0005"}, m104d2 = {"Lcom/alexii/j2v8debugger/EvaluateOnCallFrameResult;", "Lcom/facebook/stetho/inspector/jsonrpc/JsonRpcResult;", C1050l.f661c, "Lorg/json/JSONObject;", "(Lorg/json/JSONObject;)V", "j2v8-debugger_release"}, m103k = 1, m102mv = {1, 1, 16})
/* loaded from: classes.dex */
public final class EvaluateOnCallFrameResult implements JsonRpcResult {
    @JvmField
    @JsonProperty
    @Nullable
    public final JSONObject result;

    public EvaluateOnCallFrameResult() {
        this(null, 1, null);
    }

    public EvaluateOnCallFrameResult(@Nullable JSONObject jSONObject) {
        this.result = jSONObject;
    }

    public /* synthetic */ EvaluateOnCallFrameResult(JSONObject jSONObject, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : jSONObject);
    }
}
