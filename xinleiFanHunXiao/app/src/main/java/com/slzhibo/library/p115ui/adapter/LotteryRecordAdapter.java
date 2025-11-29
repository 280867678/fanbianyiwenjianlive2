package com.slzhibo.library.p115ui.adapter;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.slzhibo.library.C6128R;
import com.slzhibo.library.model.LotteryRecordEntity;
import com.slzhibo.library.utils.DateUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.LotteryRecordAdapter */
/* loaded from: classes10.dex */
public class LotteryRecordAdapter extends BaseQuickAdapter<LotteryRecordEntity, BaseViewHolder> {
    public LotteryRecordAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, LotteryRecordEntity lotteryRecordEntity) {
        if (lotteryRecordEntity != null) {
            baseViewHolder.setText(C6128R.C6133id.tv_lottery_tips, getTitleTips(lotteryRecordEntity)).setText(C6128R.C6133id.tv_lottery_date, DateUtils.getTimeStrFromLongSecond(lotteryRecordEntity.createTime, DateUtils.C_TIME_PATTON_DEFAULT)).setVisible(C6128R.C6133id.recycle_prize, lotteryRecordEntity.isLuckFlag()).setVisible(C6128R.C6133id.tv_not_won, !lotteryRecordEntity.isLuckFlag());
            RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(C6128R.C6133id.recycle_prize);
            LotteryRankPrizeAdapter lotteryRankPrizeAdapter = new LotteryRankPrizeAdapter(false, C6128R.C6135layout.fq_layout_lottery_prize_mark_view);
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.mContext);
            linearLayoutManager.setOrientation(0);
            recyclerView.setAdapter(lotteryRankPrizeAdapter);
            recyclerView.setLayoutManager(linearLayoutManager);
            lotteryRankPrizeAdapter.bindToRecyclerView(recyclerView);
            lotteryRankPrizeAdapter.setNewData(lotteryRecordEntity.getPropList());
        }
    }

    private String getTitleTips(LotteryRecordEntity lotteryRecordEntity) {
        if (lotteryRecordEntity.isLuckFlag()) {
            return lotteryRecordEntity.isGeneralRoulette() ? this.mContext.getString(C6128R.string.fq_lottery_general_roulette_tips, lotteryRecordEntity.drawTimes) : this.mContext.getString(C6128R.string.fq_lottery_luxury_roulette_tips, lotteryRecordEntity.drawTimes);
        }
        return this.mContext.getString(lotteryRecordEntity.isGeneralRoulette() ? C6128R.string.fq_lottery_general_roulette : C6128R.string.fq_lottery_luxury_roulette);
    }
}
