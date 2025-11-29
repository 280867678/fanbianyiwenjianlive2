package com.slzhibo.library.ui.view.widget.flexbox;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.Nullable;
import android.support.p001v4.view.ViewCompat;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import com.slzhibo.library.R$styleable;
import java.util.ArrayList;
import java.util.List;
import p067e.slzhibo.library.ui.view.widget.flexbox.FlexContainer;
import p067e.slzhibo.library.ui.view.widget.flexbox.FlexLine;
import p067e.slzhibo.library.ui.view.widget.flexbox.FlexboxHelper;

/* renamed from: com.slzhibo.library.ui.view.widget.flexbox.FlexboxLayout */
/* loaded from: classes2.dex */
public class FlexboxLayout extends ViewGroup implements FlexContainer {

    /* renamed from: b */
    public int f8546b;

    /* renamed from: c */
    public int f8547c;

    /* renamed from: d */
    public int f8548d;

    /* renamed from: e */
    public int f8549e;

    /* renamed from: f */
    public int f8550f;

    /* renamed from: g */
    public int f8551g;
    @Nullable

    /* renamed from: h */
    public Drawable f8552h;
    @Nullable

    /* renamed from: i */
    public Drawable f8553i;

    /* renamed from: j */
    public int f8554j;

    /* renamed from: k */
    public int f8555k;

    /* renamed from: l */
    public int f8556l;

    /* renamed from: m */
    public int f8557m;

    /* renamed from: n */
    public int[] f8558n;

    /* renamed from: o */
    public SparseIntArray f8559o;

    /* renamed from: p */
    public FlexboxHelper f8560p;

    /* renamed from: q */
    public List<FlexLine> f8561q;

    /* renamed from: r */
    public FlexboxHelper.C5889b f8562r;

