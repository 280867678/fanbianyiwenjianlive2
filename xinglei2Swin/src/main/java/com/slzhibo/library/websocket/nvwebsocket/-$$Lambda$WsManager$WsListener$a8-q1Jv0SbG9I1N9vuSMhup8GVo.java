package com.slzhibo.library.websocket.nvwebsocket;

import io.reactivex.functions.Consumer;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$WsManager$WsListener$a8-q1Jv0SbG9I1N9vuSMhup8GVo implements Consumer {
    private final /* synthetic */ WsListener f$0;

    public /* synthetic */ -$$Lambda$WsManager$WsListener$a8-q1Jv0SbG9I1N9vuSMhup8GVo(WsListener wsListener) {
        this.f$0 = wsListener;
    }

    public final void accept(Object obj) {
        this.f$0.lambda$onConnectError$0$WsManager$WsListener((Long) obj);
    }
}
