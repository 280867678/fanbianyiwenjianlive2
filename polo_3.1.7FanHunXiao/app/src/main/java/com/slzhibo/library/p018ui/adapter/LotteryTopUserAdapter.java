package com.slzhibo.library.p018ui.adapter;

import android.support.annotation.ColorRes;
import android.support.p001v4.content.ContextCompat;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.model.LotteryUserRankEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.LotteryTopUserAdapter */
/* loaded from: classes2.dex */
public class LotteryTopUserAdapter extends BaseQuickAdapter<LotteryUserRankEntity, BaseViewHolder> {
    public LotteryTopUserAdapter(int i) {
        super(i);
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, LotteryUserRankEntity lotteryUserRankEntity) {
        if (lotteryUserRankEntity != null) {
            int adapterPosition = baseViewHolder.getAdapterPosition();
            StringBuilder sb = new StringBuilder();
            sb.append(adapterPosition + 1);
            String sb2 = sb.toString();
            baseViewHolder.setText(R$id.tv_anchor_name, AppUtils.formatUserNickName(lotteryUserRankEntity.nickname)).addOnClickListener(R$id.iv_avatar).addOnClickListener(R$id.tv_anchor_name);
            GlideUtils.loadAvatar(this.mContext, (ImageView) baseViewHolder.getView(R$id.iv_avatar), lotteryUserRankEntity.avatar);
            TextView textView = (TextView) baseViewHolder.getView(R$id.tv_top_number);
            AppUtils.formatTvNumTypeface(this.mContext, textView, sb2);
            textView.setTextColor(ContextCompat.getColor(this.mContext, m16976a(adapterPosition)));
            RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(R$id.recycle_prize);
            LotteryRankPrizeAdapter lotteryRankPrizeAdapter = new LotteryRankPrizeAdapter(true, R$layout.fq_layout_lottery_prize_mark_view);
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.mContext);
            linearLayoutManager.setOrientation(0);
            recyclerView.setAdapter(lotteryRankPrizeAdapter);
            recyclerView.setLayoutManager(linearLayoutManager);
            lotteryRankPrizeAdapter.bindToRecyclerView(recyclerView);
            lotteryRankPrizeAdapter.setNewData(lotteryUserRankEntity.getPropList());
        }
    }

    @ColorRes
    /* renamed from: a */
    public final int m16976a(int i) {
        if (i == 0) {
            return R$color.fq_lottery_top_1;
        }
        if (i == 1) {
            return R$color.fq_lottery_top_2;
        }
        if (i != 2) {
            return R$color.fq_lottery_top_normal;
        }
        return R$color.fq_lottery_top_3;
    }
}
