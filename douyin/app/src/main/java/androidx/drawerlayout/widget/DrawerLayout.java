package androidx.drawerlayout.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;
import androidx.core.view.h;
import androidx.core.view.o0.d;
import androidx.customview.a.c;
import androidx.customview.view.AbsSavedState;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class DrawerLayout extends ViewGroup {
    private static final String Z0 = "DrawerLayout";
    public static final int b1 = 0;
    public static final int c1 = 1;
    public static final int d1 = 2;
    public static final int e1 = 0;
    public static final int f1 = 1;
    public static final int g1 = 2;
    public static final int h1 = 3;
    private static final int i1 = 64;
    private static final int j1 = 10;
    private static final int k1 = -1728053248;
    private static final int l1 = 160;
    private static final int m1 = 400;
    private static final boolean n1 = false;
    private static final boolean o1 = true;
    private static final float p1 = 1.0f;
    static final boolean r1;
    private static final boolean s1;
    private boolean A0;
    private int B0;
    private int C0;
    private int D0;
    private int E0;
    private boolean F0;
    private boolean G0;
    @Nullable
    private d H0;
    private List<d> I0;
    private float J0;
    private float K0;
    private Drawable L0;
    private Drawable M0;
    private Drawable N0;
    private CharSequence O0;
    private CharSequence P0;
    private Object Q0;
    private boolean R0;
    private Drawable S0;
    private Drawable T0;
    private Drawable U0;
    private Drawable V0;
    private final ArrayList<View> W0;
    private Rect X0;
    private Matrix Y0;
    private final c o0;
    private float p0;
    private int q0;
    private int r0;
    private float s0;
    private Paint t0;
    private final androidx.customview.a.c u0;
    private final androidx.customview.a.c v0;
    private final f w0;
    private final f x0;
    private int y0;
    private boolean z0;
    private static final int[] a1 = {16843828};
    static final int[] q1 = {16842931};

    /* loaded from: classes.dex */
    class a implements View.OnApplyWindowInsetsListener {
        a() {
        }

        @Override // android.view.View.OnApplyWindowInsetsListener
        public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
            ((DrawerLayout) view).a(windowInsets, windowInsets.getSystemWindowInsetTop() > 0);
            return windowInsets.consumeSystemWindowInsets();
        }
    }

    /* loaded from: classes.dex */
    static final class c extends androidx.core.view.a {
        c() {
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityNodeInfo(View view, androidx.core.view.o0.d dVar) {
            super.onInitializeAccessibilityNodeInfo(view, dVar);
            if (!DrawerLayout.m(view)) {
                dVar.e((View) null);
            }
        }
    }

    /* loaded from: classes.dex */
    public interface d {
        void a(int i);

        void a(@NonNull View view);

        void a(@NonNull View view, float f);

        void b(@NonNull View view);
    }

    /* loaded from: classes.dex */
    public static abstract class e implements d {
        @Override // androidx.drawerlayout.widget.DrawerLayout.d
        public void a(int i) {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.d
        public void a(View view) {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.d
        public void a(View view, float f) {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.d
        public void b(View view) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class f extends c.AbstractC0039c {

        /* renamed from: a  reason: collision with root package name */
        private final int f1247a;

        /* renamed from: b  reason: collision with root package name */
        private androidx.customview.a.c f1248b;

        /* renamed from: c  reason: collision with root package name */
        private final Runnable f1249c = new a();

        /* loaded from: classes.dex */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                f.this.a();
            }
        }

        f(int i) {
            this.f1247a = i;
        }

        public void a(androidx.customview.a.c cVar) {
            this.f1248b = cVar;
        }

        public void b() {
            DrawerLayout.this.removeCallbacks(this.f1249c);
        }

        @Override // androidx.customview.a.c.AbstractC0039c
        public boolean b(int i) {
            return false;
        }

        @Override // androidx.customview.a.c.AbstractC0039c
        public void c(int i) {
            DrawerLayout.this.a(this.f1247a, i, this.f1248b.d());
        }

        private void c() {
            int i = 3;
            if (this.f1247a == 3) {
                i = 5;
            }
            View b2 = DrawerLayout.this.b(i);
            if (b2 != null) {
                DrawerLayout.this.a(b2);
            }
        }

        @Override // androidx.customview.a.c.AbstractC0039c
        public void a(View view, int i, int i2, int i3, int i4) {
            int width = view.getWidth();
            float width2 = (DrawerLayout.this.a(view, 3) ? i + width : DrawerLayout.this.getWidth() - i) / width;
            DrawerLayout.this.c(view, width2);
            view.setVisibility(width2 == 0.0f ? 4 : 0);
            DrawerLayout.this.invalidate();
        }

        @Override // androidx.customview.a.c.AbstractC0039c
        public boolean b(View view, int i) {
            return DrawerLayout.this.i(view) && DrawerLayout.this.a(view, this.f1247a) && DrawerLayout.this.d(view) == 0;
        }

        @Override // androidx.customview.a.c.AbstractC0039c
        public void b(int i, int i2) {
            DrawerLayout.this.postDelayed(this.f1249c, 160L);
        }

        @Override // androidx.customview.a.c.AbstractC0039c
        public int b(View view, int i, int i2) {
            return view.getTop();
        }

        @Override // androidx.customview.a.c.AbstractC0039c
        public void a(View view, int i) {
            ((LayoutParams) view.getLayoutParams()).f1242c = false;
            c();
        }

        @Override // androidx.customview.a.c.AbstractC0039c
        public void a(View view, float f, float f2) {
            int i;
            float f3 = DrawerLayout.this.f(view);
            int width = view.getWidth();
            if (DrawerLayout.this.a(view, 3)) {
                int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
                i = (i2 > 0 || (i2 == 0 && f3 > 0.5f)) ? 0 : -width;
            } else {
                i = DrawerLayout.this.getWidth();
                if (f < 0.0f || (f == 0.0f && f3 > 0.5f)) {
                    i -= width;
                }
            }
            this.f1248b.e(i, view.getTop());
            DrawerLayout.this.invalidate();
        }

        void a() {
            View view;
            int i;
            int e = this.f1248b.e();
            int i2 = 0;
            boolean z = this.f1247a == 3;
            if (z) {
                view = DrawerLayout.this.b(3);
                if (view != null) {
                    i2 = -view.getWidth();
                }
                i = i2 + e;
            } else {
                view = DrawerLayout.this.b(5);
                i = DrawerLayout.this.getWidth() - e;
            }
            if (view == null) {
                return;
            }
            if (((z && view.getLeft() < i) || (!z && view.getLeft() > i)) && DrawerLayout.this.d(view) == 0) {
                this.f1248b.b(view, i, view.getTop());
                ((LayoutParams) view.getLayoutParams()).f1242c = true;
                DrawerLayout.this.invalidate();
                c();
                DrawerLayout.this.a();
            }
        }

        @Override // androidx.customview.a.c.AbstractC0039c
        public void a(int i, int i2) {
            View view;
            if ((i & 1) == 1) {
                view = DrawerLayout.this.b(3);
            } else {
                view = DrawerLayout.this.b(5);
            }
            if (view != null && DrawerLayout.this.d(view) == 0) {
                this.f1248b.a(view, i2);
            }
        }

        @Override // androidx.customview.a.c.AbstractC0039c
        public int a(View view) {
            if (DrawerLayout.this.i(view)) {
                return view.getWidth();
            }
            return 0;
        }

        @Override // androidx.customview.a.c.AbstractC0039c
        public int a(View view, int i, int i2) {
            if (DrawerLayout.this.a(view, 3)) {
                return Math.max(-view.getWidth(), Math.min(i, 0));
            }
            int width = DrawerLayout.this.getWidth();
            return Math.max(width - view.getWidth(), Math.min(i, width));
        }
    }

    static {
        boolean z = true;
        r1 = Build.VERSION.SDK_INT >= 19;
        if (Build.VERSION.SDK_INT < 21) {
            z = false;
        }
        s1 = z;
    }

    public DrawerLayout(@NonNull Context context) {
        this(context, null);
    }

    private Drawable g() {
        int y = ViewCompat.y(this);
        if (y == 0) {
            Drawable drawable = this.S0;
            if (drawable != null) {
                b(drawable, y);
                return this.S0;
            }
        } else {
            Drawable drawable2 = this.T0;
            if (drawable2 != null) {
                b(drawable2, y);
                return this.T0;
            }
        }
        return this.U0;
    }

    static String h(int i) {
        return (i & 3) == 3 ? "LEFT" : (i & 5) == 5 ? "RIGHT" : Integer.toHexString(i);
    }

    private void i() {
        if (!s1) {
            this.M0 = g();
            this.N0 = h();
        }
    }

    private static boolean l(View view) {
        Drawable background = view.getBackground();
        return background != null && background.getOpacity() == -1;
    }

    static boolean m(View view) {
        return (ViewCompat.u(view) == 4 || ViewCompat.u(view) == 2) ? false : true;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void a(Object obj, boolean z) {
        this.Q0 = obj;
        this.R0 = z;
        setWillNotDraw(!z && getBackground() == null);
        requestLayout();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        if (getDescendantFocusability() != 393216) {
            int childCount = getChildCount();
            boolean z = false;
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                if (!i(childAt)) {
                    this.W0.add(childAt);
                } else if (h(childAt)) {
                    childAt.addFocusables(arrayList, i, i2);
                    z = true;
                }
            }
            if (!z) {
                int size = this.W0.size();
                for (int i4 = 0; i4 < size; i4++) {
                    View view = this.W0.get(i4);
                    if (view.getVisibility() == 0) {
                        view.addFocusables(arrayList, i, i2);
                    }
                }
            }
            this.W0.clear();
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        if (c() != null || i(view)) {
            ViewCompat.l(view, 4);
        } else {
            ViewCompat.l(view, 1);
        }
        if (!r1) {
            ViewCompat.a(view, this.o0);
        }
    }

    public void b(@DrawableRes int i, int i2) {
        a(androidx.core.content.c.c(getContext(), i), i2);
    }

    public int c(int i) {
        int y = ViewCompat.y(this);
        if (i == 3) {
            int i2 = this.B0;
            if (i2 != 3) {
                return i2;
            }
            int i3 = y == 0 ? this.D0 : this.E0;
            if (i3 != 3) {
                return i3;
            }
            return 0;
        } else if (i == 5) {
            int i4 = this.C0;
            if (i4 != 3) {
                return i4;
            }
            int i5 = y == 0 ? this.E0 : this.D0;
            if (i5 != 3) {
                return i5;
            }
            return 0;
        } else if (i == 8388611) {
            int i6 = this.D0;
            if (i6 != 3) {
                return i6;
            }
            int i7 = y == 0 ? this.B0 : this.C0;
            if (i7 != 3) {
                return i7;
            }
            return 0;
        } else if (i != 8388613) {
            return 0;
        } else {
            int i8 = this.E0;
            if (i8 != 3) {
                return i8;
            }
            int i9 = y == 0 ? this.C0 : this.B0;
            if (i9 != 3) {
                return i9;
            }
            return 0;
        }
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof LayoutParams) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        int childCount = getChildCount();
        float f2 = 0.0f;
        for (int i = 0; i < childCount; i++) {
            f2 = Math.max(f2, ((LayoutParams) getChildAt(i).getLayoutParams()).f1241b);
        }
        this.s0 = f2;
        boolean a2 = this.u0.a(true);
        boolean a3 = this.v0.a(true);
        if (a2 || a3) {
            ViewCompat.x0(this);
        }
    }

    public int d(@NonNull View view) {
        if (i(view)) {
            return c(((LayoutParams) view.getLayoutParams()).f1240a);
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    @Override // android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        if ((motionEvent.getSource() & 2) == 0 || motionEvent.getAction() == 10 || this.s0 <= 0.0f) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        int childCount = getChildCount();
        if (childCount == 0) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        for (int i = childCount - 1; i >= 0; i--) {
            View childAt = getChildAt(i);
            if (a(x, y, childAt) && !g(childAt) && a(motionEvent, childAt)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j) {
        int i;
        int height = getHeight();
        boolean g = g(view);
        int width = getWidth();
        int save = canvas.save();
        int i2 = 0;
        if (g) {
            int childCount = getChildCount();
            i = width;
            int i3 = 0;
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = getChildAt(i4);
                if (childAt != view && childAt.getVisibility() == 0 && l(childAt) && i(childAt) && childAt.getHeight() >= height) {
                    if (a(childAt, 3)) {
                        int right = childAt.getRight();
                        if (right > i3) {
                            i3 = right;
                        }
                    } else {
                        int left = childAt.getLeft();
                        if (left < i) {
                            i = left;
                        }
                    }
                }
            }
            canvas.clipRect(i3, 0, i, getHeight());
            i2 = i3;
        } else {
            i = width;
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(save);
        float f2 = this.s0;
        if (f2 > 0.0f && g) {
            int i5 = this.r0;
            this.t0.setColor((i5 & ViewCompat.s) | (((int) ((((-16777216) & i5) >>> 24) * f2)) << 24));
            canvas.drawRect(i2, 0.0f, i, getHeight(), this.t0);
        } else if (this.M0 != null && a(view, 3)) {
            int intrinsicWidth = this.M0.getIntrinsicWidth();
            int right2 = view.getRight();
            float max = Math.max(0.0f, Math.min(right2 / this.u0.e(), 1.0f));
            this.M0.setBounds(right2, view.getTop(), intrinsicWidth + right2, view.getBottom());
            this.M0.setAlpha((int) (max * 255.0f));
            this.M0.draw(canvas);
        } else if (this.N0 != null && a(view, 5)) {
            int intrinsicWidth2 = this.N0.getIntrinsicWidth();
            int left2 = view.getLeft();
            float max2 = Math.max(0.0f, Math.min((getWidth() - left2) / this.v0.e(), 1.0f));
            this.N0.setBounds(left2 - intrinsicWidth2, view.getTop(), left2, view.getBottom());
            this.N0.setAlpha((int) (max2 * 255.0f));
            this.N0.draw(canvas);
        }
        return drawChild;
    }

    int e(View view) {
        return h.a(((LayoutParams) view.getLayoutParams()).f1240a, ViewCompat.y(this));
    }

    float f(View view) {
        return ((LayoutParams) view.getLayoutParams()).f1241b;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -1);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams ? new LayoutParams((LayoutParams) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    public float getDrawerElevation() {
        if (s1) {
            return this.p0;
        }
        return 0.0f;
    }

    @Nullable
    public Drawable getStatusBarBackgroundDrawable() {
        return this.L0;
    }

    public boolean j(@NonNull View view) {
        if (i(view)) {
            return ((LayoutParams) view.getLayoutParams()).f1241b > 0.0f;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    public void k(@NonNull View view) {
        b(view, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.A0 = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.A0 = true;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Object obj;
        super.onDraw(canvas);
        if (this.R0 && this.L0 != null) {
            int systemWindowInsetTop = (Build.VERSION.SDK_INT < 21 || (obj = this.Q0) == null) ? 0 : ((WindowInsets) obj).getSystemWindowInsetTop();
            if (systemWindowInsetTop > 0) {
                this.L0.setBounds(0, 0, getWidth(), systemWindowInsetTop);
                this.L0.draw(canvas);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x001b, code lost:
        if (r0 != 3) goto L_0x0038;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            int r0 = r7.getActionMasked()
            androidx.customview.a.c r1 = r6.u0
            boolean r1 = r1.b(r7)
            androidx.customview.a.c r2 = r6.v0
            boolean r2 = r2.b(r7)
            r1 = r1 | r2
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L_0x003a
            if (r0 == r2) goto L_0x0031
            r7 = 2
            r4 = 3
            if (r0 == r7) goto L_0x001e
            if (r0 == r4) goto L_0x0031
            goto L_0x0038
        L_0x001e:
            androidx.customview.a.c r7 = r6.u0
            boolean r7 = r7.a(r4)
            if (r7 == 0) goto L_0x0038
            androidx.drawerlayout.widget.DrawerLayout$f r7 = r6.w0
            r7.b()
            androidx.drawerlayout.widget.DrawerLayout$f r7 = r6.x0
            r7.b()
            goto L_0x0038
        L_0x0031:
            r6.a(r2)
            r6.F0 = r3
            r6.G0 = r3
        L_0x0038:
            r7 = 0
            goto L_0x0064
        L_0x003a:
            float r0 = r7.getX()
            float r7 = r7.getY()
            r6.J0 = r0
            r6.K0 = r7
            float r4 = r6.s0
            r5 = 0
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 <= 0) goto L_0x005f
            androidx.customview.a.c r4 = r6.u0
            int r0 = (int) r0
            int r7 = (int) r7
            android.view.View r7 = r4.b(r0, r7)
            if (r7 == 0) goto L_0x005f
            boolean r7 = r6.g(r7)
            if (r7 == 0) goto L_0x005f
            r7 = 1
            goto L_0x0060
        L_0x005f:
            r7 = 0
        L_0x0060:
            r6.F0 = r3
            r6.G0 = r3
        L_0x0064:
            if (r1 != 0) goto L_0x0074
            if (r7 != 0) goto L_0x0074
            boolean r7 = r6.e()
            if (r7 != 0) goto L_0x0074
            boolean r7 = r6.G0
            if (r7 == 0) goto L_0x0073
            goto L_0x0074
        L_0x0073:
            r2 = 0
        L_0x0074:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.drawerlayout.widget.DrawerLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i != 4 || !f()) {
            return super.onKeyDown(i, keyEvent);
        }
        keyEvent.startTracking();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i != 4) {
            return super.onKeyUp(i, keyEvent);
        }
        View d2 = d();
        if (d2 != null && d(d2) == 0) {
            b();
        }
        return d2 != null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float f2;
        int i5;
        int i6;
        this.z0 = true;
        int i7 = i3 - i;
        int childCount = getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (g(childAt)) {
                    int i9 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                    childAt.layout(i9, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, childAt.getMeasuredWidth() + i9, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + childAt.getMeasuredHeight());
                } else {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (a(childAt, 3)) {
                        float f3 = measuredWidth;
                        i5 = (-measuredWidth) + ((int) (layoutParams.f1241b * f3));
                        f2 = (measuredWidth + i5) / f3;
                    } else {
                        float f4 = measuredWidth;
                        f2 = (i7 - i6) / f4;
                        i5 = i7 - ((int) (layoutParams.f1241b * f4));
                    }
                    boolean z2 = f2 != layoutParams.f1241b;
                    int i10 = layoutParams.f1240a & 112;
                    if (i10 == 16) {
                        int i11 = i4 - i2;
                        int i12 = (i11 - measuredHeight) / 2;
                        int i13 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                        if (i12 < i13) {
                            i12 = i13;
                        } else {
                            int i14 = i12 + measuredHeight;
                            int i15 = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                            if (i14 > i11 - i15) {
                                i12 = (i11 - i15) - measuredHeight;
                            }
                        }
                        childAt.layout(i5, i12, measuredWidth + i5, measuredHeight + i12);
                    } else if (i10 != 80) {
                        int i16 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                        childAt.layout(i5, i16, measuredWidth + i5, measuredHeight + i16);
                    } else {
                        int i17 = i4 - i2;
                        childAt.layout(i5, (i17 - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin) - childAt.getMeasuredHeight(), measuredWidth + i5, i17 - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
                    }
                    if (z2) {
                        c(childAt, f2);
                    }
                    int i18 = layoutParams.f1241b > 0.0f ? 0 : 4;
                    if (childAt.getVisibility() != i18) {
                        childAt.setVisibility(i18);
                    }
                }
            }
        }
        this.z0 = false;
        this.A0 = false;
    }

    @Override // android.view.View
    @SuppressLint({"WrongConstant"})
    protected void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (!(mode == 1073741824 && mode2 == 1073741824)) {
            if (isInEditMode()) {
                if (mode != Integer.MIN_VALUE && mode == 0) {
                    size = tv.danmaku.ijk.media.player.h.i;
                }
                if (mode2 != Integer.MIN_VALUE && mode2 == 0) {
                    size2 = tv.danmaku.ijk.media.player.h.i;
                }
            } else {
                throw new IllegalArgumentException("DrawerLayout must be measured with MeasureSpec.EXACTLY.");
            }
        }
        setMeasuredDimension(size, size2);
        int i3 = 0;
        boolean z = this.Q0 != null && ViewCompat.t(this);
        int y = ViewCompat.y(this);
        int childCount = getChildCount();
        int i4 = 0;
        boolean z2 = false;
        boolean z3 = false;
        while (i4 < childCount) {
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (z) {
                    int a2 = h.a(layoutParams.f1240a, y);
                    if (ViewCompat.t(childAt)) {
                        if (Build.VERSION.SDK_INT >= 21) {
                            WindowInsets windowInsets = (WindowInsets) this.Q0;
                            if (a2 == 3) {
                                windowInsets = windowInsets.replaceSystemWindowInsets(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), i3, windowInsets.getSystemWindowInsetBottom());
                            } else if (a2 == 5) {
                                windowInsets = windowInsets.replaceSystemWindowInsets(i3, windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
                            }
                            childAt.dispatchApplyWindowInsets(windowInsets);
                        }
                    } else if (Build.VERSION.SDK_INT >= 21) {
                        WindowInsets windowInsets2 = (WindowInsets) this.Q0;
                        if (a2 == 3) {
                            windowInsets2 = windowInsets2.replaceSystemWindowInsets(windowInsets2.getSystemWindowInsetLeft(), windowInsets2.getSystemWindowInsetTop(), i3, windowInsets2.getSystemWindowInsetBottom());
                        } else if (a2 == 5) {
                            windowInsets2 = windowInsets2.replaceSystemWindowInsets(i3, windowInsets2.getSystemWindowInsetTop(), windowInsets2.getSystemWindowInsetRight(), windowInsets2.getSystemWindowInsetBottom());
                        }
                        ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = windowInsets2.getSystemWindowInsetLeft();
                        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = windowInsets2.getSystemWindowInsetTop();
                        ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = windowInsets2.getSystemWindowInsetRight();
                        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = windowInsets2.getSystemWindowInsetBottom();
                    }
                }
                if (g(childAt)) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec((size - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec((size2 - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, 1073741824));
                } else if (i(childAt)) {
                    if (s1) {
                        float s = ViewCompat.s(childAt);
                        float f2 = this.p0;
                        if (s != f2) {
                            ViewCompat.b(childAt, f2);
                        }
                    }
                    int e2 = e(childAt) & 7;
                    boolean z4 = e2 == 3;
                    if ((!z4 || !z2) && (z4 || !z3)) {
                        if (z4) {
                            z2 = true;
                        } else {
                            z3 = true;
                        }
                        childAt.measure(ViewGroup.getChildMeasureSpec(i, this.q0 + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, ((ViewGroup.MarginLayoutParams) layoutParams).width), ViewGroup.getChildMeasureSpec(i2, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, ((ViewGroup.MarginLayoutParams) layoutParams).height));
                        i4++;
                        i3 = 0;
                    } else {
                        throw new IllegalStateException("Child drawer has absolute gravity " + h(e2) + " but this " + Z0 + " already has a drawer view along that edge");
                    }
                } else {
                    throw new IllegalStateException("Child " + childAt + " at index " + i4 + " does not have a valid layout_gravity - must be Gravity.LEFT, Gravity.RIGHT or Gravity.NO_GRAVITY");
                }
            }
            i4++;
            i3 = 0;
        }
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        View b2;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        int i = savedState.o0;
        if (!(i == 0 || (b2 = b(i)) == null)) {
            k(b2);
        }
        int i2 = savedState.p0;
        if (i2 != 3) {
            a(i2, 3);
        }
        int i3 = savedState.q0;
        if (i3 != 3) {
            a(i3, 5);
        }
        int i4 = savedState.r0;
        if (i4 != 3) {
            a(i4, h.f1105b);
        }
        int i5 = savedState.s0;
        if (i5 != 3) {
            a(i5, h.f1106c);
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i) {
        i();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            LayoutParams layoutParams = (LayoutParams) getChildAt(i).getLayoutParams();
            boolean z = true;
            boolean z2 = layoutParams.f1243d == 1;
            if (layoutParams.f1243d != 2) {
                z = false;
            }
            if (z2 || z) {
                savedState.o0 = layoutParams.f1240a;
                break;
            }
        }
        savedState.p0 = this.B0;
        savedState.q0 = this.C0;
        savedState.r0 = this.D0;
        savedState.s0 = this.E0;
        return savedState;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        View c2;
        this.u0.a(motionEvent);
        this.v0.a(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            this.J0 = x;
            this.K0 = y;
            this.F0 = false;
            this.G0 = false;
        } else if (action == 1) {
            float x2 = motionEvent.getX();
            float y2 = motionEvent.getY();
            View b2 = this.u0.b((int) x2, (int) y2);
            if (b2 != null && g(b2)) {
                float f2 = x2 - this.J0;
                float f3 = y2 - this.K0;
                int g = this.u0.g();
                if (!((f2 * f2) + (f3 * f3) >= g * g || (c2 = c()) == null || d(c2) == 2)) {
                    z = false;
                    a(z);
                    this.F0 = false;
                }
            }
            z = true;
            a(z);
            this.F0 = false;
        } else if (action == 3) {
            a(true);
            this.F0 = false;
            this.G0 = false;
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        this.F0 = z;
        if (z) {
            a(true);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (!this.z0) {
            super.requestLayout();
        }
    }

    public void setDrawerElevation(float f2) {
        this.p0 = f2;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (i(childAt)) {
                ViewCompat.b(childAt, this.p0);
            }
        }
    }

    @Deprecated
    public void setDrawerListener(d dVar) {
        d dVar2 = this.H0;
        if (dVar2 != null) {
            b(dVar2);
        }
        if (dVar != null) {
            a(dVar);
        }
        this.H0 = dVar;
    }

    public void setDrawerLockMode(int i) {
        a(i, 3);
        a(i, 5);
    }

    public void setScrimColor(@ColorInt int i) {
        this.r0 = i;
        invalidate();
    }

    public void setStatusBarBackground(@Nullable Drawable drawable) {
        this.L0 = drawable;
        invalidate();
    }

    public void setStatusBarBackgroundColor(@ColorInt int i) {
        this.L0 = new ColorDrawable(i);
        invalidate();
    }

    public DrawerLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private Drawable h() {
        int y = ViewCompat.y(this);
        if (y == 0) {
            Drawable drawable = this.T0;
            if (drawable != null) {
                b(drawable, y);
                return this.T0;
            }
        } else {
            Drawable drawable2 = this.S0;
            if (drawable2 != null) {
                b(drawable2, y);
                return this.S0;
            }
        }
        return this.V0;
    }

    public void b(@NonNull d dVar) {
        List<d> list;
        if (dVar != null && (list = this.I0) != null) {
            list.remove(dVar);
        }
    }

    public boolean f(int i) {
        View b2 = b(i);
        if (b2 != null) {
            return j(b2);
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public DrawerLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.o0 = new c();
        this.r0 = k1;
        this.t0 = new Paint();
        this.A0 = true;
        this.B0 = 3;
        this.C0 = 3;
        this.D0 = 3;
        this.E0 = 3;
        this.S0 = null;
        this.T0 = null;
        this.U0 = null;
        this.V0 = null;
        setDescendantFocusability(262144);
        float f2 = getResources().getDisplayMetrics().density;
        this.q0 = (int) ((64.0f * f2) + 0.5f);
        float f3 = 400.0f * f2;
        this.w0 = new f(3);
        this.x0 = new f(5);
        this.u0 = androidx.customview.a.c.a(this, 1.0f, this.w0);
        this.u0.e(1);
        this.u0.a(f3);
        this.w0.a(this.u0);
        this.v0 = androidx.customview.a.c.a(this, 1.0f, this.x0);
        this.v0.e(2);
        this.v0.a(f3);
        this.x0.a(this.v0);
        setFocusableInTouchMode(true);
        ViewCompat.l((View) this, 1);
        ViewCompat.a(this, new b());
        setMotionEventSplittingEnabled(false);
        if (ViewCompat.t(this)) {
            if (Build.VERSION.SDK_INT >= 21) {
                setOnApplyWindowInsetsListener(new a());
                setSystemUiVisibility(1280);
                TypedArray obtainStyledAttributes = context.obtainStyledAttributes(a1);
                try {
                    this.L0 = obtainStyledAttributes.getDrawable(0);
                } finally {
                    obtainStyledAttributes.recycle();
                }
            } else {
                this.L0 = null;
            }
        }
        this.p0 = f2 * 10.0f;
        this.W0 = new ArrayList<>();
    }

    public boolean e(int i) {
        View b2 = b(i);
        if (b2 != null) {
            return h(b2);
        }
        return false;
    }

    public void setStatusBarBackground(int i) {
        this.L0 = i != 0 ? androidx.core.content.c.c(getContext(), i) : null;
        invalidate();
    }

    /* loaded from: classes.dex */
    class b extends androidx.core.view.a {

        /* renamed from: a  reason: collision with root package name */
        private final Rect f1245a = new Rect();

        b() {
        }

        private void a(androidx.core.view.o0.d dVar, ViewGroup viewGroup) {
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (DrawerLayout.m(childAt)) {
                    dVar.a(childAt);
                }
            }
        }

        @Override // androidx.core.view.a
        public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            if (accessibilityEvent.getEventType() != 32) {
                return super.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
            }
            List<CharSequence> text = accessibilityEvent.getText();
            View d2 = DrawerLayout.this.d();
            if (d2 == null) {
                return true;
            }
            CharSequence d3 = DrawerLayout.this.d(DrawerLayout.this.e(d2));
            if (d3 == null) {
                return true;
            }
            text.add(d3);
            return true;
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            accessibilityEvent.setClassName(DrawerLayout.class.getName());
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityNodeInfo(View view, androidx.core.view.o0.d dVar) {
            if (DrawerLayout.r1) {
                super.onInitializeAccessibilityNodeInfo(view, dVar);
            } else {
                androidx.core.view.o0.d a2 = androidx.core.view.o0.d.a(dVar);
                super.onInitializeAccessibilityNodeInfo(view, a2);
                dVar.f(view);
                ViewParent K = ViewCompat.K(view);
                if (K instanceof View) {
                    dVar.e((View) K);
                }
                a(dVar, a2);
                a2.e0();
                a(dVar, (ViewGroup) view);
            }
            dVar.a((CharSequence) DrawerLayout.class.getName());
            dVar.k(false);
            dVar.l(false);
            dVar.b(d.a.f);
            dVar.b(d.a.g);
        }

        @Override // androidx.core.view.a
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            if (DrawerLayout.r1 || DrawerLayout.m(view)) {
                return super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
            }
            return false;
        }

        private void a(androidx.core.view.o0.d dVar, androidx.core.view.o0.d dVar2) {
            Rect rect = this.f1245a;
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
        }
    }

    private MotionEvent b(MotionEvent motionEvent, View view) {
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.offsetLocation(getScrollX() - view.getLeft(), getScrollY() - view.getTop());
        Matrix matrix = view.getMatrix();
        if (!matrix.isIdentity()) {
            if (this.Y0 == null) {
                this.Y0 = new Matrix();
            }
            matrix.invert(this.Y0);
            obtain.transform(this.Y0);
        }
        return obtain;
    }

    private boolean f() {
        return d() != null;
    }

    boolean i(View view) {
        int a2 = h.a(((LayoutParams) view.getLayoutParams()).f1240a, ViewCompat.y(view));
        return ((a2 & 3) == 0 && (a2 & 5) == 0) ? false : true;
    }

    /* loaded from: classes.dex */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        private static final int e = 1;
        private static final int f = 2;
        private static final int g = 4;

        /* renamed from: a  reason: collision with root package name */
        public int f1240a;

        /* renamed from: b  reason: collision with root package name */
        float f1241b;

        /* renamed from: c  reason: collision with root package name */
        boolean f1242c;

        /* renamed from: d  reason: collision with root package name */
        int f1243d;

        public LayoutParams(@NonNull Context context, @Nullable AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f1240a = 0;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, DrawerLayout.q1);
            this.f1240a = obtainStyledAttributes.getInt(0, 0);
            obtainStyledAttributes.recycle();
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.f1240a = 0;
        }

        public LayoutParams(int i, int i2, int i3) {
            this(i, i2);
            this.f1240a = i3;
        }

        public LayoutParams(@NonNull LayoutParams layoutParams) {
            super((ViewGroup.MarginLayoutParams) layoutParams);
            this.f1240a = 0;
            this.f1240a = layoutParams.f1240a;
        }

        public LayoutParams(@NonNull ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1240a = 0;
        }

        public LayoutParams(@NonNull ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f1240a = 0;
        }
    }

    private boolean e() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (((LayoutParams) getChildAt(i).getLayoutParams()).f1242c) {
                return true;
            }
        }
        return false;
    }

    public void a(Drawable drawable, int i) {
        if (!s1) {
            if ((i & h.f1105b) == 8388611) {
                this.S0 = drawable;
            } else if ((i & h.f1106c) == 8388613) {
                this.T0 = drawable;
            } else if ((i & 3) == 3) {
                this.U0 = drawable;
            } else if ((i & 5) == 5) {
                this.V0 = drawable;
            } else {
                return;
            }
            i();
            invalidate();
        }
    }

    @Nullable
    public CharSequence d(int i) {
        int a2 = h.a(i, ViewCompat.y(this));
        if (a2 == 3) {
            return this.O0;
        }
        if (a2 == 5) {
            return this.P0;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        int o0;
        int p0;
        int q0;
        int r0;
        int s0;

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
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }
        }

        public SavedState(@NonNull Parcel parcel, @Nullable ClassLoader classLoader) {
            super(parcel, classLoader);
            this.o0 = 0;
            this.o0 = parcel.readInt();
            this.p0 = parcel.readInt();
            this.q0 = parcel.readInt();
            this.r0 = parcel.readInt();
            this.s0 = parcel.readInt();
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.o0);
            parcel.writeInt(this.p0);
            parcel.writeInt(this.q0);
            parcel.writeInt(this.r0);
            parcel.writeInt(this.s0);
        }

        public SavedState(@NonNull Parcelable parcelable) {
            super(parcelable);
            this.o0 = 0;
        }
    }

    View d() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (i(childAt) && j(childAt)) {
                return childAt;
            }
        }
        return null;
    }

    boolean g(View view) {
        return ((LayoutParams) view.getLayoutParams()).f1240a == 0;
    }

    void c(View view) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if ((layoutParams.f1243d & 1) == 0) {
            layoutParams.f1243d = 1;
            List<d> list = this.I0;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.I0.get(size).a(view);
                }
            }
            c(view, true);
            if (hasWindowFocus()) {
                sendAccessibilityEvent(32);
            }
        }
    }

    public void g(int i) {
        b(i, true);
    }

    public boolean h(@NonNull View view) {
        if (i(view)) {
            return (((LayoutParams) view.getLayoutParams()).f1243d & 1) == 1;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    public void a(@NonNull d dVar) {
        if (dVar != null) {
            if (this.I0 == null) {
                this.I0 = new ArrayList();
            }
            this.I0.add(dVar);
        }
    }

    void b(View view) {
        View rootView;
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if ((layoutParams.f1243d & 1) == 1) {
            layoutParams.f1243d = 0;
            List<d> list = this.I0;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.I0.get(size).b(view);
                }
            }
            c(view, false);
            if (hasWindowFocus() && (rootView = getRootView()) != null) {
                rootView.sendAccessibilityEvent(32);
            }
        }
    }

    public void a(int i, int i2) {
        View b2;
        int a2 = h.a(i2, ViewCompat.y(this));
        if (i2 == 3) {
            this.B0 = i;
        } else if (i2 == 5) {
            this.C0 = i;
        } else if (i2 == 8388611) {
            this.D0 = i;
        } else if (i2 == 8388613) {
            this.E0 = i;
        }
        if (i != 0) {
            (a2 == 3 ? this.u0 : this.v0).b();
        }
        if (i == 1) {
            View b3 = b(a2);
            if (b3 != null) {
                a(b3);
            }
        } else if (i == 2 && (b2 = b(a2)) != null) {
            k(b2);
        }
    }

    private void c(View view, boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if ((z || i(childAt)) && (!z || childAt != view)) {
                ViewCompat.l(childAt, 4);
            } else {
                ViewCompat.l(childAt, 1);
            }
        }
    }

    void b(View view, float f2) {
        float f3 = f(view);
        float width = view.getWidth();
        int i = ((int) (width * f2)) - ((int) (f3 * width));
        if (!a(view, 3)) {
            i = -i;
        }
        view.offsetLeftAndRight(i);
        c(view, f2);
    }

    void c(View view, float f2) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (f2 != layoutParams.f1241b) {
            layoutParams.f1241b = f2;
            a(view, f2);
        }
    }

    public void a(int i, @NonNull View view) {
        if (i(view)) {
            a(i, ((LayoutParams) view.getLayoutParams()).f1240a);
            return;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer with appropriate layout_gravity");
    }

    View c() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if ((((LayoutParams) childAt.getLayoutParams()).f1243d & 1) == 1) {
                return childAt;
            }
        }
        return null;
    }

    View b(int i) {
        int a2 = h.a(i, ViewCompat.y(this)) & 7;
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if ((e(childAt) & 7) == a2) {
                return childAt;
            }
        }
        return null;
    }

    public void a(int i, @Nullable CharSequence charSequence) {
        int a2 = h.a(i, ViewCompat.y(this));
        if (a2 == 3) {
            this.O0 = charSequence;
        } else if (a2 == 5) {
            this.P0 = charSequence;
        }
    }

    private boolean b(Drawable drawable, int i) {
        if (drawable == null || !androidx.core.graphics.drawable.a.f(drawable)) {
            return false;
        }
        androidx.core.graphics.drawable.a.a(drawable, i);
        return true;
    }

    private boolean a(float f2, float f3, View view) {
        if (this.X0 == null) {
            this.X0 = new Rect();
        }
        view.getHitRect(this.X0);
        return this.X0.contains((int) f2, (int) f3);
    }

    public void b() {
        a(false);
    }

    public void b(@NonNull View view, boolean z) {
        if (i(view)) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            if (this.A0) {
                layoutParams.f1241b = 1.0f;
                layoutParams.f1243d = 1;
                c(view, true);
            } else if (z) {
                layoutParams.f1243d |= 2;
                if (a(view, 3)) {
                    this.u0.b(view, 0, view.getTop());
                } else {
                    this.v0.b(view, getWidth() - view.getWidth(), view.getTop());
                }
            } else {
                b(view, 1.0f);
                a(layoutParams.f1240a, 0, view);
                view.setVisibility(0);
            }
            invalidate();
            return;
        }
        throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
    }

    private boolean a(MotionEvent motionEvent, View view) {
        if (!view.getMatrix().isIdentity()) {
            MotionEvent b2 = b(motionEvent, view);
            boolean dispatchGenericMotionEvent = view.dispatchGenericMotionEvent(b2);
            b2.recycle();
            return dispatchGenericMotionEvent;
        }
        float scrollX = getScrollX() - view.getLeft();
        float scrollY = getScrollY() - view.getTop();
        motionEvent.offsetLocation(scrollX, scrollY);
        boolean dispatchGenericMotionEvent2 = view.dispatchGenericMotionEvent(motionEvent);
        motionEvent.offsetLocation(-scrollX, -scrollY);
        return dispatchGenericMotionEvent2;
    }

    void a(int i, int i2, View view) {
        int h = this.u0.h();
        int h2 = this.v0.h();
        int i3 = 2;
        if (h == 1 || h2 == 1) {
            i3 = 1;
        } else if (!(h == 2 || h2 == 2)) {
            i3 = 0;
        }
        if (view != null && i2 == 0) {
            float f2 = ((LayoutParams) view.getLayoutParams()).f1241b;
            if (f2 == 0.0f) {
                b(view);
            } else if (f2 == 1.0f) {
                c(view);
            }
        }
        if (i3 != this.y0) {
            this.y0 = i3;
            List<d> list = this.I0;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.I0.get(size).a(i3);
                }
            }
        }
    }

    public void b(int i, boolean z) {
        View b2 = b(i);
        if (b2 != null) {
            b(b2, z);
            return;
        }
        throw new IllegalArgumentException("No drawer view found with gravity " + h(i));
    }

    void a(View view, float f2) {
        List<d> list = this.I0;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.I0.get(size).a(view, f2);
            }
        }
    }

    boolean a(View view, int i) {
        return (e(view) & i) == i;
    }

    void a(boolean z) {
        boolean z2;
        int childCount = getChildCount();
        boolean z3 = false;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            if (i(childAt) && (!z || layoutParams.f1242c)) {
                int width = childAt.getWidth();
                if (a(childAt, 3)) {
                    z2 = this.u0.b(childAt, -width, childAt.getTop());
                } else {
                    z2 = this.v0.b(childAt, getWidth(), childAt.getTop());
                }
                z3 |= z2;
                layoutParams.f1242c = false;
            }
        }
        this.w0.b();
        this.x0.b();
        if (z3) {
            invalidate();
        }
    }

    public void a(@NonNull View view) {
        a(view, true);
    }

    public void a(@NonNull View view, boolean z) {
        if (i(view)) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            if (this.A0) {
                layoutParams.f1241b = 0.0f;
                layoutParams.f1243d = 0;
            } else if (z) {
                layoutParams.f1243d |= 4;
                if (a(view, 3)) {
                    this.u0.b(view, -view.getWidth(), view.getTop());
                } else {
                    this.v0.b(view, getWidth(), view.getTop());
                }
            } else {
                b(view, 0.0f);
                a(layoutParams.f1240a, 0, view);
                view.setVisibility(4);
            }
            invalidate();
            return;
        }
        throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
    }

    public void a(int i) {
        a(i, true);
    }

    public void a(int i, boolean z) {
        View b2 = b(i);
        if (b2 != null) {
            a(b2, z);
            return;
        }
        throw new IllegalArgumentException("No drawer view found with gravity " + h(i));
    }

    void a() {
        if (!this.G0) {
            long uptimeMillis = SystemClock.uptimeMillis();
            MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                getChildAt(i).dispatchTouchEvent(obtain);
            }
            obtain.recycle();
            this.G0 = true;
        }
    }
}
