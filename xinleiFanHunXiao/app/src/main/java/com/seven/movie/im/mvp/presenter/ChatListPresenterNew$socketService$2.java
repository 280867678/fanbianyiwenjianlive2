package com.seven.movie.im.mvp.presenter;

import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.im.service.SocketService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lcom/seven/movie/commonservice/im/service/SocketService;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 4, 0})
/* loaded from: classes13.dex */
final class ChatListPresenterNew$socketService$2 extends Lambda implements Function0<SocketService> {
    public static final ChatListPresenterNew$socketService$2 INSTANCE = new ChatListPresenterNew$socketService$2();

    ChatListPresenterNew$socketService$2() {
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final SocketService invoke() {
        return (SocketService) ARouterUtils.convertServiceForUri(RouterHub.ChatComponent.CHAT_SOCKET_SERVICE);
    }
}
