package com.seven.movie.commonres.provider;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonres.widget.tablayout.PagerAdapterProxy;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;

/* loaded from: classes10.dex */
public class SvideoTabProvider implements SmartTabLayout.TabProvider {
    private TextView tvTitle;

    @Override // com.seven.movie.commonres.widget.tablayout.SmartTabLayout.TabProvider
    public View createTabView(ViewGroup viewGroup, int i, PagerAdapterProxy pagerAdapterProxy) {
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(C4053R.C4060layout.tab_text, viewGroup, false);
        this.tvTitle = (TextView) inflate.findViewById(C4053R.C4058id.tv_title);
        this.tvTitle.setText(pagerAdapterProxy.getPageTitle(i));
        return inflate;
    }
}
