package com.alexii.j2v8debugger;

import com.alexii.j2v8debugger.Protocol.Debugger;
import kotlin.Metadata;
import org.json.JSONObject;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "com/alexii/j2v8debugger/Debugger$onDisconnect$1$1$1"}, k = 3, mv = {1, 1, 16})
final class Debugger$onDisconnect$1$$special$$inlined$forEach$lambda$1 implements Runnable {
    final /* synthetic */ String $breakpointId;
    final /* synthetic */ Debugger$onDisconnect$1 this$0;

    Debugger$onDisconnect$1$$special$$inlined$forEach$lambda$1(String str, Debugger$onDisconnect$1 debugger$onDisconnect$1) {
        this.$breakpointId = str;
        this.this$0 = debugger$onDisconnect$1;
    }

    public final void run() {
        V8Messenger access$getV8Messenger$p = this.this$0.this$0.v8Messenger;
        if (access$getV8Messenger$p != null) {
            V8Messenger.sendMessage$default(access$getV8Messenger$p, Debugger.INSTANCE.getRemoveBreakpoint(), new JSONObject().put("breakpointId", this.$breakpointId), false, 4, null);
        }
    }
}
