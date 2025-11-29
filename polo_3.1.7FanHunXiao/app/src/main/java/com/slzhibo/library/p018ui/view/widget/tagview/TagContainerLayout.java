package com.slzhibo.library.p018ui.view.widget.tagview;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.support.annotation.DrawableRes;
import android.support.p001v4.widget.ViewDragHelper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.slzhibo.library.R$styleable;
import com.slzhibo.library.p018ui.view.widget.tagview.ColorFactory;
import com.slzhibo.library.p018ui.view.widget.tagview.TagView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import p067e.p304t.p305a.p316h.p328f.p352k.p363c0.C5806a;

/* renamed from: com.slzhibo.library.ui.view.widget.tagview.TagContainerLayout */
/* loaded from: classes2.dex */
public class TagContainerLayout extends ViewGroup {

    /* renamed from: A */
    public List<String> f9482A;

    /* renamed from: B */
    public int f9483B;

    /* renamed from: C */
    public boolean f9484C;

    /* renamed from: D */
    public int f9485D;

    /* renamed from: E */
    public float f9486E;

    /* renamed from: F */
    public TagView.AbstractC3066c f9487F;

    /* renamed from: G */
    public boolean f9488G;

    /* renamed from: H */
    public Paint f9489H;

    /* renamed from: I */
    public RectF f9490I;

    /* renamed from: J */
    public ViewDragHelper f9491J;

    /* renamed from: K */
    public List<View> f9492K;

    /* renamed from: L */
    public int[] f9493L;

    /* renamed from: M */
    public int f9494M;

    /* renamed from: N */
    public int f9495N;

    /* renamed from: O */
    public int f9496O;

    /* renamed from: P */
    public int f9497P;

    /* renamed from: Q */
    public boolean f9498Q;

    /* renamed from: R */
    public float f9499R;

    /* renamed from: S */
    public float f9500S;

    /* renamed from: T */
    public int f9501T;

    /* renamed from: U */
    public float f9502U;

    /* renamed from: V */
    public int f9503V;

    /* renamed from: b */
    public int f9504b;

    /* renamed from: c */
    public List<int[]> f9505c;

    /* renamed from: d */
    public int f9506d;

    /* renamed from: e */
    public float f9507e;

    /* renamed from: f */
    public float f9508f;

    /* renamed from: g */
    public float f9509g;

    /* renamed from: h */
    public int f9510h;

    /* renamed from: i */
    public int f9511i;

    /* renamed from: j */
    public int f9512j;

    /* renamed from: k */
    public int f9513k;

    /* renamed from: l */
    public int f9514l;

    /* renamed from: m */
    public int f9515m;

    /* renamed from: n */
    public float f9516n;

    /* renamed from: o */
    public float f9517o;

    /* renamed from: p */
    public float f9518p;

    /* renamed from: q */
    public int f9519q;

    /* renamed from: r */
    public int f9520r;

    /* renamed from: s */
    public int f9521s;

    /* renamed from: t */
    public int f9522t;

    /* renamed from: u */
    public int f9523u;

    /* renamed from: v */
    public int f9524v;

    /* renamed from: w */
    public int f9525w;

    /* renamed from: x */
    public Typeface f9526x;

    /* renamed from: y */
    public boolean f9527y;

    /* renamed from: z */
    public boolean f9528z;

    /* renamed from: com.slzhibo.library.ui.view.widget.tagview.TagContainerLayout$b */
    /* loaded from: classes2.dex */
    public class C3063b extends ViewDragHelper.Callback {
        public C3063b() {
        }

        @Override // android.support.p001v4.widget.ViewDragHelper.Callback
        public int clampViewPositionHorizontal(View view, int i, int i2) {
            int paddingLeft = TagContainerLayout.this.getPaddingLeft();
            return Math.min(Math.max(i, paddingLeft), (TagContainerLayout.this.getWidth() - view.getWidth()) - TagContainerLayout.this.getPaddingRight());
        }

