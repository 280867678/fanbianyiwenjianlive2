package com.slzhibo.library.p115ui.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.slzhibo.library.C6128R;
import com.slzhibo.library.model.YYLinkApplyEntity;
import com.slzhibo.library.p115ui.view.widget.MicVoiceView;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.StringUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.YYLinkSeatAdapter */
/* loaded from: classes10.dex */
public class YYLinkSeatAdapter extends BaseQuickAdapter<YYLinkApplyEntity, BaseViewHolder> {
    public YYLinkSeatAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, YYLinkApplyEntity yYLinkApplyEntity) {
        if (yYLinkApplyEntity != null) {
            baseViewHolder.setText(C6128R.C6133id.tv_seat_num, yYLinkApplyEntity.seat).setText(C6128R.C6133id.tv_name, getNameStr(yYLinkApplyEntity)).setVisible(C6128R.C6133id.iv_anchor_flag, TextUtils.equals(yYLinkApplyEntity.seat, "1")).setVisible(C6128R.C6133id.iv_mute, yYLinkApplyEntity.isMuteStatus()).setVisible(C6128R.C6133id.iv_mute_bg, yYLinkApplyEntity.isMuteStatus()).setVisible(C6128R.C6133id.iv_lock, yYLinkApplyEntity.isLockSeatStatus()).addOnClickListener(C6128R.C6133id.rl_item_view);
            TextView textView = (TextView) baseViewHolder.getView(C6128R.C6133id.tv_like);
            ImageView imageView = (ImageView) baseViewHolder.getView(C6128R.C6133id.iv_avatar);
            ImageView imageView2 = (ImageView) baseViewHolder.getView(C6128R.C6133id.iv_safa);
            MicVoiceView micVoiceView = (MicVoiceView) baseViewHolder.getView(C6128R.C6133id.mic_view);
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
                GlideUtils.loadAvatar(context, imageView, yYLinkApplyEntity.userAvatar, 2, ContextCompat.getColor(context, C6128R.C6131color.fq_colorWhite));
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
            return this.mContext.getString(C6128R.string.fq_text_list_empty_waiting);
        }
        return StringUtils.formatStrLen(yYLinkApplyEntity.userName, 5);
    }

    @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i) {
        return ((YYLinkApplyEntity) this.mData.get(i)).hashCode();
    }
}
