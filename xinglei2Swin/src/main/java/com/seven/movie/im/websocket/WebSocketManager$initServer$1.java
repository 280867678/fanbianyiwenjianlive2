package com.seven.movie.im.websocket;

import java.net.URI;
import kotlin.Metadata;
import org.java_websocket.drafts.Draft_6455;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 4, 0})
final class WebSocketManager$initServer$1 implements Runnable {
    final /* synthetic */ WebSocketInfo $webSocketInfo;

    WebSocketManager$initServer$1(WebSocketInfo webSocketInfo) {
        this.$webSocketInfo = webSocketInfo;
    }

    public final void run() {
        if (WebSocketManager.INSTANCE.getSocketClient() == null) {
            WebSocketManager.INSTANCE.setSocketClient(new HSocketClient(URI.create(this.$webSocketInfo.getServerUri()), new Draft_6455(), null, this.$webSocketInfo.getConnectTimeout()));
        }
        HSocketClient socketClient = WebSocketManager.INSTANCE.getSocketClient();
        if (socketClient != null) {
            socketClient.setSocketListener(WebSocketManager.INSTANCE);
        }
        WebSocketManager.INSTANCE.connect();
    }
}
