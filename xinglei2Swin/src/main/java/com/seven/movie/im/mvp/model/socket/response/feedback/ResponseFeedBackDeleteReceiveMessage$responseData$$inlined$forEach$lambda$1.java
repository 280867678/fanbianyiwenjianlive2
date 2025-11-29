package com.seven.movie.im.mvp.model.socket.response.feedback;

import com.seven.movie.commonservice.game.listener.ImMessageListener;
import com.seven.movie.commonservice.im.bean.DeleteMessageInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref.ObjectRef;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "com/seven/movie/im/mvp/model/socket/response/feedback/ResponseFeedBackDeleteReceiveMessage$responseData$1$1"}, k = 3, mv = {1, 4, 0})
final class ResponseFeedBackDeleteReceiveMessage$responseData$$inlined$forEach$lambda$1 implements Runnable {
    final /* synthetic */ ObjectRef $data$inlined;
    final /* synthetic */ ImMessageListener $it;

    ResponseFeedBackDeleteReceiveMessage$responseData$$inlined$forEach$lambda$1(ImMessageListener imMessageListener, ObjectRef objectRef) {
        this.$it = imMessageListener;
        this.$data$inlined = objectRef;
    }

    public final void run() {
        Object obj = this.$data$inlined.element;
        if (((DeleteMessageInfo) obj) != null) {
            this.$it.feedbackDeleteMessage((DeleteMessageInfo) obj);
        }
    }
}
