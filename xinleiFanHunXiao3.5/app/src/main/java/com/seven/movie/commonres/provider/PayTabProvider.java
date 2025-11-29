package com.seven.movie.commonres.provider;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonres.widget.tablayout.PagerAdapterProxy;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;

/* loaded from: classes10.dex */
public class PayTabProvider implements SmartTabLayout.TabProvider {
    private int color;
    private View point;
    private int size;
    private TextView tvTitle;

    public PayTabProvider() {
    }

    public PayTabProvider(int i, int i2) {
        this.color = i;
        this.size = i2;
    }

    @Override // com.seven.movie.commonres.widget.tablayout.SmartTabLayout.TabProvider
    public View createTabView(ViewGroup viewGroup, int i, PagerAdapterProxy pagerAdapterProxy) {
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(C4053R.C4060layout.tab_text, viewGroup, false);
        this.tvTitle = (TextView) inflate.findViewById(C4053R.C4058id.tv_title);
        this.point = inflate.findViewById(C4053R.C4058id.v_point);
        this.tvTitle.setText(pagerAdapterProxy.getPageTitle(i));
        if (this.color != 0) {
            TextView textView = this.tvTitle;
            textView.setTextColor(ContextCompat.getColor(textView.getContext(), this.color));
        }
        int i2 = this.size;
        if (i2 != 0) {
            this.tvTitle.setTextSize(i2);
        }
        return inflate;
    }
}
