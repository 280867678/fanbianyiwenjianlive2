package com.tomatolive.library.p400ui.adapter;

import android.support.annotation.AbstractC0242p;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.model.LotteryPrizeEntity;
import com.tomatolive.library.utils.AppUtils;
import com.tomatolive.library.utils.GlideUtils;
import com.tomatolive.library.utils.StringUtils;

/* renamed from: com.tomatolive.library.ui.adapter.LotteryPrizeAdapter */
/* loaded from: classes5.dex */
public class LotteryPrizeAdapter extends BaseQuickAdapter<LotteryPrizeEntity, BaseViewHolder> {
    public LotteryPrizeAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, LotteryPrizeEntity lotteryPrizeEntity) {
        baseViewHolder.setText(C14375R.C14378id.tv_num, lotteryPrizeEntity.getPropNumStr()).setText(C14375R.C14378id.tv_item_name, StringUtils.formatStrLen(lotteryPrizeEntity.propName, 4)).setBackgroundRes(C14375R.C14378id.rl_item_layout, getBackgroundRes(baseViewHolder.getLayoutPosition()));
        GlideUtils.loadImage(this.mContext, (ImageView) baseViewHolder.getView(C14375R.C14378id.iv_item_logo), lotteryPrizeEntity.propUrl, C14375R.C14377drawable.fq_ic_lottery_microphone);
        TextView textView = (TextView) baseViewHolder.getView(C14375R.C14378id.tv_gold);
        textView.setText(lotteryPrizeEntity.getPropGoldStr());
        AppUtils.setTextViewLeftDrawable(this.mContext, textView, C14375R.C14377drawable.fq_ic_placeholder_gold, 13, 13);
    }

    @AbstractC0242p
    private int getBackgroundRes(int i) {
        if (i == 0) {
            return C14375R.C14377drawable.fq_shape_stroke_wining_one_bg;
        }
        if (i == 1) {
            return C14375R.C14377drawable.fq_shape_stroke_wining_two_bg;
        }
        if (i != 2) {
            return C14375R.C14377drawable.fq_shape_stroke_wining_other_bg;
        }
        return C14375R.C14377drawable.fq_shape_stroke_wining_three_bg;
    }
}
