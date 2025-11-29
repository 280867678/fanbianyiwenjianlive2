package com.alexii.j2v8debugger;

import com.facebook.stetho.inspector.jsonrpc.JsonRpcResult;
import com.facebook.stetho.json.annotation.JsonProperty;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0004\n\u0002\u0010\u0005R\u001b\u0010\u0006\u001a\u00020\u00078FX\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0006\u0010\bR\u0014\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/alexii/j2v8debugger/V8Response;", "Lcom/facebook/stetho/inspector/jsonrpc/JsonRpcResult;", "()V", "id", "", "Ljava/lang/Integer;", "isResponse", "", "()Z", "isResponse$delegate", "Lkotlin/Lazy;", "method", "", "params", "Lorg/json/JSONObject;", "result", "j2v8-debugger_release"}, k = 1, mv = {1, 1, 16})
public final class V8Response implements JsonRpcResult {
    @JsonProperty
    @Nullable
    @JvmField
    public Integer id;
    @NotNull
    private final Lazy isResponse$delegate = LazyKt.lazy(new V8Response$isResponse$2(this));
    @JsonProperty
    @Nullable
    @JvmField
    public String method;
    @JsonProperty
    @Nullable
    @JvmField
    public JSONObject params;
    @JsonProperty
    @Nullable
    @JvmField
    public JSONObject result;

    public final boolean isResponse() {
        return ((Boolean) this.isResponse$delegate.getValue()).booleanValue();
    }
}
