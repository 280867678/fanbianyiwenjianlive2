package com.seven.movie.p084im.websocket;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u0000 \t2\u00020\u0001:\u0001\tJ\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\b\u0010\b\u001a\u00020\u0003H&¨\u0006\n"}, m104d2 = {"Lcom/seven/movie/im/websocket/HSocketSendListener;", "", "onError", "", "errorCode", "", "errorMsg", "", "onSuccess", "Companion", "module_im_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.im.websocket.HSocketSendListener */
/* loaded from: classes13.dex */
public interface HSocketSendListener {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final int ERROR_CONNECTED_CLOSE = 100;
    @NotNull
    public static final String ERROR_MESSAGE_CONNECTED_CLOSE = "连接关闭";
    public static final int ERROR_SEND = 101;

    void onError(int i, @Nullable String str);

    void onSuccess();

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, m104d2 = {"Lcom/seven/movie/im/websocket/HSocketSendListener$Companion;", "", "()V", "ERROR_CONNECTED_CLOSE", "", "ERROR_MESSAGE_CONNECTED_CLOSE", "", "ERROR_SEND", "module_im_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.im.websocket.HSocketSendListener$Companion */
    /* loaded from: classes13.dex */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int ERROR_CONNECTED_CLOSE = 100;
        @NotNull
        public static final String ERROR_MESSAGE_CONNECTED_CLOSE = "连接关闭";
        public static final int ERROR_SEND = 101;

        private Companion() {
        }
    }
}
