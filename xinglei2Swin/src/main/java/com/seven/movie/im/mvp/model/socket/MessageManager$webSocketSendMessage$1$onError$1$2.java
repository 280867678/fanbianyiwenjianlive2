package com.seven.movie.im.mvp.model.socket;

import com.seven.movie.commonservice.game.listener.ImMessageListener;
import com.seven.movie.commonservice.im.bean.SocketMessageInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref.ObjectRef;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 4, 0})
final class MessageManager$webSocketSendMessage$1$onError$1$2 implements Runnable {
    final /* synthetic */ ImMessageListener $it;
    final /* synthetic */ ObjectRef $socketMessageInfo;

    MessageManager$webSocketSendMessage$1$onError$1$2(ImMessageListener imMessageListener, ObjectRef objectRef) {
        this.$it = imMessageListener;
        this.$socketMessageInfo = objectRef;
    }

    public final void run() {
        this.$it.sendMessageError((SocketMessageInfo) this.$socketMessageInfo.element);
    }
}
