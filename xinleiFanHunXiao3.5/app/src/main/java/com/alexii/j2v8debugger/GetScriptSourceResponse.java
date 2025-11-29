package com.alexii.j2v8debugger;

import com.facebook.stetho.inspector.jsonrpc.JsonRpcResult;
import com.facebook.stetho.json.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0005"}, m104d2 = {"Lcom/alexii/j2v8debugger/GetScriptSourceResponse;", "Lcom/facebook/stetho/inspector/jsonrpc/JsonRpcResult;", "scriptSource", "", "(Ljava/lang/String;)V", "j2v8-debugger_release"}, m103k = 1, m102mv = {1, 1, 16})
/* loaded from: classes.dex */
public final class GetScriptSourceResponse implements JsonRpcResult {
    @JvmField
    @JsonProperty
    @NotNull
    public final String scriptSource;

    public GetScriptSourceResponse(@NotNull String scriptSource) {
        Intrinsics.checkParameterIsNotNull(scriptSource, "scriptSource");
        this.scriptSource = scriptSource;
    }
}
