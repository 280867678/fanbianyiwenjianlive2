package com.slzhibo.library.p115ui.adapter;

import android.widget.ImageView;
import androidx.annotation.DrawableRes;
import com.slzhibo.library.C6134R;
import com.slzhibo.library.model.GiftWallEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.GiftWallAnchorRankingAdapter */
/* loaded from: classes6.dex */
public class GiftWallAnchorRankingAdapter extends BaseQuickAdapter<GiftWallEntity, BaseViewHolder> {
    private boolean isShowBrand(int i) {
        return i == 0 || i == 1 || i == 2 || i == 3 || i == 4;
    }

    public GiftWallAnchorRankingAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, GiftWallEntity giftWallEntity) {
        int adapterPosition = baseViewHolder.getAdapterPosition();
        StringBuilder sb = new StringBuilder();
        sb.append(adapterPosition + 1);
        baseViewHolder.setText(C6134R.C6139id.tv_anchor_name, AppUtils.formatUserNickName(giftWallEntity.name)).setText(C6134R.C6139id.tv_light_count, this.mContext.getString(C6134R.string.fq_achieve_ranking_light_cout, giftWallEntity.num)).setText(C6134R.C6139id.tv_num, sb.toString()).setImageResource(C6134R.C6139id.iv_brand, getBrandResId(adapterPosition)).setVisible(C6134R.C6139id.iv_brand, isShowBrand(adapterPosition)).setVisible(C6134R.C6139id.tv_num, !isShowBrand(adapterPosition));
        GlideUtils.loadAvatar(this.mContext, (ImageView) baseViewHolder.getView(C6134R.C6139id.iv_avatar), giftWallEntity.avatar);
    }

    @DrawableRes
    private int getBrandResId(int i) {
        if (i == 0) {
            return C6134R.C6138drawable.fq_ic_achieve_rank_num_1;
        }
        if (i == 1) {
            return C6134R.C6138drawable.fq_ic_achieve_rank_num_2;
        }
        if (i == 2) {
            return C6134R.C6138drawable.fq_ic_achieve_rank_num_3;
        }
        if (i == 3) {
            return C6134R.C6138drawable.fq_ic_achieve_rank_num_4;
        }
        if (i != 4) {
            return C6134R.C6138drawable.fq_ic_achieve_rank_num_5;
        }
        return C6134R.C6138drawable.fq_ic_achieve_rank_num_5;
    }
}
