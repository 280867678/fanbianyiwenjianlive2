package com.seven.movie.im.app.service;

import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.im.mvp.model.socket.MessageManager$MessageListener;
import kotlin.Metadata;
import org.simple.eventbus.EventBus;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, d2 = {"com/seven/movie/im/app/service/SocketServiceImpl$messageListener$1", "Lcom/seven/movie/im/mvp/model/socket/MessageManager$MessageListener;", "loginTokenError", "", "refreshUserInfo", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class SocketServiceImpl$messageListener$1 implements MessageManager$MessageListener {
    final /* synthetic */ SocketServiceImpl this$0;

    SocketServiceImpl$messageListener$1(SocketServiceImpl socketServiceImpl) {
        this.this$0 = socketServiceImpl;
    }

    public void loginTokenError() {
        this.this$0.getImToken();
    }

    public void refreshUserInfo() {
        EventBus.getDefault().post(Integer.valueOf(5), EventBusHub.REFRESH_USERINFO);
        EventBus eventBus = EventBus.getDefault();
        Boolean valueOf = Boolean.valueOf(true);
        eventBus.post(valueOf, EventBusHub.REFRESH_LF_DATA);
        EventBus.getDefault().post(valueOf, EventBusHub.REFRESH_VIP_BUY_SUCCESS);
    }
}
