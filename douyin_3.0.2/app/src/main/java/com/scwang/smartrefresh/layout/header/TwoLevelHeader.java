package com.scwang.smartrefresh.layout.header;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.scwang.smartrefresh.layout.C5598R;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.constant.SpinnerStyle;
import com.scwang.smartrefresh.layout.internal.InternalAbstract;
import com.scwang.smartrefresh.layout.p288a.OnTwoLevelListener;
import com.scwang.smartrefresh.layout.p288a.RefreshHeader;
import com.scwang.smartrefresh.layout.p288a.RefreshInternal;
import com.scwang.smartrefresh.layout.p288a.RefreshKernel;
import com.scwang.smartrefresh.layout.p288a.RefreshLayout;

/* loaded from: classes2.dex */
public class TwoLevelHeader extends InternalAbstract implements RefreshHeader {

    /* renamed from: a */
    protected int f29910a;

    /* renamed from: b */
    protected float f29911b;

    /* renamed from: c */
    protected float f29912c;

    /* renamed from: d */
    protected float f29913d;

    /* renamed from: e */
    protected float f29914e;

    /* renamed from: f */
    protected boolean f29915f;

    /* renamed from: g */
    protected boolean f29916g;

    /* renamed from: h */
    protected int f29917h;

    /* renamed from: i */
    protected int f29918i;

    /* renamed from: j */
    protected RefreshInternal f29919j;

    /* renamed from: k */
    protected RefreshKernel f29920k;

    /* renamed from: l */
    protected OnTwoLevelListener f29921l;

    public TwoLevelHeader(@NonNull Context context) {
        this(context, null);
    }

