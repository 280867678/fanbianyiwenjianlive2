package com.one.tomato.mvp.p080ui.vip.p081ui;

import android.content.Context;
import android.support.p005v7.widget.RecyclerView;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.tomato.entity.VipRight;
import com.one.tomato.mvp.p080ui.vip.p081ui.VipRightActivity;
import com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter;
import com.totfq.liverr.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.vip.ui.VipActivity$initVipRight$adapter$1 */
/* compiled from: VipActivity.kt */
public final class VipActivity$initVipRight$adapter$1 extends BaseRecyclerViewAdapter<VipRight> {
    @Override // com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter
    public void onEmptyRefresh(int i) {
    }

    @Override // com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter
    public void onLoadMore() {
    }

    VipActivity$initVipRight$adapter$1(VipActivity vipActivity, ArrayList arrayList, Context context, int i, List list, RecyclerView recyclerView) {
        super(context, i, list, recyclerView);
    }

    /* access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, VipRight vipRight) {
        Intrinsics.checkParameterIsNotNull(baseViewHolder, "holder");
        Intrinsics.checkParameterIsNotNull(vipRight, "itemData");
        super.convert(baseViewHolder, (Object) vipRight);
        ((ImageView) baseViewHolder.getView(R.id.iv_icon)).setImageResource(vipRight.resId);
        ((TextView) baseViewHolder.getView(R.id.tv_title)).setText(vipRight.strId);
    }

    @Override // com.one.tomato.thirdpart.recyclerview.BaseRecyclerViewAdapter
    public void onRecyclerItemClick(BaseQuickAdapter<?, ?> baseQuickAdapter, View view, int i) {
        super.onRecyclerItemClick(baseQuickAdapter, view, i);
        VipRightActivity.Companion companion = VipRightActivity.Companion;
        Context context = this.mContext;
        Intrinsics.checkExpressionValueIsNotNull(context, "mContext");
        companion.startActivity(context);
    }
}
