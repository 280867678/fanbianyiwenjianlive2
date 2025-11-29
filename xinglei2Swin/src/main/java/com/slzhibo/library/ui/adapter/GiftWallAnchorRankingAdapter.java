package com.slzhibo.library.ui.adapter;

import android.widget.ImageView;
import androidx.annotation.DrawableRes;
import com.slzhibo.library.R;
import com.slzhibo.library.model.GiftWallEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

public class GiftWallAnchorRankingAdapter extends BaseQuickAdapter<GiftWallEntity, BaseViewHolder> {
    private boolean isShowBrand(int i) {
        return (i == 0 || i == 1 || i == 2 || i == 3) ? true : i == 4;
    }

    public GiftWallAnchorRankingAdapter(int i) {
        super(i);
    }

    protected void convert(BaseViewHolder baseViewHolder, GiftWallEntity giftWallEntity) {
        int adapterPosition = baseViewHolder.getAdapterPosition();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(adapterPosition + 1);
        baseViewHolder.setText(R.id.tv_anchor_name, AppUtils.formatUserNickName(giftWallEntity.name)).setText(R.id.tv_light_count, this.mContext.getString(R.string.fq_achieve_ranking_light_cout, new Object[]{giftWallEntity.num})).setText(R.id.tv_num, stringBuilder.toString()).setImageResource(R.id.iv_brand, getBrandResId(adapterPosition)).setVisible(R.id.iv_brand, isShowBrand(adapterPosition)).setVisible(R.id.tv_num, isShowBrand(adapterPosition) ^ true);
        GlideUtils.loadAvatar(this.mContext, (ImageView) baseViewHolder.getView(R.id.iv_avatar), giftWallEntity.avatar);
    }

    @DrawableRes
    private int getBrandResId(int i) {
        if (i == 0) {
            return R.drawable.fq_ic_achieve_rank_num_1;
        }
        if (i == 1) {
            return R.drawable.fq_ic_achieve_rank_num_2;
        }
        if (i == 2) {
            return R.drawable.fq_ic_achieve_rank_num_3;
        }
        if (i == 3) {
            return R.drawable.fq_ic_achieve_rank_num_4;
        }
        if (i != 4) {
            return R.drawable.fq_ic_achieve_rank_num_5;
        }
        return R.drawable.fq_ic_achieve_rank_num_5;
    }
}
