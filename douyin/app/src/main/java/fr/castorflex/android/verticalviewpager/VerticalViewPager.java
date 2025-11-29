package fr.castorflex.android.verticalviewpager;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SoundEffectConstants;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.Scroller;
import androidx.core.os.l;
import androidx.core.os.m;
import androidx.core.view.KeyEventCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.e0;
import androidx.core.view.f0;
import androidx.core.view.p;
import androidx.viewpager.widget.ViewPager;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* loaded from: classes2.dex */
public class VerticalViewPager extends ViewGroup {
    private static final int D1 = -1;
    private static final int E1 = 2;
    private static final int F1 = 0;
    private static final int G1 = 1;
    private static final int H1 = 2;
    public static final int J1 = 0;
    public static final int K1 = 1;
    public static final int L1 = 2;
    private static final String s1 = "ViewPager";
    private static final boolean t1 = false;
    private static final boolean u1 = false;
    private static final int v1 = 1;
    private static final int w1 = 600;
    private static final int x1 = 25;
    private static final int y1 = 16;
    private static final int z1 = 400;
    private Drawable A0;
    private int B0;
    private int C0;
    private int F0;
    private int G0;
    private boolean H0;
    private boolean I0;
    private boolean J0;
    private boolean L0;
    private boolean M0;
    private boolean N0;
    private int O0;
    private int P0;
    private int Q0;
    private float R0;
    private float S0;
    private float T0;
    private float U0;
    private VelocityTracker W0;
    private int X0;
    private int Y0;
    private int Z0;
    private int a1;
    private boolean b1;
    private long c1;
    private androidx.core.widget.d d1;
    private androidx.core.widget.d e1;
    private boolean h1;
    private int i1;
    private ViewPager.h j1;
    private ViewPager.h k1;
    private g l1;
    private ViewPager.i m1;
    private Method n1;
    private int o0;
    private int o1;
    private ArrayList<View> p1;
    private androidx.viewpager.widget.a s0;
    private int t0;
    private Scroller x0;
    private h y0;
    private int z0;
    private static final int[] A1 = {16842931};
    private static final Comparator<e> B1 = new a();
    private static final Interpolator C1 = new b();
    private static final i I1 = new i();
    private final ArrayList<e> p0 = new ArrayList<>();
    private final e q0 = new e();
    private final Rect r0 = new Rect();
    private int u0 = -1;
    private Parcelable v0 = null;
    private ClassLoader w0 = null;
    private float D0 = -3.4028235E38f;
    private float E0 = Float.MAX_VALUE;
    private int K0 = 1;
    private int V0 = -1;
    private boolean f1 = true;
    private boolean g1 = false;
    private final Runnable q1 = new c();
    private int r1 = 0;

    /* loaded from: classes2.dex */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = l.a(new a());
        int o0;
        Parcelable p0;
        ClassLoader q0;

        /* loaded from: classes2.dex */
        static class a implements m<SavedState> {
            a() {
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // androidx.core.os.m
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // androidx.core.os.m
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "FragmentPager.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " position=" + this.o0 + com.alipay.sdk.util.g.f3195d;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.o0);
            parcel.writeParcelable(this.p0, i);
        }

        SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel);
            classLoader = classLoader == null ? SavedState.class.getClassLoader() : classLoader;
            this.o0 = parcel.readInt();
            this.p0 = parcel.readParcelable(classLoader);
            this.q0 = classLoader;
        }
    }

    /* loaded from: classes2.dex */
    static class a implements Comparator<e> {
        a() {
        }

        /* renamed from: a */
        public int compare(e eVar, e eVar2) {
            return eVar.f9802b - eVar2.f9802b;
        }
    }

    /* loaded from: classes2.dex */
    static class b implements Interpolator {
        b() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    }

    /* loaded from: classes2.dex */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            VerticalViewPager.this.setScrollState(0);
            VerticalViewPager.this.h();
        }
    }

    /* loaded from: classes2.dex */
    interface d {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class e {

        /* renamed from: a  reason: collision with root package name */
        Object f9801a;

        /* renamed from: b  reason: collision with root package name */
        int f9802b;

        /* renamed from: c  reason: collision with root package name */
        boolean f9803c;

        /* renamed from: d  reason: collision with root package name */
        float f9804d;
        float e;

        e() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class f extends androidx.core.view.a {
        f() {
        }

        private boolean canScroll() {
            return VerticalViewPager.this.s0 != null && VerticalViewPager.this.s0.a() > 1;
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            accessibilityEvent.setClassName(ViewPager.class.getName());
            androidx.core.view.o0.f y = androidx.core.view.o0.f.y();
            y.e(canScroll());
            if (accessibilityEvent.getEventType() == 4096 && VerticalViewPager.this.s0 != null) {
                y.d(VerticalViewPager.this.s0.a());
                y.c(VerticalViewPager.this.t0);
                y.j(VerticalViewPager.this.t0);
            }
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityNodeInfo(View view, androidx.core.view.o0.d dVar) {
            super.onInitializeAccessibilityNodeInfo(view, dVar);
            dVar.a((CharSequence) ViewPager.class.getName());
            dVar.s(canScroll());
            if (VerticalViewPager.this.c(1)) {
                dVar.a(4096);
            }
            if (VerticalViewPager.this.c(-1)) {
                dVar.a(8192);
            }
        }

        @Override // androidx.core.view.a
        public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            if (super.performAccessibilityAction(view, i, bundle)) {
                return true;
            }
            if (i != 4096) {
                if (i != 8192 || !VerticalViewPager.this.c(-1)) {
                    return false;
                }
                VerticalViewPager verticalViewPager = VerticalViewPager.this;
                verticalViewPager.setCurrentItem(verticalViewPager.t0 - 1);
                return true;
            } else if (!VerticalViewPager.this.c(1)) {
                return false;
            } else {
                VerticalViewPager verticalViewPager2 = VerticalViewPager.this;
                verticalViewPager2.setCurrentItem(verticalViewPager2.t0 + 1);
                return true;
            }
        }
    }

    /* loaded from: classes2.dex */
    interface g {
        void a(androidx.viewpager.widget.a aVar, androidx.viewpager.widget.a aVar2);
    }

    /* loaded from: classes2.dex */
    private class h extends DataSetObserver {
        private h() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            VerticalViewPager.this.b();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            VerticalViewPager.this.b();
        }

        /* synthetic */ h(VerticalViewPager verticalViewPager, a aVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class i implements Comparator<View> {
        i() {
        }

        /* renamed from: a */
        public int compare(View view, View view2) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            LayoutParams layoutParams2 = (LayoutParams) view2.getLayoutParams();
            boolean z = layoutParams.f9797a;
            if (z != layoutParams2.f9797a) {
                return z ? 1 : -1;
            }
            return layoutParams.e - layoutParams2.e;
        }
    }

    public VerticalViewPager(Context context) {
        super(context);
        d();
    }

    private void c(boolean z) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
    }

    private boolean e(int i2) {
        if (this.p0.size() == 0) {
            this.h1 = false;
            a(0, 0.0f, 0);
            if (this.h1) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        e k = k();
        int clientHeight = getClientHeight();
        int i3 = this.z0;
        int i4 = clientHeight + i3;
        float f2 = clientHeight;
        int i5 = k.f9802b;
        float f3 = ((i2 / f2) - k.e) / (k.f9804d + (i3 / f2));
        this.h1 = false;
        a(i5, f3, (int) (i4 * f3));
        if (this.h1) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    private int getClientHeight() {
        return (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
    }

    private void j() {
        this.L0 = false;
        this.M0 = false;
        VelocityTracker velocityTracker = this.W0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.W0 = null;
        }
    }

    private e k() {
        int i2;
        int clientHeight = getClientHeight();
        float scrollY = clientHeight > 0 ? getScrollY() / clientHeight : 0.0f;
        float f2 = clientHeight > 0 ? this.z0 / clientHeight : 0.0f;
        e eVar = null;
        int i3 = 0;
        boolean z = true;
        int i4 = -1;
        float f3 = 0.0f;
        float f4 = 0.0f;
        while (i3 < this.p0.size()) {
            e eVar2 = this.p0.get(i3);
            if (!z && eVar2.f9802b != (i2 = i4 + 1)) {
                eVar2 = this.q0;
                eVar2.e = f3 + f4 + f2;
                eVar2.f9802b = i2;
                eVar2.f9804d = this.s0.b(eVar2.f9802b);
                i3--;
            }
            f3 = eVar2.e;
            float f5 = eVar2.f9804d + f3 + f2;
            if (!z && scrollY < f3) {
                return eVar;
            }
            if (scrollY < f5 || i3 == this.p0.size() - 1) {
                return eVar2;
            }
            i4 = eVar2.f9802b;
            f4 = eVar2.f9804d;
            i3++;
            eVar = eVar2;
            z = false;
        }
        return eVar;
    }

    private void l() {
        int i2 = 0;
        while (i2 < getChildCount()) {
            if (!((LayoutParams) getChildAt(i2).getLayoutParams()).f9797a) {
                removeViewAt(i2);
                i2--;
            }
            i2++;
        }
    }

    private void m() {
        if (this.o1 != 0) {
            ArrayList<View> arrayList = this.p1;
            if (arrayList == null) {
                this.p1 = new ArrayList<>();
            } else {
                arrayList.clear();
            }
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                this.p1.add(getChildAt(i2));
            }
            Collections.sort(this.p1, I1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setScrollState(int i2) {
        if (this.r1 != i2) {
            this.r1 = i2;
            if (this.m1 != null) {
                b(i2 != 0);
            }
            ViewPager.h hVar = this.j1;
            if (hVar != null) {
                hVar.onPageScrollStateChanged(i2);
            }
        }
    }

    private void setScrollingCacheEnabled(boolean z) {
        if (this.I0 != z) {
            this.I0 = z;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i2, int i3) {
        e b2;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i4 = 0; i4 < getChildCount(); i4++) {
                View childAt = getChildAt(i4);
                if (childAt.getVisibility() == 0 && (b2 = b(childAt)) != null && b2.f9802b == this.t0) {
                    childAt.addFocusables(arrayList, i2, i3);
                }
            }
        }
        if ((descendantFocusability == 262144 && size != arrayList.size()) || !isFocusable()) {
            return;
        }
        if (((i3 & 1) != 1 || !isInTouchMode() || isFocusableInTouchMode()) && arrayList != null) {
            arrayList.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addTouchables(ArrayList<View> arrayList) {
        e b2;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() == 0 && (b2 = b(childAt)) != null && b2.f9802b == this.t0) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        LayoutParams layoutParams2 = (LayoutParams) layoutParams;
        layoutParams2.f9797a |= view instanceof d;
        if (!this.H0) {
            super.addView(view, i2, layoutParams);
        } else if (layoutParams2 == null || !layoutParams2.f9797a) {
            layoutParams2.f9800d = true;
            addViewInLayout(view, i2, layoutParams);
        } else {
            throw new IllegalStateException("Cannot add pager decor view during layout");
        }
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof LayoutParams) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.x0.isFinished() || !this.x0.computeScrollOffset()) {
            a(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.x0.getCurrX();
        int currY = this.x0.getCurrY();
        if (!(scrollX == currX && scrollY == currY)) {
            scrollTo(currX, currY);
            if (!e(currY)) {
                this.x0.abortAnimation();
                scrollTo(currX, 0);
            }
        }
        ViewCompat.x0(this);
    }

    void d() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        this.x0 = new Scroller(context, C1);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f2 = context.getResources().getDisplayMetrics().density;
        this.Q0 = f0.b(viewConfiguration);
        this.X0 = (int) (400.0f * f2);
        this.Y0 = viewConfiguration.getScaledMaximumFlingVelocity();
        this.d1 = new androidx.core.widget.d(context);
        this.e1 = new androidx.core.widget.d(context);
        this.Z0 = (int) (25.0f * f2);
        this.a1 = (int) (2.0f * f2);
        this.O0 = (int) (f2 * 16.0f);
        ViewCompat.a(this, new f());
        if (ViewCompat.u(this) == 0) {
            ViewCompat.l((View) this, 1);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || a(keyEvent);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        e b2;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() == 0 && (b2 = b(childAt)) != null && b2.f9802b == this.t0 && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        androidx.viewpager.widget.a aVar;
        super.draw(canvas);
        int H = ViewCompat.H(this);
        boolean z = false;
        if (H == 0 || (H == 1 && (aVar = this.s0) != null && aVar.a() > 1)) {
            if (!this.d1.b()) {
                int save = canvas.save();
                int height = getHeight();
                int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
                canvas.translate(getPaddingLeft(), this.D0 * height);
                this.d1.a(width, height);
                z = false | this.d1.a(canvas);
                canvas.restoreToCount(save);
            }
            if (!this.e1.b()) {
                int save2 = canvas.save();
                int height2 = getHeight();
                int width2 = (getWidth() - getPaddingLeft()) - getPaddingRight();
                canvas.rotate(180.0f);
                canvas.translate((-width2) - getPaddingLeft(), (-(this.E0 + 1.0f)) * height2);
                this.e1.a(width2, height2);
                z |= this.e1.a(canvas);
                canvas.restoreToCount(save2);
            }
        } else {
            this.d1.a();
            this.e1.a();
        }
        if (z) {
            ViewCompat.x0(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.A0;
        if (drawable != null && drawable.isStateful()) {
            drawable.setState(getDrawableState());
        }
    }

    boolean f() {
        androidx.viewpager.widget.a aVar = this.s0;
        if (aVar == null || this.t0 >= aVar.a() - 1) {
            return false;
        }
        a(this.t0 + 1, true);
        return true;
    }

    boolean g() {
        int i2 = this.t0;
        if (i2 <= 0) {
            return false;
        }
        a(i2 - 1, true);
        return true;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams();
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    public androidx.viewpager.widget.a getAdapter() {
        return this.s0;
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i2, int i3) {
        if (this.o1 == 2) {
            i3 = (i2 - 1) - i3;
        }
        return ((LayoutParams) this.p1.get(i3).getLayoutParams()).f;
    }

    public int getCurrentItem() {
        return this.t0;
    }

    public int getOffscreenPageLimit() {
        return this.K0;
    }

    public int getPageMargin() {
        return this.z0;
    }

    void h() {
        d(this.t0);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f1 = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.q1);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int height;
        float f2;
        super.onDraw(canvas);
        if (this.z0 > 0 && this.A0 != null && this.p0.size() > 0 && this.s0 != null) {
            int scrollY = getScrollY();
            float height2 = getHeight();
            float f3 = this.z0 / height2;
            int i2 = 0;
            e eVar = this.p0.get(0);
            float f4 = eVar.e;
            int size = this.p0.size();
            int i3 = this.p0.get(size - 1).f9802b;
            for (int i4 = eVar.f9802b; i4 < i3; i4++) {
                while (i4 > eVar.f9802b && i2 < size) {
                    i2++;
                    eVar = this.p0.get(i2);
                }
                if (i4 == eVar.f9802b) {
                    float f5 = eVar.e;
                    float f6 = eVar.f9804d;
                    f2 = (f5 + f6) * height2;
                    f4 = f5 + f6 + f3;
                } else {
                    float b2 = this.s0.b(i4);
                    f2 = (f4 + b2) * height2;
                    f4 += b2 + f3;
                }
                int i5 = this.z0;
                if (i5 + f2 > scrollY) {
                    f3 = f3;
                    this.A0.setBounds(this.B0, (int) f2, this.C0, (int) (i5 + f2 + 0.5f));
                    this.A0.draw(canvas);
                } else {
                    f3 = f3;
                }
                if (f2 > scrollY + height) {
                    return;
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1) {
            this.L0 = false;
            this.M0 = false;
            this.V0 = -1;
            VelocityTracker velocityTracker = this.W0;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.W0 = null;
            }
            return false;
        }
        if (action != 0) {
            if (this.L0) {
                return true;
            }
            if (this.M0) {
                return false;
            }
        }
        if (action == 0) {
            float x = motionEvent.getX();
            this.T0 = x;
            this.R0 = x;
            float y = motionEvent.getY();
            this.U0 = y;
            this.S0 = y;
            this.V0 = p.c(motionEvent, 0);
            this.M0 = false;
            this.x0.computeScrollOffset();
            if (this.r1 != 2 || Math.abs(this.x0.getFinalY() - this.x0.getCurrY()) <= this.a1) {
                a(false);
                this.L0 = false;
            } else {
                this.x0.abortAnimation();
                this.J0 = false;
                h();
                this.L0 = true;
                c(true);
                setScrollState(1);
            }
        } else if (action == 2) {
            int i2 = this.V0;
            if (i2 != -1) {
                int a2 = p.a(motionEvent, i2);
                float e2 = p.e(motionEvent, a2);
                float f2 = e2 - this.S0;
                float abs = Math.abs(f2);
                float d2 = p.d(motionEvent, a2);
                float abs2 = Math.abs(d2 - this.T0);
                int i3 = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
                if (i3 == 0 || a(this.S0, f2) || !a(this, false, (int) f2, (int) d2, (int) e2)) {
                    if (abs > this.Q0 && abs * 0.5f > abs2) {
                        this.L0 = true;
                        c(true);
                        setScrollState(1);
                        float f3 = this.U0;
                        float f4 = this.Q0;
                        this.S0 = i3 > 0 ? f3 + f4 : f3 - f4;
                        this.R0 = d2;
                        setScrollingCacheEnabled(true);
                    } else if (abs2 > this.Q0) {
                        this.M0 = true;
                    }
                    if (this.L0 && c(e2)) {
                        ViewCompat.x0(this);
                    }
                } else {
                    this.R0 = d2;
                    this.S0 = e2;
                    this.M0 = true;
                    return false;
                }
            }
        } else if (action == 6) {
            a(motionEvent);
        }
        if (this.W0 == null) {
            this.W0 = VelocityTracker.obtain();
        }
        this.W0.addMovement(motionEvent);
        return this.L0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        boolean z2;
        e b2;
        int i6;
        int i7;
        int childCount = getChildCount();
        int i8 = i4 - i2;
        int i9 = i5 - i3;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int scrollY = getScrollY();
        int i10 = paddingRight;
        int i11 = 0;
        int i12 = paddingLeft;
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.f9797a) {
                    int i14 = layoutParams.f9798b;
                    int i15 = i14 & 7;
                    int i16 = i14 & 112;
                    if (i15 == 1) {
                        i6 = Math.max((i8 - childAt.getMeasuredWidth()) / 2, i12);
                    } else if (i15 == 3) {
                        i12 = childAt.getMeasuredWidth() + i12;
                        i6 = i12;
                    } else if (i15 != 5) {
                        i6 = i12;
                    } else {
                        i6 = (i8 - i10) - childAt.getMeasuredWidth();
                        i10 += childAt.getMeasuredWidth();
                    }
                    if (i16 == 16) {
                        i7 = Math.max((i9 - childAt.getMeasuredHeight()) / 2, paddingTop);
                    } else if (i16 == 48) {
                        paddingTop = childAt.getMeasuredHeight() + paddingTop;
                        i7 = paddingTop;
                    } else if (i16 != 80) {
                        i7 = paddingTop;
                    } else {
                        i7 = (i9 - paddingBottom) - childAt.getMeasuredHeight();
                        paddingBottom += childAt.getMeasuredHeight();
                    }
                    int i17 = i7 + scrollY;
                    childAt.layout(i6, i17, childAt.getMeasuredWidth() + i6, i17 + childAt.getMeasuredHeight());
                    i11++;
                }
            }
        }
        int i18 = (i9 - paddingTop) - paddingBottom;
        for (int i19 = 0; i19 < childCount; i19++) {
            View childAt2 = getChildAt(i19);
            if (childAt2.getVisibility() != 8) {
                LayoutParams layoutParams2 = (LayoutParams) childAt2.getLayoutParams();
                if (!layoutParams2.f9797a && (b2 = b(childAt2)) != null) {
                    float f2 = i18;
                    int i20 = ((int) (b2.e * f2)) + paddingTop;
                    if (layoutParams2.f9800d) {
                        layoutParams2.f9800d = false;
                        childAt2.measure(View.MeasureSpec.makeMeasureSpec((i8 - i12) - i10, 1073741824), View.MeasureSpec.makeMeasureSpec((int) (f2 * layoutParams2.f9799c), 1073741824));
                    }
                    childAt2.layout(i12, i20, childAt2.getMeasuredWidth() + i12, childAt2.getMeasuredHeight() + i20);
                }
            }
        }
        this.B0 = i12;
        this.C0 = i8 - i10;
        this.i1 = i11;
        if (this.f1) {
            z2 = false;
            a(this.t0, false, 0, false);
        } else {
            z2 = false;
        }
        this.f1 = z2;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a9  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onMeasure(int r14, int r15) {
        /*
            Method dump skipped, instructions count: 245
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fr.castorflex.android.verticalviewpager.VerticalViewPager.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i2, Rect rect) {
        int i3;
        int i4;
        e b2;
        int childCount = getChildCount();
        int i5 = -1;
        if ((i2 & 2) != 0) {
            i5 = childCount;
            i4 = 0;
            i3 = 1;
        } else {
            i4 = childCount - 1;
            i3 = -1;
        }
        while (i4 != i5) {
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() == 0 && (b2 = b(childAt)) != null && b2.f9802b == this.t0 && childAt.requestFocus(i2, rect)) {
                return true;
            }
            i4 += i3;
        }
        return false;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        androidx.viewpager.widget.a aVar = this.s0;
        if (aVar != null) {
            aVar.a(savedState.p0, savedState.q0);
            a(savedState.o0, false, true);
            return;
        }
        this.u0 = savedState.o0;
        this.v0 = savedState.p0;
        this.w0 = savedState.q0;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.o0 = this.t0;
        androidx.viewpager.widget.a aVar = this.s0;
        if (aVar != null) {
            savedState.p0 = aVar.c();
        }
        return savedState;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        if (i3 != i5) {
            int i6 = this.z0;
            a(i3, i5, i6, i6);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        androidx.viewpager.widget.a aVar;
        boolean z;
        boolean z2;
        if (this.b1) {
            return true;
        }
        boolean z3 = false;
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || (aVar = this.s0) == null || aVar.a() == 0) {
            return false;
        }
        if (this.W0 == null) {
            this.W0 = VelocityTracker.obtain();
        }
        this.W0.addMovement(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.x0.abortAnimation();
            this.J0 = false;
            h();
            float x = motionEvent.getX();
            this.T0 = x;
            this.R0 = x;
            float y = motionEvent.getY();
            this.U0 = y;
            this.S0 = y;
            this.V0 = p.c(motionEvent, 0);
        } else if (action != 1) {
            if (action == 2) {
                if (!this.L0) {
                    int a2 = p.a(motionEvent, this.V0);
                    float e2 = p.e(motionEvent, a2);
                    float abs = Math.abs(e2 - this.S0);
                    float d2 = p.d(motionEvent, a2);
                    float abs2 = Math.abs(d2 - this.R0);
                    if (abs > this.Q0 && abs > abs2) {
                        this.L0 = true;
                        c(true);
                        float f2 = this.U0;
                        this.S0 = e2 - f2 > 0.0f ? f2 + this.Q0 : f2 - this.Q0;
                        this.R0 = d2;
                        setScrollState(1);
                        setScrollingCacheEnabled(true);
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                }
                if (this.L0) {
                    z3 = false | c(p.e(motionEvent, p.a(motionEvent, this.V0)));
                }
            } else if (action != 3) {
                if (action == 5) {
                    int a3 = p.a(motionEvent);
                    this.S0 = p.e(motionEvent, a3);
                    this.V0 = p.c(motionEvent, a3);
                } else if (action == 6) {
                    a(motionEvent);
                    this.S0 = p.e(motionEvent, p.a(motionEvent, this.V0));
                }
            } else if (this.L0) {
                a(this.t0, true, 0, false);
                this.V0 = -1;
                j();
                z = this.d1.c();
                z2 = this.e1.c();
                z3 = z | z2;
            }
        } else if (this.L0) {
            VelocityTracker velocityTracker = this.W0;
            velocityTracker.computeCurrentVelocity(1000, this.Y0);
            int b2 = (int) e0.b(velocityTracker, this.V0);
            this.J0 = true;
            int clientHeight = getClientHeight();
            int scrollY = getScrollY();
            e k = k();
            a(a(k.f9802b, ((scrollY / clientHeight) - k.e) / k.f9804d, b2, (int) (p.e(motionEvent, p.a(motionEvent, this.V0)) - this.U0)), true, true, b2);
            this.V0 = -1;
            j();
            z = this.d1.c();
            z2 = this.e1.c();
            z3 = z | z2;
        }
        if (z3) {
            ViewCompat.x0(this);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.H0) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    public void setAdapter(androidx.viewpager.widget.a aVar) {
        androidx.viewpager.widget.a aVar2 = this.s0;
        if (aVar2 != null) {
            aVar2.c(this.y0);
            this.s0.b((ViewGroup) this);
            for (int i2 = 0; i2 < this.p0.size(); i2++) {
                e eVar = this.p0.get(i2);
                this.s0.a((ViewGroup) this, eVar.f9802b, eVar.f9801a);
            }
            this.s0.a((ViewGroup) this);
            this.p0.clear();
            l();
            this.t0 = 0;
            scrollTo(0, 0);
        }
        androidx.viewpager.widget.a aVar3 = this.s0;
        this.s0 = aVar;
        this.o0 = 0;
        if (this.s0 != null) {
            if (this.y0 == null) {
                this.y0 = new h(this, null);
            }
            this.s0.a((DataSetObserver) this.y0);
            this.J0 = false;
            boolean z = this.f1;
            this.f1 = true;
            this.o0 = this.s0.a();
            if (this.u0 >= 0) {
                this.s0.a(this.v0, this.w0);
                a(this.u0, false, true);
                this.u0 = -1;
                this.v0 = null;
                this.w0 = null;
            } else if (!z) {
                h();
            } else {
                requestLayout();
            }
        }
        g gVar = this.l1;
        if (!(gVar == null || aVar3 == aVar)) {
            gVar.a(aVar3, aVar);
        }
    }

    void setChildrenDrawingOrderEnabledCompat(boolean z) {
        if (Build.VERSION.SDK_INT >= 7) {
            if (this.n1 == null) {
                try {
                    this.n1 = ViewGroup.class.getDeclaredMethod("setChildrenDrawingOrderEnabled", Boolean.TYPE);
                } catch (NoSuchMethodException e2) {
                    Log.e(s1, "Can't find setChildrenDrawingOrderEnabled", e2);
                }
            }
            try {
                this.n1.invoke(this, Boolean.valueOf(z));
            } catch (Exception e3) {
                Log.e(s1, "Error changing children drawing order", e3);
            }
        }
    }

    public void setCurrentItem(int i2) {
        this.J0 = false;
        a(i2, !this.f1, false);
    }

    public void setOffscreenPageLimit(int i2) {
        if (i2 < 1) {
            Log.w(s1, "Requested offscreen page limit " + i2 + " too small; defaulting to 1");
            i2 = 1;
        }
        if (i2 != this.K0) {
            this.K0 = i2;
            h();
        }
    }

    void setOnAdapterChangeListener(g gVar) {
        this.l1 = gVar;
    }

    public void setOnPageChangeListener(ViewPager.h hVar) {
        this.j1 = hVar;
    }

    public void setPageMargin(int i2) {
        int i3 = this.z0;
        this.z0 = i2;
        int height = getHeight();
        a(height, height, i2, i3);
        requestLayout();
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.A0 = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.A0;
    }

    /* loaded from: classes2.dex */
    public static class LayoutParams extends ViewGroup.LayoutParams {

        /* renamed from: a  reason: collision with root package name */
        public boolean f9797a;

        /* renamed from: b  reason: collision with root package name */
        public int f9798b;

        /* renamed from: c  reason: collision with root package name */
        float f9799c = 0.0f;

        /* renamed from: d  reason: collision with root package name */
        boolean f9800d;
        int e;
        int f;

        public LayoutParams() {
            super(-1, -1);
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, VerticalViewPager.A1);
            this.f9798b = obtainStyledAttributes.getInteger(0, 48);
            obtainStyledAttributes.recycle();
        }
    }

    void b(int i2, int i3) {
        a(i2, i3, 0);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    private boolean c(float f2) {
        boolean z;
        float f3 = this.S0 - f2;
        this.S0 = f2;
        float scrollY = getScrollY() + f3;
        float clientHeight = getClientHeight();
        float f4 = this.D0 * clientHeight;
        float f5 = this.E0 * clientHeight;
        boolean z2 = false;
        e eVar = this.p0.get(0);
        ArrayList<e> arrayList = this.p0;
        boolean z3 = true;
        e eVar2 = arrayList.get(arrayList.size() - 1);
        if (eVar.f9802b != 0) {
            f4 = eVar.e * clientHeight;
            z = false;
        } else {
            z = true;
        }
        if (eVar2.f9802b != this.s0.a() - 1) {
            f5 = eVar2.e * clientHeight;
            z3 = false;
        }
        if (scrollY < f4) {
            if (z) {
                z2 = this.d1.a(Math.abs(f4 - scrollY) / clientHeight);
            }
            scrollY = f4;
        } else if (scrollY > f5) {
            if (z3) {
                z2 = this.e1.a(Math.abs(scrollY - f5) / clientHeight);
            }
            scrollY = f5;
        }
        int i2 = (int) scrollY;
        this.R0 += scrollY - i2;
        scrollTo(getScrollX(), i2);
        e(i2);
        return z2;
    }

    public void a(int i2, boolean z) {
        this.J0 = false;
        a(i2, z, false);
    }

    void b() {
        int a2 = this.s0.a();
        this.o0 = a2;
        boolean z = this.p0.size() < (this.K0 * 2) + 1 && this.p0.size() < a2;
        int i2 = this.t0;
        int i3 = 0;
        boolean z2 = false;
        while (i3 < this.p0.size()) {
            e eVar = this.p0.get(i3);
            int a3 = this.s0.a(eVar.f9801a);
            if (a3 != -1) {
                if (a3 == -2) {
                    this.p0.remove(i3);
                    i3--;
                    if (!z2) {
                        this.s0.b((ViewGroup) this);
                        z2 = true;
                    }
                    this.s0.a((ViewGroup) this, eVar.f9802b, eVar.f9801a);
                    int i4 = this.t0;
                    if (i4 == eVar.f9802b) {
                        i2 = Math.max(0, Math.min(i4, a2 - 1));
                    }
                } else {
                    int i5 = eVar.f9802b;
                    if (i5 != a3) {
                        if (i5 == this.t0) {
                            i2 = a3;
                        }
                        eVar.f9802b = a3;
                    }
                }
                z = true;
            }
            i3++;
        }
        if (z2) {
            this.s0.a((ViewGroup) this);
        }
        Collections.sort(this.p0, B1);
        if (z) {
            int childCount = getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                LayoutParams layoutParams = (LayoutParams) getChildAt(i6).getLayoutParams();
                if (!layoutParams.f9797a) {
                    layoutParams.f9799c = 0.0f;
                }
            }
            a(i2, false, true);
            requestLayout();
        }
    }

    void a(int i2, boolean z, boolean z2) {
        a(i2, z, z2, 0);
    }

    public void setPageMarginDrawable(int i2) {
        setPageMarginDrawable(getContext().getResources().getDrawable(i2));
    }

    void a(int i2, boolean z, boolean z2, int i3) {
        ViewPager.h hVar;
        ViewPager.h hVar2;
        androidx.viewpager.widget.a aVar = this.s0;
        if (aVar == null || aVar.a() <= 0) {
            setScrollingCacheEnabled(false);
        } else if (z2 || this.t0 != i2 || this.p0.size() == 0) {
            boolean z3 = true;
            if (i2 < 0) {
                i2 = 0;
            } else if (i2 >= this.s0.a()) {
                i2 = this.s0.a() - 1;
            }
            int i4 = this.K0;
            int i5 = this.t0;
            if (i2 > i5 + i4 || i2 < i5 - i4) {
                for (int i6 = 0; i6 < this.p0.size(); i6++) {
                    this.p0.get(i6).f9803c = true;
                }
            }
            if (this.t0 == i2) {
                z3 = false;
            }
            if (this.f1) {
                this.t0 = i2;
                if (z3 && (hVar2 = this.j1) != null) {
                    hVar2.onPageSelected(i2);
                }
                if (z3 && (hVar = this.k1) != null) {
                    hVar.onPageSelected(i2);
                }
                requestLayout();
                return;
            }
            d(i2);
            a(i2, z, i3, z3);
        } else {
            setScrollingCacheEnabled(false);
        }
    }

    public boolean e() {
        return this.b1;
    }

    public VerticalViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        d();
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x006a, code lost:
        if (r10 == r11) goto L_0x0071;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void d(int r18) {
        /*
            Method dump skipped, instructions count: 629
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fr.castorflex.android.verticalviewpager.VerticalViewPager.d(int):void");
    }

    public void c() {
        if (this.b1) {
            VelocityTracker velocityTracker = this.W0;
            velocityTracker.computeCurrentVelocity(1000, this.Y0);
            int b2 = (int) e0.b(velocityTracker, this.V0);
            this.J0 = true;
            int clientHeight = getClientHeight();
            int scrollY = getScrollY();
            e k = k();
            a(a(k.f9802b, ((scrollY / clientHeight) - k.e) / k.f9804d, b2, (int) (this.S0 - this.U0)), true, true, b2);
            j();
            this.b1 = false;
            return;
        }
        throw new IllegalStateException("No fake drag in progress. Call beginFakeDrag first.");
    }

    private void a(int i2, boolean z, int i3, boolean z2) {
        ViewPager.h hVar;
        ViewPager.h hVar2;
        ViewPager.h hVar3;
        ViewPager.h hVar4;
        e b2 = b(i2);
        int clientHeight = b2 != null ? (int) (getClientHeight() * Math.max(this.D0, Math.min(b2.e, this.E0))) : 0;
        if (z) {
            a(0, clientHeight, i3);
            if (z2 && (hVar4 = this.j1) != null) {
                hVar4.onPageSelected(i2);
            }
            if (z2 && (hVar3 = this.k1) != null) {
                hVar3.onPageSelected(i2);
                return;
            }
            return;
        }
        if (z2 && (hVar2 = this.j1) != null) {
            hVar2.onPageSelected(i2);
        }
        if (z2 && (hVar = this.k1) != null) {
            hVar.onPageSelected(i2);
        }
        a(false);
        scrollTo(0, clientHeight);
        e(clientHeight);
    }

    e b(View view) {
        for (int i2 = 0; i2 < this.p0.size(); i2++) {
            e eVar = this.p0.get(i2);
            if (this.s0.a(view, eVar.f9801a)) {
                return eVar;
            }
        }
        return null;
    }

    e b(int i2) {
        for (int i3 = 0; i3 < this.p0.size(); i3++) {
            e eVar = this.p0.get(i3);
            if (eVar.f9802b == i2) {
                return eVar;
            }
        }
        return null;
    }

    private void b(boolean z) {
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            ViewCompat.a(getChildAt(i2), z ? 2 : 0, (Paint) null);
        }
    }

    public void b(float f2) {
        ArrayList<e> arrayList;
        if (this.b1) {
            this.S0 += f2;
            float scrollY = getScrollY() - f2;
            float clientHeight = getClientHeight();
            float f3 = this.D0 * clientHeight;
            float f4 = this.E0 * clientHeight;
            e eVar = this.p0.get(0);
            e eVar2 = this.p0.get(arrayList.size() - 1);
            if (eVar.f9802b != 0) {
                f3 = eVar.e * clientHeight;
            }
            if (eVar2.f9802b != this.s0.a() - 1) {
                f4 = eVar2.e * clientHeight;
            }
            if (scrollY < f3) {
                scrollY = f3;
            } else if (scrollY > f4) {
                scrollY = f4;
            }
            int i2 = (int) scrollY;
            this.S0 += scrollY - i2;
            scrollTo(getScrollX(), i2);
            e(i2);
            MotionEvent obtain = MotionEvent.obtain(this.c1, SystemClock.uptimeMillis(), 2, 0.0f, this.S0, 0);
            this.W0.addMovement(obtain);
            obtain.recycle();
            return;
        }
        throw new IllegalStateException("No fake drag in progress. Call beginFakeDrag first.");
    }

    public boolean c(int i2) {
        if (this.s0 == null) {
            return false;
        }
        int clientHeight = getClientHeight();
        int scrollY = getScrollY();
        return i2 < 0 ? scrollY > ((int) (((float) clientHeight) * this.D0)) : i2 > 0 && scrollY < ((int) (((float) clientHeight) * this.E0));
    }

    public void a(boolean z, ViewPager.i iVar) {
        if (Build.VERSION.SDK_INT >= 11) {
            int i2 = 1;
            boolean z2 = iVar != null;
            boolean z3 = z2 != (this.m1 != null);
            this.m1 = iVar;
            setChildrenDrawingOrderEnabledCompat(z2);
            if (z2) {
                if (z) {
                    i2 = 2;
                }
                this.o1 = i2;
            } else {
                this.o1 = 0;
            }
            if (z3) {
                h();
            }
        }
    }

    ViewPager.h a(ViewPager.h hVar) {
        ViewPager.h hVar2 = this.k1;
        this.k1 = hVar;
        return hVar2;
    }

    float a(float f2) {
        return (float) Math.sin((float) ((f2 - 0.5f) * 0.4712389167638204d));
    }

    void a(int i2, int i3, int i4) {
        int i5;
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int i6 = i2 - scrollX;
        int i7 = i3 - scrollY;
        if (i6 == 0 && i7 == 0) {
            a(false);
            h();
            setScrollState(0);
            return;
        }
        setScrollingCacheEnabled(true);
        setScrollState(2);
        int clientHeight = getClientHeight();
        int i8 = clientHeight / 2;
        float f2 = clientHeight;
        float f3 = i8;
        float a2 = f3 + (a(Math.min(1.0f, (Math.abs(i6) * 1.0f) / f2)) * f3);
        int abs = Math.abs(i4);
        if (abs > 0) {
            i5 = Math.round(Math.abs(a2 / abs) * 1000.0f) * 4;
        } else {
            i5 = (int) (((Math.abs(i6) / ((f2 * this.s0.b(this.t0)) + this.z0)) + 1.0f) * 100.0f);
        }
        this.x0.startScroll(scrollX, scrollY, i6, i7, Math.min(i5, 600));
        ViewCompat.x0(this);
    }

    e a(int i2, int i3) {
        e eVar = new e();
        eVar.f9802b = i2;
        eVar.f9801a = this.s0.a((ViewGroup) this, i2);
        eVar.f9804d = this.s0.b(i2);
        if (i3 < 0 || i3 >= this.p0.size()) {
            this.p0.add(eVar);
        } else {
            this.p0.add(i3, eVar);
        }
        return eVar;
    }

    private void a(e eVar, int i2, e eVar2) {
        int i3;
        int i4;
        e eVar3;
        e eVar4;
        int a2 = this.s0.a();
        int clientHeight = getClientHeight();
        float f2 = clientHeight > 0 ? this.z0 / clientHeight : 0.0f;
        if (eVar2 != null) {
            int i5 = eVar2.f9802b;
            int i6 = eVar.f9802b;
            if (i5 < i6) {
                float f3 = eVar2.e + eVar2.f9804d + f2;
                int i7 = i5 + 1;
                int i8 = 0;
                while (i7 <= eVar.f9802b && i8 < this.p0.size()) {
                    e eVar5 = this.p0.get(i8);
                    while (true) {
                        eVar4 = eVar5;
                        if (i7 <= eVar4.f9802b || i8 >= this.p0.size() - 1) {
                            break;
                        }
                        i8++;
                        eVar5 = this.p0.get(i8);
                    }
                    while (i7 < eVar4.f9802b) {
                        f3 += this.s0.b(i7) + f2;
                        i7++;
                    }
                    eVar4.e = f3;
                    f3 += eVar4.f9804d + f2;
                    i7++;
                }
            } else if (i5 > i6) {
                int size = this.p0.size() - 1;
                float f4 = eVar2.e;
                while (true) {
                    i5--;
                    if (i5 < eVar.f9802b || size < 0) {
                        break;
                    }
                    e eVar6 = this.p0.get(size);
                    while (true) {
                        eVar3 = eVar6;
                        if (i5 >= eVar3.f9802b || size <= 0) {
                            break;
                        }
                        size--;
                        eVar6 = this.p0.get(size);
                    }
                    while (i5 > eVar3.f9802b) {
                        f4 -= this.s0.b(i5) + f2;
                        i5--;
                    }
                    f4 -= eVar3.f9804d + f2;
                    eVar3.e = f4;
                }
            }
        }
        int size2 = this.p0.size();
        float f5 = eVar.e;
        int i9 = eVar.f9802b;
        int i10 = i9 - 1;
        this.D0 = i9 == 0 ? f5 : -3.4028235E38f;
        int i11 = a2 - 1;
        this.E0 = eVar.f9802b == i11 ? (eVar.e + eVar.f9804d) - 1.0f : Float.MAX_VALUE;
        int i12 = i2 - 1;
        while (i12 >= 0) {
            e eVar7 = this.p0.get(i12);
            while (true) {
                i4 = eVar7.f9802b;
                if (i10 <= i4) {
                    break;
                }
                i10--;
                f5 -= this.s0.b(i10) + f2;
            }
            f5 -= eVar7.f9804d + f2;
            eVar7.e = f5;
            if (i4 == 0) {
                this.D0 = f5;
            }
            i12--;
            i10--;
        }
        float f6 = eVar.e + eVar.f9804d + f2;
        int i13 = eVar.f9802b + 1;
        int i14 = i2 + 1;
        while (i14 < size2) {
            e eVar8 = this.p0.get(i14);
            while (true) {
                i3 = eVar8.f9802b;
                if (i13 >= i3) {
                    break;
                }
                i13++;
                f6 += this.s0.b(i13) + f2;
            }
            if (i3 == i11) {
                this.E0 = (eVar8.f9804d + f6) - 1.0f;
            }
            eVar8.e = f6;
            f6 += eVar8.f9804d + f2;
            i14++;
            i13++;
        }
        this.g1 = false;
    }

    e a(View view) {
        while (true) {
            ViewParent parent = view.getParent();
            if (parent == this) {
                return b(view);
            }
            if (parent == null || !(parent instanceof View)) {
                return null;
            }
            view = (View) parent;
        }
    }

    private void a(int i2, int i3, int i4, int i5) {
        if (i3 <= 0 || this.p0.isEmpty()) {
            e b2 = b(this.t0);
            int min = (int) ((b2 != null ? Math.min(b2.e, this.E0) : 0.0f) * ((i2 - getPaddingTop()) - getPaddingBottom()));
            if (min != getScrollY()) {
                a(false);
                scrollTo(getScrollX(), min);
                return;
            }
            return;
        }
        int scrollY = (int) ((getScrollY() / (((i3 - getPaddingTop()) - getPaddingBottom()) + i5)) * (((i2 - getPaddingTop()) - getPaddingBottom()) + i4));
        scrollTo(getScrollX(), scrollY);
        if (!this.x0.isFinished()) {
            this.x0.startScroll(0, scrollY, 0, (int) (b(this.t0).e * i2), this.x0.getDuration() - this.x0.timePassed());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void a(int r12, float r13, int r14) {
        /*
            r11 = this;
            int r0 = r11.i1
            r1 = 0
            if (r0 <= 0) goto L_0x0070
            int r0 = r11.getScrollY()
            int r2 = r11.getPaddingTop()
            int r3 = r11.getPaddingBottom()
            int r4 = r11.getHeight()
            int r5 = r11.getChildCount()
            r6 = r3
            r3 = r2
            r2 = 0
        L_0x001c:
            if (r2 >= r5) goto L_0x0070
            android.view.View r7 = r11.getChildAt(r2)
            android.view.ViewGroup$LayoutParams r8 = r7.getLayoutParams()
            fr.castorflex.android.verticalviewpager.VerticalViewPager$LayoutParams r8 = (fr.castorflex.android.verticalviewpager.VerticalViewPager.LayoutParams) r8
            boolean r9 = r8.f9797a
            if (r9 != 0) goto L_0x002d
            goto L_0x006d
        L_0x002d:
            int r8 = r8.f9798b
            r8 = r8 & 112(0x70, float:1.57E-43)
            r9 = 16
            if (r8 == r9) goto L_0x0052
            r9 = 48
            if (r8 == r9) goto L_0x004c
            r9 = 80
            if (r8 == r9) goto L_0x003f
            r8 = r3
            goto L_0x0061
        L_0x003f:
            int r8 = r4 - r6
            int r9 = r7.getMeasuredHeight()
            int r8 = r8 - r9
            int r9 = r7.getMeasuredHeight()
            int r6 = r6 + r9
            goto L_0x005e
        L_0x004c:
            int r8 = r7.getHeight()
            int r8 = r8 + r3
            goto L_0x0061
        L_0x0052:
            int r8 = r7.getMeasuredHeight()
            int r8 = r4 - r8
            int r8 = r8 / 2
            int r8 = java.lang.Math.max(r8, r3)
        L_0x005e:
            r10 = r8
            r8 = r3
            r3 = r10
        L_0x0061:
            int r3 = r3 + r0
            int r9 = r7.getTop()
            int r3 = r3 - r9
            if (r3 == 0) goto L_0x006c
            r7.offsetTopAndBottom(r3)
        L_0x006c:
            r3 = r8
        L_0x006d:
            int r2 = r2 + 1
            goto L_0x001c
        L_0x0070:
            androidx.viewpager.widget.ViewPager$h r0 = r11.j1
            if (r0 == 0) goto L_0x0077
            r0.onPageScrolled(r12, r13, r14)
        L_0x0077:
            androidx.viewpager.widget.ViewPager$h r0 = r11.k1
            if (r0 == 0) goto L_0x007e
            r0.onPageScrolled(r12, r13, r14)
        L_0x007e:
            androidx.viewpager.widget.ViewPager$i r12 = r11.m1
            if (r12 == 0) goto L_0x00af
            int r12 = r11.getScrollY()
            int r13 = r11.getChildCount()
        L_0x008a:
            if (r1 >= r13) goto L_0x00af
            android.view.View r14 = r11.getChildAt(r1)
            android.view.ViewGroup$LayoutParams r0 = r14.getLayoutParams()
            fr.castorflex.android.verticalviewpager.VerticalViewPager$LayoutParams r0 = (fr.castorflex.android.verticalviewpager.VerticalViewPager.LayoutParams) r0
            boolean r0 = r0.f9797a
            if (r0 == 0) goto L_0x009b
            goto L_0x00ac
        L_0x009b:
            int r0 = r14.getTop()
            int r0 = r0 - r12
            float r0 = (float) r0
            int r2 = r11.getClientHeight()
            float r2 = (float) r2
            float r0 = r0 / r2
            androidx.viewpager.widget.ViewPager$i r2 = r11.m1
            r2.transformPage(r14, r0)
        L_0x00ac:
            int r1 = r1 + 1
            goto L_0x008a
        L_0x00af:
            r12 = 1
            r11.h1 = r12
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: fr.castorflex.android.verticalviewpager.VerticalViewPager.a(int, float, int):void");
    }

    private void a(boolean z) {
        boolean z2 = this.r1 == 2;
        if (z2) {
            setScrollingCacheEnabled(false);
            this.x0.abortAnimation();
            int scrollX = getScrollX();
            int scrollY = getScrollY();
            int currX = this.x0.getCurrX();
            int currY = this.x0.getCurrY();
            if (!(scrollX == currX && scrollY == currY)) {
                scrollTo(currX, currY);
            }
        }
        this.J0 = false;
        boolean z3 = z2;
        for (int i2 = 0; i2 < this.p0.size(); i2++) {
            e eVar = this.p0.get(i2);
            if (eVar.f9803c) {
                eVar.f9803c = false;
                z3 = true;
            }
        }
        if (!z3) {
            return;
        }
        if (z) {
            ViewCompat.a(this, this.q1);
        } else {
            this.q1.run();
        }
    }

    private boolean a(float f2, float f3) {
        return (f2 < ((float) this.P0) && f3 > 0.0f) || (f2 > ((float) (getHeight() - this.P0)) && f3 < 0.0f);
    }

    private int a(int i2, float f2, int i3, int i4) {
        if (Math.abs(i4) <= this.Z0 || Math.abs(i3) <= this.X0) {
            i2 = (int) (i2 + f2 + (i2 >= this.t0 ? 0.4f : 0.6f));
        } else if (i3 <= 0) {
            i2++;
        }
        if (this.p0.size() <= 0) {
            return i2;
        }
        ArrayList<e> arrayList = this.p0;
        return Math.max(this.p0.get(0).f9802b, Math.min(i2, arrayList.get(arrayList.size() - 1).f9802b));
    }

    public boolean a() {
        if (this.L0) {
            return false;
        }
        this.b1 = true;
        setScrollState(1);
        this.S0 = 0.0f;
        this.U0 = 0.0f;
        VelocityTracker velocityTracker = this.W0;
        if (velocityTracker == null) {
            this.W0 = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 0, 0.0f, 0.0f, 0);
        this.W0.addMovement(obtain);
        obtain.recycle();
        this.c1 = uptimeMillis;
        return true;
    }

    private void a(MotionEvent motionEvent) {
        int a2 = p.a(motionEvent);
        if (p.c(motionEvent, a2) == this.V0) {
            int i2 = a2 == 0 ? 1 : 0;
            this.S0 = p.e(motionEvent, i2);
            this.V0 = p.c(motionEvent, i2);
            VelocityTracker velocityTracker = this.W0;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    protected boolean a(View view, boolean z, int i2, int i3, int i4) {
        int i5;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i6 = i4 + scrollY;
                if (i6 >= childAt.getTop() && i6 < childAt.getBottom() && (i5 = i3 + scrollX) >= childAt.getLeft() && i5 < childAt.getRight() && a(childAt, true, i2, i5 - childAt.getLeft(), i6 - childAt.getTop())) {
                    return true;
                }
            }
        }
        return z && ViewCompat.b(view, -i2);
    }

    public boolean a(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 21) {
                return a(17);
            }
            if (keyCode == 22) {
                return a(66);
            }
            if (keyCode == 61 && Build.VERSION.SDK_INT >= 11) {
                if (KeyEventCompat.hasNoModifiers(keyEvent)) {
                    return a(2);
                }
                if (KeyEventCompat.hasModifiers(keyEvent, 1)) {
                    return a(1);
                }
            }
        }
        return false;
    }

    public boolean a(int i2) {
        boolean z;
        View findFocus = findFocus();
        boolean z2 = false;
        View view = null;
        if (findFocus != this) {
            if (findFocus != null) {
                ViewParent parent = findFocus.getParent();
                while (true) {
                    if (!(parent instanceof ViewGroup)) {
                        z = false;
                        break;
                    } else if (parent == this) {
                        z = true;
                        break;
                    } else {
                        parent = parent.getParent();
                    }
                }
                if (!z) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(findFocus.getClass().getSimpleName());
                    for (ViewParent parent2 = findFocus.getParent(); parent2 instanceof ViewGroup; parent2 = parent2.getParent()) {
                        sb.append(" => ");
                        sb.append(parent2.getClass().getSimpleName());
                    }
                    Log.e(s1, "arrowScroll tried to find focus based on non-child current focused view " + sb.toString());
                }
            }
            view = findFocus;
        }
        View findNextFocus = FocusFinder.getInstance().findNextFocus(this, view, i2);
        if (findNextFocus == null || findNextFocus == view) {
            if (i2 == 33 || i2 == 1) {
                z2 = g();
            } else if (i2 == 130 || i2 == 2) {
                z2 = f();
            }
        } else if (i2 == 33) {
            int i3 = a(this.r0, findNextFocus).top;
            int i4 = a(this.r0, view).top;
            if (view == null || i3 < i4) {
                z2 = findNextFocus.requestFocus();
            } else {
                z2 = g();
            }
        } else if (i2 == 130) {
            int i5 = a(this.r0, findNextFocus).bottom;
            int i6 = a(this.r0, view).bottom;
            if (view == null || i5 > i6) {
                z2 = findNextFocus.requestFocus();
            } else {
                z2 = f();
            }
        }
        if (z2) {
            playSoundEffect(SoundEffectConstants.getContantForFocusDirection(i2));
        }
        return z2;
    }

    private Rect a(Rect rect, View view) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            ViewGroup viewGroup = (ViewGroup) parent;
            rect.left += viewGroup.getLeft();
            rect.right += viewGroup.getRight();
            rect.top += viewGroup.getTop();
            rect.bottom += viewGroup.getBottom();
            parent = viewGroup.getParent();
        }
        return rect;
    }
}
