package androidx.slidingpanelayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.AbstractC0059Px;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.p034a.AccessibilityNodeInfoCompat;
import androidx.customview.p037a.ViewDragHelper;
import androidx.customview.view.AbsSavedState;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes.dex */
public class SlidingPaneLayout extends ViewGroup {

    /* renamed from: h */
    private static final String f8342h = "SlidingPaneLayout";

    /* renamed from: i */
    private static final int f8343i = 32;

    /* renamed from: j */
    private static final int f8344j = -858993460;

    /* renamed from: l */
    private static final int f8345l = 400;

    /* renamed from: A */
    private boolean f8346A;

    /* renamed from: a */
    View f8347a;

    /* renamed from: b */
    float f8348b;

    /* renamed from: c */
    int f8349c;

    /* renamed from: d */
    boolean f8350d;

    /* renamed from: e */
    final ViewDragHelper f8351e;

    /* renamed from: f */
    boolean f8352f;

    /* renamed from: g */
    final ArrayList<RunnableC1100b> f8353g;

    /* renamed from: k */
    private int f8354k;

    /* renamed from: m */
    private int f8355m;

    /* renamed from: n */
    private Drawable f8356n;

    /* renamed from: o */
    private Drawable f8357o;

    /* renamed from: p */
    private final int f8358p;

    /* renamed from: q */
    private boolean f8359q;

    /* renamed from: r */
    private float f8360r;

    /* renamed from: s */
    private int f8361s;

    /* renamed from: t */
    private float f8362t;

    /* renamed from: u */
    private float f8363u;

    /* renamed from: v */
    private AbstractC1102d f8364v;

    /* renamed from: w */
    private boolean f8365w;

    /* renamed from: x */
    private final Rect f8366x;

    /* renamed from: y */
    private Method f8367y;

    /* renamed from: z */
    private Field f8368z;

    /* renamed from: androidx.slidingpanelayout.widget.SlidingPaneLayout$d */
    /* loaded from: classes.dex */
    public interface AbstractC1102d {
        /* renamed from: a */
        void mo35812a(@NonNull View view);

        /* renamed from: a */
        void mo35811a(@NonNull View view, float f);

        /* renamed from: b */
        void mo35810b(@NonNull View view);
    }

    /* renamed from: androidx.slidingpanelayout.widget.SlidingPaneLayout$e */
    /* loaded from: classes.dex */
    public static class C1103e implements AbstractC1102d {
        @Override // androidx.slidingpanelayout.widget.SlidingPaneLayout.AbstractC1102d
        /* renamed from: a */
        public void mo35812a(View view) {
        }

        @Override // androidx.slidingpanelayout.widget.SlidingPaneLayout.AbstractC1102d
        /* renamed from: a */
        public void mo35811a(View view, float f) {
        }

        @Override // androidx.slidingpanelayout.widget.SlidingPaneLayout.AbstractC1102d
        /* renamed from: b */
        public void mo35810b(View view) {
        }
    }

    public SlidingPaneLayout(@NonNull Context context) {
        this(context, null);
    }

