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
import androidx.core.view.p031a.AccessibilityNodeInfoCompat;
import androidx.customview.p034a.ViewDragHelper;
import androidx.customview.view.AbsSavedState;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes.dex */
public class SlidingPaneLayout extends ViewGroup {

    /* renamed from: h */
    private static final String f6956h = "SlidingPaneLayout";

    /* renamed from: i */
    private static final int f6957i = 32;

    /* renamed from: j */
    private static final int f6958j = -858993460;

    /* renamed from: l */
    private static final int f6959l = 400;

    /* renamed from: A */
    private boolean f6960A;

    /* renamed from: a */
    View f6961a;

    /* renamed from: b */
    float f6962b;

    /* renamed from: c */
    int f6963c;

    /* renamed from: d */
    boolean f6964d;

    /* renamed from: e */
    final ViewDragHelper f6965e;

    /* renamed from: f */
    boolean f6966f;

    /* renamed from: g */
    final ArrayList<RunnableC0939b> f6967g;

    /* renamed from: k */
    private int f6968k;

    /* renamed from: m */
    private int f6969m;

    /* renamed from: n */
    private Drawable f6970n;

    /* renamed from: o */
    private Drawable f6971o;

    /* renamed from: p */
    private final int f6972p;

    /* renamed from: q */
    private boolean f6973q;

    /* renamed from: r */
    private float f6974r;

    /* renamed from: s */
    private int f6975s;

    /* renamed from: t */
    private float f6976t;

    /* renamed from: u */
    private float f6977u;

    /* renamed from: v */
    private AbstractC0941d f6978v;

    /* renamed from: w */
    private boolean f6979w;

    /* renamed from: x */
    private final Rect f6980x;

    /* renamed from: y */
    private Method f6981y;

    /* renamed from: z */
    private Field f6982z;

    /* renamed from: androidx.slidingpanelayout.widget.SlidingPaneLayout$d */
    /* loaded from: classes.dex */
    public interface AbstractC0941d {
        /* renamed from: a */
        void mo31826a(@NonNull View view);

        /* renamed from: a */
        void mo31825a(@NonNull View view, float f);

        /* renamed from: b */
        void mo31824b(@NonNull View view);
    }

    /* renamed from: androidx.slidingpanelayout.widget.SlidingPaneLayout$e */
    /* loaded from: classes.dex */
    public static class C0942e implements AbstractC0941d {
        @Override // androidx.slidingpanelayout.widget.SlidingPaneLayout.AbstractC0941d
        /* renamed from: a */
        public void mo31826a(View view) {
        }

        @Override // androidx.slidingpanelayout.widget.SlidingPaneLayout.AbstractC0941d
        /* renamed from: a */
        public void mo31825a(View view, float f) {
        }

        @Override // androidx.slidingpanelayout.widget.SlidingPaneLayout.AbstractC0941d
        /* renamed from: b */
        public void mo31824b(View view) {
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
        this.f6968k = f6958j;
        this.f6979w = true;
        this.f6980x = new Rect();
        this.f6967g = new ArrayList<>();
        float f = context.getResources().getDisplayMetrics().density;
        this.f6972p = (int) ((32.0f * f) + 0.5f);
        setWillNotDraw(false);
        ViewCompat.m35291a(this, new C0938a());
        ViewCompat.m35228e((View) this, 1);
        this.f6965e = ViewDragHelper.m34366a(this, 0.5f, new C0940c());
        this.f6965e.m34381a(f * 400.0f);
    }

    public void setParallaxDistance(@AbstractC0059Px int i) {
        this.f6975s = i;
        requestLayout();
    }

    @AbstractC0059Px
    public int getParallaxDistance() {
        return this.f6975s;
    }

    public void setSliderFadeColor(@ColorInt int i) {
        this.f6968k = i;
    }

    @ColorInt
    public int getSliderFadeColor() {
        return this.f6968k;
    }

    public void setCoveredFadeColor(@ColorInt int i) {
        this.f6969m = i;
    }

    @ColorInt
    public int getCoveredFadeColor() {
        return this.f6969m;
    }

    public void setPanelSlideListener(@Nullable AbstractC0941d dVar) {
        this.f6978v = dVar;
    }

    /* renamed from: a */
    void m31851a(View view) {
        AbstractC0941d dVar = this.f6978v;
        if (dVar != null) {
            dVar.mo31825a(view, this.f6962b);
        }
    }

