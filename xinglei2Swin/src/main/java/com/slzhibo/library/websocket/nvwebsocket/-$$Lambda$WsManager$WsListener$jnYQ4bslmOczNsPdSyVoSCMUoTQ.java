package com.slzhibo.library.websocket.nvwebsocket;

import io.reactivex.functions.Consumer;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$WsManager$WsListener$jnYQ4bslmOczNsPdSyVoSCMUoTQ implements Consumer {
    private final /* synthetic */ WsListener f$0;

    public /* synthetic */ -$$Lambda$WsManager$WsListener$jnYQ4bslmOczNsPdSyVoSCMUoTQ(WsListener wsListener) {
        this.f$0 = wsListener;
    }

    public final void accept(Object obj) {
        this.f$0.lambda$onDisconnected$1$WsManager$WsListener((Long) obj);
    }
}
