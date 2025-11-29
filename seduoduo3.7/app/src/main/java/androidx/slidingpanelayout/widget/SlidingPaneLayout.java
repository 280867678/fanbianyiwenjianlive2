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
import androidx.annotation.AbstractC0070Px;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.view.AbsSavedState;
import androidx.customview.widget.ViewDragHelper;
import com.lody.virtual.remote.InstalledAppInfo;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class SlidingPaneLayout extends ViewGroup {

    /* renamed from: a */
    public int f5770a;

    /* renamed from: b */
    public int f5771b;

    /* renamed from: c */
    public Drawable f5772c;

    /* renamed from: d */
    public Drawable f5773d;

    /* renamed from: e */
    public final int f5774e;

    /* renamed from: f */
    public boolean f5775f;

    /* renamed from: g */
    public View f5776g;

    /* renamed from: h */
    public float f5777h;

    /* renamed from: i */
    public float f5778i;

    /* renamed from: j */
    public int f5779j;

    /* renamed from: k */
    public boolean f5780k;

    /* renamed from: l */
    public int f5781l;

    /* renamed from: m */
    public float f5782m;

    /* renamed from: n */
    public float f5783n;

    /* renamed from: o */
    public PanelSlideListener f5784o;

    /* renamed from: p */
    public final ViewDragHelper f5785p;

    /* renamed from: q */
    public boolean f5786q;

    /* renamed from: r */
    public boolean f5787r;

    /* renamed from: s */
    public final Rect f5788s;

    /* renamed from: t */
    public final ArrayList<DisableLayerRunnable> f5789t;

    /* renamed from: u */
    public Method f5790u;

    /* renamed from: v */
    public Field f5791v;

    /* renamed from: w */
    public boolean f5792w;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class DisableLayerRunnable implements Runnable {

        /* renamed from: a */
        public final View f5794a;

        public DisableLayerRunnable(View view) {
            this.f5794a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f5794a.getParent() == SlidingPaneLayout.this) {
                this.f5794a.setLayerType(0, null);
                SlidingPaneLayout.this.m36779d(this.f5794a);
            }
            SlidingPaneLayout.this.f5789t.remove(this);
        }
    }

    /* loaded from: classes.dex */
    private class DragHelperCallback extends ViewDragHelper.Callback {
        public DragHelperCallback() {
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* renamed from: a */
        public void mo21597a(View view, int i) {
            SlidingPaneLayout.this.m36776f();
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* renamed from: b */
        public boolean mo21447b(View view, int i) {
            if (SlidingPaneLayout.this.f5780k) {
                return false;
            }
            return ((LayoutParams) view.getLayoutParams()).f5797c;
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* renamed from: c */
        public void mo21445c(int i) {
            if (SlidingPaneLayout.this.f5785p.m39054g() == 0) {
                SlidingPaneLayout slidingPaneLayout = SlidingPaneLayout.this;
                if (slidingPaneLayout.f5777h == 0.0f) {
                    slidingPaneLayout.m36775f(slidingPaneLayout.f5776g);
                    SlidingPaneLayout slidingPaneLayout2 = SlidingPaneLayout.this;
                    slidingPaneLayout2.m36788a(slidingPaneLayout2.f5776g);
                    SlidingPaneLayout.this.f5786q = false;
                    return;
                }
                slidingPaneLayout.m36784b(slidingPaneLayout.f5776g);
                SlidingPaneLayout.this.f5786q = true;
            }
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* renamed from: a */
        public void mo21449a(View view, int i, int i2, int i3, int i4) {
            SlidingPaneLayout.this.m36789a(i);
            SlidingPaneLayout.this.invalidate();
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* renamed from: b */
        public int mo21446b(View view, int i, int i2) {
            return view.getTop();
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* renamed from: a */
        public void mo21451a(View view, float f, float f2) {
            int i;
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            if (SlidingPaneLayout.this.m36785b()) {
                int paddingRight = SlidingPaneLayout.this.getPaddingRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                if (f < 0.0f || (f == 0.0f && SlidingPaneLayout.this.f5777h > 0.5f)) {
                    paddingRight += SlidingPaneLayout.this.f5779j;
                }
                i = (SlidingPaneLayout.this.getWidth() - paddingRight) - SlidingPaneLayout.this.f5776g.getWidth();
            } else {
                i = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + SlidingPaneLayout.this.getPaddingLeft();
                int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                if (i2 > 0 || (i2 == 0 && SlidingPaneLayout.this.f5777h > 0.5f)) {
                    i += SlidingPaneLayout.this.f5779j;
                }
            }
            SlidingPaneLayout.this.f5785p.m39057e(i, view.getTop());
            SlidingPaneLayout.this.invalidate();
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* renamed from: a */
        public int mo21599a(View view) {
            return SlidingPaneLayout.this.f5779j;
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* renamed from: a */
        public int mo21450a(View view, int i, int i2) {
            LayoutParams layoutParams = (LayoutParams) SlidingPaneLayout.this.f5776g.getLayoutParams();
            if (SlidingPaneLayout.this.m36785b()) {
                int width = SlidingPaneLayout.this.getWidth() - ((SlidingPaneLayout.this.getPaddingRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin) + SlidingPaneLayout.this.f5776g.getWidth());
                return Math.max(Math.min(i, width), width - SlidingPaneLayout.this.f5779j);
            }
            int paddingLeft = SlidingPaneLayout.this.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
            return Math.min(Math.max(i, paddingLeft), SlidingPaneLayout.this.f5779j + paddingLeft);
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* renamed from: a */
        public void mo36770a(int i, int i2) {
            SlidingPaneLayout slidingPaneLayout = SlidingPaneLayout.this;
            slidingPaneLayout.f5785p.m39082a(slidingPaneLayout.f5776g, i2);
        }
    }

    /* loaded from: classes.dex */
    public interface PanelSlideListener {
        /* renamed from: a */
        void mo36769a(@NonNull View view);

        /* renamed from: a */
        void mo36768a(@NonNull View view, float f);

        /* renamed from: b */
        void mo36767b(@NonNull View view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: androidx.slidingpanelayout.widget.SlidingPaneLayout.SavedState.1
            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.ClassLoaderCreator
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }
        };

        /* renamed from: c */
        public boolean f5800c;

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f5800c ? 1 : 0);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f5800c = parcel.readInt() != 0;
        }
    }

    /* loaded from: classes.dex */
    public static class SimplePanelSlideListener implements PanelSlideListener {
        @Override // androidx.slidingpanelayout.widget.SlidingPaneLayout.PanelSlideListener
        /* renamed from: a */
        public void mo36769a(View view) {
        }

        @Override // androidx.slidingpanelayout.widget.SlidingPaneLayout.PanelSlideListener
        /* renamed from: a */
        public void mo36768a(View view, float f) {
        }

        @Override // androidx.slidingpanelayout.widget.SlidingPaneLayout.PanelSlideListener
        /* renamed from: b */
        public void mo36767b(View view) {
        }
    }

    public SlidingPaneLayout(@NonNull Context context) {
        this(context, null);
    }

    /* renamed from: g */
    public static boolean m36774g(View view) {
        Drawable background;
        if (view.isOpaque()) {
            return true;
        }
        return Build.VERSION.SDK_INT < 18 && (background = view.getBackground()) != null && background.getOpacity() == -1;
    }

    /* renamed from: a */
    public void m36788a(View view) {
        PanelSlideListener panelSlideListener = this.f5784o;
        if (panelSlideListener != null) {
            panelSlideListener.mo36767b(view);
        }
        sendAccessibilityEvent(32);
    }

    /* renamed from: b */
    public void m36784b(View view) {
        PanelSlideListener panelSlideListener = this.f5784o;
        if (panelSlideListener != null) {
            panelSlideListener.mo36769a(view);
        }
        sendAccessibilityEvent(32);
    }

    /* renamed from: c */
    public void m36781c(View view) {
        PanelSlideListener panelSlideListener = this.f5784o;
        if (panelSlideListener != null) {
            panelSlideListener.mo36768a(view, this.f5777h);
        }
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof LayoutParams) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        if (!this.f5785p.m39077a(true)) {
            return;
        }
        if (!this.f5775f) {
            this.f5785p.m39094a();
        } else {
            ViewCompat.m39662O(this);
        }
    }

    /* renamed from: d */
    public boolean m36780d() {
        return this.f5775f;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        Drawable drawable;
        int i;
        int i2;
        super.draw(canvas);
        if (m36785b()) {
            drawable = this.f5773d;
        } else {
            drawable = this.f5772c;
        }
        View childAt = getChildCount() > 1 ? getChildAt(1) : null;
        if (childAt != null && drawable != null) {
            int top = childAt.getTop();
            int bottom = childAt.getBottom();
            int intrinsicWidth = drawable.getIntrinsicWidth();
            if (m36785b()) {
                i2 = childAt.getRight();
                i = intrinsicWidth + i2;
            } else {
                int left = childAt.getLeft();
                i2 = left - intrinsicWidth;
                i = left;
            }
            drawable.setBounds(i2, top, i, bottom);
            drawable.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int save = canvas.save();
        if (this.f5775f && !layoutParams.f5797c && this.f5776g != null) {
            canvas.getClipBounds(this.f5788s);
            if (m36785b()) {
                Rect rect = this.f5788s;
                rect.left = Math.max(rect.left, this.f5776g.getRight());
            } else {
                Rect rect2 = this.f5788s;
                rect2.right = Math.min(rect2.right, this.f5776g.getLeft());
            }
            canvas.clipRect(this.f5788s);
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(save);
        return drawChild;
    }

    /* renamed from: e */
    public boolean m36778e() {
        return m36783b(this.f5776g, 0);
    }

    /* renamed from: f */
    public void m36775f(View view) {
        int i;
        int i2;
        int i3;
        int i4;
        boolean z;
        int i5;
        View view2 = view;
        boolean b = m36785b();
        int width = b ? getWidth() - getPaddingRight() : getPaddingLeft();
        int paddingLeft = b ? getPaddingLeft() : getWidth() - getPaddingRight();
        int paddingTop = getPaddingTop();
        int height = getHeight() - getPaddingBottom();
        if (view2 == null || !m36774g(view)) {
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
        int i6 = 0;
        while (i6 < childCount) {
            View childAt = getChildAt(i6);
            if (childAt != view2) {
                if (childAt.getVisibility() == 8) {
                    z = b;
                } else {
                    int max = Math.max(b ? paddingLeft : width, childAt.getLeft());
                    int max2 = Math.max(paddingTop, childAt.getTop());
                    if (b) {
                        z = b;
                        i5 = width;
                    } else {
                        z = b;
                        i5 = paddingLeft;
                    }
                    childAt.setVisibility((max < i4 || max2 < i2 || Math.min(i5, childAt.getRight()) > i3 || Math.min(height, childAt.getBottom()) > i) ? 0 : 4);
                }
                i6++;
                view2 = view;
                b = z;
            } else {
                return;
            }
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    @ColorInt
    public int getCoveredFadeColor() {
        return this.f5771b;
    }

    @AbstractC0070Px
    public int getParallaxDistance() {
        return this.f5781l;
    }

    @ColorInt
    public int getSliderFadeColor() {
        return this.f5770a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f5787r = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f5787r = true;
        int size = this.f5789t.size();
        for (int i = 0; i < size; i++) {
            this.f5789t.get(i).run();
        }
        this.f5789t.clear();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        View childAt;
        int actionMasked = motionEvent.getActionMasked();
        if (!this.f5775f && actionMasked == 0 && getChildCount() > 1 && (childAt = getChildAt(1)) != null) {
            this.f5786q = !this.f5785p.m39081a(childAt, (int) motionEvent.getX(), (int) motionEvent.getY());
        }
        if (!this.f5775f || (this.f5780k && actionMasked != 0)) {
            this.f5785p.m39076b();
            return super.onInterceptTouchEvent(motionEvent);
        } else if (actionMasked == 3 || actionMasked == 1) {
            this.f5785p.m39076b();
            return false;
        } else {
            if (actionMasked == 0) {
                this.f5780k = false;
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                this.f5782m = x;
                this.f5783n = y;
                if (this.f5785p.m39081a(this.f5776g, (int) x, (int) y) && m36777e(this.f5776g)) {
                    z = true;
                    return this.f5785p.m39063c(motionEvent) || z;
                }
            } else if (actionMasked == 2) {
                float x2 = motionEvent.getX();
                float y2 = motionEvent.getY();
                float abs = Math.abs(x2 - this.f5782m);
                float abs2 = Math.abs(y2 - this.f5783n);
                if (abs > this.f5785p.m39056f() && abs2 > abs) {
                    this.f5785p.m39076b();
                    this.f5780k = true;
                    return false;
                }
            }
            z = false;
            if (this.f5785p.m39063c(motionEvent)) {
                return true;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean b = m36785b();
        if (b) {
            this.f5785p.m39053g(2);
        } else {
            this.f5785p.m39053g(1);
        }
        int i10 = i3 - i;
        int paddingRight = b ? getPaddingRight() : getPaddingLeft();
        int paddingLeft = b ? getPaddingLeft() : getPaddingRight();
        int paddingTop = getPaddingTop();
        int childCount = getChildCount();
        if (this.f5787r) {
            this.f5777h = (!this.f5775f || !this.f5786q) ? 0.0f : 1.0f;
        }
        int i11 = paddingRight;
        int i12 = i11;
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                if (layoutParams.f5797c) {
                    int i14 = i10 - paddingLeft;
                    int min = (Math.min(i11, i14 - this.f5774e) - i12) - (((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin);
                    this.f5779j = min;
                    int i15 = b ? ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin : ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                    layoutParams.f5798d = ((i12 + i15) + min) + (measuredWidth / 2) > i14;
                    int i16 = (int) (min * this.f5777h);
                    i6 = i15 + i16 + i12;
                    this.f5777h = i16 / this.f5779j;
                    i5 = 0;
                } else if (!this.f5775f || (i9 = this.f5781l) == 0) {
                    i6 = i11;
                    i5 = 0;
                } else {
                    i5 = (int) ((1.0f - this.f5777h) * i9);
                    i6 = i11;
                }
                if (b) {
                    i7 = (i10 - i6) + i5;
                    i8 = i7 - measuredWidth;
                } else {
                    i8 = i6 - i5;
                    i7 = i8 + measuredWidth;
                }
                childAt.layout(i8, paddingTop, i7, childAt.getMeasuredHeight() + paddingTop);
                i11 += childAt.getWidth();
                i12 = i6;
            }
        }
        if (this.f5787r) {
            if (this.f5775f) {
                if (this.f5781l != 0) {
                    m36791a(this.f5777h);
                }
                if (((LayoutParams) this.f5776g.getLayoutParams()).f5798d) {
                    m36787a(this.f5776g, this.f5777h, this.f5770a);
                }
            } else {
                for (int i17 = 0; i17 < childCount; i17++) {
                    m36787a(getChildAt(i17), 0.0f, this.f5770a);
                }
            }
            m36775f(this.f5776g);
        }
        this.f5787r = false;
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode != 1073741824) {
            if (!isInEditMode()) {
                throw new IllegalStateException("Width must have an exact value or MATCH_PARENT");
            } else if (mode != Integer.MIN_VALUE && mode == 0) {
                size = 300;
            }
        } else if (mode2 == 0) {
            if (!isInEditMode()) {
                throw new IllegalStateException("Height must not be UNSPECIFIED");
            } else if (mode2 == 0) {
                mode2 = Integer.MIN_VALUE;
                size2 = 300;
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
            Log.e("SlidingPaneLayout", "onMeasure: More than two child views are not supported.");
        }
        this.f5776g = null;
        int i12 = i4;
        int i13 = paddingLeft;
        int i14 = 0;
        boolean z2 = false;
        float f = 0.0f;
        while (true) {
            i5 = 8;
            if (i14 >= childCount) {
                break;
            }
            View childAt = getChildAt(i14);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            if (childAt.getVisibility() == 8) {
                layoutParams.f5798d = z;
            } else {
                float f2 = layoutParams.f5796b;
                if (f2 > 0.0f) {
                    f += f2;
                    if (((ViewGroup.MarginLayoutParams) layoutParams).width == 0) {
                    }
                }
                int i15 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                if (((ViewGroup.MarginLayoutParams) layoutParams).width == -2) {
                    i10 = View.MeasureSpec.makeMeasureSpec(paddingLeft - i15, Integer.MIN_VALUE);
                } else if (((ViewGroup.MarginLayoutParams) layoutParams).width == -1) {
                    i10 = View.MeasureSpec.makeMeasureSpec(paddingLeft - i15, InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE);
                } else {
                    i10 = View.MeasureSpec.makeMeasureSpec(((ViewGroup.MarginLayoutParams) layoutParams).width, InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE);
                }
                if (((ViewGroup.MarginLayoutParams) layoutParams).height == -2) {
                    i11 = View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE);
                } else if (((ViewGroup.MarginLayoutParams) layoutParams).height == -1) {
                    i11 = View.MeasureSpec.makeMeasureSpec(i3, InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE);
                } else {
                    i11 = View.MeasureSpec.makeMeasureSpec(((ViewGroup.MarginLayoutParams) layoutParams).height, InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE);
                }
                childAt.measure(i10, i11);
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                if (mode2 == Integer.MIN_VALUE && measuredHeight > i12) {
                    i12 = Math.min(measuredHeight, i3);
                }
                i13 -= measuredWidth;
                boolean z3 = i13 < 0;
                layoutParams.f5797c = z3;
                z2 = z3 | z2;
                if (layoutParams.f5797c) {
                    this.f5776g = childAt;
                }
            }
            i14++;
            z = false;
        }
        if (z2 || f > 0.0f) {
            int i16 = paddingLeft - this.f5774e;
            int i17 = 0;
            while (i17 < childCount) {
                View childAt2 = getChildAt(i17);
                if (childAt2.getVisibility() != i5) {
                    LayoutParams layoutParams2 = (LayoutParams) childAt2.getLayoutParams();
                    if (childAt2.getVisibility() != i5) {
                        boolean z4 = ((ViewGroup.MarginLayoutParams) layoutParams2).width == 0 && layoutParams2.f5796b > 0.0f;
                        int measuredWidth2 = z4 ? 0 : childAt2.getMeasuredWidth();
                        if (!z2 || childAt2 == this.f5776g) {
                            if (layoutParams2.f5796b > 0.0f) {
                                if (((ViewGroup.MarginLayoutParams) layoutParams2).width != 0) {
                                    i7 = View.MeasureSpec.makeMeasureSpec(childAt2.getMeasuredHeight(), InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE);
                                } else if (((ViewGroup.MarginLayoutParams) layoutParams2).height == -2) {
                                    i7 = View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE);
                                } else if (((ViewGroup.MarginLayoutParams) layoutParams2).height == -1) {
                                    i7 = View.MeasureSpec.makeMeasureSpec(i3, InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE);
                                } else {
                                    i7 = View.MeasureSpec.makeMeasureSpec(((ViewGroup.MarginLayoutParams) layoutParams2).height, InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE);
                                }
                                if (z2) {
                                    int i18 = paddingLeft - (((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin);
                                    i6 = i16;
                                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i18, InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE);
                                    if (measuredWidth2 != i18) {
                                        childAt2.measure(makeMeasureSpec, i7);
                                    }
                                    i17++;
                                    i16 = i6;
                                    i5 = 8;
                                } else {
                                    i6 = i16;
                                    childAt2.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth2 + ((int) ((layoutParams2.f5796b * Math.max(0, i13)) / f)), InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE), i7);
                                    i17++;
                                    i16 = i6;
                                    i5 = 8;
                                }
                            }
                        } else if (((ViewGroup.MarginLayoutParams) layoutParams2).width < 0 && (measuredWidth2 > i16 || layoutParams2.f5796b > 0.0f)) {
                            if (!z4) {
                                i8 = InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE;
                                i9 = View.MeasureSpec.makeMeasureSpec(childAt2.getMeasuredHeight(), InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE);
                            } else if (((ViewGroup.MarginLayoutParams) layoutParams2).height == -2) {
                                i9 = View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE);
                                i8 = InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE;
                            } else if (((ViewGroup.MarginLayoutParams) layoutParams2).height == -1) {
                                i8 = InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE;
                                i9 = View.MeasureSpec.makeMeasureSpec(i3, InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE);
                            } else {
                                i8 = InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE;
                                i9 = View.MeasureSpec.makeMeasureSpec(((ViewGroup.MarginLayoutParams) layoutParams2).height, InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE);
                            }
                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(i16, i8), i9);
                        }
                    }
                }
                i6 = i16;
                i17++;
                i16 = i6;
                i5 = 8;
            }
        }
        setMeasuredDimension(size, i12 + getPaddingTop() + getPaddingBottom());
        this.f5775f = z2;
        if (this.f5785p.m39054g() != 0 && !z2) {
            this.f5785p.m39094a();
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.m39150a());
        if (savedState.f5800c) {
            m36778e();
        } else {
            m36792a();
        }
        this.f5786q = savedState.f5800c;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f5800c = m36780d() ? m36782c() : this.f5786q;
        return savedState;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            this.f5787r = true;
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f5775f) {
            return super.onTouchEvent(motionEvent);
        }
        this.f5785p.m39084a(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            this.f5782m = x;
            this.f5783n = y;
        } else if (actionMasked == 1 && m36777e(this.f5776g)) {
            float x2 = motionEvent.getX();
            float y2 = motionEvent.getY();
            float f = x2 - this.f5782m;
            float f2 = y2 - this.f5783n;
            int f3 = this.f5785p.m39056f();
            if ((f * f) + (f2 * f2) < f3 * f3 && this.f5785p.m39081a(this.f5776g, (int) x2, (int) y2)) {
                m36786a(this.f5776g, 0);
            }
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        super.requestChildFocus(view, view2);
        if (!isInTouchMode() && !this.f5775f) {
            this.f5786q = view == this.f5776g;
        }
    }

    public void setCoveredFadeColor(@ColorInt int i) {
        this.f5771b = i;
    }

    public void setPanelSlideListener(@Nullable PanelSlideListener panelSlideListener) {
        this.f5784o = panelSlideListener;
    }

    public void setParallaxDistance(@AbstractC0070Px int i) {
        this.f5781l = i;
        requestLayout();
    }

    @Deprecated
    public void setShadowDrawable(Drawable drawable) {
        setShadowDrawableLeft(drawable);
    }

    public void setShadowDrawableLeft(@Nullable Drawable drawable) {
        this.f5772c = drawable;
    }

    public void setShadowDrawableRight(@Nullable Drawable drawable) {
        this.f5773d = drawable;
    }

    @Deprecated
    public void setShadowResource(@DrawableRes int i) {
        setShadowDrawable(getResources().getDrawable(i));
    }

    public void setShadowResourceLeft(int i) {
        setShadowDrawableLeft(ContextCompat.m40140c(getContext(), i));
    }

    public void setShadowResourceRight(int i) {
        setShadowDrawableRight(ContextCompat.m40140c(getContext(), i));
    }

    public void setSliderFadeColor(@ColorInt int i) {
        this.f5770a = i;
    }

    /* loaded from: classes.dex */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {

        /* renamed from: a */
        public static final int[] f5795a = {16843137};

        /* renamed from: b */
        public float f5796b;

        /* renamed from: c */
        public boolean f5797c;

        /* renamed from: d */
        public boolean f5798d;

        /* renamed from: e */
        public Paint f5799e;

        public LayoutParams() {
            super(-1, -1);
            this.f5796b = 0.0f;
        }

        public LayoutParams(@NonNull ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f5796b = 0.0f;
        }

        public LayoutParams(@NonNull ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f5796b = 0.0f;
        }

        public LayoutParams(@NonNull Context context, @Nullable AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f5796b = 0.0f;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f5795a);
            this.f5796b = obtainStyledAttributes.getFloat(0, 0.0f);
            obtainStyledAttributes.recycle();
        }
    }

    public SlidingPaneLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: d */
    public void m36779d(View view) {
        Field field;
        int i = Build.VERSION.SDK_INT;
        if (i >= 17) {
            ViewCompat.m39647a(view, ((LayoutParams) view.getLayoutParams()).f5799e);
            return;
        }
        if (i >= 16) {
            if (!this.f5792w) {
                try {
                    this.f5790u = View.class.getDeclaredMethod("getDisplayList", null);
                } catch (NoSuchMethodException e) {
                    Log.e("SlidingPaneLayout", "Couldn't fetch getDisplayList method; dimming won't work right.", e);
                }
                try {
                    this.f5791v = View.class.getDeclaredField("mRecreateDisplayList");
                    this.f5791v.setAccessible(true);
                } catch (NoSuchFieldException e2) {
                    Log.e("SlidingPaneLayout", "Couldn't fetch mRecreateDisplayList field; dimming will be slow.", e2);
                }
                this.f5792w = true;
            }
            if (this.f5790u == null || (field = this.f5791v) == null) {
                view.invalidate();
                return;
            }
            try {
                field.setBoolean(view, true);
                this.f5790u.invoke(view, null);
            } catch (Exception e3) {
                Log.e("SlidingPaneLayout", "Error refreshing display list state", e3);
            }
        }
        ViewCompat.m39651a(this, view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
    }

    /* renamed from: e */
    public boolean m36777e(View view) {
        if (view == null) {
            return false;
        }
        return this.f5775f && ((LayoutParams) view.getLayoutParams()).f5798d && this.f5777h > 0.0f;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public SlidingPaneLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f5770a = -858993460;
        this.f5787r = true;
        this.f5788s = new Rect();
        this.f5789t = new ArrayList<>();
        float f = context.getResources().getDisplayMetrics().density;
        this.f5774e = (int) ((32.0f * f) + 0.5f);
        setWillNotDraw(false);
        ViewCompat.m39642a(this, new AccessibilityDelegate());
        ViewCompat.m39602h(this, 1);
        this.f5785p = ViewDragHelper.m39079a(this, 0.5f, new DragHelperCallback());
        this.f5785p.m39075b(f * 400.0f);
    }

    /* renamed from: c */
    public boolean m36782c() {
        return !this.f5775f || this.f5777h == 1.0f;
    }

    /* renamed from: a */
    public final boolean m36786a(View view, int i) {
        if (!this.f5787r && !m36790a(0.0f, i)) {
            return false;
        }
        this.f5786q = false;
        return true;
    }

    /* renamed from: b */
    public final boolean m36783b(View view, int i) {
        if (!this.f5787r && !m36790a(1.0f, i)) {
            return false;
        }
        this.f5786q = true;
        return true;
    }

    /* renamed from: a */
    public boolean m36792a() {
        return m36786a(this.f5776g, 0);
    }

    /* renamed from: b */
    public boolean m36785b() {
        return ViewCompat.m39591r(this) == 1;
    }

    /* renamed from: a */
    public void m36789a(int i) {
        if (this.f5776g == null) {
            this.f5777h = 0.0f;
            return;
        }
        boolean b = m36785b();
        LayoutParams layoutParams = (LayoutParams) this.f5776g.getLayoutParams();
        int width = this.f5776g.getWidth();
        if (b) {
            i = (getWidth() - i) - width;
        }
        this.f5777h = (i - ((b ? getPaddingRight() : getPaddingLeft()) + (b ? ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin : ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin))) / this.f5779j;
        if (this.f5781l != 0) {
            m36791a(this.f5777h);
        }
        if (layoutParams.f5798d) {
            m36787a(this.f5776g, this.f5777h, this.f5770a);
        }
        m36781c(this.f5776g);
    }

    /* loaded from: classes.dex */
    class AccessibilityDelegate extends AccessibilityDelegateCompat {

        /* renamed from: d */
        public final Rect f5793d = new Rect();

        public AccessibilityDelegate() {
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* renamed from: a */
        public void mo19505a(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            AccessibilityNodeInfoCompat a = AccessibilityNodeInfoCompat.m39421a(accessibilityNodeInfoCompat);
            super.mo19505a(view, a);
            m36772a(accessibilityNodeInfoCompat, a);
            a.m39435A();
            accessibilityNodeInfoCompat.m39409b((CharSequence) SlidingPaneLayout.class.getName());
            accessibilityNodeInfoCompat.m39383g(view);
            ViewParent y = ViewCompat.m39584y(view);
            if (y instanceof View) {
                accessibilityNodeInfoCompat.m39387f((View) y);
            }
            int childCount = SlidingPaneLayout.this.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = SlidingPaneLayout.this.getChildAt(i);
                if (!m36771c(childAt) && childAt.getVisibility() == 0) {
                    ViewCompat.m39602h(childAt, 1);
                    accessibilityNodeInfoCompat.m39426a(childAt);
                }
            }
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* renamed from: b */
        public void mo20675b(View view, AccessibilityEvent accessibilityEvent) {
            super.mo20675b(view, accessibilityEvent);
            accessibilityEvent.setClassName(SlidingPaneLayout.class.getName());
        }

        /* renamed from: c */
        public boolean m36771c(View view) {
            return SlidingPaneLayout.this.m36777e(view);
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* renamed from: a */
        public boolean mo36773a(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            if (!m36771c(view)) {
                return super.mo36773a(viewGroup, view, accessibilityEvent);
            }
            return false;
        }

        /* renamed from: a */
        public final void m36772a(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat2) {
            Rect rect = this.f5793d;
            accessibilityNodeInfoCompat2.m39429a(rect);
            accessibilityNodeInfoCompat.m39404c(rect);
            accessibilityNodeInfoCompat2.m39413b(rect);
            accessibilityNodeInfoCompat.m39397d(rect);
            accessibilityNodeInfoCompat.m39359p(accessibilityNodeInfoCompat2.m39350y());
            accessibilityNodeInfoCompat.m39386f(accessibilityNodeInfoCompat2.m39376i());
            accessibilityNodeInfoCompat.m39409b(accessibilityNodeInfoCompat2.m39393e());
            accessibilityNodeInfoCompat.m39401c(accessibilityNodeInfoCompat2.m39388f());
            accessibilityNodeInfoCompat.m39381g(accessibilityNodeInfoCompat2.m39358q());
            accessibilityNodeInfoCompat.m39389e(accessibilityNodeInfoCompat2.m39360p());
            accessibilityNodeInfoCompat.m39377h(accessibilityNodeInfoCompat2.m39357r());
            accessibilityNodeInfoCompat.m39374i(accessibilityNodeInfoCompat2.m39356s());
            accessibilityNodeInfoCompat.m39416a(accessibilityNodeInfoCompat2.m39366m());
            accessibilityNodeInfoCompat.m39363n(accessibilityNodeInfoCompat2.m39352w());
            accessibilityNodeInfoCompat.m39369k(accessibilityNodeInfoCompat2.m39355t());
            accessibilityNodeInfoCompat.m39432a(accessibilityNodeInfoCompat2.m39406c());
            accessibilityNodeInfoCompat.m39392e(accessibilityNodeInfoCompat2.m39380h());
        }
    }

    /* renamed from: a */
    public final void m36787a(View view, float f, int i) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (f > 0.0f && i != 0) {
            int i2 = (((int) ((((-16777216) & i) >>> 24) * f)) << 24) | (i & 16777215);
            if (layoutParams.f5799e == null) {
                layoutParams.f5799e = new Paint();
            }
            layoutParams.f5799e.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_OVER));
            if (view.getLayerType() != 2) {
                view.setLayerType(2, layoutParams.f5799e);
            }
            m36779d(view);
        } else if (view.getLayerType() != 0) {
            Paint paint = layoutParams.f5799e;
            if (paint != null) {
                paint.setColorFilter(null);
            }
            DisableLayerRunnable disableLayerRunnable = new DisableLayerRunnable(view);
            this.f5789t.add(disableLayerRunnable);
            ViewCompat.m39631a(this, disableLayerRunnable);
        }
    }

    /* renamed from: f */
    public void m36776f() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 4) {
                childAt.setVisibility(0);
            }
        }
    }

    /* renamed from: a */
    public boolean m36790a(float f, int i) {
        int i2;
        if (!this.f5775f) {
            return false;
        }
        boolean b = m36785b();
        LayoutParams layoutParams = (LayoutParams) this.f5776g.getLayoutParams();
        if (b) {
            i2 = (int) (getWidth() - (((getPaddingRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin) + (f * this.f5779j)) + this.f5776g.getWidth()));
        } else {
            i2 = (int) (getPaddingLeft() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + (f * this.f5779j));
        }
        ViewDragHelper viewDragHelper = this.f5785p;
        View view = this.f5776g;
        if (!viewDragHelper.m39067b(view, i2, view.getTop())) {
            return false;
        }
        m36776f();
        ViewCompat.m39662O(this);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0023  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m36791a(float r10) {
        /*
            r9 = this;
            boolean r0 = r9.m36785b()
            android.view.View r1 = r9.f5776g
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams r1 = (androidx.slidingpanelayout.widget.SlidingPaneLayout.LayoutParams) r1
            boolean r2 = r1.f5798d
            r3 = 0
            if (r2 == 0) goto L1c
            if (r0 == 0) goto L16
            int r1 = r1.rightMargin
            goto L18
        L16:
            int r1 = r1.leftMargin
        L18:
            if (r1 > 0) goto L1c
            r1 = 1
            goto L1d
        L1c:
            r1 = 0
        L1d:
            int r2 = r9.getChildCount()
        L21:
            if (r3 >= r2) goto L5b
            android.view.View r4 = r9.getChildAt(r3)
            android.view.View r5 = r9.f5776g
            if (r4 != r5) goto L2c
            goto L58
        L2c:
            float r5 = r9.f5778i
            r6 = 1065353216(0x3f800000, float:1.0)
            float r5 = r6 - r5
            int r7 = r9.f5781l
            float r8 = (float) r7
            float r5 = r5 * r8
            int r5 = (int) r5
            r9.f5778i = r10
            float r8 = r6 - r10
            float r7 = (float) r7
            float r8 = r8 * r7
            int r7 = (int) r8
            int r5 = r5 - r7
            if (r0 == 0) goto L44
            int r5 = -r5
        L44:
            r4.offsetLeftAndRight(r5)
            if (r1 == 0) goto L58
            if (r0 == 0) goto L4f
            float r5 = r9.f5778i
            float r5 = r5 - r6
            goto L53
        L4f:
            float r5 = r9.f5778i
            float r5 = r6 - r5
        L53:
            int r6 = r9.f5771b
            r9.m36787a(r4, r5, r6)
        L58:
            int r3 = r3 + 1
            goto L21
        L5b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.slidingpanelayout.widget.SlidingPaneLayout.m36791a(float):void");
    }
}
