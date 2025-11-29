package com.jude.rollviewpager.adapter;

import android.database.DataSetObserver;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.jude.rollviewpager.HintView;
import com.jude.rollviewpager.RollPagerView;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes2.dex */
public abstract class LoopPagerAdapter extends PagerAdapter {

    /* renamed from: c */
    public RollPagerView f32499c;

    /* renamed from: d */
    public ArrayList<View> f32500d;

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: a */
    public int mo8665a(Object obj) {
        return -2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: a */
    public void mo8676a(DataSetObserver dataSetObserver) {
        super.mo8676a(dataSetObserver);
        m8672d();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: a */
    public boolean mo8668a(View view, Object obj) {
        return view == obj;
    }

    /* renamed from: b */
    public final View m8675b(ViewGroup viewGroup, int i) {
        Iterator<View> it = this.f32500d.iterator();
        while (it.hasNext()) {
            View next = it.next();
            if (((Integer) next.getTag()).intValue() == i && next.getParent() == null) {
                return next;
            }
        }
        View c = m8673c(viewGroup, i);
        c.setTag(Integer.valueOf(i));
        this.f32500d.add(c);
        return c;
    }

    /* renamed from: c */
    public abstract int m8674c();

    /* renamed from: c */
    public abstract View m8673c(ViewGroup viewGroup, int i);

    /* renamed from: d */
    public final void m8672d() {
        if (this.f32499c.getViewPager().getCurrentItem() == 0 && m8674c() > 0) {
            m8671e(1073741823 - (1073741823 % m8674c()));
        }
    }

    /* renamed from: e */
    public final void m8671e(int i) {
        try {
            Field declaredField = ViewPager.class.getDeclaredField("j");
            declaredField.setAccessible(true);
            declaredField.set(this.f32499c.getViewPager(), Integer.valueOf(i));
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        } catch (NoSuchFieldException e2) {
            e2.printStackTrace();
        }
    }

    /* loaded from: classes2.dex */
    private class LoopHintViewDelegate implements RollPagerView.HintViewDelegate {
        public final /* synthetic */ LoopPagerAdapter this$0;

        @Override // com.jude.rollviewpager.RollPagerView.HintViewDelegate
        /* renamed from: a */
        public void mo8669a(int i, HintView hintView) {
            if (hintView != null && this.this$0.m8674c() > 0) {
                hintView.setCurrent(i % this.this$0.m8674c());
            }
        }

        @Override // com.jude.rollviewpager.RollPagerView.HintViewDelegate
        /* renamed from: a */
        public void mo8670a(int i, int i2, HintView hintView) {
            if (hintView != null) {
                hintView.mo8657a(this.this$0.m8674c(), i2);
            }
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: a */
    public void mo8666a(ViewGroup viewGroup, int i, Object obj) {
        viewGroup.removeView((View) obj);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: a */
    public Object mo8667a(ViewGroup viewGroup, int i) {
        View b = m8675b(viewGroup, i % m8674c());
        viewGroup.addView(b);
        return b;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @Deprecated
    /* renamed from: a */
    public final int mo8677a() {
        if (m8674c() <= 0) {
            return m8674c();
        }
        return Integer.MAX_VALUE;
    }
}
