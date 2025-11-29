package com.slzhibo.library.ui.adapter;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import com.slzhibo.library.R;
import com.slzhibo.library.model.LotteryRecordEntity;
import com.slzhibo.library.utils.DateUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

public class LotteryRecordAdapter extends BaseQuickAdapter<LotteryRecordEntity, BaseViewHolder> {
    public LotteryRecordAdapter(int i) {
        super(i);
    }

    protected void convert(BaseViewHolder baseViewHolder, LotteryRecordEntity lotteryRecordEntity) {
        if (lotteryRecordEntity != null) {
            baseViewHolder.setText(R.id.tv_lottery_tips, getTitleTips(lotteryRecordEntity)).setText(R.id.tv_lottery_date, DateUtils.getTimeStrFromLongSecond(lotteryRecordEntity.createTime, DateUtils.C_TIME_PATTON_DEFAULT)).setVisible(R.id.recycle_prize, lotteryRecordEntity.isLuckFlag()).setVisible(R.id.tv_not_won, lotteryRecordEntity.isLuckFlag() ^ 1);
            RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(R.id.recycle_prize);
            Adapter lotteryRankPrizeAdapter = new LotteryRankPrizeAdapter(false, R.layout.fq_layout_lottery_prize_mark_view);
            LayoutManager linearLayoutManager = new LinearLayoutManager(this.mContext);
            linearLayoutManager.setOrientation(0);
            recyclerView.setAdapter(lotteryRankPrizeAdapter);
            recyclerView.setLayoutManager(linearLayoutManager);
            lotteryRankPrizeAdapter.bindToRecyclerView(recyclerView);
            lotteryRankPrizeAdapter.setNewData(lotteryRecordEntity.getPropList());
        }
    }

    private String getTitleTips(LotteryRecordEntity lotteryRecordEntity) {
        if (!lotteryRecordEntity.isLuckFlag()) {
            return this.mContext.getString(lotteryRecordEntity.isGeneralRoulette() != null ? R.string.fq_lottery_general_roulette : R.string.fq_lottery_luxury_roulette);
        } else if (lotteryRecordEntity.isGeneralRoulette()) {
            return this.mContext.getString(R.string.fq_lottery_general_roulette_tips, new Object[]{lotteryRecordEntity.drawTimes});
        } else {
            return this.mContext.getString(R.string.fq_lottery_luxury_roulette_tips, new Object[]{lotteryRecordEntity.drawTimes});
        }
    }
}
