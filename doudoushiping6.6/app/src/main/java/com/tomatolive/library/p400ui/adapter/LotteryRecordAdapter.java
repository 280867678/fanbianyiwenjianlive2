package com.tomatolive.library.p400ui.adapter;

import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.model.LotteryRecordEntity;
import com.tomatolive.library.utils.DateUtils;

/* renamed from: com.tomatolive.library.ui.adapter.LotteryRecordAdapter */
/* loaded from: classes5.dex */
public class LotteryRecordAdapter extends BaseQuickAdapter<LotteryRecordEntity, BaseViewHolder> {
    public LotteryRecordAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, LotteryRecordEntity lotteryRecordEntity) {
        if (lotteryRecordEntity != null) {
            baseViewHolder.setText(C14375R.C14378id.tv_lottery_tips, getTitleTips(lotteryRecordEntity)).setText(C14375R.C14378id.tv_lottery_date, DateUtils.getTimeStrFromLongSecond(lotteryRecordEntity.createTime, "yyyy-MM-dd HH:mm:ss")).setVisible(C14375R.C14378id.recycle_prize, lotteryRecordEntity.isLuckFlag()).setVisible(C14375R.C14378id.tv_not_won, !lotteryRecordEntity.isLuckFlag());
            RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(C14375R.C14378id.recycle_prize);
            LotteryRankPrizeAdapter lotteryRankPrizeAdapter = new LotteryRankPrizeAdapter(false, C14375R.C14379layout.fq_layout_lottery_prize_mark_view);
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
            return lotteryRecordEntity.isGeneralRoulette() ? this.mContext.getString(C14375R.string.fq_lottery_general_roulette_tips, lotteryRecordEntity.drawTimes) : this.mContext.getString(C14375R.string.fq_lottery_luxury_roulette_tips, lotteryRecordEntity.drawTimes);
        }
        return this.mContext.getString(lotteryRecordEntity.isGeneralRoulette() ? C14375R.string.fq_lottery_general_roulette : C14375R.string.fq_lottery_luxury_roulette);
    }
}