    /* renamed from: b */
    void m31846b(View view) {
        AbstractC0941d dVar = this.f6978v;
        if (dVar != null) {
            dVar.mo31826a(view);
        }
        sendAccessibilityEvent(32);
    }

    /* renamed from: c */
    void m31843c(View view) {
        AbstractC0941d dVar = this.f6978v;
        if (dVar != null) {
            dVar.mo31824b(view);
        }
        sendAccessibilityEvent(32);
    }

    /* renamed from: d */
    void m31841d(View view) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        View view2 = view;
        boolean i6 = m31833i();
        int width = i6 ? getWidth() - getPaddingRight() : getPaddingLeft();
        int paddingLeft = i6 ? getPaddingLeft() : getWidth() - getPaddingRight();
        int paddingTop = getPaddingTop();
        int height = getHeight() - getPaddingBottom();
        if (view2 == null || !m31835g(view)) {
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
    void m31855a() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 4) {
                childAt.setVisibility(0);
            }
        }
    }

    /* renamed from: g */
    private static boolean m31835g(View view) {
        Drawable background;
        if (view.isOpaque()) {
            return true;
        }
        return Build.VERSION.SDK_INT < 18 && (background = view.getBackground()) != null && background.getOpacity() == -1;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f6979w = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f6979w = true;
        int size = this.f6967g.size();
        for (int i = 0; i < size; i++) {
            this.f6967g.get(i).run();
        }
        this.f6967g.clear();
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
                size = IjkMediaCodecInfo.f34387e;
            }
        } else if (mode2 == 0) {
            if (!isInEditMode()) {
                throw new IllegalStateException("Height must not be UNSPECIFIED");
            } else if (mode2 == 0) {
                mode2 = Integer.MIN_VALUE;
                size2 = IjkMediaCodecInfo.f34387e;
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
            Log.e(f6956h, "onMeasure: More than two child views are not supported.");
        }
        this.f6961a = null;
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
                layoutParams.f6986c = z;
            } else {
                if (layoutParams.f6984a > 0.0f) {
                    f += layoutParams.f6984a;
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
                layoutParams.f6985b = z3;
                z2 = z3 | z2;
                if (layoutParams.f6985b) {
                    this.f6961a = childAt;
                }
            }
            i12++;
            z = false;
        }
        if (z2 || f > 0.0f) {
            int i14 = paddingLeft - this.f6972p;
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
                        boolean z4 = layoutParams2.width == 0 && layoutParams2.f6984a > 0.0f;
                        int measuredWidth2 = z4 ? 0 : childAt2.getMeasuredWidth();
                        if (!z2 || childAt2 == this.f6961a) {
                            if (layoutParams2.f6984a > 0.0f) {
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
                                    childAt2.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth2 + ((int) ((layoutParams2.f6984a * Math.max(0, i11)) / f)), 1073741824), i6);
                                }
                            } else {
                                i14 = i14;
                            }
                        } else if (layoutParams2.width >= 0 || (measuredWidth2 <= i14 && layoutParams2.f6984a <= 0.0f)) {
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
        this.f6973q = z2;
        if (this.f6965e.m34363b() != 0 && !z2) {
            this.f6965e.m34337h();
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
        boolean i10 = m31833i();
        if (i10) {
            this.f6965e.m34376a(2);
        } else {
            this.f6965e.m34376a(1);
        }
        int i11 = i3 - i;
        int paddingRight = i10 ? getPaddingRight() : getPaddingLeft();
        int paddingLeft = i10 ? getPaddingLeft() : getPaddingRight();
        int paddingTop = getPaddingTop();
        int childCount = getChildCount();
        if (this.f6979w) {
            this.f6962b = (!this.f6973q || !this.f6966f) ? 0.0f : 1.0f;
        }
        int i12 = paddingRight;
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                if (layoutParams.f6985b) {
                    int i14 = i11 - paddingLeft;
                    int min = (Math.min(paddingRight, i14 - this.f6972p) - i12) - (layoutParams.leftMargin + layoutParams.rightMargin);
                    this.f6963c = min;
                    int i15 = i10 ? layoutParams.rightMargin : layoutParams.leftMargin;
                    layoutParams.f6986c = ((i12 + i15) + min) + (measuredWidth / 2) > i14;
                    int i16 = (int) (min * this.f6962b);
                    i6 = i15 + i16 + i12;
                    this.f6962b = i16 / this.f6963c;
                    i5 = 0;
                } else if (!this.f6973q || (i9 = this.f6975s) == 0) {
                    i6 = paddingRight;
                    i5 = 0;
                } else {
                    i5 = (int) ((1.0f - this.f6962b) * i9);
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
        if (this.f6979w) {
            if (this.f6973q) {
                if (this.f6975s != 0) {
                    m31854a(this.f6962b);
                }
                if (((LayoutParams) this.f6961a.getLayoutParams()).f6986c) {
                    m31850a(this.f6961a, this.f6962b, this.f6968k);
                }
            } else {
                for (int i17 = 0; i17 < childCount; i17++) {
                    m31850a(getChildAt(i17), 0.0f, this.f6968k);
                }
            }
            m31841d(this.f6961a);
            z2 = false;
        } else {
            z2 = false;
        }
        this.f6979w = z2;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            this.f6979w = true;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        super.requestChildFocus(view, view2);
        if (!isInTouchMode() && !this.f6973q) {
            this.f6966f = view == this.f6961a;
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        View childAt;
        int actionMasked = motionEvent.getActionMasked();
        if (!this.f6973q && actionMasked == 0 && getChildCount() > 1 && (childAt = getChildAt(1)) != null) {
            this.f6966f = !this.f6965e.m34354b(childAt, (int) motionEvent.getX(), (int) motionEvent.getY());
        }
        if (!this.f6973q || (this.f6964d && actionMasked != 0)) {
            this.f6965e.m34339g();
            return super.onInterceptTouchEvent(motionEvent);
        } else if (actionMasked == 3 || actionMasked == 1) {
            this.f6965e.m34339g();
            return false;
        } else {
            if (actionMasked == 0) {
                this.f6964d = false;
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                this.f6976t = x;
                this.f6977u = y;
                if (this.f6965e.m34354b(this.f6961a, (int) x, (int) y) && m31837f(this.f6961a)) {
                    z = true;
                    return this.f6965e.m34372a(motionEvent) || z;
                }
            } else if (actionMasked == 2) {
                float x2 = motionEvent.getX();
                float y2 = motionEvent.getY();
                float abs = Math.abs(x2 - this.f6976t);
                float abs2 = Math.abs(y2 - this.f6977u);
                if (abs > this.f6965e.m34342f() && abs2 > abs) {
                    this.f6965e.m34339g();
                    this.f6964d = true;
                    return false;
                }
            }
            z = false;
            if (this.f6965e.m34372a(motionEvent)) {
                return true;
            }
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f6973q) {
            return super.onTouchEvent(motionEvent);
        }
        this.f6965e.m34356b(motionEvent);
        switch (motionEvent.getActionMasked()) {
            case 0:
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                this.f6976t = x;
                this.f6977u = y;
                break;
            case 1:
                if (m31837f(this.f6961a)) {
                    float x2 = motionEvent.getX();
                    float y2 = motionEvent.getY();
                    float f = x2 - this.f6976t;
                    float f2 = y2 - this.f6977u;
                    int f3 = this.f6965e.m34342f();
                    if ((f * f) + (f2 * f2) < f3 * f3 && this.f6965e.m34354b(this.f6961a, (int) x2, (int) y2)) {
                        m31849a(this.f6961a, 0);
                        break;
                    }
                }
                break;
        }
        return true;
    }

    /* renamed from: a */
    private boolean m31849a(View view, int i) {
        if (!this.f6979w && !m31853a(0.0f, i)) {
            return false;
        }
        this.f6966f = false;
        return true;
    }

    /* renamed from: b */
    private boolean m31845b(View view, int i) {
        if (!this.f6979w && !m31853a(1.0f, i)) {
            return false;
        }
        this.f6966f = true;
        return true;
    }

    @Deprecated
    /* renamed from: b */
    public void m31847b() {
        m31844c();
    }

    /* renamed from: c */
    public boolean m31844c() {
        return m31845b(this.f6961a, 0);
    }

    @Deprecated
    /* renamed from: d */
    public void m31842d() {
        m31840e();
    }

    /* renamed from: e */
    public boolean m31840e() {
        return m31849a(this.f6961a, 0);
    }

    /* renamed from: f */
    public boolean m31838f() {
        return !this.f6973q || this.f6962b == 1.0f;
    }

    @Deprecated
    /* renamed from: g */
    public boolean m31836g() {
        return this.f6973q;
    }

    /* renamed from: h */
    public boolean m31834h() {
        return this.f6973q;
    }

    /* renamed from: a */
    void m31852a(int i) {
        if (this.f6961a == null) {
            this.f6962b = 0.0f;
            return;
        }
        boolean i2 = m31833i();
        LayoutParams layoutParams = (LayoutParams) this.f6961a.getLayoutParams();
        int width = this.f6961a.getWidth();
        if (i2) {
            i = (getWidth() - i) - width;
        }
        this.f6962b = (i - ((i2 ? getPaddingRight() : getPaddingLeft()) + (i2 ? layoutParams.rightMargin : layoutParams.leftMargin))) / this.f6963c;
        if (this.f6975s != 0) {
            m31854a(this.f6962b);
        }
        if (layoutParams.f6986c) {
            m31850a(this.f6961a, this.f6962b, this.f6968k);
        }
        m31851a(this.f6961a);
    }

    /* renamed from: a */
    private void m31850a(View view, float f, int i) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (f > 0.0f && i != 0) {
            int i2 = (((int) ((((-16777216) & i) >>> 24) * f)) << 24) | (i & ViewCompat.f3798r);
            if (layoutParams.f6987d == null) {
                layoutParams.f6987d = new Paint();
            }
            layoutParams.f6987d.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_OVER));
            if (view.getLayerType() != 2) {
                view.setLayerType(2, layoutParams.f6987d);
            }
            m31839e(view);
        } else if (view.getLayerType() != 0) {
            if (layoutParams.f6987d != null) {
                layoutParams.f6987d.setColorFilter(null);
            }
            RunnableC0939b bVar = new RunnableC0939b(view);
            this.f6967g.add(bVar);
            ViewCompat.m35285a(this, bVar);
        }
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int save = canvas.save();
        if (this.f6973q && !layoutParams.f6985b && this.f6961a != null) {
            canvas.getClipBounds(this.f6980x);
            if (m31833i()) {
                Rect rect = this.f6980x;
                rect.left = Math.max(rect.left, this.f6961a.getRight());
            } else {
                Rect rect2 = this.f6980x;
                rect2.right = Math.min(rect2.right, this.f6961a.getLeft());
            }
            canvas.clipRect(this.f6980x);
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(save);
        return drawChild;
    }

    /* renamed from: e */
    void m31839e(View view) {
        Field field;
        if (Build.VERSION.SDK_INT >= 17) {
            ViewCompat.m35303a(view, ((LayoutParams) view.getLayoutParams()).f6987d);
            return;
        }
        if (Build.VERSION.SDK_INT >= 16) {
            if (!this.f6960A) {
                try {
                    this.f6981y = View.class.getDeclaredMethod("getDisplayList", null);
                } catch (NoSuchMethodException e) {
                    Log.e(f6956h, "Couldn't fetch getDisplayList method; dimming won't work right.", e);
                }
                try {
                    this.f6982z = View.class.getDeclaredField("mRecreateDisplayList");
                    this.f6982z.setAccessible(true);
                } catch (NoSuchFieldException e2) {
                    Log.e(f6956h, "Couldn't fetch mRecreateDisplayList field; dimming will be slow.", e2);
                }
                this.f6960A = true;
            }
            if (this.f6981y == null || (field = this.f6982z) == null) {
                view.invalidate();
                return;
            }
            try {
                field.setBoolean(view, true);
                this.f6981y.invoke(view, null);
            } catch (Exception e3) {
                Log.e(f6956h, "Error refreshing display list state", e3);
            }
        }
        ViewCompat.m35313a(this, view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
    }

    /* renamed from: a */
    boolean m31853a(float f, int i) {
        int i2;
        if (!this.f6973q) {
            return false;
        }
        boolean i3 = m31833i();
        LayoutParams layoutParams = (LayoutParams) this.f6961a.getLayoutParams();
        if (i3) {
            i2 = (int) (getWidth() - (((getPaddingRight() + layoutParams.rightMargin) + (f * this.f6963c)) + this.f6961a.getWidth()));
        } else {
            i2 = (int) (getPaddingLeft() + layoutParams.leftMargin + (f * this.f6963c));
        }
        ViewDragHelper cVar = this.f6965e;
        View view = this.f6961a;
        if (!cVar.m34369a(view, i2, view.getTop())) {
            return false;
        }
        m31855a();
        ViewCompat.m35217h(this);
        return true;
    }

    @Override // android.view.View
    public void computeScroll() {
        if (!this.f6965e.m34364a(true)) {
            return;
        }
        if (!this.f6973q) {
            this.f6965e.m34337h();
        } else {
            ViewCompat.m35217h(this);
        }
    }

    @Deprecated
    public void setShadowDrawable(Drawable drawable) {
        setShadowDrawableLeft(drawable);
    }

    public void setShadowDrawableLeft(@Nullable Drawable drawable) {
        this.f6970n = drawable;
    }

    public void setShadowDrawableRight(@Nullable Drawable drawable) {
        this.f6971o = drawable;
    }

    @Deprecated
    public void setShadowResource(@DrawableRes int i) {
        setShadowDrawable(getResources().getDrawable(i));
    }

    public void setShadowResourceLeft(int i) {
        setShadowDrawableLeft(ContextCompat.m35941a(getContext(), i));
    }

    public void setShadowResourceRight(int i) {
        setShadowDrawableRight(ContextCompat.m35941a(getContext(), i));
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        Drawable drawable;
        int i;
        int i2;
        super.draw(canvas);
        if (m31833i()) {
            drawable = this.f6971o;
        } else {
            drawable = this.f6970n;
        }
        View childAt = getChildCount() > 1 ? getChildAt(1) : null;
        if (childAt != null && drawable != null) {
            int top2 = childAt.getTop();
            int bottom = childAt.getBottom();
            int intrinsicWidth = drawable.getIntrinsicWidth();
            if (m31833i()) {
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
    private void m31854a(float r10) {
        /*
            r9 = this;
            boolean r0 = r9.m31833i()
            android.view.View r1 = r9.f6961a
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams r1 = (androidx.slidingpanelayout.widget.SlidingPaneLayout.LayoutParams) r1
            boolean r2 = r1.f6986c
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
            android.view.View r5 = r9.f6961a
            if (r4 != r5) goto L_0x002c
            goto L_0x0058
        L_0x002c:
            float r5 = r9.f6974r
            r6 = 1065353216(0x3f800000, float:1.0)
            float r5 = r6 - r5
            int r7 = r9.f6975s
            float r8 = (float) r7
            float r5 = r5 * r8
            int r5 = (int) r5
            r9.f6974r = r10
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
            float r5 = r9.f6974r
            float r5 = r5 - r6
            goto L_0x0053
        L_0x004f:
            float r5 = r9.f6974r
            float r5 = r6 - r5
        L_0x0053:
            int r6 = r9.f6969m
            r9.m31850a(r4, r5, r6)
        L_0x0058:
            int r3 = r3 + 1
            goto L_0x0021
        L_0x005b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.slidingpanelayout.widget.SlidingPaneLayout.m31854a(float):void");
    }

    /* renamed from: a */
    protected boolean m31848a(View view, boolean z, int i, int i2, int i3) {
        int i4;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i5 = i2 + scrollX;
                if (i5 >= childAt.getLeft() && i5 < childAt.getRight() && (i4 = i3 + scrollY) >= childAt.getTop() && i4 < childAt.getBottom() && m31848a(childAt, true, i, i5 - childAt.getLeft(), i4 - childAt.getTop())) {
                    return true;
                }
            }
        }
        if (z) {
            if (view.canScrollHorizontally(m31833i() ? i : -i)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    boolean m31837f(View view) {
        if (view == null) {
            return false;
        }
        return this.f6973q && ((LayoutParams) view.getLayoutParams()).f6986c && this.f6962b > 0.0f;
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
        savedState.f6988a = m31834h() ? m31838f() : this.f6966f;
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
        if (savedState.f6988a) {
            m31844c();
        } else {
            m31840e();
        }
        this.f6966f = savedState.f6988a;
    }

    /* renamed from: androidx.slidingpanelayout.widget.SlidingPaneLayout$c */
    /* loaded from: classes.dex */
    private class C0940c extends ViewDragHelper.AbstractC0530a {
        C0940c() {
        }

        @Override // androidx.customview.p034a.ViewDragHelper.AbstractC0530a
        /* renamed from: b */
        public boolean mo10401b(View view, int i) {
            if (SlidingPaneLayout.this.f6964d) {
                return false;
            }
            return ((LayoutParams) view.getLayoutParams()).f6985b;
        }

        @Override // androidx.customview.p034a.ViewDragHelper.AbstractC0530a
        /* renamed from: a */
        public void mo15256a(int i) {
            if (SlidingPaneLayout.this.f6965e.m34363b() != 0) {
                return;
            }
            if (SlidingPaneLayout.this.f6962b == 0.0f) {
                SlidingPaneLayout slidingPaneLayout = SlidingPaneLayout.this;
                slidingPaneLayout.m31841d(slidingPaneLayout.f6961a);
                SlidingPaneLayout slidingPaneLayout2 = SlidingPaneLayout.this;
                slidingPaneLayout2.m31843c(slidingPaneLayout2.f6961a);
                SlidingPaneLayout.this.f6966f = false;
                return;
            }
            SlidingPaneLayout slidingPaneLayout3 = SlidingPaneLayout.this;
            slidingPaneLayout3.m31846b(slidingPaneLayout3.f6961a);
            SlidingPaneLayout.this.f6966f = true;
        }

        @Override // androidx.customview.p034a.ViewDragHelper.AbstractC0530a
        /* renamed from: a */
        public void mo15366a(View view, int i) {
            SlidingPaneLayout.this.m31855a();
        }

        @Override // androidx.customview.p034a.ViewDragHelper.AbstractC0530a
        /* renamed from: a */
        public void mo10402a(View view, int i, int i2, int i3, int i4) {
            SlidingPaneLayout.this.m31852a(i);
            SlidingPaneLayout.this.invalidate();
        }

        @Override // androidx.customview.p034a.ViewDragHelper.AbstractC0530a
        /* renamed from: a */
        public void mo10404a(View view, float f, float f2) {
            int i;
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            if (SlidingPaneLayout.this.m31833i()) {
                int paddingRight = SlidingPaneLayout.this.getPaddingRight() + layoutParams.rightMargin;
                if (f < 0.0f || (f == 0.0f && SlidingPaneLayout.this.f6962b > 0.5f)) {
                    paddingRight += SlidingPaneLayout.this.f6963c;
                }
                i = (SlidingPaneLayout.this.getWidth() - paddingRight) - SlidingPaneLayout.this.f6961a.getWidth();
            } else {
                i = layoutParams.leftMargin + SlidingPaneLayout.this.getPaddingLeft();
                int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                if (i2 > 0 || (i2 == 0 && SlidingPaneLayout.this.f6962b > 0.5f)) {
                    i += SlidingPaneLayout.this.f6963c;
                }
            }
            SlidingPaneLayout.this.f6965e.m34375a(i, view.getTop());
            SlidingPaneLayout.this.invalidate();
        }

        @Override // androidx.customview.p034a.ViewDragHelper.AbstractC0530a
        /* renamed from: a */
        public int mo10405a(View view) {
            return SlidingPaneLayout.this.f6963c;
        }

        @Override // androidx.customview.p034a.ViewDragHelper.AbstractC0530a
        /* renamed from: a */
        public int mo10403a(View view, int i, int i2) {
            LayoutParams layoutParams = (LayoutParams) SlidingPaneLayout.this.f6961a.getLayoutParams();
            if (SlidingPaneLayout.this.m31833i()) {
                int width = SlidingPaneLayout.this.getWidth() - ((SlidingPaneLayout.this.getPaddingRight() + layoutParams.rightMargin) + SlidingPaneLayout.this.f6961a.getWidth());
                return Math.max(Math.min(i, width), width - SlidingPaneLayout.this.f6963c);
            }
            int paddingLeft = SlidingPaneLayout.this.getPaddingLeft() + layoutParams.leftMargin;
            return Math.min(Math.max(i, paddingLeft), SlidingPaneLayout.this.f6963c + paddingLeft);
        }

        @Override // androidx.customview.p034a.ViewDragHelper.AbstractC0530a
        /* renamed from: b */
        public int mo10413b(View view, int i, int i2) {
            return view.getTop();
        }

        @Override // androidx.customview.p034a.ViewDragHelper.AbstractC0530a
        /* renamed from: b */
        public void mo31827b(int i, int i2) {
            SlidingPaneLayout.this.f6965e.m34370a(SlidingPaneLayout.this.f6961a, i2);
        }
    }

    /* loaded from: classes.dex */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {

        /* renamed from: e */
        private static final int[] f6983e = {16843137};

        /* renamed from: a */
        public float f6984a;

        /* renamed from: b */
        boolean f6985b;

        /* renamed from: c */
        boolean f6986c;

        /* renamed from: d */
        Paint f6987d;

        public LayoutParams() {
            super(-1, -1);
            this.f6984a = 0.0f;
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.f6984a = 0.0f;
        }

        public LayoutParams(@NonNull ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f6984a = 0.0f;
        }

        public LayoutParams(@NonNull ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f6984a = 0.0f;
        }

        public LayoutParams(@NonNull LayoutParams layoutParams) {
            super((ViewGroup.MarginLayoutParams) layoutParams);
            this.f6984a = 0.0f;
            this.f6984a = layoutParams.f6984a;
        }

        public LayoutParams(@NonNull Context context, @Nullable AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f6984a = 0.0f;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f6983e);
            this.f6984a = obtainStyledAttributes.getFloat(0, 0.0f);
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
        boolean f6988a;

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f6988a = parcel.readInt() != 0;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f6988a ? 1 : 0);
        }
    }

    /* renamed from: androidx.slidingpanelayout.widget.SlidingPaneLayout$a */
    /* loaded from: classes.dex */
    class C0938a extends AccessibilityDelegateCompat {

        /* renamed from: b */
        private final Rect f6990b = new Rect();

        C0938a() {
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat dVar) {
            AccessibilityNodeInfoCompat a = AccessibilityNodeInfoCompat.m35086a(dVar);
            super.onInitializeAccessibilityNodeInfo(view, a);
            m31828a(dVar, a);
            a.m34976z();
            dVar.m35065b((CharSequence) SlidingPaneLayout.class.getName());
            dVar.m35068b(view);
            ViewParent q = ViewCompat.m35189q(view);
            if (q instanceof View) {
                dVar.m35042e((View) q);
            }
            int childCount = SlidingPaneLayout.this.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = SlidingPaneLayout.this.getChildAt(i);
                if (!m31829a(childAt) && childAt.getVisibility() == 0) {
                    ViewCompat.m35228e(childAt, 1);
                    dVar.m35058c(childAt);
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
            if (!m31829a(view)) {
                return super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
            }
            return false;
        }

        /* renamed from: a */
        public boolean m31829a(View view) {
            return SlidingPaneLayout.this.m31837f(view);
        }

        /* renamed from: a */
        private void m31828a(AccessibilityNodeInfoCompat dVar, AccessibilityNodeInfoCompat dVar2) {
            Rect rect = this.f6990b;
            dVar2.m35094a(rect);
            dVar.m35069b(rect);
            dVar2.m35059c(rect);
            dVar.m35050d(rect);
            dVar.m35038e(dVar2.m35000m());
            dVar.m35085a(dVar2.m34982v());
            dVar.m35065b(dVar2.m34980w());
            dVar.m35040e(dVar2.m34977y());
            dVar.m35009j(dVar2.m34990r());
            dVar.m35020h(dVar2.m34994p());
            dVar.m35053c(dVar2.m35008k());
            dVar.m35045d(dVar2.m35004l());
            dVar.m35032f(dVar2.m34998n());
            dVar.m35026g(dVar2.m34996o());
            dVar.m35014i(dVar2.m34992q());
            dVar.m35051d(dVar2.m35037f());
            dVar.m35036f(dVar2.m35031g());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.slidingpanelayout.widget.SlidingPaneLayout$b */
    /* loaded from: classes.dex */
    public class RunnableC0939b implements Runnable {

        /* renamed from: a */
        final View f6991a;

        RunnableC0939b(View view) {
            this.f6991a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f6991a.getParent() == SlidingPaneLayout.this) {
                this.f6991a.setLayerType(0, null);
                SlidingPaneLayout.this.m31839e(this.f6991a);
            }
            SlidingPaneLayout.this.f6967g.remove(this);
        }
    }

    /* renamed from: i */
    boolean m31833i() {
        return ViewCompat.m35191p(this) == 1;
    }
}
