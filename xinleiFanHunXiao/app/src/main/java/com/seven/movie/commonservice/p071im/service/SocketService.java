package com.seven.movie.commonservice.p071im.service;

import com.seven.movie.commonservice.common.BizService;
import com.seven.movie.commonservice.game.listener.ImMessageListener;
import com.seven.movie.commonservice.p071im.bean.SendOrderMsgReq;
import com.slzhibo.library.utils.LogConstants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(m233bv = {1, 0, 3}, m232d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J(\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H&J\u0018\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u0012H&¨\u0006\u0017"}, m231d2 = {"Lcom/seven/movie/commonservice/im/service/SocketService;", "Lcom/seven/movie/commonservice/common/BizService;", "addListener", "", "imMessageListener", "Lcom/seven/movie/commonservice/game/listener/ImMessageListener;", "getImToken", "isSocketLogin", "", "onConnectDisconnect", "removeAllListener", "removeListener", "sendMessage", "text", "", "toUid", "", "msgId", "", LogConstants.CHAT_TYPE, "sendWorkOrderMessage", "sendOrderMsgReq", "Lcom/seven/movie/commonservice/im/bean/SendOrderMsgReq;", "CommonService_release"}, m230k = 1, m229mv = {1, 4, 0})
/* renamed from: com.seven.movie.commonservice.im.service.SocketService */
/* loaded from: classes10.dex */
public interface SocketService extends BizService {
    void addListener(@NotNull ImMessageListener imMessageListener);

    void getImToken();

    boolean isSocketLogin();

    void onConnectDisconnect();

    void removeAllListener();

    void removeListener(@NotNull ImMessageListener imMessageListener);

    void sendMessage(@NotNull String str, long j, int i, int i2);

    void sendWorkOrderMessage(@NotNull SendOrderMsgReq sendOrderMsgReq, int i);
}
