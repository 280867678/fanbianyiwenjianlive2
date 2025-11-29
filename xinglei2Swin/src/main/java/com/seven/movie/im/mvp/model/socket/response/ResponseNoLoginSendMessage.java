package com.seven.movie.im.mvp.model.socket.response;

import com.seven.movie.im.mvp.model.socket.MessageManager$MessageListener;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¨\u0006\u0007"}, d2 = {"Lcom/seven/movie/im/mvp/model/socket/response/ResponseNoLoginSendMessage;", "", "()V", "responseData", "", "messageListener", "Lcom/seven/movie/im/mvp/model/socket/MessageManager$MessageListener;", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ResponseNoLoginSendMessage {
    public final void responseData(@Nullable MessageManager$MessageListener messageManager$MessageListener) {
        if (messageManager$MessageListener != null) {
            messageManager$MessageListener.loginTokenError();
        }
    }
}
