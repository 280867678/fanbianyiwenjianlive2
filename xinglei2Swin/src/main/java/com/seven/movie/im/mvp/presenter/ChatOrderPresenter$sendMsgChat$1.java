package com.seven.movie.im.mvp.presenter;

import com.seven.movie.im.mvp.model.entity.rep.MsgOrderInfo;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 4, 0})
final class ChatOrderPresenter$sendMsgChat$1 implements Runnable {
    final /* synthetic */ MsgOrderInfo $msgInfo;
    final /* synthetic */ int $requestStatus;
    final /* synthetic */ ChatOrderPresenter this$0;

    ChatOrderPresenter$sendMsgChat$1(ChatOrderPresenter chatOrderPresenter, MsgOrderInfo msgOrderInfo, int i) {
        this.this$0 = chatOrderPresenter;
        this.$msgInfo = msgOrderInfo;
        this.$requestStatus = i;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
        r7 = this;
        r0 = r7.$msgInfo;
        r1 = 2;
        r2 = 1;
        r3 = 0;
        if (r0 == 0) goto L_0x0089;
    L_0x0007:
        r4 = new java.lang.StringBuilder;
        r4.<init>();
        r5 = "?type=";
        r4.append(r5);
        r5 = com.seven.movie.commonres.utils.data.UploadFeedBackInfoUtils.INSTANCE;
        r5 = r5.getUploadConfig();
        if (r5 == 0) goto L_0x0022;
    L_0x0019:
        r5 = r5.getLocationType();
        r5 = java.lang.Integer.valueOf(r5);
        goto L_0x0023;
    L_0x0022:
        r5 = r3;
    L_0x0023:
        r4.append(r5);
        r4 = r4.toString();
        r5 = r7.$msgInfo;
        if (r5 == 0) goto L_0x0037;
    L_0x002e:
        r5 = r5.getType();
        r5 = java.lang.Integer.valueOf(r5);
        goto L_0x0038;
    L_0x0037:
        r5 = r3;
    L_0x0038:
        r5 = r5.intValue();
        if (r5 == r2) goto L_0x0073;
    L_0x003e:
        if (r5 == r1) goto L_0x0041;
    L_0x0040:
        goto L_0x0089;
    L_0x0041:
        r5 = new java.lang.StringBuilder;
        r5.<init>();
        r6 = r0.getImgPath();
        r5.append(r6);
        r5.append(r4);
        r5 = r5.toString();
        r0.setImgPath(r5);
        r5 = new java.lang.StringBuilder;
        r5.<init>();
        r6 = r0.getVodPath();
        r5.append(r6);
        r6 = "/index.m3u8";
        r5.append(r6);
        r5.append(r4);
        r4 = r5.toString();
        r0.setVodPath(r4);
        goto L_0x0089;
    L_0x0073:
        r5 = new java.lang.StringBuilder;
        r5.<init>();
        r6 = r0.getImgPath();
        r5.append(r6);
        r5.append(r4);
        r4 = r5.toString();
        r0.setImgPath(r4);
    L_0x0089:
        r0 = r7.$requestStatus;
        r4 = 3;
        if (r0 == r2) goto L_0x013f;
    L_0x008e:
        r2 = "null cannot be cast to non-null type com.seven.movie.im.mvp.model.entity.req.MsgInfo";
        if (r0 == r1) goto L_0x0103;
    L_0x0092:
        if (r0 == r4) goto L_0x0096;
    L_0x0094:
        goto L_0x01bf;
    L_0x0096:
        r0 = r7.this$0;
        r0 = com.seven.movie.im.mvp.presenter.ChatOrderPresenter.access$getMAdapter$p(r0);
        if (r0 == 0) goto L_0x00af;
    L_0x009e:
        r0 = r0.getData();
        if (r0 == 0) goto L_0x00af;
    L_0x00a4:
        r4 = r7.this$0;
        r4 = r4.getSendMsgPosition();
        r0 = r0.get(r4);
        goto L_0x00b0;
    L_0x00af:
        r0 = r3;
    L_0x00b0:
        if (r0 == 0) goto L_0x00fd;
    L_0x00b2:
        r0 = (com.seven.movie.im.mvp.model.entity.req.MsgInfo) r0;
        r4 = r7.$msgInfo;
        if (r4 == 0) goto L_0x00bd;
    L_0x00b8:
        r4 = r4.getMsgId();
        goto L_0x00be;
    L_0x00bd:
        r4 = 0;
    L_0x00be:
        r0.setMsgId(r4);
        r0 = r7.this$0;
        r0 = com.seven.movie.im.mvp.presenter.ChatOrderPresenter.access$getMAdapter$p(r0);
        if (r0 == 0) goto L_0x00d9;
    L_0x00c9:
        r0 = r0.getData();
        if (r0 == 0) goto L_0x00d9;
    L_0x00cf:
        r3 = r7.this$0;
        r3 = r3.getSendMsgPosition();
        r3 = r0.get(r3);
    L_0x00d9:
        if (r3 == 0) goto L_0x00f7;
    L_0x00db:
        r3 = (com.seven.movie.im.mvp.model.entity.req.MsgInfo) r3;
        r3.setMsgSendStatus(r1);
        r0 = r7.this$0;
        r0 = com.seven.movie.im.mvp.presenter.ChatOrderPresenter.access$getMAdapter$p(r0);
        if (r0 == 0) goto L_0x01bf;
    L_0x00e8:
        r1 = r7.this$0;
        r2 = r1.getSendMsgPosition();
        r1 = r1.getItemPosition(r2);
        r0.notifyItemChanged(r1);
        goto L_0x01bf;
    L_0x00f7:
        r0 = new java.lang.NullPointerException;
        r0.<init>(r2);
        throw r0;
    L_0x00fd:
        r0 = new java.lang.NullPointerException;
        r0.<init>(r2);
        throw r0;
    L_0x0103:
        r0 = r7.this$0;
        r0 = com.seven.movie.im.mvp.presenter.ChatOrderPresenter.access$getMAdapter$p(r0);
        if (r0 == 0) goto L_0x011b;
    L_0x010b:
        r0 = r0.getData();
        if (r0 == 0) goto L_0x011b;
    L_0x0111:
        r1 = r7.this$0;
        r1 = r1.getSendMsgPosition();
        r3 = r0.get(r1);
    L_0x011b:
        if (r3 == 0) goto L_0x0139;
    L_0x011d:
        r3 = (com.seven.movie.im.mvp.model.entity.req.MsgInfo) r3;
        r3.setMsgSendStatus(r4);
        r0 = r7.this$0;
        r0 = com.seven.movie.im.mvp.presenter.ChatOrderPresenter.access$getMAdapter$p(r0);
        if (r0 == 0) goto L_0x01bf;
    L_0x012a:
        r1 = r7.this$0;
        r2 = r1.getSendMsgPosition();
        r1 = r1.getItemPosition(r2);
        r0.notifyItemChanged(r1);
        goto L_0x01bf;
    L_0x0139:
        r0 = new java.lang.NullPointerException;
        r0.<init>(r2);
        throw r0;
    L_0x013f:
        r0 = r7.$msgInfo;
        if (r0 == 0) goto L_0x014b;
    L_0x0143:
        r0 = r0.getMsgSendStatus();
        r3 = java.lang.Integer.valueOf(r0);
    L_0x014b:
        r0 = r7.$msgInfo;
        if (r0 == 0) goto L_0x0152;
    L_0x014f:
        r0.setMsgSendStatus(r2);
    L_0x0152:
        if (r3 != 0) goto L_0x0155;
    L_0x0154:
        goto L_0x015b;
    L_0x0155:
        r0 = r3.intValue();
        if (r0 == r4) goto L_0x016e;
    L_0x015b:
        r0 = r7.$msgInfo;
        if (r0 == 0) goto L_0x016e;
    L_0x015f:
        r1 = r7.this$0;
        r1 = com.seven.movie.im.mvp.presenter.ChatOrderPresenter.access$getMAdapter$p(r1);
        if (r1 == 0) goto L_0x016e;
    L_0x0167:
        r0 = r0.toMsgInfo();
        r1.addData(r0);
    L_0x016e:
        r0 = r7.this$0;
        if (r3 != 0) goto L_0x0173;
    L_0x0172:
        goto L_0x0180;
    L_0x0173:
        r1 = r3.intValue();
        if (r1 != r4) goto L_0x0180;
    L_0x0179:
        r1 = r7.this$0;
        r1 = r1.getClickResetPosition();
        goto L_0x0194;
    L_0x0180:
        r1 = r7.this$0;
        r1 = com.seven.movie.im.mvp.presenter.ChatOrderPresenter.access$getMAdapter$p(r1);
        r3 = "mAdapter";
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r3);
        r1 = r1.getData();
        r1 = r1.size();
        r1 = r1 - r2;
    L_0x0194:
        r0.setSendMsgPosition(r1);
        r0 = r7.this$0;
        r0 = com.seven.movie.im.mvp.presenter.ChatOrderPresenter.access$getMRootView$p(r0);
        r1 = r7.this$0;
        r2 = r1.getSendMsgPosition();
        r1 = r1.getItemPosition(r2);
        r0.showMsgListPosition(r1);
        r0 = r7.this$0;
        r0 = com.seven.movie.im.mvp.presenter.ChatOrderPresenter.access$getMAdapter$p(r0);
        if (r0 == 0) goto L_0x01bf;
    L_0x01b2:
        r1 = r7.this$0;
        r2 = r1.getSendMsgPosition();
        r1 = r1.getItemPosition(r2);
        r0.notifyItemChanged(r1);
    L_0x01bf:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.im.mvp.presenter.ChatOrderPresenter$sendMsgChat$1.run():void");
    }
}
