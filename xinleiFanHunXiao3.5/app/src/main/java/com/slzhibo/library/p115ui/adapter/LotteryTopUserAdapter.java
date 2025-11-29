package com.slzhibo.library.p115ui.adapter;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.ColorRes;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.slzhibo.library.C6134R;
import com.slzhibo.library.model.LotteryUserRankEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;

/* renamed from: com.slzhibo.library.ui.adapter.LotteryTopUserAdapter */
/* loaded from: classes6.dex */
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
            baseViewHolder.setText(C6134R.C6139id.tv_anchor_name, AppUtils.formatUserNickName(lotteryUserRankEntity.nickname)).addOnClickListener(C6134R.C6139id.iv_avatar).addOnClickListener(C6134R.C6139id.tv_anchor_name);
            GlideUtils.loadAvatar(this.mContext, (ImageView) baseViewHolder.getView(C6134R.C6139id.iv_avatar), lotteryUserRankEntity.avatar);
            TextView textView = (TextView) baseViewHolder.getView(C6134R.C6139id.tv_top_number);
            AppUtils.formatTvNumTypeface(this.mContext, textView, sb2);
            textView.setTextColor(ContextCompat.getColor(this.mContext, getNumColorRes(adapterPosition)));
            RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(C6134R.C6139id.recycle_prize);
            LotteryRankPrizeAdapter lotteryRankPrizeAdapter = new LotteryRankPrizeAdapter(true, C6134R.C6141layout.fq_layout_lottery_prize_mark_view);
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.mContext);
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
            return C6134R.C6137color.fq_lottery_top_1;
        }
        if (i == 1) {
            return C6134R.C6137color.fq_lottery_top_2;
        }
        if (i != 2) {
            return C6134R.C6137color.fq_lottery_top_normal;
        }
        return C6134R.C6137color.fq_lottery_top_3;
    }
}
