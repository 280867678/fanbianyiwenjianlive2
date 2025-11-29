package com.slzhibo.library.ui.view.gift.giftpanel;

import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import java.util.List;

public class ViewPagerAdapter extends PagerAdapter {
    private List<View> views;

    public boolean isViewFromObject(View view, Object obj) {
        return view == obj;
    }

    public ViewPagerAdapter(List<View> list) {
        this.views = list;
    }

    public int getCount() {
        List list = this.views;
        return list != null ? list.size() : 0;
    }

    public Object instantiateItem(ViewGroup viewGroup, int i) {
        if (i < this.views.size()) {
            viewGroup.addView((View) this.views.get(i), 0);
        }
        return this.views.get(i);
    }

    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        if (i < this.views.size()) {
            viewGroup.removeView((View) this.views.get(i));
        }
    }
}
