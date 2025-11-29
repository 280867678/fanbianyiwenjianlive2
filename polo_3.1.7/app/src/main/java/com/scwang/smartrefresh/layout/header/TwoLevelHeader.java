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
import e.r.a.a.a.d;
import e.r.a.a.a.g;
import e.r.a.a.a.h;
import e.r.a.a.a.i;
import e.r.a.a.a.j;
import e.r.a.a.b.b;

/* loaded from: classes.dex */
public class TwoLevelHeader extends InternalAbstract implements g {

    /* renamed from: e  reason: collision with root package name */
    public int f3021e;

    /* renamed from: f  reason: collision with root package name */
    public float f3022f;

    /* renamed from: g  reason: collision with root package name */
    public float f3023g;

    /* renamed from: h  reason: collision with root package name */
    public float f3024h;

    /* renamed from: i  reason: collision with root package name */
    public float f3025i;
    public boolean j;
    public boolean k;
    public boolean l;
    public int m;
    public int n;
    public h o;
    public i p;
    public d q;

    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f3026a = new int[RefreshState.values().length];

        static {
            try {
                f3026a[RefreshState.TwoLevelReleased.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3026a[RefreshState.TwoLevel.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3026a[RefreshState.TwoLevelFinish.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3026a[RefreshState.PullDownToRefresh.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public TwoLevelHeader(Context context) {
        this(context, null);
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, e.r.a.a.a.h
    public void a(@NonNull i iVar, int i2, int i3) {
        h hVar = this.o;
        if (hVar != null) {
            if (((i3 + i2) * 1.0f) / i2 != this.f3023g && this.n == 0) {
                this.n = i2;
                this.o = null;
                iVar.getRefreshLayout().setHeaderMaxDragRate(this.f3023g);
                this.o = hVar;
            }
            if (this.p == null && hVar.getSpinnerStyle() == b.f11621d && !isInEditMode()) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) hVar.getView().getLayoutParams();
                marginLayoutParams.topMargin -= i2;
                hVar.getView().setLayoutParams(marginLayoutParams);
            }
            this.n = i2;
            this.p = iVar;
            iVar.a(this.m);
            iVar.a(this, !this.k);
            hVar.a(iVar, i2, i3);
        }
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract
    public boolean equals(Object obj) {
        h hVar = this.o;
        return (hVar != null && hVar.equals(obj)) || super.equals(obj);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f3028c = b.f11625h;
        if (this.o == null) {
            a(new ClassicsHeader(getContext()));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f3028c = b.f11623f;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if (childAt instanceof g) {
                this.o = (g) childAt;
                this.f3029d = (h) childAt;
                bringChildToFront(childAt);
                return;
            }
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i2, int i3) {
        h hVar = this.o;
        if (hVar == null) {
            super.onMeasure(i2, i3);
        } else if (View.MeasureSpec.getMode(i3) == Integer.MIN_VALUE) {
            hVar.getView().measure(i2, i3);
            super.setMeasuredDimension(View.resolveSize(super.getSuggestedMinimumWidth(), i2), hVar.getView().getMeasuredHeight());
        } else {
            super.onMeasure(i2, i3);
        }
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, e.r.a.a.a.h
    public void onMoving(boolean z, float f2, int i2, int i3, int i4) {
        a(i2);
        h hVar = this.o;
        i iVar = this.p;
        if (hVar != null) {
            hVar.onMoving(z, f2, i2, i3, i4);
        }
        if (z) {
            float f3 = this.f3022f;
            float f4 = this.f3024h;
            if (f3 < f4 && f2 >= f4 && this.j) {
                iVar.a(RefreshState.ReleaseToTwoLevel);
            } else if (this.f3022f < this.f3024h || f2 >= this.f3025i) {
                float f5 = this.f3022f;
                float f6 = this.f3024h;
                if (f5 >= f6 && f2 < f6 && this.l) {
                    iVar.a(RefreshState.ReleaseToRefresh);
                } else if (!this.l && iVar.getRefreshLayout().getState() != RefreshState.ReleaseToTwoLevel) {
                    iVar.a(RefreshState.PullDownToRefresh);
                }
            } else {
                iVar.a(RefreshState.PullDownToRefresh);
            }
            this.f3022f = f2;
        }
    }

    public TwoLevelHeader(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f3022f = 0.0f;
        this.f3023g = 2.5f;
        this.f3024h = 1.9f;
        this.f3025i = 1.0f;
        this.j = true;
        this.k = true;
        this.l = true;
        this.m = 1000;
        this.f3028c = b.f11623f;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.TwoLevelHeader);
        this.f3023g = obtainStyledAttributes.getFloat(R$styleable.TwoLevelHeader_srlMaxRage, this.f3023g);
        this.f3024h = obtainStyledAttributes.getFloat(R$styleable.TwoLevelHeader_srlFloorRage, this.f3024h);
        this.f3025i = obtainStyledAttributes.getFloat(R$styleable.TwoLevelHeader_srlRefreshRage, this.f3025i);
        this.f3023g = obtainStyledAttributes.getFloat(R$styleable.TwoLevelHeader_srlMaxRate, this.f3023g);
        this.f3024h = obtainStyledAttributes.getFloat(R$styleable.TwoLevelHeader_srlFloorRate, this.f3024h);
        this.f3025i = obtainStyledAttributes.getFloat(R$styleable.TwoLevelHeader_srlRefreshRate, this.f3025i);
        this.m = obtainStyledAttributes.getInt(R$styleable.TwoLevelHeader_srlFloorDuration, this.m);
        this.j = obtainStyledAttributes.getBoolean(R$styleable.TwoLevelHeader_srlEnableTwoLevel, this.j);
        this.l = obtainStyledAttributes.getBoolean(R$styleable.TwoLevelHeader_srlEnableRefresh, this.l);
        this.k = obtainStyledAttributes.getBoolean(R$styleable.TwoLevelHeader_srlEnablePullToCloseTwoLevel, this.k);
        obtainStyledAttributes.recycle();
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, e.r.a.a.e.f
    public void a(@NonNull j jVar, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        h hVar = this.o;
        if (hVar != null) {
            if (refreshState2 == RefreshState.ReleaseToRefresh && !this.l) {
                refreshState2 = RefreshState.PullDownToRefresh;
            }
            hVar.a(jVar, refreshState, refreshState2);
            int i2 = a.f3026a[refreshState2.ordinal()];
            boolean z = true;
            if (i2 == 1) {
                if (hVar.getView() != this) {
                    hVar.getView().animate().alpha(0.0f).setDuration(this.m / 2);
                }
                i iVar = this.p;
                if (iVar != null) {
                    d dVar = this.q;
                    if (dVar != null && !dVar.a(jVar)) {
                        z = false;
                    }
                    iVar.startTwoLevel(z);
                }
            } else if (i2 == 2) {
            } else {
                if (i2 != 3) {
                    if (i2 == 4 && hVar.getView().getAlpha() == 0.0f && hVar.getView() != this) {
                        hVar.getView().setAlpha(1.0f);
                    }
                } else if (hVar.getView() != this) {
                    hVar.getView().animate().alpha(1.0f).setDuration(this.m / 2);
                }
            }
        }
    }

    public void a(int i2) {
        h hVar = this.o;
        if (this.f3021e != i2 && hVar != null) {
            this.f3021e = i2;
            b spinnerStyle = hVar.getSpinnerStyle();
            if (spinnerStyle == b.f11621d) {
                hVar.getView().setTranslationY(i2);
            } else if (spinnerStyle.f11629c) {
                View view = hVar.getView();
                view.layout(view.getLeft(), view.getTop(), view.getRight(), view.getTop() + Math.max(0, i2));
            }
        }
    }

    public TwoLevelHeader a(g gVar) {
        return a(gVar, -1, -2);
    }

    public TwoLevelHeader a(g gVar, int i2, int i3) {
        if (gVar != null) {
            if (i2 == 0) {
                i2 = -1;
            }
            if (i3 == 0) {
                i3 = -2;
            }
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i2, i3);
            ViewGroup.LayoutParams layoutParams2 = gVar.getView().getLayoutParams();
            if (layoutParams2 instanceof RelativeLayout.LayoutParams) {
                layoutParams = (RelativeLayout.LayoutParams) layoutParams2;
            }
            h hVar = this.o;
            if (hVar != null) {
                removeView(hVar.getView());
            }
            if (gVar.getSpinnerStyle() == b.f11623f) {
                addView(gVar.getView(), 0, layoutParams);
            } else {
                addView(gVar.getView(), getChildCount(), layoutParams);
            }
            this.o = gVar;
            this.f3029d = gVar;
        }
        return this;
    }
}
