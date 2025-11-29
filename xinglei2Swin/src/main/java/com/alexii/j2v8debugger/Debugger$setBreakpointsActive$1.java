package com.alexii.j2v8debugger;

import com.alexii.j2v8debugger.Protocol.Debugger;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Lkotlin/Unit;"}, k = 3, mv = {1, 1, 16})
final class Debugger$setBreakpointsActive$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ JSONObject $params;
    final /* synthetic */ Debugger this$0;

    Debugger$setBreakpointsActive$1(Debugger debugger, JSONObject jSONObject) {
        this.this$0 = debugger;
        this.$params = jSONObject;
        super(0);
    }

    @Nullable
    public final Unit invoke() {
        ExecutorService access$getV8Executor$p = this.this$0.v8Executor;
        if (access$getV8Executor$p == null) {
            return null;
        }
        access$getV8Executor$p.execute(new Runnable() {
            public final void run() {
                V8Messenger access$getV8Messenger$p = this.this$0.v8Messenger;
                if (access$getV8Messenger$p != null) {
                    V8Messenger.sendMessage$default(access$getV8Messenger$p, Debugger.INSTANCE.getSetBreakpointsActive(), this.$params, false, 4, null);
                }
            }
        });
        return Unit.INSTANCE;
    }
}
