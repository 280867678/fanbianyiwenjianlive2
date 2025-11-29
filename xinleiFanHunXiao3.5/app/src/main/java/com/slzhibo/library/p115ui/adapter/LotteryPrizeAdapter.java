package com.slzhibo.library.p115ui.adapter;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import com.slzhibo.library.C6134R;
import com.slzhibo.library.model.LotteryPrizeEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.StringUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.LotteryPrizeAdapter */
/* loaded from: classes6.dex */
public class LotteryPrizeAdapter extends BaseQuickAdapter<LotteryPrizeEntity, BaseViewHolder> {
    public LotteryPrizeAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, LotteryPrizeEntity lotteryPrizeEntity) {
        baseViewHolder.setText(C6134R.C6139id.tv_num, lotteryPrizeEntity.getPropNumStr()).setText(C6134R.C6139id.tv_item_name, StringUtils.formatStrLen(lotteryPrizeEntity.propName, 4)).setBackgroundRes(C6134R.C6139id.rl_item_layout, getBackgroundRes(baseViewHolder.getLayoutPosition()));
        GlideUtils.loadImage(this.mContext, (ImageView) baseViewHolder.getView(C6134R.C6139id.iv_item_logo), lotteryPrizeEntity.propUrl, C6134R.C6138drawable.fq_ic_lottery_microphone);
        TextView textView = (TextView) baseViewHolder.getView(C6134R.C6139id.tv_gold);
        textView.setText(lotteryPrizeEntity.getPropGoldStr());
        AppUtils.setTextViewLeftDrawable(this.mContext, textView, C6134R.C6138drawable.fq_ic_placeholder_gold, 13, 13);
    }

    @DrawableRes
    private int getBackgroundRes(int i) {
        if (i == 0) {
            return C6134R.C6138drawable.fq_shape_stroke_wining_one_bg;
        }
        if (i == 1) {
            return C6134R.C6138drawable.fq_shape_stroke_wining_two_bg;
        }
        if (i != 2) {
            return C6134R.C6138drawable.fq_shape_stroke_wining_other_bg;
        }
        return C6134R.C6138drawable.fq_shape_stroke_wining_three_bg;
    }
}
