package com.seven.movie.commonres.adapter;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView.LayoutParams;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.jess.arms.utils.ArmsUtils;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.R$drawable;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.R$layout;
import com.seven.movie.commonservice.lvideo.bean.SearchTypep;

public class FilterClassificationHorizontalAdapter extends BaseQuickAdapter<SearchTypep, BaseViewHolder> {
    public static final int NORMAL_TYPE = 1;
    public static final int VERTCAL_TYPE = 2;
    private int type;

    public FilterClassificationHorizontalAdapter(int i) {
        super(R$layout.item_filter_classification);
        this.type = i;
    }

    public void onBindViewHolder(BaseViewHolder baseViewHolder, int i) {
        super.onBindViewHolder(baseViewHolder, i);
        LayoutParams layoutParams = (LayoutParams) baseViewHolder.itemView.getLayoutParams();
        layoutParams.width = (ArmsUtils.getScreenWidth(this.mContext) - (ArmsUtils.dip2px(this.mContext, 12.0f) * 4)) / 3;
        i = (int) DeviceUtils.dpToPixel(this.mContext, 12.0f);
        layoutParams.setMargins(0, 0, i, i);
    }

    protected void convert(BaseViewHolder baseViewHolder, SearchTypep searchTypep) {
        ImageView imageView = (ImageView) baseViewHolder.getView(R$id.iv_select);
        TextView textView = (TextView) baseViewHolder.getView(R$id.tv_classification);
        textView.setText(searchTypep.getName());
        imageView.setVisibility(searchTypep.isSelect() ? 0 : 8);
        textView.setBackgroundResource(searchTypep.isSelect() != null ? R$drawable.btn_classification_yellow_bg : R$drawable.btn_classification_grey_bg);
    }
}
