package com.tomatolive.library.p400ui.adapter;

import android.support.annotation.AbstractC0239m;
import android.support.p019v4.content.ContextCompat;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.model.LotteryUserRankEntity;
import com.tomatolive.library.utils.AppUtils;
import com.tomatolive.library.utils.GlideUtils;

/* renamed from: com.tomatolive.library.ui.adapter.LotteryTopUserAdapter */
/* loaded from: classes5.dex */
public class LotteryTopUserAdapter extends BaseQuickAdapter<LotteryUserRankEntity, BaseViewHolder> {
    public LotteryTopUserAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, LotteryUserRankEntity lotteryUserRankEntity) {
        if (lotteryUserRankEntity != null) {
            int adapterPosition = baseViewHolder.getAdapterPosition();
            StringBuilder sb = new StringBuilder();
            sb.append(adapterPosition + 1);
            String sb2 = sb.toString();
            baseViewHolder.setText(C14375R.C14378id.tv_anchor_name, AppUtils.formatUserNickName(lotteryUserRankEntity.nickname)).addOnClickListener(C14375R.C14378id.iv_avatar).addOnClickListener(C14375R.C14378id.tv_anchor_name);
            GlideUtils.loadAvatar(this.mContext, (ImageView) baseViewHolder.getView(C14375R.C14378id.iv_avatar), lotteryUserRankEntity.avatar);
            TextView textView = (TextView) baseViewHolder.getView(C14375R.C14378id.tv_top_number);
            AppUtils.formatTvNumTypeface(this.mContext, textView, sb2);
            textView.setTextColor(ContextCompat.getColor(this.mContext, getNumColorRes(adapterPosition)));
            RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(C14375R.C14378id.recycle_prize);
            LotteryRankPrizeAdapter lotteryRankPrizeAdapter = new LotteryRankPrizeAdapter(true, C14375R.C14379layout.fq_layout_lottery_prize_mark_view);
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.mContext);
            linearLayoutManager.setOrientation(0);
            recyclerView.setAdapter(lotteryRankPrizeAdapter);
            recyclerView.setLayoutManager(linearLayoutManager);
            lotteryRankPrizeAdapter.bindToRecyclerView(recyclerView);
            lotteryRankPrizeAdapter.setNewData(lotteryUserRankEntity.getPropList());
        }
    }

    @AbstractC0239m
    private int getNumColorRes(int i) {
        if (i == 0) {
            return C14375R.color.fq_lottery_top_1;
        }
        if (i == 1) {
            return C14375R.color.fq_lottery_top_2;
        }
        if (i != 2) {
            return C14375R.color.fq_lottery_top_normal;
        }
        return C14375R.color.fq_lottery_top_3;
    }
}
