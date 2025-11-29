package com.seven.movie.commonres.adapter;

import androidx.recyclerview.widget.RecyclerView.LayoutParams;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.common.use.util.StringUtils;
import com.jess.arms.utils.ArmsUtils;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.R$drawable;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.R$layout;
import com.seven.movie.commonservice.lvideo.bean.SearchTypep;

public class FilterTypeAdapter extends BaseQuickAdapter<SearchTypep, BaseViewHolder> {
    public FilterTypeAdapter() {
        super(R$layout.item_filter_classification);
    }

    public void onBindViewHolder(BaseViewHolder baseViewHolder, int i) {
        super.onBindViewHolder(baseViewHolder, i);
        LayoutParams layoutParams = (LayoutParams) baseViewHolder.itemView.getLayoutParams();
        layoutParams.width = (ArmsUtils.getScreenWidth(this.mContext) - (ArmsUtils.dip2px(this.mContext, 12.0f) * 4)) / 3;
        i = (int) DeviceUtils.dpToPixel(this.mContext, 12.0f);
        layoutParams.setMargins(0, 0, i, i);
    }

    protected void convert(BaseViewHolder baseViewHolder, SearchTypep searchTypep) {
        baseViewHolder.setText(R$id.tv_classification, StringUtils.emptyString(searchTypep.getName()));
        baseViewHolder.setGone(R$id.iv_select, searchTypep.isSelect());
        baseViewHolder.setBackgroundRes(R$id.tv_classification, searchTypep.isSelect() != null ? R$drawable.btn_classification_yellow_bg : R$drawable.btn_classification_grey_bg);
    }
}
