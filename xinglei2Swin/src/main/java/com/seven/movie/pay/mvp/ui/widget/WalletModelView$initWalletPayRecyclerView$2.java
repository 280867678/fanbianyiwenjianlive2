package com.seven.movie.pay.mvp.ui.widget;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter$OnItemClickListener;
import com.chad.library.adapter.base.BaseViewHolder;
import com.seven.movie.pay.mvp.model.entity.rep.WalletPayNewp;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u000128\u0010\u0002\u001a4\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00060\u0006 \u0005*\u000f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0003¨\u0006\u00010\u0003¨\u0006\u00012\u000e\u0010\u0007\u001a\n \u0005*\u0004\u0018\u00010\b0\b2\u0006\u0010\t\u001a\u00020\nH\n¢\u0006\u0002\b\u000b"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "", "kotlin.jvm.PlatformType", "Lcom/chad/library/adapter/base/BaseViewHolder;", "<anonymous parameter 1>", "Landroid/view/View;", "i", "", "onItemClick"}, k = 3, mv = {1, 4, 0})
final class WalletModelView$initWalletPayRecyclerView$2 implements BaseQuickAdapter$OnItemClickListener {
    final /* synthetic */ WalletModelView this$0;

    WalletModelView$initWalletPayRecyclerView$2(WalletModelView walletModelView) {
        this.this$0 = walletModelView;
    }

    public final void onItemClick(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
        this.this$0.setWalletPayData(i);
        baseQuickAdapter = this.this$0.mWalletPayAdapter;
        if (baseQuickAdapter != null) {
            baseQuickAdapter.notifyDataSetChanged();
        }
        baseQuickAdapter = this.this$0.onWalletListener;
        if (baseQuickAdapter != null) {
            view = this.this$0.mWalletPayAdapter;
            if (view != null) {
                view = view.getData();
                if (view != null) {
                    view = (WalletPayNewp) view.get(i);
                    if (view != null) {
                        baseQuickAdapter.onWalletSelectData(view);
                    }
                }
            }
            view = new WalletPayNewp();
            baseQuickAdapter.onWalletSelectData(view);
        }
    }
}
