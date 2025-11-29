package com.seven.movie.pay.mvp.p097ui.adapter;

import android.content.Context;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.seven.movie.commonres.utils.data.MoneyDataHelper;
import com.seven.movie.commonservice.pay.bean.rep.Payp;
import com.seven.movie.pay.C5080R;

/* renamed from: com.seven.movie.pay.mvp.ui.adapter.SelectPayAdapter */
/* loaded from: classes2.dex */
public class SelectPayAdapter extends BaseQuickAdapter<Payp, HLWBaseViewHolder> {
    public static final String AGENT = "AGENT";
    public static final String TYPE_BALANCE = "BALANCE";

    public SelectPayAdapter() {
        super(C5080R.C5087layout.item_select_pay);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(HLWBaseViewHolder hLWBaseViewHolder, Payp payp) {
        TextView textView = (TextView) hLWBaseViewHolder.getView(C5080R.C5085id.tv_tips);
        hLWBaseViewHolder.setImageResource(C5080R.C5085id.iv_icon, payp.getResId());
        hLWBaseViewHolder.setText(C5080R.C5085id.tv_pay_name, payp.getName());
        hLWBaseViewHolder.setGone(C5080R.C5085id.iv_check, payp.isEnable());
        boolean z = true;
        if (payp.getType().equals(TYPE_BALANCE)) {
            hLWBaseViewHolder.setGone(C5080R.C5085id.tv_tips, true);
            Context context = this.mContext;
            textView.setText(TextStyleUtils.setBalanceStyleText(context, MoneyDataHelper.getTwoDecimalBalance() + "元"));
            hLWBaseViewHolder.setGone(C5080R.C5085id.tv_send_vip, false);
        } else if (payp.getType().equals(AGENT)) {
            hLWBaseViewHolder.setGone(C5080R.C5085id.tv_tips, false);
            int i = C5080R.C5085id.tv_send_vip;
            if (payp.getVipGiveAwayDays() == 0) {
                z = false;
            }
            hLWBaseViewHolder.setGone(i, z);
            int i2 = C5080R.C5085id.tv_send_vip;
            hLWBaseViewHolder.setText(i2, "赠送" + payp.getVipGiveAwayDays() + "天VIP");
        } else {
            hLWBaseViewHolder.setGone(C5080R.C5085id.tv_tips, true ^ payp.isEnable());
            hLWBaseViewHolder.setTextColor(C5080R.C5085id.tv_tips, ContextCompat.getColor(this.mContext, C5080R.C5083color.text_9f));
            textView.setText("当前金额暂不支持此支付方式");
            hLWBaseViewHolder.setGone(C5080R.C5085id.tv_send_vip, false);
        }
        if (payp.isEnable()) {
            hLWBaseViewHolder.setImageResource(C5080R.C5085id.iv_check, payp.isSelect() ? C5080R.mipmap.common_tick_sel : C5080R.mipmap.common_tick_nor_gray);
            hLWBaseViewHolder.setTextColor(C5080R.C5085id.tv_pay_name, ContextCompat.getColor(this.mContext, C5080R.C5083color.text_title));
            return;
        }
        hLWBaseViewHolder.setTextColor(C5080R.C5085id.tv_pay_name, ContextCompat.getColor(this.mContext, C5080R.C5083color.text_9f));
        if (payp.getType().equals(TYPE_BALANCE)) {
            textView.setText("我的余额:" + MoneyDataHelper.getTwoDecimalBalance() + "元");
        }
    }
}
