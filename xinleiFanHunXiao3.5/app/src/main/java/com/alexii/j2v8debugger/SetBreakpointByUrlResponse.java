package com.alexii.j2v8debugger;

import com.facebook.stetho.inspector.jsonrpc.JsonRpcResult;
import com.facebook.stetho.json.annotation.JsonProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0010\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, m104d2 = {"Lcom/alexii/j2v8debugger/SetBreakpointByUrlResponse;", "Lcom/facebook/stetho/inspector/jsonrpc/JsonRpcResult;", "request", "Lcom/alexii/j2v8debugger/SetBreakpointByUrlRequest;", "(Lcom/alexii/j2v8debugger/SetBreakpointByUrlRequest;)V", "breakpointId", "", "locations", "", "Lcom/alexii/j2v8debugger/Location;", "j2v8-debugger_release"}, m103k = 1, m102mv = {1, 1, 16})
/* loaded from: classes.dex */
public final class SetBreakpointByUrlResponse implements JsonRpcResult {
    @JvmField
    @JsonProperty
    @NotNull
    public final String breakpointId;
    @JvmField
    @JsonProperty
    @NotNull
    public final List<Location> locations;

    public SetBreakpointByUrlResponse(@NotNull SetBreakpointByUrlRequest request) {
        List<Location> listOf;
        Intrinsics.checkParameterIsNotNull(request, "request");
        this.breakpointId = "1:" + request.lineNumber + ':' + request.columnNumber + ':' + request.getScriptId();
        String scriptId = request.getScriptId();
        if (scriptId == null) {
            Intrinsics.throwNpe();
        }
        Integer num = request.lineNumber;
        if (num == null) {
            Intrinsics.throwNpe();
        }
        int intValue = num.intValue();
        Integer num2 = request.columnNumber;
        if (num2 == null) {
            Intrinsics.throwNpe();
        }
        listOf = CollectionsKt__CollectionsJVMKt.listOf(new Location(scriptId, intValue, num2.intValue()));
        this.locations = listOf;
    }
}
