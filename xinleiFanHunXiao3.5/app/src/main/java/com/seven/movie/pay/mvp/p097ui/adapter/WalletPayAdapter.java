package com.seven.movie.pay.mvp.p097ui.adapter;

import android.content.Context;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.seven.movie.pay.C5080R;
import com.seven.movie.pay.mvp.model.entity.rep.WalletPayNewp;

/* renamed from: com.seven.movie.pay.mvp.ui.adapter.WalletPayAdapter */
/* loaded from: classes2.dex */
public class WalletPayAdapter extends HLWBaseAdapter<WalletPayNewp, HLWBaseViewHolder> {
    public WalletPayAdapter() {
        super(C5080R.C5087layout.item_wallet_pay);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(HLWBaseViewHolder hLWBaseViewHolder, WalletPayNewp walletPayNewp) {
        hLWBaseViewHolder.setBackgroundRes(C5080R.C5085id.rl_bg, walletPayNewp.isSelect() ? C5080R.C5084drawable.tv_sesame_coin_selected_bg : C5080R.C5084drawable.tv_sesame_coin_unselected_bg);
        boolean z = true;
        hLWBaseViewHolder.setGone(C5080R.C5085id.iv_first_charge, !walletPayNewp.isHasFirstPay() && walletPayNewp.getGiftCounts() > 0 && walletPayNewp.getPrices().intValue() >= walletPayNewp.getFirstMinLimit());
        TextView textView = (TextView) hLWBaseViewHolder.getView(C5080R.C5085id.tv_money);
        hLWBaseViewHolder.setTextColor(C5080R.C5085id.tv_money, ContextCompat.getColor(this.mContext, walletPayNewp.isSelect() ? C5080R.C5083color.public_color_e3ad4c : C5080R.C5083color.text_66));
        Context context = this.mContext;
        TextStyleUtils.setSpecialPrice(context, textView, "¥", walletPayNewp.getPrices() + "", 12, 16);
        int i = C5080R.C5085id.rtv_send_vip;
        if (walletPayNewp.getVipGiveAwayDays() <= 0) {
            z = false;
        }
        hLWBaseViewHolder.setGone(i, z);
        int i2 = C5080R.C5085id.rtv_send_vip;
        hLWBaseViewHolder.setText(i2, "送" + walletPayNewp.getVipGiveAwayDays() + "天VIP");
    }
}
