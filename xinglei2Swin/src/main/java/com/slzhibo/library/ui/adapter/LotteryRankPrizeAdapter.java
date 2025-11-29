package com.slzhibo.library.ui.adapter;

import android.widget.ImageView;
import com.slzhibo.library.R;
import com.slzhibo.library.model.LotteryPrizeEntity;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

public class LotteryRankPrizeAdapter extends BaseQuickAdapter<LotteryPrizeEntity, BaseViewHolder> {
    private boolean isShowTop = true;

    public LotteryRankPrizeAdapter(boolean z, int i) {
        super(i);
        this.isShowTop = z;
    }

    protected void convert(BaseViewHolder baseViewHolder, LotteryPrizeEntity lotteryPrizeEntity) {
        if (lotteryPrizeEntity != null) {
            String str = lotteryPrizeEntity.propNum;
            BaseViewHolder backgroundRes = baseViewHolder.setText(R.id.tv_top_num, str).setText(R.id.tv_bottom_num, str).setBackgroundRes(R.id.tv_top_num, str.length() > 2 ? R.drawable.fq_shape_lottery_red_dot : R.drawable.fq_shape_lottery_red_dot_oval).setBackgroundRes(R.id.tv_bottom_num, str.length() > 2 ? R.drawable.fq_shape_lottery_red_dot : R.drawable.fq_shape_lottery_red_dot_oval);
            int i = R.id.tv_top_num;
            boolean z = true;
            boolean z2 = this.isShowTop && NumberUtils.string2int(str, 0) > 0;
            backgroundRes = backgroundRes.setVisible(i, z2);
            i = R.id.tv_bottom_num;
            if (this.isShowTop || NumberUtils.string2int(str, 0) <= 0) {
                z = false;
            }
            backgroundRes.setVisible(i, z);
            GlideUtils.loadImage(this.mContext, (ImageView) baseViewHolder.getView(R.id.iv_prize), lotteryPrizeEntity.propUrl, R.drawable.fq_ic_gift_default);
        }
    }
}
