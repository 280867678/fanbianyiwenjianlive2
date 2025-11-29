package com.seven.movie.pay.mvp.ui.adapter;

import android.content.Context;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.seven.movie.pay.R;
import com.seven.movie.pay.mvp.model.entity.rep.WalletPayNewp;

public class WalletPayAdapter extends HLWBaseAdapter<WalletPayNewp, HLWBaseViewHolder> {
    public WalletPayAdapter() {
        super(R.layout.item_wallet_pay);
    }

    protected void convert(HLWBaseViewHolder hLWBaseViewHolder, WalletPayNewp walletPayNewp) {
        hLWBaseViewHolder.setBackgroundRes(R.id.rl_bg, walletPayNewp.isSelect() ? R.drawable.tv_sesame_coin_selected_bg : R.drawable.tv_sesame_coin_unselected_bg);
        int i = R.id.iv_first_charge;
        boolean z = true;
        boolean z2 = !walletPayNewp.isHasFirstPay() && walletPayNewp.getGiftCounts() > 0 && walletPayNewp.getPrices().intValue() >= walletPayNewp.getFirstMinLimit();
        hLWBaseViewHolder.setGone(i, z2);
        TextView textView = (TextView) hLWBaseViewHolder.getView(R.id.tv_money);
        hLWBaseViewHolder.setTextColor(R.id.tv_money, ContextCompat.getColor(this.mContext, walletPayNewp.isSelect() ? R.color.public_color_e3ad4c : R.color.text_66));
        Context context = this.mContext;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(walletPayNewp.getPrices());
        stringBuilder.append("");
        TextStyleUtils.setSpecialPrice(context, textView, "¥", stringBuilder.toString(), 12, 16);
        i = R.id.rtv_send_vip;
        if (walletPayNewp.getVipGiveAwayDays() <= 0) {
            z = false;
        }
        hLWBaseViewHolder.setGone(i, z);
        i = R.id.rtv_send_vip;
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("送");
        stringBuilder2.append(walletPayNewp.getVipGiveAwayDays());
        stringBuilder2.append("天VIP");
        hLWBaseViewHolder.setText(i, stringBuilder2.toString());
    }
}
