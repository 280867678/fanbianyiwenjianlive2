package com.alexii.j2v8debugger;

import com.facebook.stetho.inspector.jsonrpc.DisconnectReceiver;
import com.facebook.stetho.inspector.jsonrpc.JsonRpcPeer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m104d2 = {"<anonymous>", "", "invoke"}, m103k = 3, m102mv = {1, 1, 16})
/* loaded from: classes.dex */
final class Debugger$enable$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ JsonRpcPeer $peer;
    final /* synthetic */ Debugger this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Debugger$enable$1(Debugger debugger, JsonRpcPeer jsonRpcPeer) {
        super(0);
        this.this$0 = debugger;
        this.$peer = jsonRpcPeer;
    }

    @Override // kotlin.jvm.functions.Function0
    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final void invoke2() {
        this.this$0.connectedPeer = this.$peer;
        this.this$0.onScriptsChanged$j2v8_debugger_release();
        JsonRpcPeer jsonRpcPeer = this.$peer;
        final C08671 r1 = new C08671(this.this$0);
        jsonRpcPeer.registerDisconnectReceiver(new DisconnectReceiver() { // from class: com.alexii.j2v8debugger.Debugger$sam$com_facebook_stetho_inspector_jsonrpc_DisconnectReceiver$0
            @Override // com.facebook.stetho.inspector.jsonrpc.DisconnectReceiver
            public final /* synthetic */ void onDisconnect() {
                Intrinsics.checkExpressionValueIsNotNull(Function0.this.invoke(), "invoke(...)");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001¢\u0006\u0002\b\u0002"}, m104d2 = {"<anonymous>", "", "invoke"}, m103k = 3, m102mv = {1, 1, 16})
    /* renamed from: com.alexii.j2v8debugger.Debugger$enable$1$1 */
    /* loaded from: classes.dex */
    public static final /* synthetic */ class C08671 extends FunctionReference implements Function0<Unit> {
        C08671(Debugger debugger) {
            super(0, debugger);
        }

        @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.KCallable
        public final String getName() {
            return "onDisconnect";
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.getOrCreateKotlinClass(Debugger.class);
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "onDisconnect()V";
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: invoke  reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((Debugger) this.receiver).onDisconnect();
        }
    }
}
