package net.lucode.hackware.magicindicator.buildins.commonnavigator;

import android.content.Context;
import android.database.DataSetObserver;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.List;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.a.b;
import net.lucode.hackware.magicindicator.c;
import net.lucode.hackware.magicindicator.d;

/* loaded from: classes.dex */
public class CommonNavigator extends FrameLayout implements net.lucode.hackware.magicindicator.g.a, c.a {

    /* renamed from: a  reason: collision with root package name */
    private HorizontalScrollView f13022a;

    /* renamed from: b  reason: collision with root package name */
    private LinearLayout f13023b;

    /* renamed from: c  reason: collision with root package name */
    private LinearLayout f13024c;

    /* renamed from: d  reason: collision with root package name */
    private net.lucode.hackware.magicindicator.buildins.commonnavigator.a.c f13025d;

    /* renamed from: e  reason: collision with root package name */
    private net.lucode.hackware.magicindicator.buildins.commonnavigator.a.a f13026e;

    /* renamed from: g  reason: collision with root package name */
    private boolean f13028g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f13029h;
    private int l;
    private int m;
    private boolean n;
    private boolean o;

    /* renamed from: i  reason: collision with root package name */
    private float f13030i = 0.5f;

    /* renamed from: j  reason: collision with root package name */
    private boolean f13031j = true;

    /* renamed from: k  reason: collision with root package name */
    private boolean f13032k = true;
    private boolean p = true;
    private List<net.lucode.hackware.magicindicator.buildins.commonnavigator.b.a> q = new ArrayList();
    private DataSetObserver r = new a();

    /* renamed from: f  reason: collision with root package name */
    private c f13027f = new c();

