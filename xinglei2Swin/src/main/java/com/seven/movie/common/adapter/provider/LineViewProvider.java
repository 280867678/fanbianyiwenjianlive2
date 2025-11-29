package com.seven.movie.common.adapter.provider;

import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.common.R;
import com.seven.movie.common.adapter.multi.MultiTypePoster;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;

public class LineViewProvider extends BaseItemProvider<MultiTypePoster, HLWBaseViewHolder> {
    public int viewType() {
        return 5;
    }

    public int layout() {
        return R.layout.hview_poster_line;
    }

    public void convert(HLWBaseViewHolder hLWBaseViewHolder, MultiTypePoster multiTypePoster, int i) {
        hLWBaseViewHolder = hLWBaseViewHolder.getView(R.id.v_poster_line);
        multiTypePoster = multiTypePoster.getLineDp();
        i = hLWBaseViewHolder.getLayoutParams();
        i.height = ArmsUtils.dip2px(this.mContext, (float) multiTypePoster);
        hLWBaseViewHolder.setLayoutParams(i);
    }
}
