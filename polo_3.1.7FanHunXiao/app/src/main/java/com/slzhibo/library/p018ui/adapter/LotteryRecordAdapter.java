package com.slzhibo.library.p018ui.adapter;

import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.LotteryRecordEntity;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import p067e.p304t.p305a.p432i.C5991i;

/* renamed from: com.slzhibo.library.ui.adapter.LotteryRecordAdapter */
/* loaded from: classes2.dex */
public class LotteryRecordAdapter extends BaseQuickAdapter<LotteryRecordEntity, BaseViewHolder> {
    public LotteryRecordAdapter(int i) {
        super(i);
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, LotteryRecordEntity lotteryRecordEntity) {
        if (lotteryRecordEntity != null) {
            baseViewHolder.setText(R$id.tv_lottery_tips, m16980a(lotteryRecordEntity)).setText(R$id.tv_lottery_date, C5991i.m1479c(lotteryRecordEntity.createTime, "yyyy-MM-dd HH:mm:ss")).setVisible(R$id.recycle_prize, lotteryRecordEntity.isLuckFlag()).setVisible(R$id.tv_not_won, !lotteryRecordEntity.isLuckFlag());
            RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(R$id.recycle_prize);
            LotteryRankPrizeAdapter lotteryRankPrizeAdapter = new LotteryRankPrizeAdapter(false, R$layout.fq_layout_lottery_prize_mark_view);
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.mContext);
            linearLayoutManager.setOrientation(0);
            recyclerView.setAdapter(lotteryRankPrizeAdapter);
            recyclerView.setLayoutManager(linearLayoutManager);
            lotteryRankPrizeAdapter.bindToRecyclerView(recyclerView);
            lotteryRankPrizeAdapter.setNewData(lotteryRecordEntity.getPropList());
        }
    }

    /* renamed from: a */
    public final String m16980a(LotteryRecordEntity lotteryRecordEntity) {
        if (lotteryRecordEntity.isLuckFlag()) {
            return lotteryRecordEntity.isGeneralRoulette() ? this.mContext.getString(R$string.fq_lottery_general_roulette_tips, lotteryRecordEntity.drawTimes) : this.mContext.getString(R$string.fq_lottery_luxury_roulette_tips, lotteryRecordEntity.drawTimes);
        }
        return this.mContext.getString(lotteryRecordEntity.isGeneralRoulette() ? R$string.fq_lottery_general_roulette : R$string.fq_lottery_luxury_roulette);
    }
}
