package com.seven.movie.commonres.provider;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.R$layout;
import com.seven.movie.commonres.widget.tablayout.PagerAdapterProxy;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout.TabProvider;

public class SearchResultTabProvider implements TabProvider {
    private TextView mTvNum;
    private TextView mTvTitle;

    public View createTabView(ViewGroup viewGroup, int i, PagerAdapterProxy pagerAdapterProxy) {
        viewGroup = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.tab_search_result_text, viewGroup, false);
        this.mTvTitle = (TextView) viewGroup.findViewById(R$id.tv_title);
        this.mTvNum = (TextView) viewGroup.findViewById(R$id.tv_num);
        return viewGroup;
    }
}
