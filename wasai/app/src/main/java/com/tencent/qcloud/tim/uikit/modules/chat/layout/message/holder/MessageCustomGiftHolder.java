package com.tencent.qcloud.tim.uikit.modules.chat.layout.message.holder;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.qcloud.tim.uikit.C4267R;
import com.tencent.qcloud.tim.uikit.component.picture.imageEngine.impl.GlideEngine;
import com.tencent.qcloud.tim.uikit.modules.chat.layout.message.ImCustomMessage;
import com.tencent.qcloud.tim.uikit.modules.message.MessageInfo;

/* loaded from: classes.dex */
public class MessageCustomGiftHolder extends MessageContentHolder {
    private ImageView giftIv;
    private TextView giftNameTv;
    private TextView goldTv;
    private boolean isSelf;

    public MessageCustomGiftHolder(View view, boolean z) {
        super(view);
        this.isSelf = z;
    }

    @Override // com.tencent.qcloud.tim.uikit.modules.chat.layout.message.holder.MessageEmptyHolder
    public int getVariableLayout() {
        return this.isSelf ? C4267R.C4270layout.item_custom_self_gift : C4267R.C4270layout.item_custom_other_gift;
    }

    @Override // com.tencent.qcloud.tim.uikit.modules.chat.layout.message.holder.MessageEmptyHolder
    public void initVariableViews() {
        this.giftIv = (ImageView) this.itemView.findViewById(C4267R.C4269id.gift_iv);
        this.giftNameTv = (TextView) this.itemView.findViewById(C4267R.C4269id.gift_name_tv);
        this.goldTv = (TextView) this.itemView.findViewById(C4267R.C4269id.gold_tv);
    }

    @Override // com.tencent.qcloud.tim.uikit.modules.chat.layout.message.holder.MessageContentHolder
    public void layoutVariableViews(MessageInfo messageInfo, int i) {
        ImCustomMessage imCustomMessage = (ImCustomMessage) messageInfo.getExtra();
        if (imCustomMessage.type.equals("0")) {
            this.giftIv.setImageResource(C4267R.C4268drawable.im_ic_gold);
            this.giftNameTv.setText("金币x1");
        } else {
            GlideEngine.loadCornerImage(this.giftIv, imCustomMessage.gift_still_url, null, 0.0f);
            this.giftNameTv.setText(imCustomMessage.gift_name + "x1");
        }
        this.goldTv.setText(String.valueOf(imCustomMessage.gold_number));
    }
}
