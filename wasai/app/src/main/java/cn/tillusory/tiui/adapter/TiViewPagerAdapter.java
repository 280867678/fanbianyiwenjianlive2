package cn.tillusory.tiui.adapter;

import android.support.p025v4.view.PagerAdapter;
import android.view.View;
import android.view.ViewGroup;
import java.util.List;

/* loaded from: classes.dex */
public class TiViewPagerAdapter extends PagerAdapter {
    private List<? extends View> tiViewList;

    @Override // android.support.p025v4.view.PagerAdapter
    public boolean isViewFromObject(View view, Object obj) {
        return view == obj;
    }

    public TiViewPagerAdapter(List<? extends View> list) {
        this.tiViewList = list;
    }

    @Override // android.support.p025v4.view.PagerAdapter
    public int getCount() {
        return this.tiViewList.size();
    }

    @Override // android.support.p025v4.view.PagerAdapter
    public Object instantiateItem(ViewGroup viewGroup, int i) {
        View view = (View) this.tiViewList.get(i);
        viewGroup.addView(view);
        return view;
    }

    @Override // android.support.p025v4.view.PagerAdapter
    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        viewGroup.removeView((View) this.tiViewList.get(i));
    }
}
