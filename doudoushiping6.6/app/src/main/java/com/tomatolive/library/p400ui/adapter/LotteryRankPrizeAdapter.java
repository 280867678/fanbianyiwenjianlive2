package com.tomatolive.library.p400ui.adapter;

import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.model.LotteryPrizeEntity;
import com.tomatolive.library.utils.GlideUtils;
import com.tomatolive.library.utils.NumberUtils;

/* renamed from: com.tomatolive.library.ui.adapter.LotteryRankPrizeAdapter */
/* loaded from: classes5.dex */
public class LotteryRankPrizeAdapter extends BaseQuickAdapter<LotteryPrizeEntity, BaseViewHolder> {
    private boolean isShowTop;

    public LotteryRankPrizeAdapter(boolean z, int i) {
        super(i);
        this.isShowTop = true;
        this.isShowTop = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, LotteryPrizeEntity lotteryPrizeEntity) {
        if (lotteryPrizeEntity != null) {
            String str = lotteryPrizeEntity.propNum;
            boolean z = true;
            BaseViewHolder visible = baseViewHolder.setText(C14375R.C14378id.tv_top_num, str).setText(C14375R.C14378id.tv_bottom_num, str).setBackgroundRes(C14375R.C14378id.tv_top_num, str.length() > 2 ? C14375R.C14377drawable.fq_shape_lottery_red_dot : C14375R.C14377drawable.fq_shape_lottery_red_dot_oval).setBackgroundRes(C14375R.C14378id.tv_bottom_num, str.length() > 2 ? C14375R.C14377drawable.fq_shape_lottery_red_dot : C14375R.C14377drawable.fq_shape_lottery_red_dot_oval).setVisible(C14375R.C14378id.tv_top_num, this.isShowTop && NumberUtils.string2int(str, 0) > 0);
            int i = C14375R.C14378id.tv_bottom_num;
            if (this.isShowTop || NumberUtils.string2int(str, 0) <= 0) {
                z = false;
            }
            visible.setVisible(i, z);
            GlideUtils.loadImage(this.mContext, (ImageView) baseViewHolder.getView(C14375R.C14378id.iv_prize), lotteryPrizeEntity.propUrl, C14375R.C14377drawable.fq_ic_gift_default);
        }
    }
}
