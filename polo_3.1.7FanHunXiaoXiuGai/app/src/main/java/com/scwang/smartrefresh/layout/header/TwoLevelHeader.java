package com.scwang.smartrefresh.layout.header;

import android.content.Context;
import android.content.res.TypedArray;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.scwang.smartrefresh.layout.R$styleable;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.internal.InternalAbstract;
import p067e.p282r.p283a.p284a.p285a.OnTwoLevelListener;
import p067e.p282r.p283a.p284a.p285a.RefreshHeader;
import p067e.p282r.p283a.p284a.p285a.RefreshInternal;
import p067e.p282r.p283a.p284a.p285a.RefreshKernel;
import p067e.p282r.p283a.p284a.p285a.RefreshLayout;
import p067e.p282r.p283a.p284a.p286b.SpinnerStyle;

/* loaded from: classes.dex */
public class TwoLevelHeader extends InternalAbstract implements RefreshHeader {

    /* renamed from: e */
    public int f4479e;

    /* renamed from: f */
    public float f4480f;

    /* renamed from: g */
    public float f4481g;

    /* renamed from: h */
    public float f4482h;

    /* renamed from: i */
    public float f4483i;

    /* renamed from: j */
    public boolean f4484j;

    /* renamed from: k */
    public boolean f4485k;

    /* renamed from: l */
    public boolean f4486l;

    /* renamed from: m */
    public int f4487m;

    /* renamed from: n */
    public int f4488n;

    /* renamed from: o */
    public RefreshInternal f4489o;

    /* renamed from: p */
    public RefreshKernel f4490p;

    /* renamed from: q */
    public OnTwoLevelListener f4491q;

