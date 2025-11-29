package net.lucode.hackware.magicindicator.buildins.commonnavigator;

import android.content.Context;
import android.database.DataSetObserver;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import com.qq.ssw6.R;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import tencent.p176et.NavigatorHelper;
import tencent.p208ft.IPagerNavigator;
import tencent.p239gt.CommonNavigatorAdapter;
import tencent.p239gt.IMeasurablePagerTitleView;
import tencent.p239gt.IPagerIndicator;
import tencent.p239gt.IPagerTitleView;
import tencent.p270ht.PositionData;

/* loaded from: classes.dex */
public class CommonNavigator extends FrameLayout implements IPagerNavigator, NavigatorHelper.AbstractC1794a {

    /* renamed from: a */
    public HorizontalScrollView f5019a;

    /* renamed from: b */
    public LinearLayout f5020b;

    /* renamed from: c */
    public LinearLayout f5021c;

    /* renamed from: d */
    public IPagerIndicator f5022d;

    /* renamed from: e */
    public CommonNavigatorAdapter f5023e;

    /* renamed from: f */
    public NavigatorHelper f5024f;

    /* renamed from: g */
    public boolean f5025g;

    /* renamed from: h */
    public boolean f5026h;

    /* renamed from: l */
    public int f5030l;

    /* renamed from: m */
    public int f5031m;

    /* renamed from: n */
    public boolean f5032n;

    /* renamed from: i */
    public float f5027i = 0.5f;

    /* renamed from: j */
    public boolean f5028j = true;

    /* renamed from: k */
    public boolean f5029k = true;

    /* renamed from: o */
    public boolean f5033o = true;

    /* renamed from: p */
    public List<PositionData> f5034p = new ArrayList();

    /* renamed from: q */
    public DataSetObserver f5035q = new C0803a();

