package com.seven.movie.im.mvp.presenter;

import com.seven.movie.im.mvp.model.entity.req.MsgInfo;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 4, 0})
final class ChatPresenter$sendMsgChat$1 implements Runnable {
    final /* synthetic */ MsgInfo $msgInfo;
    final /* synthetic */ int $requestStatus;
    final /* synthetic */ ChatPresenter this$0;

    ChatPresenter$sendMsgChat$1(ChatPresenter chatPresenter, int i, MsgInfo msgInfo) {
        this.this$0 = chatPresenter;
        this.$requestStatus = i;
        this.$msgInfo = msgInfo;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
        r5 = this;
        r0 = r5.$requestStatus;
        r1 = 0;
        r2 = 1;
        r3 = 3;
        if (r0 == r2) goto L_0x0073;
    L_0x0007:
        r2 = 2;
        if (r0 == r2) goto L_0x0059;
    L_0x000a:
        if (r0 == r3) goto L_0x000e;
    L_0x000c:
        goto L_0x00e7;
    L_0x000e:
        r0 = r5.this$0;
        r0 = com.seven.movie.im.mvp.presenter.ChatPresenter.access$getMAdapter$p(r0);
        if (r0 == 0) goto L_0x0026;
    L_0x0016:
        r0 = r0.getData();
        if (r0 == 0) goto L_0x0026;
    L_0x001c:
        r1 = r5.this$0;
        r1 = r1.getSendMsgPosition();
        r1 = r0.get(r1);
    L_0x0026:
        if (r1 == 0) goto L_0x0051;
    L_0x0028:
        r1 = (com.seven.movie.im.mvp.model.entity.req.MsgInfo) r1;
        r0 = r5.$msgInfo;
        if (r0 == 0) goto L_0x0033;
    L_0x002e:
        r0 = r0.getMsgId();
        goto L_0x0034;
    L_0x0033:
        r0 = 0;
    L_0x0034:
        r1.setMsgId(r0);
        r0 = r5.$msgInfo;
        if (r0 == 0) goto L_0x003e;
    L_0x003b:
        r0.setMsgSendStatus(r2);
    L_0x003e:
        r0 = r5.this$0;
        r0 = com.seven.movie.im.mvp.presenter.ChatPresenter.access$getMAdapter$p(r0);
        if (r0 == 0) goto L_0x00e7;
    L_0x0046:
        r1 = r5.this$0;
        r1 = r1.getSendMsgPosition();
        r0.notifyItemChanged(r1);
        goto L_0x00e7;
    L_0x0051:
        r0 = new java.lang.NullPointerException;
        r1 = "null cannot be cast to non-null type com.seven.movie.im.mvp.model.entity.req.MsgInfo";
        r0.<init>(r1);
        throw r0;
    L_0x0059:
        r0 = r5.$msgInfo;
        if (r0 == 0) goto L_0x0060;
    L_0x005d:
        r0.setMsgSendStatus(r3);
    L_0x0060:
        r0 = r5.this$0;
        r0 = com.seven.movie.im.mvp.presenter.ChatPresenter.access$getMAdapter$p(r0);
        if (r0 == 0) goto L_0x00e7;
    L_0x0068:
        r1 = r5.this$0;
        r1 = r1.getSendMsgPosition();
        r0.notifyItemChanged(r1);
        goto L_0x00e7;
    L_0x0073:
        r0 = r5.$msgInfo;
        if (r0 == 0) goto L_0x007f;
    L_0x0077:
        r0 = r0.getMsgSendStatus();
        r1 = java.lang.Integer.valueOf(r0);
    L_0x007f:
        r0 = r5.$msgInfo;
        if (r0 == 0) goto L_0x0086;
    L_0x0083:
        r0.setMsgSendStatus(r2);
    L_0x0086:
        if (r1 != 0) goto L_0x0089;
    L_0x0088:
        goto L_0x008f;
    L_0x0089:
        r0 = r1.intValue();
        if (r0 == r3) goto L_0x009e;
    L_0x008f:
        r0 = r5.$msgInfo;
        if (r0 == 0) goto L_0x009e;
    L_0x0093:
        r4 = r5.this$0;
        r4 = com.seven.movie.im.mvp.presenter.ChatPresenter.access$getMAdapter$p(r4);
        if (r4 == 0) goto L_0x009e;
    L_0x009b:
        r4.addData(r0);
    L_0x009e:
        r0 = r5.this$0;
        if (r1 != 0) goto L_0x00a3;
    L_0x00a2:
        goto L_0x00b0;
    L_0x00a3:
        r1 = r1.intValue();
        if (r1 != r3) goto L_0x00b0;
    L_0x00a9:
        r1 = r5.this$0;
        r1 = r1.getClickResetPosition();
        goto L_0x00c4;
    L_0x00b0:
        r1 = r5.this$0;
        r1 = com.seven.movie.im.mvp.presenter.ChatPresenter.access$getMAdapter$p(r1);
        r3 = "mAdapter";
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r3);
        r1 = r1.getData();
        r1 = r1.size();
        r1 = r1 - r2;
    L_0x00c4:
        r0.setSendMsgPosition(r1);
        r0 = r5.this$0;
        r0 = com.seven.movie.im.mvp.presenter.ChatPresenter.access$getMRootView$p(r0);
        r1 = r5.this$0;
        r1 = r1.getSendMsgPosition();
        r0.showMsgListPosition(r1);
        r0 = r5.this$0;
        r0 = com.seven.movie.im.mvp.presenter.ChatPresenter.access$getMAdapter$p(r0);
        if (r0 == 0) goto L_0x00e7;
    L_0x00de:
        r1 = r5.this$0;
        r1 = r1.getSendMsgPosition();
        r0.notifyItemChanged(r1);
    L_0x00e7:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.im.mvp.presenter.ChatPresenter$sendMsgChat$1.run():void");
    }
}
