package com.seven.movie.pay.mvp.ui.adapter;

import android.content.Context;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.util.StringUtils;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.seven.movie.commonres.widget.MiddleLineTextView;
import com.seven.movie.commonservice.pay.bean.rep.VIPInfop;
import com.seven.movie.pay.R;

public class VipBuyAdapter extends BaseQuickAdapter<VIPInfop, HLWBaseViewHolder> {
    public static final int HALF_YEAR_ID = 700;
    public static final int MONTH_ID = 600;
    public static final int PROMOTION_ID = 900;
    public static final int QUARTER_ID = 650;
    public static final int YEAR_ID = 800;

    public int getResId(int i) {
        return 0;
    }

    public VipBuyAdapter() {
        super(R.layout.item_vip_buy);
    }

    protected void convert(HLWBaseViewHolder hLWBaseViewHolder, VIPInfop vIPInfop) {
        hLWBaseViewHolder.setBackgroundRes(R.id.rl_bg, vIPInfop.isSelect() ? R.drawable.tv_sesame_coin_selected_bg : R.drawable.tv_sesame_coin_unselected_bg);
        hLWBaseViewHolder.setImageResource(R.id.iv_vip_icon, getResId(vIPInfop.getLevel()));
        hLWBaseViewHolder.setText(R.id.tv_vip_name, StringUtils.emptyString(vIPInfop.getName()));
        int i = R.id.tv_old_price;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("原价:¥");
        stringBuilder.append(vIPInfop.getSalePrice());
        hLWBaseViewHolder.setText(i, stringBuilder.toString());
        if (!vIPInfop.isHasFirstPay() && vIPInfop.getGiveAwayQuantity() > 0) {
            hLWBaseViewHolder.setGone(R.id.iv_icon, true);
            hLWBaseViewHolder.setImageResource(R.id.iv_icon, R.mipmap.rchg_tag_first);
        } else if (vIPInfop.getLevel() == 900) {
            hLWBaseViewHolder.setGone(R.id.iv_icon, true);
            hLWBaseViewHolder.setImageResource(R.id.iv_icon, R.mipmap.rchg_tag_rec);
        } else {
            hLWBaseViewHolder.setGone(R.id.iv_icon, false);
        }
        ((MiddleLineTextView) hLWBaseViewHolder.getView(R.id.tv_old_price)).setColor(ContextCompat.getColor(this.mContext, R.color.text_9f));
        TextView textView = (TextView) hLWBaseViewHolder.getView(R.id.tv_special_price);
        Context context = this.mContext;
        hLWBaseViewHolder = new StringBuilder();
        hLWBaseViewHolder.append(vIPInfop.getBuyPrice());
        hLWBaseViewHolder.append("");
        TextStyleUtils.setSpecialPrice(context, textView, "特价:¥", hLWBaseViewHolder.toString(), 14, 22);
    }
}
