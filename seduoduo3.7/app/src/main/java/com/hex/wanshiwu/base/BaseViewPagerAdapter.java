package com.hex.wanshiwu.base;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.aiyouni.sdd67.R;
import com.jude.rollviewpager.HintView;
import com.jude.rollviewpager.OnItemClickListener;
import com.jude.rollviewpager.RollPagerView;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class BaseViewPagerAdapter<T> extends PagerAdapter implements ViewPager.OnPageChangeListener {

    /* renamed from: c */
    public List<T> f28546c;

    /* renamed from: d */
    public Context f28547d;

    /* renamed from: e */
    public RollPagerView f28548e;

    /* renamed from: f */
    public OnAutoViewPagerItemClickListener<T> f28549f;

    /* loaded from: classes2.dex */
    public interface OnAutoViewPagerItemClickListener<T> extends OnItemClickListener {
        /* renamed from: a */
        void mo9086a(int i, T t);
    }

    public BaseViewPagerAdapter(Context context, List<T> list, OnAutoViewPagerItemClickListener onAutoViewPagerItemClickListener) {
        this.f28546c = new ArrayList();
        this.f28547d = context;
        this.f28546c = list;
        this.f28549f = onAutoViewPagerItemClickListener;
    }

    /* renamed from: a */
    public abstract View mo14806a(ViewGroup viewGroup, int i, List<T> list);

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    /* renamed from: a */
    public void mo3499a(int i) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    /* renamed from: a */
    public void mo3498a(int i, float f, int i2) {
    }

    /* renamed from: a */
    public void m14968a(RollPagerView rollPagerView) {
        List<T> list = this.f28546c;
        if (list != null && list.size() != 0 && rollPagerView != null) {
            this.f28548e = rollPagerView;
            this.f28548e.setHintViewDelegate(new LoopHintViewDelegate());
            this.f28548e.setHintView(new IconHintView2(this.f28547d, R.drawable.dot_focus, R.drawable.dot_nomal));
            this.f28548e.setAdapter(this);
            this.f28548e.setOnItemClickListener(this.f28549f);
            if (this.f28546c.size() == 1) {
                this.f28548e.m8690c();
            }
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: a */
    public boolean mo8668a(View view, Object obj) {
        return view == obj;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    /* renamed from: b */
    public void mo3497b(int i) {
        this.f28548e.mo3497b(i % m14966d());
    }

    /* renamed from: c */
    public Context m14967c() {
        return this.f28547d;
    }

    /* renamed from: d */
    public int m14966d() {
        List<T> list = this.f28546c;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* loaded from: classes2.dex */
    private class LoopHintViewDelegate implements RollPagerView.HintViewDelegate {
        public LoopHintViewDelegate() {
        }

        @Override // com.jude.rollviewpager.RollPagerView.HintViewDelegate
        /* renamed from: a */
        public void mo8669a(int i, HintView hintView) {
            if (hintView != null && BaseViewPagerAdapter.this.m14966d() > 0) {
                hintView.setCurrent(i % BaseViewPagerAdapter.this.m14966d());
            }
        }

        @Override // com.jude.rollviewpager.RollPagerView.HintViewDelegate
        /* renamed from: a */
        public void mo8670a(int i, int i2, HintView hintView) {
            if (hintView != null) {
                hintView.mo8657a(BaseViewPagerAdapter.this.m14966d(), i2);
            }
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: a */
    public int mo8677a() {
        List<T> list = this.f28546c;
        if (list == null) {
            return 0;
        }
        return list.size() == 1 ? 1 : Integer.MAX_VALUE;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: a */
    public void mo8666a(ViewGroup viewGroup, int i, Object obj) {
        viewGroup.removeView((View) obj);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: a */
    public Object mo8667a(ViewGroup viewGroup, int i) {
        View a = mo14806a(viewGroup, i, (List) this.f28546c);
        viewGroup.addView(a);
        return a;
    }
}
