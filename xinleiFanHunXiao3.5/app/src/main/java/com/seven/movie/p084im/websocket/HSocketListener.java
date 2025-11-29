package com.seven.movie.p084im.websocket;

import com.seven.movie.commonsdk.core.EventBusHub;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\bf\u0018\u0000 \f2\u00020\u0001:\u0001\fJ\b\u0010\u0002\u001a\u00020\u0003H&J\u001a\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH&J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\bH&J\b\u0010\u000b\u001a\u00020\u0003H&¨\u0006\r"}, m104d2 = {"Lcom/seven/movie/im/websocket/HSocketListener;", "", "onConnect", "", "onError", "errorCode", "", "errorMsg", "", "onMessage", EventBusHub.RED.MESSAGE, "onReconnect", "Companion", "module_im_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.im.websocket.HSocketListener */
/* loaded from: classes13.dex */
public interface HSocketListener {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final int ERROR_CONNECTED_CLOSE = 100;
    public static final int ERROR_CONNECT_FAIL = 99;
    public static final int ERROR_CONNECT_PIP = 102;
    @NotNull
    public static final String ERROR_MESSAGE_CONNECTED_CLOSE = "连接关闭";
    @NotNull
    public static final String ERROR_MESSAGE_CONNECT_FAIL = "连接错误";
    @NotNull
    public static final String ERROR_MESSAGE_SEND_FAIL = "发送消息异常";
    public static final int ERROR_SEND_FAIL = 101;

    void onConnect();

    void onError(int i, @Nullable String str);

    void onMessage(@Nullable String str);

    void onReconnect();

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, m104d2 = {"Lcom/seven/movie/im/websocket/HSocketListener$Companion;", "", "()V", "ERROR_CONNECTED_CLOSE", "", "ERROR_CONNECT_FAIL", "ERROR_CONNECT_PIP", "ERROR_MESSAGE_CONNECTED_CLOSE", "", "ERROR_MESSAGE_CONNECT_FAIL", "ERROR_MESSAGE_SEND_FAIL", "ERROR_SEND_FAIL", "module_im_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.im.websocket.HSocketListener$Companion */
    /* loaded from: classes13.dex */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int ERROR_CONNECTED_CLOSE = 100;
        public static final int ERROR_CONNECT_FAIL = 99;
        public static final int ERROR_CONNECT_PIP = 102;
        @NotNull
        public static final String ERROR_MESSAGE_CONNECTED_CLOSE = "连接关闭";
        @NotNull
        public static final String ERROR_MESSAGE_CONNECT_FAIL = "连接错误";
        @NotNull
        public static final String ERROR_MESSAGE_SEND_FAIL = "发送消息异常";
        public static final int ERROR_SEND_FAIL = 101;

        private Companion() {
        }
    }
}
