package com.seven.movie.pay.mvp.p097ui.adapter;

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
import com.seven.movie.pay.C5080R;
import com.seven.movie.pay.mvp.model.entity.rep.CashInOrderp;

/* renamed from: com.seven.movie.pay.mvp.ui.adapter.CashInOderAdapter */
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
        if (StringUtils.emptyString(cashInOrderp.getWithdrawWay()).equals("offline")) {
            baseViewHolder.setGone(C5080R.C5085id.tv_account, false);
        } else {
            baseViewHolder.setGone(C5080R.C5085id.tv_account, true);
            int i = C5080R.C5085id.tv_account;
            baseViewHolder.setText(i, getAccount(cashInOrderp.getWithdrawWay()) + getWithdrawAccount(cashInOrderp.getWithdrawWay(), cashInOrderp.getWithdrawAccount()));
        }
        baseViewHolder.setText(C5080R.C5085id.tv_time, StringUtils.emptyString(cashInOrderp.getGmtCreate()));
        baseViewHolder.setText(C5080R.C5085id.tv_order, String.format("提现订单：%s", StringUtils.emptyString(cashInOrderp.getOrderId())));
        baseViewHolder.setTextColor(C5080R.C5085id.tv_status, this.mContext.getResources().getColor(getStatusColor(cashInOrderp.getState())));
        baseViewHolder.setText(C5080R.C5085id.tv_status, getStatus(cashInOrderp.getState()));
        if (!StringUtils.emptyString(cashInOrderp.getWithdrawWay()).equals(ApiConstant.PAY.USDT_FLASH)) {
            int i2 = C5080R.C5085id.tv_tax;
            baseViewHolder.setText(i2, MoneyUtils.getRealMoney(cashInOrderp.getTaxAmount()) + "元");
        } else if (cashInOrderp.getTaxAmount() == 0.0d) {
            baseViewHolder.setText(C5080R.C5085id.tv_tax, "无");
        } else {
            int i3 = C5080R.C5085id.tv_tax;
            baseViewHolder.setText(i3, MoneyUtils.getRealMoney(cashInOrderp.getTaxAmount()) + "颗 USDT");
        }
        int i4 = C5080R.C5085id.tv_arrival_money;
        baseViewHolder.setText(i4, getTitle(cashInOrderp.getWithdrawWay()) + MoneyUtils.getRealMoney(cashInOrderp.getDealAmount()) + "元");
        TextView textView = (TextView) baseViewHolder.getView(C5080R.C5085id.tv_reason);
        textView.getPaint().setFlags(8);
        textView.getPaint().setAntiAlias(true);
        if (cashInOrderp.isShow()) {
            baseViewHolder.setGone(C5080R.C5085id.tv_reason, cashInOrderp.isShow());
            baseViewHolder.addOnClickListener(C5080R.C5085id.tv_reason);
        } else if (cashInOrderp.isCancel()) {
            baseViewHolder.setGone(C5080R.C5085id.tv_reason, cashInOrderp.isCancel());
            baseViewHolder.setText(C5080R.C5085id.tv_reason, "取消申请");
            baseViewHolder.addOnClickListener(C5080R.C5085id.tv_reason);
        } else {
            baseViewHolder.setGone(C5080R.C5085id.tv_reason, false);
        }
        baseViewHolder.getView(C5080R.C5085id.tv_copy).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.pay.mvp.ui.adapter.-$$Lambda$CashInOderAdapter$Z0kVfbd2N-ZKoDUxwzRJC35VhSQ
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
            return C5080R.C5083color.text_green;
        }
        if (i == 3 || i == 4) {
            return C5080R.C5083color.text_red;
        }
        if (i == 1) {
            return C5080R.C5083color.text_title;
        }
        if (i == 5) {
            return C5080R.C5083color.color_error;
        }
        return C5080R.C5083color.text_title;
    }

    public String getTitle(String str) {
        return ApiConstant.PAY.BANK.equals(str) ? "银行卡提现：" : ApiConstant.PAY.f1905WX.equals(str) ? "微信帐提现：" : "otc".equals(str) ? "STOwhite提现：" : ApiConstant.PAY.USDT.equals(str) ? "USDT提现：" : "offline".equals(str) ? "人工提现：" : ApiConstant.PAY.USDT_FLASH.equals(str) ? "USDT闪提：" : "支付宝提现：";
    }

    public String getAccount(String str) {
        return ApiConstant.PAY.BANK.equals(str) ? "银行卡帐号：" : ApiConstant.PAY.f1905WX.equals(str) ? "微信帐号：" : "otc".equals(str) ? "STOwhite帐号：" : ApiConstant.PAY.USDT.equals(str) ? "钱包地址：" : "offline".equals(str) ? "人工提现：" : ApiConstant.PAY.USDT_FLASH.equals(str) ? "钱包地址：" : "支付宝帐号：";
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
        if (ApiConstant.PAY.USDT_FLASH.equals(str)) {
            return HideUtils.hideUsdtNo(str2);
        }
        return HideUtils.hideAliAccount(str2);
    }
}
