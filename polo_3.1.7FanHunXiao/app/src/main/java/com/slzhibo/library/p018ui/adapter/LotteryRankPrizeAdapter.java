package com.slzhibo.library.p018ui.adapter;

import android.widget.ImageView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.model.LotteryPrizeEntity;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.LotteryRankPrizeAdapter */
/* loaded from: classes2.dex */
public class LotteryRankPrizeAdapter extends BaseQuickAdapter<LotteryPrizeEntity, BaseViewHolder> {

    /* renamed from: a */
    public boolean f5688a;

    public LotteryRankPrizeAdapter(boolean z, int i) {
        super(i);
        this.f5688a = true;
        this.f5688a = z;
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, LotteryPrizeEntity lotteryPrizeEntity) {
        if (lotteryPrizeEntity != null) {
            String str = lotteryPrizeEntity.propNum;
            boolean z = true;
            BaseViewHolder visible = baseViewHolder.setText(R$id.tv_top_num, str).setText(R$id.tv_bottom_num, str).setBackgroundRes(R$id.tv_top_num, str.length() > 2 ? R$drawable.fq_shape_lottery_red_dot : R$drawable.fq_shape_lottery_red_dot_oval).setBackgroundRes(R$id.tv_bottom_num, str.length() > 2 ? R$drawable.fq_shape_lottery_red_dot : R$drawable.fq_shape_lottery_red_dot_oval).setVisible(R$id.tv_top_num, this.f5688a && NumberUtils.string2int(str, 0) > 0);
            int i = R$id.tv_bottom_num;
            if (this.f5688a || NumberUtils.string2int(str, 0) <= 0) {
                z = false;
            }
            visible.setVisible(i, z);
            GlideUtils.loadImage(this.mContext, (ImageView) baseViewHolder.getView(R$id.iv_prize), lotteryPrizeEntity.propUrl, R$drawable.fq_ic_gift_default);
        }
    }
}
