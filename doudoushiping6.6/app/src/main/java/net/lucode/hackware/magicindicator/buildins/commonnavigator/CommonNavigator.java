package net.lucode.hackware.magicindicator.buildins.commonnavigator;

import android.content.Context;
import android.database.DataSetObserver;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.List;
import net.lucode.hackware.magicindicator.C19940R;
import net.lucode.hackware.magicindicator.C19962c;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.p524a.AbstractC19954a;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.p524a.AbstractC19955b;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.p524a.AbstractC19956c;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.p524a.AbstractC19957d;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.p525b.C19958a;
import net.lucode.hackware.magicindicator.p523a.AbstractC19946a;

/* loaded from: classes.dex */
public class CommonNavigator extends FrameLayout implements AbstractC19946a, C19962c.AbstractC19963a {

    /* renamed from: a */
    private HorizontalScrollView f61204a;

    /* renamed from: b */
    private LinearLayout f61205b;

    /* renamed from: c */
    private LinearLayout f61206c;

    /* renamed from: d */
    private AbstractC19956c f61207d;

    /* renamed from: e */
    private AbstractC19954a f61208e;

    /* renamed from: g */
    private boolean f61210g;

    /* renamed from: h */
    private boolean f61211h;

    /* renamed from: l */
    private int f61215l;

    /* renamed from: m */
    private int f61216m;

    /* renamed from: n */
    private boolean f61217n;

    /* renamed from: o */
    private boolean f61218o;

    /* renamed from: i */
    private float f61212i = 0.5f;

    /* renamed from: j */
    private boolean f61213j = true;

    /* renamed from: k */
    private boolean f61214k = true;

    /* renamed from: p */
    private boolean f61219p = true;

    /* renamed from: q */
    private List<C19958a> f61220q = new ArrayList();

