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
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.core.view.ViewCompat;
import androidx.customview.a.c;
import androidx.customview.view.AbsSavedState;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import tv.danmaku.ijk.media.player.h;

/* loaded from: classes.dex */
public class SlidingPaneLayout extends ViewGroup {
    private static final String L0 = "SlidingPaneLayout";
    private static final int M0 = 32;
    private static final int N0 = -858993460;
    private static final int O0 = 400;
    private float A0;
    private float B0;
    private d C0;
    final androidx.customview.a.c D0;
    boolean E0;
    private boolean F0;
    private final Rect G0;
    final ArrayList<b> H0;
    private Method I0;
    private Field J0;
    private boolean K0;
    private int o0;
    private int p0;
    private Drawable q0;
    private Drawable r0;
    private final int s0;
    private boolean t0;
    View u0;
    float v0;
    private float w0;
    int x0;
    boolean y0;
    private int z0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        boolean o0;

        /* loaded from: classes.dex */
        static class a implements Parcelable.ClassLoaderCreator<SavedState> {
            a() {
            }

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
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.o0 ? 1 : 0);
        }

        SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.o0 = parcel.readInt() != 0;
        }
    }

    /* loaded from: classes.dex */
    class a extends androidx.core.view.a {

        /* renamed from: a  reason: collision with root package name */
        private final Rect f1948a = new Rect();

        a() {
        }

        public boolean a(View view) {
            return SlidingPaneLayout.this.e(view);
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            accessibilityEvent.setClassName(SlidingPaneLayout.class.getName());
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityNodeInfo(View view, androidx.core.view.o0.d dVar) {
            androidx.core.view.o0.d a2 = androidx.core.view.o0.d.a(dVar);
            super.onInitializeAccessibilityNodeInfo(view, a2);
            a(dVar, a2);
            a2.e0();
            dVar.a((CharSequence) SlidingPaneLayout.class.getName());
            dVar.f(view);
            ViewParent K = ViewCompat.K(view);
            if (K instanceof View) {
                dVar.e((View) K);
            }
            int childCount = SlidingPaneLayout.this.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = SlidingPaneLayout.this.getChildAt(i);
                if (!a(childAt) && childAt.getVisibility() == 0) {
                    ViewCompat.l(childAt, 1);
                    dVar.a(childAt);
                }
            }
        }

        @Override // androidx.core.view.a
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            if (!a(view)) {
                return super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
            }
            return false;
        }

        private void a(androidx.core.view.o0.d dVar, androidx.core.view.o0.d dVar2) {
            Rect rect = this.f1948a;
            dVar2.a(rect);
            dVar.c(rect);
            dVar2.b(rect);
            dVar.d(rect);
            dVar.w(dVar2.d0());
            dVar.e(dVar2.t());
            dVar.a(dVar2.e());
            dVar.b(dVar2.h());
            dVar.j(dVar2.Q());
            dVar.e(dVar2.L());
            dVar.k(dVar2.R());
            dVar.l(dVar2.S());
            dVar.a(dVar2.I());
            dVar.t(dVar2.a0());
            dVar.o(dVar2.V());
            dVar.a(dVar2.c());
            dVar.j(dVar2.s());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class b implements Runnable {
        final View o0;

        b(View view) {
            this.o0 = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.o0.getParent() == SlidingPaneLayout.this) {
                this.o0.setLayerType(0, null);
                SlidingPaneLayout.this.d(this.o0);
            }
            SlidingPaneLayout.this.H0.remove(this);
        }
    }

    /* loaded from: classes.dex */
    private class c extends c.AbstractC0039c {
        c() {
        }

        @Override // androidx.customview.a.c.AbstractC0039c
        public void a(View view, int i) {
            SlidingPaneLayout.this.g();
        }

        @Override // androidx.customview.a.c.AbstractC0039c
        public boolean b(View view, int i) {
            if (SlidingPaneLayout.this.y0) {
                return false;
            }
            return ((LayoutParams) view.getLayoutParams()).f1945b;
        }

        @Override // androidx.customview.a.c.AbstractC0039c
        public void c(int i) {
            if (SlidingPaneLayout.this.D0.h() == 0) {
                SlidingPaneLayout slidingPaneLayout = SlidingPaneLayout.this;
                if (slidingPaneLayout.v0 == 0.0f) {
                    slidingPaneLayout.f(slidingPaneLayout.u0);
                    SlidingPaneLayout slidingPaneLayout2 = SlidingPaneLayout.this;
                    slidingPaneLayout2.a(slidingPaneLayout2.u0);
                    SlidingPaneLayout.this.E0 = false;
                    return;
                }
                slidingPaneLayout.b(slidingPaneLayout.u0);
                SlidingPaneLayout.this.E0 = true;
            }
        }

        @Override // androidx.customview.a.c.AbstractC0039c
        public void a(View view, int i, int i2, int i3, int i4) {
            SlidingPaneLayout.this.a(i);
            SlidingPaneLayout.this.invalidate();
        }

        @Override // androidx.customview.a.c.AbstractC0039c
        public int b(View view, int i, int i2) {
            return view.getTop();
        }

        @Override // androidx.customview.a.c.AbstractC0039c
        public void a(View view, float f, float f2) {
            int i;
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            if (SlidingPaneLayout.this.c()) {
                int paddingRight = SlidingPaneLayout.this.getPaddingRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                if (f < 0.0f || (f == 0.0f && SlidingPaneLayout.this.v0 > 0.5f)) {
                    paddingRight += SlidingPaneLayout.this.x0;
                }
                i = (SlidingPaneLayout.this.getWidth() - paddingRight) - SlidingPaneLayout.this.u0.getWidth();
            } else {
                i = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + SlidingPaneLayout.this.getPaddingLeft();
                int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                if (i2 > 0 || (i2 == 0 && SlidingPaneLayout.this.v0 > 0.5f)) {
                    i += SlidingPaneLayout.this.x0;
                }
            }
            SlidingPaneLayout.this.D0.e(i, view.getTop());
            SlidingPaneLayout.this.invalidate();
        }

        @Override // androidx.customview.a.c.AbstractC0039c
        public int a(View view) {
            return SlidingPaneLayout.this.x0;
        }

        @Override // androidx.customview.a.c.AbstractC0039c
        public int a(View view, int i, int i2) {
            LayoutParams layoutParams = (LayoutParams) SlidingPaneLayout.this.u0.getLayoutParams();
            if (SlidingPaneLayout.this.c()) {
                int width = SlidingPaneLayout.this.getWidth() - ((SlidingPaneLayout.this.getPaddingRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin) + SlidingPaneLayout.this.u0.getWidth());
                return Math.max(Math.min(i, width), width - SlidingPaneLayout.this.x0);
            }
            int paddingLeft = SlidingPaneLayout.this.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
            return Math.min(Math.max(i, paddingLeft), SlidingPaneLayout.this.x0 + paddingLeft);
        }

        @Override // androidx.customview.a.c.AbstractC0039c
        public void a(int i, int i2) {
            SlidingPaneLayout slidingPaneLayout = SlidingPaneLayout.this;
            slidingPaneLayout.D0.a(slidingPaneLayout.u0, i2);
        }
    }

    /* loaded from: classes.dex */
    public interface d {
        void a(@NonNull View view);

        void a(@NonNull View view, float f);

        void b(@NonNull View view);
    }

    /* loaded from: classes.dex */
    public static class e implements d {
        @Override // androidx.slidingpanelayout.widget.SlidingPaneLayout.d
        public void a(View view) {
        }

        @Override // androidx.slidingpanelayout.widget.SlidingPaneLayout.d
        public void a(View view, float f) {
        }

        @Override // androidx.slidingpanelayout.widget.SlidingPaneLayout.d
        public void b(View view) {
        }
    }

    public SlidingPaneLayout(@NonNull Context context) {
        this(context, null);
    }

    void a(View view) {
        d dVar = this.C0;
        if (dVar != null) {
            dVar.b(view);
        }
        sendAccessibilityEvent(32);
    }

    void b(View view) {
        d dVar = this.C0;
        if (dVar != null) {
            dVar.a(view);
        }
        sendAccessibilityEvent(32);
    }

    void c(View view) {
        d dVar = this.C0;
        if (dVar != null) {
            dVar.a(view, this.v0);
        }
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof LayoutParams) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        if (!this.D0.a(true)) {
            return;
        }
        if (!this.t0) {
            this.D0.a();
        } else {
            ViewCompat.x0(this);
        }
    }

    public boolean d() {
        return !this.t0 || this.v0 == 1.0f;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        Drawable drawable;
        int i;
        int i2;
        super.draw(canvas);
        if (c()) {
            drawable = this.r0;
        } else {
            drawable = this.q0;
        }
        View childAt = getChildCount() > 1 ? getChildAt(1) : null;
        if (childAt != null && drawable != null) {
            int top2 = childAt.getTop();
            int bottom = childAt.getBottom();
            int intrinsicWidth = drawable.getIntrinsicWidth();
            if (c()) {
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

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int save = canvas.save();
        if (this.t0 && !layoutParams.f1945b && this.u0 != null) {
            canvas.getClipBounds(this.G0);
            if (c()) {
                Rect rect = this.G0;
                rect.left = Math.max(rect.left, this.u0.getRight());
            } else {
                Rect rect2 = this.G0;
                rect2.right = Math.min(rect2.right, this.u0.getLeft());
            }
            canvas.clipRect(this.G0);
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(save);
        return drawChild;
    }

    public boolean e() {
        return this.t0;
    }

    void f(View view) {
        int i;
        int i2;
        int i3;
        int i4;
        View childAt;
        View view2 = view;
        boolean c2 = c();
        int width = c2 ? getWidth() - getPaddingRight() : getPaddingLeft();
        int paddingLeft = c2 ? getPaddingLeft() : getWidth() - getPaddingRight();
        int paddingTop = getPaddingTop();
        int height = getHeight() - getPaddingBottom();
        if (view2 == null || !g(view)) {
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
        int i5 = 0;
        while (i5 < childCount && (childAt = getChildAt(i5)) != view2) {
            if (childAt.getVisibility() == 8) {
                c2 = c2;
            } else {
                c2 = c2;
                childAt.setVisibility((Math.max(c2 ? paddingLeft : width, childAt.getLeft()) < i4 || Math.max(paddingTop, childAt.getTop()) < i2 || Math.min(c2 ? width : paddingLeft, childAt.getRight()) > i3 || Math.min(height, childAt.getBottom()) > i) ? 0 : 4);
            }
            i5++;
            view2 = view;
        }
    }

    void g() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 4) {
                childAt.setVisibility(0);
            }
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams();
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    @ColorInt
    public int getCoveredFadeColor() {
        return this.p0;
    }

    @Px
    public int getParallaxDistance() {
        return this.z0;
    }

    @ColorInt
    public int getSliderFadeColor() {
        return this.o0;
    }

    @Deprecated
    public void h() {
        b();
    }

    @Deprecated
    public void i() {
        f();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.F0 = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.F0 = true;
        int size = this.H0.size();
        for (int i = 0; i < size; i++) {
            this.H0.get(i).run();
        }
        this.H0.clear();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        View childAt;
        int actionMasked = motionEvent.getActionMasked();
        if (!this.t0 && actionMasked == 0 && getChildCount() > 1 && (childAt = getChildAt(1)) != null) {
            this.E0 = !this.D0.a(childAt, (int) motionEvent.getX(), (int) motionEvent.getY());
        }
        if (!this.t0 || (this.y0 && actionMasked != 0)) {
            this.D0.b();
            return super.onInterceptTouchEvent(motionEvent);
        } else if (actionMasked == 3 || actionMasked == 1) {
            this.D0.b();
            return false;
        } else {
            if (actionMasked == 0) {
                this.y0 = false;
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                this.A0 = x;
                this.B0 = y;
                if (this.D0.a(this.u0, (int) x, (int) y) && e(this.u0)) {
                    z = true;
                    return this.D0.b(motionEvent) || z;
                }
            } else if (actionMasked == 2) {
                float x2 = motionEvent.getX();
                float y2 = motionEvent.getY();
                float abs = Math.abs(x2 - this.A0);
                float abs2 = Math.abs(y2 - this.B0);
                if (abs > this.D0.g() && abs2 > abs) {
                    this.D0.b();
                    this.y0 = true;
                    return false;
                }
            }
            z = false;
            if (this.D0.b(motionEvent)) {
                return true;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean c2 = c();
        if (c2) {
            this.D0.e(2);
        } else {
            this.D0.e(1);
        }
        int i10 = i3 - i;
        int paddingRight = c2 ? getPaddingRight() : getPaddingLeft();
        int paddingLeft = c2 ? getPaddingLeft() : getPaddingRight();
        int paddingTop = getPaddingTop();
        int childCount = getChildCount();
        if (this.F0) {
            this.v0 = (!this.t0 || !this.E0) ? 0.0f : 1.0f;
        }
        int i11 = paddingRight;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                if (layoutParams.f1945b) {
                    int i13 = i10 - paddingLeft;
                    int min = (Math.min(paddingRight, i13 - this.s0) - i11) - (((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin);
                    this.x0 = min;
                    int i14 = c2 ? ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin : ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                    layoutParams.f1946c = ((i11 + i14) + min) + (measuredWidth / 2) > i13;
                    int i15 = (int) (min * this.v0);
                    i6 = i14 + i15 + i11;
                    this.v0 = i15 / this.x0;
                    i5 = 0;
                } else if (!this.t0 || (i9 = this.z0) == 0) {
                    i6 = paddingRight;
                    i5 = 0;
                } else {
                    i5 = (int) ((1.0f - this.v0) * i9);
                    i6 = paddingRight;
                }
                if (c2) {
                    i7 = (i10 - i6) + i5;
                    i8 = i7 - measuredWidth;
                } else {
                    i8 = i6 - i5;
                    i7 = i8 + measuredWidth;
                }
                childAt.layout(i8, paddingTop, i7, childAt.getMeasuredHeight() + paddingTop);
                paddingRight += childAt.getWidth();
                i11 = i6;
            }
        }
        if (this.F0) {
            if (this.t0) {
                if (this.z0 != 0) {
                    a(this.v0);
                }
                if (((LayoutParams) this.u0.getLayoutParams()).f1946c) {
                    a(this.u0, this.v0, this.o0);
                }
            } else {
                for (int i16 = 0; i16 < childCount; i16++) {
                    a(getChildAt(i16), 0.0f, this.o0);
                }
            }
            f(this.u0);
        }
        this.F0 = false;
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
                size = h.i;
            }
        } else if (mode2 == 0) {
            if (!isInEditMode()) {
                throw new IllegalStateException("Height must not be UNSPECIFIED");
            } else if (mode2 == 0) {
                mode2 = Integer.MIN_VALUE;
                size2 = h.i;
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
            Log.e(L0, "onMeasure: More than two child views are not supported.");
        }
        this.u0 = null;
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
                layoutParams.f1946c = z;
            } else {
                float f2 = layoutParams.f1944a;
                if (f2 > 0.0f) {
                    f += f2;
                    if (((ViewGroup.MarginLayoutParams) layoutParams).width == 0) {
                    }
                }
                int i13 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                if (((ViewGroup.MarginLayoutParams) layoutParams).width == -2) {
                    i9 = View.MeasureSpec.makeMeasureSpec(paddingLeft - i13, Integer.MIN_VALUE);
                } else if (((ViewGroup.MarginLayoutParams) layoutParams).width == -1) {
                    i9 = View.MeasureSpec.makeMeasureSpec(paddingLeft - i13, 1073741824);
                } else {
                    i9 = View.MeasureSpec.makeMeasureSpec(((ViewGroup.MarginLayoutParams) layoutParams).width, 1073741824);
                }
                if (((ViewGroup.MarginLayoutParams) layoutParams).height == -2) {
                    i10 = View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE);
                } else if (((ViewGroup.MarginLayoutParams) layoutParams).height == -1) {
                    i10 = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
                } else {
                    i10 = View.MeasureSpec.makeMeasureSpec(((ViewGroup.MarginLayoutParams) layoutParams).height, 1073741824);
                }
                childAt.measure(i9, i10);
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                if (mode2 == Integer.MIN_VALUE && measuredHeight > i4) {
                    i4 = Math.min(measuredHeight, i3);
                }
                i11 -= measuredWidth;
                boolean z3 = i11 < 0;
                layoutParams.f1945b = z3;
                z2 = z3 | z2;
                if (layoutParams.f1945b) {
                    this.u0 = childAt;
                }
            }
            i12++;
            z = false;
        }
        if (z2 || f > 0.0f) {
            int i14 = paddingLeft - this.s0;
            int i15 = 0;
            while (i15 < childCount) {
                View childAt2 = getChildAt(i15);
                if (childAt2.getVisibility() != i5) {
                    LayoutParams layoutParams2 = (LayoutParams) childAt2.getLayoutParams();
                    if (childAt2.getVisibility() != i5) {
                        boolean z4 = ((ViewGroup.MarginLayoutParams) layoutParams2).width == 0 && layoutParams2.f1944a > 0.0f;
                        int measuredWidth2 = z4 ? 0 : childAt2.getMeasuredWidth();
                        if (!z2 || childAt2 == this.u0) {
                            if (layoutParams2.f1944a > 0.0f) {
                                if (((ViewGroup.MarginLayoutParams) layoutParams2).width != 0) {
                                    i6 = View.MeasureSpec.makeMeasureSpec(childAt2.getMeasuredHeight(), 1073741824);
                                } else if (((ViewGroup.MarginLayoutParams) layoutParams2).height == -2) {
                                    i6 = View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE);
                                } else if (((ViewGroup.MarginLayoutParams) layoutParams2).height == -1) {
                                    i6 = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
                                } else {
                                    i6 = View.MeasureSpec.makeMeasureSpec(((ViewGroup.MarginLayoutParams) layoutParams2).height, 1073741824);
                                }
                                if (z2) {
                                    int i16 = paddingLeft - (((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin);
                                    i14 = i14;
                                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16, 1073741824);
                                    if (measuredWidth2 != i16) {
                                        childAt2.measure(makeMeasureSpec, i6);
                                    }
                                    i15++;
                                    i5 = 8;
                                } else {
                                    i14 = i14;
                                    childAt2.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth2 + ((int) ((layoutParams2.f1944a * Math.max(0, i11)) / f)), 1073741824), i6);
                                    i15++;
                                    i5 = 8;
                                }
                            }
                        } else if (((ViewGroup.MarginLayoutParams) layoutParams2).width < 0 && (measuredWidth2 > i14 || layoutParams2.f1944a > 0.0f)) {
                            if (!z4) {
                                i7 = 1073741824;
                                i8 = View.MeasureSpec.makeMeasureSpec(childAt2.getMeasuredHeight(), 1073741824);
                            } else if (((ViewGroup.MarginLayoutParams) layoutParams2).height == -2) {
                                i8 = View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE);
                                i7 = 1073741824;
                            } else if (((ViewGroup.MarginLayoutParams) layoutParams2).height == -1) {
                                i7 = 1073741824;
                                i8 = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
                            } else {
                                i7 = 1073741824;
                                i8 = View.MeasureSpec.makeMeasureSpec(((ViewGroup.MarginLayoutParams) layoutParams2).height, 1073741824);
                            }
                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(i14, i7), i8);
                        }
                    }
                }
                i14 = i14;
                i15++;
                i5 = 8;
            }
        }
        setMeasuredDimension(size, i4 + getPaddingTop() + getPaddingBottom());
        this.t0 = z2;
        if (this.D0.h() != 0 && !z2) {
            this.D0.a();
        }
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        if (savedState.o0) {
            f();
        } else {
            b();
        }
        this.E0 = savedState.o0;
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.o0 = e() ? d() : this.E0;
        return savedState;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            this.F0 = true;
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.t0) {
            return super.onTouchEvent(motionEvent);
        }
        this.D0.a(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            this.A0 = x;
            this.B0 = y;
        } else if (actionMasked == 1 && e(this.u0)) {
            float x2 = motionEvent.getX();
            float y2 = motionEvent.getY();
            float f = x2 - this.A0;
            float f2 = y2 - this.B0;
            int g = this.D0.g();
            if ((f * f) + (f2 * f2) < g * g && this.D0.a(this.u0, (int) x2, (int) y2)) {
                a(this.u0, 0);
            }
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        super.requestChildFocus(view, view2);
        if (!isInTouchMode() && !this.t0) {
            this.E0 = view == this.u0;
        }
    }

    public void setCoveredFadeColor(@ColorInt int i) {
        this.p0 = i;
    }

    public void setPanelSlideListener(@Nullable d dVar) {
        this.C0 = dVar;
    }

    public void setParallaxDistance(@Px int i) {
        this.z0 = i;
        requestLayout();
    }

    @Deprecated
    public void setShadowDrawable(Drawable drawable) {
        setShadowDrawableLeft(drawable);
    }

    public void setShadowDrawableLeft(@Nullable Drawable drawable) {
        this.q0 = drawable;
    }

    public void setShadowDrawableRight(@Nullable Drawable drawable) {
        this.r0 = drawable;
    }

    @Deprecated
    public void setShadowResource(@DrawableRes int i) {
        setShadowDrawable(getResources().getDrawable(i));
    }

    public void setShadowResourceLeft(int i) {
        setShadowDrawableLeft(androidx.core.content.c.c(getContext(), i));
    }

    public void setShadowResourceRight(int i) {
        setShadowDrawableRight(androidx.core.content.c.c(getContext(), i));
    }

    public void setSliderFadeColor(@ColorInt int i) {
        this.o0 = i;
    }

    /* loaded from: classes.dex */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        private static final int[] e = {16843137};

        /* renamed from: a  reason: collision with root package name */
        public float f1944a;

        /* renamed from: b  reason: collision with root package name */
        boolean f1945b;

        /* renamed from: c  reason: collision with root package name */
        boolean f1946c;

        /* renamed from: d  reason: collision with root package name */
        Paint f1947d;

        public LayoutParams() {
            super(-1, -1);
            this.f1944a = 0.0f;
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.f1944a = 0.0f;
        }

        public LayoutParams(@NonNull ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1944a = 0.0f;
        }

        public LayoutParams(@NonNull ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f1944a = 0.0f;
        }

        public LayoutParams(@NonNull LayoutParams layoutParams) {
            super((ViewGroup.MarginLayoutParams) layoutParams);
            this.f1944a = 0.0f;
            this.f1944a = layoutParams.f1944a;
        }

        public LayoutParams(@NonNull Context context, @Nullable AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f1944a = 0.0f;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, e);
            this.f1944a = obtainStyledAttributes.getFloat(0, 0.0f);
            obtainStyledAttributes.recycle();
        }
    }

    public SlidingPaneLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    void d(View view) {
        Field field;
        int i = Build.VERSION.SDK_INT;
        if (i >= 17) {
            ViewCompat.a(view, ((LayoutParams) view.getLayoutParams()).f1947d);
            return;
        }
        if (i >= 16) {
            if (!this.K0) {
                try {
                    this.I0 = View.class.getDeclaredMethod("getDisplayList", null);
                } catch (NoSuchMethodException e2) {
                    Log.e(L0, "Couldn't fetch getDisplayList method; dimming won't work right.", e2);
                }
                try {
                    this.J0 = View.class.getDeclaredField("mRecreateDisplayList");
                    this.J0.setAccessible(true);
                } catch (NoSuchFieldException e3) {
                    Log.e(L0, "Couldn't fetch mRecreateDisplayList field; dimming will be slow.", e3);
                }
                this.K0 = true;
            }
            if (this.I0 == null || (field = this.J0) == null) {
                view.invalidate();
                return;
            }
            try {
                field.setBoolean(view, true);
                this.I0.invoke(view, null);
            } catch (Exception e4) {
                Log.e(L0, "Error refreshing display list state", e4);
            }
        }
        ViewCompat.a(this, view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
    }

    boolean e(View view) {
        if (view == null) {
            return false;
        }
        return this.t0 && ((LayoutParams) view.getLayoutParams()).f1946c && this.v0 > 0.0f;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public SlidingPaneLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.o0 = N0;
        this.F0 = true;
        this.G0 = new Rect();
        this.H0 = new ArrayList<>();
        float f = context.getResources().getDisplayMetrics().density;
        this.s0 = (int) ((32.0f * f) + 0.5f);
        setWillNotDraw(false);
        ViewCompat.a(this, new a());
        ViewCompat.l((View) this, 1);
        this.D0 = androidx.customview.a.c.a(this, 0.5f, new c());
        this.D0.a(f * 400.0f);
    }

    boolean c() {
        return ViewCompat.y(this) == 1;
    }

    private boolean a(View view, int i) {
        if (!this.F0 && !a(0.0f, i)) {
            return false;
        }
        this.E0 = false;
        return true;
    }

    private boolean b(View view, int i) {
        if (!this.F0 && !a(1.0f, i)) {
            return false;
        }
        this.E0 = true;
        return true;
    }

    private static boolean g(View view) {
        Drawable background;
        if (view.isOpaque()) {
            return true;
        }
        return Build.VERSION.SDK_INT < 18 && (background = view.getBackground()) != null && background.getOpacity() == -1;
    }

    @Deprecated
    public boolean a() {
        return this.t0;
    }

    public boolean b() {
        return a(this.u0, 0);
    }

    void a(int i) {
        if (this.u0 == null) {
            this.v0 = 0.0f;
            return;
        }
        boolean c2 = c();
        LayoutParams layoutParams = (LayoutParams) this.u0.getLayoutParams();
        int width = this.u0.getWidth();
        if (c2) {
            i = (getWidth() - i) - width;
        }
        this.v0 = (i - ((c2 ? getPaddingRight() : getPaddingLeft()) + (c2 ? ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin : ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin))) / this.x0;
        if (this.z0 != 0) {
            a(this.v0);
        }
        if (layoutParams.f1946c) {
            a(this.u0, this.v0, this.o0);
        }
        c(this.u0);
    }

    private void a(View view, float f, int i) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (f > 0.0f && i != 0) {
            int i2 = (((int) ((((-16777216) & i) >>> 24) * f)) << 24) | (i & ViewCompat.s);
            if (layoutParams.f1947d == null) {
                layoutParams.f1947d = new Paint();
            }
            layoutParams.f1947d.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_OVER));
            if (view.getLayerType() != 2) {
                view.setLayerType(2, layoutParams.f1947d);
            }
            d(view);
        } else if (view.getLayerType() != 0) {
            Paint paint = layoutParams.f1947d;
            if (paint != null) {
                paint.setColorFilter(null);
            }
            b bVar = new b(view);
            this.H0.add(bVar);
            ViewCompat.a(this, bVar);
        }
    }

    public boolean f() {
        return b(this.u0, 0);
    }

    boolean a(float f, int i) {
        int i2;
        if (!this.t0) {
            return false;
        }
        boolean c2 = c();
        LayoutParams layoutParams = (LayoutParams) this.u0.getLayoutParams();
        if (c2) {
            i2 = (int) (getWidth() - (((getPaddingRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin) + (f * this.x0)) + this.u0.getWidth()));
        } else {
            i2 = (int) (getPaddingLeft() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + (f * this.x0));
        }
        androidx.customview.a.c cVar = this.D0;
        View view = this.u0;
        if (!cVar.b(view, i2, view.getTop())) {
            return false;
        }
        g();
        ViewCompat.x0(this);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a(float r10) {
        /*
            r9 = this;
            boolean r0 = r9.c()
            android.view.View r1 = r9.u0
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            androidx.slidingpanelayout.widget.SlidingPaneLayout$LayoutParams r1 = (androidx.slidingpanelayout.widget.SlidingPaneLayout.LayoutParams) r1
            boolean r2 = r1.f1946c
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
            if (r3 >= r2) goto L_0x0059
            android.view.View r4 = r9.getChildAt(r3)
            android.view.View r5 = r9.u0
            if (r4 != r5) goto L_0x002c
            goto L_0x0056
        L_0x002c:
            float r5 = r9.w0
            r6 = 1065353216(0x3f800000, float:1.0)
            float r5 = r6 - r5
            int r7 = r9.z0
            float r8 = (float) r7
            float r5 = r5 * r8
            int r5 = (int) r5
            r9.w0 = r10
            float r8 = r6 - r10
            float r7 = (float) r7
            float r8 = r8 * r7
            int r7 = (int) r8
            int r5 = r5 - r7
            if (r0 == 0) goto L_0x0044
            int r5 = -r5
        L_0x0044:
            r4.offsetLeftAndRight(r5)
            if (r1 == 0) goto L_0x0056
            float r5 = r9.w0
            if (r0 == 0) goto L_0x004f
            float r5 = r5 - r6
            goto L_0x0051
        L_0x004f:
            float r5 = r6 - r5
        L_0x0051:
            int r6 = r9.p0
            r9.a(r4, r5, r6)
        L_0x0056:
            int r3 = r3 + 1
            goto L_0x0021
        L_0x0059:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.slidingpanelayout.widget.SlidingPaneLayout.a(float):void");
    }

    protected boolean a(View view, boolean z, int i, int i2, int i3) {
        int i4;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i5 = i2 + scrollX;
                if (i5 >= childAt.getLeft() && i5 < childAt.getRight() && (i4 = i3 + scrollY) >= childAt.getTop() && i4 < childAt.getBottom() && a(childAt, true, i, i5 - childAt.getLeft(), i4 - childAt.getTop())) {
                    return true;
                }
            }
        }
        if (z) {
            if (view.canScrollHorizontally(c() ? i : -i)) {
                return true;
            }
        }
        return false;
    }
}
