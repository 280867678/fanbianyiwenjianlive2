package com.seven.movie.im.websocket;

import kotlin.Metadata;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class WebSocketManager$connect$1 implements Runnable {
    public static final WebSocketManager$connect$1 INSTANCE = new WebSocketManager$connect$1();

    WebSocketManager$connect$1() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        WebSocketManager.INSTANCE.heartBeatRate();
    }
}