    /* loaded from: classes.dex */
    class a extends DataSetObserver {
        a() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            CommonNavigator.this.f13027f.c(CommonNavigator.this.f13026e.a());
            CommonNavigator.this.k();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
        }
    }

    public CommonNavigator(Context context) {
        super(context);
        this.f13027f.a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        View view;
        removeAllViews();
        if (this.f13028g) {
            view = LayoutInflater.from(getContext()).inflate(d.i.pager_navigator_layout_no_scroll, this);
        } else {
            view = LayoutInflater.from(getContext()).inflate(d.i.pager_navigator_layout, this);
        }
        this.f13022a = (HorizontalScrollView) view.findViewById(d.g.scroll_view);
        this.f13023b = (LinearLayout) view.findViewById(d.g.title_container);
        this.f13023b.setPadding(this.m, 0, this.l, 0);
        this.f13024c = (LinearLayout) view.findViewById(d.g.indicator_container);
        if (this.n) {
            this.f13024c.getParent().bringChildToFront(this.f13024c);
        }
        l();
    }

    private void l() {
        LinearLayout.LayoutParams layoutParams;
        int c2 = this.f13027f.c();
        for (int i2 = 0; i2 < c2; i2++) {
            net.lucode.hackware.magicindicator.buildins.commonnavigator.a.d a2 = this.f13026e.a(getContext(), i2);
            if (a2 instanceof View) {
                View view = (View) a2;
                if (this.f13028g) {
                    layoutParams = new LinearLayout.LayoutParams(0, -1);
                    layoutParams.weight = this.f13026e.b(getContext(), i2);
                } else {
                    layoutParams = new LinearLayout.LayoutParams(-2, -1);
                }
                this.f13023b.addView(view, layoutParams);
            }
        }
        net.lucode.hackware.magicindicator.buildins.commonnavigator.a.a aVar = this.f13026e;
        if (aVar != null) {
            this.f13025d = aVar.a(getContext());
            if (this.f13025d instanceof View) {
                this.f13024c.addView((View) this.f13025d, new FrameLayout.LayoutParams(-1, -1));
            }
        }
    }

    private void m() {
        this.q.clear();
        int c2 = this.f13027f.c();
        for (int i2 = 0; i2 < c2; i2++) {
            net.lucode.hackware.magicindicator.buildins.commonnavigator.b.a aVar = new net.lucode.hackware.magicindicator.buildins.commonnavigator.b.a();
            View childAt = this.f13023b.getChildAt(i2);
            if (childAt != null) {
                aVar.f13035a = childAt.getLeft();
                aVar.f13036b = childAt.getTop();
                aVar.f13037c = childAt.getRight();
                aVar.f13038d = childAt.getBottom();
                if (childAt instanceof b) {
                    b bVar = (b) childAt;
                    aVar.f13039e = bVar.getContentLeft();
                    aVar.f13040f = bVar.getContentTop();
                    aVar.f13041g = bVar.getContentRight();
                    aVar.f13042h = bVar.getContentBottom();
                } else {
                    aVar.f13039e = aVar.f13035a;
                    aVar.f13040f = aVar.f13036b;
                    aVar.f13041g = aVar.f13037c;
                    aVar.f13042h = aVar.f13038d;
                }
            }
            this.q.add(aVar);
        }
    }

    @Override // net.lucode.hackware.magicindicator.g.a
    public void c() {
    }

    public boolean d() {
        return this.f13028g;
    }

    public boolean e() {
        return this.f13029h;
    }

    public boolean f() {
        return this.f13032k;
    }

    public boolean g() {
        return this.n;
    }

    public net.lucode.hackware.magicindicator.buildins.commonnavigator.a.a getAdapter() {
        return this.f13026e;
    }

    public int getLeftPadding() {
        return this.m;
    }

    public net.lucode.hackware.magicindicator.buildins.commonnavigator.a.c getPagerIndicator() {
        return this.f13025d;
    }

    public int getRightPadding() {
        return this.l;
    }

    public float getScrollPivotX() {
        return this.f13030i;
    }

    public LinearLayout getTitleContainer() {
        return this.f13023b;
    }

    public boolean h() {
        return this.p;
    }

    public boolean i() {
        return this.o;
    }

    public boolean j() {
        return this.f13031j;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        if (this.f13026e != null) {
            m();
            net.lucode.hackware.magicindicator.buildins.commonnavigator.a.c cVar = this.f13025d;
            if (cVar != null) {
                cVar.a(this.q);
            }
            if (this.p && this.f13027f.b() == 0) {
                onPageSelected(this.f13027f.a());
                onPageScrolled(this.f13027f.a(), CropImageView.DEFAULT_ASPECT_RATIO, 0);
            }
        }
    }

    @Override // net.lucode.hackware.magicindicator.g.a
    public void onPageScrollStateChanged(int i2) {
        if (this.f13026e != null) {
            this.f13027f.a(i2);
            net.lucode.hackware.magicindicator.buildins.commonnavigator.a.c cVar = this.f13025d;
            if (cVar != null) {
                cVar.onPageScrollStateChanged(i2);
            }
        }
    }

    @Override // net.lucode.hackware.magicindicator.g.a
    public void onPageScrolled(int i2, float f2, int i3) {
        if (this.f13026e != null) {
            this.f13027f.a(i2, f2, i3);
            net.lucode.hackware.magicindicator.buildins.commonnavigator.a.c cVar = this.f13025d;
            if (cVar != null) {
                cVar.onPageScrolled(i2, f2, i3);
            }
            if (this.f13022a != null && this.q.size() > 0 && i2 >= 0 && i2 < this.q.size() && this.f13032k) {
                int min = Math.min(this.q.size() - 1, i2);
                int min2 = Math.min(this.q.size() - 1, i2 + 1);
                float d2 = this.q.get(min).d() - (this.f13022a.getWidth() * this.f13030i);
                this.f13022a.scrollTo((int) (d2 + (((this.q.get(min2).d() - (this.f13022a.getWidth() * this.f13030i)) - d2) * f2)), 0);
            }
        }
    }

    @Override // net.lucode.hackware.magicindicator.g.a
    public void onPageSelected(int i2) {
        if (this.f13026e != null) {
            this.f13027f.b(i2);
            net.lucode.hackware.magicindicator.buildins.commonnavigator.a.c cVar = this.f13025d;
            if (cVar != null) {
                cVar.onPageSelected(i2);
            }
        }
    }

    public void setAdapter(net.lucode.hackware.magicindicator.buildins.commonnavigator.a.a aVar) {
        net.lucode.hackware.magicindicator.buildins.commonnavigator.a.a aVar2 = this.f13026e;
        if (aVar2 != aVar) {
            if (aVar2 != null) {
                aVar2.b(this.r);
            }
            this.f13026e = aVar;
            net.lucode.hackware.magicindicator.buildins.commonnavigator.a.a aVar3 = this.f13026e;
            if (aVar3 != null) {
                aVar3.a(this.r);
                this.f13027f.c(this.f13026e.a());
                if (this.f13023b != null) {
                    this.f13026e.b();
                    return;
                }
                return;
            }
            this.f13027f.c(0);
            k();
        }
    }

    public void setAdjustMode(boolean z) {
        this.f13028g = z;
    }

    public void setEnablePivotScroll(boolean z) {
        this.f13029h = z;
    }

    public void setFollowTouch(boolean z) {
        this.f13032k = z;
    }

    public void setIndicatorOnTop(boolean z) {
        this.n = z;
    }

    public void setLeftPadding(int i2) {
        this.m = i2;
    }

    public void setReselectWhenLayout(boolean z) {
        this.p = z;
    }

    public void setRightPadding(int i2) {
        this.l = i2;
    }

    public void setScrollPivotX(float f2) {
        this.f13030i = f2;
    }

    public void setSkimOver(boolean z) {
        this.o = z;
        this.f13027f.a(z);
    }

    public void setSmoothScroll(boolean z) {
        this.f13031j = z;
    }

    @Override // net.lucode.hackware.magicindicator.g.a
    public void a() {
        net.lucode.hackware.magicindicator.buildins.commonnavigator.a.a aVar = this.f13026e;
        if (aVar != null) {
            aVar.b();
        }
    }

    @Override // net.lucode.hackware.magicindicator.g.a
    public void b() {
        k();
    }

    @Override // net.lucode.hackware.magicindicator.c.a
    public void b(int i2, int i3, float f2, boolean z) {
        LinearLayout linearLayout = this.f13023b;
        if (linearLayout != null) {
            View childAt = linearLayout.getChildAt(i2);
            if (childAt instanceof net.lucode.hackware.magicindicator.buildins.commonnavigator.a.d) {
                ((net.lucode.hackware.magicindicator.buildins.commonnavigator.a.d) childAt).b(i2, i3, f2, z);
            }
        }
    }

    @Override // net.lucode.hackware.magicindicator.c.a
    public void a(int i2, int i3, float f2, boolean z) {
        LinearLayout linearLayout = this.f13023b;
        if (linearLayout != null) {
            View childAt = linearLayout.getChildAt(i2);
            if (childAt instanceof net.lucode.hackware.magicindicator.buildins.commonnavigator.a.d) {
                ((net.lucode.hackware.magicindicator.buildins.commonnavigator.a.d) childAt).a(i2, i3, f2, z);
            }
        }
    }

    @Override // net.lucode.hackware.magicindicator.c.a
    public void b(int i2, int i3) {
        LinearLayout linearLayout = this.f13023b;
        if (linearLayout != null) {
            View childAt = linearLayout.getChildAt(i2);
            if (childAt instanceof net.lucode.hackware.magicindicator.buildins.commonnavigator.a.d) {
                ((net.lucode.hackware.magicindicator.buildins.commonnavigator.a.d) childAt).b(i2, i3);
            }
            if (!this.f13028g && !this.f13032k && this.f13022a != null && this.q.size() > 0) {
                net.lucode.hackware.magicindicator.buildins.commonnavigator.b.a aVar = this.q.get(Math.min(this.q.size() - 1, i2));
                if (this.f13029h) {
                    float d2 = aVar.d() - (this.f13022a.getWidth() * this.f13030i);
                    if (this.f13031j) {
                        this.f13022a.smoothScrollTo((int) d2, 0);
                    } else {
                        this.f13022a.scrollTo((int) d2, 0);
                    }
                } else {
                    int scrollX = this.f13022a.getScrollX();
                    int i4 = aVar.f13035a;
                    if (scrollX <= i4) {
                        int scrollX2 = this.f13022a.getScrollX() + getWidth();
                        int i5 = aVar.f13037c;
                        if (scrollX2 >= i5) {
                            return;
                        }
                        if (this.f13031j) {
                            this.f13022a.smoothScrollTo(i5 - getWidth(), 0);
                        } else {
                            this.f13022a.scrollTo(i5 - getWidth(), 0);
                        }
                    } else if (this.f13031j) {
                        this.f13022a.smoothScrollTo(i4, 0);
                    } else {
                        this.f13022a.scrollTo(i4, 0);
                    }
                }
            }
        }
    }

    @Override // net.lucode.hackware.magicindicator.c.a
    public void a(int i2, int i3) {
        LinearLayout linearLayout = this.f13023b;
        if (linearLayout != null) {
            View childAt = linearLayout.getChildAt(i2);
            if (childAt instanceof net.lucode.hackware.magicindicator.buildins.commonnavigator.a.d) {
                ((net.lucode.hackware.magicindicator.buildins.commonnavigator.a.d) childAt).a(i2, i3);
            }
        }
    }

    public net.lucode.hackware.magicindicator.buildins.commonnavigator.a.d a(int i2) {
        LinearLayout linearLayout = this.f13023b;
        if (linearLayout == null) {
            return null;
        }
        return (net.lucode.hackware.magicindicator.buildins.commonnavigator.a.d) linearLayout.getChildAt(i2);
    }
}
