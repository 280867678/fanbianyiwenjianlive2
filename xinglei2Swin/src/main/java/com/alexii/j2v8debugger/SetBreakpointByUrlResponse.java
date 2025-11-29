package com.alexii.j2v8debugger;

import com.facebook.stetho.inspector.jsonrpc.JsonRpcResult;
import com.facebook.stetho.json.annotation.JsonProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0010\u0010\u0005\u001a\u00020\u00068\u0006X\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006X\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/alexii/j2v8debugger/SetBreakpointByUrlResponse;", "Lcom/facebook/stetho/inspector/jsonrpc/JsonRpcResult;", "request", "Lcom/alexii/j2v8debugger/SetBreakpointByUrlRequest;", "(Lcom/alexii/j2v8debugger/SetBreakpointByUrlRequest;)V", "breakpointId", "", "locations", "", "Lcom/alexii/j2v8debugger/Location;", "j2v8-debugger_release"}, k = 1, mv = {1, 1, 16})
public final class SetBreakpointByUrlResponse implements JsonRpcResult {
    @JsonProperty
    @NotNull
    @JvmField
    public final String breakpointId;
    @JsonProperty
    @NotNull
    @JvmField
    public final List<Location> locations;

    public SetBreakpointByUrlResponse(@NotNull SetBreakpointByUrlRequest setBreakpointByUrlRequest) {
        Intrinsics.checkParameterIsNotNull(setBreakpointByUrlRequest, "request");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("1:");
        stringBuilder.append(setBreakpointByUrlRequest.lineNumber);
        stringBuilder.append(':');
        stringBuilder.append(setBreakpointByUrlRequest.columnNumber);
        stringBuilder.append(':');
        stringBuilder.append(setBreakpointByUrlRequest.getScriptId());
        this.breakpointId = stringBuilder.toString();
        String scriptId = setBreakpointByUrlRequest.getScriptId();
        if (scriptId == null) {
            Intrinsics.throwNpe();
        }
        Integer num = setBreakpointByUrlRequest.lineNumber;
        if (num == null) {
            Intrinsics.throwNpe();
        }
        int intValue = num.intValue();
        setBreakpointByUrlRequest = setBreakpointByUrlRequest.columnNumber;
        if (setBreakpointByUrlRequest == null) {
            Intrinsics.throwNpe();
        }
        this.locations = CollectionsKt.listOf(new Location(scriptId, intValue, setBreakpointByUrlRequest.intValue()));
    }
}