    public TwoLevelHeader(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TwoLevelHeader(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f29911b = 0.0f;
        this.f29912c = 2.5f;
        this.f29913d = 1.9f;
        this.f29914e = 1.0f;
        this.f29915f = true;
        this.f29916g = true;
        this.f29917h = 1000;
        this.f29937B = SpinnerStyle.FixedBehind;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5598R.styleable.TwoLevelHeader);
        this.f29912c = obtainStyledAttributes.getFloat(C5598R.styleable.TwoLevelHeader_srlMaxRage, this.f29912c);
        this.f29913d = obtainStyledAttributes.getFloat(C5598R.styleable.TwoLevelHeader_srlFloorRage, this.f29913d);
        this.f29914e = obtainStyledAttributes.getFloat(C5598R.styleable.TwoLevelHeader_srlRefreshRage, this.f29914e);
        this.f29917h = obtainStyledAttributes.getInt(C5598R.styleable.TwoLevelHeader_srlFloorDuration, this.f29917h);
        this.f29915f = obtainStyledAttributes.getBoolean(C5598R.styleable.TwoLevelHeader_srlEnableTwoLevel, this.f29915f);
        this.f29916g = obtainStyledAttributes.getBoolean(C5598R.styleable.TwoLevelHeader_srlEnablePullToCloseTwoLevel, this.f29916g);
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
                this.f29919j = (RefreshHeader) childAt;
                this.f29938C = (RefreshInternal) childAt;
                bringChildToFront(childAt);
                break;
            }
            i++;
        }
        if (this.f29919j == null) {
            m5844a(new ClassicsHeader(getContext()));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f29937B = SpinnerStyle.MatchLayout;
        if (this.f29919j == null) {
            m5844a(new ClassicsHeader(getContext()));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f29937B = SpinnerStyle.FixedBehind;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        RefreshInternal hVar = this.f29919j;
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
        RefreshInternal hVar = this.f29919j;
        return (hVar != null && hVar.equals(obj)) || super.equals(obj);
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p288a.RefreshInternal
    /* renamed from: a */
    public void mo5813a(@NonNull RefreshKernel iVar, int i, int i2) {
        RefreshInternal hVar = this.f29919j;
        if (hVar != null) {
            if (((i2 + i) * 1.0f) / i != this.f29912c && this.f29918i == 0) {
                this.f29918i = i;
                this.f29919j = null;
                iVar.mo5969a().mo5908o(this.f29912c);
                this.f29919j = hVar;
            }
            if (this.f29920k == null && hVar.getSpinnerStyle() == SpinnerStyle.Translate && !isInEditMode()) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) hVar.getView().getLayoutParams();
                marginLayoutParams.topMargin -= i;
                hVar.getView().setLayoutParams(marginLayoutParams);
            }
            this.f29918i = i;
            this.f29920k = iVar;
            iVar.mo5960b(this.f29917h);
            iVar.mo5964a(this, !this.f29916g);
            hVar.mo5813a(iVar, i, i2);
        }
    }

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p289b.OnStateChangedListener
    /* renamed from: a */
    public void mo5816a(@NonNull RefreshLayout jVar, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        RefreshInternal hVar = this.f29919j;
        if (hVar != null) {
            hVar.mo5816a(jVar, refreshState, refreshState2);
            switch (refreshState2) {
                case TwoLevelReleased:
                    if (hVar.getView() != this) {
                        hVar.getView().animate().alpha(0.0f).setDuration(this.f29917h / 2);
                    }
                    RefreshKernel iVar = this.f29920k;
                    if (iVar != null) {
                        OnTwoLevelListener dVar = this.f29921l;
                        iVar.mo5962a(dVar == null || dVar.m5970a(jVar));
                        return;
                    }
                    return;
                case TwoLevel:
                default:
                    return;
                case TwoLevelFinish:
                    if (hVar.getView() != this) {
                        hVar.getView().animate().alpha(1.0f).setDuration(this.f29917h / 2);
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

    @Override // com.scwang.smartrefresh.layout.internal.InternalAbstract, com.scwang.smartrefresh.layout.p288a.RefreshInternal
    /* renamed from: a */
    public void mo5815a(boolean z, float f, int i, int i2, int i3) {
        m5846a(i);
        RefreshInternal hVar = this.f29919j;
        RefreshKernel iVar = this.f29920k;
        if (hVar != null) {
            hVar.mo5815a(z, f, i, i2, i3);
        }
        if (z) {
            float f2 = this.f29911b;
            float f3 = this.f29913d;
            if (f2 < f3 && f >= f3 && this.f29915f) {
                iVar.mo5963a(RefreshState.ReleaseToTwoLevel);
            } else if (this.f29911b < this.f29913d || f >= this.f29914e) {
                float f4 = this.f29911b;
                float f5 = this.f29913d;
                if (f4 >= f5 && f < f5) {
                    iVar.mo5963a(RefreshState.ReleaseToRefresh);
                }
            } else {
                iVar.mo5963a(RefreshState.PullDownToRefresh);
            }
            this.f29911b = f;
        }
    }

    /* renamed from: a */
    protected void m5846a(int i) {
        RefreshInternal hVar = this.f29919j;
        if (this.f29910a != i && hVar != null) {
            this.f29910a = i;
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
    public TwoLevelHeader m5844a(RefreshHeader gVar) {
        return m5843a(gVar, -1, -2);
    }

    /* renamed from: a */
    public TwoLevelHeader m5843a(RefreshHeader gVar, int i, int i2) {
        if (gVar != null) {
            RefreshInternal hVar = this.f29919j;
            if (hVar != null) {
                removeView(hVar.getView());
            }
            if (gVar.getSpinnerStyle() == SpinnerStyle.FixedBehind) {
                addView(gVar.getView(), 0, new RelativeLayout.LayoutParams(i, i2));
            } else {
                addView(gVar.getView(), i, i2);
            }
            this.f29919j = gVar;
            this.f29938C = gVar;
        }
        return this;
    }

    /* renamed from: a */
    public TwoLevelHeader m5847a(float f) {
        if (this.f29912c != f) {
            this.f29912c = f;
            RefreshKernel iVar = this.f29920k;
            if (iVar != null) {
                this.f29918i = 0;
                iVar.mo5969a().mo5908o(this.f29912c);
            }
        }
        return this;
    }

    /* renamed from: a */
    public TwoLevelHeader m5842a(boolean z) {
        RefreshKernel iVar = this.f29920k;
        this.f29916g = z;
        if (iVar != null) {
            iVar.mo5964a(this, !z);
        }
        return this;
    }

    /* renamed from: b */
    public TwoLevelHeader m5840b(float f) {
        this.f29913d = f;
        return this;
    }

    /* renamed from: c */
    public TwoLevelHeader m5837c(float f) {
        this.f29914e = f;
        return this;
    }

    /* renamed from: b */
    public TwoLevelHeader m5838b(boolean z) {
        this.f29915f = z;
        return this;
    }

    /* renamed from: b */
    public TwoLevelHeader m5839b(int i) {
        this.f29917h = i;
        return this;
    }

    /* renamed from: a */
    public TwoLevelHeader m5845a(OnTwoLevelListener dVar) {
        this.f29921l = dVar;
        return this;
    }

    /* renamed from: b */
    public TwoLevelHeader m5841b() {
        RefreshKernel iVar = this.f29920k;
        if (iVar != null) {
            iVar.mo5958c();
        }
        return this;
    }

    /* renamed from: c */
    public TwoLevelHeader m5836c(boolean z) {
        RefreshKernel iVar = this.f29920k;
        if (iVar != null) {
            OnTwoLevelListener dVar = this.f29921l;
            iVar.mo5962a(!z || dVar == null || dVar.m5970a(iVar.mo5969a()));
        }
        return this;
    }
}
