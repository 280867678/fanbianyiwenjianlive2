package com.scwang.smartrefresh.layout.header;

import android.content.Context;
import android.content.res.TypedArray;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.scwang.smartrefresh.layout.C11503R;
import com.scwang.smartrefresh.layout.constant.C11549b;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.internal.InternalAbstract;
import com.scwang.smartrefresh.layout.p316a.AbstractC11530d;
import com.scwang.smartrefresh.layout.p316a.AbstractC11533g;
import com.scwang.smartrefresh.layout.p316a.AbstractC11534h;
import com.scwang.smartrefresh.layout.p316a.AbstractC11535i;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;

/* loaded from: classes4.dex */
public class TwoLevelHeader extends InternalAbstract implements AbstractC11533g {

    /* renamed from: a */
    protected int f39608a;

    /* renamed from: b */
    protected float f39609b;

    /* renamed from: c */
    protected float f39610c;

    /* renamed from: d */
    protected float f39611d;

    /* renamed from: e */
    protected float f39612e;

    /* renamed from: f */
    protected boolean f39613f;

    /* renamed from: g */
    protected boolean f39614g;

    /* renamed from: h */
    protected boolean f39615h;

    /* renamed from: i */
    protected int f39616i;

    /* renamed from: j */
    protected int f39617j;

    /* renamed from: k */
    protected AbstractC11534h f39618k;

    /* renamed from: l */
    protected AbstractC11535i f39619l;

    /* renamed from: m */
    protected AbstractC11530d f39620m;

    public TwoLevelHeader(Context context) {
        this(context, null);
    }

