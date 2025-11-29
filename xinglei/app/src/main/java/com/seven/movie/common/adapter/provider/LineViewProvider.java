package com.seven.movie.common.adapter.provider;

import android.view.View;
import android.view.ViewGroup;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.common.R;
import com.seven.movie.common.adapter.multi.MultiTypePoster;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;

/* loaded from: classes10.dex */
public class LineViewProvider extends BaseItemProvider<MultiTypePoster, HLWBaseViewHolder> {
    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int viewType() {
        return 5;
    }

    @Override // com.chad.library.adapter.base.provider.BaseItemProvider
    public int layout() {
        return R.layout.hview_poster_line;
    }

    public void convert(HLWBaseViewHolder hLWBaseViewHolder, MultiTypePoster multiTypePoster, int i) {
        View view = hLWBaseViewHolder.getView(R.id.v_poster_line);
        int lineDp = multiTypePoster.getLineDp();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = ArmsUtils.dip2px(this.mContext, lineDp);
        view.setLayoutParams(layoutParams);
    }
}
