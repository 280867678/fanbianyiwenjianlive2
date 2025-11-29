package com.scwang.smartrefresh.layout.header;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.scwang.smartrefresh.layout.C6668R;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.constant.SpinnerStyle;
import com.scwang.smartrefresh.layout.internal.InternalAbstract;
import com.scwang.smartrefresh.layout.p317a.OnTwoLevelListener;
import com.scwang.smartrefresh.layout.p317a.RefreshHeader;
import com.scwang.smartrefresh.layout.p317a.RefreshInternal;
import com.scwang.smartrefresh.layout.p317a.RefreshKernel;
import com.scwang.smartrefresh.layout.p317a.RefreshLayout;

/* loaded from: classes2.dex */
public class TwoLevelHeader extends InternalAbstract implements RefreshHeader {

    /* renamed from: a */
    protected int f33543a;

    /* renamed from: b */
    protected float f33544b;

    /* renamed from: c */
    protected float f33545c;

    /* renamed from: d */
    protected float f33546d;

    /* renamed from: e */
    protected float f33547e;

    /* renamed from: f */
    protected boolean f33548f;

    /* renamed from: g */
    protected boolean f33549g;

    /* renamed from: h */
    protected int f33550h;

    /* renamed from: i */
    protected int f33551i;

    /* renamed from: j */
    protected RefreshInternal f33552j;

    /* renamed from: k */
    protected RefreshKernel f33553k;

    /* renamed from: l */
    protected OnTwoLevelListener f33554l;

    public TwoLevelHeader(@NonNull Context context) {
        this(context, null);
    }

