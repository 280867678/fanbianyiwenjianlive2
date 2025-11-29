package com.alexii.j2v8debugger;

import com.alipay.sdk.packet.AbstractC1022e;
import com.alipay.sdk.util.C1050l;
import com.facebook.stetho.inspector.jsonrpc.JsonRpcResult;
import com.facebook.stetho.json.annotation.JsonProperty;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010\u0005R\u001b\u0010\u0006\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0006\u0010\bR\u0014\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m104d2 = {"Lcom/alexii/j2v8debugger/V8Response;", "Lcom/facebook/stetho/inspector/jsonrpc/JsonRpcResult;", "()V", "id", "", "Ljava/lang/Integer;", "isResponse", "", "()Z", "isResponse$delegate", "Lkotlin/Lazy;", AbstractC1022e.f549q, "", "params", "Lorg/json/JSONObject;", C1050l.f661c, "j2v8-debugger_release"}, m103k = 1, m102mv = {1, 1, 16})
/* loaded from: classes.dex */
public final class V8Response implements JsonRpcResult {
    @JvmField
    @JsonProperty
    @Nullable

    /* renamed from: id */
    public Integer f87id;
    @NotNull
    private final Lazy isResponse$delegate;
    @JvmField
    @JsonProperty
    @Nullable
    public String method;
    @JvmField
    @JsonProperty
    @Nullable
    public JSONObject params;
    @JvmField
    @JsonProperty
    @Nullable
    public JSONObject result;

    public final boolean isResponse() {
        return ((Boolean) this.isResponse$delegate.getValue()).booleanValue();
    }

    public V8Response() {
        Lazy lazy;
        lazy = LazyKt__LazyJVMKt.lazy(new V8Response$isResponse$2(this));
        this.isResponse$delegate = lazy;
    }
}
