package com.scwang.smartrefresh.layout.header;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.scwang.smartrefresh.layout.R;
import com.scwang.smartrefresh.layout.b.d;
import com.scwang.smartrefresh.layout.b.g;
import com.scwang.smartrefresh.layout.b.h;
import com.scwang.smartrefresh.layout.b.i;
import com.scwang.smartrefresh.layout.b.j;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.constant.SpinnerStyle;
import com.scwang.smartrefresh.layout.internal.InternalAbstract;

/* loaded from: classes2.dex */
public class TwoLevelHeader extends InternalAbstract implements g {
    protected h A0;
    protected i B0;
    protected d C0;
    protected int r0;
    protected float s0;
    protected float t0;
    protected float u0;
    protected float v0;
    protected boolean w0;
    protected boolean x0;
    protected int y0;
    protected int z0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f9434a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f9435b = new int[SpinnerStyle.values().length];

        static {
            try {
                f9435b[SpinnerStyle.Translate.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9435b[SpinnerStyle.Scale.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f9434a = new int[RefreshState.values().length];
            try {
                f9434a[RefreshState.TwoLevelReleased.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f9434a[RefreshState.TwoLevel.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f9434a[RefreshState.TwoLevelFinish.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f9434a[RefreshState.PullDownToRefresh.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public TwoLevelHeader(@NonNull Context context) {
        this(context, null);
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.b.h
    public void a(@NonNull i iVar, int i, int i2) {
        h hVar = this.A0;
        if (hVar != null) {
            if (((i2 + i) * 1.0f) / i != this.t0 && this.z0 == 0) {
                this.z0 = i;
                this.A0 = null;
                iVar.c().d(this.t0);
                this.A0 = hVar;
            }
            if (this.B0 == null && hVar.getSpinnerStyle() == SpinnerStyle.Translate && !isInEditMode()) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) hVar.getView().getLayoutParams();
                marginLayoutParams.topMargin -= i;
                hVar.getView().setLayoutParams(marginLayoutParams);
            }
            this.z0 = i;
            this.B0 = iVar;
            iVar.b(this.y0);
            iVar.b(this, !this.x0);
            hVar.a(iVar, i, i2);
        }
    }

    public TwoLevelHeader b(float f) {
        if (this.t0 != f) {
            this.t0 = f;
            i iVar = this.B0;
            if (iVar != null) {
                this.z0 = 0;
                iVar.c().d(this.t0);
            }
        }
        return this;
    }

    public TwoLevelHeader c(boolean z) {
        i iVar = this.B0;
        this.x0 = z;
        if (iVar != null) {
            iVar.b(this, !z);
        }
        return this;
    }

    public TwoLevelHeader d(boolean z) {
        this.w0 = z;
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract
    public boolean equals(Object obj) {
        h hVar = this.A0;
        return (hVar != null && hVar.equals(obj)) || super.equals(obj);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.p0 = SpinnerStyle.MatchLayout;
        if (this.A0 == null) {
            a(new ClassicsHeader(getContext()));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.p0 = SpinnerStyle.FixedBehind;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        int childCount = getChildCount();
        int i = 0;
        while (true) {
            if (i >= childCount) {
                break;
            }
            View childAt = getChildAt(i);
            if (childAt instanceof g) {
                this.A0 = (g) childAt;
                this.q0 = (h) childAt;
                bringChildToFront(childAt);
                break;
            }
            i++;
        }
        if (this.A0 == null) {
            a(new ClassicsHeader(getContext()));
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        h hVar = this.A0;
        if (hVar == null) {
            super.onMeasure(i, i2);
        } else if (View.MeasureSpec.getMode(i2) == Integer.MIN_VALUE) {
            hVar.getView().measure(i, i2);
            super.setMeasuredDimension(View.resolveSize(super.getSuggestedMinimumWidth(), i), hVar.getView().getMeasuredHeight());
        } else {
            super.onMeasure(i, i2);
        }
    }

    public TwoLevelHeader(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TwoLevelHeader(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.s0 = 0.0f;
        this.t0 = 2.5f;
        this.u0 = 1.9f;
        this.v0 = 1.0f;
        this.w0 = true;
        this.x0 = true;
        this.y0 = 1000;
        this.p0 = SpinnerStyle.FixedBehind;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.TwoLevelHeader);
        this.t0 = obtainStyledAttributes.getFloat(R.styleable.TwoLevelHeader_srlMaxRage, this.t0);
        this.u0 = obtainStyledAttributes.getFloat(R.styleable.TwoLevelHeader_srlFloorRage, this.u0);
        this.v0 = obtainStyledAttributes.getFloat(R.styleable.TwoLevelHeader_srlRefreshRage, this.v0);
        this.y0 = obtainStyledAttributes.getInt(R.styleable.TwoLevelHeader_srlFloorDuration, this.y0);
        this.w0 = obtainStyledAttributes.getBoolean(R.styleable.TwoLevelHeader_srlEnableTwoLevel, this.w0);
        this.x0 = obtainStyledAttributes.getBoolean(R.styleable.TwoLevelHeader_srlEnablePullToCloseTwoLevel, this.x0);
        obtainStyledAttributes.recycle();
    }

    public TwoLevelHeader c(float f) {
        this.v0 = f;
        return this;
    }

    public TwoLevelHeader b(int i) {
        this.y0 = i;
        return this;
    }

    public TwoLevelHeader b() {
        i iVar = this.B0;
        if (iVar != null) {
            iVar.b();
        }
        return this;
    }

    public TwoLevelHeader b(boolean z) {
        i iVar = this.B0;
        if (iVar != null) {
            d dVar = this.C0;
            iVar.a(!z || dVar == null || dVar.a(iVar.c()));
        }
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.c.f
    public void a(@NonNull j jVar, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        h hVar = this.A0;
        if (hVar != null) {
            hVar.a(jVar, refreshState, refreshState2);
            int i = a.f9434a[refreshState2.ordinal()];
            boolean z = true;
            if (i == 1) {
                if (hVar.getView() != this) {
                    hVar.getView().animate().alpha(0.0f).setDuration(this.y0 / 2);
                }
                i iVar = this.B0;
                if (iVar != null) {
                    d dVar = this.C0;
                    if (dVar != null && !dVar.a(jVar)) {
                        z = false;
                    }
                    iVar.a(z);
                }
            } else if (i == 2) {
            } else {
                if (i != 3) {
                    if (i == 4 && hVar.getView().getAlpha() == 0.0f && hVar.getView() != this) {
                        hVar.getView().setAlpha(1.0f);
                    }
                } else if (hVar.getView() != this) {
                    hVar.getView().animate().alpha(1.0f).setDuration(this.y0 / 2);
                }
            }
        }
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.b.h
    public void a(boolean z, float f, int i, int i2, int i3) {
        a(i);
        h hVar = this.A0;
        i iVar = this.B0;
        if (hVar != null) {
            hVar.a(z, f, i, i2, i3);
        }
        if (z) {
            float f2 = this.s0;
            float f3 = this.u0;
            if (f2 < f3 && f >= f3 && this.w0) {
                iVar.a(RefreshState.ReleaseToTwoLevel);
            } else if (this.s0 < this.u0 || f >= this.v0) {
                float f4 = this.s0;
                float f5 = this.u0;
                if (f4 >= f5 && f < f5) {
                    iVar.a(RefreshState.ReleaseToRefresh);
                }
            } else {
                iVar.a(RefreshState.PullDownToRefresh);
            }
            this.s0 = f;
        }
    }

    protected void a(int i) {
        h hVar = this.A0;
        if (this.r0 != i && hVar != null) {
            this.r0 = i;
            int i2 = a.f9435b[hVar.getSpinnerStyle().ordinal()];
            if (i2 == 1) {
                hVar.getView().setTranslationY(i);
            } else if (i2 == 2) {
                View view = hVar.getView();
                view.layout(view.getLeft(), view.getTop(), view.getRight(), view.getTop() + Math.max(0, i));
            }
        }
    }

    public TwoLevelHeader a(g gVar) {
        return a(gVar, -1, -2);
    }

    public TwoLevelHeader a(g gVar, int i, int i2) {
        if (gVar != null) {
            h hVar = this.A0;
            if (hVar != null) {
                removeView(hVar.getView());
            }
            if (gVar.getSpinnerStyle() == SpinnerStyle.FixedBehind) {
                addView(gVar.getView(), 0, new RelativeLayout.LayoutParams(i, i2));
            } else {
                addView(gVar.getView(), i, i2);
            }
            this.A0 = gVar;
            this.q0 = gVar;
        }
        return this;
    }

    public TwoLevelHeader a(float f) {
        this.u0 = f;
        return this;
    }

    public TwoLevelHeader a(d dVar) {
        this.C0 = dVar;
        return this;
    }
}
