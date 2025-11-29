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
import net.lucode.hackware.magicindicator.R$id;
import net.lucode.hackware.magicindicator.R$layout;
import net.lucode.hackware.magicindicator.b;

/* loaded from: classes2.dex */
public class CommonNavigator extends FrameLayout implements hw, b.a {
    private HorizontalScrollView a;
    private LinearLayout b;
    private LinearLayout c;
    private mw d;
    private kw e;
    private boolean g;
    private boolean h;
    private int l;
    private int m;
    private boolean n;
    private float i = 0.5f;
    private boolean j = true;
    private boolean k = true;
    private boolean o = true;
    private List<ow> p = new ArrayList();

    /* renamed from: q  reason: collision with root package name */
    private DataSetObserver f286q = new a();
    private b f = new b();

    /* loaded from: classes2.dex */
    class a extends DataSetObserver {
        a() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            CommonNavigator.this.f.c(CommonNavigator.this.e.getCount());
            CommonNavigator.this.c();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
        }
    }

    public CommonNavigator(Context context) {
        super(context);
        this.f.setNavigatorScrollListener(this);
    }

    private void d() {
        LinearLayout.LayoutParams layoutParams;
        int c = this.f.c();
        for (int i = 0; i < c; i++) {
            nw titleView = this.e.getTitleView(getContext(), i);
            if (titleView instanceof View) {
                View view = (View) titleView;
                if (this.g) {
                    layoutParams = new LinearLayout.LayoutParams(0, -1);
                    layoutParams.weight = this.e.getTitleWeight(getContext(), i);
                } else {
                    layoutParams = new LinearLayout.LayoutParams(-2, -1);
                }
                this.b.addView(view, layoutParams);
            }
        }
        kw kwVar = this.e;
        if (kwVar != null) {
            this.d = kwVar.getIndicator(getContext());
            if (this.d instanceof View) {
                this.c.addView((View) this.d, new FrameLayout.LayoutParams(-1, -1));
            }
        }
    }

    private void e() {
        this.p.clear();
        int c = this.f.c();
        for (int i = 0; i < c; i++) {
            ow owVar = new ow();
            View childAt = this.b.getChildAt(i);
            if (childAt != null) {
                owVar.a = childAt.getLeft();
                owVar.b = childAt.getTop();
                owVar.c = childAt.getRight();
                owVar.d = childAt.getBottom();
                if (childAt instanceof lw) {
                    lw lwVar = (lw) childAt;
                    owVar.e = lwVar.getContentLeft();
                    owVar.f = lwVar.getContentTop();
                    owVar.g = lwVar.getContentRight();
                    owVar.h = lwVar.getContentBottom();
                } else {
                    owVar.e = owVar.a;
                    owVar.f = owVar.b;
                    owVar.g = owVar.c;
                    owVar.h = owVar.d;
                }
            }
            this.p.add(owVar);
        }
    }

    @Override // defpackage.hw
    public void b() {
    }

    public kw getAdapter() {
        return this.e;
    }

    public int getLeftPadding() {
        return this.m;
    }

    public mw getPagerIndicator() {
        return this.d;
    }

    public int getRightPadding() {
        return this.l;
    }

    public float getScrollPivotX() {
        return this.i;
    }

    public LinearLayout getTitleContainer() {
        return this.b;
    }

    @Override // net.lucode.hackware.magicindicator.b.a
    public void onDeselected(int i, int i2) {
        LinearLayout linearLayout = this.b;
        if (linearLayout != null) {
            View childAt = linearLayout.getChildAt(i);
            if (childAt instanceof nw) {
                ((nw) childAt).onDeselected(i, i2);
            }
        }
    }

    @Override // net.lucode.hackware.magicindicator.b.a
    public void onEnter(int i, int i2, float f, boolean z) {
        LinearLayout linearLayout = this.b;
        if (linearLayout != null) {
            View childAt = linearLayout.getChildAt(i);
            if (childAt instanceof nw) {
                ((nw) childAt).onEnter(i, i2, f, z);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.e != null) {
            e();
            mw mwVar = this.d;
            if (mwVar != null) {
                mwVar.a(this.p);
            }
            if (this.o && this.f.b() == 0) {
                onPageSelected(this.f.a());
                onPageScrolled(this.f.a(), 0.0f, 0);
            }
        }
    }

    @Override // net.lucode.hackware.magicindicator.b.a
    public void onLeave(int i, int i2, float f, boolean z) {
        LinearLayout linearLayout = this.b;
        if (linearLayout != null) {
            View childAt = linearLayout.getChildAt(i);
            if (childAt instanceof nw) {
                ((nw) childAt).onLeave(i, i2, f, z);
            }
        }
    }

    @Override // defpackage.hw
    public void onPageScrollStateChanged(int i) {
        if (this.e != null) {
            this.f.a(i);
            mw mwVar = this.d;
            if (mwVar != null) {
                mwVar.onPageScrollStateChanged(i);
            }
        }
    }

    @Override // defpackage.hw
    public void onPageScrolled(int i, float f, int i2) {
        if (this.e != null) {
            this.f.a(i, f, i2);
            mw mwVar = this.d;
            if (mwVar != null) {
                mwVar.onPageScrolled(i, f, i2);
            }
            if (this.a != null && this.p.size() > 0 && i >= 0 && i < this.p.size() && this.k) {
                int min = Math.min(this.p.size() - 1, i);
                int min2 = Math.min(this.p.size() - 1, i + 1);
                float a2 = this.p.get(min).a() - (this.a.getWidth() * this.i);
                this.a.scrollTo((int) (a2 + (((this.p.get(min2).a() - (this.a.getWidth() * this.i)) - a2) * f)), 0);
            }
        }
    }

    @Override // defpackage.hw
    public void onPageSelected(int i) {
        if (this.e != null) {
            this.f.b(i);
            mw mwVar = this.d;
            if (mwVar != null) {
                mwVar.onPageSelected(i);
            }
        }
    }

    @Override // net.lucode.hackware.magicindicator.b.a
    public void onSelected(int i, int i2) {
        LinearLayout linearLayout = this.b;
        if (linearLayout != null) {
            View childAt = linearLayout.getChildAt(i);
            if (childAt instanceof nw) {
                ((nw) childAt).onSelected(i, i2);
            }
            if (!this.g && !this.k && this.a != null && this.p.size() > 0) {
                ow owVar = this.p.get(Math.min(this.p.size() - 1, i));
                if (this.h) {
                    float a2 = owVar.a() - (this.a.getWidth() * this.i);
                    if (this.j) {
                        this.a.smoothScrollTo((int) a2, 0);
                    } else {
                        this.a.scrollTo((int) a2, 0);
                    }
                } else {
                    int scrollX = this.a.getScrollX();
                    int i3 = owVar.a;
                    if (scrollX <= i3) {
                        int scrollX2 = this.a.getScrollX() + getWidth();
                        int i4 = owVar.c;
                        if (scrollX2 >= i4) {
                            return;
                        }
                        if (this.j) {
                            this.a.smoothScrollTo(i4 - getWidth(), 0);
                        } else {
                            this.a.scrollTo(i4 - getWidth(), 0);
                        }
                    } else if (this.j) {
                        this.a.smoothScrollTo(i3, 0);
                    } else {
                        this.a.scrollTo(i3, 0);
                    }
                }
            }
        }
    }

    public void setAdapter(kw kwVar) {
        kw kwVar2 = this.e;
        if (kwVar2 != kwVar) {
            if (kwVar2 != null) {
                kwVar2.unregisterDataSetObserver(this.f286q);
            }
            this.e = kwVar;
            kw kwVar3 = this.e;
            if (kwVar3 != null) {
                kwVar3.registerDataSetObserver(this.f286q);
                this.f.c(this.e.getCount());
                if (this.b != null) {
                    this.e.notifyDataSetChanged();
                    return;
                }
                return;
            }
            this.f.c(0);
            c();
        }
    }

    public void setAdjustMode(boolean z) {
        this.g = z;
    }

    public void setEnablePivotScroll(boolean z) {
        this.h = z;
    }

    public void setFollowTouch(boolean z) {
        this.k = z;
    }

    public void setIndicatorOnTop(boolean z) {
        this.n = z;
    }

    public void setLeftPadding(int i) {
        this.m = i;
    }

    public void setReselectWhenLayout(boolean z) {
        this.o = z;
    }

    public void setRightPadding(int i) {
        this.l = i;
    }

    public void setScrollPivotX(float f) {
        this.i = f;
    }

    public void setSkimOver(boolean z) {
        this.f.a(z);
    }

    public void setSmoothScroll(boolean z) {
        this.j = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        View view;
        removeAllViews();
        if (this.g) {
            view = LayoutInflater.from(getContext()).inflate(R$layout.pager_navigator_layout_no_scroll, this);
        } else {
            view = LayoutInflater.from(getContext()).inflate(R$layout.pager_navigator_layout, this);
        }
        this.a = (HorizontalScrollView) view.findViewById(R$id.scroll_view);
        this.b = (LinearLayout) view.findViewById(R$id.title_container);
        this.b.setPadding(this.m, 0, this.l, 0);
        this.c = (LinearLayout) view.findViewById(R$id.indicator_container);
        if (this.n) {
            this.c.getParent().bringChildToFront(this.c);
        }
        d();
    }

    @Override // defpackage.hw
    public void a() {
        c();
    }
}
