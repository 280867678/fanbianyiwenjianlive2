package com.google.android.flexbox;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.view.ViewCompat;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.flexbox.C6903i;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public class FlexboxLayout extends ViewGroup implements AbstractC6899e {

    /* renamed from: b */
    public static final int f22839b = 0;

    /* renamed from: c */
    public static final int f22840c = 1;

    /* renamed from: d */
    public static final int f22841d = 2;

    /* renamed from: e */
    public static final int f22842e = 4;

    /* renamed from: f */
    private int f22843f;

    /* renamed from: g */
    private int f22844g;

    /* renamed from: h */
    private int f22845h;

    /* renamed from: i */
    private int f22846i;

    /* renamed from: j */
    private int f22847j;

    /* renamed from: k */
    private int f22848k;
    @AbstractC0209ag

    /* renamed from: l */
    private Drawable f22849l;
    @AbstractC0209ag

    /* renamed from: m */
    private Drawable f22850m;

    /* renamed from: n */
    private int f22851n;

    /* renamed from: o */
    private int f22852o;

    /* renamed from: p */
    private int f22853p;

    /* renamed from: q */
    private int f22854q;

    /* renamed from: r */
    private int[] f22855r;

    /* renamed from: s */
    private SparseIntArray f22856s;

    /* renamed from: t */
    private C6903i f22857t;

    /* renamed from: u */
    private List<C6901g> f22858u;

    /* renamed from: v */
    private C6903i.C6905a f22859v;

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.flexbox.FlexboxLayout$a */
    /* loaded from: classes3.dex */
    public @interface AbstractC6887a {
    }

    @Override // com.google.android.flexbox.AbstractC6899e
    /* renamed from: a */
    public int mo47167a(View view) {
        return 0;
    }

    @Override // com.google.android.flexbox.AbstractC6899e
    /* renamed from: a */
    public void mo47168a(int i, View view) {
    }

    public FlexboxLayout(Context context) {
        this(context, null);
    }

    public FlexboxLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FlexboxLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f22848k = -1;
        this.f22857t = new C6903i(this);
        this.f22858u = new ArrayList();
        this.f22859v = new C6903i.C6905a();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6893R.styleable.FlexboxLayout, i, 0);
        this.f22843f = obtainStyledAttributes.getInt(C6893R.styleable.FlexboxLayout_flexDirection, 0);
        this.f22844g = obtainStyledAttributes.getInt(C6893R.styleable.FlexboxLayout_flexWrap, 0);
        this.f22845h = obtainStyledAttributes.getInt(C6893R.styleable.FlexboxLayout_justifyContent, 0);
        this.f22846i = obtainStyledAttributes.getInt(C6893R.styleable.FlexboxLayout_alignItems, 4);
        this.f22847j = obtainStyledAttributes.getInt(C6893R.styleable.FlexboxLayout_alignContent, 5);
        this.f22848k = obtainStyledAttributes.getInt(C6893R.styleable.FlexboxLayout_maxLine, -1);
        Drawable drawable = obtainStyledAttributes.getDrawable(C6893R.styleable.FlexboxLayout_dividerDrawable);
        if (drawable != null) {
            setDividerDrawableHorizontal(drawable);
            setDividerDrawableVertical(drawable);
        }
        Drawable drawable2 = obtainStyledAttributes.getDrawable(C6893R.styleable.FlexboxLayout_dividerDrawableHorizontal);
        if (drawable2 != null) {
            setDividerDrawableHorizontal(drawable2);
        }
        Drawable drawable3 = obtainStyledAttributes.getDrawable(C6893R.styleable.FlexboxLayout_dividerDrawableVertical);
        if (drawable3 != null) {
            setDividerDrawableVertical(drawable3);
        }
        int i2 = obtainStyledAttributes.getInt(C6893R.styleable.FlexboxLayout_showDivider, 0);
        if (i2 != 0) {
            this.f22852o = i2;
            this.f22851n = i2;
        }
        int i3 = obtainStyledAttributes.getInt(C6893R.styleable.FlexboxLayout_showDividerVertical, 0);
        if (i3 != 0) {
            this.f22852o = i3;
        }
        int i4 = obtainStyledAttributes.getInt(C6893R.styleable.FlexboxLayout_showDividerHorizontal, 0);
        if (i4 != 0) {
            this.f22851n = i4;
        }
        obtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        if (this.f22856s == null) {
            this.f22856s = new SparseIntArray(getChildCount());
        }
        if (this.f22857t.m47121b(this.f22856s)) {
            this.f22855r = this.f22857t.m47143a(this.f22856s);
        }
        int i3 = this.f22843f;
        if (i3 == 0 || i3 == 1) {
            m47330a(i, i2);
        } else if (i3 == 2 || i3 == 3) {
            m47322b(i, i2);
        } else {
            throw new IllegalStateException("Invalid value for the flex direction is set: " + this.f22843f);
        }
    }

    @Override // com.google.android.flexbox.AbstractC6899e
    public int getFlexItemCount() {
        return getChildCount();
    }

    @Override // com.google.android.flexbox.AbstractC6899e
    /* renamed from: a */
    public View mo47170a(int i) {
        return getChildAt(i);
    }

    /* renamed from: c */
    public View m47319c(int i) {
        if (i < 0) {
            return null;
        }
        int[] iArr = this.f22855r;
        if (i >= iArr.length) {
            return null;
        }
        return getChildAt(iArr[i]);
    }

    @Override // com.google.android.flexbox.AbstractC6899e
    /* renamed from: b */
    public View mo47163b(int i) {
        return m47319c(i);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (this.f22856s == null) {
            this.f22856s = new SparseIntArray(getChildCount());
        }
        this.f22855r = this.f22857t.m47139a(view, i, layoutParams, this.f22856s);
        super.addView(view, i, layoutParams);
    }

    /* renamed from: a */
    private void m47330a(int i, int i2) {
        this.f22858u.clear();
        this.f22859v.m47102a();
        this.f22857t.m47134a(this.f22859v, i, i2);
        this.f22858u = this.f22859v.f22989a;
        this.f22857t.m47151a(i, i2);
        if (this.f22846i == 3) {
            for (C6901g gVar : this.f22858u) {
                int i3 = Integer.MIN_VALUE;
                for (int i4 = 0; i4 < gVar.f22969h; i4++) {
                    View c = m47319c(gVar.f22976o + i4);
                    if (!(c == null || c.getVisibility() == 8)) {
                        LayoutParams layoutParams = (LayoutParams) c.getLayoutParams();
                        if (this.f22844g != 2) {
                            i3 = Math.max(i3, c.getMeasuredHeight() + Math.max(gVar.f22973l - c.getBaseline(), layoutParams.topMargin) + layoutParams.bottomMargin);
                        } else {
                            i3 = Math.max(i3, c.getMeasuredHeight() + layoutParams.topMargin + Math.max((gVar.f22973l - c.getMeasuredHeight()) + c.getBaseline(), layoutParams.bottomMargin));
                        }
                    }
                }
                gVar.f22968g = i3;
            }
        }
        this.f22857t.m47125b(i, i2, getPaddingTop() + getPaddingBottom());
        this.f22857t.m47153a();
        m47329a(this.f22843f, i, i2, this.f22859v.f22990b);
    }

    /* renamed from: b */
    private void m47322b(int i, int i2) {
        this.f22858u.clear();
        this.f22859v.m47102a();
        this.f22857t.m47117b(this.f22859v, i, i2);
        this.f22858u = this.f22859v.f22989a;
        this.f22857t.m47151a(i, i2);
        this.f22857t.m47125b(i, i2, getPaddingLeft() + getPaddingRight());
        this.f22857t.m47153a();
        m47329a(this.f22843f, i, i2, this.f22859v.f22990b);
    }

    /* renamed from: a */
    private void m47329a(int i, int i2, int i3, int i4) {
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

    @Override // com.google.android.flexbox.AbstractC6899e
    public int getLargestMainSize() {
        int i = Integer.MIN_VALUE;
        for (C6901g gVar : this.f22858u) {
            i = Math.max(i, gVar.f22966e);
        }
        return i;
    }

    @Override // com.google.android.flexbox.AbstractC6899e
    public int getSumOfCrossSize() {
        int i;
        int i2;
        int size = this.f22858u.size();
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            C6901g gVar = this.f22858u.get(i4);
            if (m47317d(i4)) {
                if (mo47171a()) {
                    i2 = this.f22853p;
                } else {
                    i2 = this.f22854q;
                }
                i3 += i2;
            }
            if (m47314f(i4)) {
                if (mo47171a()) {
                    i = this.f22853p;
                } else {
                    i = this.f22854q;
                }
                i3 += i;
            }
            i3 += gVar.f22968g;
        }
        return i3;
    }

    @Override // com.google.android.flexbox.AbstractC6899e
    /* renamed from: a */
    public boolean mo47171a() {
        int i = this.f22843f;
        return i == 0 || i == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int layoutDirection = ViewCompat.getLayoutDirection(this);
        int i5 = this.f22843f;
        boolean z2 = false;
        if (i5 == 0) {
            m47325a(layoutDirection == 1, i, i2, i3, i4);
        } else if (i5 == 1) {
            m47325a(layoutDirection != 1, i, i2, i3, i4);
        } else if (i5 == 2) {
            if (layoutDirection == 1) {
                z2 = true;
            }
            m47324a(this.f22844g == 2 ? !z2 : z2, false, i, i2, i3, i4);
        } else if (i5 == 3) {
            if (layoutDirection == 1) {
                z2 = true;
            }
            m47324a(this.f22844g == 2 ? !z2 : z2, true, i, i2, i3, i4);
        } else {
            throw new IllegalStateException("Invalid flex direction is set: " + this.f22843f);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01fc  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m47325a(boolean r29, int r30, int r31, int r32, int r33) {
        /*
            Method dump skipped, instructions count: 558
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayout.m47325a(boolean, int, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01fd  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m47324a(boolean r30, boolean r31, int r32, int r33, int r34, int r35) {
        /*
            Method dump skipped, instructions count: 549
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayout.m47324a(boolean, boolean, int, int, int, int):void");
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.f22850m != null || this.f22849l != null) {
            if (this.f22851n != 0 || this.f22852o != 0) {
                int layoutDirection = ViewCompat.getLayoutDirection(this);
                int i = this.f22843f;
                boolean z = false;
                boolean z2 = true;
                if (i == 0) {
                    boolean z3 = layoutDirection == 1;
                    if (this.f22844g == 2) {
                        z = true;
                    }
                    m47327a(canvas, z3, z);
                } else if (i == 1) {
                    boolean z4 = layoutDirection != 1;
                    if (this.f22844g == 2) {
                        z = true;
                    }
                    m47327a(canvas, z4, z);
                } else if (i == 2) {
                    if (layoutDirection != 1) {
                        z2 = false;
                    }
                    if (this.f22844g == 2) {
                        z2 = !z2;
                    }
                    m47320b(canvas, z2, false);
                } else if (i == 3) {
                    if (layoutDirection == 1) {
                        z = true;
                    }
                    if (this.f22844g == 2) {
                        z = !z;
                    }
                    m47320b(canvas, z, true);
                }
            }
        }
    }

    /* renamed from: a */
    private void m47327a(Canvas canvas, boolean z, boolean z2) {
        int i;
        int i2;
        int i3;
        int i4;
        int paddingLeft = getPaddingLeft();
        int max = Math.max(0, (getWidth() - getPaddingRight()) - paddingLeft);
        int size = this.f22858u.size();
        for (int i5 = 0; i5 < size; i5++) {
            C6901g gVar = this.f22858u.get(i5);
            for (int i6 = 0; i6 < gVar.f22969h; i6++) {
                int i7 = gVar.f22976o + i6;
                View c = m47319c(i7);
                if (!(c == null || c.getVisibility() == 8)) {
                    LayoutParams layoutParams = (LayoutParams) c.getLayoutParams();
                    if (m47318c(i7, i6)) {
                        if (z) {
                            i4 = c.getRight() + layoutParams.rightMargin;
                        } else {
                            i4 = (c.getLeft() - layoutParams.leftMargin) - this.f22854q;
                        }
                        m47328a(canvas, i4, gVar.f22963b, gVar.f22968g);
                    }
                    if (i6 == gVar.f22969h - 1 && (this.f22852o & 4) > 0) {
                        if (z) {
                            i3 = (c.getLeft() - layoutParams.leftMargin) - this.f22854q;
                        } else {
                            i3 = c.getRight() + layoutParams.rightMargin;
                        }
                        m47328a(canvas, i3, gVar.f22963b, gVar.f22968g);
                    }
                }
            }
            if (m47317d(i5)) {
                if (z2) {
                    i2 = gVar.f22965d;
                } else {
                    i2 = gVar.f22963b - this.f22853p;
                }
                m47321b(canvas, paddingLeft, i2, max);
            }
            if (m47314f(i5) && (this.f22851n & 4) > 0) {
                if (z2) {
                    i = gVar.f22963b - this.f22853p;
                } else {
                    i = gVar.f22965d;
                }
                m47321b(canvas, paddingLeft, i, max);
            }
        }
    }

    /* renamed from: b */
    private void m47320b(Canvas canvas, boolean z, boolean z2) {
        int i;
        int i2;
        int i3;
        int i4;
        int paddingTop = getPaddingTop();
        int max = Math.max(0, (getHeight() - getPaddingBottom()) - paddingTop);
        int size = this.f22858u.size();
        for (int i5 = 0; i5 < size; i5++) {
            C6901g gVar = this.f22858u.get(i5);
            for (int i6 = 0; i6 < gVar.f22969h; i6++) {
                int i7 = gVar.f22976o + i6;
                View c = m47319c(i7);
                if (!(c == null || c.getVisibility() == 8)) {
                    LayoutParams layoutParams = (LayoutParams) c.getLayoutParams();
                    if (m47318c(i7, i6)) {
                        if (z2) {
                            i4 = c.getBottom() + layoutParams.bottomMargin;
                        } else {
                            i4 = (c.getTop() - layoutParams.topMargin) - this.f22853p;
                        }
                        m47321b(canvas, gVar.f22962a, i4, gVar.f22968g);
                    }
                    if (i6 == gVar.f22969h - 1 && (this.f22851n & 4) > 0) {
                        if (z2) {
                            i3 = (c.getTop() - layoutParams.topMargin) - this.f22853p;
                        } else {
                            i3 = c.getBottom() + layoutParams.bottomMargin;
                        }
                        m47321b(canvas, gVar.f22962a, i3, gVar.f22968g);
                    }
                }
            }
            if (m47317d(i5)) {
                if (z) {
                    i2 = gVar.f22964c;
                } else {
                    i2 = gVar.f22962a - this.f22854q;
                }
                m47328a(canvas, i2, paddingTop, max);
            }
            if (m47314f(i5) && (this.f22852o & 4) > 0) {
                if (z) {
                    i = gVar.f22962a - this.f22854q;
                } else {
                    i = gVar.f22964c;
                }
                m47328a(canvas, i, paddingTop, max);
            }
        }
    }

    /* renamed from: a */
    private void m47328a(Canvas canvas, int i, int i2, int i3) {
        Drawable drawable = this.f22850m;
        if (drawable != null) {
            drawable.setBounds(i, i2, this.f22854q + i, i3 + i2);
            this.f22850m.draw(canvas);
        }
    }

    /* renamed from: b */
    private void m47321b(Canvas canvas, int i, int i2, int i3) {
        Drawable drawable = this.f22849l;
        if (drawable != null) {
            drawable.setBounds(i, i2, i3 + i, this.f22853p + i2);
            this.f22849l.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    /* renamed from: a */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LayoutParams) {
            return new LayoutParams((LayoutParams) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new LayoutParams(layoutParams);
    }

    @Override // com.google.android.flexbox.AbstractC6899e
    public int getFlexDirection() {
        return this.f22843f;
    }

    @Override // com.google.android.flexbox.AbstractC6899e
    public void setFlexDirection(int i) {
        if (this.f22843f != i) {
            this.f22843f = i;
            requestLayout();
        }
    }

    @Override // com.google.android.flexbox.AbstractC6899e
    public int getFlexWrap() {
        return this.f22844g;
    }

    @Override // com.google.android.flexbox.AbstractC6899e
    public void setFlexWrap(int i) {
        if (this.f22844g != i) {
            this.f22844g = i;
            requestLayout();
        }
    }

    @Override // com.google.android.flexbox.AbstractC6899e
    public int getJustifyContent() {
        return this.f22845h;
    }

    @Override // com.google.android.flexbox.AbstractC6899e
    public void setJustifyContent(int i) {
        if (this.f22845h != i) {
            this.f22845h = i;
            requestLayout();
        }
    }

    @Override // com.google.android.flexbox.AbstractC6899e
    public int getAlignItems() {
        return this.f22846i;
    }

    @Override // com.google.android.flexbox.AbstractC6899e
    public void setAlignItems(int i) {
        if (this.f22846i != i) {
            this.f22846i = i;
            requestLayout();
        }
    }

    @Override // com.google.android.flexbox.AbstractC6899e
    public int getAlignContent() {
        return this.f22847j;
    }

    @Override // com.google.android.flexbox.AbstractC6899e
    public void setAlignContent(int i) {
        if (this.f22847j != i) {
            this.f22847j = i;
            requestLayout();
        }
    }

    @Override // com.google.android.flexbox.AbstractC6899e
    public int getMaxLine() {
        return this.f22848k;
    }

    @Override // com.google.android.flexbox.AbstractC6899e
    public void setMaxLine(int i) {
        if (this.f22848k != i) {
            this.f22848k = i;
            requestLayout();
        }
    }

    @Override // com.google.android.flexbox.AbstractC6899e
    public List<C6901g> getFlexLines() {
        ArrayList arrayList = new ArrayList(this.f22858u.size());
        for (C6901g gVar : this.f22858u) {
            if (gVar.m47157d() != 0) {
                arrayList.add(gVar);
            }
        }
        return arrayList;
    }

    @Override // com.google.android.flexbox.AbstractC6899e
    /* renamed from: a */
    public int mo47166a(View view, int i, int i2) {
        int i3;
        int i4 = 0;
        if (mo47171a()) {
            if (m47318c(i, i2)) {
                i4 = 0 + this.f22854q;
            }
            if ((this.f22852o & 4) <= 0) {
                return i4;
            }
            i3 = this.f22854q;
        } else {
            if (m47318c(i, i2)) {
                i4 = 0 + this.f22853p;
            }
            if ((this.f22851n & 4) <= 0) {
                return i4;
            }
            i3 = this.f22853p;
        }
        return i4 + i3;
    }

    @Override // com.google.android.flexbox.AbstractC6899e
    /* renamed from: a */
    public void mo47164a(C6901g gVar) {
        if (mo47171a()) {
            if ((this.f22852o & 4) > 0) {
                gVar.f22966e += this.f22854q;
                gVar.f22967f += this.f22854q;
            }
        } else if ((this.f22851n & 4) > 0) {
            gVar.f22966e += this.f22853p;
            gVar.f22967f += this.f22853p;
        }
    }

    @Override // com.google.android.flexbox.AbstractC6899e
    /* renamed from: a */
    public int mo47169a(int i, int i2, int i3) {
        return getChildMeasureSpec(i, i2, i3);
    }

    @Override // com.google.android.flexbox.AbstractC6899e
    /* renamed from: b */
    public int mo47162b(int i, int i2, int i3) {
        return getChildMeasureSpec(i, i2, i3);
    }

    @Override // com.google.android.flexbox.AbstractC6899e
    /* renamed from: a */
    public void mo47165a(View view, int i, int i2, C6901g gVar) {
        if (!m47318c(i, i2)) {
            return;
        }
        if (mo47171a()) {
            gVar.f22966e += this.f22854q;
            gVar.f22967f += this.f22854q;
            return;
        }
        gVar.f22966e += this.f22853p;
        gVar.f22967f += this.f22853p;
    }

    @Override // com.google.android.flexbox.AbstractC6899e
    public void setFlexLines(List<C6901g> list) {
        this.f22858u = list;
    }

    @Override // com.google.android.flexbox.AbstractC6899e
    public List<C6901g> getFlexLinesInternal() {
        return this.f22858u;
    }

    @AbstractC0209ag
    public Drawable getDividerDrawableHorizontal() {
        return this.f22849l;
    }

    @AbstractC0209ag
    public Drawable getDividerDrawableVertical() {
        return this.f22850m;
    }

    public void setDividerDrawable(Drawable drawable) {
        setDividerDrawableHorizontal(drawable);
        setDividerDrawableVertical(drawable);
    }

    public void setDividerDrawableHorizontal(@AbstractC0209ag Drawable drawable) {
        if (drawable != this.f22849l) {
            this.f22849l = drawable;
            if (drawable != null) {
                this.f22853p = drawable.getIntrinsicHeight();
            } else {
                this.f22853p = 0;
            }
            m47323b();
            requestLayout();
        }
    }

    public void setDividerDrawableVertical(@AbstractC0209ag Drawable drawable) {
        if (drawable != this.f22850m) {
            this.f22850m = drawable;
            if (drawable != null) {
                this.f22854q = drawable.getIntrinsicWidth();
            } else {
                this.f22854q = 0;
            }
            m47323b();
            requestLayout();
        }
    }

    public int getShowDividerVertical() {
        return this.f22852o;
    }

    public int getShowDividerHorizontal() {
        return this.f22851n;
    }

    public void setShowDivider(int i) {
        setShowDividerVertical(i);
        setShowDividerHorizontal(i);
    }

    public void setShowDividerVertical(int i) {
        if (i != this.f22852o) {
            this.f22852o = i;
            requestLayout();
        }
    }

    public void setShowDividerHorizontal(int i) {
        if (i != this.f22851n) {
            this.f22851n = i;
            requestLayout();
        }
    }

    /* renamed from: b */
    private void m47323b() {
        if (this.f22849l == null && this.f22850m == null) {
            setWillNotDraw(true);
        } else {
            setWillNotDraw(false);
        }
    }

    /* renamed from: c */
    private boolean m47318c(int i, int i2) {
        return m47316d(i, i2) ? mo47171a() ? (this.f22852o & 1) != 0 : (this.f22851n & 1) != 0 : mo47171a() ? (this.f22852o & 2) != 0 : (this.f22851n & 2) != 0;
    }

    /* renamed from: d */
    private boolean m47316d(int i, int i2) {
        for (int i3 = 1; i3 <= i2; i3++) {
            View c = m47319c(i - i3);
            if (!(c == null || c.getVisibility() == 8)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: d */
    private boolean m47317d(int i) {
        if (i < 0 || i >= this.f22858u.size()) {
            return false;
        }
        return m47315e(i) ? mo47171a() ? (this.f22851n & 1) != 0 : (this.f22852o & 1) != 0 : mo47171a() ? (this.f22851n & 2) != 0 : (this.f22852o & 2) != 0;
    }

    /* renamed from: e */
    private boolean m47315e(int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (this.f22858u.get(i2).m47157d() > 0) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: f */
    private boolean m47314f(int i) {
        if (i < 0 || i >= this.f22858u.size()) {
            return false;
        }
        for (int i2 = i + 1; i2 < this.f22858u.size(); i2++) {
            if (this.f22858u.get(i2).m47157d() > 0) {
                return false;
            }
        }
        return mo47171a() ? (this.f22851n & 4) != 0 : (this.f22852o & 4) != 0;
    }

    /* loaded from: classes4.dex */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams implements FlexItem {
        public static final Parcelable.Creator<LayoutParams> CREATOR = new Parcelable.Creator<LayoutParams>() { // from class: com.google.android.flexbox.FlexboxLayout.LayoutParams.1
            /* renamed from: a */
            public LayoutParams createFromParcel(Parcel parcel) {
                return new LayoutParams(parcel);
            }

            /* renamed from: a */
            public LayoutParams[] newArray(int i) {
                return new LayoutParams[i];
            }
        };

        /* renamed from: f */
        private int f22860f;

        /* renamed from: g */
        private float f22861g;

        /* renamed from: h */
        private float f22862h;

        /* renamed from: i */
        private int f22863i;

        /* renamed from: j */
        private float f22864j;

        /* renamed from: k */
        private int f22865k;

        /* renamed from: l */
        private int f22866l;

        /* renamed from: m */
        private int f22867m;

        /* renamed from: n */
        private int f22868n;

        /* renamed from: o */
        private boolean f22869o;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f22860f = 1;
            this.f22861g = 0.0f;
            this.f22862h = 1.0f;
            this.f22863i = -1;
            this.f22864j = -1.0f;
            this.f22867m = 16777215;
            this.f22868n = 16777215;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6893R.styleable.FlexboxLayout_Layout);
            this.f22860f = obtainStyledAttributes.getInt(C6893R.styleable.FlexboxLayout_Layout_layout_order, 1);
            this.f22861g = obtainStyledAttributes.getFloat(C6893R.styleable.FlexboxLayout_Layout_layout_flexGrow, 0.0f);
            this.f22862h = obtainStyledAttributes.getFloat(C6893R.styleable.FlexboxLayout_Layout_layout_flexShrink, 1.0f);
            this.f22863i = obtainStyledAttributes.getInt(C6893R.styleable.FlexboxLayout_Layout_layout_alignSelf, -1);
            this.f22864j = obtainStyledAttributes.getFraction(C6893R.styleable.FlexboxLayout_Layout_layout_flexBasisPercent, 1, 1, -1.0f);
            this.f22865k = obtainStyledAttributes.getDimensionPixelSize(C6893R.styleable.FlexboxLayout_Layout_layout_minWidth, 0);
            this.f22866l = obtainStyledAttributes.getDimensionPixelSize(C6893R.styleable.FlexboxLayout_Layout_layout_minHeight, 0);
            this.f22867m = obtainStyledAttributes.getDimensionPixelSize(C6893R.styleable.FlexboxLayout_Layout_layout_maxWidth, 16777215);
            this.f22868n = obtainStyledAttributes.getDimensionPixelSize(C6893R.styleable.FlexboxLayout_Layout_layout_maxHeight, 16777215);
            this.f22869o = obtainStyledAttributes.getBoolean(C6893R.styleable.FlexboxLayout_Layout_layout_wrapBefore, false);
            obtainStyledAttributes.recycle();
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ViewGroup.MarginLayoutParams) layoutParams);
            this.f22860f = 1;
            this.f22861g = 0.0f;
            this.f22862h = 1.0f;
            this.f22863i = -1;
            this.f22864j = -1.0f;
            this.f22867m = 16777215;
            this.f22868n = 16777215;
            this.f22860f = layoutParams.f22860f;
            this.f22861g = layoutParams.f22861g;
            this.f22862h = layoutParams.f22862h;
            this.f22863i = layoutParams.f22863i;
            this.f22864j = layoutParams.f22864j;
            this.f22865k = layoutParams.f22865k;
            this.f22866l = layoutParams.f22866l;
            this.f22867m = layoutParams.f22867m;
            this.f22868n = layoutParams.f22868n;
            this.f22869o = layoutParams.f22869o;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f22860f = 1;
            this.f22861g = 0.0f;
            this.f22862h = 1.0f;
            this.f22863i = -1;
            this.f22864j = -1.0f;
            this.f22867m = 16777215;
            this.f22868n = 16777215;
        }

        public LayoutParams(int i, int i2) {
            super(new ViewGroup.LayoutParams(i, i2));
            this.f22860f = 1;
            this.f22861g = 0.0f;
            this.f22862h = 1.0f;
            this.f22863i = -1;
            this.f22864j = -1.0f;
            this.f22867m = 16777215;
            this.f22868n = 16777215;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f22860f = 1;
            this.f22861g = 0.0f;
            this.f22862h = 1.0f;
            this.f22863i = -1;
            this.f22864j = -1.0f;
            this.f22867m = 16777215;
            this.f22868n = 16777215;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: a */
        public int mo47253a() {
            return this.width;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: a */
        public void mo47251a(int i) {
            this.width = i;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: b */
        public int mo47249b() {
            return this.height;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: b */
        public void mo47247b(int i) {
            this.height = i;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: c */
        public int mo47246c() {
            return this.f22860f;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: c */
        public void mo47244c(int i) {
            this.f22860f = i;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: d */
        public float mo47243d() {
            return this.f22861g;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: a */
        public void mo47252a(float f) {
            this.f22861g = f;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: e */
        public float mo47241e() {
            return this.f22862h;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: b */
        public void mo47248b(float f) {
            this.f22862h = f;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: f */
        public int mo47239f() {
            return this.f22863i;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: d */
        public void mo47242d(int i) {
            this.f22863i = i;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: g */
        public int mo47237g() {
            return this.f22865k;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: e */
        public void mo47240e(int i) {
            this.f22865k = i;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: h */
        public int mo47235h() {
            return this.f22866l;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: f */
        public void mo47238f(int i) {
            this.f22866l = i;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: i */
        public int mo47233i() {
            return this.f22867m;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: g */
        public void mo47236g(int i) {
            this.f22867m = i;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: j */
        public int mo47232j() {
            return this.f22868n;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: h */
        public void mo47234h(int i) {
            this.f22868n = i;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: k */
        public boolean mo47231k() {
            return this.f22869o;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: a */
        public void mo47250a(boolean z) {
            this.f22869o = z;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: l */
        public float mo47230l() {
            return this.f22864j;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: c */
        public void mo47245c(float f) {
            this.f22864j = f;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: m */
        public int mo47229m() {
            return this.leftMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: n */
        public int mo47228n() {
            return this.topMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: o */
        public int mo47227o() {
            return this.rightMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: p */
        public int mo47226p() {
            return this.bottomMargin;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f22860f);
            parcel.writeFloat(this.f22861g);
            parcel.writeFloat(this.f22862h);
            parcel.writeInt(this.f22863i);
            parcel.writeFloat(this.f22864j);
            parcel.writeInt(this.f22865k);
            parcel.writeInt(this.f22866l);
            parcel.writeInt(this.f22867m);
            parcel.writeInt(this.f22868n);
            parcel.writeByte(this.f22869o ? (byte) 1 : (byte) 0);
            parcel.writeInt(this.bottomMargin);
            parcel.writeInt(this.leftMargin);
            parcel.writeInt(this.rightMargin);
            parcel.writeInt(this.topMargin);
            parcel.writeInt(this.height);
            parcel.writeInt(this.width);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        protected LayoutParams(Parcel parcel) {
            super(0, 0);
            boolean z = false;
            this.f22860f = 1;
            this.f22861g = 0.0f;
            this.f22862h = 1.0f;
            this.f22863i = -1;
            this.f22864j = -1.0f;
            this.f22867m = 16777215;
            this.f22868n = 16777215;
            this.f22860f = parcel.readInt();
            this.f22861g = parcel.readFloat();
            this.f22862h = parcel.readFloat();
            this.f22863i = parcel.readInt();
            this.f22864j = parcel.readFloat();
            this.f22865k = parcel.readInt();
            this.f22866l = parcel.readInt();
            this.f22867m = parcel.readInt();
            this.f22868n = parcel.readInt();
            this.f22869o = parcel.readByte() != 0 ? true : z;
            this.bottomMargin = parcel.readInt();
            this.leftMargin = parcel.readInt();
            this.rightMargin = parcel.readInt();
            this.topMargin = parcel.readInt();
            this.height = parcel.readInt();
            this.width = parcel.readInt();
        }
    }
}
