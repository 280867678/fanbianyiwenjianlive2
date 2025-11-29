package com.one.tomato.mvp.ui.promotion.adapter;

import android.content.Context;
import android.graphics.Color;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.widget.TextView;
import com.broccoli.bh.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.tomato.entity.PromotionOrderRecord;
import com.one.tomato.mvp.ui.promotion.ui.WithdrawStatusActivity;
import com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WithdrawRecordAdapter.kt */
/* loaded from: classes3.dex */
public final class WithdrawRecordAdapter extends BaseRecyclerViewAdapter<PromotionOrderRecord.Record> {
    public WithdrawRecordAdapter(Context context, RecyclerView recyclerView) {
        super(context, R.layout.item_spread_withdraw_record, recyclerView);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder holder, PromotionOrderRecord.Record record) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        super.convert(holder, (BaseViewHolder) record);
        this.mData.indexOf(record);
        TextView textView = (TextView) holder.getView(R.id.tv_order);
        TextView textView2 = (TextView) holder.getView(R.id.tv_status);
        TextView textView3 = (TextView) holder.getView(R.id.tv_money);
        TextView textView4 = (TextView) holder.getView(R.id.tv_time);
        String str = null;
        textView.setText(record != null ? record.orderId : null);
        Integer valueOf = record != null ? Integer.valueOf(record.orderStatus) : null;
        if (valueOf != null && valueOf.intValue() == 1) {
            Context mContext = this.mContext;
            Intrinsics.checkExpressionValueIsNotNull(mContext, "mContext");
            textView2.setTextColor(mContext.getResources().getColor(R.color.text_dark));
            textView2.setText(R.string.spread_withdraw_record_success);
        } else if (valueOf != null && valueOf.intValue() == 2) {
            textView2.setTextColor(Color.parseColor("#FC4C7B"));
            textView2.setText(R.string.spread_withdraw_record_fail);
        } else if (valueOf != null && valueOf.intValue() == 3) {
            textView2.setTextColor(Color.parseColor("#149EFF"));
            textView2.setText(R.string.spread_withdraw_record_ing);
        }
        textView3.setText(record != null ? record.coinAmount : null);
        if (record != null) {
            str = record.orderTime;
        }
        textView4.setText(str);
    }

    @Override // com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter
    public void onRecyclerItemClick(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
        super.onRecyclerItemClick(baseQuickAdapter, view, i);
        WithdrawStatusActivity.Companion companion = WithdrawStatusActivity.Companion;
        Context mContext = this.mContext;
        Intrinsics.checkExpressionValueIsNotNull(mContext, "mContext");
        Object obj = this.mData.get(i);
        Intrinsics.checkExpressionValueIsNotNull(obj, "mData.get(position)");
        companion.startActivity(mContext, 2, (PromotionOrderRecord.Record) obj);
    }
}
