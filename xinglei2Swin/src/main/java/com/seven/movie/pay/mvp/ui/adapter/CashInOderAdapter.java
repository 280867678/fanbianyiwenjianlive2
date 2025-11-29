package com.seven.movie.pay.mvp.ui.adapter;

import android.content.ClipboardManager;
import android.view.View;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.seven.movie.commonres.utils.HideUtils;
import com.seven.movie.commonservice.api.ApiConstant.PAY;
import com.seven.movie.commonservice.utils.MoneyUtils;
import com.seven.movie.pay.R;
import com.seven.movie.pay.mvp.model.entity.rep.CashInOrderp;

public class CashInOderAdapter extends BaseQuickAdapter<CashInOrderp, BaseViewHolder> {
    public String getStatus(int i) {
        String str = "处理中";
        return i == 1 ? str : i == 2 ? "提现成功" : i == 3 ? "提现失败未退款" : i == 4 ? "提现失败已退款" : i == 5 ? "尚未打款" : str;
    }

    public CashInOderAdapter(int i) {
        super(i);
    }

    protected void convert(BaseViewHolder baseViewHolder, CashInOrderp cashInOrderp) {
        int i = R.id.tv_account;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(getAccount(cashInOrderp.getWithdrawWay()));
        stringBuilder.append(getWithdrawAccount(cashInOrderp.getWithdrawWay(), cashInOrderp.getWithdrawAccount()));
        baseViewHolder.setText(i, stringBuilder.toString());
        baseViewHolder.setText(R.id.tv_time, StringUtils.emptyString(cashInOrderp.getGmtCreate()));
        baseViewHolder.setText(R.id.tv_order, String.format("提现订单：%s", new Object[]{StringUtils.emptyString(cashInOrderp.getOrderId())}));
        baseViewHolder.setTextColor(R.id.tv_status, this.mContext.getResources().getColor(getStatusColor(cashInOrderp.getState())));
        baseViewHolder.setText(R.id.tv_status, getStatus(cashInOrderp.getState()));
        i = R.id.tv_tax;
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(MoneyUtils.getRealMoney(cashInOrderp.getTaxAmount()));
        String str = "元";
        stringBuilder2.append(str);
        baseViewHolder.setText(i, stringBuilder2.toString());
        i = R.id.tv_arrival_money;
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append(getAccount(cashInOrderp.getWithdrawWay()));
        stringBuilder2.append("提现");
        stringBuilder2.append(MoneyUtils.getRealMoney(cashInOrderp.getDealAmount()));
        stringBuilder2.append(str);
        baseViewHolder.setText(i, stringBuilder2.toString());
        TextView textView = (TextView) baseViewHolder.getView(R.id.tv_reason);
        textView.getPaint().setFlags(8);
        textView.getPaint().setAntiAlias(true);
        if (cashInOrderp.isShow()) {
            baseViewHolder.setGone(R.id.tv_reason, cashInOrderp.isShow());
            baseViewHolder.addOnClickListener(new int[]{R.id.tv_reason});
        } else if (cashInOrderp.isCancel()) {
            baseViewHolder.setGone(R.id.tv_reason, cashInOrderp.isCancel());
            baseViewHolder.setText(R.id.tv_reason, "取消申请");
            baseViewHolder.addOnClickListener(new int[]{R.id.tv_reason});
        } else {
            baseViewHolder.setGone(R.id.tv_reason, false);
        }
        baseViewHolder.getView(R.id.tv_copy).setOnClickListener(new -$$Lambda$CashInOderAdapter$Z0kVfbd2N-ZKoDUxwzRJC35VhSQ(baseViewHolder, cashInOrderp));
    }

    static /* synthetic */ void lambda$convert$0(BaseViewHolder baseViewHolder, CashInOrderp cashInOrderp, View view) {
        ((ClipboardManager) baseViewHolder.itemView.getContext().getSystemService("clipboard")).setText(cashInOrderp.getOrderId());
        ToastUtils.showShort("订单号已复制");
    }

    public int getStatusColor(int i) {
        if (i == 2) {
            return R.color.text_green;
        }
        if (i != 3) {
            if (i != 4) {
                if (i == 1) {
                    return R.color.text_title;
                }
                if (i == 5) {
                    return R.color.color_error;
                }
                return R.color.text_title;
            }
        }
        return R.color.text_red;
    }

    public String getAccount(String str) {
        if (PAY.BANK.equals(str)) {
            return "银行卡帐号：";
        }
        if (PAY.WX.equals(str)) {
            return "微信帐号：";
        }
        if ("otc".equals(str)) {
            return "STOwhite帐号：";
        }
        return PAY.USDT.equals(str) != null ? "钱包地址：" : "支付宝帐号：";
    }

    public String getWithdrawAccount(String str, String str2) {
        if (PAY.BANK.equals(str)) {
            return HideUtils.hideCardNo(str2);
        }
        if ("alipay".equals(str)) {
            return HideUtils.hideAliAccount(str2);
        }
        if ("otc".equals(str)) {
            return HideUtils.hideAliAccount(str2);
        }
        if (PAY.USDT.equals(str) != null) {
            return HideUtils.hideUsdtNo(str2);
        }
        return HideUtils.hideAliAccount(str2);
    }
}
