package com.slzhibo.library.ui.adapter;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.ColorRes;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import com.slzhibo.library.R;
import com.slzhibo.library.model.LotteryUserRankEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

public class LotteryTopUserAdapter extends BaseQuickAdapter<LotteryUserRankEntity, BaseViewHolder> {
    public LotteryTopUserAdapter(int i) {
        super(i);
    }

    protected void convert(BaseViewHolder baseViewHolder, LotteryUserRankEntity lotteryUserRankEntity) {
        if (lotteryUserRankEntity != null) {
            int adapterPosition = baseViewHolder.getAdapterPosition();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(adapterPosition + 1);
            String stringBuilder2 = stringBuilder.toString();
            baseViewHolder.setText(R.id.tv_anchor_name, AppUtils.formatUserNickName(lotteryUserRankEntity.nickname)).addOnClickListener(new int[]{R.id.iv_avatar}).addOnClickListener(new int[]{R.id.tv_anchor_name});
            GlideUtils.loadAvatar(this.mContext, (ImageView) baseViewHolder.getView(R.id.iv_avatar), lotteryUserRankEntity.avatar);
            TextView textView = (TextView) baseViewHolder.getView(R.id.tv_top_number);
            AppUtils.formatTvNumTypeface(this.mContext, textView, stringBuilder2);
            textView.setTextColor(ContextCompat.getColor(this.mContext, getNumColorRes(adapterPosition)));
            RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(R.id.recycle_prize);
            Adapter lotteryRankPrizeAdapter = new LotteryRankPrizeAdapter(true, R.layout.fq_layout_lottery_prize_mark_view);
            LayoutManager linearLayoutManager = new LinearLayoutManager(this.mContext);
            linearLayoutManager.setOrientation(0);
            recyclerView.setAdapter(lotteryRankPrizeAdapter);
            recyclerView.setLayoutManager(linearLayoutManager);
            lotteryRankPrizeAdapter.bindToRecyclerView(recyclerView);
            lotteryRankPrizeAdapter.setNewData(lotteryUserRankEntity.getPropList());
        }
    }

    @ColorRes
    private int getNumColorRes(int i) {
        if (i == 0) {
            return R.color.fq_lottery_top_1;
        }
        if (i == 1) {
            return R.color.fq_lottery_top_2;
        }
        if (i != 2) {
            return R.color.fq_lottery_top_normal;
        }
        return R.color.fq_lottery_top_3;
    }
}
