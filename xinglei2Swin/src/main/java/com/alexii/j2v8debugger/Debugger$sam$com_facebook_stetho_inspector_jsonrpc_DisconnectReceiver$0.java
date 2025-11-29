package com.alexii.j2v8debugger;

import com.facebook.stetho.inspector.jsonrpc.DisconnectReceiver;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
final class Debugger$sam$com_facebook_stetho_inspector_jsonrpc_DisconnectReceiver$0 implements DisconnectReceiver {
    private final /* synthetic */ Function0 function;

    Debugger$sam$com_facebook_stetho_inspector_jsonrpc_DisconnectReceiver$0(Function0 function0) {
        this.function = function0;
    }

    public final /* synthetic */ void onDisconnect() {
        Intrinsics.checkExpressionValueIsNotNull(this.function.invoke(), "invoke(...)");
    }
}
