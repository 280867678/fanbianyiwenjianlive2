package com.seven.movie.pay.mvp.ui.adapter;

import android.content.ClipboardManager;
import android.view.View;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.seven.movie.commonres.utils.HideUtils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.utils.MoneyUtils;
import com.seven.movie.pay.R;
import com.seven.movie.pay.mvp.model.entity.rep.CashInOrderp;

/* loaded from: classes2.dex */
public class CashInOderAdapter extends BaseQuickAdapter<CashInOrderp, BaseViewHolder> {
    public String getStatus(int i) {
        return i == 1 ? "处理中" : i == 2 ? "提现成功" : i == 3 ? "提现失败未退款" : i == 4 ? "提现失败已退款" : i == 5 ? "尚未打款" : "处理中";
    }

    public CashInOderAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(final BaseViewHolder baseViewHolder, final CashInOrderp cashInOrderp) {
        int i = R.id.tv_account;
        baseViewHolder.setText(i, getAccount(cashInOrderp.getWithdrawWay()) + getWithdrawAccount(cashInOrderp.getWithdrawWay(), cashInOrderp.getWithdrawAccount()));
        baseViewHolder.setText(R.id.tv_time, StringUtils.emptyString(cashInOrderp.getGmtCreate()));
        baseViewHolder.setText(R.id.tv_order, String.format("提现订单：%s", StringUtils.emptyString(cashInOrderp.getOrderId())));
        baseViewHolder.setTextColor(R.id.tv_status, this.mContext.getResources().getColor(getStatusColor(cashInOrderp.getState())));
        baseViewHolder.setText(R.id.tv_status, getStatus(cashInOrderp.getState()));
        int i2 = R.id.tv_tax;
        baseViewHolder.setText(i2, MoneyUtils.getRealMoney(cashInOrderp.getTaxAmount()) + "元");
        int i3 = R.id.tv_arrival_money;
        baseViewHolder.setText(i3, getAccount(cashInOrderp.getWithdrawWay()) + "提现" + MoneyUtils.getRealMoney(cashInOrderp.getDealAmount()) + "元");
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_reason);
        textView.getPaint().setFlags(8);
        textView.getPaint().setAntiAlias(true);
        if (cashInOrderp.isShow()) {
            baseViewHolder.setGone(R.id.tv_reason, cashInOrderp.isShow());
            baseViewHolder.addOnClickListener(R.id.tv_reason);
        } else if (cashInOrderp.isCancel()) {
            baseViewHolder.setGone(R.id.tv_reason, cashInOrderp.isCancel());
            baseViewHolder.setText(R.id.tv_reason, "取消申请");
            baseViewHolder.addOnClickListener(R.id.tv_reason);
        } else {
            baseViewHolder.setGone(R.id.tv_reason, false);
        }
        baseViewHolder.getView(R.id.tv_copy).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.pay.mvp.ui.adapter.-$$Lambda$CashInOderAdapter$Z0kVfbd2N-ZKoDUxwzRJC35VhSQ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CashInOderAdapter.lambda$convert$0(BaseViewHolder.this, cashInOrderp, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$convert$0(BaseViewHolder baseViewHolder, CashInOrderp cashInOrderp, View view) {
        ((ClipboardManager) baseViewHolder.itemView.getContext().getSystemService("clipboard")).setText(cashInOrderp.getOrderId());
        ToastUtils.showShort("订单号已复制");
    }

    public int getStatusColor(int i) {
        if (i == 2) {
            return R.color.text_green;
        }
        if (i == 3 || i == 4) {
            return R.color.text_red;
        }
        if (i == 1) {
            return R.color.text_title;
        }
        if (i == 5) {
            return R.color.color_error;
        }
        return R.color.text_title;
    }

    public String getAccount(String str) {
        return ApiConstant.PAY.BANK.equals(str) ? "银行卡帐号：" : ApiConstant.PAY.WX.equals(str) ? "微信帐号：" : "otc".equals(str) ? "STOwhite帐号：" : ApiConstant.PAY.USDT.equals(str) ? "钱包地址：" : "支付宝帐号：";
    }

    public String getWithdrawAccount(String str, String str2) {
        if (ApiConstant.PAY.BANK.equals(str)) {
            return HideUtils.hideCardNo(str2);
        }
        if ("alipay".equals(str)) {
            return HideUtils.hideAliAccount(str2);
        }
        if ("otc".equals(str)) {
            return HideUtils.hideAliAccount(str2);
        }
        if (ApiConstant.PAY.USDT.equals(str)) {
            return HideUtils.hideUsdtNo(str2);
        }
        return HideUtils.hideAliAccount(str2);
    }
}