    /* renamed from: com.scwang.smartrefresh.layout.header.TwoLevelHeader$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C1834a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f4492a = new int[RefreshState.values().length];

        static {
            try {
                f4492a[RefreshState.TwoLevelReleased.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4492a[RefreshState.TwoLevel.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4492a[RefreshState.TwoLevelFinish.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f4492a[RefreshState.PullDownToRefresh.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public TwoLevelHeader(Context context) {
        this(context, null);
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, p067e.p282r.p283a.p284a.p285a.RefreshInternal
    /* renamed from: a */
    public void mo4748a(@NonNull RefreshKernel iVar, int i, int i2) {
        RefreshInternal hVar = this.f4489o;
        if (hVar != null) {
            if (((i2 + i) * 1.0f) / i != this.f4481g && this.f4488n == 0) {
                this.f4488n = i;
                this.f4489o = null;
                iVar.getRefreshLayout().setHeaderMaxDragRate(this.f4481g);
                this.f4489o = hVar;
            }
            if (this.f4490p == null && hVar.getSpinnerStyle() == SpinnerStyle.f17375d && !isInEditMode()) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) hVar.getView().getLayoutParams();
                marginLayoutParams.topMargin -= i;
                hVar.getView().setLayoutParams(marginLayoutParams);
            }
            this.f4488n = i;
            this.f4490p = iVar;
            iVar.mo4744a(this.f4487m);
            iVar.mo4740a(this, !this.f4485k);
            hVar.mo4748a(iVar, i, i2);
        }
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract
    public boolean equals(Object obj) {
        RefreshInternal hVar = this.f4489o;
        return (hVar != null && hVar.equals(obj)) || super.equals(obj);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f4494c = SpinnerStyle.f17379h;
        if (this.f4489o == null) {
            m18500a(new ClassicsHeader(getContext()));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f4494c = SpinnerStyle.f17377f;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof RefreshHeader) {
                this.f4489o = (RefreshHeader) childAt;
                this.f4495d = (RefreshInternal) childAt;
                bringChildToFront(childAt);
                return;
            }
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i, int i2) {
        RefreshInternal hVar = this.f4489o;
        if (hVar == null) {
            super.onMeasure(i, i2);
        } else if (View.MeasureSpec.getMode(i2) == Integer.MIN_VALUE) {
            hVar.getView().measure(i, i2);
            super.setMeasuredDimension(View.resolveSize(super.getSuggestedMinimumWidth(), i), hVar.getView().getMeasuredHeight());
        } else {
            super.onMeasure(i, i2);
        }
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, p067e.p282r.p283a.p284a.p285a.RefreshInternal
    public void onMoving(boolean z, float f, int i, int i2, int i3) {
        m18501a(i);
        RefreshInternal hVar = this.f4489o;
        RefreshKernel iVar = this.f4490p;
        if (hVar != null) {
            hVar.onMoving(z, f, i, i2, i3);
        }
        if (z) {
            float f2 = this.f4480f;
            float f3 = this.f4482h;
            if (f2 < f3 && f >= f3 && this.f4484j) {
                iVar.mo4743a(RefreshState.ReleaseToTwoLevel);
            } else if (this.f4480f < this.f4482h || f >= this.f4483i) {
                float f4 = this.f4480f;
                float f5 = this.f4482h;
                if (f4 >= f5 && f < f5 && this.f4486l) {
                    iVar.mo4743a(RefreshState.ReleaseToRefresh);
                } else if (!this.f4486l && iVar.getRefreshLayout().getState() != RefreshState.ReleaseToTwoLevel) {
                    iVar.mo4743a(RefreshState.PullDownToRefresh);
                }
            } else {
                iVar.mo4743a(RefreshState.PullDownToRefresh);
            }
            this.f4480f = f;
        }
    }

    public TwoLevelHeader(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f4480f = 0.0f;
        this.f4481g = 2.5f;
        this.f4482h = 1.9f;
        this.f4483i = 1.0f;
        this.f4484j = true;
        this.f4485k = true;
        this.f4486l = true;
        this.f4487m = 1000;
        this.f4494c = SpinnerStyle.f17377f;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.TwoLevelHeader);
        this.f4481g = obtainStyledAttributes.getFloat(R$styleable.TwoLevelHeader_srlMaxRage, this.f4481g);
        this.f4482h = obtainStyledAttributes.getFloat(R$styleable.TwoLevelHeader_srlFloorRage, this.f4482h);
        this.f4483i = obtainStyledAttributes.getFloat(R$styleable.TwoLevelHeader_srlRefreshRage, this.f4483i);
        this.f4481g = obtainStyledAttributes.getFloat(R$styleable.TwoLevelHeader_srlMaxRate, this.f4481g);
        this.f4482h = obtainStyledAttributes.getFloat(R$styleable.TwoLevelHeader_srlFloorRate, this.f4482h);
        this.f4483i = obtainStyledAttributes.getFloat(R$styleable.TwoLevelHeader_srlRefreshRate, this.f4483i);
        this.f4487m = obtainStyledAttributes.getInt(R$styleable.TwoLevelHeader_srlFloorDuration, this.f4487m);
        this.f4484j = obtainStyledAttributes.getBoolean(R$styleable.TwoLevelHeader_srlEnableTwoLevel, this.f4484j);
        this.f4486l = obtainStyledAttributes.getBoolean(R$styleable.TwoLevelHeader_srlEnableRefresh, this.f4486l);
        this.f4485k = obtainStyledAttributes.getBoolean(R$styleable.TwoLevelHeader_srlEnablePullToCloseTwoLevel, this.f4485k);
        obtainStyledAttributes.recycle();
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, p067e.p282r.p283a.p284a.p289e.OnStateChangedListener
    /* renamed from: a */
    public void mo4720a(@NonNull RefreshLayout jVar, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        RefreshInternal hVar = this.f4489o;
        if (hVar != null) {
            if (refreshState2 == RefreshState.ReleaseToRefresh && !this.f4486l) {
                refreshState2 = RefreshState.PullDownToRefresh;
            }
            hVar.mo4720a(jVar, refreshState, refreshState2);
            int i = C1834a.f4492a[refreshState2.ordinal()];
            boolean z = true;
            if (i == 1) {
                if (hVar.getView() != this) {
                    hVar.getView().animate().alpha(0.0f).setDuration(this.f4487m / 2);
                }
                RefreshKernel iVar = this.f4490p;
                if (iVar != null) {
                    OnTwoLevelListener dVar = this.f4491q;
                    if (dVar != null && !dVar.m4749a(jVar)) {
                        z = false;
                    }
                    iVar.startTwoLevel(z);
                }
            } else if (i == 2) {
            } else {
                if (i != 3) {
                    if (i == 4 && hVar.getView().getAlpha() == 0.0f && hVar.getView() != this) {
                        hVar.getView().setAlpha(1.0f);
                    }
                } else if (hVar.getView() != this) {
                    hVar.getView().animate().alpha(1.0f).setDuration(this.f4487m / 2);
                }
            }
        }
    }

    /* renamed from: a */
    public void m18501a(int i) {
        RefreshInternal hVar = this.f4489o;
        if (this.f4479e != i && hVar != null) {
            this.f4479e = i;
            SpinnerStyle spinnerStyle = hVar.getSpinnerStyle();
            if (spinnerStyle == SpinnerStyle.f17375d) {
                hVar.getView().setTranslationY(i);
            } else if (spinnerStyle.f17383c) {
                View view = hVar.getView();
                view.layout(view.getLeft(), view.getTop(), view.getRight(), view.getTop() + Math.max(0, i));
            }
        }
    }

    /* renamed from: a */
    public TwoLevelHeader m18500a(RefreshHeader gVar) {
        return m18499a(gVar, -1, -2);
    }

    /* renamed from: a */
    public TwoLevelHeader m18499a(RefreshHeader gVar, int i, int i2) {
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
            RefreshInternal hVar = this.f4489o;
            if (hVar != null) {
                removeView(hVar.getView());
            }
            if (gVar.getSpinnerStyle() == SpinnerStyle.f17377f) {
                addView(gVar.getView(), 0, layoutParams);
            } else {
                addView(gVar.getView(), getChildCount(), layoutParams);
            }
            this.f4489o = gVar;
            this.f4495d = gVar;
        }
        return this;
    }
}
