package com.tomatolive.library.p400ui.adapter;

import android.support.p019v4.content.ContextCompat;
import android.text.TextUtils;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.model.WeekStarAnchorEntity;
import com.tomatolive.library.utils.AppUtils;
import com.tomatolive.library.utils.GlideUtils;
import com.tomatolive.library.utils.StringUtils;

/* renamed from: com.tomatolive.library.ui.adapter.WeekStarShineAdapter */
/* loaded from: classes5.dex */
public class WeekStarShineAdapter extends BaseQuickAdapter<WeekStarAnchorEntity, BaseViewHolder> {
    public WeekStarShineAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, WeekStarAnchorEntity weekStarAnchorEntity) {
        baseViewHolder.setText(C14375R.C14378id.tv_gift_name, StringUtils.formatStrLen(weekStarAnchorEntity.giftName, 4)).setText(C14375R.C14378id.tv_anchor_name, formatAnchorName(weekStarAnchorEntity.anchorName)).setText(C14375R.C14378id.tv_contribution, this.mContext.getString(C14375R.string.fq_week_star_receive, weekStarAnchorEntity.starGiftNum)).setVisible(C14375R.C14378id.iv_live, AppUtils.isLiving(weekStarAnchorEntity.liveStatus));
        GlideUtils.loadAvatar(this.mContext, (ImageView) baseViewHolder.getView(C14375R.C14378id.iv_avatar), weekStarAnchorEntity.avatar, 6, ContextCompat.getColor(this.mContext, C14375R.color.fq_colorWhite));
        GlideUtils.loadImage(this.mContext, (ImageView) baseViewHolder.getView(C14375R.C14378id.iv_gift), weekStarAnchorEntity.imgurl, C14375R.C14377drawable.fq_ic_gift_default);
        if (AppUtils.isLiving(weekStarAnchorEntity.liveStatus)) {
            GlideUtils.loadLivingGif(this.mContext, (ImageView) baseViewHolder.getView(C14375R.C14378id.iv_live));
        }
    }

    private String formatAnchorName(String str) {
        return TextUtils.isEmpty(str) ? this.mContext.getString(C14375R.string.fq_text_list_empty_waiting) : AppUtils.formatUserNickName(str);
    }
}