    public FlexboxLayout(Context context) {
        this(context, null);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p384p.FlexContainer
    /* renamed from: a */
    public int mo2212a(View view) {
        return 0;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p384p.FlexContainer
    /* renamed from: a */
    public View mo2215a(int i) {
        return m14025d(i);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p384p.FlexContainer
    /* renamed from: a */
    public void mo2213a(int i, View view) {
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (this.f8559o == null) {
            this.f8559o = new SparseIntArray(getChildCount());
        }
        this.f8558n = this.f8560p.m2188a(view, i, layoutParams, this.f8559o);
        super.addView(view, i, layoutParams);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p384p.FlexContainer
    /* renamed from: b */
    public View mo2208b(int i) {
        return getChildAt(i);
    }

    /* renamed from: c */
    public final void m14026c(int i, int i2) {
        this.f8561q.clear();
        this.f8562r.m2151a();
        this.f8560p.m2183a(this.f8562r, i, i2);
        this.f8561q = this.f8562r.f19611a;
        this.f8560p.m2200a(i, i2);
        if (this.f8549e == 3) {
            for (FlexLine bVar : this.f8561q) {
                int i3 = Integer.MIN_VALUE;
                for (int i4 = 0; i4 < bVar.f19597h; i4++) {
                    View d = m14025d(bVar.f19604o + i4);
                    if (!(d == null || d.getVisibility() == 8)) {
                        LayoutParams layoutParams = (LayoutParams) d.getLayoutParams();
                        if (this.f8547c != 2) {
                            i3 = Math.max(i3, d.getMeasuredHeight() + Math.max(bVar.f19601l - d.getBaseline(), ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
                        } else {
                            i3 = Math.max(i3, d.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + Math.max((bVar.f19601l - d.getMeasuredHeight()) + d.getBaseline(), ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin));
                        }
                    }
                }
                bVar.f19596g = i3;
            }
        }
        this.f8560p.m2199a(i, i2, getPaddingTop() + getPaddingBottom());
        this.f8560p.m2202a();
        m14036a(this.f8546b, i, i2, this.f8562r.f19612b);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    /* renamed from: d */
    public View m14025d(int i) {
        if (i < 0) {
            return null;
        }
        int[] iArr = this.f8558n;
        if (i >= iArr.length) {
            return null;
        }
        return getChildAt(iArr[i]);
    }

    /* renamed from: e */
    public final boolean m14023e(int i) {
        if (i < 0 || i >= this.f8561q.size()) {
            return false;
        }
        return m14027c(i) ? mo2216a() ? (this.f8554j & 1) != 0 : (this.f8555k & 1) != 0 : mo2216a() ? (this.f8554j & 2) != 0 : (this.f8555k & 2) != 0;
    }

    /* renamed from: f */
    public final boolean m14022f(int i) {
        if (i < 0 || i >= this.f8561q.size()) {
            return false;
        }
        for (int i2 = i + 1; i2 < this.f8561q.size(); i2++) {
            if (this.f8561q.get(i2).m2203c() > 0) {
                return false;
            }
        }
        return mo2216a() ? (this.f8554j & 4) != 0 : (this.f8555k & 4) != 0;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p384p.FlexContainer
    public int getAlignContent() {
        return this.f8550f;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p384p.FlexContainer
    public int getAlignItems() {
        return this.f8549e;
    }

    @Nullable
    public Drawable getDividerDrawableHorizontal() {
        return this.f8552h;
    }

    @Nullable
    public Drawable getDividerDrawableVertical() {
        return this.f8553i;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p384p.FlexContainer
    public int getFlexDirection() {
        return this.f8546b;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p384p.FlexContainer
    public int getFlexItemCount() {
        return getChildCount();
    }

    public List<FlexLine> getFlexLines() {
        ArrayList arrayList = new ArrayList(this.f8561q.size());
        for (FlexLine bVar : this.f8561q) {
            if (bVar.m2203c() != 0) {
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p384p.FlexContainer
    public List<FlexLine> getFlexLinesInternal() {
        return this.f8561q;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p384p.FlexContainer
    public int getFlexWrap() {
        return this.f8547c;
    }

    public int getJustifyContent() {
        return this.f8548d;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p384p.FlexContainer
    public int getLargestMainSize() {
        int i = Integer.MIN_VALUE;
        for (FlexLine bVar : this.f8561q) {
            i = Math.max(i, bVar.f19594e);
        }
        return i;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p384p.FlexContainer
    public int getMaxLine() {
        return this.f8551g;
    }

    public int getShowDividerHorizontal() {
        return this.f8554j;
    }

    public int getShowDividerVertical() {
        return this.f8555k;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p384p.FlexContainer
    public int getSumOfCrossSize() {
        int i;
        int i2;
        int size = this.f8561q.size();
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            FlexLine bVar = this.f8561q.get(i4);
            if (m14023e(i4)) {
                if (mo2216a()) {
                    i2 = this.f8556l;
                } else {
                    i2 = this.f8557m;
                }
                i3 += i2;
            }
            if (m14022f(i4)) {
                if (mo2216a()) {
                    i = this.f8556l;
                } else {
                    i = this.f8557m;
                }
                i3 += i;
            }
            i3 += bVar.f19596g;
        }
        return i3;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.f8553i != null || this.f8552h != null) {
            if (this.f8554j != 0 || this.f8555k != 0) {
                int layoutDirection = ViewCompat.getLayoutDirection(this);
                int i = this.f8546b;
                boolean z = false;
                boolean z2 = true;
                if (i == 0) {
                    boolean z3 = layoutDirection == 1;
                    if (this.f8547c == 2) {
                        z = true;
                    }
                    m14034a(canvas, z3, z);
                } else if (i == 1) {
                    boolean z4 = layoutDirection != 1;
                    if (this.f8547c == 2) {
                        z = true;
                    }
                    m14034a(canvas, z4, z);
                } else if (i == 2) {
                    if (layoutDirection != 1) {
                        z2 = false;
                    }
                    if (this.f8547c == 2) {
                        z2 = !z2;
                    }
                    m14028b(canvas, z2, false);
                } else if (i == 3) {
                    if (layoutDirection == 1) {
                        z = true;
                    }
                    if (this.f8547c == 2) {
                        z = !z;
                    }
                    m14028b(canvas, z, true);
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int layoutDirection = ViewCompat.getLayoutDirection(this);
        int i5 = this.f8546b;
        boolean z2 = false;
        if (i5 == 0) {
            m14033a(layoutDirection == 1, i, i2, i3, i4);
        } else if (i5 == 1) {
            m14033a(layoutDirection != 1, i, i2, i3, i4);
        } else if (i5 == 2) {
            if (layoutDirection == 1) {
                z2 = true;
            }
            m14032a(this.f8547c == 2 ? !z2 : z2, false, i, i2, i3, i4);
        } else if (i5 == 3) {
            if (layoutDirection == 1) {
                z2 = true;
            }
            m14032a(this.f8547c == 2 ? !z2 : z2, true, i, i2, i3, i4);
        } else {
            throw new IllegalStateException("Invalid flex direction is set: " + this.f8546b);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        if (this.f8559o == null) {
            this.f8559o = new SparseIntArray(getChildCount());
        }
        if (this.f8560p.m2170b(this.f8559o)) {
            this.f8558n = this.f8560p.m2192a(this.f8559o);
        }
        int i3 = this.f8546b;
        if (i3 == 0 || i3 == 1) {
            m14026c(i, i2);
        } else if (i3 == 2 || i3 == 3) {
            m14024d(i, i2);
        } else {
            throw new IllegalStateException("Invalid value for the flex direction is set: " + this.f8546b);
        }
    }

    public void setAlignContent(int i) {
        if (this.f8550f != i) {
            this.f8550f = i;
            requestLayout();
        }
    }

    public void setAlignItems(int i) {
        if (this.f8549e != i) {
            this.f8549e = i;
            requestLayout();
        }
    }

    public void setDividerDrawable(Drawable drawable) {
        setDividerDrawableHorizontal(drawable);
        setDividerDrawableVertical(drawable);
    }

    public void setDividerDrawableHorizontal(@Nullable Drawable drawable) {
        if (drawable != this.f8552h) {
            this.f8552h = drawable;
            if (drawable != null) {
                this.f8556l = drawable.getIntrinsicHeight();
            } else {
                this.f8556l = 0;
            }
            m14031b();
            requestLayout();
        }
    }

    public void setDividerDrawableVertical(@Nullable Drawable drawable) {
        if (drawable != this.f8553i) {
            this.f8553i = drawable;
            if (drawable != null) {
                this.f8557m = drawable.getIntrinsicWidth();
            } else {
                this.f8557m = 0;
            }
            m14031b();
            requestLayout();
        }
    }

    public void setFlexDirection(int i) {
        if (this.f8546b != i) {
            this.f8546b = i;
            requestLayout();
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p384p.FlexContainer
    public void setFlexLines(List<FlexLine> list) {
        this.f8561q = list;
    }

    public void setFlexWrap(int i) {
        if (this.f8547c != i) {
            this.f8547c = i;
            requestLayout();
        }
    }

    public void setJustifyContent(int i) {
        if (this.f8548d != i) {
            this.f8548d = i;
            requestLayout();
        }
    }

    public void setMaxLine(int i) {
        if (this.f8551g != i) {
            this.f8551g = i;
            requestLayout();
        }
    }

    public void setShowDivider(int i) {
        setShowDividerVertical(i);
        setShowDividerHorizontal(i);
    }

    public void setShowDividerHorizontal(int i) {
        if (i != this.f8554j) {
            this.f8554j = i;
            requestLayout();
        }
    }

    public void setShowDividerVertical(int i) {
        if (i != this.f8555k) {
            this.f8555k = i;
            requestLayout();
        }
    }

    public FlexboxLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: a */
    public final void m14036a(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i3);
        if (i == 0 || i == 1) {
            i5 = getSumOfCrossSize() + getPaddingTop() + getPaddingBottom();
            i6 = getLargestMainSize();
        } else if (i == 2 || i == 3) {
            i5 = getLargestMainSize();
            i6 = getSumOfCrossSize() + getPaddingLeft() + getPaddingRight();
        } else {
            throw new IllegalArgumentException("Invalid flex direction: " + i);
        }
        if (mode == Integer.MIN_VALUE) {
            if (size < i6) {
                i4 = View.combineMeasuredStates(i4, 16777216);
            } else {
                size = i6;
            }
            i7 = View.resolveSizeAndState(size, i2, i4);
        } else if (mode == 0) {
            i7 = View.resolveSizeAndState(i6, i2, i4);
        } else if (mode == 1073741824) {
            if (size < i6) {
                i4 = View.combineMeasuredStates(i4, 16777216);
            }
            i7 = View.resolveSizeAndState(size, i2, i4);
        } else {
            throw new IllegalStateException("Unknown width mode is set: " + mode);
        }
        if (mode2 == Integer.MIN_VALUE) {
            if (size2 < i5) {
                i4 = View.combineMeasuredStates(i4, 256);
                i5 = size2;
            }
            i8 = View.resolveSizeAndState(i5, i3, i4);
        } else if (mode2 == 0) {
            i8 = View.resolveSizeAndState(i5, i3, i4);
        } else if (mode2 == 1073741824) {
            if (size2 < i5) {
                i4 = View.combineMeasuredStates(i4, 256);
            }
            i8 = View.resolveSizeAndState(size2, i3, i4);
        } else {
            throw new IllegalStateException("Unknown height mode is set: " + mode2);
        }
        setMeasuredDimension(i7, i8);
    }

    /* renamed from: b */
    public final void m14028b(Canvas canvas, boolean z, boolean z2) {
        int i;
        int i2;
        int i3;
        int i4;
        int paddingTop = getPaddingTop();
        int max = Math.max(0, (getHeight() - getPaddingBottom()) - paddingTop);
        int size = this.f8561q.size();
        for (int i5 = 0; i5 < size; i5++) {
            FlexLine bVar = this.f8561q.get(i5);
            for (int i6 = 0; i6 < bVar.f19597h; i6++) {
                int i7 = bVar.f19604o + i6;
                View d = m14025d(i7);
                if (!(d == null || d.getVisibility() == 8)) {
                    LayoutParams layoutParams = (LayoutParams) d.getLayoutParams();
                    if (m14030b(i7, i6)) {
                        if (z2) {
                            i4 = d.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                        } else {
                            i4 = (d.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - this.f8556l;
                        }
                        m14035a(canvas, bVar.f19590a, i4, bVar.f19596g);
                    }
                    if (i6 == bVar.f19597h - 1 && (this.f8554j & 4) > 0) {
                        if (z2) {
                            i3 = (d.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - this.f8556l;
                        } else {
                            i3 = d.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                        }
                        m14035a(canvas, bVar.f19590a, i3, bVar.f19596g);
                    }
                }
            }
            if (m14023e(i5)) {
                if (z) {
                    i2 = bVar.f19592c;
                } else {
                    i2 = bVar.f19590a - this.f8557m;
                }
                m14029b(canvas, i2, paddingTop, max);
            }
            if (m14022f(i5) && (this.f8555k & 4) > 0) {
                if (z) {
                    i = bVar.f19590a - this.f8557m;
                } else {
                    i = bVar.f19592c;
                }
                m14029b(canvas, i, paddingTop, max);
            }
        }
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public FlexboxLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f8551g = -1;
        this.f8560p = new FlexboxHelper(this);
        this.f8561q = new ArrayList();
        this.f8562r = new FlexboxHelper.C5889b();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.FQ_FlexboxLayout, i, 0);
        this.f8546b = obtainStyledAttributes.getInt(R$styleable.FQ_FlexboxLayout_fq_flexDirection, 0);
        this.f8547c = obtainStyledAttributes.getInt(R$styleable.FQ_FlexboxLayout_fq_flexWrap, 0);
        this.f8548d = obtainStyledAttributes.getInt(R$styleable.FQ_FlexboxLayout_fq_justifyContent, 0);
        this.f8549e = obtainStyledAttributes.getInt(R$styleable.FQ_FlexboxLayout_fq_alignItems, 4);
        this.f8550f = obtainStyledAttributes.getInt(R$styleable.FQ_FlexboxLayout_fq_alignContent, 5);
        this.f8551g = obtainStyledAttributes.getInt(R$styleable.FQ_FlexboxLayout_fq_maxLine, -1);
        Drawable drawable = obtainStyledAttributes.getDrawable(R$styleable.FQ_FlexboxLayout_fq_dividerDrawable);
        if (drawable != null) {
            setDividerDrawableHorizontal(drawable);
            setDividerDrawableVertical(drawable);
        }
        Drawable drawable2 = obtainStyledAttributes.getDrawable(R$styleable.FQ_FlexboxLayout_fq_dividerDrawableHorizontal);
        if (drawable2 != null) {
            setDividerDrawableHorizontal(drawable2);
        }
        Drawable drawable3 = obtainStyledAttributes.getDrawable(R$styleable.FQ_FlexboxLayout_fq_dividerDrawableVertical);
        if (drawable3 != null) {
            setDividerDrawableVertical(drawable3);
        }
        int i2 = obtainStyledAttributes.getInt(R$styleable.FQ_FlexboxLayout_fq_showDivider, 0);
        if (i2 != 0) {
            this.f8555k = i2;
            this.f8554j = i2;
        }
        int i3 = obtainStyledAttributes.getInt(R$styleable.FQ_FlexboxLayout_fq_showDividerVertical, 0);
        if (i3 != 0) {
            this.f8555k = i3;
        }
        int i4 = obtainStyledAttributes.getInt(R$styleable.FQ_FlexboxLayout_fq_showDividerHorizontal, 0);
        if (i4 != 0) {
            this.f8554j = i4;
        }
        obtainStyledAttributes.recycle();
    }

    /* renamed from: d */
    public final void m14024d(int i, int i2) {
        this.f8561q.clear();
        this.f8562r.m2151a();
        this.f8560p.m2166b(this.f8562r, i, i2);
        this.f8561q = this.f8562r.f19611a;
        this.f8560p.m2200a(i, i2);
        this.f8560p.m2199a(i, i2, getPaddingLeft() + getPaddingRight());
        this.f8560p.m2202a();
        m14036a(this.f8546b, i, i2, this.f8562r.f19612b);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LayoutParams) {
            return new LayoutParams((LayoutParams) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new LayoutParams(layoutParams);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p384p.FlexContainer
    /* renamed from: a */
    public boolean mo2216a() {
        int i = this.f8546b;
        return i == 0 || i == 1;
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.flexbox.FlexboxLayout$LayoutParams */
    /* loaded from: classes2.dex */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams implements FlexItem {
        public static final Parcelable.Creator<LayoutParams> CREATOR = new C2890a();

        /* renamed from: b */
        public int f8563b;

        /* renamed from: c */
        public float f8564c;

        /* renamed from: d */
        public float f8565d;

        /* renamed from: e */
        public int f8566e;

        /* renamed from: f */
        public float f8567f;

        /* renamed from: g */
        public int f8568g;

        /* renamed from: h */
        public int f8569h;

        /* renamed from: i */
        public int f8570i;

        /* renamed from: j */
        public int f8571j;

        /* renamed from: k */
        public boolean f8572k;

        /* renamed from: com.slzhibo.library.ui.view.widget.flexbox.FlexboxLayout$LayoutParams$a */
        /* loaded from: classes2.dex */
        public static class C2890a implements Parcelable.Creator<LayoutParams> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public LayoutParams createFromParcel(Parcel parcel) {
                return new LayoutParams(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public LayoutParams[] newArray(int i) {
                return new LayoutParams[i];
            }
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f8563b = 1;
            this.f8564c = 0.0f;
            this.f8565d = 1.0f;
            this.f8566e = -1;
            this.f8567f = -1.0f;
            this.f8570i = ViewCompat.MEASURED_SIZE_MASK;
            this.f8571j = ViewCompat.MEASURED_SIZE_MASK;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.FQ_FlexboxLayout_Layout);
            this.f8563b = obtainStyledAttributes.getInt(R$styleable.FQ_FlexboxLayout_Layout_fq_layout_order, 1);
            this.f8564c = obtainStyledAttributes.getFloat(R$styleable.FQ_FlexboxLayout_Layout_fq_layout_flexGrow, 0.0f);
            this.f8565d = obtainStyledAttributes.getFloat(R$styleable.FQ_FlexboxLayout_Layout_fq_layout_flexShrink, 1.0f);
            this.f8566e = obtainStyledAttributes.getInt(R$styleable.FQ_FlexboxLayout_Layout_fq_layout_alignSelf, -1);
            this.f8567f = obtainStyledAttributes.getFraction(R$styleable.FQ_FlexboxLayout_Layout_fq_layout_flexBasisPercent, 1, 1, -1.0f);
            this.f8568g = obtainStyledAttributes.getDimensionPixelSize(R$styleable.FQ_FlexboxLayout_Layout_fq_layout_minWidth, 0);
            this.f8569h = obtainStyledAttributes.getDimensionPixelSize(R$styleable.FQ_FlexboxLayout_Layout_fq_layout_minHeight, 0);
            this.f8570i = obtainStyledAttributes.getDimensionPixelSize(R$styleable.FQ_FlexboxLayout_Layout_fq_layout_maxWidth, ViewCompat.MEASURED_SIZE_MASK);
            this.f8571j = obtainStyledAttributes.getDimensionPixelSize(R$styleable.FQ_FlexboxLayout_Layout_fq_layout_maxHeight, ViewCompat.MEASURED_SIZE_MASK);
            this.f8572k = obtainStyledAttributes.getBoolean(R$styleable.FQ_FlexboxLayout_Layout_fq_layout_wrapBefore, false);
            obtainStyledAttributes.recycle();
        }

        @Override // com.slzhibo.library.p018ui.view.widget.flexbox.FlexItem
        /* renamed from: a */
        public int mo13974a() {
            return this.f8566e;
        }

        @Override // com.slzhibo.library.p018ui.view.widget.flexbox.FlexItem
        /* renamed from: b */
        public float mo13973b() {
            return this.f8565d;
        }

        @Override // com.slzhibo.library.p018ui.view.widget.flexbox.FlexItem
        /* renamed from: c */
        public int mo13972c() {
            return this.f8568g;
        }

        @Override // com.slzhibo.library.p018ui.view.widget.flexbox.FlexItem
        /* renamed from: d */
        public int mo13971d() {
            return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.slzhibo.library.p018ui.view.widget.flexbox.FlexItem
        /* renamed from: e */
        public int mo13970e() {
            return ((ViewGroup.MarginLayoutParams) this).leftMargin;
        }

        @Override // com.slzhibo.library.p018ui.view.widget.flexbox.FlexItem
        /* renamed from: f */
        public int mo13969f() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }

        @Override // com.slzhibo.library.p018ui.view.widget.flexbox.FlexItem
        /* renamed from: g */
        public float mo13968g() {
            return this.f8564c;
        }

        @Override // com.slzhibo.library.p018ui.view.widget.flexbox.FlexItem
        public int getHeight() {
            return ((ViewGroup.MarginLayoutParams) this).height;
        }

        @Override // com.slzhibo.library.p018ui.view.widget.flexbox.FlexItem
        public int getOrder() {
            return this.f8563b;
        }

        @Override // com.slzhibo.library.p018ui.view.widget.flexbox.FlexItem
        public int getWidth() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        @Override // com.slzhibo.library.p018ui.view.widget.flexbox.FlexItem
        /* renamed from: h */
        public float mo13967h() {
            return this.f8567f;
        }

        @Override // com.slzhibo.library.p018ui.view.widget.flexbox.FlexItem
        /* renamed from: i */
        public int mo13966i() {
            return ((ViewGroup.MarginLayoutParams) this).rightMargin;
        }

        @Override // com.slzhibo.library.p018ui.view.widget.flexbox.FlexItem
        /* renamed from: j */
        public int mo13965j() {
            return this.f8569h;
        }

        @Override // com.slzhibo.library.p018ui.view.widget.flexbox.FlexItem
        /* renamed from: k */
        public boolean mo13964k() {
            return this.f8572k;
        }

        @Override // com.slzhibo.library.p018ui.view.widget.flexbox.FlexItem
        /* renamed from: l */
        public int mo13963l() {
            return this.f8571j;
        }

        @Override // com.slzhibo.library.p018ui.view.widget.flexbox.FlexItem
        /* renamed from: m */
        public int mo13962m() {
            return this.f8570i;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f8563b);
            parcel.writeFloat(this.f8564c);
            parcel.writeFloat(this.f8565d);
            parcel.writeInt(this.f8566e);
            parcel.writeFloat(this.f8567f);
            parcel.writeInt(this.f8568g);
            parcel.writeInt(this.f8569h);
            parcel.writeInt(this.f8570i);
            parcel.writeInt(this.f8571j);
            parcel.writeByte(this.f8572k ? (byte) 1 : (byte) 0);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ViewGroup.MarginLayoutParams) layoutParams);
            this.f8563b = 1;
            this.f8564c = 0.0f;
            this.f8565d = 1.0f;
            this.f8566e = -1;
            this.f8567f = -1.0f;
            this.f8570i = ViewCompat.MEASURED_SIZE_MASK;
            this.f8571j = ViewCompat.MEASURED_SIZE_MASK;
            this.f8563b = layoutParams.f8563b;
            this.f8564c = layoutParams.f8564c;
            this.f8565d = layoutParams.f8565d;
            this.f8566e = layoutParams.f8566e;
            this.f8567f = layoutParams.f8567f;
            this.f8568g = layoutParams.f8568g;
            this.f8569h = layoutParams.f8569h;
            this.f8570i = layoutParams.f8570i;
            this.f8571j = layoutParams.f8571j;
            this.f8572k = layoutParams.f8572k;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f8563b = 1;
            this.f8564c = 0.0f;
            this.f8565d = 1.0f;
            this.f8566e = -1;
            this.f8567f = -1.0f;
            this.f8570i = ViewCompat.MEASURED_SIZE_MASK;
            this.f8571j = ViewCompat.MEASURED_SIZE_MASK;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f8563b = 1;
            this.f8564c = 0.0f;
            this.f8565d = 1.0f;
            this.f8566e = -1;
            this.f8567f = -1.0f;
            this.f8570i = ViewCompat.MEASURED_SIZE_MASK;
            this.f8571j = ViewCompat.MEASURED_SIZE_MASK;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LayoutParams(Parcel parcel) {
            super(0, 0);
            boolean z = false;
            this.f8563b = 1;
            this.f8564c = 0.0f;
            this.f8565d = 1.0f;
            this.f8566e = -1;
            this.f8567f = -1.0f;
            this.f8570i = ViewCompat.MEASURED_SIZE_MASK;
            this.f8571j = ViewCompat.MEASURED_SIZE_MASK;
            this.f8563b = parcel.readInt();
            this.f8564c = parcel.readFloat();
            this.f8565d = parcel.readFloat();
            this.f8566e = parcel.readInt();
            this.f8567f = parcel.readFloat();
            this.f8568g = parcel.readInt();
            this.f8569h = parcel.readInt();
            this.f8570i = parcel.readInt();
            this.f8571j = parcel.readInt();
            this.f8572k = parcel.readByte() != 0 ? true : z;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).leftMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).rightMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).topMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).height = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).width = parcel.readInt();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01f9  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m14033a(boolean z, int i, int i2, int i3, int i4) {
        float f;
        float f2;
        float f3;
        int i5;
        int i6;
        int i7;
        float f4;
        float f5;
        int i8;
        LayoutParams layoutParams;
        int i9;
        int c;
        int c2;
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int i10 = i3 - i;
        int paddingBottom = (i4 - i2) - getPaddingBottom();
        int paddingTop = getPaddingTop();
        int size = this.f8561q.size();
        int i11 = paddingTop;
        int i12 = 0;
        while (i12 < size) {
            FlexLine bVar = this.f8561q.get(i12);
            if (m14023e(i12)) {
                int i13 = this.f8556l;
                paddingBottom -= i13;
                i11 += i13;
            }
            int i14 = this.f8548d;
            if (i14 == 0) {
                f2 = paddingLeft;
                i9 = i10 - paddingRight;
            } else if (i14 == 1) {
                int i15 = bVar.f19594e;
                f2 = (i10 - i15) + paddingRight;
                i9 = i15 - paddingLeft;
            } else if (i14 != 2) {
                if (i14 == 3) {
                    f2 = paddingLeft;
                    f3 = (i10 - bVar.f19594e) / (bVar.m2203c() != 1 ? c - 1 : 1.0f);
                    f = i10 - paddingRight;
                } else if (i14 == 4) {
                    int c3 = bVar.m2203c();
                    f3 = c3 != 0 ? (i10 - bVar.f19594e) / c3 : 0.0f;
                    float f6 = f3 / 2.0f;
                    f2 = paddingLeft + f6;
                    f = (i10 - paddingRight) - f6;
                } else if (i14 == 5) {
                    f3 = bVar.m2203c() != 0 ? (i10 - bVar.f19594e) / (c2 + 1) : 0.0f;
                    f2 = paddingLeft + f3;
                    f = (i10 - paddingRight) - f3;
                } else {
                    throw new IllegalStateException("Invalid justifyContent is set: " + this.f8548d);
                }
                float max = Math.max(f3, 0.0f);
                i5 = 0;
                while (i5 < bVar.f19597h) {
                    int i16 = bVar.f19604o + i5;
                    View d = m14025d(i16);
                    if (d == null || d.getVisibility() == 8) {
                        paddingLeft = paddingLeft;
                        i6 = i5;
                    } else {
                        LayoutParams layoutParams2 = (LayoutParams) d.getLayoutParams();
                        float f7 = f2 + ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin;
                        float f8 = f - ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin;
                        if (m14030b(i16, i5)) {
                            int i17 = this.f8557m;
                            float f9 = i17;
                            f5 = f7 + f9;
                            f4 = f8 - f9;
                            i7 = i17;
                        } else {
                            f5 = f7;
                            f4 = f8;
                            i7 = 0;
                        }
                        if (i5 == bVar.f19597h - 1 && (this.f8555k & 4) > 0) {
                            i8 = this.f8557m;
                            if (this.f8547c == 2) {
                                paddingLeft = paddingLeft;
                                i6 = i5;
                                layoutParams = layoutParams2;
                                if (z) {
                                    this.f8560p.m2187a(d, bVar, Math.round(f4) - d.getMeasuredWidth(), i11, Math.round(f4), i11 + d.getMeasuredHeight());
                                } else {
                                    this.f8560p.m2187a(d, bVar, Math.round(f5), i11, Math.round(f5) + d.getMeasuredWidth(), i11 + d.getMeasuredHeight());
                                }
                            } else if (z) {
                                i6 = i5;
                                paddingLeft = paddingLeft;
                                layoutParams = layoutParams2;
                                this.f8560p.m2187a(d, bVar, Math.round(f4) - d.getMeasuredWidth(), paddingBottom - d.getMeasuredHeight(), Math.round(f4), paddingBottom);
                            } else {
                                paddingLeft = paddingLeft;
                                i6 = i5;
                                layoutParams = layoutParams2;
                                this.f8560p.m2187a(d, bVar, Math.round(f5), paddingBottom - d.getMeasuredHeight(), Math.round(f5) + d.getMeasuredWidth(), paddingBottom);
                            }
                            f2 = f5 + d.getMeasuredWidth() + max + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                            f = f4 - ((d.getMeasuredWidth() + max) + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin);
                            if (!z) {
                                bVar.m2205a(d, i8, 0, i7, 0);
                            } else {
                                bVar.m2205a(d, i7, 0, i8, 0);
                            }
                        }
                        i8 = 0;
                        if (this.f8547c == 2) {
                        }
                        f2 = f5 + d.getMeasuredWidth() + max + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                        f = f4 - ((d.getMeasuredWidth() + max) + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin);
                        if (!z) {
                        }
                    }
                    i5 = i6 + 1;
                }
                int i18 = bVar.f19596g;
                i11 += i18;
                paddingBottom -= i18;
                i12++;
                paddingLeft = paddingLeft;
            } else {
                int i19 = bVar.f19594e;
                f2 = paddingLeft + ((i10 - i19) / 2.0f);
                f = (i10 - paddingRight) - ((i10 - i19) / 2.0f);
                f3 = 0.0f;
                float max2 = Math.max(f3, 0.0f);
                i5 = 0;
                while (i5 < bVar.f19597h) {
                }
                int i182 = bVar.f19596g;
                i11 += i182;
                paddingBottom -= i182;
                i12++;
                paddingLeft = paddingLeft;
            }
            f = i9;
            f3 = 0.0f;
            float max22 = Math.max(f3, 0.0f);
            i5 = 0;
            while (i5 < bVar.f19597h) {
            }
            int i1822 = bVar.f19596g;
            i11 += i1822;
            paddingBottom -= i1822;
            i12++;
            paddingLeft = paddingLeft;
        }
    }

    /* renamed from: b */
    public final void m14029b(Canvas canvas, int i, int i2, int i3) {
        Drawable drawable = this.f8553i;
        if (drawable != null) {
            drawable.setBounds(i, i2, this.f8557m + i, i3 + i2);
            this.f8553i.draw(canvas);
        }
    }

    /* renamed from: c */
    public final boolean m14027c(int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (this.f8561q.get(i2).m2203c() > 0) {
                return false;
            }
        }
        return true;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p384p.FlexContainer
    /* renamed from: b */
    public int mo2207b(int i, int i2, int i3) {
        return ViewGroup.getChildMeasureSpec(i, i2, i3);
    }

    /* renamed from: b */
    public final void m14031b() {
        if (this.f8552h == null && this.f8553i == null) {
            setWillNotDraw(true);
        } else {
            setWillNotDraw(false);
        }
    }

    /* renamed from: b */
    public final boolean m14030b(int i, int i2) {
        return m14037a(i, i2) ? mo2216a() ? (this.f8555k & 1) != 0 : (this.f8554j & 1) != 0 : mo2216a() ? (this.f8555k & 2) != 0 : (this.f8554j & 2) != 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01f7  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m14032a(boolean z, boolean z2, int i, int i2, int i3, int i4) {
        float f;
        float f2;
        float f3;
        int i5;
        int i6;
        int i7;
        float f4;
        float f5;
        int i8;
        LayoutParams layoutParams;
        int i9;
        int c;
        int c2;
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int paddingRight = getPaddingRight();
        int paddingLeft = getPaddingLeft();
        int i10 = i4 - i2;
        int i11 = (i3 - i) - paddingRight;
        int size = this.f8561q.size();
        int i12 = paddingLeft;
        for (int i13 = 0; i13 < size; i13++) {
            FlexLine bVar = this.f8561q.get(i13);
            if (m14023e(i13)) {
                int i14 = this.f8557m;
                i12 += i14;
                i11 -= i14;
            }
            int i15 = this.f8548d;
            if (i15 == 0) {
                f = paddingTop;
                i9 = i10 - paddingBottom;
            } else if (i15 == 1) {
                int i16 = bVar.f19594e;
                f = (i10 - i16) + paddingBottom;
                i9 = i16 - paddingTop;
            } else if (i15 != 2) {
                if (i15 == 3) {
                    f = paddingTop;
                    f2 = (i10 - bVar.f19594e) / (bVar.m2203c() != 1 ? c - 1 : 1.0f);
                    f3 = i10 - paddingBottom;
                } else if (i15 == 4) {
                    int c3 = bVar.m2203c();
                    f2 = c3 != 0 ? (i10 - bVar.f19594e) / c3 : 0.0f;
                    float f6 = f2 / 2.0f;
                    f = paddingTop + f6;
                    f3 = (i10 - paddingBottom) - f6;
                } else if (i15 == 5) {
                    f2 = bVar.m2203c() != 0 ? (i10 - bVar.f19594e) / (c2 + 1) : 0.0f;
                    f = paddingTop + f2;
                    f3 = (i10 - paddingBottom) - f2;
                } else {
                    throw new IllegalStateException("Invalid justifyContent is set: " + this.f8548d);
                }
                float max = Math.max(f2, 0.0f);
                i5 = 0;
                while (i5 < bVar.f19597h) {
                    int i17 = bVar.f19604o + i5;
                    View d = m14025d(i17);
                    if (d == null || d.getVisibility() == 8) {
                        i6 = i5;
                    } else {
                        LayoutParams layoutParams2 = (LayoutParams) d.getLayoutParams();
                        float f7 = f + ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin;
                        float f8 = f3 - ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
                        if (m14030b(i17, i5)) {
                            int i18 = this.f8556l;
                            float f9 = i18;
                            f5 = f7 + f9;
                            f4 = f8 - f9;
                            i7 = i18;
                        } else {
                            f4 = f8;
                            f5 = f7;
                            i7 = 0;
                        }
                        if (i5 == bVar.f19597h - 1 && (this.f8554j & 4) > 0) {
                            i8 = this.f8556l;
                            if (z) {
                                i6 = i5;
                                layoutParams = layoutParams2;
                                if (z2) {
                                    this.f8560p.m2186a(d, bVar, false, i12, Math.round(f4) - d.getMeasuredHeight(), i12 + d.getMeasuredWidth(), Math.round(f4));
                                } else {
                                    this.f8560p.m2186a(d, bVar, false, i12, Math.round(f5), i12 + d.getMeasuredWidth(), Math.round(f5) + d.getMeasuredHeight());
                                }
                            } else if (z2) {
                                i6 = i5;
                                layoutParams = layoutParams2;
                                this.f8560p.m2186a(d, bVar, true, i11 - d.getMeasuredWidth(), Math.round(f4) - d.getMeasuredHeight(), i11, Math.round(f4));
                            } else {
                                i6 = i5;
                                layoutParams = layoutParams2;
                                this.f8560p.m2186a(d, bVar, true, i11 - d.getMeasuredWidth(), Math.round(f5), i11, Math.round(f5) + d.getMeasuredHeight());
                            }
                            f = f5 + d.getMeasuredHeight() + max + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                            f3 = f4 - ((d.getMeasuredHeight() + max) + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin);
                            if (!z2) {
                                bVar.m2205a(d, 0, i8, 0, i7);
                            } else {
                                bVar.m2205a(d, 0, i7, 0, i8);
                            }
                        }
                        i8 = 0;
                        if (z) {
                        }
                        f = f5 + d.getMeasuredHeight() + max + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                        f3 = f4 - ((d.getMeasuredHeight() + max) + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin);
                        if (!z2) {
                        }
                    }
                    i5 = i6 + 1;
                }
                int i19 = bVar.f19596g;
                i12 += i19;
                i11 -= i19;
            } else {
                int i20 = bVar.f19594e;
                f = ((i10 - i20) / 2.0f) + paddingTop;
                f3 = (i10 - paddingBottom) - ((i10 - i20) / 2.0f);
                f2 = 0.0f;
                float max2 = Math.max(f2, 0.0f);
                i5 = 0;
                while (i5 < bVar.f19597h) {
                }
                int i192 = bVar.f19596g;
                i12 += i192;
                i11 -= i192;
            }
            f3 = i9;
            f2 = 0.0f;
            float max22 = Math.max(f2, 0.0f);
            i5 = 0;
            while (i5 < bVar.f19597h) {
            }
            int i1922 = bVar.f19596g;
            i12 += i1922;
            i11 -= i1922;
        }
    }

    /* renamed from: a */
    public final void m14034a(Canvas canvas, boolean z, boolean z2) {
        int i;
        int i2;
        int i3;
        int i4;
        int paddingLeft = getPaddingLeft();
        int max = Math.max(0, (getWidth() - getPaddingRight()) - paddingLeft);
        int size = this.f8561q.size();
        for (int i5 = 0; i5 < size; i5++) {
            FlexLine bVar = this.f8561q.get(i5);
            for (int i6 = 0; i6 < bVar.f19597h; i6++) {
                int i7 = bVar.f19604o + i6;
                View d = m14025d(i7);
                if (!(d == null || d.getVisibility() == 8)) {
                    LayoutParams layoutParams = (LayoutParams) d.getLayoutParams();
                    if (m14030b(i7, i6)) {
                        if (z) {
                            i4 = d.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                        } else {
                            i4 = (d.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) - this.f8557m;
                        }
                        m14029b(canvas, i4, bVar.f19591b, bVar.f19596g);
                    }
                    if (i6 == bVar.f19597h - 1 && (this.f8555k & 4) > 0) {
                        if (z) {
                            i3 = (d.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) - this.f8557m;
                        } else {
                            i3 = d.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                        }
                        m14029b(canvas, i3, bVar.f19591b, bVar.f19596g);
                    }
                }
            }
            if (m14023e(i5)) {
                if (z2) {
                    i2 = bVar.f19593d;
                } else {
                    i2 = bVar.f19591b - this.f8556l;
                }
                m14035a(canvas, paddingLeft, i2, max);
            }
            if (m14022f(i5) && (this.f8554j & 4) > 0) {
                if (z2) {
                    i = bVar.f19591b - this.f8556l;
                } else {
                    i = bVar.f19593d;
                }
                m14035a(canvas, paddingLeft, i, max);
            }
        }
    }

    /* renamed from: a */
    public final void m14035a(Canvas canvas, int i, int i2, int i3) {
        Drawable drawable = this.f8552h;
        if (drawable != null) {
            drawable.setBounds(i, i2, i3 + i, this.f8556l + i2);
            this.f8552h.draw(canvas);
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p384p.FlexContainer
    /* renamed from: a */
    public int mo2211a(View view, int i, int i2) {
        int i3;
        int i4 = 0;
        if (mo2216a()) {
            if (m14030b(i, i2)) {
                i4 = 0 + this.f8557m;
            }
            if ((this.f8555k & 4) <= 0) {
                return i4;
            }
            i3 = this.f8557m;
        } else {
            if (m14030b(i, i2)) {
                i4 = 0 + this.f8556l;
            }
            if ((this.f8554j & 4) <= 0) {
                return i4;
            }
            i3 = this.f8556l;
        }
        return i4 + i3;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p384p.FlexContainer
    /* renamed from: a */
    public void mo2209a(FlexLine bVar) {
        if (mo2216a()) {
            if ((this.f8555k & 4) > 0) {
                int i = bVar.f19594e;
                int i2 = this.f8557m;
                bVar.f19594e = i + i2;
                bVar.f19595f += i2;
            }
        } else if ((this.f8554j & 4) > 0) {
            int i3 = bVar.f19594e;
            int i4 = this.f8556l;
            bVar.f19594e = i3 + i4;
            bVar.f19595f += i4;
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p384p.FlexContainer
    /* renamed from: a */
    public int mo2214a(int i, int i2, int i3) {
        return ViewGroup.getChildMeasureSpec(i, i2, i3);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p384p.FlexContainer
    /* renamed from: a */
    public void mo2210a(View view, int i, int i2, FlexLine bVar) {
        if (!m14030b(i, i2)) {
            return;
        }
        if (mo2216a()) {
            int i3 = bVar.f19594e;
            int i4 = this.f8557m;
            bVar.f19594e = i3 + i4;
            bVar.f19595f += i4;
            return;
        }
        int i5 = bVar.f19594e;
        int i6 = this.f8556l;
        bVar.f19594e = i5 + i6;
        bVar.f19595f += i6;
    }

    /* renamed from: a */
    public final boolean m14037a(int i, int i2) {
        for (int i3 = 1; i3 <= i2; i3++) {
            View d = m14025d(i - i3);
            if (!(d == null || d.getVisibility() == 8)) {
                return false;
            }
        }
        return true;
    }
}