        @Override // android.support.p001v4.widget.ViewDragHelper.Callback
        public int clampViewPositionVertical(View view, int i, int i2) {
            int paddingTop = TagContainerLayout.this.getPaddingTop();
            return Math.min(Math.max(i, paddingTop), (TagContainerLayout.this.getHeight() - view.getHeight()) - TagContainerLayout.this.getPaddingBottom());
        }

        @Override // android.support.p001v4.widget.ViewDragHelper.Callback
        public int getViewHorizontalDragRange(View view) {
            return TagContainerLayout.this.getMeasuredWidth() - view.getMeasuredWidth();
        }

        @Override // android.support.p001v4.widget.ViewDragHelper.Callback
        public int getViewVerticalDragRange(View view) {
            return TagContainerLayout.this.getMeasuredHeight() - view.getMeasuredHeight();
        }

        @Override // android.support.p001v4.widget.ViewDragHelper.Callback
        public void onViewDragStateChanged(int i) {
            super.onViewDragStateChanged(i);
            TagContainerLayout.this.f9485D = i;
        }

        @Override // android.support.p001v4.widget.ViewDragHelper.Callback
        public void onViewReleased(View view, float f, float f2) {
            super.onViewReleased(view, f, f2);
            TagContainerLayout.this.requestDisallowInterceptTouchEvent(false);
            int[] a = TagContainerLayout.this.m13259a(view);
            TagContainerLayout.this.m13258a(view, TagContainerLayout.this.m13261a(a[0], a[1]), ((Integer) view.getTag()).intValue());
            TagContainerLayout.this.f9491J.settleCapturedViewAt(a[0], a[1]);
            TagContainerLayout.this.invalidate();
        }

        @Override // android.support.p001v4.widget.ViewDragHelper.Callback
        public boolean tryCaptureView(View view, int i) {
            TagContainerLayout.this.requestDisallowInterceptTouchEvent(true);
            return TagContainerLayout.this.f9484C;
        }
    }

    public TagContainerLayout(Context context) {
        this(context, null);
    }

    /* renamed from: c */
    public final void m13246c() {
        if (this.f9482A != null) {
            m13244e();
            if (this.f9482A.size() != 0) {
                for (int i = 0; i < this.f9482A.size(); i++) {
                    m13247b(this.f9482A.get(i), this.f9492K.size());
                }
                postInvalidate();
                return;
            }
            return;
        }
        throw new RuntimeException("NullPointer exception!");
    }

    @Override // android.view.View
    public void computeScroll() {
        super.computeScroll();
        if (this.f9491J.continueSettling(true)) {
            requestLayout();
        }
    }

    /* renamed from: d */
    public final int[] m13245d() {
        int i = this.f9494M;
        if (i == 0) {
            return ColorFactory.m13265a();
        }
        if (i == 2) {
            return ColorFactory.m13264a(ColorFactory.PURE_COLOR.TEAL);
        }
        return i == 1 ? ColorFactory.m13264a(ColorFactory.PURE_COLOR.CYAN) : new int[]{this.f9523u, this.f9522t, this.f9525w, this.f9524v};
    }

    /* renamed from: e */
    public void m13244e() {
        this.f9492K.clear();
        removeAllViews();
        postInvalidate();
    }

    public int getBackgroundColor() {
        return this.f9512j;
    }

    public int getBorderColor() {
        return this.f9511i;
    }

    public float getBorderRadius() {
        return this.f9508f;
    }

    public float getBorderWidth() {
        return this.f9507e;
    }

    public float getCrossAreaPadding() {
        return this.f9500S;
    }

    public float getCrossAreaWidth() {
        return this.f9499R;
    }

    public int getCrossColor() {
        return this.f9501T;
    }

    public float getCrossLineWidth() {
        return this.f9502U;
    }

    public int getDefaultImageDrawableID() {
        return this.f9483B;
    }

    public boolean getDragEnable() {
        return this.f9484C;
    }

    public int getGravity() {
        return this.f9513k;
    }

