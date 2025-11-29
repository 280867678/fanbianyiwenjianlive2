package com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator;

import android.content.Context;
import android.database.DataSetObserver;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import java.util.ArrayList;
import java.util.List;
import p067e.slzhibo.library.ui.view.widget.magicindicator.C5901b;
import p067e.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter;
import p067e.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import p067e.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerTitleView;
import p067e.slzhibo.library.ui.view.widget.magicindicator.p393d.AbstractC5905a;
import p067e.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.abs.AbstractC5909b;
import p067e.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.p397b.C5912a;

/* renamed from: com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.CommonNavigator */
/* loaded from: classes2.dex */
public class CommonNavigator extends FrameLayout implements AbstractC5905a, C5901b.AbstractC5902a {

    /* renamed from: b */
    public HorizontalScrollView f8760b;

    /* renamed from: c */
    public LinearLayout f8761c;

    /* renamed from: d */
    public LinearLayout f8762d;

    /* renamed from: e */
    public IPagerIndicator f8763e;

    /* renamed from: f */
    public CommonNavigatorAdapter f8764f;

    /* renamed from: h */
    public boolean f8766h;

    /* renamed from: i */
    public boolean f8767i;

    /* renamed from: m */
    public int f8771m;

    /* renamed from: n */
    public int f8772n;

    /* renamed from: o */
    public boolean f8773o;

    /* renamed from: j */
    public float f8768j = 0.5f;

    /* renamed from: k */
    public boolean f8769k = true;

    /* renamed from: l */
    public boolean f8770l = true;

    /* renamed from: p */
    public boolean f8774p = true;

    /* renamed from: q */
    public List<C5912a> f8775q = new ArrayList();

    /* renamed from: r */
    public DataSetObserver f8776r = new C2910a();

    /* renamed from: g */
    public C5901b f8765g = new C5901b();

