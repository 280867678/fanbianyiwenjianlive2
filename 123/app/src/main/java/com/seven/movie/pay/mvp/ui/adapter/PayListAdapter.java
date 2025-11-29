package com.seven.movie.pay.mvp.ui.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.seven.movie.commonservice.pay.bean.rep.Payp;
import com.seven.movie.pay.R;

/* loaded from: classes2.dex */
public class PayListAdapter extends BaseQuickAdapter<Payp, BaseViewHolder> {
    public PayListAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, Payp payp) {
        baseViewHolder.setText(R.id.tv_name, payp.getName());
        baseViewHolder.setImageResource(R.id.iv_icon, payp.getResId());
        if (payp.isSelect()) {
            baseViewHolder.setImageResource(R.id.iv_select, R.mipmap.common_tick_sel);
        } else {
            baseViewHolder.setImageResource(R.id.iv_select, R.mipmap.common_tick_nor_gray);
        }
    }
}
