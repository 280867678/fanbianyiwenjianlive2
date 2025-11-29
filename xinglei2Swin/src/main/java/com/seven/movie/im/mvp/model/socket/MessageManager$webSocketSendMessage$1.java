package com.seven.movie.im.mvp.model.socket;

import android.app.Activity;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonservice.game.listener.ImMessageListener;
import com.seven.movie.commonservice.im.bean.SocketMessageInfo;
import com.seven.movie.im.websocket.HSocketSendListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref.ObjectRef;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\b\u001a\u00020\u0003H\u0016¨\u0006\t"}, d2 = {"com/seven/movie/im/mvp/model/socket/MessageManager$webSocketSendMessage$1", "Lcom/seven/movie/im/websocket/HSocketSendListener;", "onError", "", "errorCode", "", "errorMsg", "", "onSuccess", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class MessageManager$webSocketSendMessage$1 implements HSocketSendListener {
    final /* synthetic */ int $seqId;
    final /* synthetic */ MessageManager this$0;

    public void onSuccess() {
    }

    MessageManager$webSocketSendMessage$1(MessageManager messageManager, int i) {
        this.this$0 = messageManager;
        this.$seqId = i;
    }

    public void onError(int i, @Nullable String str) {
        for (ImMessageListener imMessageListener : this.this$0.getImMessageListeners()) {
            ObjectRef objectRef = new ObjectRef();
            SocketMessageInfo socketMessageInfo = r4;
            SocketMessageInfo socketMessageInfo2 = new SocketMessageInfo(0, 0, 0, null, null, 0, 0, null, null, 511, null);
            objectRef.element = socketMessageInfo;
            ((SocketMessageInfo) objectRef.element).setMsgId((long) r0.$seqId);
            AppManager appManager = AppManager.getAppManager();
            Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
            Activity topActivity = appManager.getTopActivity();
            if (topActivity != null) {
                topActivity.runOnUiThread(new MessageManager$webSocketSendMessage$1$onError$1$2(imMessageListener, objectRef));
            }
        }
    }
}
