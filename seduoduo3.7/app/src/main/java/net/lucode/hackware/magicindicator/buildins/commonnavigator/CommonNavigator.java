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
import net.lucode.hackware.magicindicator.C5219R;
import net.lucode.hackware.magicindicator.NavigatorHelper;
import net.lucode.hackware.magicindicator.abs.IPagerNavigator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IMeasurablePagerTitleView;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerTitleView;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.model.PositionData;

/* loaded from: classes.dex */
public class CommonNavigator extends FrameLayout implements IPagerNavigator, NavigatorHelper.OnNavigatorScrollListener {

    /* renamed from: a */
    public HorizontalScrollView f41148a;

    /* renamed from: b */
    public LinearLayout f41149b;

    /* renamed from: c */
    public LinearLayout f41150c;

    /* renamed from: d */
    public IPagerIndicator f41151d;

    /* renamed from: e */
    public CommonNavigatorAdapter f41152e;

    /* renamed from: g */
    public boolean f41154g;

    /* renamed from: h */
    public boolean f41155h;

    /* renamed from: l */
    public int f41159l;

    /* renamed from: m */
    public int f41160m;

    /* renamed from: n */
    public boolean f41161n;

    /* renamed from: o */
    public boolean f41162o;

    /* renamed from: i */
    public float f41156i = 0.5f;

    /* renamed from: j */
    public boolean f41157j = true;

    /* renamed from: k */
    public boolean f41158k = true;

    /* renamed from: p */
    public boolean f41163p = true;

    /* renamed from: q */
    public List<PositionData> f41164q = new ArrayList();

    /* renamed from: r */
    public DataSetObserver f41165r = new DataSetObserver() { // from class: net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator.1
        @Override // android.database.DataSetObserver
        public void onChanged() {
            CommonNavigator.this.f41153f.m3500e(CommonNavigator.this.f41152e.mo3472a());
            CommonNavigator.this.m3476c();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
        }
    };

    /* renamed from: f */
    public NavigatorHelper f41153f = new NavigatorHelper();

    public CommonNavigator(Context context) {
        super(context);
        this.f41153f.m3508a(this);
    }

    @Override // net.lucode.hackware.magicindicator.abs.IPagerNavigator
    /* renamed from: b */
    public void mo3481b() {
    }

    /* renamed from: d */
    public final void m3474d() {
        LinearLayout.LayoutParams layoutParams;
        int c = this.f41153f.m3503c();
        for (int i = 0; i < c; i++) {
            IPagerTitleView a = this.f41152e.mo3470a(getContext(), i);
            if (a instanceof View) {
                View view = (View) a;
                if (this.f41154g) {
                    layoutParams = new LinearLayout.LayoutParams(0, -1);
                    layoutParams.weight = this.f41152e.m3467b(getContext(), i);
                } else {
                    layoutParams = new LinearLayout.LayoutParams(-2, -1);
                }
                this.f41149b.addView(view, layoutParams);
            }
        }
        CommonNavigatorAdapter commonNavigatorAdapter = this.f41152e;
        if (commonNavigatorAdapter != null) {
            this.f41151d = commonNavigatorAdapter.mo3471a(getContext());
            if (this.f41151d instanceof View) {
                this.f41150c.addView((View) this.f41151d, new FrameLayout.LayoutParams(-1, -1));
            }
        }
    }

    /* renamed from: e */
    public final void m3473e() {
        this.f41164q.clear();
        int c = this.f41153f.m3503c();
        for (int i = 0; i < c; i++) {
            PositionData positionData = new PositionData();
            View childAt = this.f41149b.getChildAt(i);
            if (childAt != null) {
                positionData.f41219a = childAt.getLeft();
                positionData.f41220b = childAt.getTop();
                positionData.f41221c = childAt.getRight();
                positionData.f41222d = childAt.getBottom();
                if (childAt instanceof IMeasurablePagerTitleView) {
                    IMeasurablePagerTitleView iMeasurablePagerTitleView = (IMeasurablePagerTitleView) childAt;
                    positionData.f41223e = iMeasurablePagerTitleView.getContentLeft();
                    positionData.f41224f = iMeasurablePagerTitleView.getContentTop();
                    positionData.f41225g = iMeasurablePagerTitleView.getContentRight();
                    positionData.f41226h = iMeasurablePagerTitleView.getContentBottom();
                } else {
                    positionData.f41223e = positionData.f41219a;
                    positionData.f41224f = positionData.f41220b;
                    positionData.f41225g = positionData.f41221c;
                    positionData.f41226h = positionData.f41222d;
                }
            }
            this.f41164q.add(positionData);
        }
    }

