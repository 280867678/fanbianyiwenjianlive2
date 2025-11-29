package com.seven.movie.im.mvp.model.socket;

import com.seven.movie.commonservice.im.bean.SendMessageInfo;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 4, 0})
final class SocketManager$loopMessage$1 implements Runnable {
    final /* synthetic */ SocketManager this$0;

    SocketManager$loopMessage$1(SocketManager socketManager) {
        this.this$0 = socketManager;
    }

    public final void run() {
        while (this.this$0.isLoopMessage()) {
            if (this.this$0.getConnectStatus() == 2 || this.this$0.getConnectStatus() == 1) {
                if (!((this.this$0.getMSendQueue().isEmpty() ^ 1) == 0 || this.this$0.getOutputStream() == null)) {
                    SendMessageInfo sendMessageInfo = (SendMessageInfo) this.this$0.getMSendQueue().poll();
                    if (sendMessageInfo == null) {
                        this.this$0.sleep(100);
                    } else {
                        if (sendMessageInfo.getCmd() > (short) 0) {
                            sendMessageInfo.setLastSendTime(System.currentTimeMillis());
                            this.this$0.getMSendingQueue().add(sendMessageInfo);
                        }
                        this.this$0.sendMessage(sendMessageInfo);
                    }
                }
                this.this$0.sleep(100);
            } else {
                this.this$0.sleep(100);
            }
        }
    }
}
