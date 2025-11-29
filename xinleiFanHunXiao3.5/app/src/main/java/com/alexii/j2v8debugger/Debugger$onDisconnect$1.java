package com.alexii.j2v8debugger;

import com.alexii.j2v8debugger.Protocol;
import com.facebook.stetho.inspector.jsonrpc.JsonRpcPeer;
import com.facebook.stetho.inspector.network.NetworkPeerManager;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m104d2 = {"<anonymous>", "", "invoke", "()Lkotlin/Unit;"}, m103k = 3, m102mv = {1, 1, 16})
/* loaded from: classes.dex */
public final class Debugger$onDisconnect$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Debugger this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Debugger$onDisconnect$1(Debugger debugger) {
        super(0);
        this.this$0 = debugger;
    }

    @Override // kotlin.jvm.functions.Function0
    @Nullable
    public final Unit invoke() {
        List<String> list;
        List list2;
        V8Messenger v8Messenger;
        JsonRpcPeer jsonRpcPeer;
        ExecutorService executorService;
        list = this.this$0.breakpointsAdded;
        for (final String str : list) {
            executorService = this.this$0.v8Executor;
            if (executorService != null) {
                executorService.execute(new Runnable() { // from class: com.alexii.j2v8debugger.Debugger$onDisconnect$1$$special$$inlined$forEach$lambda$1
                    @Override // java.lang.Runnable
                    public final void run() {
                        V8Messenger v8Messenger2;
                        v8Messenger2 = this.this$0.v8Messenger;
                        if (v8Messenger2 != null) {
                            V8Messenger.sendMessage$default(v8Messenger2, Protocol.Debugger.INSTANCE.getRemoveBreakpoint(), new JSONObject().put("breakpointId", str), false, 4, null);
                        }
                    }
                });
            }
        }
        list2 = this.this$0.breakpointsAdded;
        list2.clear();
        NetworkPeerManager instanceOrNull = NetworkPeerManager.getInstanceOrNull();
        if (instanceOrNull != null) {
            jsonRpcPeer = this.this$0.connectedPeer;
            instanceOrNull.removePeer(jsonRpcPeer);
        }
        this.this$0.connectedPeer = null;
        v8Messenger = this.this$0.v8Messenger;
        if (v8Messenger == null) {
            return null;
        }
        v8Messenger.setDebuggerConnected(false);
        return Unit.INSTANCE;
    }
}
