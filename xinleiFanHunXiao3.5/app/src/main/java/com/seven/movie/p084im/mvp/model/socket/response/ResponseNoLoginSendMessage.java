package com.seven.movie.p084im.mvp.model.socket.response;

import com.seven.movie.p084im.mvp.model.socket.MessageManager;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¨\u0006\u0007"}, m104d2 = {"Lcom/seven/movie/im/mvp/model/socket/response/ResponseNoLoginSendMessage;", "", "()V", "responseData", "", "messageListener", "Lcom/seven/movie/im/mvp/model/socket/MessageManager$MessageListener;", "module_im_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.im.mvp.model.socket.response.ResponseNoLoginSendMessage */
/* loaded from: classes13.dex */
public final class ResponseNoLoginSendMessage {
    public final void responseData(@Nullable MessageManager.MessageListener messageListener) {
        if (messageListener != null) {
            messageListener.loginTokenError();
        }
    }
}
