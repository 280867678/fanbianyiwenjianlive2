package com.seven.movie.im.mvp.model.socket.response.feedback;

import com.seven.movie.commonservice.game.listener.ImMessageListener;
import com.seven.movie.commonservice.im.bean.SendMessageInfo;
import com.seven.movie.commonservice.im.bean.SocketMessageInfo;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "com/seven/movie/im/mvp/model/socket/response/feedback/ResponseFeedBackSendMessage$sendMessageError$1$1"}, k = 3, mv = {1, 4, 0})
final class ResponseFeedBackSendMessage$sendMessageError$$inlined$forEach$lambda$1 implements Runnable {
    final /* synthetic */ ImMessageListener $it;
    final /* synthetic */ SendMessageInfo $sendMessageInfo$inlined;

    ResponseFeedBackSendMessage$sendMessageError$$inlined$forEach$lambda$1(ImMessageListener imMessageListener, SendMessageInfo sendMessageInfo) {
        this.$it = imMessageListener;
        this.$sendMessageInfo$inlined = sendMessageInfo;
    }

    public final void run() {
        SocketMessageInfo socketMessageInfo = r1;
        SocketMessageInfo socketMessageInfo2 = new SocketMessageInfo(0, 0, 0, null, null, 0, 0, null, null, 511, null);
        SocketMessageInfo socketMessageInfo3 = socketMessageInfo;
        socketMessageInfo3.setMsgId((long) this.$sendMessageInfo$inlined.getSeq());
        this.$it.sendMessageError(socketMessageInfo3);
    }
}