    /* renamed from: net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator$a */
    /* loaded from: classes.dex */
    public class C0803a extends DataSetObserver {
        public C0803a() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            CommonNavigator commonNavigator = CommonNavigator.this;
            commonNavigator.f5024f.m8858e(commonNavigator.f5023e.mo87a());
            CommonNavigator.this.m9976c();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
        }
    }

    public CommonNavigator(Context context) {
        super(context);
        NavigatorHelper aVar = new NavigatorHelper();
        this.f5024f = aVar;
        aVar.f8600i = this;
    }

    @Override // tencent.p208ft.IPagerNavigator
    /* renamed from: a */
    public void mo8529a() {
        m9976c();
    }

    @Override // tencent.p208ft.IPagerNavigator
    /* renamed from: b */
    public void mo8528b() {
    }

    /* renamed from: c */
    public final void m9976c() {
        View view;
        LinearLayout.LayoutParams layoutParams;
        removeAllViews();
        if (this.f5025g) {
            view = LayoutInflater.from(getContext()).inflate(R.layout.pager_navigator_layout_no_scroll, this);
        } else {
            view = LayoutInflater.from(getContext()).inflate(R.layout.pager_navigator_layout, this);
        }
        this.f5019a = (HorizontalScrollView) view.findViewById(R.id.scroll_view);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.title_container);
        this.f5020b = linearLayout;
        linearLayout.setPadding(this.f5031m, 0, this.f5030l, 0);
        LinearLayout linearLayout2 = (LinearLayout) view.findViewById(R.id.indicator_container);
        this.f5021c = linearLayout2;
        if (this.f5032n) {
            linearLayout2.getParent().bringChildToFront(this.f5021c);
        }
        int i = this.f5024f.f8594c;
        for (int i2 = 0; i2 < i; i2++) {
            IPagerTitleView c = this.f5023e.mo85c(getContext(), i2);
            if (c instanceof View) {
                View view2 = (View) c;
                if (this.f5025g) {
                    layoutParams = new LinearLayout.LayoutParams(0, -1);
                    CommonNavigatorAdapter aVar = this.f5023e;
                    getContext();
                    Objects.requireNonNull(aVar);
                    layoutParams.weight = 1.0f;
                } else {
                    layoutParams = new LinearLayout.LayoutParams(-2, -1);
                }
                this.f5020b.addView(view2, layoutParams);
            }
        }
        CommonNavigatorAdapter aVar2 = this.f5023e;
        if (aVar2 != null) {
            IPagerIndicator b = aVar2.mo86b(getContext());
            this.f5022d = b;
            if (b instanceof View) {
                this.f5021c.addView((View) this.f5022d, new FrameLayout.LayoutParams(-1, -1));
            }
        }
    }

    public CommonNavigatorAdapter getAdapter() {
        return this.f5023e;
    }

    public int getLeftPadding() {
        return this.f5031m;
    }

    public IPagerIndicator getPagerIndicator() {
        return this.f5022d;
    }

    public int getRightPadding() {
        return this.f5030l;
    }

    public float getScrollPivotX() {
        return this.f5027i;
    }

    public LinearLayout getTitleContainer() {
        return this.f5020b;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.f5023e != null) {
            this.f5034p.clear();
            int i5 = this.f5024f.f8594c;
            for (int i6 = 0; i6 < i5; i6++) {
                PositionData aVar = new PositionData();
                View childAt = this.f5020b.getChildAt(i6);
                if (childAt != null) {
                    aVar.f10430a = childAt.getLeft();
                    aVar.f10431b = childAt.getTop();
                    aVar.f10432c = childAt.getRight();
                    int bottom = childAt.getBottom();
                    aVar.f10433d = bottom;
                    if (childAt instanceof IMeasurablePagerTitleView) {
                        IMeasurablePagerTitleView bVar = (IMeasurablePagerTitleView) childAt;
                        aVar.f10434e = bVar.getContentLeft();
                        aVar.f10435f = bVar.getContentTop();
                        aVar.f10436g = bVar.getContentRight();
                        aVar.f10437h = bVar.getContentBottom();
                    } else {
                        aVar.f10434e = aVar.f10430a;
                        aVar.f10435f = aVar.f10431b;
                        aVar.f10436g = aVar.f10432c;
                        aVar.f10437h = bottom;
                    }
                }
                this.f5034p.add(aVar);
            }
            IPagerIndicator cVar = this.f5022d;
            if (cVar != null) {
                cVar.mo8390a(this.f5034p);
            }
            if (this.f5033o) {
                NavigatorHelper aVar2 = this.f5024f;
                if (aVar2.f8598g == 0) {
                    onPageSelected(aVar2.f8595d);
                    onPageScrolled(this.f5024f.f8595d, 0.0f, 0);
                }
            }
        }
    }

    @Override // tencent.p208ft.IPagerNavigator
    public void onPageScrollStateChanged(int i) {
        if (this.f5023e != null) {
            this.f5024f.f8598g = i;
            IPagerIndicator cVar = this.f5022d;
            if (cVar != null) {
                cVar.onPageScrollStateChanged(i);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00ab  */
    @Override // tencent.p208ft.IPagerNavigator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onPageScrolled(int r13, float r14, int r15) {
        /*
            Method dump skipped, instructions count: 282
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator.onPageScrolled(int, float, int):void");
    }

    @Override // tencent.p208ft.IPagerNavigator
    public void onPageSelected(int i) {
        if (this.f5023e != null) {
            NavigatorHelper aVar = this.f5024f;
            aVar.f8596e = aVar.f8595d;
            aVar.f8595d = i;
            aVar.m8859d(i);
            for (int i2 = 0; i2 < aVar.f8594c; i2++) {
                if (i2 != aVar.f8595d && !aVar.f8592a.get(i2)) {
                    aVar.m8862a(i2);
                }
            }
            IPagerIndicator cVar = this.f5022d;
            if (cVar != null) {
                cVar.onPageSelected(i);
            }
        }
    }

    public void setAdapter(CommonNavigatorAdapter aVar) {
        CommonNavigatorAdapter aVar2 = this.f5023e;
        if (aVar2 != aVar) {
            if (aVar2 != null) {
                aVar2.f10026a.unregisterObserver(this.f5035q);
            }
            this.f5023e = aVar;
            if (aVar != null) {
                aVar.f10026a.registerObserver(this.f5035q);
                this.f5024f.m8858e(this.f5023e.mo87a());
                if (this.f5020b != null) {
                    this.f5023e.f10026a.notifyChanged();
                    return;
                }
                return;
            }
            this.f5024f.m8858e(0);
            m9976c();
        }
    }

    public void setAdjustMode(boolean z) {
        this.f5025g = z;
    }

    public void setEnablePivotScroll(boolean z) {
        this.f5026h = z;
    }

    public void setFollowTouch(boolean z) {
        this.f5029k = z;
    }

    public void setIndicatorOnTop(boolean z) {
        this.f5032n = z;
    }

    public void setLeftPadding(int i) {
        this.f5031m = i;
    }

    public void setReselectWhenLayout(boolean z) {
        this.f5033o = z;
    }

    public void setRightPadding(int i) {
        this.f5030l = i;
    }

    public void setScrollPivotX(float f) {
        this.f5027i = f;
    }

    public void setSkimOver(boolean z) {
        this.f5024f.f8599h = z;
    }

    public void setSmoothScroll(boolean z) {
        this.f5028j = z;
    }
}