    public TwoLevelHeader(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TwoLevelHeader(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f33544b = 0.0f;
        this.f33545c = 2.5f;
        this.f33546d = 1.9f;
        this.f33547e = 1.0f;
        this.f33548f = true;
        this.f33549g = true;
        this.f33550h = 1000;
        this.f33570B = SpinnerStyle.FixedBehind;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6668R.styleable.TwoLevelHeader);
        this.f33545c = obtainStyledAttributes.getFloat(C6668R.styleable.TwoLevelHeader_srlMaxRage, this.f33545c);
        this.f33546d = obtainStyledAttributes.getFloat(C6668R.styleable.TwoLevelHeader_srlFloorRage, this.f33546d);
        this.f33547e = obtainStyledAttributes.getFloat(C6668R.styleable.TwoLevelHeader_srlRefreshRage, this.f33547e);
        this.f33550h = obtainStyledAttributes.getInt(C6668R.styleable.TwoLevelHeader_srlFloorDuration, this.f33550h);
        this.f33548f = obtainStyledAttributes.getBoolean(C6668R.styleable.TwoLevelHeader_srlEnableTwoLevel, this.f33548f);
        this.f33549g = obtainStyledAttributes.getBoolean(C6668R.styleable.TwoLevelHeader_srlEnablePullToCloseTwoLevel, this.f33549g);
        obtainStyledAttributes.recycle();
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
            if (childAt instanceof RefreshHeader) {
                this.f33552j = (RefreshHeader) childAt;
                this.f33571C = (RefreshInternal) childAt;
                bringChildToFront(childAt);
                break;
            }
            i++;
        }
        if (this.f33552j == null) {
            m5765a(new ClassicsHeader(getContext()));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f33570B = SpinnerStyle.MatchLayout;
        if (this.f33552j == null) {
            m5765a(new ClassicsHeader(getContext()));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f33570B = SpinnerStyle.FixedBehind;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        RefreshInternal hVar = this.f33552j;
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
        RefreshInternal hVar = this.f33552j;
        return (hVar != null && hVar.equals(obj)) || super.equals(obj);
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p317a.RefreshInternal
    /* renamed from: a */
    public void mo5734a(@NonNull RefreshKernel iVar, int i, int i2) {
        RefreshInternal hVar = this.f33552j;
        if (hVar != null) {
            if (((i2 + i) * 1.0f) / i != this.f33545c && this.f33551i == 0) {
                this.f33551i = i;
                this.f33552j = null;
                iVar.mo5890a().mo5829o(this.f33545c);
                this.f33552j = hVar;
            }
            if (this.f33553k == null && hVar.getSpinnerStyle() == SpinnerStyle.Translate && !isInEditMode()) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) hVar.getView().getLayoutParams();
                marginLayoutParams.topMargin -= i;
                hVar.getView().setLayoutParams(marginLayoutParams);
            }
            this.f33551i = i;
            this.f33553k = iVar;
            iVar.mo5881b(this.f33550h);
            iVar.mo5885a(this, !this.f33549g);
            hVar.mo5734a(iVar, i, i2);
        }
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p318b.OnStateChangedListener
    /* renamed from: a */
    public void mo5737a(@NonNull RefreshLayout jVar, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        RefreshInternal hVar = this.f33552j;
        if (hVar != null) {
            hVar.mo5737a(jVar, refreshState, refreshState2);
            switch (refreshState2) {
                case TwoLevelReleased:
                    if (hVar.getView() != this) {
                        hVar.getView().animate().alpha(0.0f).setDuration(this.f33550h / 2);
                    }
                    RefreshKernel iVar = this.f33553k;
                    if (iVar != null) {
                        OnTwoLevelListener dVar = this.f33554l;
                        iVar.mo5883a(dVar == null || dVar.m5891a(jVar));
                        return;
                    }
                    return;
                case TwoLevel:
                default:
                    return;
                case TwoLevelFinish:
                    if (hVar.getView() != this) {
                        hVar.getView().animate().alpha(1.0f).setDuration(this.f33550h / 2);
                        return;
                    }
                    return;
                case PullDownToRefresh:
                    if (hVar.getView().getAlpha() == 0.0f && hVar.getView() != this) {
                        hVar.getView().setAlpha(1.0f);
                        return;
                    }
                    return;
            }
        }
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p317a.RefreshInternal
    /* renamed from: a */
    public void mo5736a(boolean z, float f, int i, int i2, int i3) {
        m5767a(i);
        RefreshInternal hVar = this.f33552j;
        RefreshKernel iVar = this.f33553k;
        if (hVar != null) {
            hVar.mo5736a(z, f, i, i2, i3);
        }
        if (z) {
            float f2 = this.f33544b;
            float f3 = this.f33546d;
            if (f2 < f3 && f >= f3 && this.f33548f) {
                iVar.mo5884a(RefreshState.ReleaseToTwoLevel);
            } else if (this.f33544b < this.f33546d || f >= this.f33547e) {
                float f4 = this.f33544b;
                float f5 = this.f33546d;
                if (f4 >= f5 && f < f5) {
                    iVar.mo5884a(RefreshState.ReleaseToRefresh);
                }
            } else {
                iVar.mo5884a(RefreshState.PullDownToRefresh);
            }
            this.f33544b = f;
        }
    }

    /* renamed from: a */
    protected void m5767a(int i) {
        RefreshInternal hVar = this.f33552j;
        if (this.f33543a != i && hVar != null) {
            this.f33543a = i;
            switch (hVar.getSpinnerStyle()) {
                case Translate:
                    hVar.getView().setTranslationY(i);
                    return;
                case Scale:
                    View view = hVar.getView();
                    view.layout(view.getLeft(), view.getTop(), view.getRight(), view.getTop() + Math.max(0, i));
                    return;
                default:
                    return;
            }
        }
    }

    /* renamed from: a */
    public TwoLevelHeader m5765a(RefreshHeader gVar) {
        return m5764a(gVar, -1, -2);
    }

    /* renamed from: a */
    public TwoLevelHeader m5764a(RefreshHeader gVar, int i, int i2) {
        if (gVar != null) {
            RefreshInternal hVar = this.f33552j;
            if (hVar != null) {
                removeView(hVar.getView());
            }
            if (gVar.getSpinnerStyle() == SpinnerStyle.FixedBehind) {
                addView(gVar.getView(), 0, new RelativeLayout.LayoutParams(i, i2));
            } else {
                addView(gVar.getView(), i, i2);
            }
            this.f33552j = gVar;
            this.f33571C = gVar;
        }
        return this;
    }

    /* renamed from: a */
    public TwoLevelHeader m5768a(float f) {
        if (this.f33545c != f) {
            this.f33545c = f;
            RefreshKernel iVar = this.f33553k;
            if (iVar != null) {
                this.f33551i = 0;
                iVar.mo5890a().mo5829o(this.f33545c);
            }
        }
        return this;
    }

    /* renamed from: a */
    public TwoLevelHeader m5763a(boolean z) {
        RefreshKernel iVar = this.f33553k;
        this.f33549g = z;
        if (iVar != null) {
            iVar.mo5885a(this, !z);
        }
        return this;
    }

    /* renamed from: b */
    public TwoLevelHeader m5761b(float f) {
        this.f33546d = f;
        return this;
    }

    /* renamed from: c */
    public TwoLevelHeader m5758c(float f) {
        this.f33547e = f;
        return this;
    }

    /* renamed from: b */
    public TwoLevelHeader m5759b(boolean z) {
        this.f33548f = z;
        return this;
    }

    /* renamed from: b */
    public TwoLevelHeader m5760b(int i) {
        this.f33550h = i;
        return this;
    }

    /* renamed from: a */
    public TwoLevelHeader m5766a(OnTwoLevelListener dVar) {
        this.f33554l = dVar;
        return this;
    }

    /* renamed from: b */
    public TwoLevelHeader m5762b() {
        RefreshKernel iVar = this.f33553k;
        if (iVar != null) {
            iVar.mo5879c();
        }
        return this;
    }

    /* renamed from: c */
    public TwoLevelHeader m5757c(boolean z) {
        RefreshKernel iVar = this.f33553k;
        if (iVar != null) {
            OnTwoLevelListener dVar = this.f33554l;
            iVar.mo5883a(!z || dVar == null || dVar.m5891a(iVar.mo5890a()));
        }
        return this;
    }
}
