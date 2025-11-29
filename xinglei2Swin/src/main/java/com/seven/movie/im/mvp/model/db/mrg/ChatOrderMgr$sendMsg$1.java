package com.seven.movie.im.mvp.model.db.mrg;

import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.im.mvp.model.entity.rep.MsgOrderInfo;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\t"}, d2 = {"com/seven/movie/im/mvp/model/db/mrg/ChatOrderMgr$sendMsg$1", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "", "onFail", "", "code", "", "onSuccess", "data", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ChatOrderMgr$sendMsg$1 implements NetModelCallback<Object> {
    final /* synthetic */ MsgOrderInfo $msgInfo;
    final /* synthetic */ ChatOrderMgr this$0;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    ChatOrderMgr$sendMsg$1(ChatOrderMgr chatOrderMgr, MsgOrderInfo msgOrderInfo) {
        this.this$0 = chatOrderMgr;
        this.$msgInfo = msgOrderInfo;
    }

    public void onSuccess(@Nullable Object obj) {
        MsgOrderInfo msgOrderInfo = this.$msgInfo;
        if (obj == null) {
            obj = Integer.valueOf(null);
        }
        if (obj != null) {
            msgOrderInfo.setMsgId((int) ((Double) obj).doubleValue());
            this.this$0.sendMsgSuccessData(this.$msgInfo);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Double");
    }

    public void onFail(@Nullable String str) {
        str = this.this$0.getMIChatMsgListener();
        if (str != null) {
            str.sendMsgChat(2, this.$msgInfo);
        }
    }
}