    /* renamed from: r */
    private DataSetObserver f61221r = new DataSetObserver() { // from class: net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator.1
        @Override // android.database.DataSetObserver
        public void onInvalidated() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            CommonNavigator.this.f61209f.m8605c(CommonNavigator.this.f61208e.getCount());
            CommonNavigator.this.m8643k();
        }
    };

    /* renamed from: f */
    private C19962c f61209f = new C19962c();

    @Override // net.lucode.hackware.magicindicator.p523a.AbstractC19946a
    /* renamed from: b */
    public void mo8656b() {
    }

    public CommonNavigator(Context context) {
        super(context);
        this.f61209f.setNavigatorScrollListener(this);
    }

    @Override // net.lucode.hackware.magicindicator.p523a.AbstractC19946a
    /* renamed from: c */
    public void mo8653c() {
        AbstractC19954a aVar = this.f61208e;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    /* renamed from: d */
    public boolean m8650d() {
        return this.f61210g;
    }

    public void setAdjustMode(boolean z) {
        this.f61210g = z;
    }

    public AbstractC19954a getAdapter() {
        return this.f61208e;
    }

    public void setAdapter(AbstractC19954a aVar) {
        AbstractC19954a aVar2 = this.f61208e;
        if (aVar2 != aVar) {
            if (aVar2 != null) {
                aVar2.unregisterDataSetObserver(this.f61221r);
            }
            this.f61208e = aVar;
            AbstractC19954a aVar3 = this.f61208e;
            if (aVar3 != null) {
                aVar3.registerDataSetObserver(this.f61221r);
                this.f61209f.m8605c(this.f61208e.getCount());
                if (this.f61205b != null) {
                    this.f61208e.notifyDataSetChanged();
                    return;
                }
                return;
            }
            this.f61209f.m8605c(0);
            m8643k();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public void m8643k() {
        View view;
        removeAllViews();
        if (this.f61210g) {
            view = LayoutInflater.from(getContext()).inflate(C19940R.C19944layout.pager_navigator_layout_no_scroll, this);
        } else {
            view = LayoutInflater.from(getContext()).inflate(C19940R.C19944layout.pager_navigator_layout, this);
        }
        this.f61204a = (HorizontalScrollView) view.findViewById(C19940R.C19943id.scroll_view);
        this.f61205b = (LinearLayout) view.findViewById(C19940R.C19943id.title_container);
        this.f61205b.setPadding(this.f61216m, 0, this.f61215l, 0);
        this.f61206c = (LinearLayout) view.findViewById(C19940R.C19943id.indicator_container);
        if (this.f61217n) {
            this.f61206c.getParent().bringChildToFront(this.f61206c);
        }
        m8642l();
    }

    /* renamed from: l */
    private void m8642l() {
        LinearLayout.LayoutParams layoutParams;
        int a = this.f61209f.m8614a();
        for (int i = 0; i < a; i++) {
            AbstractC19957d titleView = this.f61208e.getTitleView(getContext(), i);
            if (titleView instanceof View) {
                View view = (View) titleView;
                if (this.f61210g) {
                    layoutParams = new LinearLayout.LayoutParams(0, -1);
                    layoutParams.weight = this.f61208e.getTitleWeight(getContext(), i);
                } else {
                    layoutParams = new LinearLayout.LayoutParams(-2, -1);
                }
                this.f61205b.addView(view, layoutParams);
            }
        }
        AbstractC19954a aVar = this.f61208e;
        if (aVar != null) {
            this.f61207d = aVar.getIndicator(getContext());
            if (this.f61207d instanceof View) {
                this.f61206c.addView((View) this.f61207d, new FrameLayout.LayoutParams(-1, -1));
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.f61208e != null) {
            m8641m();
            AbstractC19956c cVar = this.f61207d;
            if (cVar != null) {
                cVar.onPositionDataProvide(this.f61220q);
            }
            if (this.f61219p && this.f61209f.m8606c() == 0) {
                mo8659a(this.f61209f.m8609b());
                mo8658a(this.f61209f.m8609b(), 0.0f, 0);
            }
        }
    }

    /* renamed from: m */
    private void m8641m() {
        this.f61220q.clear();
        int a = this.f61209f.m8614a();
        for (int i = 0; i < a; i++) {
            C19958a aVar = new C19958a();
            View childAt = this.f61205b.getChildAt(i);
            if (childAt != null) {
                aVar.f61223a = childAt.getLeft();
                aVar.f61224b = childAt.getTop();
                aVar.f61225c = childAt.getRight();
                aVar.f61226d = childAt.getBottom();
                if (childAt instanceof AbstractC19955b) {
                    AbstractC19955b bVar = (AbstractC19955b) childAt;
                    aVar.f61227e = bVar.getContentLeft();
                    aVar.f61228f = bVar.getContentTop();
                    aVar.f61229g = bVar.getContentRight();
                    aVar.f61230h = bVar.getContentBottom();
                } else {
                    aVar.f61227e = aVar.f61223a;
                    aVar.f61228f = aVar.f61224b;
                    aVar.f61229g = aVar.f61225c;
                    aVar.f61230h = aVar.f61226d;
                }
            }
            this.f61220q.add(aVar);
        }
    }

    @Override // net.lucode.hackware.magicindicator.p523a.AbstractC19946a
    /* renamed from: a */
    public void mo8658a(int i, float f, int i2) {
        if (this.f61208e != null) {
            this.f61209f.m8612a(i, f, i2);
            AbstractC19956c cVar = this.f61207d;
            if (cVar != null) {
                cVar.onPageScrolled(i, f, i2);
            }
            if (this.f61204a != null && this.f61220q.size() > 0 && i >= 0 && i < this.f61220q.size()) {
                if (this.f61214k) {
                    int min = Math.min(this.f61220q.size() - 1, i);
                    int min2 = Math.min(this.f61220q.size() - 1, i + 1);
                    float e = this.f61220q.get(min).m8636e() - (this.f61204a.getWidth() * this.f61212i);
                    this.f61204a.scrollTo((int) (e + (((this.f61220q.get(min2).m8636e() - (this.f61204a.getWidth() * this.f61212i)) - e) * f)), 0);
                    return;
                }
                boolean z = this.f61211h;
            }
        }
    }

    public float getScrollPivotX() {
        return this.f61212i;
    }

    public void setScrollPivotX(float f) {
        this.f61212i = f;
    }

    @Override // net.lucode.hackware.magicindicator.p523a.AbstractC19946a
    /* renamed from: a */
    public void mo8659a(int i) {
        if (this.f61208e != null) {
            this.f61209f.m8613a(i);
            AbstractC19956c cVar = this.f61207d;
            if (cVar != null) {
                cVar.onPageSelected(i);
            }
        }
    }

    @Override // net.lucode.hackware.magicindicator.p523a.AbstractC19946a
    /* renamed from: b */
    public void mo8655b(int i) {
        if (this.f61208e != null) {
            this.f61209f.m8608b(i);
            AbstractC19956c cVar = this.f61207d;
            if (cVar != null) {
                cVar.onPageScrollStateChanged(i);
            }
        }
    }

    @Override // net.lucode.hackware.magicindicator.p523a.AbstractC19946a
    /* renamed from: a */
    public void mo8660a() {
        m8643k();
    }

    public AbstractC19956c getPagerIndicator() {
        return this.f61207d;
    }

    /* renamed from: e */
    public boolean m8649e() {
        return this.f61211h;
    }

    public void setEnablePivotScroll(boolean z) {
        this.f61211h = z;
    }

    @Override // net.lucode.hackware.magicindicator.C19962c.AbstractC19963a
    /* renamed from: a */
    public void mo8601a(int i, int i2, float f, boolean z) {
        LinearLayout linearLayout = this.f61205b;
        if (linearLayout != null) {
            View childAt = linearLayout.getChildAt(i);
            if (childAt instanceof AbstractC19957d) {
                ((AbstractC19957d) childAt).onEnter(i, i2, f, z);
            }
        }
    }

    @Override // net.lucode.hackware.magicindicator.C19962c.AbstractC19963a
    /* renamed from: b */
    public void mo8599b(int i, int i2, float f, boolean z) {
        LinearLayout linearLayout = this.f61205b;
        if (linearLayout != null) {
            View childAt = linearLayout.getChildAt(i);
            if (childAt instanceof AbstractC19957d) {
                ((AbstractC19957d) childAt).onLeave(i, i2, f, z);
            }
        }
    }

    /* renamed from: f */
    public boolean m8648f() {
        return this.f61213j;
    }

    public void setSmoothScroll(boolean z) {
        this.f61213j = z;
    }

    /* renamed from: g */
    public boolean m8647g() {
        return this.f61214k;
    }

    public void setFollowTouch(boolean z) {
        this.f61214k = z;
    }

    /* renamed from: h */
    public boolean m8646h() {
        return this.f61218o;
    }

    public void setSkimOver(boolean z) {
        this.f61218o = z;
        this.f61209f.m8610a(z);
    }

    @Override // net.lucode.hackware.magicindicator.C19962c.AbstractC19963a
    /* renamed from: a */
    public void mo8602a(int i, int i2) {
        LinearLayout linearLayout = this.f61205b;
        if (linearLayout != null) {
            View childAt = linearLayout.getChildAt(i);
            if (childAt instanceof AbstractC19957d) {
                ((AbstractC19957d) childAt).onSelected(i, i2);
            }
            if (!this.f61210g && !this.f61214k && this.f61204a != null && this.f61220q.size() > 0) {
                C19958a aVar = this.f61220q.get(Math.min(this.f61220q.size() - 1, i));
                if (this.f61211h) {
                    float e = aVar.m8636e() - (this.f61204a.getWidth() * this.f61212i);
                    if (this.f61213j) {
                        this.f61204a.smoothScrollTo((int) e, 0);
                    } else {
                        this.f61204a.scrollTo((int) e, 0);
                    }
                } else if (this.f61204a.getScrollX() > aVar.f61223a) {
                    if (this.f61213j) {
                        this.f61204a.smoothScrollTo(aVar.f61223a, 0);
                    } else {
                        this.f61204a.scrollTo(aVar.f61223a, 0);
                    }
                } else if (this.f61204a.getScrollX() + getWidth() >= aVar.f61225c) {
                } else {
                    if (this.f61213j) {
                        this.f61204a.smoothScrollTo(aVar.f61225c - getWidth(), 0);
                    } else {
                        this.f61204a.scrollTo(aVar.f61225c - getWidth(), 0);
                    }
                }
            }
        }
    }

    @Override // net.lucode.hackware.magicindicator.C19962c.AbstractC19963a
    /* renamed from: b */
    public void mo8600b(int i, int i2) {
        LinearLayout linearLayout = this.f61205b;
        if (linearLayout != null) {
            View childAt = linearLayout.getChildAt(i);
            if (childAt instanceof AbstractC19957d) {
                ((AbstractC19957d) childAt).onDeselected(i, i2);
            }
        }
    }

    /* renamed from: c */
    public AbstractC19957d m8652c(int i) {
        LinearLayout linearLayout = this.f61205b;
        if (linearLayout == null) {
            return null;
        }
        return (AbstractC19957d) linearLayout.getChildAt(i);
    }

    public LinearLayout getTitleContainer() {
        return this.f61205b;
    }

    public int getRightPadding() {
        return this.f61215l;
    }

    public void setRightPadding(int i) {
        this.f61215l = i;
    }

    public int getLeftPadding() {
        return this.f61216m;
    }

    public void setLeftPadding(int i) {
        this.f61216m = i;
    }

    /* renamed from: i */
    public boolean m8645i() {
        return this.f61217n;
    }

    public void setIndicatorOnTop(boolean z) {
        this.f61217n = z;
    }

    /* renamed from: j */
    public boolean m8644j() {
        return this.f61219p;
    }

    public void setReselectWhenLayout(boolean z) {
        this.f61219p = z;
    }
}