    public CommonNavigatorAdapter getAdapter() {
        return this.f41152e;
    }

    public int getLeftPadding() {
        return this.f41160m;
    }

    public IPagerIndicator getPagerIndicator() {
        return this.f41151d;
    }

    public int getRightPadding() {
        return this.f41159l;
    }

    public float getScrollPivotX() {
        return this.f41156i;
    }

    public LinearLayout getTitleContainer() {
        return this.f41149b;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.f41152e != null) {
            m3473e();
            IPagerIndicator iPagerIndicator = this.f41151d;
            if (iPagerIndicator != null) {
                iPagerIndicator.mo3457a(this.f41164q);
            }
            if (this.f41163p && this.f41153f.m3506b() == 0) {
                mo3480b(this.f41153f.m3512a());
                mo3485a(this.f41153f.m3512a(), 0.0f, 0);
            }
        }
    }

    public void setAdapter(CommonNavigatorAdapter commonNavigatorAdapter) {
        CommonNavigatorAdapter commonNavigatorAdapter2 = this.f41152e;
        if (commonNavigatorAdapter2 != commonNavigatorAdapter) {
            if (commonNavigatorAdapter2 != null) {
                commonNavigatorAdapter2.m3466b(this.f41165r);
            }
            this.f41152e = commonNavigatorAdapter;
            CommonNavigatorAdapter commonNavigatorAdapter3 = this.f41152e;
            if (commonNavigatorAdapter3 != null) {
                commonNavigatorAdapter3.m3469a(this.f41165r);
                this.f41153f.m3500e(this.f41152e.mo3472a());
                if (this.f41149b != null) {
                    this.f41152e.m3468b();
                    return;
                }
                return;
            }
            this.f41153f.m3500e(0);
            m3476c();
        }
    }

    public void setAdjustMode(boolean z) {
        this.f41154g = z;
    }

    public void setEnablePivotScroll(boolean z) {
        this.f41155h = z;
    }

    public void setFollowTouch(boolean z) {
        this.f41158k = z;
    }

    public void setIndicatorOnTop(boolean z) {
        this.f41161n = z;
    }

    public void setLeftPadding(int i) {
        this.f41160m = i;
    }

    public void setReselectWhenLayout(boolean z) {
        this.f41163p = z;
    }

    public void setRightPadding(int i) {
        this.f41159l = i;
    }

    public void setScrollPivotX(float f) {
        this.f41156i = f;
    }

    public void setSkimOver(boolean z) {
        this.f41162o = z;
        this.f41153f.m3507a(z);
    }

    public void setSmoothScroll(boolean z) {
        this.f41157j = z;
    }

    @Override // net.lucode.hackware.magicindicator.abs.IPagerNavigator
    /* renamed from: a */
    public void mo3485a(int i, float f, int i2) {
        if (this.f41152e != null) {
            this.f41153f.m3510a(i, f, i2);
            IPagerIndicator iPagerIndicator = this.f41151d;
            if (iPagerIndicator != null) {
                iPagerIndicator.mo3459a(i, f, i2);
            }
            if (this.f41148a != null && this.f41164q.size() > 0 && i >= 0 && i < this.f41164q.size()) {
                if (this.f41158k) {
                    int min = Math.min(this.f41164q.size() - 1, i);
                    int min2 = Math.min(this.f41164q.size() - 1, i + 1);
                    float a = this.f41164q.get(min).m3455a() - (this.f41148a.getWidth() * this.f41156i);
                    this.f41148a.scrollTo((int) (a + (((this.f41164q.get(min2).m3455a() - (this.f41148a.getWidth() * this.f41156i)) - a) * f)), 0);
                    return;
                }
                boolean z = this.f41155h;
            }
        }
    }

    @Override // net.lucode.hackware.magicindicator.abs.IPagerNavigator
    /* renamed from: b */
    public void mo3480b(int i) {
        if (this.f41152e != null) {
            this.f41153f.m3501d(i);
            IPagerIndicator iPagerIndicator = this.f41151d;
            if (iPagerIndicator != null) {
                iPagerIndicator.mo3456b(i);
            }
        }
    }

    /* renamed from: c */
    public final void m3476c() {
        View view;
        removeAllViews();
        if (this.f41154g) {
            view = LayoutInflater.from(getContext()).inflate(C5219R.C5223layout.pager_navigator_layout_no_scroll, this);
        } else {
            view = LayoutInflater.from(getContext()).inflate(C5219R.C5223layout.pager_navigator_layout, this);
        }
        this.f41148a = (HorizontalScrollView) view.findViewById(C5219R.C5222id.scroll_view);
        this.f41149b = (LinearLayout) view.findViewById(C5219R.C5222id.title_container);
        this.f41149b.setPadding(this.f41160m, 0, this.f41159l, 0);
        this.f41150c = (LinearLayout) view.findViewById(C5219R.C5222id.indicator_container);
        if (this.f41161n) {
            this.f41150c.getParent().bringChildToFront(this.f41150c);
        }
        m3474d();
    }

    @Override // net.lucode.hackware.magicindicator.NavigatorHelper.OnNavigatorScrollListener
    /* renamed from: b */
    public void mo3478b(int i, int i2, float f, boolean z) {
        LinearLayout linearLayout = this.f41149b;
        if (linearLayout != null) {
            View childAt = linearLayout.getChildAt(i);
            if (childAt instanceof IPagerTitleView) {
                ((IPagerTitleView) childAt).mo3440b(i, i2, f, z);
            }
        }
    }

    @Override // net.lucode.hackware.magicindicator.NavigatorHelper.OnNavigatorScrollListener
    /* renamed from: b */
    public void mo3479b(int i, int i2) {
        LinearLayout linearLayout = this.f41149b;
        if (linearLayout != null) {
            View childAt = linearLayout.getChildAt(i);
            if (childAt instanceof IPagerTitleView) {
                ((IPagerTitleView) childAt).mo3441b(i, i2);
            }
            if (!this.f41154g && !this.f41158k && this.f41148a != null && this.f41164q.size() > 0) {
                PositionData positionData = this.f41164q.get(Math.min(this.f41164q.size() - 1, i));
                if (this.f41155h) {
                    float a = positionData.m3455a() - (this.f41148a.getWidth() * this.f41156i);
                    if (this.f41157j) {
                        this.f41148a.smoothScrollTo((int) a, 0);
                    } else {
                        this.f41148a.scrollTo((int) a, 0);
                    }
                } else {
                    int scrollX = this.f41148a.getScrollX();
                    int i3 = positionData.f41219a;
                    if (scrollX <= i3) {
                        int scrollX2 = this.f41148a.getScrollX() + getWidth();
                        int i4 = positionData.f41221c;
                        if (scrollX2 >= i4) {
                            return;
                        }
                        if (this.f41157j) {
                            this.f41148a.smoothScrollTo(i4 - getWidth(), 0);
                        } else {
                            this.f41148a.scrollTo(i4 - getWidth(), 0);
                        }
                    } else if (this.f41157j) {
                        this.f41148a.smoothScrollTo(i3, 0);
                    } else {
                        this.f41148a.scrollTo(i3, 0);
                    }
                }
            }
        }
    }

    @Override // net.lucode.hackware.magicindicator.abs.IPagerNavigator
    /* renamed from: a */
    public void mo3486a(int i) {
        if (this.f41152e != null) {
            this.f41153f.m3502c(i);
            IPagerIndicator iPagerIndicator = this.f41151d;
            if (iPagerIndicator != null) {
                iPagerIndicator.mo3460a(i);
            }
        }
    }

    @Override // net.lucode.hackware.magicindicator.abs.IPagerNavigator
    /* renamed from: a */
    public void mo3487a() {
        m3476c();
    }

    @Override // net.lucode.hackware.magicindicator.NavigatorHelper.OnNavigatorScrollListener
    /* renamed from: a */
    public void mo3483a(int i, int i2, float f, boolean z) {
        LinearLayout linearLayout = this.f41149b;
        if (linearLayout != null) {
            View childAt = linearLayout.getChildAt(i);
            if (childAt instanceof IPagerTitleView) {
                ((IPagerTitleView) childAt).mo3442a(i, i2, f, z);
            }
        }
    }

    @Override // net.lucode.hackware.magicindicator.NavigatorHelper.OnNavigatorScrollListener
    /* renamed from: a */
    public void mo3484a(int i, int i2) {
        LinearLayout linearLayout = this.f41149b;
        if (linearLayout != null) {
            View childAt = linearLayout.getChildAt(i);
            if (childAt instanceof IPagerTitleView) {
                ((IPagerTitleView) childAt).mo3443a(i, i2);
            }
        }
    }
}
