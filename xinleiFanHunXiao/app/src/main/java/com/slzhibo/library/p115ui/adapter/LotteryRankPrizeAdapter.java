package com.slzhibo.library.p115ui.adapter;

import android.widget.ImageView;
import com.slzhibo.library.C6128R;
import com.slzhibo.library.model.LotteryPrizeEntity;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.LotteryRankPrizeAdapter */
/* loaded from: classes10.dex */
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
            BaseViewHolder visible = baseViewHolder.setText(C6128R.C6133id.tv_top_num, str).setText(C6128R.C6133id.tv_bottom_num, str).setBackgroundRes(C6128R.C6133id.tv_top_num, str.length() > 2 ? C6128R.C6132drawable.fq_shape_lottery_red_dot : C6128R.C6132drawable.fq_shape_lottery_red_dot_oval).setBackgroundRes(C6128R.C6133id.tv_bottom_num, str.length() > 2 ? C6128R.C6132drawable.fq_shape_lottery_red_dot : C6128R.C6132drawable.fq_shape_lottery_red_dot_oval).setVisible(C6128R.C6133id.tv_top_num, this.isShowTop && NumberUtils.string2int(str, 0) > 0);
            int i = C6128R.C6133id.tv_bottom_num;
            if (this.isShowTop || NumberUtils.string2int(str, 0) <= 0) {
                z = false;
            }
            visible.setVisible(i, z);
            GlideUtils.loadImage(this.mContext, (ImageView) baseViewHolder.getView(C6128R.C6133id.iv_prize), lotteryPrizeEntity.propUrl, C6128R.C6132drawable.fq_ic_gift_default);
        }
    }
}
