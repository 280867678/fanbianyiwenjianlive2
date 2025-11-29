package com.seven.movie.p084im.websocket;

import com.seven.movie.commonsdk.core.EventBusHub;
import java.net.URI;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import org.java_websocket.client.WebSocketClient;
import org.java_websocket.drafts.Draft;
import org.java_websocket.handshake.ServerHandshake;
import org.jetbrains.annotations.Nullable;
import timber.log.Timber;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004B\u001b\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B+\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0018\u0010\b\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\t¢\u0006\u0002\u0010\u000bB5\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0018\u0010\b\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\t¢\u0006\u0002\u0010\fB=\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0018\u0010\b\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\t\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0002\u0010\u000fJ\"\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u000e2\b\u0010\u001f\u001a\u0004\u0018\u00010\n2\u0006\u0010 \u001a\u00020\u0011H\u0016J\u0012\u0010!\u001a\u00020\u001d2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\u0012\u0010$\u001a\u00020\u001d2\b\u0010%\u001a\u0004\u0018\u00010\nH\u0016J\u0012\u0010&\u001a\u00020\u001d2\b\u0010'\u001a\u0004\u0018\u00010(H\u0016R\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006)"}, m104d2 = {"Lcom/seven/movie/im/websocket/HSocketClient;", "Lorg/java_websocket/client/WebSocketClient;", "serverUri", "Ljava/net/URI;", "(Ljava/net/URI;)V", "protocolDraft", "Lorg/java_websocket/drafts/Draft;", "(Ljava/net/URI;Lorg/java_websocket/drafts/Draft;)V", "httpHeaders", "", "", "(Ljava/net/URI;Ljava/util/Map;)V", "(Ljava/net/URI;Lorg/java_websocket/drafts/Draft;Ljava/util/Map;)V", "connectTimeout", "", "(Ljava/net/URI;Lorg/java_websocket/drafts/Draft;Ljava/util/Map;I)V", "nowReconnect", "", "getNowReconnect", "()Z", "setNowReconnect", "(Z)V", "socketListener", "Lcom/seven/movie/im/websocket/HSocketListener;", "getSocketListener", "()Lcom/seven/movie/im/websocket/HSocketListener;", "setSocketListener", "(Lcom/seven/movie/im/websocket/HSocketListener;)V", "onClose", "", "code", "reason", "remote", "onError", "ex", "Ljava/lang/Exception;", "onMessage", EventBusHub.RED.MESSAGE, "onOpen", "handshakedata", "Lorg/java_websocket/handshake/ServerHandshake;", "module_im_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.im.websocket.HSocketClient */
/* loaded from: classes13.dex */
public final class HSocketClient extends WebSocketClient {
    private boolean nowReconnect;
    @Nullable
    private HSocketListener socketListener;

    @Nullable
    public final HSocketListener getSocketListener() {
        return this.socketListener;
    }

    public final void setSocketListener(@Nullable HSocketListener hSocketListener) {
        this.socketListener = hSocketListener;
    }

    public final boolean getNowReconnect() {
        return this.nowReconnect;
    }

    public final void setNowReconnect(boolean z) {
        this.nowReconnect = z;
    }

    public HSocketClient(@Nullable URI uri) {
        super(uri);
    }

    public HSocketClient(@Nullable URI uri, @Nullable Draft draft) {
        super(uri, draft);
    }

    public HSocketClient(@Nullable URI uri, @Nullable Map<String, String> map) {
        super(uri, map);
    }

    public HSocketClient(@Nullable URI uri, @Nullable Draft draft, @Nullable Map<String, String> map) {
        super(uri, draft, map);
    }

    public HSocketClient(@Nullable URI uri, @Nullable Draft draft, @Nullable Map<String, String> map, int i) {
        super(uri, draft, map, i);
    }

    @Override // org.java_websocket.client.WebSocketClient
    public void onOpen(@Nullable ServerHandshake serverHandshake) {
        Timber.tag("WebSocket").mo18i("onOpen", new Object[0]);
        if (this.nowReconnect) {
            HSocketListener hSocketListener = this.socketListener;
            if (hSocketListener != null) {
                hSocketListener.onReconnect();
            }
            this.nowReconnect = false;
            Timber.tag("WebSocket").mo18i("reconnect success.", new Object[0]);
            return;
        }
        HSocketListener hSocketListener2 = this.socketListener;
        if (hSocketListener2 != null) {
            hSocketListener2.onConnect();
        }
    }

    @Override // org.java_websocket.client.WebSocketClient
    public void onClose(int i, @Nullable String str, boolean z) {
        Timber.Tree tag = Timber.tag("WebSocket");
        tag.mo18i("onClose, code:" + i + " , reason:" + str + ", remote:" + z, new Object[0]);
        HSocketListener hSocketListener = this.socketListener;
        if (hSocketListener != null) {
            hSocketListener.onError(i, str);
        }
    }

    @Override // org.java_websocket.client.WebSocketClient
    public void onMessage(@Nullable String str) {
        Timber.Tree tag = Timber.tag("WebSocket");
        tag.mo18i("onMessage, message:" + str, new Object[0]);
        HSocketListener hSocketListener = this.socketListener;
        if (hSocketListener != null) {
            hSocketListener.onMessage(str);
        }
    }

    @Override // org.java_websocket.client.WebSocketClient
    public void onError(@Nullable Exception exc) {
        Unit unit;
        Timber.Tree tag = Timber.tag("WebSocket");
        StringBuilder sb = new StringBuilder();
        sb.append("onError, ");
        String str = null;
        if (exc != null) {
            exc.printStackTrace();
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        sb.append(unit);
        tag.mo18i(sb.toString(), new Object[0]);
        HSocketListener hSocketListener = this.socketListener;
        if (hSocketListener != null) {
            if (exc != null) {
                str = exc.getMessage();
            }
            hSocketListener.onError(102, str);
        }
    }
}
