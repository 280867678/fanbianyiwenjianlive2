package com.slzhibo.library.ui.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.slzhibo.library.R;
import com.slzhibo.library.model.YYLinkApplyEntity;
import com.slzhibo.library.ui.view.widget.MicVoiceView;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.StringUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

public class YYLinkSeatAdapter extends BaseQuickAdapter<YYLinkApplyEntity, BaseViewHolder> {
    public YYLinkSeatAdapter(int i) {
        super(i);
    }

    protected void convert(BaseViewHolder baseViewHolder, YYLinkApplyEntity yYLinkApplyEntity) {
        if (yYLinkApplyEntity != null) {
            baseViewHolder.setText(R.id.tv_seat_num, yYLinkApplyEntity.seat).setText(R.id.tv_name, getNameStr(yYLinkApplyEntity)).setVisible(R.id.iv_anchor_flag, TextUtils.equals(yYLinkApplyEntity.seat, "1")).setVisible(R.id.iv_mute, yYLinkApplyEntity.isMuteStatus()).setVisible(R.id.iv_mute_bg, yYLinkApplyEntity.isMuteStatus()).setVisible(R.id.iv_lock, yYLinkApplyEntity.isLockSeatStatus()).addOnClickListener(new int[]{R.id.rl_item_view});
            TextView textView = (TextView) baseViewHolder.getView(R.id.tv_like);
            ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_avatar);
            ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_safa);
            MicVoiceView micVoiceView = (MicVoiceView) baseViewHolder.getView(R.id.mic_view);
            if (!TextUtils.isEmpty(yYLinkApplyEntity.userId)) {
                if (!yYLinkApplyEntity.isLockSeatStatus()) {
                    textView.setVisibility(0);
                    textView.setText(yYLinkApplyEntity.likeCount);
                    imageView2.setVisibility(4);
                    imageView.setVisibility(0);
                    Context context = this.mContext;
                    GlideUtils.loadAvatar(context, imageView, yYLinkApplyEntity.userAvatar, 2, ContextCompat.getColor(context, R.color.fq_colorWhite));
                    if (yYLinkApplyEntity.isSpeak || yYLinkApplyEntity.isMuteStatus() || TextUtils.isEmpty(yYLinkApplyEntity.userId) != null) {
                        micVoiceView.setVisibility(4);
                        micVoiceView.stop();
                    } else {
                        micVoiceView.setVisibility(0);
                        micVoiceView.start();
                    }
                }
            }
            textView.setVisibility(4);
            imageView2.setVisibility(0);
            imageView.setVisibility(4);
            if (yYLinkApplyEntity.isSpeak) {
            }
            micVoiceView.setVisibility(4);
            micVoiceView.stop();
        }
    }

    private String getNameStr(YYLinkApplyEntity yYLinkApplyEntity) {
        if (yYLinkApplyEntity != null) {
            if (!TextUtils.isEmpty(yYLinkApplyEntity.userId)) {
                return StringUtils.formatStrLen(yYLinkApplyEntity.userName, 5);
            }
        }
        return this.mContext.getString(R.string.fq_text_list_empty_waiting);
    }

    public long getItemId(int i) {
        return (long) ((YYLinkApplyEntity) this.mData.get(i)).hashCode();
    }
}
