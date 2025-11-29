package com.tomatolive.library.p400ui.adapter;

import android.support.annotation.AbstractC0242p;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.model.GiftWallEntity;
import com.tomatolive.library.utils.AppUtils;
import com.tomatolive.library.utils.GlideUtils;

/* renamed from: com.tomatolive.library.ui.adapter.GiftWallAnchorRankingAdapter */
/* loaded from: classes5.dex */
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
        baseViewHolder.setText(C14375R.C14378id.tv_anchor_name, AppUtils.formatUserNickName(giftWallEntity.name)).setText(C14375R.C14378id.tv_light_count, this.mContext.getString(C14375R.string.fq_achieve_ranking_light_cout, giftWallEntity.num)).setText(C14375R.C14378id.tv_num, sb.toString()).setImageResource(C14375R.C14378id.iv_brand, getBrandResId(adapterPosition)).setVisible(C14375R.C14378id.iv_brand, isShowBrand(adapterPosition)).setVisible(C14375R.C14378id.tv_num, !isShowBrand(adapterPosition));
        GlideUtils.loadAvatar(this.mContext, (ImageView) baseViewHolder.getView(C14375R.C14378id.iv_avatar), giftWallEntity.avatar);
    }

    @AbstractC0242p
    private int getBrandResId(int i) {
        if (i == 0) {
            return C14375R.C14377drawable.fq_ic_achieve_rank_num_1;
        }
        if (i == 1) {
            return C14375R.C14377drawable.fq_ic_achieve_rank_num_2;
        }
        if (i == 2) {
            return C14375R.C14377drawable.fq_ic_achieve_rank_num_3;
        }
        if (i == 3) {
            return C14375R.C14377drawable.fq_ic_achieve_rank_num_4;
        }
        if (i != 4) {
            return C14375R.C14377drawable.fq_ic_achieve_rank_num_5;
        }
        return C14375R.C14377drawable.fq_ic_achieve_rank_num_5;
    }
}
