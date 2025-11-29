package com.tomatolive.library.ui.adapter;

import android.content.Context;
import android.support.v4.content.ContextCompat;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.tomatolive.library.R$color;
import com.tomatolive.library.R$id;
import com.tomatolive.library.R$string;
import com.tomatolive.library.model.YYLinkApplyEntity;
import com.tomatolive.library.ui.view.widget.MicVoiceView;
import com.tomatolive.library.utils.GlideUtils;
import com.tomatolive.library.utils.StringUtils;

/* loaded from: classes4.dex */
public class YYLinkSeatAdapter extends BaseQuickAdapter<YYLinkApplyEntity, BaseViewHolder> {
    public YYLinkSeatAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, YYLinkApplyEntity yYLinkApplyEntity) {
        if (yYLinkApplyEntity != null) {
            baseViewHolder.setText(R$id.tv_seat_num, yYLinkApplyEntity.seat).setText(R$id.tv_name, getNameStr(yYLinkApplyEntity)).setVisible(R$id.iv_anchor_flag, TextUtils.equals(yYLinkApplyEntity.seat, "1")).setVisible(R$id.iv_mute, yYLinkApplyEntity.isMuteStatus()).setVisible(R$id.iv_mute_bg, yYLinkApplyEntity.isMuteStatus()).setVisible(R$id.iv_lock, yYLinkApplyEntity.isLockSeatStatus()).addOnClickListener(R$id.rl_item_view);
            TextView textView = (TextView) baseViewHolder.getView(R$id.tv_like);
            ImageView imageView = (ImageView) baseViewHolder.getView(R$id.iv_avatar);
            ImageView imageView2 = (ImageView) baseViewHolder.getView(R$id.iv_safa);
            MicVoiceView micVoiceView = (MicVoiceView) baseViewHolder.getView(R$id.mic_view);
            if (TextUtils.isEmpty(yYLinkApplyEntity.userId) || yYLinkApplyEntity.isLockSeatStatus()) {
                textView.setVisibility(4);
                imageView2.setVisibility(0);
                imageView.setVisibility(4);
            } else {
                textView.setVisibility(0);
                textView.setText(yYLinkApplyEntity.likeCount);
                imageView2.setVisibility(4);
                imageView.setVisibility(0);
                Context context = this.mContext;
                GlideUtils.loadAvatar(context, imageView, yYLinkApplyEntity.userAvatar, 2, ContextCompat.getColor(context, R$color.fq_colorWhite));
            }
            if (!yYLinkApplyEntity.isSpeak || yYLinkApplyEntity.isMuteStatus() || TextUtils.isEmpty(yYLinkApplyEntity.userId)) {
                micVoiceView.setVisibility(4);
                micVoiceView.stop();
                return;
            }
            micVoiceView.setVisibility(0);
            micVoiceView.start();
        }
    }

    private String getNameStr(YYLinkApplyEntity yYLinkApplyEntity) {
        if (yYLinkApplyEntity == null || TextUtils.isEmpty(yYLinkApplyEntity.userId)) {
            return this.mContext.getString(R$string.fq_text_list_empty_waiting);
        }
        return StringUtils.formatStrLen(yYLinkApplyEntity.userName, 5);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter, android.support.v7.widget.RecyclerView.Adapter
    public long getItemId(int i) {
        return ((YYLinkApplyEntity) this.mData.get(i)).hashCode();
    }
}
