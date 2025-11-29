package com.alexii.j2v8debugger;

import com.facebook.stetho.inspector.helper.ChromePeerManager;
import com.facebook.stetho.inspector.network.NetworkPeerManager;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Lkotlin/Unit;"}, k = 3, mv = {1, 1, 16})
final class Debugger$onDisconnect$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Debugger this$0;

    Debugger$onDisconnect$1(Debugger debugger) {
        this.this$0 = debugger;
        super(0);
    }

    @Nullable
    public final Unit invoke() {
        for (String str : this.this$0.breakpointsAdded) {
            ExecutorService access$getV8Executor$p = this.this$0.v8Executor;
            if (access$getV8Executor$p != null) {
                access$getV8Executor$p.execute(new Debugger$onDisconnect$1$$special$$inlined$forEach$lambda$1(str, this));
            }
        }
        this.this$0.breakpointsAdded.clear();
        ChromePeerManager instanceOrNull = NetworkPeerManager.getInstanceOrNull();
        if (instanceOrNull != null) {
            instanceOrNull.removePeer(this.this$0.connectedPeer);
        }
        this.this$0.connectedPeer = null;
        V8Messenger access$getV8Messenger$p = this.this$0.v8Messenger;
        if (access$getV8Messenger$p == null) {
            return null;
        }
        access$getV8Messenger$p.setDebuggerConnected(false);
        return Unit.INSTANCE;
    }
}
