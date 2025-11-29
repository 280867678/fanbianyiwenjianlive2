package com.seven.movie.commonres.provider;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonres.widget.tablayout.PagerAdapterProxy;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;

/* loaded from: classes10.dex */
public class SearchResultTabProvider implements SmartTabLayout.TabProvider {
    private TextView mTvNum;
    private TextView mTvTitle;

    @Override // com.seven.movie.commonres.widget.tablayout.SmartTabLayout.TabProvider
    public View createTabView(ViewGroup viewGroup, int i, PagerAdapterProxy pagerAdapterProxy) {
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(C4053R.C4060layout.tab_search_result_text, viewGroup, false);
        this.mTvTitle = (TextView) inflate.findViewById(C4053R.C4058id.tv_title);
        this.mTvNum = (TextView) inflate.findViewById(C4053R.C4058id.tv_num);
        return inflate;
    }
}
