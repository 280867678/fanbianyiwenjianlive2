package com.ogaclejapan.smarttablayout;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.viewpager.widget.PagerAdapter;
import com.ogaclejapan.smarttablayout.SmartTabLayout.TabProvider;

class SmartTabLayout$SimpleTabProvider implements TabProvider {
    private final LayoutInflater inflater;
    private final int tabViewLayoutId;
    private final int tabViewTextViewId;

    private SmartTabLayout$SimpleTabProvider(Context context, int i, int i2) {
        this.inflater = LayoutInflater.from(context);
        this.tabViewLayoutId = i;
        this.tabViewTextViewId = i2;
    }

    public View createTabView(ViewGroup viewGroup, int i, PagerAdapter pagerAdapter) {
        int i2 = this.tabViewLayoutId;
        TextView textView = null;
        viewGroup = i2 != -1 ? this.inflater.inflate(i2, viewGroup, false) : null;
        i2 = this.tabViewTextViewId;
        if (!(i2 == -1 || viewGroup == null)) {
            textView = (TextView) viewGroup.findViewById(i2);
        }
        if (textView == null && TextView.class.isInstance(viewGroup)) {
            textView = (TextView) viewGroup;
        }
        if (textView != null) {
            textView.setText(pagerAdapter.getPageTitle(i));
        }
        return viewGroup;
    }
}
