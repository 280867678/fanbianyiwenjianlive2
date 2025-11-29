package com.seven.movie.im.mvp.model.socket.response.feedback;

import com.seven.movie.commonservice.game.listener.ImMessageListener;
import com.seven.movie.commonservice.im.bean.SendMessageInfo;
import com.seven.movie.im.mvp.model.socket.BaseData;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref.ObjectRef;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "com/seven/movie/im/mvp/model/socket/response/feedback/ResponseFeedBackSendMessage$responseData$1$1"}, k = 3, mv = {1, 4, 0})
final class ResponseFeedBackSendMessage$responseData$$inlined$forEach$lambda$1 implements Runnable {
    final /* synthetic */ ObjectRef $data$inlined;
    final /* synthetic */ ImMessageListener $it;
    final /* synthetic */ ObjectRef $sendMessageInfo$inlined;

    ResponseFeedBackSendMessage$responseData$$inlined$forEach$lambda$1(ImMessageListener imMessageListener, ObjectRef objectRef, ObjectRef objectRef2) {
        this.$it = imMessageListener;
        this.$sendMessageInfo$inlined = objectRef;
        this.$data$inlined = objectRef2;
    }

    public final void run() {
        Integer num = (Integer) ((BaseData) this.$data$inlined.element).getData();
        ((SendMessageInfo) this.$sendMessageInfo$inlined.element).setMsgId(num != null ? num.intValue() : 0);
        ImMessageListener imMessageListener = this.$it;
        SendMessageInfo sendMessageInfo = (SendMessageInfo) this.$sendMessageInfo$inlined.element;
        if (sendMessageInfo != null) {
            imMessageListener.feedbackSendMessage(sendMessageInfo);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.seven.movie.commonservice.im.bean.SendMessageInfo<kotlin.Any>");
    }
}
