package com.slzhibo.library.p115ui.adapter;

import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.slzhibo.library.C6128R;
import com.slzhibo.library.model.SJRankShopEntity;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.StringUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.SJRankingShopAdapter */
/* loaded from: classes10.dex */
public class SJRankingShopAdapter extends BaseQuickAdapter<SJRankShopEntity, BaseViewHolder> {
    public SJRankingShopAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, SJRankShopEntity sJRankShopEntity) {
        if (sJRankShopEntity == null || TextUtils.isEmpty(sJRankShopEntity.liveId)) {
            baseViewHolder.itemView.setVisibility(4);
            return;
        }
        baseViewHolder.itemView.setVisibility(0);
        ((LinearLayout) baseViewHolder.getView(C6128R.C6133id.ll_rank_playing)).setVisibility(sJRankShopEntity.hasLive() ? 0 : 8);
        ((TextView) baseViewHolder.getView(C6128R.C6133id.tv_rank_playing)).setText(this.mContext.getResources().getText(C6128R.string.fq_text_noble_living));
        ((TextView) baseViewHolder.getView(C6128R.C6133id.tv_product_name)).setText(StringUtils.formatStrLen(sJRankShopEntity.anchorName, 7));
        ((TextView) baseViewHolder.getView(C6128R.C6133id.tv_product_number)).setText(this.mContext.getString(C6128R.string.fq_sj_rank_product_number, sJRankShopEntity.productNum));
        ((TextView) baseViewHolder.getView(C6128R.C6133id.tv_hot)).setText(this.mContext.getString(C6128R.string.fq_sj_rank_Talent_number, sJRankShopEntity.getSoldScore()));
        GlideUtils.loadAvatar(this.mContext, (ImageView) baseViewHolder.getView(C6128R.C6133id.iv_avatar), sJRankShopEntity.anchorAvatar, C6128R.C6132drawable.fq_ic_placeholder_avatar);
        int adapterPosition = baseViewHolder.getAdapterPosition();
        StringBuilder sb = new StringBuilder();
        sb.append(adapterPosition + 3);
        ((TextView) baseViewHolder.getView(C6128R.C6133id.tv_num)).setText(sb.toString());
        RelativeLayout relativeLayout = (RelativeLayout) baseViewHolder.getView(C6128R.C6133id.rl_avatar_grade_bg);
        if (sJRankShopEntity.hasLive()) {
            relativeLayout.setBackgroundResource(C6128R.C6132drawable.fq_sj_rank_speak_bg);
        } else {
            relativeLayout.setBackgroundResource(0);
        }
    }
}
