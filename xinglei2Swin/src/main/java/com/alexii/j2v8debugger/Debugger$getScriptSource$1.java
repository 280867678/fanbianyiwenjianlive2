package com.alexii.j2v8debugger;

import com.alexii.j2v8debugger.utils.LoggerKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/alexii/j2v8debugger/GetScriptSourceResponse;", "invoke"}, k = 3, mv = {1, 1, 16})
final class Debugger$getScriptSource$1 extends Lambda implements Function0<GetScriptSourceResponse> {
    final /* synthetic */ JSONObject $params;
    final /* synthetic */ Debugger this$0;

    Debugger$getScriptSource$1(Debugger debugger, JSONObject jSONObject) {
        this.this$0 = debugger;
        this.$params = jSONObject;
        super(0);
    }

    @NotNull
    public final GetScriptSourceResponse invoke() {
        try {
            GetScriptSourceRequest getScriptSourceRequest = (GetScriptSourceRequest) this.this$0.getDtoMapper().convertValue(this.$params, GetScriptSourceRequest.class);
            ScriptSourceProvider access$getScriptSourceProvider$p = this.this$0.scriptSourceProvider;
            String str = getScriptSourceRequest.scriptId;
            if (str == null) {
                Intrinsics.throwNpe();
            }
            return new GetScriptSourceResponse(access$getScriptSourceProvider$p.getSource(str));
        } catch (Throwable e) {
            return new GetScriptSourceResponse(LoggerKt.getLogger().getStackTraceString(e));
        }
    }
}