    public TwoLevelHeader(Context context, @AbstractC0209ag AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f39609b = 0.0f;
        this.f39610c = 2.5f;
        this.f39611d = 1.9f;
        this.f39612e = 1.0f;
        this.f39613f = true;
        this.f39614g = true;
        this.f39615h = true;
        this.f39616i = 1000;
        this.f39635C = C11549b.f39520c;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C11503R.styleable.TwoLevelHeader);
        this.f39610c = obtainStyledAttributes.getFloat(C11503R.styleable.TwoLevelHeader_srlMaxRage, this.f39610c);
        this.f39611d = obtainStyledAttributes.getFloat(C11503R.styleable.TwoLevelHeader_srlFloorRage, this.f39611d);
        this.f39612e = obtainStyledAttributes.getFloat(C11503R.styleable.TwoLevelHeader_srlRefreshRage, this.f39612e);
        this.f39610c = obtainStyledAttributes.getFloat(C11503R.styleable.TwoLevelHeader_srlMaxRate, this.f39610c);
        this.f39611d = obtainStyledAttributes.getFloat(C11503R.styleable.TwoLevelHeader_srlFloorRate, this.f39611d);
        this.f39612e = obtainStyledAttributes.getFloat(C11503R.styleable.TwoLevelHeader_srlRefreshRate, this.f39612e);
        this.f39616i = obtainStyledAttributes.getInt(C11503R.styleable.TwoLevelHeader_srlFloorDuration, this.f39616i);
        this.f39613f = obtainStyledAttributes.getBoolean(C11503R.styleable.TwoLevelHeader_srlEnableTwoLevel, this.f39613f);
        this.f39615h = obtainStyledAttributes.getBoolean(C11503R.styleable.TwoLevelHeader_srlEnableRefresh, this.f39615h);
        this.f39614g = obtainStyledAttributes.getBoolean(C11503R.styleable.TwoLevelHeader_srlEnablePullToCloseTwoLevel, this.f39614g);
        obtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof AbstractC11533g) {
                this.f39618k = (AbstractC11533g) childAt;
                this.f39636D = (AbstractC11534h) childAt;
                bringChildToFront(childAt);
                return;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f39635C = C11549b.f39522e;
        if (this.f39618k == null) {
            m33279a(new ClassicsHeader(getContext()));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f39635C = C11549b.f39520c;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        AbstractC11534h hVar = this.f39618k;
        if (hVar == null) {
            super.onMeasure(i, i2);
        } else if (View.MeasureSpec.getMode(i2) == Integer.MIN_VALUE) {
            hVar.getView().measure(i, i2);
            super.setMeasuredDimension(View.resolveSize(super.getSuggestedMinimumWidth(), i), hVar.getView().getMeasuredHeight());
        } else {
            super.onMeasure(i, i2);
        }
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract
    public boolean equals(Object obj) {
        AbstractC11534h hVar = this.f39618k;
        return (hVar != null && hVar.equals(obj)) || super.equals(obj);
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p316a.AbstractC11534h
    /* renamed from: a */
    public void mo33248a(@AbstractC0208af AbstractC11535i iVar, int i, int i2) {
        AbstractC11534h hVar = this.f39618k;
        if (hVar != null) {
            if (((i2 + i) * 1.0f) / i != this.f39610c && this.f39617j == 0) {
                this.f39617j = i;
                this.f39618k = null;
                iVar.mo33399a().mo33345i(this.f39610c);
                this.f39618k = hVar;
            }
            if (this.f39619l == null && hVar.getSpinnerStyle() == C11549b.f39518a && !isInEditMode()) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) hVar.getView().getLayoutParams();
                marginLayoutParams.topMargin -= i;
                hVar.getView().setLayoutParams(marginLayoutParams);
            }
            this.f39617j = i;
            this.f39619l = iVar;
            iVar.mo33390b(this.f39616i);
            iVar.mo33394a(this, !this.f39614g);
            hVar.mo33248a(iVar, i, i2);
        }
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p317b.AbstractC11543f
    /* renamed from: a */
    public void mo33252a(@AbstractC0208af AbstractC11536j jVar, @AbstractC0208af RefreshState refreshState, @AbstractC0208af RefreshState refreshState2) {
        AbstractC11534h hVar = this.f39618k;
        if (hVar != null) {
            if (refreshState2 == RefreshState.ReleaseToRefresh && !this.f39615h) {
                refreshState2 = RefreshState.PullDownToRefresh;
            }
            hVar.mo33252a(jVar, refreshState, refreshState2);
            int i = C115541.f39621a[refreshState2.ordinal()];
            boolean z = true;
            if (i == 1) {
                if (hVar.getView() != this) {
                    hVar.getView().animate().alpha(0.0f).setDuration(this.f39616i / 2);
                }
                AbstractC11535i iVar = this.f39619l;
                if (iVar != null) {
                    AbstractC11530d dVar = this.f39620m;
                    if (dVar != null && !dVar.m33400a(jVar)) {
                        z = false;
                    }
                    iVar.mo33392a(z);
                }
            } else if (i == 2) {
            } else {
                if (i != 3) {
                    if (i == 4 && hVar.getView().getAlpha() == 0.0f && hVar.getView() != this) {
                        hVar.getView().setAlpha(1.0f);
                    }
                } else if (hVar.getView() != this) {
                    hVar.getView().animate().alpha(1.0f).setDuration(this.f39616i / 2);
                }
            }
        }
    }

    /* renamed from: com.scwang.smartrefresh.layout.header.TwoLevelHeader$1 */
    /* loaded from: classes4.dex */
    static /* synthetic */ class C115541 {

        /* renamed from: a */
        static final /* synthetic */ int[] f39621a = new int[RefreshState.values().length];

        static {
            try {
                f39621a[RefreshState.TwoLevelReleased.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f39621a[RefreshState.TwoLevel.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f39621a[RefreshState.TwoLevelFinish.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f39621a[RefreshState.PullDownToRefresh.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p316a.AbstractC11534h
    /* renamed from: a */
    public void mo33250a(boolean z, float f, int i, int i2, int i3) {
        m33281a(i);
        AbstractC11534h hVar = this.f39618k;
        AbstractC11535i iVar = this.f39619l;
        if (hVar != null) {
            hVar.mo33250a(z, f, i, i2, i3);
        }
        if (z) {
            float f2 = this.f39609b;
            float f3 = this.f39611d;
            if (f2 < f3 && f >= f3 && this.f39613f) {
                iVar.mo33393a(RefreshState.ReleaseToTwoLevel);
            } else if (this.f39609b < this.f39611d || f >= this.f39612e) {
                float f4 = this.f39609b;
                float f5 = this.f39611d;
                if (f4 >= f5 && f < f5 && this.f39615h) {
                    iVar.mo33393a(RefreshState.ReleaseToRefresh);
                } else if (!this.f39615h && iVar.mo33399a().getState() != RefreshState.ReleaseToTwoLevel) {
                    iVar.mo33393a(RefreshState.PullDownToRefresh);
                }
            } else {
                iVar.mo33393a(RefreshState.PullDownToRefresh);
            }
            this.f39609b = f;
        }
    }

    /* renamed from: a */
    protected void m33281a(int i) {
        AbstractC11534h hVar = this.f39618k;
        if (this.f39608a != i && hVar != null) {
            this.f39608a = i;
            C11549b spinnerStyle = hVar.getSpinnerStyle();
            if (spinnerStyle == C11549b.f39518a) {
                hVar.getView().setTranslationY(i);
            } else if (spinnerStyle.f39526i) {
                View view = hVar.getView();
                view.layout(view.getLeft(), view.getTop(), view.getRight(), view.getTop() + Math.max(0, i));
            }
        }
    }

    /* renamed from: a */
    public TwoLevelHeader m33279a(AbstractC11533g gVar) {
        return m33278a(gVar, -1, -2);
    }

    /* renamed from: a */
    public TwoLevelHeader m33278a(AbstractC11533g gVar, int i, int i2) {
        if (gVar != null) {
            if (i == 0) {
                i = -1;
            }
            if (i2 == 0) {
                i2 = -2;
            }
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i, i2);
            ViewGroup.LayoutParams layoutParams2 = gVar.getView().getLayoutParams();
            if (layoutParams2 instanceof RelativeLayout.LayoutParams) {
                layoutParams = (RelativeLayout.LayoutParams) layoutParams2;
            }
            AbstractC11534h hVar = this.f39618k;
            if (hVar != null) {
                removeView(hVar.getView());
            }
            if (gVar.getSpinnerStyle() == C11549b.f39520c) {
                addView(gVar.getView(), 0, layoutParams);
            } else {
                addView(gVar.getView(), getChildCount(), layoutParams);
            }
            this.f39618k = gVar;
            this.f39636D = gVar;
        }
        return this;
    }

    /* renamed from: a */
    public TwoLevelHeader m33282a(float f) {
        if (this.f39610c != f) {
            this.f39610c = f;
            AbstractC11535i iVar = this.f39619l;
            if (iVar != null) {
                this.f39617j = 0;
                iVar.mo33399a().mo33345i(this.f39610c);
            }
        }
        return this;
    }

    /* renamed from: b */
    public TwoLevelHeader m33274b(boolean z) {
        AbstractC11535i iVar = this.f39619l;
        this.f39614g = z;
        if (iVar != null) {
            iVar.mo33394a(this, !z);
        }
        return this;
    }

    /* renamed from: b */
    public TwoLevelHeader m33276b(float f) {
        this.f39611d = f;
        return this;
    }

    /* renamed from: c */
    public TwoLevelHeader m33273c(float f) {
        this.f39612e = f;
        return this;
    }

    /* renamed from: c */
    public TwoLevelHeader m33272c(boolean z) {
        this.f39613f = z;
        return this;
    }

    /* renamed from: b */
    public TwoLevelHeader m33275b(int i) {
        this.f39616i = i;
        return this;
    }

    /* renamed from: a */
    public TwoLevelHeader m33280a(AbstractC11530d dVar) {
        this.f39620m = dVar;
        return this;
    }

    /* renamed from: b */
    public TwoLevelHeader m33277b() {
        AbstractC11535i iVar = this.f39619l;
        if (iVar != null) {
            iVar.mo33388c();
        }
        return this;
    }

    /* renamed from: d */
    public TwoLevelHeader m33271d(boolean z) {
        AbstractC11535i iVar = this.f39619l;
        if (iVar != null) {
            AbstractC11530d dVar = this.f39620m;
            iVar.mo33392a(!z || dVar == null || dVar.m33400a(iVar.mo33399a()));
        }
        return this;
    }
}
