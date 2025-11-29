package com.seven.movie.commonres.provider;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.R$layout;
import com.seven.movie.commonres.widget.tablayout.PagerAdapterProxy;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout.TabProvider;

public class PayTabProvider implements TabProvider {
    private int color;
    private View point;
    private int size;
    private TextView tvTitle;

    public PayTabProvider(int i, int i2) {
        this.color = i;
        this.size = i2;
    }

    public View createTabView(ViewGroup viewGroup, int i, PagerAdapterProxy pagerAdapterProxy) {
        viewGroup = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.tab_text, viewGroup, false);
        this.tvTitle = (TextView) viewGroup.findViewById(R$id.tv_title);
        this.point = viewGroup.findViewById(R$id.v_point);
        this.tvTitle.setText(pagerAdapterProxy.getPageTitle(i));
        if (this.color != 0) {
            i = this.tvTitle;
            i.setTextColor(ContextCompat.getColor(i.getContext(), this.color));
        }
        i = this.size;
        if (i != 0) {
            this.tvTitle.setTextSize((float) i);
        }
        return viewGroup;
    }
}
