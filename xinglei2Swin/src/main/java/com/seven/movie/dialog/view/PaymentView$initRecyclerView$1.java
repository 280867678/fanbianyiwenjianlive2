package com.seven.movie.dialog.view;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter$OnItemClickListener;
import com.chad.library.adapter.base.BaseViewHolder;
import com.common.use.util.ToastUtils;
import com.seven.movie.commonres.utils.DelayDataHelper;
import com.seven.movie.commonservice.pay.bean.rep.Payp;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u000128\u0010\u0002\u001a4\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00060\u0006 \u0005*\u000f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0003¨\u0006\u00010\u0003¨\u0006\u00012\u000e\u0010\u0007\u001a\n \u0005*\u0004\u0018\u00010\b0\b2\u0006\u0010\t\u001a\u00020\nH\n¢\u0006\u0002\b\u000b"}, d2 = {"<anonymous>", "", "baseQuickAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "", "kotlin.jvm.PlatformType", "Lcom/chad/library/adapter/base/BaseViewHolder;", "view", "Landroid/view/View;", "position", "", "onItemClick"}, k = 3, mv = {1, 4, 0})
final class PaymentView$initRecyclerView$1 implements BaseQuickAdapter$OnItemClickListener {
    final /* synthetic */ PaymentView this$0;

    PaymentView$initRecyclerView$1(PaymentView paymentView) {
        this.this$0 = paymentView;
    }

    public final void onItemClick(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
        Payp payp;
        baseQuickAdapter = this.this$0.getPaymentAdapter();
        if (baseQuickAdapter != null) {
            baseQuickAdapter = baseQuickAdapter.getData();
            if (baseQuickAdapter != null) {
                payp = (Payp) baseQuickAdapter.get(i);
                if (payp != null && payp.isEnable() == null) {
                    return;
                }
            }
        }
        baseQuickAdapter = this.this$0.getDatas();
        if (baseQuickAdapter != null) {
            payp = (Payp) baseQuickAdapter.get(i);
            if (payp != null && payp.isAgentPay() == 1 && DelayDataHelper.INSTANCE.isCanAgentPay(this.this$0.getAgentDelayTime()) == null) {
                ToastUtils.showShort("操作频繁，请稍后尝试");
                return;
            }
        }
        PaymentView paymentView = this.this$0;
        baseQuickAdapter = paymentView.getDatas();
        paymentView.getPayResultInfo(baseQuickAdapter != null ? (Payp) baseQuickAdapter.get(i) : null, this.this$0.getBuyPrice(), this.this$0.getPayChannelsBeans(), this.this$0.getGoodId(), this.this$0.getName(), i);
    }
}
