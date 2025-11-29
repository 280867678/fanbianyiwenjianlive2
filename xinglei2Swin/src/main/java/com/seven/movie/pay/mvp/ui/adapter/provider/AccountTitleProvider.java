package com.seven.movie.pay.mvp.ui.adapter.provider;

import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.common.use.util.StringUtils;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.pay.bean.rep.AccountDetailp;
import com.seven.movie.pay.R;
import com.seven.movie.pay.mvp.model.entity.req.MultiTypePayData;

public class AccountTitleProvider extends BaseItemProvider<MultiTypePayData, HLWBaseViewHolder> {
    public int viewType() {
        return 11;
    }

    public int layout() {
        return R.layout.item_title;
    }

    public void convert(HLWBaseViewHolder hLWBaseViewHolder, MultiTypePayData multiTypePayData, int i) {
        hLWBaseViewHolder.convertView.setTag(Boolean.valueOf(true));
        if ((multiTypePayData.getData() instanceof AccountDetailp) != 0) {
            AccountDetailp accountDetailp = (AccountDetailp) multiTypePayData.getData();
            hLWBaseViewHolder.setText(R.id.tv_date, StringUtils.emptyString(accountDetailp.getMonth()));
            hLWBaseViewHolder.setText(R.id.tv_total_income, accountDetailp.getRealTotalIn());
            hLWBaseViewHolder.setText(R.id.tv_total_out, accountDetailp.getRealTotalOut());
        }
    }
}