    public int getHorizontalInterval() {
        return this.f9506d;
    }

    public boolean getIsTagViewClickable() {
        return this.f9527y;
    }

    public boolean getIsTagViewSelectable() {
        return this.f9528z;
    }

    public int getMaxLines() {
        return this.f9514l;
    }

    public int getRippleAlpha() {
        return this.f9497P;
    }

    public int getRippleColor() {
        return this.f9496O;
    }

    public int getRippleDuration() {
        return this.f9495N;
    }

    public List<Integer> getSelectedTagViewPositions() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.f9492K.size(); i++) {
            if (((TagView) this.f9492K.get(i)).getIsViewSelected()) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        return arrayList;
    }

    public List<String> getSelectedTagViewText() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.f9492K.size(); i++) {
            TagView tagView = (TagView) this.f9492K.get(i);
            if (tagView.getIsViewSelected()) {
                arrayList.add(tagView.getText());
            }
        }
        return arrayList;
    }

    public float getSensitivity() {
        return this.f9509g;
    }

    public int getTagBackgroundColor() {
        return this.f9523u;
    }

    public int getTagBackgroundResource() {
        return this.f9503V;
    }

    public float getTagBdDistance() {
        return this.f9486E;
    }

    public int getTagBorderColor() {
        return this.f9522t;
    }

    public float getTagBorderRadius() {
        return this.f9517o;
    }

    public float getTagBorderWidth() {
        return this.f9516n;
    }

    public int getTagHorizontalPadding() {
        return this.f9520r;
    }

    public int getTagMaxLength() {
        return this.f9515m;
    }

    public int getTagTextColor() {
        return this.f9525w;
    }

    public int getTagTextDirection() {
        return this.f9519q;
    }

    public float getTagTextSize() {
        return this.f9518p;
    }

    public Typeface getTagTypeface() {
        return this.f9526x;
    }

    public int getTagVerticalPadding() {
        return this.f9521s;
    }

    public int getTagViewState() {
        return this.f9485D;
    }

    public List<String> getTags() {
        ArrayList arrayList = new ArrayList();
        for (View view : this.f9492K) {
            if (view instanceof TagView) {
                arrayList.add(((TagView) view).getText());
            }
        }
        return arrayList;
    }

    public int getTheme() {
        return this.f9494M;
    }

    public int getVerticalInterval() {
        return this.f9504b;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f9489H.setStyle(Paint.Style.FILL);
        this.f9489H.setColor(this.f9512j);
        RectF rectF = this.f9490I;
        float f = this.f9508f;
        canvas.drawRoundRect(rectF, f, f, this.f9489H);
        this.f9489H.setStyle(Paint.Style.STROKE);
        this.f9489H.setStrokeWidth(this.f9507e);
        this.f9489H.setColor(this.f9511i);
        RectF rectF2 = this.f9490I;
        float f2 = this.f9508f;
        canvas.drawRoundRect(rectF2, f2, f2, this.f9489H);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f9491J.shouldInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        if (childCount > 0) {
            int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
            int measuredWidth2 = getMeasuredWidth() - getPaddingRight();
            int paddingTop = getPaddingTop();
            int paddingLeft = getPaddingLeft();
            this.f9493L = new int[childCount * 2];
            int i5 = paddingTop;
            int i6 = 0;
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = getChildAt(i7);
                if (childAt.getVisibility() != 8) {
                    int measuredWidth3 = childAt.getMeasuredWidth();
                    int i8 = this.f9513k;
                    if (i8 == 5) {
                        if (measuredWidth2 - measuredWidth3 < getPaddingLeft()) {
                            measuredWidth2 = getMeasuredWidth() - getPaddingRight();
                            i5 += this.f9510h + this.f9504b;
                        }
                        int[] iArr = this.f9493L;
                        int i9 = i7 * 2;
                        iArr[i9] = measuredWidth2 - measuredWidth3;
                        iArr[i9 + 1] = i5;
                        measuredWidth2 -= measuredWidth3 + this.f9506d;
                    } else if (i8 == 17) {
                        if ((paddingLeft + measuredWidth3) - getPaddingLeft() > measuredWidth) {
                            int i10 = i7 - 1;
                            int measuredWidth4 = ((getMeasuredWidth() - this.f9493L[i10 * 2]) - getChildAt(i10).getMeasuredWidth()) - getPaddingRight();
                            while (i6 < i7) {
                                int[] iArr2 = this.f9493L;
                                int i11 = i6 * 2;
                                iArr2[i11] = iArr2[i11] + (measuredWidth4 / 2);
                                i6++;
                            }
                            paddingLeft = getPaddingLeft();
                            i5 += this.f9510h + this.f9504b;
                            i6 = i7;
                        }
                        int[] iArr3 = this.f9493L;
                        int i12 = i7 * 2;
                        iArr3[i12] = paddingLeft;
                        iArr3[i12 + 1] = i5;
                        paddingLeft += measuredWidth3 + this.f9506d;
                        if (i7 == childCount - 1) {
                            int measuredWidth5 = ((getMeasuredWidth() - this.f9493L[i12]) - childAt.getMeasuredWidth()) - getPaddingRight();
                            for (int i13 = i6; i13 < childCount; i13++) {
                                int[] iArr4 = this.f9493L;
                                int i14 = i13 * 2;
                                iArr4[i14] = iArr4[i14] + (measuredWidth5 / 2);
                            }
                        }
                    } else {
                        if ((paddingLeft + measuredWidth3) - getPaddingLeft() > measuredWidth) {
                            paddingLeft = getPaddingLeft();
                            i5 += this.f9510h + this.f9504b;
                        }
                        int[] iArr5 = this.f9493L;
                        int i15 = i7 * 2;
                        iArr5[i15] = paddingLeft;
                        iArr5[i15 + 1] = i5;
                        paddingLeft += measuredWidth3 + this.f9506d;
                    }
                }
            }
            for (int i16 = 0; i16 < this.f9493L.length / 2; i16++) {
                View childAt2 = getChildAt(i16);
                int[] iArr6 = this.f9493L;
                int i17 = i16 * 2;
                int i18 = i17 + 1;
                childAt2.layout(iArr6[i17], iArr6[i18], iArr6[i17] + childAt2.getMeasuredWidth(), this.f9493L[i18] + this.f9510h);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        measureChildren(i, i2);
        int childCount = getChildCount();
        int a = childCount == 0 ? 0 : m13262a(childCount);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode = View.MeasureSpec.getMode(i2);
        if (childCount == 0) {
            setMeasuredDimension(0, 0);
        } else if (mode == Integer.MIN_VALUE || mode == 0) {
            int i3 = this.f9504b;
            setMeasuredDimension(size, (((this.f9510h + i3) * a) - i3) + getPaddingTop() + getPaddingBottom());
        } else {
            setMeasuredDimension(size, size2);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f9490I.set(0.0f, 0.0f, i, i2);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.f9491J.processTouchEvent(motionEvent);
        return true;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.f9512j = i;
    }

    public void setBorderColor(int i) {
        this.f9511i = i;
    }

    public void setBorderRadius(float f) {
        this.f9508f = f;
    }

    public void setBorderWidth(float f) {
        this.f9507e = f;
    }

    public void setCrossAreaPadding(float f) {
        this.f9500S = f;
    }

    public void setCrossAreaWidth(float f) {
        this.f9499R = f;
    }

    public void setCrossColor(int i) {
        this.f9501T = i;
    }

    public void setCrossLineWidth(float f) {
        this.f9502U = f;
    }

    public void setDefaultImageDrawableID(int i) {
        this.f9483B = i;
    }

    public void setDragEnable(boolean z) {
        this.f9484C = z;
    }

    public void setEnableCross(boolean z) {
        this.f9498Q = z;
    }

    public void setGravity(int i) {
        this.f9513k = i;
    }

    public void setHorizontalInterval(float f) {
        this.f9506d = (int) C5806a.m2729a(getContext(), f);
        postInvalidate();
    }

    public void setIsTagViewClickable(boolean z) {
        this.f9527y = z;
    }

    public void setIsTagViewSelectable(boolean z) {
        this.f9528z = z;
    }

    public void setMaxLines(int i) {
        this.f9514l = i;
        postInvalidate();
    }

    public void setOnTagClickListener(TagView.AbstractC3066c cVar) {
        this.f9487F = cVar;
        m13249b();
    }

    public void setRippleAlpha(int i) {
        this.f9497P = i;
    }

    public void setRippleColor(int i) {
        this.f9496O = i;
    }

    public void setRippleDuration(int i) {
        this.f9495N = i;
    }

    public void setSensitivity(float f) {
        this.f9509g = f;
    }

    public void setTagBackgroundColor(int i) {
        this.f9523u = i;
    }

    public void setTagBackgroundResource(@DrawableRes int i) {
        this.f9503V = i;
    }

    public void setTagBdDistance(float f) {
        this.f9486E = C5806a.m2729a(getContext(), f);
    }

    public void setTagBorderColor(int i) {
        this.f9522t = i;
    }

    public void setTagBorderRadius(float f) {
        this.f9517o = f;
    }

    public void setTagBorderWidth(float f) {
        this.f9516n = f;
    }

    public void setTagHorizontalPadding(int i) {
        int a = m13263a();
        if (i < a) {
            i = a;
        }
        this.f9520r = i;
    }

    public void setTagMaxLength(int i) {
        if (i < 3) {
            i = 3;
        }
        this.f9515m = i;
    }

    public void setTagSupportLettersRTL(boolean z) {
        this.f9488G = z;
    }

    public void setTagTextColor(int i) {
        this.f9525w = i;
    }

    public void setTagTextDirection(int i) {
        this.f9519q = i;
    }

    public void setTagTextSize(float f) {
        this.f9518p = f;
    }

    public void setTagTypeface(Typeface typeface) {
        this.f9526x = typeface;
    }

    public void setTagVerticalPadding(int i) {
        int a = m13263a();
        if (i < a) {
            i = a;
        }
        this.f9521s = i;
    }

    public void setTags(List<String> list) {
        this.f9482A = list;
        m13246c();
    }

    public void setTheme(int i) {
        this.f9494M = i;
    }

    public void setVerticalInterval(float f) {
        this.f9504b = (int) C5806a.m2729a(getContext(), f);
        postInvalidate();
    }

    public TagContainerLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: b */
    public final void m13247b(String str, int i) {
        TagView tagView;
        if (i < 0 || i > this.f9492K.size()) {
            throw new RuntimeException("Illegal position!");
        }
        if (this.f9483B != -1) {
            tagView = new TagView(getContext(), str, this.f9483B);
        } else {
            tagView = new TagView(getContext(), str);
        }
        m13252a(tagView, i);
        this.f9492K.add(i, tagView);
        if (i < this.f9492K.size()) {
            for (int i2 = i; i2 < this.f9492K.size(); i2++) {
                this.f9492K.get(i2).setTag(Integer.valueOf(i2));
            }
        } else {
            tagView.setTag(Integer.valueOf(i));
        }
        addView(tagView, i);
    }

    public TagContainerLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f9507e = 0.5f;
        this.f9508f = 10.0f;
        this.f9509g = 1.0f;
        this.f9511i = Color.parseColor("#22FF0000");
        this.f9512j = Color.parseColor("#11FF0000");
        this.f9513k = 3;
        this.f9514l = 0;
        this.f9515m = 23;
        this.f9516n = 0.5f;
        this.f9517o = 15.0f;
        this.f9518p = 14.0f;
        this.f9519q = 3;
        this.f9520r = 10;
        this.f9521s = 8;
        this.f9522t = Color.parseColor("#88F44336");
        this.f9523u = Color.parseColor("#33F44336");
        this.f9524v = Color.parseColor("#33FF7669");
        this.f9525w = Color.parseColor("#FF666666");
        this.f9526x = Typeface.DEFAULT;
        this.f9483B = -1;
        this.f9485D = 0;
        this.f9486E = 2.75f;
        this.f9488G = false;
        this.f9494M = 1;
        this.f9495N = 1000;
        this.f9497P = 128;
        this.f9498Q = false;
        this.f9499R = 0.0f;
        this.f9500S = 10.0f;
        this.f9501T = -16777216;
        this.f9502U = 1.0f;
        m13260a(context, attributeSet, i);
    }

    public void setTags(List<String> list, List<int[]> list2) {
        this.f9482A = list;
        this.f9505c = list2;
        m13246c();
    }

    /* renamed from: a */
    public final void m13260a(Context context, AttributeSet attributeSet, int i) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.AndroidTagView, i, 0);
        this.f9504b = (int) obtainStyledAttributes.getDimension(R$styleable.AndroidTagView_vertical_interval, C5806a.m2729a(context, 5.0f));
        this.f9506d = (int) obtainStyledAttributes.getDimension(R$styleable.AndroidTagView_horizontal_interval, C5806a.m2729a(context, 5.0f));
        this.f9507e = obtainStyledAttributes.getDimension(R$styleable.AndroidTagView_container_border_width, C5806a.m2729a(context, this.f9507e));
        this.f9508f = obtainStyledAttributes.getDimension(R$styleable.AndroidTagView_container_border_radius, C5806a.m2729a(context, this.f9508f));
        this.f9486E = obtainStyledAttributes.getDimension(R$styleable.AndroidTagView_tag_bd_distance, C5806a.m2729a(context, this.f9486E));
        this.f9511i = obtainStyledAttributes.getColor(R$styleable.AndroidTagView_container_border_color, this.f9511i);
        this.f9512j = obtainStyledAttributes.getColor(R$styleable.AndroidTagView_container_background_color, this.f9512j);
        this.f9484C = obtainStyledAttributes.getBoolean(R$styleable.AndroidTagView_container_enable_drag, false);
        this.f9509g = obtainStyledAttributes.getFloat(R$styleable.AndroidTagView_container_drag_sensitivity, this.f9509g);
        this.f9513k = obtainStyledAttributes.getInt(R$styleable.AndroidTagView_container_gravity, this.f9513k);
        this.f9514l = obtainStyledAttributes.getInt(R$styleable.AndroidTagView_container_max_lines, this.f9514l);
        this.f9515m = obtainStyledAttributes.getInt(R$styleable.AndroidTagView_tag_max_length, this.f9515m);
        this.f9494M = obtainStyledAttributes.getInt(R$styleable.AndroidTagView_tag_theme, this.f9494M);
        this.f9516n = obtainStyledAttributes.getDimension(R$styleable.AndroidTagView_tag_border_width, C5806a.m2729a(context, this.f9516n));
        this.f9517o = obtainStyledAttributes.getDimension(R$styleable.AndroidTagView_tag_corner_radius, C5806a.m2729a(context, this.f9517o));
        this.f9520r = (int) obtainStyledAttributes.getDimension(R$styleable.AndroidTagView_tag_horizontal_padding, C5806a.m2729a(context, this.f9520r));
        this.f9521s = (int) obtainStyledAttributes.getDimension(R$styleable.AndroidTagView_tag_vertical_padding, C5806a.m2729a(context, this.f9521s));
        this.f9518p = obtainStyledAttributes.getDimension(R$styleable.AndroidTagView_tag_text_size, C5806a.m2728b(context, this.f9518p));
        this.f9522t = obtainStyledAttributes.getColor(R$styleable.AndroidTagView_tag_border_color, this.f9522t);
        this.f9523u = obtainStyledAttributes.getColor(R$styleable.AndroidTagView_tag_background_color, this.f9523u);
        this.f9525w = obtainStyledAttributes.getColor(R$styleable.AndroidTagView_tag_text_color, this.f9525w);
        this.f9519q = obtainStyledAttributes.getInt(R$styleable.AndroidTagView_tag_text_direction, this.f9519q);
        this.f9527y = obtainStyledAttributes.getBoolean(R$styleable.AndroidTagView_tag_clickable, false);
        this.f9528z = obtainStyledAttributes.getBoolean(R$styleable.AndroidTagView_tag_selectable, false);
        this.f9496O = obtainStyledAttributes.getColor(R$styleable.AndroidTagView_tag_ripple_color, Color.parseColor("#EEEEEE"));
        this.f9497P = obtainStyledAttributes.getInteger(R$styleable.AndroidTagView_tag_ripple_alpha, this.f9497P);
        this.f9495N = obtainStyledAttributes.getInteger(R$styleable.AndroidTagView_tag_ripple_duration, this.f9495N);
        this.f9498Q = obtainStyledAttributes.getBoolean(R$styleable.AndroidTagView_tag_enable_cross, this.f9498Q);
        this.f9499R = obtainStyledAttributes.getDimension(R$styleable.AndroidTagView_tag_cross_width, C5806a.m2729a(context, this.f9499R));
        this.f9500S = obtainStyledAttributes.getDimension(R$styleable.AndroidTagView_tag_cross_area_padding, C5806a.m2729a(context, this.f9500S));
        this.f9501T = obtainStyledAttributes.getColor(R$styleable.AndroidTagView_tag_cross_color, this.f9501T);
        this.f9502U = obtainStyledAttributes.getDimension(R$styleable.AndroidTagView_tag_cross_line_width, C5806a.m2729a(context, this.f9502U));
        this.f9488G = obtainStyledAttributes.getBoolean(R$styleable.AndroidTagView_tag_support_letters_rlt, this.f9488G);
        this.f9503V = obtainStyledAttributes.getResourceId(R$styleable.AndroidTagView_tag_background, this.f9503V);
        obtainStyledAttributes.recycle();
        this.f9489H = new Paint(1);
        this.f9490I = new RectF();
        this.f9492K = new ArrayList();
        this.f9491J = ViewDragHelper.create(this, this.f9509g, new C3063b());
        setWillNotDraw(false);
        setTagMaxLength(this.f9515m);
        setTagHorizontalPadding(this.f9520r);
        setTagVerticalPadding(this.f9521s);
        if (isInEditMode()) {
            m13251a("sample tag");
        }
    }

    public void setTags(String... strArr) {
        this.f9482A = Arrays.asList(strArr);
        m13246c();
    }

    /* renamed from: b */
    public final void m13249b() {
        Iterator<View> it = this.f9492K.iterator();
        while (it.hasNext()) {
            ((TagView) it.next()).setOnTagClickListener(this.f9487F);
        }
    }

    /* renamed from: a */
    public final int m13262a(int i) {
        int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        int i2 = 1;
        int i3 = 0;
        for (int i4 = 0; i4 < i; i4++) {
            View childAt = getChildAt(i4);
            int measuredWidth2 = childAt.getMeasuredWidth() + this.f9506d;
            int measuredHeight = childAt.getMeasuredHeight();
            if (i4 != 0) {
                measuredHeight = Math.min(this.f9510h, measuredHeight);
            }
            this.f9510h = measuredHeight;
            i3 += measuredWidth2;
            if (i3 - this.f9506d > measuredWidth) {
                i2++;
                i3 = measuredWidth2;
            }
        }
        int i5 = this.f9514l;
        return i5 <= 0 ? i2 : i5;
    }

    /* renamed from: a */
    public final void m13252a(TagView tagView, int i) {
        int[] iArr;
        List<int[]> list = this.f9505c;
        if (list == null || list.size() <= 0) {
            iArr = m13245d();
        } else if (this.f9505c.size() != this.f9482A.size() || this.f9505c.get(i).length < 4) {
            throw new RuntimeException("Illegal color list!");
        } else {
            iArr = this.f9505c.get(i);
        }
        tagView.setTagBackgroundColor(iArr[0]);
        tagView.setTagBorderColor(iArr[1]);
        tagView.setTagTextColor(iArr[2]);
        tagView.setTagSelectedBackgroundColor(iArr[3]);
        tagView.setTagMaxLength(this.f9515m);
        tagView.setTextDirection(this.f9519q);
        tagView.setTypeface(this.f9526x);
        tagView.setBorderWidth(this.f9516n);
        tagView.setBorderRadius(this.f9517o);
        tagView.setTextSize(this.f9518p);
        tagView.setHorizontalPadding(this.f9520r);
        tagView.setVerticalPadding(this.f9521s);
        tagView.setIsViewClickable(this.f9527y);
        tagView.setIsViewSelectable(this.f9528z);
        tagView.setBdDistance(this.f9486E);
        tagView.setOnTagClickListener(this.f9487F);
        tagView.setRippleAlpha(this.f9497P);
        tagView.setRippleColor(this.f9496O);
        tagView.setRippleDuration(this.f9495N);
        tagView.setEnableCross(this.f9498Q);
        tagView.setCrossAreaWidth(this.f9499R);
        tagView.setCrossAreaPadding(this.f9500S);
        tagView.setCrossColor(this.f9501T);
        tagView.setCrossLineWidth(this.f9502U);
        tagView.setTagSupportLettersRTL(this.f9488G);
        tagView.setBackgroundResource(this.f9503V);
    }

    /* renamed from: a */
    public final int[] m13259a(View view) {
        int left = view.getLeft();
        int top = view.getTop();
        int i = this.f9493L[((Integer) view.getTag()).intValue() * 2];
        int i2 = this.f9493L[(((Integer) view.getTag()).intValue() * 2) + 1];
        int abs = Math.abs(top - i2);
        int i3 = i2;
        int i4 = 0;
        while (true) {
            int[] iArr = this.f9493L;
            if (i4 >= iArr.length / 2) {
                break;
            }
            int i5 = (i4 * 2) + 1;
            if (Math.abs(top - iArr[i5]) < abs) {
                int[] iArr2 = this.f9493L;
                i3 = iArr2[i5];
                abs = Math.abs(top - iArr2[i5]);
            }
            i4++;
        }
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        while (true) {
            int[] iArr3 = this.f9493L;
            if (i6 >= iArr3.length / 2) {
                return new int[]{i, i3};
            }
            int i9 = i6 * 2;
            if (iArr3[i9 + 1] == i3) {
                if (i7 == 0) {
                    i = iArr3[i9];
                    i8 = Math.abs(left - i);
                } else if (Math.abs(left - iArr3[i9]) < i8) {
                    i = this.f9493L[i9];
                    i8 = Math.abs(left - i);
                }
                i7++;
            }
            i6++;
        }
    }

    /* renamed from: a */
    public final int m13261a(int i, int i2) {
        int i3 = 0;
        int i4 = 0;
        while (true) {
            int[] iArr = this.f9493L;
            if (i3 >= iArr.length / 2) {
                return i4;
            }
            int i5 = i3 * 2;
            if (i == iArr[i5] && i2 == iArr[i5 + 1]) {
                i4 = i3;
            }
            i3++;
        }
    }

    /* renamed from: a */
    public final void m13258a(View view, int i, int i2) {
        this.f9492K.remove(i2);
        this.f9492K.add(i, view);
        for (View view2 : this.f9492K) {
            view2.setTag(Integer.valueOf(this.f9492K.indexOf(view2)));
        }
        removeViewAt(i2);
        addView(view, i);
    }

    /* renamed from: a */
    public final int m13263a() {
        return (int) Math.ceil(this.f9516n);
    }

    /* renamed from: a */
    public void m13251a(String str) {
        m13250a(str, this.f9492K.size());
    }

    /* renamed from: a */
    public void m13250a(String str, int i) {
        m13247b(str, i);
        postInvalidate();
    }
}
