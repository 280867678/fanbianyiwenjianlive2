package com.alexii.j2v8debugger;

import com.alexii.j2v8debugger.utils.LoggerKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m104d2 = {"<anonymous>", "Lcom/alexii/j2v8debugger/GetScriptSourceResponse;", "invoke"}, m103k = 3, m102mv = {1, 1, 16})
/* loaded from: classes.dex */
final class Debugger$getScriptSource$1 extends Lambda implements Function0<GetScriptSourceResponse> {
    final /* synthetic */ JSONObject $params;
    final /* synthetic */ Debugger this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Debugger$getScriptSource$1(Debugger debugger, JSONObject jSONObject) {
        super(0);
        this.this$0 = debugger;
        this.$params = jSONObject;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final GetScriptSourceResponse invoke() {
        ScriptSourceProvider scriptSourceProvider;
        try {
            scriptSourceProvider = this.this$0.scriptSourceProvider;
            String str = ((GetScriptSourceRequest) this.this$0.getDtoMapper().convertValue(this.$params, GetScriptSourceRequest.class)).scriptId;
            if (str == null) {
                Intrinsics.throwNpe();
            }
            return new GetScriptSourceResponse(scriptSourceProvider.getSource(str));
        } catch (Exception e) {
            return new GetScriptSourceResponse(LoggerKt.getLogger().getStackTraceString(e));
        }
    }
}
