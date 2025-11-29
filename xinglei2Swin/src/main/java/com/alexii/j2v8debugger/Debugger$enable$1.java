package com.alexii.j2v8debugger;

import com.facebook.stetho.inspector.jsonrpc.JsonRpcPeer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
final class Debugger$enable$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ JsonRpcPeer $peer;
    final /* synthetic */ Debugger this$0;

    Debugger$enable$1(Debugger debugger, JsonRpcPeer jsonRpcPeer) {
        this.this$0 = debugger;
        this.$peer = jsonRpcPeer;
        super(0);
    }

    public final void invoke() {
        this.this$0.connectedPeer = this.$peer;
        this.this$0.onScriptsChanged$j2v8_debugger_release();
        this.$peer.registerDisconnectReceiver(new Debugger$sam$com_facebook_stetho_inspector_jsonrpc_DisconnectReceiver$0(new Function0<Unit>(this.this$0) {
            public final String getName() {
                return "onDisconnect";
            }

            public final KDeclarationContainer getOwner() {
                return Reflection.getOrCreateKotlinClass(Debugger.class);
            }

            public final String getSignature() {
                return "onDisconnect()V";
            }

            public final void invoke() {
                ((Debugger) this.receiver).onDisconnect();
            }
        }));
    }
}