    public SlidingPaneLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SlidingPaneLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f8354k = f8344j;
        this.f8365w = true;
        this.f8366x = new Rect();
        this.f8353g = new ArrayList<>();
        float f = context.getResources().getDisplayMetrics().density;
        this.f8358p = (int) ((32.0f * f) + 0.5f);
        setWillNotDraw(false);
        ViewCompat.m39058a(this, new C1099a());
        ViewCompat.m38990e((View) this, 1);
        this.f8351e = ViewDragHelper.m38070a(this, 0.5f, new C1101c());
        this.f8351e.m38085a(f * 400.0f);
    }

    public void setParallaxDistance(@AbstractC0059Px int i) {
        this.f8361s = i;
        requestLayout();
    }

    @AbstractC0059Px
    public int getParallaxDistance() {
        return this.f8361s;
    }

    public void setSliderFadeColor(@ColorInt int i) {
        this.f8354k = i;
    }

    @ColorInt
    public int getSliderFadeColor() {
        return this.f8354k;
    }

    public void setCoveredFadeColor(@ColorInt int i) {
        this.f8355m = i;
    }

    @ColorInt
    public int getCoveredFadeColor() {
        return this.f8355m;
    }

    public void setPanelSlideListener(@Nullable AbstractC1102d dVar) {
        this.f8364v = dVar;
    }

    /* renamed from: a */
    void m35837a(View view) {
        AbstractC1102d dVar = this.f8364v;
        if (dVar != null) {
            dVar.mo35811a(view, this.f8348b);
        }
    }

    /* renamed from: b */
    void m35832b(View view) {
        AbstractC1102d dVar = this.f8364v;
        if (dVar != null) {
            dVar.mo35812a(view);
        }
        sendAccessibilityEvent(32);
    }

    /* renamed from: c */
    void m35829c(View view) {
        AbstractC1102d dVar = this.f8364v;
        if (dVar != null) {
            dVar.mo35810b(view);
        }
        sendAccessibilityEvent(32);
    }

    /* renamed from: d */
    void m35827d(View view) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        View view2 = view;
        boolean i6 = m35819i();
        int width = i6 ? getWidth() - getPaddingRight() : getPaddingLeft();
        int paddingLeft = i6 ? getPaddingLeft() : getWidth() - getPaddingRight();
        int paddingTop = getPaddingTop();
        int height = getHeight() - getPaddingBottom();
        if (view2 == null || !m35821g(view)) {
            i4 = 0;
            i3 = 0;
            i2 = 0;
            i = 0;
        } else {
            i4 = view.getLeft();
            i3 = view.getRight();
            i2 = view.getTop();
            i = view.getBottom();
        }
        int childCount = getChildCount();
        int i7 = 0;
        while (i7 < childCount) {
            View childAt = getChildAt(i7);
            if (childAt != view2) {
                if (childAt.getVisibility() == 8) {
                    i6 = i6;
                } else {
                    int max = Math.max(i6 ? paddingLeft : width, childAt.getLeft());
                    int max2 = Math.max(paddingTop, childAt.getTop());
                    if (i6) {
                        i6 = i6;
                        i5 = width;
                    } else {
                        i6 = i6;
                        i5 = paddingLeft;
                    }
                    childAt.setVisibility((max < i4 || max2 < i2 || Math.min(i5, childAt.getRight()) > i3 || Math.min(height, childAt.getBottom()) > i) ? 0 : 4);
                }
                i7++;
                view2 = view;
            } else {
                return;
            }
        }
    }

    /* renamed from: a */
    void m35841a() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 4) {
                childAt.setVisibility(0);
            }
        }
    }

    /* renamed from: g */
    private static boolean m35821g(View view) {
        Drawable background;
        if (view.isOpaque()) {
            return true;
        }
        return Build.VERSION.SDK_INT < 18 && (background = view.getBackground()) != null && background.getOpacity() == -1;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f8365w = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f8365w = true;
        int size = this.f8353g.size();
        for (int i = 0; i < size; i++) {
            this.f8353g.get(i).run();
        }
        this.f8353g.clear();
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode != 1073741824) {
            if (!isInEditMode()) {
                throw new IllegalStateException("Width must have an exact value or MATCH_PARENT");
            } else if (mode != Integer.MIN_VALUE && mode == 0) {
                size = IjkMediaCodecInfo.f37905e;
            }
        } else if (mode2 == 0) {
            if (!isInEditMode()) {
                throw new IllegalStateException("Height must not be UNSPECIFIED");
            } else if (mode2 == 0) {
                mode2 = Integer.MIN_VALUE;
                size2 = IjkMediaCodecInfo.f37905e;
            }
        }
        boolean z = false;
        if (mode2 == Integer.MIN_VALUE) {
            i3 = (size2 - getPaddingTop()) - getPaddingBottom();
            i4 = 0;
        } else if (mode2 != 1073741824) {
            i4 = 0;
            i3 = 0;
        } else {
            i4 = (size2 - getPaddingTop()) - getPaddingBottom();
            i3 = i4;
        }
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int childCount = getChildCount();
        if (childCount > 2) {
            Log.e(f8342h, "onMeasure: More than two child views are not supported.");
        }
        this.f8347a = null;
        int i11 = paddingLeft;
        int i12 = 0;
        boolean z2 = false;
        float f = 0.0f;
        while (true) {
            i5 = 8;
            if (i12 >= childCount) {
                break;
            }
            View childAt = getChildAt(i12);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            if (childAt.getVisibility() == 8) {
                layoutParams.f8372c = z;
            } else {
                if (layoutParams.f8370a > 0.0f) {
                    f += layoutParams.f8370a;
                    if (layoutParams.width == 0) {
                    }
                }
                int i13 = layoutParams.leftMargin + layoutParams.rightMargin;
                if (layoutParams.width == -2) {
                    i9 = View.MeasureSpec.makeMeasureSpec(paddingLeft - i13, Integer.MIN_VALUE);
                } else if (layoutParams.width == -1) {
                    i9 = View.MeasureSpec.makeMeasureSpec(paddingLeft - i13, 1073741824);
                } else {
                    i9 = View.MeasureSpec.makeMeasureSpec(layoutParams.width, 1073741824);
                }
                if (layoutParams.height == -2) {
                    i10 = View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE);
                } else if (layoutParams.height == -1) {
                    i10 = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
                } else {
                    i10 = View.MeasureSpec.makeMeasureSpec(layoutParams.height, 1073741824);
                }
                childAt.measure(i9, i10);
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                if (mode2 == Integer.MIN_VALUE && measuredHeight > i4) {
                    i4 = Math.min(measuredHeight, i3);
                }
                i11 -= measuredWidth;
                boolean z3 = i11 < 0;
                layoutParams.f8371b = z3;
                z2 = z3 | z2;
                if (layoutParams.f8371b) {
                    this.f8347a = childAt;
                }
            }
            i12++;
            z = false;
        }
        if (z2 || f > 0.0f) {
            int i14 = paddingLeft - this.f8358p;
            int i15 = 0;
            while (i15 < childCount) {
                View childAt2 = getChildAt(i15);
                if (childAt2.getVisibility() == i5) {
                    i14 = i14;
                } else {
                    LayoutParams layoutParams2 = (LayoutParams) childAt2.getLayoutParams();
                    if (childAt2.getVisibility() == i5) {
                        i14 = i14;
                    } else {
                        boolean z4 = layoutParams2.width == 0 && layoutParams2.f8370a > 0.0f;
                        int measuredWidth2 = z4 ? 0 : childAt2.getMeasuredWidth();
                        if (!z2 || childAt2 == this.f8347a) {
                            if (layoutParams2.f8370a > 0.0f) {
                                if (layoutParams2.width != 0) {
                                    i6 = View.MeasureSpec.makeMeasureSpec(childAt2.getMeasuredHeight(), 1073741824);
                                } else if (layoutParams2.height == -2) {
                                    i6 = View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE);
                                } else if (layoutParams2.height == -1) {
                                    i6 = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
                                } else {
                                    i6 = View.MeasureSpec.makeMeasureSpec(layoutParams2.height, 1073741824);
                                }
                                if (z2) {
                                    int i16 = paddingLeft - (layoutParams2.leftMargin + layoutParams2.rightMargin);
                                    i14 = i14;
                                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                                    if (measuredWidth2 != i16) {
                                        childAt2.measure(makeMeasureSpec, i6);
                                    }
                                } else {
                                    i14 = i14;
                                    childAt2.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth2 + ((int) ((layoutParams2.f8370a * Math.max(0, i11)) / f)), 1073741824), i6);
                                }
                            } else {
                                i14 = i14;
                            }
                        } else if (layoutParams2.width >= 0 || (measuredWidth2 <= i14 && layoutParams2.f8370a <= 0.0f)) {
                            i14 = i14;
                        } else {
                            if (!z4) {
                                i7 = 1073741824;
                                i8 = View.MeasureSpec.makeMeasureSpec(childAt2.getMeasuredHeight(), 1073741824);
                            } else if (layoutParams2.height == -2) {
                                i8 = View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE);
                                i7 = 1073741824;
                            } else if (layoutParams2.height == -1) {
                                i7 = 1073741824;
                                i8 = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
                            } else {
                                i7 = 1073741824;
                                i8 = View.MeasureSpec.makeMeasureSpec(layoutParams2.height, 1073741824);
                            }
                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(i14, i7), i8);
                            i14 = i14;
                        }
                    }
                }
                i15++;
                i5 = 8;
            }
        }
        setMeasuredDimension(size, i4 + getPaddingTop() + getPaddingBottom());
        this.f8359q = z2;
        if (this.f8351e.m38067b() != 0 && !z2) {
            this.f8351e.m38041h();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean i10 = m35819i();
        if (i10) {
            this.f8351e.m38080a(2);
        } else {
            this.f8351e.m38080a(1);
        }
        int i11 = i3 - i;
        int paddingRight = i10 ? getPaddingRight() : getPaddingLeft();
        int paddingLeft = i10 ? getPaddingLeft() : getPaddingRight();
        int paddingTop = getPaddingTop();
        int childCount = getChildCount();
        if (this.f8365w) {
            this.f8348b = (!this.f8359q || !this.f8352f) ? 0.0f : 1.0f;
        }
        int i12 = paddingRight;
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                if (layoutParams.f8371b) {
                    int i14 = i11 - paddingLeft;
                    int min = (Math.min(paddingRight, i14 - this.f8358p) - i12) - (layoutParams.leftMargin + layoutParams.rightMargin);
                    this.f8349c = min;
                    int i15 = i10 ? layoutParams.rightMargin : layoutParams.leftMargin;
                    layoutParams.f8372c = ((i12 + i15) + min) + (measuredWidth / 2) > i14;
                    int i16 = (int) (min * this.f8348b);
                    i6 = i15 + i16 + i12;
                    this.f8348b = i16 / this.f8349c;
                    i5 = 0;
                } else if (!this.f8359q || (i9 = this.f8361s) == 0) {
                    i6 = paddingRight;
                    i5 = 0;
                } else {
                    i5 = (int) ((1.0f - this.f8348b) * i9);
                    i6 = paddingRight;
                }
                if (i10) {
                    i7 = (i11 - i6) + i5;
                    i8 = i7 - measuredWidth;
                } else {
                    i8 = i6 - i5;
                    i7 = i8 + measuredWidth;
                }
                childAt.layout(i8, paddingTop, i7, childAt.getMeasuredHeight() + paddingTop);
                paddingRight += childAt.getWidth();
                i12 = i6;
            }
        }
        if (this.f8365w) {
            if (this.f8359q) {
                if (this.f8361s != 0) {
                    m35840a(this.f8348b);
                }
                if (((LayoutParams) this.f8347a.getLayoutParams()).f8372c) {
                    m35836a(this.f8347a, this.f8348b, this.f8354k);
                }
            } else {
                for (int i17 = 0; i17 < childCount; i17++) {
                    m35836a(getChildAt(i17), 0.0f, this.f8354k);
                }
            }
            m35827d(this.f8347a);
            z2 = false;
        } else {
            z2 = false;
        }
        this.f8365w = z2;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            this.f8365w = true;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        super.requestChildFocus(view, view2);
        if (!isInTouchMode() && !this.f8359q) {
            this.f8352f = view == this.f8347a;
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        View childAt;
        int actionMasked = motionEvent.getActionMasked();
        if (!this.f8359q && actionMasked == 0 && getChildCount() > 1 && (childAt = getChildAt(1)) != null) {
            this.f8352f = !this.f8351e.m38058b(childAt, (int) motionEvent.getX(), (int) motionEvent.getY());
        }
        if (!this.f8359q || (this.f8350d && actionMasked != 0)) {
            this.f8351e.m38043g();
            return super.onInterceptTouchEvent(motionEvent);
        } else if (actionMasked == 3 || actionMasked == 1) {
            this.f8351e.m38043g();
            return false;
        } else {
            if (actionMasked == 0) {
                this.f8350d = false;
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                this.f8362t = x;
                this.f8363u = y;
                if (this.f8351e.m38058b(this.f8347a, (int) x, (int) y) && m35823f(this.f8347a)) {
                    z = true;
                    return this.f8351e.m38076a(motionEvent) || z;
                }
            } else if (actionMasked == 2) {
                float x2 = motionEvent.getX();
                float y2 = motionEvent.getY();
                float abs = Math.abs(x2 - this.f8362t);
                float abs2 = Math.abs(y2 - this.f8363u);
                if (abs > this.f8351e.m38046f() && abs2 > abs) {
                    this.f8351e.m38043g();
                    this.f8350d = true;
                    return false;
                }
            }
            z = false;
            if (this.f8351e.m38076a(motionEvent)) {
                return true;
            }
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f8359q) {
            return super.onTouchEvent(motionEvent);
        }
        this.f8351e.m38060b(motionEvent);
        switch (motionEvent.getActionMasked()) {
            case 0:
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                this.f8362t = x;
                this.f8363u = y;
                break;
            case 1:
                if (m35823f(this.f8347a)) {
                    float x2 = motionEvent.getX();
                    float y2 = motionEvent.getY();
                    float f = x2 - this.f8362t;
                    float f2 = y2 - this.f8363u;
                    int f3 = this.f8351e.m38046f();
                    if ((f * f) + (f2 * f2) < f3 * f3 && this.f8351e.m38058b(this.f8347a, (int) x2, (int) y2)) {
                        m35835a(this.f8347a, 0);
                        break;
                    }
                }
                break;
        }
        return true;
    }

    /* renamed from: a */
    private boolean m35835a(View view, int i) {
        if (!this.f8365w && !m35839a(0.0f, i)) {
            return false;
        }
        this.f8352f = false;
        return true;
    }

    /* renamed from: b */
    private boolean m35831b(View view, int i) {
        if (!this.f8365w && !m35839a(1.0f, i)) {
            return false;
        }
        this.f8352f = true;
        return true;
    }

    @Deprecated
    /* renamed from: b */
    public void m35833b() {
        m35830c();
    }

    /* renamed from: c */
    public boolean m35830c() {
        return m35831b(this.f8347a, 0);
    }

    @Deprecated
    /* renamed from: d */
    public void m35828d() {
        m35826e();
    }

    /* renamed from: e */
    public boolean m35826e() {
        return m35835a(this.f8347a, 0);
    }

    /* renamed from: f */
    public boolean m35824f() {
        return !this.f8359q || this.f8348b == 1.0f;
    }

    @Deprecated
    /* renamed from: g */
    public boolean m35822g() {
        return this.f8359q;
    }

    /* renamed from: h */
    public boolean m35820h() {
        return this.f8359q;
    }

    /* renamed from: a */
    void m35838a(int i) {
        if (this.f8347a == null) {
            this.f8348b = 0.0f;
            return;
        }
        boolean i2 = m35819i();
        LayoutParams layoutParams = (LayoutParams) this.f8347a.getLayoutParams();
        int width = this.f8347a.getWidth();
        if (i2) {
            i = (getWidth() - i) - width;
        }
        this.f8348b = (i - ((i2 ? getPaddingRight() : getPaddingLeft()) + (i2 ? layoutParams.rightMargin : layoutParams.leftMargin))) / this.f8349c;
        if (this.f8361s != 0) {
            m35840a(this.f8348b);
        }
        if (layoutParams.f8372c) {
            m35836a(this.f8347a, this.f8348b, this.f8354k);
        }
        m35837a(this.f8347a);
    }

    /* renamed from: a */
    private void m35836a(View view, float f, int i) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (f > 0.0f && i != 0) {
            int i2 = (((int) ((((-16777216) & i) >>> 24) * f)) << 24) | (i & ViewCompat.f5178r);
            if (layoutParams.f8373d == null) {
                layoutParams.f8373d = new Paint();
            }
            layoutParams.f8373d.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_OVER));
            if (view.getLayerType() != 2) {
                view.setLayerType(2, layoutParams.f8373d);
            }
            m35825e(view);
        } else if (view.getLayerType() != 0) {
            if (layoutParams.f8373d != null) {
                layoutParams.f8373d.setColorFilter(null);
            }
            RunnableC1100b bVar = new RunnableC1100b(view);
            this.f8353g.add(bVar);
            ViewCompat.m39051a(this, bVar);
        }
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int save = canvas.save();
        if (this.f8359q && !layoutParams.f8371b && this.f8347a != null) {
            canvas.getClipBounds(this.f8366x);
            if (m35819i()) {
                Rect rect = this.f8366x;
                rect.left = Math.max(rect.left, this.f8347a.getRight());
            } else {
                Rect rect2 = this.f8366x;
                rect2.right = Math.min(rect2.right, this.f8347a.getLeft());
            }
            canvas.clipRect(this.f8366x);
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(save);
        return drawChild;
    }

    /* renamed from: e */
    void m35825e(View view) {
        Field field;
        if (Build.VERSION.SDK_INT >= 17) {
            ViewCompat.m39070a(view, ((LayoutParams) view.getLayoutParams()).f8373d);
            return;
        }
        if (Build.VERSION.SDK_INT >= 16) {
            if (!this.f8346A) {
                try {
                    this.f8367y = View.class.getDeclaredMethod("getDisplayList", null);
                } catch (NoSuchMethodException e) {
                    Log.e(f8342h, "Couldn't fetch getDisplayList method; dimming won't work right.", e);
                }
                try {
                    this.f8368z = View.class.getDeclaredField("mRecreateDisplayList");
                    this.f8368z.setAccessible(true);
                } catch (NoSuchFieldException e2) {
                    Log.e(f8342h, "Couldn't fetch mRecreateDisplayList field; dimming will be slow.", e2);
                }
                this.f8346A = true;
            }
            if (this.f8367y == null || (field = this.f8368z) == null) {
                view.invalidate();
                return;
            }
            try {
                field.setBoolean(view, true);
                this.f8367y.invoke(view, null);
            } catch (Exception e3) {
                Log.e(f8342h, "Error refreshing display list state", e3);
            }
        }
        ViewCompat.m39081a(this, view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
    }

    /* renamed from: a */
    boolean m35839a(float f, int i) {
        int i2;
        if (!this.f8359q) {
            return false;
        }
        boolean i3 = m35819i();
        LayoutParams layoutParams = (LayoutParams) this.f8347a.getLayoutParams();
        if (i3) {
            i2 = (int) (getWidth() - (((getPaddingRight() + layoutParams.rightMargin) + (f * this.f8349c)) + this.f8347a.getWidth()));
        } else {
            i2 = (int) (getPaddingLeft() + layoutParams.leftMargin + (f * this.f8349c));
        }
        ViewDragHelper cVar = this.f8351e;
        View view = this.f8347a;
        if (!cVar.m38073a(view, i2, view.getTop())) {
            return false;
        }
        m35841a();
        ViewCompat.m38979h(this);
        return true;
    }

    @Override // android.view.View
    public void computeScroll() {
        if (!this.f8351e.m38068a(true)) {
            return;
        }
        if (!this.f8359q) {
            this.f8351e.m38041h();
        } else {
            ViewCompat.m38979h(this);
        }
    }

    @Deprecated
    public void setShadowDrawable(Drawable drawable) {
        setShadowDrawableLeft(drawable);
    }

    public void setShadowDrawableLeft(@Nullable Drawable drawable) {
        this.f8356n = drawable;
    }

    public void setShadowDrawableRight(@Nullable Drawable drawable) {
        this.f8357o = drawable;
    }

    @Deprecated
    public void setShadowResource(@DrawableRes int i) {
        setShadowDrawable(getResources().getDrawable(i));
    }

    public void setShadowResourceLeft(int i) {
        setShadowDrawableLeft(ContextCompat.m39737a(getContext(), i));
    }

    public void setShadowResourceRight(int i) {
        setShadowDrawableRight(ContextCompat.m39737a(getContext(), i));
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        Drawable drawable;
        int i;
        int i2;
        super.draw(canvas);
        if (m35819i()) {
            drawable = this.f8357o;
        } else {
            drawable = this.f8356n;
        }
        View childAt = getChildCount() > 1 ? getChildAt(1) : null;
        if (childAt != null && drawable != null) {
            int top2 = childAt.getTop();
            int bottom = childAt.getBottom();
            int intrinsicWidth = drawable.getIntrinsicWidth();
            if (m35819i()) {
                i2 = childAt.getRight();
                i = intrinsicWidth + i2;
            } else {
                int left = childAt.getLeft();
                i2 = left - intrinsicWidth;
                i = left;
            }
            drawable.setBounds(i2, top2, i, bottom);
            drawable.draw(canvas);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0023  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m35840a(float r10) {
        /*
            r9 = this;
            boolean r0 = r9.m35819i()
            android.view.View r1 = r9.f8347a
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams r1 = (androidx.slidingpanelayout.widget.SlidingPaneLayout.LayoutParams) r1
            boolean r2 = r1.f8372c
            r3 = 0
            if (r2 == 0) goto L_0x001c
            if (r0 == 0) goto L_0x0016
            int r1 = r1.rightMargin
            goto L_0x0018
        L_0x0016:
            int r1 = r1.leftMargin
        L_0x0018:
            if (r1 > 0) goto L_0x001c
            r1 = 1
            goto L_0x001d
        L_0x001c:
            r1 = 0
        L_0x001d:
            int r2 = r9.getChildCount()
        L_0x0021:
            if (r3 >= r2) goto L_0x005b
            android.view.View r4 = r9.getChildAt(r3)
            android.view.View r5 = r9.f8347a
            if (r4 != r5) goto L_0x002c
            goto L_0x0058
        L_0x002c:
            float r5 = r9.f8360r
            r6 = 1065353216(0x3f800000, float:1.0)
            float r5 = r6 - r5
            int r7 = r9.f8361s
            float r8 = (float) r7
            float r5 = r5 * r8
            int r5 = (int) r5
            r9.f8360r = r10
            float r8 = r6 - r10
            float r7 = (float) r7
            float r8 = r8 * r7
            int r7 = (int) r8
            int r5 = r5 - r7
            if (r0 == 0) goto L_0x0044
            int r5 = -r5
        L_0x0044:
            r4.offsetLeftAndRight(r5)
            if (r1 == 0) goto L_0x0058
            if (r0 == 0) goto L_0x004f
            float r5 = r9.f8360r
            float r5 = r5 - r6
            goto L_0x0053
        L_0x004f:
            float r5 = r9.f8360r
            float r5 = r6 - r5
        L_0x0053:
            int r6 = r9.f8355m
            r9.m35836a(r4, r5, r6)
        L_0x0058:
            int r3 = r3 + 1
            goto L_0x0021
        L_0x005b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.slidingpanelayout.widget.SlidingPaneLayout.m35840a(float):void");
    }

    /* renamed from: a */
    protected boolean m35834a(View view, boolean z, int i, int i2, int i3) {
        int i4;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i5 = i2 + scrollX;
                if (i5 >= childAt.getLeft() && i5 < childAt.getRight() && (i4 = i3 + scrollY) >= childAt.getTop() && i4 < childAt.getBottom() && m35834a(childAt, true, i, i5 - childAt.getLeft(), i4 - childAt.getTop())) {
                    return true;
                }
            }
        }
        if (z) {
            if (view.canScrollHorizontally(m35819i() ? i : -i)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    boolean m35823f(View view) {
        if (view == null) {
            return false;
        }
        return this.f8359q && ((LayoutParams) view.getLayoutParams()).f8372c && this.f8348b > 0.0f;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams();
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof LayoutParams) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f8374a = m35820h() ? m35824f() : this.f8352f;
        return savedState;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        if (savedState.f8374a) {
            m35830c();
        } else {
            m35826e();
        }
        this.f8352f = savedState.f8374a;
    }

    /* renamed from: androidx.slidingpanelayout.widget.SlidingPaneLayout$c */
    /* loaded from: classes.dex */
    private class C1101c extends ViewDragHelper.AbstractC0664a {
        C1101c() {
        }

        @Override // androidx.customview.p037a.ViewDragHelper.AbstractC0664a
        /* renamed from: b */
        public boolean mo12814b(View view, int i) {
            if (SlidingPaneLayout.this.f8350d) {
                return false;
            }
            return ((LayoutParams) view.getLayoutParams()).f8371b;
        }

        @Override // androidx.customview.p037a.ViewDragHelper.AbstractC0664a
        /* renamed from: a */
        public void mo17841a(int i) {
            if (SlidingPaneLayout.this.f8351e.m38067b() != 0) {
                return;
            }
            if (SlidingPaneLayout.this.f8348b == 0.0f) {
                SlidingPaneLayout slidingPaneLayout = SlidingPaneLayout.this;
                slidingPaneLayout.m35827d(slidingPaneLayout.f8347a);
                SlidingPaneLayout slidingPaneLayout2 = SlidingPaneLayout.this;
                slidingPaneLayout2.m35829c(slidingPaneLayout2.f8347a);
                SlidingPaneLayout.this.f8352f = false;
                return;
            }
            SlidingPaneLayout slidingPaneLayout3 = SlidingPaneLayout.this;
            slidingPaneLayout3.m35832b(slidingPaneLayout3.f8347a);
            SlidingPaneLayout.this.f8352f = true;
        }

        @Override // androidx.customview.p037a.ViewDragHelper.AbstractC0664a
        /* renamed from: a */
        public void mo17951a(View view, int i) {
            SlidingPaneLayout.this.m35841a();
        }

        @Override // androidx.customview.p037a.ViewDragHelper.AbstractC0664a
        /* renamed from: a */
        public void mo12815a(View view, int i, int i2, int i3, int i4) {
            SlidingPaneLayout.this.m35838a(i);
            SlidingPaneLayout.this.invalidate();
        }

        @Override // androidx.customview.p037a.ViewDragHelper.AbstractC0664a
        /* renamed from: a */
        public void mo12817a(View view, float f, float f2) {
            int i;
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            if (SlidingPaneLayout.this.m35819i()) {
                int paddingRight = SlidingPaneLayout.this.getPaddingRight() + layoutParams.rightMargin;
                if (f < 0.0f || (f == 0.0f && SlidingPaneLayout.this.f8348b > 0.5f)) {
                    paddingRight += SlidingPaneLayout.this.f8349c;
                }
                i = (SlidingPaneLayout.this.getWidth() - paddingRight) - SlidingPaneLayout.this.f8347a.getWidth();
            } else {
                i = layoutParams.leftMargin + SlidingPaneLayout.this.getPaddingLeft();
                int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                if (i2 > 0 || (i2 == 0 && SlidingPaneLayout.this.f8348b > 0.5f)) {
                    i += SlidingPaneLayout.this.f8349c;
                }
            }
            SlidingPaneLayout.this.f8351e.m38079a(i, view.getTop());
            SlidingPaneLayout.this.invalidate();
        }

        @Override // androidx.customview.p037a.ViewDragHelper.AbstractC0664a
        /* renamed from: a */
        public int mo12818a(View view) {
            return SlidingPaneLayout.this.f8349c;
        }

        @Override // androidx.customview.p037a.ViewDragHelper.AbstractC0664a
        /* renamed from: a */
        public int mo12816a(View view, int i, int i2) {
            LayoutParams layoutParams = (LayoutParams) SlidingPaneLayout.this.f8347a.getLayoutParams();
            if (SlidingPaneLayout.this.m35819i()) {
                int width = SlidingPaneLayout.this.getWidth() - ((SlidingPaneLayout.this.getPaddingRight() + layoutParams.rightMargin) + SlidingPaneLayout.this.f8347a.getWidth());
                return Math.max(Math.min(i, width), width - SlidingPaneLayout.this.f8349c);
            }
            int paddingLeft = SlidingPaneLayout.this.getPaddingLeft() + layoutParams.leftMargin;
            return Math.min(Math.max(i, paddingLeft), SlidingPaneLayout.this.f8349c + paddingLeft);
        }

        @Override // androidx.customview.p037a.ViewDragHelper.AbstractC0664a
        /* renamed from: b */
        public int mo12826b(View view, int i, int i2) {
            return view.getTop();
        }

        @Override // androidx.customview.p037a.ViewDragHelper.AbstractC0664a
        /* renamed from: b */
        public void mo35813b(int i, int i2) {
            SlidingPaneLayout.this.f8351e.m38074a(SlidingPaneLayout.this.f8347a, i2);
        }
    }

    /* loaded from: classes.dex */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {

        /* renamed from: e */
        private static final int[] f8369e = {16843137};

        /* renamed from: a */
        public float f8370a;

        /* renamed from: b */
        boolean f8371b;

        /* renamed from: c */
        boolean f8372c;

        /* renamed from: d */
        Paint f8373d;

        public LayoutParams() {
            super(-1, -1);
            this.f8370a = 0.0f;
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.f8370a = 0.0f;
        }

        public LayoutParams(@NonNull ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f8370a = 0.0f;
        }

        public LayoutParams(@NonNull ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f8370a = 0.0f;
        }

        public LayoutParams(@NonNull LayoutParams layoutParams) {
            super((ViewGroup.MarginLayoutParams) layoutParams);
            this.f8370a = 0.0f;
            this.f8370a = layoutParams.f8370a;
        }

        public LayoutParams(@NonNull Context context, @Nullable AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f8370a = 0.0f;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f8369e);
            this.f8370a = obtainStyledAttributes.getFloat(0, 0.0f);
            obtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: androidx.slidingpanelayout.widget.SlidingPaneLayout.SavedState.1
            /* renamed from: a */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, null);
            }

            /* renamed from: a */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            /* renamed from: a */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };

        /* renamed from: a */
        boolean f8374a;

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f8374a = parcel.readInt() != 0;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f8374a ? 1 : 0);
        }
    }

    /* renamed from: androidx.slidingpanelayout.widget.SlidingPaneLayout$a */
    /* loaded from: classes.dex */
    class C1099a extends AccessibilityDelegateCompat {

        /* renamed from: b */
        private final Rect f8376b = new Rect();

        C1099a() {
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat dVar) {
            AccessibilityNodeInfoCompat a = AccessibilityNodeInfoCompat.m38844a(dVar);
            super.onInitializeAccessibilityNodeInfo(view, a);
            m35814a(dVar, a);
            a.m38734z();
            dVar.m38822b((CharSequence) SlidingPaneLayout.class.getName());
            dVar.m38825b(view);
            ViewParent q = ViewCompat.m38951q(view);
            if (q instanceof View) {
                dVar.m38799e((View) q);
            }
            int childCount = SlidingPaneLayout.this.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = SlidingPaneLayout.this.getChildAt(i);
                if (!m35815a(childAt) && childAt.getVisibility() == 0) {
                    ViewCompat.m38990e(childAt, 1);
                    dVar.m38815c(childAt);
                }
            }
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            accessibilityEvent.setClassName(SlidingPaneLayout.class.getName());
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            if (!m35815a(view)) {
                return super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
            }
            return false;
        }

        /* renamed from: a */
        public boolean m35815a(View view) {
            return SlidingPaneLayout.this.m35823f(view);
        }

        /* renamed from: a */
        private void m35814a(AccessibilityNodeInfoCompat dVar, AccessibilityNodeInfoCompat dVar2) {
            Rect rect = this.f8376b;
            dVar2.m38853a(rect);
            dVar.m38826b(rect);
            dVar2.m38816c(rect);
            dVar.m38807d(rect);
            dVar.m38796e(dVar2.m38758m());
            dVar.m38843a(dVar2.m38740v());
            dVar.m38822b(dVar2.m38738w());
            dVar.m38797e(dVar2.m38735y());
            dVar.m38767j(dVar2.m38748r());
            dVar.m38778h(dVar2.m38752p());
            dVar.m38810c(dVar2.m38766k());
            dVar.m38802d(dVar2.m38762l());
            dVar.m38790f(dVar2.m38756n());
            dVar.m38784g(dVar2.m38754o());
            dVar.m38772i(dVar2.m38750q());
            dVar.m38808d(dVar2.m38795f());
            dVar.m38794f(dVar2.m38789g());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.slidingpanelayout.widget.SlidingPaneLayout$b */
    /* loaded from: classes.dex */
    public class RunnableC1100b implements Runnable {

        /* renamed from: a */
        final View f8377a;

        RunnableC1100b(View view) {
            this.f8377a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f8377a.getParent() == SlidingPaneLayout.this) {
                this.f8377a.setLayerType(0, null);
                SlidingPaneLayout.this.m35825e(this.f8377a);
            }
            SlidingPaneLayout.this.f8353g.remove(this);
        }
    }

    /* renamed from: i */
    boolean m35819i() {
        return ViewCompat.m38953p(this) == 1;
    }
}
