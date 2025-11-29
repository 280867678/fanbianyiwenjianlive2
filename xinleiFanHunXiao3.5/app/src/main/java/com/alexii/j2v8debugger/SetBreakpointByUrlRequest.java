package com.alexii.j2v8debugger;

import com.facebook.stetho.inspector.jsonrpc.JsonRpcResult;
import com.facebook.stetho.json.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010\u0005R\u0013\u0010\t\u001a\u0004\u0018\u00010\u00078F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, m104d2 = {"Lcom/alexii/j2v8debugger/SetBreakpointByUrlRequest;", "Lcom/facebook/stetho/inspector/jsonrpc/JsonRpcResult;", "()V", "columnNumber", "", "Ljava/lang/Integer;", "condition", "", "lineNumber", "scriptId", "getScriptId", "()Ljava/lang/String;", "url", "j2v8-debugger_release"}, m103k = 1, m102mv = {1, 1, 16})
/* loaded from: classes.dex */
public final class SetBreakpointByUrlRequest implements JsonRpcResult {
    @JvmField
    @JsonProperty
    @Nullable
    public Integer columnNumber;
    @JvmField
    @JsonProperty
    @Nullable
    public String condition;
    @JvmField
    @JsonProperty
    @Nullable
    public Integer lineNumber;
    @JvmField
    @JsonProperty
    @Nullable
    public String url;

    @Nullable
    public final String getScriptId() {
        String urlToScriptId;
        urlToScriptId = MappersKt.urlToScriptId(this.url);
        return urlToScriptId;
    }
}
