package com.tencent.qcloud.tim.uikit.modules.chat.layout.inputmore;

import android.content.Context;
import android.support.p025v4.view.PagerAdapter;
import android.support.p025v4.view.ViewPager;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.ListAdapter;
import com.tencent.qcloud.tim.uikit.C4267R;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class ActionsPagerAdapter extends PagerAdapter {
    private int actionHeight;
    private int actionWidth;
    private final Context mContext;
    private final int mGridViewCount;
    private final List<InputMoreActionUnit> mInputMoreList;
    private final ViewPager mViewPager;
    private final int ITEM_COUNT_PER_GRID_VIEW = 8;
    private final int COLUMN_COUNT = 4;

    @Override // android.support.p025v4.view.PagerAdapter
    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
    }

    @Override // android.support.p025v4.view.PagerAdapter
    public int getItemPosition(Object obj) {
        return -2;
    }

    @Override // android.support.p025v4.view.PagerAdapter
    public boolean isViewFromObject(View view, Object obj) {
        return view == obj;
    }

    public ActionsPagerAdapter(ViewPager viewPager, List<InputMoreActionUnit> list) {
        this.mContext = viewPager.getContext();
        this.mInputMoreList = new ArrayList(list);
        this.mViewPager = viewPager;
        this.mGridViewCount = ((list.size() + 8) - 1) / 8;
    }

    @Override // android.support.p025v4.view.PagerAdapter
    public Object instantiateItem(ViewGroup viewGroup, int i) {
        int i2 = (i + 1) * 8;
        if (i2 > this.mInputMoreList.size()) {
            i2 = this.mInputMoreList.size();
        }
        List<InputMoreActionUnit> subList = this.mInputMoreList.subList(i * 8, i2);
        GridView gridView = new GridView(this.mContext);
        gridView.setAdapter((ListAdapter) new ActionsGridViewAdapter(this.mContext, subList));
        if (this.mInputMoreList.size() >= 4) {
            gridView.setNumColumns(4);
            viewGroup.post(new Runnable() { // from class: com.tencent.qcloud.tim.uikit.modules.chat.layout.inputmore.ActionsPagerAdapter.1
                @Override // java.lang.Runnable
                public void run() {
                    ViewGroup.LayoutParams layoutParams = ActionsPagerAdapter.this.mViewPager.getLayoutParams();
                    layoutParams.height = ActionsPagerAdapter.this.actionHeight;
                    ActionsPagerAdapter.this.mViewPager.setLayoutParams(layoutParams);
                }
            });
        } else {
            gridView.setNumColumns(this.mInputMoreList.size());
            viewGroup.post(new Runnable() { // from class: com.tencent.qcloud.tim.uikit.modules.chat.layout.inputmore.ActionsPagerAdapter.2
                @Override // java.lang.Runnable
                public void run() {
                    ViewGroup.LayoutParams layoutParams = ActionsPagerAdapter.this.mViewPager.getLayoutParams();
                    layoutParams.height = ActionsPagerAdapter.this.actionHeight;
                    ActionsPagerAdapter.this.mViewPager.setLayoutParams(layoutParams);
                }
            });
        }
        gridView.setSelector(C4267R.color.transparent);
        gridView.setHorizontalSpacing(96);
        gridView.setVerticalSpacing(60);
        gridView.setGravity(17);
        gridView.setTag(Integer.valueOf(i));
        gridView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.tencent.qcloud.tim.uikit.modules.chat.layout.inputmore.ActionsPagerAdapter.3
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i3, long j) {
                ((InputMoreActionUnit) ActionsPagerAdapter.this.mInputMoreList.get((((Integer) adapterView.getTag()).intValue() * 8) + i3)).getOnClickListener().onClick(view);
            }
        });
        viewGroup.addView(gridView);
        return gridView;
    }

    @Override // android.support.p025v4.view.PagerAdapter
    public int getCount() {
        return this.mGridViewCount;
    }
}
