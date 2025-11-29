package com.seven.movie.commonres.adapter;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.common.use.util.StringUtils;
import com.jess.arms.utils.ArmsUtils;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonservice.lvideo.bean.SearchTypep;

/* loaded from: classes10.dex */
public class FilterTypeAdapter extends BaseQuickAdapter<SearchTypep, BaseViewHolder> {
    public FilterTypeAdapter() {
        super(C4053R.C4060layout.item_filter_classification);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void onBindViewHolder(BaseViewHolder baseViewHolder, int i) {
        super.onBindViewHolder((FilterTypeAdapter) baseViewHolder, i);
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) baseViewHolder.itemView.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) layoutParams).width = (ArmsUtils.getScreenWidth(this.mContext) - (ArmsUtils.dip2px(this.mContext, 12.0f) * 4)) / 3;
        int dpToPixel = (int) DeviceUtils.dpToPixel(this.mContext, 12.0f);
        layoutParams.setMargins(0, 0, dpToPixel, dpToPixel);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, SearchTypep searchTypep) {
        baseViewHolder.setText(C4053R.C4058id.tv_classification, StringUtils.emptyString(searchTypep.getName()));
        baseViewHolder.setGone(C4053R.C4058id.iv_select, searchTypep.isSelect());
        baseViewHolder.setBackgroundRes(C4053R.C4058id.tv_classification, searchTypep.isSelect() ? C4053R.C4057drawable.btn_classification_yellow_bg : C4053R.C4057drawable.btn_classification_grey_bg);
    }
}
