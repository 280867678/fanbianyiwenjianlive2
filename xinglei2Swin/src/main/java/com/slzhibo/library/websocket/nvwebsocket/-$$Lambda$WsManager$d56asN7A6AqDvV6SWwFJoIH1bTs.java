package com.slzhibo.library.websocket.nvwebsocket;

import io.reactivex.functions.Consumer;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$WsManager$d56asN7A6AqDvV6SWwFJoIH1bTs implements Consumer {
    private final /* synthetic */ WsManager f$0;

    public /* synthetic */ -$$Lambda$WsManager$d56asN7A6AqDvV6SWwFJoIH1bTs(WsManager wsManager) {
        this.f$0 = wsManager;
    }

    public final void accept(Object obj) {
        this.f$0.lambda$reconnect$1$WsManager((Long) obj);
    }
}
