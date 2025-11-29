package com.seven.movie.pay.mvp.ui.adapter.provider;

import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.common.use.util.StringUtils;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.pay.bean.rep.AccountDetailp;
import com.seven.movie.pay.R;
import com.seven.movie.pay.mvp.model.entity.req.MultiTypePayData;

/* loaded from: classes2.dex */
public class AccountTitleProvider extends BaseItemProvider<MultiTypePayData, HLWBaseViewHolder> {
    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int viewType() {
        return 11;
    }

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int layout() {
        return R.layout.item_title;
    }

    public void convert(HLWBaseViewHolder hLWBaseViewHolder, MultiTypePayData multiTypePayData, int i) {
        hLWBaseViewHolder.convertView.setTag(true);
        if (multiTypePayData.getData() instanceof AccountDetailp) {
            AccountDetailp accountDetailp = (AccountDetailp) multiTypePayData.getData();
            hLWBaseViewHolder.setText(R.id.tv_date, StringUtils.emptyString(accountDetailp.getMonth()));
            hLWBaseViewHolder.setText(R.id.tv_total_income, accountDetailp.getRealTotalIn());
            hLWBaseViewHolder.setText(R.id.tv_total_out, accountDetailp.getRealTotalOut());
        }
    }
}
