package com.wasai.apk.view.tab;

import android.content.Context;
import android.support.p025v4.view.ViewPager;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;

/* loaded from: classes2.dex */
public class TabPagerLayout extends HorizontalScrollView implements View.OnClickListener, ViewGroup.OnHierarchyChangeListener {

    /* renamed from: a */
    private int f23453a = -1;

    /* renamed from: b */
    private LinearLayout f23454b;

    /* renamed from: c */
    private ViewPager f23455c;

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public void onChildViewRemoved(View view, View view2) {
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
    }

    public TabPagerLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m3462a();
    }

    /* renamed from: a */
    private void m3462a() {
        setScrollBarSize(0);
        setHorizontalScrollBarEnabled(false);
        setFillViewport(true);
        this.f23454b = new LinearLayout(getContext());
        this.f23454b.setOrientation(0);
        this.f23454b.setGravity(1);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        this.f23454b.setOnHierarchyChangeListener(this);
        super.addView(this.f23454b, layoutParams);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    /* renamed from: a */
    public final void m3461a(ViewPager viewPager) {
        this.f23455c = viewPager;
        this.f23455c.addOnPageChangeListener(new ViewPager.C0472j() { // from class: com.wasai.apk.view.tab.TabPagerLayout.1
            @Override // android.support.p025v4.view.ViewPager.C0472j, android.support.p025v4.view.ViewPager.AbstractC0467f
            public void onPageSelected(int i) {
                TabPagerLayout.this.setSelected(i);
            }
        });
        this.f23454b.removeAllViews();
        if (viewPager.getAdapter() instanceof TabFragmentAdapter) {
            TabFragmentAdapter hVar = (TabFragmentAdapter) viewPager.getAdapter();
            int count = hVar.getCount();
            for (int i = 0; i < count; i++) {
                FragmentParam a = hVar.m3441a(i);
                TabPagerViewHolder c = a.m3453c();
                if (c != null) {
                    c.f23486a.setTag(Integer.valueOf(i));
                    addView(c.f23486a);
                    c.mo3422a(a.m3459a());
                }
            }
            setSelected(this.f23455c.getCurrentItem());
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view) {
        this.f23454b.addView(view);
    }

    public final void setGravity(int i) {
        this.f23454b.setGravity(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSelected(int i) {
        if (this.f23453a != i && i >= 0) {
            final View view = null;
            int childCount = this.f23454b.getChildCount();
            int i2 = 0;
            while (i2 < childCount) {
                View childAt = this.f23454b.getChildAt(i2);
                childAt.setSelected(i2 == i);
                if (i2 == i) {
                    view = childAt;
                }
                i2++;
            }
            this.f23455c.setCurrentItem(i);
            if (this.f23455c.getAdapter() instanceof TabFragmentAdapter) {
                TabFragmentAdapter hVar = (TabFragmentAdapter) this.f23455c.getAdapter();
                int i3 = this.f23453a;
                if (i3 >= 0) {
                    hVar.m3441a(i3).m3453c().mo3421b();
                }
                hVar.m3441a(i).m3453c().mo3423a();
                this.f23453a = i;
                post(new Runnable() { // from class: com.wasai.apk.view.tab.TabPagerLayout.2
                    @Override // java.lang.Runnable
                    public void run() {
                        TabPagerLayout.this.requestLayout();
                        View view2 = view;
                        if (view2 != null) {
                            TabPagerLayout.this.smoothScrollTo((view2.getLeft() + (view.getWidth() / 2)) - (TabPagerLayout.this.getWidth() / 2), 0);
                        }
                    }
                });
            }
        }
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public void onChildViewAdded(View view, View view2) {
        if (view2.getId() == -1) {
            view2.setId(View.generateViewId());
        }
        view2.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        setSelected(((Integer) view.getTag()).intValue());
    }

    public ViewGroup getViewGroup() {
        return this.f23454b;
    }
}
