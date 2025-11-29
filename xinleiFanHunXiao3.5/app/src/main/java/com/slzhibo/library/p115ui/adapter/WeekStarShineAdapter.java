package com.slzhibo.library.p115ui.adapter;

import android.text.TextUtils;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import com.slzhibo.library.C6134R;
import com.slzhibo.library.model.WeekStarAnchorEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.StringUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.WeekStarShineAdapter */
/* loaded from: classes6.dex */
public class WeekStarShineAdapter extends BaseQuickAdapter<WeekStarAnchorEntity, BaseViewHolder> {
    public WeekStarShineAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, WeekStarAnchorEntity weekStarAnchorEntity) {
        baseViewHolder.setText(C6134R.C6139id.tv_gift_name, StringUtils.formatStrLen(weekStarAnchorEntity.giftName, 4)).setText(C6134R.C6139id.tv_anchor_name, formatAnchorName(weekStarAnchorEntity.anchorName)).setText(C6134R.C6139id.tv_contribution, this.mContext.getString(C6134R.string.fq_week_star_receive, weekStarAnchorEntity.starGiftNum)).setVisible(C6134R.C6139id.iv_live, AppUtils.isLiving(weekStarAnchorEntity.liveStatus));
        GlideUtils.loadAvatar(this.mContext, (ImageView) baseViewHolder.getView(C6134R.C6139id.iv_avatar), weekStarAnchorEntity.avatar, 6, ContextCompat.getColor(this.mContext, C6134R.C6137color.fq_colorWhite));
        GlideUtils.loadImage(this.mContext, (ImageView) baseViewHolder.getView(C6134R.C6139id.iv_gift), weekStarAnchorEntity.imgurl, C6134R.C6138drawable.fq_ic_gift_default);
        if (AppUtils.isLiving(weekStarAnchorEntity.liveStatus)) {
            GlideUtils.loadLivingGif(this.mContext, (ImageView) baseViewHolder.getView(C6134R.C6139id.iv_live));
        }
    }

    private String formatAnchorName(String str) {
        return TextUtils.isEmpty(str) ? this.mContext.getString(C6134R.string.fq_text_list_empty_waiting) : AppUtils.formatUserNickName(str);
    }
}
