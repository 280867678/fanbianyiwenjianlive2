package com.seven.movie.im.app.service;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.seven.movie.commonservice.common.HBizService;
import com.seven.movie.commonservice.game.listener.ImMessageListener;
import com.seven.movie.commonservice.im.bean.ImTokenInfo;
import com.seven.movie.commonservice.im.bean.SendOrderMsgReq;
import com.seven.movie.commonservice.im.service.IMModelService;
import com.seven.movie.commonservice.im.service.SocketService;
import com.seven.movie.im.mvp.model.socket.MessageManager;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000]\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000*\u0001\u000b\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0013H\u0016J\u0010\u0010\u0017\u001a\u00020\u00132\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u0013H\u0016J\b\u0010\u001d\u001a\u00020\u0013H\u0016J\u0010\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J(\u0010\u001f\u001a\u00020\u00132\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020%H\u0016J\u0018\u0010'\u001a\u00020\u00132\u0006\u0010(\u001a\u00020)2\u0006\u0010$\u001a\u00020%H\u0016R\u001b\u0010\u0004\u001a\u00020\u00058FX\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u0010\u0010\n\u001a\u00020\u000bX\u000e¢\u0006\u0004\n\u0002\u0010\fR\u001b\u0010\r\u001a\u00020\u000e8FX\u0002¢\u0006\f\n\u0004\b\u0011\u0010\t\u001a\u0004\b\u000f\u0010\u0010¨\u0006*"}, d2 = {"Lcom/seven/movie/im/app/service/SocketServiceImpl;", "Lcom/seven/movie/commonservice/common/HBizService;", "Lcom/seven/movie/commonservice/im/service/SocketService;", "()V", "imModelService", "Lcom/seven/movie/commonservice/im/service/IMModelService;", "getImModelService", "()Lcom/seven/movie/commonservice/im/service/IMModelService;", "imModelService$delegate", "Lkotlin/Lazy;", "messageListener", "com/seven/movie/im/app/service/SocketServiceImpl$messageListener$1", "Lcom/seven/movie/im/app/service/SocketServiceImpl$messageListener$1;", "messageManager", "Lcom/seven/movie/im/mvp/model/socket/MessageManager;", "getMessageManager", "()Lcom/seven/movie/im/mvp/model/socket/MessageManager;", "messageManager$delegate", "addListener", "", "imMessageListener", "Lcom/seven/movie/commonservice/game/listener/ImMessageListener;", "getImToken", "initSocket", "data", "Lcom/seven/movie/commonservice/im/bean/ImTokenInfo;", "isSocketLogin", "", "onConnectDisconnect", "removeAllListener", "removeListener", "sendMessage", "text", "", "toUid", "", "msgId", "", "chatType", "sendWorkOrderMessage", "sendOrderMsgReq", "Lcom/seven/movie/commonservice/im/bean/SendOrderMsgReq;", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
@Route(path = "/chat/service/SocketServiceImpl")
public final class SocketServiceImpl extends HBizService implements SocketService {
    @NotNull
    private final Lazy imModelService$delegate = LazyKt.lazy(SocketServiceImpl$imModelService$2.INSTANCE);
    private SocketServiceImpl$messageListener$1 messageListener = new SocketServiceImpl$messageListener$1(this);
    @NotNull
    private final Lazy messageManager$delegate = LazyKt.lazy(SocketServiceImpl$messageManager$2.INSTANCE);

    @NotNull
    public final IMModelService getImModelService() {
        return (IMModelService) this.imModelService$delegate.getValue();
    }

    @NotNull
    public final MessageManager getMessageManager() {
        return (MessageManager) this.messageManager$delegate.getValue();
    }

    public void getImToken() {
        getImModelService().getImToken(new SocketServiceImpl$getImToken$1(this));
    }

    public void sendMessage(@NotNull String str, long j, int i, int i2) {
        Intrinsics.checkNotNullParameter(str, "text");
        if (i2 != 2) {
            getMessageManager().sendMessage(str, j, i);
        } else {
            getMessageManager().sendLFMessage(str, j, i);
        }
    }

    public void sendWorkOrderMessage(@NotNull SendOrderMsgReq sendOrderMsgReq, int i) {
        Intrinsics.checkNotNullParameter(sendOrderMsgReq, "sendOrderMsgReq");
        getMessageManager().sendWorkOrderMessage(sendOrderMsgReq, i);
    }

    public void onConnectDisconnect() {
        getMessageManager().onConnectDisconnect();
    }

    public final void initSocket(@Nullable ImTokenInfo imTokenInfo) {
        String wsHost;
        String token;
        MessageManager messageManager = getMessageManager();
        String str = "";
        if (imTokenInfo != null) {
            wsHost = imTokenInfo.getWsHost();
            if (wsHost != null) {
                if (imTokenInfo != null) {
                    token = imTokenInfo.getToken();
                    if (token != null) {
                        messageManager.init(wsHost, token, imTokenInfo == null ? imTokenInfo.getUserId() : 0, this.messageListener);
                    }
                }
                token = str;
                if (imTokenInfo == null) {
                }
                messageManager.init(wsHost, token, imTokenInfo == null ? imTokenInfo.getUserId() : 0, this.messageListener);
            }
        }
        wsHost = str;
        if (imTokenInfo != null) {
            token = imTokenInfo.getToken();
            if (token != null) {
                if (imTokenInfo == null) {
                }
                messageManager.init(wsHost, token, imTokenInfo == null ? imTokenInfo.getUserId() : 0, this.messageListener);
            }
        }
        token = str;
        if (imTokenInfo == null) {
        }
        messageManager.init(wsHost, token, imTokenInfo == null ? imTokenInfo.getUserId() : 0, this.messageListener);
    }

    public void addListener(@NotNull ImMessageListener imMessageListener) {
        Intrinsics.checkNotNullParameter(imMessageListener, "imMessageListener");
        getMessageManager().addImListener(imMessageListener);
    }

    public void removeListener(@NotNull ImMessageListener imMessageListener) {
        Intrinsics.checkNotNullParameter(imMessageListener, "imMessageListener");
        getMessageManager().removeImListener(imMessageListener);
    }

    public void removeAllListener() {
        getMessageManager().removeAllListener();
    }

    public boolean isSocketLogin() {
        return getMessageManager().isSocketLogin();
    }
}
