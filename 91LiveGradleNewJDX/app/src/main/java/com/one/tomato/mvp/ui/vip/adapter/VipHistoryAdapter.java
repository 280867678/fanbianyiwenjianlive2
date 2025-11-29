package com.one.tomato.mvp.ui.vip.adapter;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.tomato.entity.VipHistory;
import com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter;
import com.one.tomato.utils.AppUtil;
import com.totfq.liverr.R;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VipHistoryAdapter.kt */
/* loaded from: classes3.dex */
public final class VipHistoryAdapter extends BaseRecyclerViewAdapter<VipHistory> {
    public VipHistoryAdapter(Context context, RecyclerView recyclerView) {
        super(context, R.layout.item_vip_history, recyclerView);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder holder, VipHistory vipHistory) {
        String str;
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        super.convert(holder, (BaseViewHolder) vipHistory);
        TextView textView = (TextView) holder.getView(R.id.tv_title);
        TextView textView2 = (TextView) holder.getView(R.id.tv_content);
        TextView textView3 = (TextView) holder.getView(R.id.tv_cur_price);
        Integer num = null;
        Integer valueOf = vipHistory != null ? Integer.valueOf(vipHistory.operationType) : null;
        if (valueOf != null && valueOf.intValue() == 1) {
            str = AppUtil.getString(R.string.vip_package_agent);
            Intrinsics.checkExpressionValueIsNotNull(str, "AppUtil.getString(R.string.vip_package_agent)");
        } else {
            str = AppUtil.getString(R.string.vip_open_y);
            Intrinsics.checkExpressionValueIsNotNull(str, "AppUtil.getString(R.string.vip_open_y)");
        }
        textView.setText(str);
        if (vipHistory == null || vipHistory.operationType != 1) {
            Object[] objArr = new Object[1];
            objArr[0] = vipHistory != null ? vipHistory.expireTimeAfter : null;
            textView2.setText(AppUtil.getString(R.string.vip_status_expire_time, objArr));
        } else {
            textView2.setText(R.string.vip_status_expire_forever);
        }
        Object[] objArr2 = new Object[1];
        if (vipHistory != null) {
            num = Integer.valueOf(vipHistory.amount / 100);
        }
        objArr2[0] = num;
        textView3.setText(AppUtil.getString(R.string.vip_money_cur, objArr2));
    }
}
