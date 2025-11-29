package com.slzhibo.library.ui.adapter;

import android.support.annotation.DrawableRes;
import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.model.LotteryPrizeEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import p067e.slzhibo.library.utils.C5970b0;

/* renamed from: com.slzhibo.library.ui.adapter.LotteryPrizeAdapter */
/* loaded from: classes2.dex */
public class LotteryPrizeAdapter extends BaseQuickAdapter<LotteryPrizeEntity, BaseViewHolder> {
    public LotteryPrizeAdapter(int i) {
        super(i);
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, LotteryPrizeEntity lotteryPrizeEntity) {
        baseViewHolder.setText(R$id.tv_num, lotteryPrizeEntity.getPropNumStr()).setText(R$id.tv_item_name, C5970b0.m1622a(lotteryPrizeEntity.propName, 4)).setBackgroundRes(R$id.rl_item_layout, m16983a(baseViewHolder.getLayoutPosition()));
        GlideUtils.loadImage(this.mContext, (ImageView) baseViewHolder.getView(R$id.iv_item_logo), lotteryPrizeEntity.propUrl, R$drawable.fq_ic_lottery_microphone);
        TextView textView = (TextView) baseViewHolder.getView(R$id.tv_gold);
        textView.setText(lotteryPrizeEntity.getPropGoldStr());
        AppUtils.setTextViewLeftDrawable(this.mContext, textView, R$drawable.fq_ic_placeholder_gold, 13, 13);
    }

    @DrawableRes
    /* renamed from: a */
    public final int m16983a(int i) {
        if (i == 0) {
            return R$drawable.fq_shape_stroke_wining_one_bg;
        }
        if (i == 1) {
            return R$drawable.fq_shape_stroke_wining_two_bg;
        }
        if (i != 2) {
            return R$drawable.fq_shape_stroke_wining_other_bg;
        }
        return R$drawable.fq_shape_stroke_wining_three_bg;
    }
}