    /* renamed from: com.slzhibo.library.ui.view.widget.magicindicator.buildins.commonnavigator.CommonNavigator$a */
    /* loaded from: classes2.dex */
    public class C2910a extends DataSetObserver {
        public C2910a() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            CommonNavigator.this.f8765g.m2084e(CommonNavigator.this.f8764f.mo2074a());
            CommonNavigator.this.m13835c();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
        }
    }

    public CommonNavigator(Context context) {
        super(context);
        this.f8765g.setNavigatorScrollListener(this);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p393d.AbstractC5905a
    /* renamed from: b */
    public void mo2077b() {
    }

    /* renamed from: d */
    public final void m13833d() {
        LinearLayout.LayoutParams layoutParams;
        int c = this.f8765g.m2087c();
        for (int i = 0; i < c; i++) {
            IPagerTitleView a = this.f8764f.mo2072a(getContext(), i);
            if (a instanceof View) {
                View view = (View) a;
                if (this.f8766h) {
                    layoutParams = new LinearLayout.LayoutParams(0, -1);
                    layoutParams.weight = this.f8764f.m2069b(getContext(), i);
                } else {
                    layoutParams = new LinearLayout.LayoutParams(-2, -1);
                }
                this.f8761c.addView(view, layoutParams);
            }
        }
        CommonNavigatorAdapter aVar = this.f8764f;
        if (aVar != null) {
            this.f8763e = aVar.mo2073a(getContext());
            if (this.f8763e instanceof View) {
                this.f8762d.addView((View) this.f8763e, new FrameLayout.LayoutParams(-1, -1));
            }
        }
    }

    /* renamed from: e */
    public final void m13832e() {
        this.f8775q.clear();
        int c = this.f8765g.m2087c();
        for (int i = 0; i < c; i++) {
            C5912a aVar = new C5912a();
            View childAt = this.f8761c.getChildAt(i);
            if (childAt != null) {
                aVar.f19684a = childAt.getLeft();
                aVar.f19685b = childAt.getTop();
                aVar.f19686c = childAt.getRight();
                aVar.f19687d = childAt.getBottom();
                if (childAt instanceof AbstractC5909b) {
                    AbstractC5909b bVar = (AbstractC5909b) childAt;
                    aVar.f19688e = bVar.getContentLeft();
                    aVar.f19689f = bVar.getContentTop();
                    aVar.f19690g = bVar.getContentRight();
                    aVar.f19691h = bVar.getContentBottom();
                } else {
                    aVar.f19688e = aVar.f19684a;
                    aVar.f19689f = aVar.f19685b;
                    aVar.f19690g = aVar.f19686c;
                    aVar.f19691h = aVar.f19687d;
                }
            }
            this.f8775q.add(aVar);
        }
    }

    public CommonNavigatorAdapter getAdapter() {
        return this.f8764f;
    }

    public int getLeftPadding() {
        return this.f8772n;
    }

    public IPagerIndicator getPagerIndicator() {
        return this.f8763e;
    }

    public int getRightPadding() {
        return this.f8771m;
    }

    public float getScrollPivotX() {
        return this.f8768j;
    }

    public LinearLayout getTitleContainer() {
        return this.f8761c;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.f8764f != null) {
            m13832e();
            IPagerIndicator cVar = this.f8763e;
            if (cVar != null) {
                cVar.mo2067a(this.f8775q);
            }
            if (this.f8774p && this.f8765g.m2090b() == 0) {
                onPageSelected(this.f8765g.m2095a());
                onPageScrolled(this.f8765g.m2095a(), 0.0f, 0);
            }
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p393d.AbstractC5905a
    public void onPageScrollStateChanged(int i) {
        if (this.f8764f != null) {
            this.f8765g.m2086c(i);
            IPagerIndicator cVar = this.f8763e;
            if (cVar != null) {
                cVar.onPageScrollStateChanged(i);
            }
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p393d.AbstractC5905a
    public void onPageScrolled(int i, float f, int i2) {
        if (this.f8764f != null) {
            this.f8765g.m2093a(i, f, i2);
            IPagerIndicator cVar = this.f8763e;
            if (cVar != null) {
                cVar.onPageScrolled(i, f, i2);
            }
            if (this.f8760b != null && this.f8775q.size() > 0 && i >= 0 && i < this.f8775q.size() && this.f8770l) {
                int min = Math.min(this.f8775q.size() - 1, i);
                int min2 = Math.min(this.f8775q.size() - 1, i + 1);
                float a = this.f8775q.get(min).m2062a() - (this.f8760b.getWidth() * this.f8768j);
                this.f8760b.scrollTo((int) (a + (((this.f8775q.get(min2).m2062a() - (this.f8760b.getWidth() * this.f8768j)) - a) * f)), 0);
            }
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p393d.AbstractC5905a
    public void onPageSelected(int i) {
        if (this.f8764f != null) {
            this.f8765g.m2085d(i);
            IPagerIndicator cVar = this.f8763e;
            if (cVar != null) {
                cVar.onPageSelected(i);
            }
        }
    }

    public void setAdapter(CommonNavigatorAdapter aVar) {
        CommonNavigatorAdapter aVar2 = this.f8764f;
        if (aVar2 != aVar) {
            if (aVar2 != null) {
                aVar2.m2068b(this.f8776r);
            }
            this.f8764f = aVar;
            CommonNavigatorAdapter aVar3 = this.f8764f;
            if (aVar3 != null) {
                aVar3.m2071a(this.f8776r);
                this.f8765g.m2084e(this.f8764f.mo2074a());
                if (this.f8761c != null) {
                    this.f8764f.m2070b();
                    return;
                }
                return;
            }
            this.f8765g.m2084e(0);
            m13835c();
        }
    }

    public void setAdjustMode(boolean z) {
        this.f8766h = z;
    }

    public void setEnablePivotScroll(boolean z) {
        this.f8767i = z;
    }

    public void setFollowTouch(boolean z) {
        this.f8770l = z;
    }

    public void setIndicatorOnTop(boolean z) {
        this.f8773o = z;
    }

    public void setLeftPadding(int i) {
        this.f8772n = i;
    }

    public void setReselectWhenLayout(boolean z) {
        this.f8774p = z;
    }

    public void setRightPadding(int i) {
        this.f8771m = i;
    }

    public void setScrollPivotX(float f) {
        this.f8768j = f;
    }

    public void setSkimOver(boolean z) {
        this.f8765g.m2091a(z);
    }

    public void setSmoothScroll(boolean z) {
        this.f8769k = z;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p393d.AbstractC5905a
    /* renamed from: a */
    public void mo2078a() {
        m13835c();
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.C5901b.AbstractC5902a
    /* renamed from: b */
    public void mo2080b(int i, int i2, float f, boolean z) {
        LinearLayout linearLayout = this.f8761c;
        if (linearLayout != null) {
            View childAt = linearLayout.getChildAt(i);
            if (childAt instanceof IPagerTitleView) {
                ((IPagerTitleView) childAt).mo2063b(i, i2, f, z);
            }
        }
    }

    /* renamed from: c */
    public final void m13835c() {
        View view;
        removeAllViews();
        if (this.f8766h) {
            view = LayoutInflater.from(getContext()).inflate(R$layout.fq_pager_navigator_layout_no_scroll, this);
        } else {
            view = LayoutInflater.from(getContext()).inflate(R$layout.fq_pager_navigator_layout, this);
        }
        this.f8760b = (HorizontalScrollView) view.findViewById(R$id.scroll_view);
        this.f8761c = (LinearLayout) view.findViewById(R$id.title_container);
        this.f8761c.setPadding(this.f8772n, 0, this.f8771m, 0);
        this.f8762d = (LinearLayout) view.findViewById(R$id.indicator_container);
        if (this.f8773o) {
            this.f8762d.getParent().bringChildToFront(this.f8762d);
        }
        m13833d();
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.C5901b.AbstractC5902a
    /* renamed from: a */
    public void mo2082a(int i, int i2, float f, boolean z) {
        LinearLayout linearLayout = this.f8761c;
        if (linearLayout != null) {
            View childAt = linearLayout.getChildAt(i);
            if (childAt instanceof IPagerTitleView) {
                ((IPagerTitleView) childAt).mo2065a(i, i2, f, z);
            }
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.C5901b.AbstractC5902a
    /* renamed from: b */
    public void mo2081b(int i, int i2) {
        LinearLayout linearLayout = this.f8761c;
        if (linearLayout != null) {
            View childAt = linearLayout.getChildAt(i);
            if (childAt instanceof IPagerTitleView) {
                ((IPagerTitleView) childAt).mo2064b(i, i2);
            }
            if (!this.f8766h && !this.f8770l && this.f8760b != null && this.f8775q.size() > 0) {
                C5912a aVar = this.f8775q.get(Math.min(this.f8775q.size() - 1, i));
                if (this.f8767i) {
                    float a = aVar.m2062a() - (this.f8760b.getWidth() * this.f8768j);
                    if (this.f8769k) {
                        this.f8760b.smoothScrollTo((int) a, 0);
                    } else {
                        this.f8760b.scrollTo((int) a, 0);
                    }
                } else {
                    int scrollX = this.f8760b.getScrollX();
                    int i3 = aVar.f19684a;
                    if (scrollX <= i3) {
                        int scrollX2 = this.f8760b.getScrollX() + getWidth();
                        int i4 = aVar.f19686c;
                        if (scrollX2 >= i4) {
                            return;
                        }
                        if (this.f8769k) {
                            this.f8760b.smoothScrollTo(i4 - getWidth(), 0);
                        } else {
                            this.f8760b.scrollTo(i4 - getWidth(), 0);
                        }
                    } else if (this.f8769k) {
                        this.f8760b.smoothScrollTo(i3, 0);
                    } else {
                        this.f8760b.scrollTo(i3, 0);
                    }
                }
            }
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.C5901b.AbstractC5902a
    /* renamed from: a */
    public void mo2083a(int i, int i2) {
        LinearLayout linearLayout = this.f8761c;
        if (linearLayout != null) {
            View childAt = linearLayout.getChildAt(i);
            if (childAt instanceof IPagerTitleView) {
                ((IPagerTitleView) childAt).mo2066a(i, i2);
            }
        }
    }
}
