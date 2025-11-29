package com.seven.movie.p084im.app.service;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.common.HBizService;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.game.listener.ImMessageListener;
import com.seven.movie.commonservice.p071im.bean.ImTokenInfo;
import com.seven.movie.commonservice.p071im.bean.SendOrderMsgReq;
import com.seven.movie.commonservice.p071im.service.IMModelService;
import com.seven.movie.commonservice.p071im.service.SocketService;
import com.seven.movie.p084im.mvp.model.socket.MessageManager;
import com.slzhibo.library.utils.LogConstants;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;

@Route(path = RouterHub.ChatComponent.CHAT_SOCKET_SERVICE)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000]\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000*\u0001\u000b\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0013H\u0016J\u0010\u0010\u0017\u001a\u00020\u00132\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u0013H\u0016J\b\u0010\u001d\u001a\u00020\u0013H\u0016J\u0010\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J(\u0010\u001f\u001a\u00020\u00132\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020%H\u0016J\u0018\u0010'\u001a\u00020\u00132\u0006\u0010(\u001a\u00020)2\u0006\u0010$\u001a\u00020%H\u0016R\u001b\u0010\u0004\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u0010\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\fR\u001b\u0010\r\u001a\u00020\u000e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\t\u001a\u0004\b\u000f\u0010\u0010¨\u0006*"}, m104d2 = {"Lcom/seven/movie/im/app/service/SocketServiceImpl;", "Lcom/seven/movie/commonservice/common/HBizService;", "Lcom/seven/movie/commonservice/im/service/SocketService;", "()V", "imModelService", "Lcom/seven/movie/commonservice/im/service/IMModelService;", "getImModelService", "()Lcom/seven/movie/commonservice/im/service/IMModelService;", "imModelService$delegate", "Lkotlin/Lazy;", "messageListener", "com/seven/movie/im/app/service/SocketServiceImpl$messageListener$1", "Lcom/seven/movie/im/app/service/SocketServiceImpl$messageListener$1;", "messageManager", "Lcom/seven/movie/im/mvp/model/socket/MessageManager;", "getMessageManager", "()Lcom/seven/movie/im/mvp/model/socket/MessageManager;", "messageManager$delegate", "addListener", "", "imMessageListener", "Lcom/seven/movie/commonservice/game/listener/ImMessageListener;", "getImToken", "initSocket", "data", "Lcom/seven/movie/commonservice/im/bean/ImTokenInfo;", "isSocketLogin", "", "onConnectDisconnect", "removeAllListener", "removeListener", "sendMessage", "text", "", "toUid", "", "msgId", "", LogConstants.CHAT_TYPE, "sendWorkOrderMessage", "sendOrderMsgReq", "Lcom/seven/movie/commonservice/im/bean/SendOrderMsgReq;", "module_im_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.im.app.service.SocketServiceImpl */
/* loaded from: classes13.dex */
public final class SocketServiceImpl extends HBizService implements SocketService {
    @NotNull
    private final Lazy imModelService$delegate;
    private SocketServiceImpl$messageListener$1 messageListener = new MessageManager.MessageListener() { // from class: com.seven.movie.im.app.service.SocketServiceImpl$messageListener$1
        @Override // com.seven.movie.p084im.mvp.model.socket.MessageManager.MessageListener
        public void loginTokenError() {
            SocketServiceImpl.this.getImToken();
        }

        @Override // com.seven.movie.p084im.mvp.model.socket.MessageManager.MessageListener
        public void refreshUserInfo() {
            EventBus.getDefault().post(5, EventBusHub.REFRESH_USERINFO);
            EventBus.getDefault().post(true, EventBusHub.REFRESH_LF_DATA);
            EventBus.getDefault().post(true, EventBusHub.REFRESH_VIP_BUY_SUCCESS);
        }
    };
    @NotNull
    private final Lazy messageManager$delegate;

    @NotNull
    public final IMModelService getImModelService() {
        return (IMModelService) this.imModelService$delegate.getValue();
    }

    @NotNull
    public final MessageManager getMessageManager() {
        return (MessageManager) this.messageManager$delegate.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [com.seven.movie.im.app.service.SocketServiceImpl$messageListener$1] */
    public SocketServiceImpl() {
        Lazy lazy;
        Lazy lazy2;
        lazy = LazyKt__LazyJVMKt.lazy(SocketServiceImpl$imModelService$2.INSTANCE);
        this.imModelService$delegate = lazy;
        lazy2 = LazyKt__LazyJVMKt.lazy(SocketServiceImpl$messageManager$2.INSTANCE);
        this.messageManager$delegate = lazy2;
    }

    @Override // com.seven.movie.commonservice.p071im.service.SocketService
    public void getImToken() {
        getImModelService().getImToken(new NetModelCallback<ImTokenInfo>() { // from class: com.seven.movie.im.app.service.SocketServiceImpl$getImToken$1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(@Nullable String str) {
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(@Nullable ImTokenInfo imTokenInfo) {
                SocketServiceImpl.this.initSocket(imTokenInfo);
            }
        });
    }

    @Override // com.seven.movie.commonservice.p071im.service.SocketService
    public void sendMessage(@NotNull String text, long j, int i, int i2) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (i2 != 2) {
            getMessageManager().sendMessage(text, j, i);
        } else {
            getMessageManager().sendLFMessage(text, j, i);
        }
    }

    @Override // com.seven.movie.commonservice.p071im.service.SocketService
    public void sendWorkOrderMessage(@NotNull SendOrderMsgReq sendOrderMsgReq, int i) {
        Intrinsics.checkNotNullParameter(sendOrderMsgReq, "sendOrderMsgReq");
        getMessageManager().sendWorkOrderMessage(sendOrderMsgReq, i);
    }

    @Override // com.seven.movie.commonservice.p071im.service.SocketService
    public void onConnectDisconnect() {
        getMessageManager().onConnectDisconnect();
    }

    public final void initSocket(@Nullable ImTokenInfo imTokenInfo) {
        String str;
        String str2;
        MessageManager messageManager = getMessageManager();
        if (imTokenInfo == null || (str = imTokenInfo.getWsHost()) == null) {
            str = "";
        }
        if (imTokenInfo == null || (str2 = imTokenInfo.getToken()) == null) {
            str2 = "";
        }
        messageManager.init(str, str2, imTokenInfo != null ? imTokenInfo.getUserId() : 0L, this.messageListener);
    }

    @Override // com.seven.movie.commonservice.p071im.service.SocketService
    public void addListener(@NotNull ImMessageListener imMessageListener) {
        Intrinsics.checkNotNullParameter(imMessageListener, "imMessageListener");
        getMessageManager().addImListener(imMessageListener);
    }

    @Override // com.seven.movie.commonservice.p071im.service.SocketService
    public void removeListener(@NotNull ImMessageListener imMessageListener) {
        Intrinsics.checkNotNullParameter(imMessageListener, "imMessageListener");
        getMessageManager().removeImListener(imMessageListener);
    }

    @Override // com.seven.movie.commonservice.p071im.service.SocketService
    public void removeAllListener() {
        getMessageManager().removeAllListener();
    }

    @Override // com.seven.movie.commonservice.p071im.service.SocketService
    public boolean isSocketLogin() {
        return getMessageManager().isSocketLogin();
    }
}
