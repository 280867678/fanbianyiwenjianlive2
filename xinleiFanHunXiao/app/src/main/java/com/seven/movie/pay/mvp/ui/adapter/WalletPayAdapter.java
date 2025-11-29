package com.seven.movie.pay.mvp.ui.adapter;

import android.content.Context;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.seven.movie.pay.R;
import com.seven.movie.pay.mvp.model.entity.rep.WalletPayNewp;

/* loaded from: classes2.dex */
public class WalletPayAdapter extends HLWBaseAdapter<WalletPayNewp, HLWBaseViewHolder> {
    public WalletPayAdapter() {
        super(R.layout.item_wallet_pay);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(HLWBaseViewHolder hLWBaseViewHolder, WalletPayNewp walletPayNewp) {
        hLWBaseViewHolder.setBackgroundRes(R.id.rl_bg, walletPayNewp.isSelect() ? R.drawable.tv_sesame_coin_selected_bg : R.drawable.tv_sesame_coin_unselected_bg);
        boolean z = true;
        hLWBaseViewHolder.setGone(R.id.iv_first_charge, !walletPayNewp.isHasFirstPay() && walletPayNewp.getGiftCounts() > 0 && walletPayNewp.getPrices().intValue() >= walletPayNewp.getFirstMinLimit());
        TextView textView = (TextView) hLWBaseViewHolder.getView(R.id.tv_money);
        hLWBaseViewHolder.setTextColor(R.id.tv_money, ContextCompat.getColor(this.mContext, walletPayNewp.isSelect() ? R.color.public_color_e3ad4c : R.color.text_66));
        Context context = this.mContext;
        TextStyleUtils.setSpecialPrice(context, textView, "¥", walletPayNewp.getPrices() + "", 12, 16);
        int i = R.id.rtv_send_vip;
        if (walletPayNewp.getVipGiveAwayDays() <= 0) {
            z = false;
        }
        hLWBaseViewHolder.setGone(i, z);
        int i2 = R.id.rtv_send_vip;
        hLWBaseViewHolder.setText(i2, "送" + walletPayNewp.getVipGiveAwayDays() + "天VIP");
    }
}
