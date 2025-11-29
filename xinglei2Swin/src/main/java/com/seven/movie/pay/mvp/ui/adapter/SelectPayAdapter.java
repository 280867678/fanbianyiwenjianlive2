package com.seven.movie.pay.mvp.ui.adapter;

import android.content.Context;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.seven.movie.commonres.utils.data.MoneyDataHelper;
import com.seven.movie.commonservice.pay.bean.rep.Payp;
import com.seven.movie.pay.R;

public class SelectPayAdapter extends BaseQuickAdapter<Payp, HLWBaseViewHolder> {
    public static final String AGENT = "AGENT";
    public static final String TYPE_BALANCE = "BALANCE";

    public SelectPayAdapter() {
        super(R.layout.item_select_pay);
    }

    protected void convert(HLWBaseViewHolder hLWBaseViewHolder, Payp payp) {
        TextView textView = (TextView) hLWBaseViewHolder.getView(R.id.tv_tips);
        hLWBaseViewHolder.setImageResource(R.id.iv_icon, payp.getResId());
        hLWBaseViewHolder.setText(R.id.tv_pay_name, payp.getName());
        hLWBaseViewHolder.setGone(R.id.iv_check, payp.isEnable());
        String type = payp.getType();
        String str = TYPE_BALANCE;
        String str2 = "元";
        boolean z = true;
        StringBuilder stringBuilder;
        if (type.equals(str)) {
            hLWBaseViewHolder.setGone(R.id.tv_tips, true);
            Context context = this.mContext;
            stringBuilder = new StringBuilder();
            stringBuilder.append(MoneyDataHelper.getTwoDecimalBalance());
            stringBuilder.append(str2);
            textView.setText(TextStyleUtils.setBalanceStyleText(context, stringBuilder.toString()));
            hLWBaseViewHolder.setGone(R.id.tv_send_vip, false);
        } else if (payp.getType().equals(AGENT)) {
            hLWBaseViewHolder.setGone(R.id.tv_tips, false);
            int i = R.id.tv_send_vip;
            if (payp.getVipGiveAwayDays() == 0) {
                z = false;
            }
            hLWBaseViewHolder.setGone(i, z);
            i = R.id.tv_send_vip;
            stringBuilder = new StringBuilder();
            stringBuilder.append("赠送");
            stringBuilder.append(payp.getVipGiveAwayDays());
            stringBuilder.append("天VIP");
            hLWBaseViewHolder.setText(i, stringBuilder.toString());
        } else {
            hLWBaseViewHolder.setGone(R.id.tv_tips, true ^ payp.isEnable());
            hLWBaseViewHolder.setTextColor(R.id.tv_tips, ContextCompat.getColor(this.mContext, R.color.text_9f));
            textView.setText("当前金额暂不支持此支付方式");
            hLWBaseViewHolder.setGone(R.id.tv_send_vip, false);
        }
        if (payp.isEnable()) {
            hLWBaseViewHolder.setImageResource(R.id.iv_check, payp.isSelect() != null ? R.mipmap.common_tick_sel : R.mipmap.common_tick_nor_gray);
            hLWBaseViewHolder.setTextColor(R.id.tv_pay_name, ContextCompat.getColor(this.mContext, R.color.text_title));
            return;
        }
        hLWBaseViewHolder.setTextColor(R.id.tv_pay_name, ContextCompat.getColor(this.mContext, R.color.text_9f));
        if (payp.getType().equals(str) != null) {
            hLWBaseViewHolder = new StringBuilder();
            hLWBaseViewHolder.append("我的余额:");
            hLWBaseViewHolder.append(MoneyDataHelper.getTwoDecimalBalance());
            hLWBaseViewHolder.append(str2);
            textView.setText(hLWBaseViewHolder.toString());
        }
    }
}
