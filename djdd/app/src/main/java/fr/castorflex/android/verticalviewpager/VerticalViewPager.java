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
import android.support.v4.os.m;
import android.support.v4.os.n;
import android.support.v4.view.KeyEventCompat;
import android.support.v4.view.ViewPager;
import android.support.v4.view.a0;
import android.support.v4.view.b0;
import android.support.v4.view.c0;
import android.support.v4.view.v;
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
import com.pgl.sys.ces.out.ISdkLite;
import com.yalantis.ucrop.view.CropImageView;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* loaded from: classes.dex */
public class VerticalViewPager extends ViewGroup {
    public static final int SCROLL_STATE_DRAGGING = 1;
    public static final int SCROLL_STATE_IDLE = 0;
    public static final int SCROLL_STATE_SETTLING = 2;
    private static final String h0 = "ViewPager";
    private static final boolean i0 = false;
    private static final boolean j0 = false;
    private static final int k0 = 1;
    private static final int l0 = 600;
    private static final int m0 = 25;
    private static final int n0 = 16;
    private static final int o0 = 400;
    private static final int s0 = -1;
    private static final int t0 = 2;
    private static final int u0 = 0;
    private static final int v0 = 1;
    private static final int w0 = 2;
    private int A;
    private int B;
    private int C;
    private float D;
    private float E;
    private float F;
    private float G;
    private VelocityTracker I;
    private int J;
    private int K;
    private int L;
    private int M;
    private boolean N;
    private long O;
    private android.support.v4.widget.i P;
    private android.support.v4.widget.i Q;
    private boolean T;
    private int U;
    private ViewPager.i V;
    private ViewPager.i W;

    /* renamed from: a  reason: collision with root package name */
    private int f11689a;
    private g a0;
    private ViewPager.j b0;
    private Method c0;
    private int d0;

    /* renamed from: e  reason: collision with root package name */
    private v f11693e;
    private ArrayList<View> e0;

    /* renamed from: f  reason: collision with root package name */
    private int f11694f;

    /* renamed from: j  reason: collision with root package name */
    private Scroller f11698j;

    /* renamed from: k  reason: collision with root package name */
    private h f11699k;
    private int l;
    private Drawable m;
    private int n;
    private int o;
    private int r;
    private int s;
    private boolean t;
    private boolean u;
    private boolean v;
    private boolean x;
    private boolean y;
    private boolean z;
    private static final int[] p0 = {16842931};
    private static final Comparator<e> q0 = new a();
    private static final Interpolator r0 = new b();
    private static final i x0 = new i();

    /* renamed from: b  reason: collision with root package name */
    private final ArrayList<e> f11690b = new ArrayList<>();

    /* renamed from: c  reason: collision with root package name */
    private final e f11691c = new e();

    /* renamed from: d  reason: collision with root package name */
    private final Rect f11692d = new Rect();

    /* renamed from: g  reason: collision with root package name */
    private int f11695g = -1;

    /* renamed from: h  reason: collision with root package name */
    private Parcelable f11696h = null;

    /* renamed from: i  reason: collision with root package name */
    private ClassLoader f11697i = null;
    private float p = -3.4028235E38f;
    private float q = Float.MAX_VALUE;
    private int w = 1;
    private int H = -1;
    private boolean R = true;
    private boolean S = false;
    private final Runnable f0 = new c();
    private int g0 = 0;

    /* loaded from: classes.dex */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = m.a(new a());

        /* renamed from: a  reason: collision with root package name */
        int f11706a;

        /* renamed from: b  reason: collision with root package name */
        Parcelable f11707b;

        /* renamed from: c  reason: collision with root package name */
        ClassLoader f11708c;

        /* loaded from: classes.dex */
        static class a implements n<SavedState> {
            a() {
            }

            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            public SavedState[] newArray(int i2) {
                return new SavedState[i2];
            }
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "FragmentPager.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " position=" + this.f11706a + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i2) {
            super.writeToParcel(parcel, i2);
            parcel.writeInt(this.f11706a);
            parcel.writeParcelable(this.f11707b, i2);
        }

        SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel);
            classLoader = classLoader == null ? SavedState.class.getClassLoader() : classLoader;
            this.f11706a = parcel.readInt();
            this.f11707b = parcel.readParcelable(classLoader);
            this.f11708c = classLoader;
        }
    }

    /* loaded from: classes.dex */
    static class a implements Comparator<e> {
        a() {
        }

        /* renamed from: a */
        public int compare(e eVar, e eVar2) {
            return eVar.f11711b - eVar2.f11711b;
        }
    }

    /* loaded from: classes.dex */
    static class b implements Interpolator {
        b() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f2) {
            float f3 = f2 - 1.0f;
            return (f3 * f3 * f3 * f3 * f3) + 1.0f;
        }
    }

    /* loaded from: classes.dex */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            VerticalViewPager.this.f(0);
            VerticalViewPager.this.h();
        }
    }

    /* loaded from: classes.dex */
    interface d {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class e {

        /* renamed from: a  reason: collision with root package name */
        Object f11710a;

        /* renamed from: b  reason: collision with root package name */
        int f11711b;

        /* renamed from: c  reason: collision with root package name */
        boolean f11712c;

        /* renamed from: d  reason: collision with root package name */
        float f11713d;

        /* renamed from: e  reason: collision with root package name */
        float f11714e;

        e() {
        }
    }

    /* loaded from: classes.dex */
    interface g {
        void a(v vVar, v vVar2);
    }

    /* loaded from: classes.dex */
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
    /* loaded from: classes.dex */
    public static class i implements Comparator<View> {
        i() {
        }

        /* renamed from: a */
        public int compare(View view, View view2) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            LayoutParams layoutParams2 = (LayoutParams) view2.getLayoutParams();
            boolean z = layoutParams.f11700a;
            if (z != layoutParams2.f11700a) {
                return z ? 1 : -1;
            }
            return layoutParams.f11704e - layoutParams2.f11704e;
        }
    }

    public VerticalViewPager(Context context) {
        super(context);
        d();
    }

    private void c(boolean z) {
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            b0.a(getChildAt(i2), z ? 2 : 0, (Paint) null);
        }
    }

    private boolean e(int i2) {
        if (this.f11690b.size() == 0) {
            this.T = false;
            a(0, CropImageView.DEFAULT_ASPECT_RATIO, 0);
            if (this.T) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        e l = l();
        int k2 = k();
        int i3 = this.l;
        int i4 = k2 + i3;
        float f2 = k2;
        int i5 = l.f11711b;
        float f3 = ((i2 / f2) - l.f11714e) / (l.f11713d + (i3 / f2));
        this.T = false;
        a(i5, f3, (int) (i4 * f3));
        if (this.T) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(int i2) {
        if (this.g0 != i2) {
            this.g0 = i2;
            if (this.b0 != null) {
                c(i2 != 0);
            }
            ViewPager.i iVar = this.V;
            if (iVar != null) {
                iVar.onPageScrollStateChanged(i2);
            }
        }
    }

    private void j() {
        this.x = false;
        this.y = false;
        VelocityTracker velocityTracker = this.I;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.I = null;
        }
    }

    private int k() {
        return (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
    }

    private e l() {
        int i2;
        int k2 = k();
        float scrollY = k2 > 0 ? getScrollY() / k2 : CropImageView.DEFAULT_ASPECT_RATIO;
        float f2 = k2 > 0 ? this.l / k2 : CropImageView.DEFAULT_ASPECT_RATIO;
        e eVar = null;
        int i3 = 0;
        boolean z = true;
        int i4 = -1;
        float f3 = CropImageView.DEFAULT_ASPECT_RATIO;
        float f4 = CropImageView.DEFAULT_ASPECT_RATIO;
        while (i3 < this.f11690b.size()) {
            e eVar2 = this.f11690b.get(i3);
            if (!z && eVar2.f11711b != (i2 = i4 + 1)) {
                eVar2 = this.f11691c;
                eVar2.f11714e = f3 + f4 + f2;
                eVar2.f11711b = i2;
                eVar2.f11713d = this.f11693e.getPageWidth(eVar2.f11711b);
                i3--;
            }
            f3 = eVar2.f11714e;
            float f5 = eVar2.f11713d + f3 + f2;
            if (!z && scrollY < f3) {
                return eVar;
            }
            if (scrollY < f5 || i3 == this.f11690b.size() - 1) {
                return eVar2;
            }
            i4 = eVar2.f11711b;
            f4 = eVar2.f11713d;
            i3++;
            eVar = eVar2;
            z = false;
        }
        return eVar;
    }

    private void m() {
        int i2 = 0;
        while (i2 < getChildCount()) {
            if (!((LayoutParams) getChildAt(i2).getLayoutParams()).f11700a) {
                removeViewAt(i2);
                i2--;
            }
            i2++;
        }
    }

    private void n() {
        if (this.d0 != 0) {
            ArrayList<View> arrayList = this.e0;
            if (arrayList == null) {
                this.e0 = new ArrayList<>();
            } else {
                arrayList.clear();
            }
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                this.e0.add(getChildAt(i2));
            }
            Collections.sort(this.e0, x0);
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
                if (childAt.getVisibility() == 0 && (b2 = b(childAt)) != null && b2.f11711b == this.f11694f) {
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
            if (childAt.getVisibility() == 0 && (b2 = b(childAt)) != null && b2.f11711b == this.f11694f) {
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
        layoutParams2.f11700a |= view instanceof d;
        if (!this.t) {
            super.addView(view, i2, layoutParams);
        } else if (layoutParams2 == null || !layoutParams2.f11700a) {
            layoutParams2.f11703d = true;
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
        if (this.f11698j.isFinished() || !this.f11698j.computeScrollOffset()) {
            b(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.f11698j.getCurrX();
        int currY = this.f11698j.getCurrY();
        if (!(scrollX == currX && scrollY == currY)) {
            scrollTo(currX, currY);
            if (!e(currY)) {
                this.f11698j.abortAnimation();
                scrollTo(currX, 0);
            }
        }
        b0.l0(this);
    }

    void d() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        this.f11698j = new Scroller(context, r0);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f2 = context.getResources().getDisplayMetrics().density;
        this.C = c0.b(viewConfiguration);
        this.J = (int) (400.0f * f2);
        this.K = viewConfiguration.getScaledMaximumFlingVelocity();
        this.P = new android.support.v4.widget.i(context);
        this.Q = new android.support.v4.widget.i(context);
        this.L = (int) (25.0f * f2);
        this.M = (int) (2.0f * f2);
        this.A = (int) (f2 * 16.0f);
        b0.a(this, new f());
        if (b0.n(this) == 0) {
            b0.j(this, 1);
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
            if (childAt.getVisibility() == 0 && (b2 = b(childAt)) != null && b2.f11711b == this.f11694f && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        v vVar;
        super.draw(canvas);
        int z = b0.z(this);
        boolean z2 = false;
        if (z == 0 || (z == 1 && (vVar = this.f11693e) != null && vVar.getCount() > 1)) {
            if (!this.P.b()) {
                int save = canvas.save();
                int height = getHeight();
                int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
                canvas.translate(getPaddingLeft(), this.p * height);
                this.P.a(width, height);
                z2 = false | this.P.a(canvas);
                canvas.restoreToCount(save);
            }
            if (!this.Q.b()) {
                int save2 = canvas.save();
                int height2 = getHeight();
                int width2 = (getWidth() - getPaddingLeft()) - getPaddingRight();
                canvas.rotate(180.0f);
                canvas.translate((-width2) - getPaddingLeft(), (-(this.q + 1.0f)) * height2);
                this.Q.a(width2, height2);
                z2 |= this.Q.a(canvas);
                canvas.restoreToCount(save2);
            }
        } else {
            this.P.a();
            this.Q.a();
        }
        if (z2) {
            b0.l0(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.m;
        if (drawable != null && drawable.isStateful()) {
            drawable.setState(getDrawableState());
        }
    }

    boolean g() {
        int i2 = this.f11694f;
        if (i2 <= 0) {
            return false;
        }
        setCurrentItem(i2 - 1, true);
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

    public v getAdapter() {
        return this.f11693e;
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i2, int i3) {
        if (this.d0 == 2) {
            i3 = (i2 - 1) - i3;
        }
        return ((LayoutParams) this.e0.get(i3).getLayoutParams()).f11705f;
    }

    public int getCurrentItem() {
        return this.f11694f;
    }

    public int getOffscreenPageLimit() {
        return this.w;
    }

    public int getPageMargin() {
        return this.l;
    }

    void h() {
        d(this.f11694f);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.R = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.f0);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int height;
        float f2;
        super.onDraw(canvas);
        if (this.l > 0 && this.m != null && this.f11690b.size() > 0 && this.f11693e != null) {
            int scrollY = getScrollY();
            float height2 = getHeight();
            float f3 = this.l / height2;
            int i2 = 0;
            e eVar = this.f11690b.get(0);
            float f4 = eVar.f11714e;
            int size = this.f11690b.size();
            int i3 = this.f11690b.get(size - 1).f11711b;
            for (int i4 = eVar.f11711b; i4 < i3; i4++) {
                while (i4 > eVar.f11711b && i2 < size) {
                    i2++;
                    eVar = this.f11690b.get(i2);
                }
                if (i4 == eVar.f11711b) {
                    float f5 = eVar.f11714e;
                    float f6 = eVar.f11713d;
                    f2 = (f5 + f6) * height2;
                    f4 = f5 + f6 + f3;
                } else {
                    float pageWidth = this.f11693e.getPageWidth(i4);
                    f2 = (f4 + pageWidth) * height2;
                    f4 += pageWidth + f3;
                }
                int i5 = this.l;
                if (i5 + f2 > scrollY) {
                    f3 = f3;
                    this.m.setBounds(this.n, (int) f2, this.o, (int) (i5 + f2 + 0.5f));
                    this.m.draw(canvas);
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
        int action = motionEvent.getAction() & ISdkLite.REGION_UNSET;
        if (action == 3 || action == 1) {
            this.x = false;
            this.y = false;
            this.H = -1;
            VelocityTracker velocityTracker = this.I;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.I = null;
            }
            return false;
        }
        if (action != 0) {
            if (this.x) {
                return true;
            }
            if (this.y) {
                return false;
            }
        }
        if (action == 0) {
            float x = motionEvent.getX();
            this.F = x;
            this.D = x;
            float y = motionEvent.getY();
            this.G = y;
            this.E = y;
            this.H = android.support.v4.view.n.c(motionEvent, 0);
            this.y = false;
            this.f11698j.computeScrollOffset();
            if (this.g0 != 2 || Math.abs(this.f11698j.getFinalY() - this.f11698j.getCurrY()) <= this.M) {
                b(false);
                this.x = false;
            } else {
                this.f11698j.abortAnimation();
                this.v = false;
                h();
                this.x = true;
                d(true);
                f(1);
            }
        } else if (action == 2) {
            int i2 = this.H;
            if (i2 != -1) {
                int a2 = android.support.v4.view.n.a(motionEvent, i2);
                float e2 = android.support.v4.view.n.e(motionEvent, a2);
                float f2 = e2 - this.E;
                float abs = Math.abs(f2);
                float d2 = android.support.v4.view.n.d(motionEvent, a2);
                float abs2 = Math.abs(d2 - this.F);
                if (f2 == CropImageView.DEFAULT_ASPECT_RATIO || a(this.E, f2) || !a(this, false, (int) f2, (int) d2, (int) e2)) {
                    if (abs > this.C && abs * 0.5f > abs2) {
                        this.x = true;
                        d(true);
                        f(1);
                        this.E = f2 > CropImageView.DEFAULT_ASPECT_RATIO ? this.G + this.C : this.G - this.C;
                        this.D = d2;
                        e(true);
                    } else if (abs2 > this.C) {
                        this.y = true;
                    }
                    if (this.x && c(e2)) {
                        b0.l0(this);
                    }
                } else {
                    this.D = d2;
                    this.E = e2;
                    this.y = true;
                    return false;
                }
            }
        } else if (action == 6) {
            a(motionEvent);
        }
        if (this.I == null) {
            this.I = VelocityTracker.obtain();
        }
        this.I.addMovement(motionEvent);
        return this.x;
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
                if (layoutParams.f11700a) {
                    int i14 = layoutParams.f11701b;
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
                if (!layoutParams2.f11700a && (b2 = b(childAt2)) != null) {
                    float f2 = i18;
                    int i20 = ((int) (b2.f11714e * f2)) + paddingTop;
                    if (layoutParams2.f11703d) {
                        layoutParams2.f11703d = false;
                        childAt2.measure(View.MeasureSpec.makeMeasureSpec((i8 - i12) - i10, 1073741824), View.MeasureSpec.makeMeasureSpec((int) (f2 * layoutParams2.f11702c), 1073741824));
                    }
                    childAt2.layout(i12, i20, childAt2.getMeasuredWidth() + i12, childAt2.getMeasuredHeight() + i20);
                }
            }
        }
        this.n = i12;
        this.o = i8 - i10;
        this.U = i11;
        if (this.R) {
            z2 = false;
            a(this.f11694f, false, 0, false);
        } else {
            z2 = false;
        }
        this.R = z2;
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
            if (childAt.getVisibility() == 0 && (b2 = b(childAt)) != null && b2.f11711b == this.f11694f && childAt.requestFocus(i2, rect)) {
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
        v vVar = this.f11693e;
        if (vVar != null) {
            vVar.restoreState(savedState.f11707b, savedState.f11708c);
            a(savedState.f11706a, false, true);
            return;
        }
        this.f11695g = savedState.f11706a;
        this.f11696h = savedState.f11707b;
        this.f11697i = savedState.f11708c;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f11706a = this.f11694f;
        v vVar = this.f11693e;
        if (vVar != null) {
            savedState.f11707b = vVar.saveState();
        }
        return savedState;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        if (i3 != i5) {
            int i6 = this.l;
            a(i3, i5, i6, i6);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        v vVar;
        boolean z;
        boolean z2;
        if (this.N) {
            return true;
        }
        boolean z3 = false;
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || (vVar = this.f11693e) == null || vVar.getCount() == 0) {
            return false;
        }
        if (this.I == null) {
            this.I = VelocityTracker.obtain();
        }
        this.I.addMovement(motionEvent);
        int action = motionEvent.getAction() & ISdkLite.REGION_UNSET;
        if (action == 0) {
            this.f11698j.abortAnimation();
            this.v = false;
            h();
            float x = motionEvent.getX();
            this.F = x;
            this.D = x;
            float y = motionEvent.getY();
            this.G = y;
            this.E = y;
            this.H = android.support.v4.view.n.c(motionEvent, 0);
        } else if (action != 1) {
            if (action == 2) {
                if (!this.x) {
                    int a2 = android.support.v4.view.n.a(motionEvent, this.H);
                    float e2 = android.support.v4.view.n.e(motionEvent, a2);
                    float abs = Math.abs(e2 - this.E);
                    float d2 = android.support.v4.view.n.d(motionEvent, a2);
                    float abs2 = Math.abs(d2 - this.D);
                    if (abs > this.C && abs > abs2) {
                        this.x = true;
                        d(true);
                        float f2 = this.G;
                        this.E = e2 - f2 > CropImageView.DEFAULT_ASPECT_RATIO ? f2 + this.C : f2 - this.C;
                        this.D = d2;
                        f(1);
                        e(true);
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                }
                if (this.x) {
                    z3 = false | c(android.support.v4.view.n.e(motionEvent, android.support.v4.view.n.a(motionEvent, this.H)));
                }
            } else if (action != 3) {
                if (action == 5) {
                    int a3 = android.support.v4.view.n.a(motionEvent);
                    this.E = android.support.v4.view.n.e(motionEvent, a3);
                    this.H = android.support.v4.view.n.c(motionEvent, a3);
                } else if (action == 6) {
                    a(motionEvent);
                    this.E = android.support.v4.view.n.e(motionEvent, android.support.v4.view.n.a(motionEvent, this.H));
                }
            } else if (this.x) {
                a(this.f11694f, true, 0, false);
                this.H = -1;
                j();
                z = this.P.c();
                z2 = this.Q.c();
                z3 = z | z2;
            }
        } else if (this.x) {
            VelocityTracker velocityTracker = this.I;
            velocityTracker.computeCurrentVelocity(1000, this.K);
            int b2 = (int) a0.b(velocityTracker, this.H);
            this.v = true;
            int k2 = k();
            int scrollY = getScrollY();
            e l = l();
            a(a(l.f11711b, ((scrollY / k2) - l.f11714e) / l.f11713d, b2, (int) (android.support.v4.view.n.e(motionEvent, android.support.v4.view.n.a(motionEvent, this.H)) - this.G)), true, true, b2);
            this.H = -1;
            j();
            z = this.P.c();
            z2 = this.Q.c();
            z3 = z | z2;
        }
        if (z3) {
            b0.l0(this);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.t) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    public void setAdapter(v vVar) {
        v vVar2 = this.f11693e;
        if (vVar2 != null) {
            vVar2.unregisterDataSetObserver(this.f11699k);
            this.f11693e.startUpdate(this);
            for (int i2 = 0; i2 < this.f11690b.size(); i2++) {
                e eVar = this.f11690b.get(i2);
                this.f11693e.destroyItem(this, eVar.f11711b, eVar.f11710a);
            }
            this.f11693e.finishUpdate(this);
            this.f11690b.clear();
            m();
            this.f11694f = 0;
            scrollTo(0, 0);
        }
        v vVar3 = this.f11693e;
        this.f11693e = vVar;
        this.f11689a = 0;
        if (this.f11693e != null) {
            if (this.f11699k == null) {
                this.f11699k = new h(this, null);
            }
            this.f11693e.registerDataSetObserver(this.f11699k);
            this.v = false;
            boolean z = this.R;
            this.R = true;
            this.f11689a = this.f11693e.getCount();
            if (this.f11695g >= 0) {
                this.f11693e.restoreState(this.f11696h, this.f11697i);
                a(this.f11695g, false, true);
                this.f11695g = -1;
                this.f11696h = null;
                this.f11697i = null;
            } else if (!z) {
                h();
            } else {
                requestLayout();
            }
        }
        g gVar = this.a0;
        if (!(gVar == null || vVar3 == vVar)) {
            gVar.a(vVar3, vVar);
        }
    }

    public void setCurrentItem(int i2) {
        this.v = false;
        a(i2, !this.R, false);
    }

    public void setOffscreenPageLimit(int i2) {
        if (i2 < 1) {
            Log.w(h0, "Requested offscreen page limit " + i2 + " too small; defaulting to 1");
            i2 = 1;
        }
        if (i2 != this.w) {
            this.w = i2;
            h();
        }
    }

    public void setOnPageChangeListener(ViewPager.i iVar) {
        this.V = iVar;
    }

    public void setPageMargin(int i2) {
        int i3 = this.l;
        this.l = i2;
        int height = getHeight();
        a(height, height, i2, i3);
        requestLayout();
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.m = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    public void setPageTransformer(boolean z, ViewPager.j jVar) {
        if (Build.VERSION.SDK_INT >= 11) {
            int i2 = 1;
            boolean z2 = jVar != null;
            boolean z3 = z2 != (this.b0 != null);
            this.b0 = jVar;
            a(z2);
            if (z2) {
                if (z) {
                    i2 = 2;
                }
                this.d0 = i2;
            } else {
                this.d0 = 0;
            }
            if (z3) {
                h();
            }
        }
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.m;
    }

    /* loaded from: classes.dex */
    public static class LayoutParams extends ViewGroup.LayoutParams {

        /* renamed from: a  reason: collision with root package name */
        public boolean f11700a;

        /* renamed from: b  reason: collision with root package name */
        public int f11701b;

        /* renamed from: c  reason: collision with root package name */
        float f11702c = CropImageView.DEFAULT_ASPECT_RATIO;

        /* renamed from: d  reason: collision with root package name */
        boolean f11703d;

        /* renamed from: e  reason: collision with root package name */
        int f11704e;

        /* renamed from: f  reason: collision with root package name */
        int f11705f;

        public LayoutParams() {
            super(-1, -1);
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, VerticalViewPager.p0);
            this.f11701b = obtainStyledAttributes.getInteger(0, 48);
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
        float f3 = this.E - f2;
        this.E = f2;
        float scrollY = getScrollY() + f3;
        float k2 = k();
        float f4 = this.p * k2;
        float f5 = this.q * k2;
        boolean z2 = false;
        e eVar = this.f11690b.get(0);
        ArrayList<e> arrayList = this.f11690b;
        boolean z3 = true;
        e eVar2 = arrayList.get(arrayList.size() - 1);
        if (eVar.f11711b != 0) {
            f4 = eVar.f11714e * k2;
            z = false;
        } else {
            z = true;
        }
        if (eVar2.f11711b != this.f11693e.getCount() - 1) {
            f5 = eVar2.f11714e * k2;
            z3 = false;
        }
        if (scrollY < f4) {
            if (z) {
                z2 = this.P.a(Math.abs(f4 - scrollY) / k2);
            }
            scrollY = f4;
        } else if (scrollY > f5) {
            if (z3) {
                z2 = this.Q.a(Math.abs(scrollY - f5) / k2);
            }
            scrollY = f5;
        }
        int i2 = (int) scrollY;
        this.D += scrollY - i2;
        scrollTo(getScrollX(), i2);
        e(i2);
        return z2;
    }

    void a(g gVar) {
        this.a0 = gVar;
    }

    void b() {
        int count = this.f11693e.getCount();
        this.f11689a = count;
        boolean z = this.f11690b.size() < (this.w * 2) + 1 && this.f11690b.size() < count;
        int i2 = this.f11694f;
        int i3 = 0;
        boolean z2 = false;
        while (i3 < this.f11690b.size()) {
            e eVar = this.f11690b.get(i3);
            int itemPosition = this.f11693e.getItemPosition(eVar.f11710a);
            if (itemPosition != -1) {
                if (itemPosition == -2) {
                    this.f11690b.remove(i3);
                    i3--;
                    if (!z2) {
                        this.f11693e.startUpdate(this);
                        z2 = true;
                    }
                    this.f11693e.destroyItem(this, eVar.f11711b, eVar.f11710a);
                    int i4 = this.f11694f;
                    if (i4 == eVar.f11711b) {
                        i2 = Math.max(0, Math.min(i4, count - 1));
                    }
                } else {
                    int i5 = eVar.f11711b;
                    if (i5 != itemPosition) {
                        if (i5 == this.f11694f) {
                            i2 = itemPosition;
                        }
                        eVar.f11711b = itemPosition;
                    }
                }
                z = true;
            }
            i3++;
        }
        if (z2) {
            this.f11693e.finishUpdate(this);
        }
        Collections.sort(this.f11690b, q0);
        if (z) {
            int childCount = getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                LayoutParams layoutParams = (LayoutParams) getChildAt(i6).getLayoutParams();
                if (!layoutParams.f11700a) {
                    layoutParams.f11702c = CropImageView.DEFAULT_ASPECT_RATIO;
                }
            }
            a(i2, false, true);
            requestLayout();
        }
    }

    public void setCurrentItem(int i2, boolean z) {
        this.v = false;
        a(i2, z, false);
    }

    void a(int i2, boolean z, boolean z2) {
        a(i2, z, z2, 0);
    }

    void a(int i2, boolean z, boolean z2, int i3) {
        ViewPager.i iVar;
        ViewPager.i iVar2;
        v vVar = this.f11693e;
        if (vVar == null || vVar.getCount() <= 0) {
            e(false);
        } else if (z2 || this.f11694f != i2 || this.f11690b.size() == 0) {
            boolean z3 = true;
            if (i2 < 0) {
                i2 = 0;
            } else if (i2 >= this.f11693e.getCount()) {
                i2 = this.f11693e.getCount() - 1;
            }
            int i4 = this.w;
            int i5 = this.f11694f;
            if (i2 > i5 + i4 || i2 < i5 - i4) {
                for (int i6 = 0; i6 < this.f11690b.size(); i6++) {
                    this.f11690b.get(i6).f11712c = true;
                }
            }
            if (this.f11694f == i2) {
                z3 = false;
            }
            if (this.R) {
                this.f11694f = i2;
                if (z3 && (iVar2 = this.V) != null) {
                    iVar2.onPageSelected(i2);
                }
                if (z3 && (iVar = this.W) != null) {
                    iVar.onPageSelected(i2);
                }
                requestLayout();
                return;
            }
            d(i2);
            a(i2, z, i3, z3);
        } else {
            e(false);
        }
    }

    public void setPageMarginDrawable(int i2) {
        setPageMarginDrawable(getContext().getResources().getDrawable(i2));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class f extends android.support.v4.view.a {
        f() {
        }

        public void a(View view, android.support.v4.view.l0.c cVar) {
            VerticalViewPager.super.a(view, cVar);
            cVar.a(ViewPager.class.getName());
            cVar.s(b());
            if (VerticalViewPager.this.c(1)) {
                cVar.a((int) com.heytap.mcssdk.n.d.MESSAGE_BASE);
            }
            if (VerticalViewPager.this.c(-1)) {
                cVar.a((int) d.g.a.a.a.DEFAULT_SOCKET_BUFFER_SIZE);
            }
        }

        public void b(View view, AccessibilityEvent accessibilityEvent) {
            VerticalViewPager.super.b(view, accessibilityEvent);
            accessibilityEvent.setClassName(ViewPager.class.getName());
            android.support.v4.view.l0.e y = android.support.v4.view.l0.e.y();
            y.e(b());
            if (accessibilityEvent.getEventType() == 4096 && VerticalViewPager.this.f11693e != null) {
                y.d(VerticalViewPager.this.f11693e.getCount());
                y.c(VerticalViewPager.this.f11694f);
                y.j(VerticalViewPager.this.f11694f);
            }
        }

        public boolean a(View view, int i2, Bundle bundle) {
            if (VerticalViewPager.super.a(view, i2, bundle)) {
                return true;
            }
            if (i2 != 4096) {
                if (i2 != 8192 || !VerticalViewPager.this.c(-1)) {
                    return false;
                }
                VerticalViewPager verticalViewPager = VerticalViewPager.this;
                verticalViewPager.setCurrentItem(verticalViewPager.f11694f - 1);
                return true;
            } else if (!VerticalViewPager.this.c(1)) {
                return false;
            } else {
                VerticalViewPager verticalViewPager2 = VerticalViewPager.this;
                verticalViewPager2.setCurrentItem(verticalViewPager2.f11694f + 1);
                return true;
            }
        }

        private boolean b() {
            return VerticalViewPager.this.f11693e != null && VerticalViewPager.this.f11693e.getCount() > 1;
        }
    }

    boolean f() {
        v vVar = this.f11693e;
        if (vVar == null || this.f11694f >= vVar.getCount() - 1) {
            return false;
        }
        setCurrentItem(this.f11694f + 1, true);
        return true;
    }

    public boolean e() {
        return this.N;
    }

    private void e(boolean z) {
        if (this.u != z) {
            this.u = z;
        }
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
            Method dump skipped, instructions count: 631
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fr.castorflex.android.verticalviewpager.VerticalViewPager.d(int):void");
    }

    public void c() {
        if (this.N) {
            VelocityTracker velocityTracker = this.I;
            velocityTracker.computeCurrentVelocity(1000, this.K);
            int b2 = (int) a0.b(velocityTracker, this.H);
            this.v = true;
            int k2 = k();
            int scrollY = getScrollY();
            e l = l();
            a(a(l.f11711b, ((scrollY / k2) - l.f11714e) / l.f11713d, b2, (int) (this.E - this.G)), true, true, b2);
            j();
            this.N = false;
            return;
        }
        throw new IllegalStateException("No fake drag in progress. Call beginFakeDrag first.");
    }

    private void a(int i2, boolean z, int i3, boolean z2) {
        ViewPager.i iVar;
        ViewPager.i iVar2;
        ViewPager.i iVar3;
        ViewPager.i iVar4;
        e b2 = b(i2);
        int k2 = b2 != null ? (int) (k() * Math.max(this.p, Math.min(b2.f11714e, this.q))) : 0;
        if (z) {
            a(0, k2, i3);
            if (z2 && (iVar4 = this.V) != null) {
                iVar4.onPageSelected(i2);
            }
            if (z2 && (iVar3 = this.W) != null) {
                iVar3.onPageSelected(i2);
                return;
            }
            return;
        }
        if (z2 && (iVar2 = this.V) != null) {
            iVar2.onPageSelected(i2);
        }
        if (z2 && (iVar = this.W) != null) {
            iVar.onPageSelected(i2);
        }
        b(false);
        scrollTo(0, k2);
        e(k2);
    }

    e b(View view) {
        for (int i2 = 0; i2 < this.f11690b.size(); i2++) {
            e eVar = this.f11690b.get(i2);
            if (this.f11693e.isViewFromObject(view, eVar.f11710a)) {
                return eVar;
            }
        }
        return null;
    }

    e b(int i2) {
        for (int i3 = 0; i3 < this.f11690b.size(); i3++) {
            e eVar = this.f11690b.get(i3);
            if (eVar.f11711b == i2) {
                return eVar;
            }
        }
        return null;
    }

    private void b(boolean z) {
        boolean z2 = this.g0 == 2;
        if (z2) {
            e(false);
            this.f11698j.abortAnimation();
            int scrollX = getScrollX();
            int scrollY = getScrollY();
            int currX = this.f11698j.getCurrX();
            int currY = this.f11698j.getCurrY();
            if (!(scrollX == currX && scrollY == currY)) {
                scrollTo(currX, currY);
            }
        }
        this.v = false;
        boolean z3 = z2;
        for (int i2 = 0; i2 < this.f11690b.size(); i2++) {
            e eVar = this.f11690b.get(i2);
            if (eVar.f11712c) {
                eVar.f11712c = false;
                z3 = true;
            }
        }
        if (!z3) {
            return;
        }
        if (z) {
            b0.a(this, this.f0);
        } else {
            this.f0.run();
        }
    }

    public boolean c(int i2) {
        if (this.f11693e == null) {
            return false;
        }
        int k2 = k();
        int scrollY = getScrollY();
        return i2 < 0 ? scrollY > ((int) (((float) k2) * this.p)) : i2 > 0 && scrollY < ((int) (((float) k2) * this.q));
    }

    void a(boolean z) {
        if (Build.VERSION.SDK_INT >= 7) {
            if (this.c0 == null) {
                try {
                    this.c0 = ViewGroup.class.getDeclaredMethod("setChildrenDrawingOrderEnabled", Boolean.TYPE);
                } catch (NoSuchMethodException e2) {
                    Log.e(h0, "Can't find setChildrenDrawingOrderEnabled", e2);
                }
            }
            try {
                this.c0.invoke(this, Boolean.valueOf(z));
            } catch (Exception e3) {
                Log.e(h0, "Error changing children drawing order", e3);
            }
        }
    }

    ViewPager.i a(ViewPager.i iVar) {
        ViewPager.i iVar2 = this.W;
        this.W = iVar;
        return iVar2;
    }

    float a(float f2) {
        double d2;
        Double.isNaN(f2 - 0.5f);
        return (float) Math.sin((float) (d2 * 0.4712389167638204d));
    }

    public void b(float f2) {
        ArrayList<e> arrayList;
        if (this.N) {
            this.E += f2;
            float scrollY = getScrollY() - f2;
            float k2 = k();
            float f3 = this.p * k2;
            float f4 = this.q * k2;
            e eVar = this.f11690b.get(0);
            e eVar2 = this.f11690b.get(arrayList.size() - 1);
            if (eVar.f11711b != 0) {
                f3 = eVar.f11714e * k2;
            }
            if (eVar2.f11711b != this.f11693e.getCount() - 1) {
                f4 = eVar2.f11714e * k2;
            }
            if (scrollY < f3) {
                scrollY = f3;
            } else if (scrollY > f4) {
                scrollY = f4;
            }
            int i2 = (int) scrollY;
            this.E += scrollY - i2;
            scrollTo(getScrollX(), i2);
            e(i2);
            MotionEvent obtain = MotionEvent.obtain(this.O, SystemClock.uptimeMillis(), 2, CropImageView.DEFAULT_ASPECT_RATIO, this.E, 0);
            this.I.addMovement(obtain);
            obtain.recycle();
            return;
        }
        throw new IllegalStateException("No fake drag in progress. Call beginFakeDrag first.");
    }

    void a(int i2, int i3, int i4) {
        int i5;
        if (getChildCount() == 0) {
            e(false);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int i6 = i2 - scrollX;
        int i7 = i3 - scrollY;
        if (i6 == 0 && i7 == 0) {
            b(false);
            h();
            f(0);
            return;
        }
        e(true);
        f(2);
        int k2 = k();
        int i8 = k2 / 2;
        float f2 = k2;
        float f3 = i8;
        float a2 = f3 + (a(Math.min(1.0f, (Math.abs(i6) * 1.0f) / f2)) * f3);
        int abs = Math.abs(i4);
        if (abs > 0) {
            i5 = Math.round(Math.abs(a2 / abs) * 1000.0f) * 4;
        } else {
            i5 = (int) (((Math.abs(i6) / ((f2 * this.f11693e.getPageWidth(this.f11694f)) + this.l)) + 1.0f) * 100.0f);
        }
        this.f11698j.startScroll(scrollX, scrollY, i6, i7, Math.min(i5, (int) l0));
        b0.l0(this);
    }

    e a(int i2, int i3) {
        e eVar = new e();
        eVar.f11711b = i2;
        eVar.f11710a = this.f11693e.instantiateItem(this, i2);
        eVar.f11713d = this.f11693e.getPageWidth(i2);
        if (i3 < 0 || i3 >= this.f11690b.size()) {
            this.f11690b.add(eVar);
        } else {
            this.f11690b.add(i3, eVar);
        }
        return eVar;
    }

    private void a(e eVar, int i2, e eVar2) {
        int i3;
        int i4;
        e eVar3;
        e eVar4;
        int count = this.f11693e.getCount();
        int k2 = k();
        float f2 = k2 > 0 ? this.l / k2 : CropImageView.DEFAULT_ASPECT_RATIO;
        if (eVar2 != null) {
            int i5 = eVar2.f11711b;
            int i6 = eVar.f11711b;
            if (i5 < i6) {
                float f3 = eVar2.f11714e + eVar2.f11713d + f2;
                int i7 = i5 + 1;
                int i8 = 0;
                while (i7 <= eVar.f11711b && i8 < this.f11690b.size()) {
                    e eVar5 = this.f11690b.get(i8);
                    while (true) {
                        eVar4 = eVar5;
                        if (i7 <= eVar4.f11711b || i8 >= this.f11690b.size() - 1) {
                            break;
                        }
                        i8++;
                        eVar5 = this.f11690b.get(i8);
                    }
                    while (i7 < eVar4.f11711b) {
                        f3 += this.f11693e.getPageWidth(i7) + f2;
                        i7++;
                    }
                    eVar4.f11714e = f3;
                    f3 += eVar4.f11713d + f2;
                    i7++;
                }
            } else if (i5 > i6) {
                int size = this.f11690b.size() - 1;
                float f4 = eVar2.f11714e;
                while (true) {
                    i5--;
                    if (i5 < eVar.f11711b || size < 0) {
                        break;
                    }
                    e eVar6 = this.f11690b.get(size);
                    while (true) {
                        eVar3 = eVar6;
                        if (i5 >= eVar3.f11711b || size <= 0) {
                            break;
                        }
                        size--;
                        eVar6 = this.f11690b.get(size);
                    }
                    while (i5 > eVar3.f11711b) {
                        f4 -= this.f11693e.getPageWidth(i5) + f2;
                        i5--;
                    }
                    f4 -= eVar3.f11713d + f2;
                    eVar3.f11714e = f4;
                }
            }
        }
        int size2 = this.f11690b.size();
        float f5 = eVar.f11714e;
        int i9 = eVar.f11711b;
        int i10 = i9 - 1;
        this.p = i9 == 0 ? f5 : -3.4028235E38f;
        int i11 = count - 1;
        this.q = eVar.f11711b == i11 ? (eVar.f11714e + eVar.f11713d) - 1.0f : Float.MAX_VALUE;
        int i12 = i2 - 1;
        while (i12 >= 0) {
            e eVar7 = this.f11690b.get(i12);
            while (true) {
                i4 = eVar7.f11711b;
                if (i10 <= i4) {
                    break;
                }
                i10--;
                f5 -= this.f11693e.getPageWidth(i10) + f2;
            }
            f5 -= eVar7.f11713d + f2;
            eVar7.f11714e = f5;
            if (i4 == 0) {
                this.p = f5;
            }
            i12--;
            i10--;
        }
        float f6 = eVar.f11714e + eVar.f11713d + f2;
        int i13 = eVar.f11711b + 1;
        int i14 = i2 + 1;
        while (i14 < size2) {
            e eVar8 = this.f11690b.get(i14);
            while (true) {
                i3 = eVar8.f11711b;
                if (i13 >= i3) {
                    break;
                }
                i13++;
                f6 += this.f11693e.getPageWidth(i13) + f2;
            }
            if (i3 == i11) {
                this.q = (eVar8.f11713d + f6) - 1.0f;
            }
            eVar8.f11714e = f6;
            f6 += eVar8.f11713d + f2;
            i14++;
            i13++;
        }
        this.S = false;
    }

    private void d(boolean z) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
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
        if (i3 <= 0 || this.f11690b.isEmpty()) {
            e b2 = b(this.f11694f);
            int min = (int) ((b2 != null ? Math.min(b2.f11714e, this.q) : CropImageView.DEFAULT_ASPECT_RATIO) * ((i2 - getPaddingTop()) - getPaddingBottom()));
            if (min != getScrollY()) {
                b(false);
                scrollTo(getScrollX(), min);
                return;
            }
            return;
        }
        int scrollY = (int) ((getScrollY() / (((i3 - getPaddingTop()) - getPaddingBottom()) + i5)) * (((i2 - getPaddingTop()) - getPaddingBottom()) + i4));
        scrollTo(getScrollX(), scrollY);
        if (!this.f11698j.isFinished()) {
            this.f11698j.startScroll(0, scrollY, 0, (int) (b(this.f11694f).f11714e * i2), this.f11698j.getDuration() - this.f11698j.timePassed());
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
            int r0 = r11.U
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
            boolean r9 = r8.f11700a
            if (r9 != 0) goto L_0x002d
            goto L_0x006d
        L_0x002d:
            int r8 = r8.f11701b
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
            android.support.v4.view.ViewPager$i r0 = r11.V
            if (r0 == 0) goto L_0x0077
            r0.onPageScrolled(r12, r13, r14)
        L_0x0077:
            android.support.v4.view.ViewPager$i r0 = r11.W
            if (r0 == 0) goto L_0x007e
            r0.onPageScrolled(r12, r13, r14)
        L_0x007e:
            android.support.v4.view.ViewPager$j r12 = r11.b0
            if (r12 == 0) goto L_0x00af
            int r12 = r11.getScrollY()
            int r13 = r11.getChildCount()
        L_0x008a:
            if (r1 >= r13) goto L_0x00af
            android.view.View r14 = r11.getChildAt(r1)
            android.view.ViewGroup$LayoutParams r0 = r14.getLayoutParams()
            fr.castorflex.android.verticalviewpager.VerticalViewPager$LayoutParams r0 = (fr.castorflex.android.verticalviewpager.VerticalViewPager.LayoutParams) r0
            boolean r0 = r0.f11700a
            if (r0 == 0) goto L_0x009b
            goto L_0x00ac
        L_0x009b:
            int r0 = r14.getTop()
            int r0 = r0 - r12
            float r0 = (float) r0
            int r2 = r11.k()
            float r2 = (float) r2
            float r0 = r0 / r2
            android.support.v4.view.ViewPager$j r2 = r11.b0
            r2.a(r14, r0)
        L_0x00ac:
            int r1 = r1 + 1
            goto L_0x008a
        L_0x00af:
            r12 = 1
            r11.T = r12
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: fr.castorflex.android.verticalviewpager.VerticalViewPager.a(int, float, int):void");
    }

    private boolean a(float f2, float f3) {
        return (f2 < ((float) this.B) && f3 > CropImageView.DEFAULT_ASPECT_RATIO) || (f2 > ((float) (getHeight() - this.B)) && f3 < CropImageView.DEFAULT_ASPECT_RATIO);
    }

    private int a(int i2, float f2, int i3, int i4) {
        if (Math.abs(i4) <= this.L || Math.abs(i3) <= this.J) {
            i2 = (int) (i2 + f2 + (i2 >= this.f11694f ? 0.4f : 0.6f));
        } else if (i3 <= 0) {
            i2++;
        }
        if (this.f11690b.size() <= 0) {
            return i2;
        }
        ArrayList<e> arrayList = this.f11690b;
        return Math.max(this.f11690b.get(0).f11711b, Math.min(i2, arrayList.get(arrayList.size() - 1).f11711b));
    }

    public boolean a() {
        if (this.x) {
            return false;
        }
        this.N = true;
        f(1);
        this.E = CropImageView.DEFAULT_ASPECT_RATIO;
        this.G = CropImageView.DEFAULT_ASPECT_RATIO;
        VelocityTracker velocityTracker = this.I;
        if (velocityTracker == null) {
            this.I = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 0, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 0);
        this.I.addMovement(obtain);
        obtain.recycle();
        this.O = uptimeMillis;
        return true;
    }

    private void a(MotionEvent motionEvent) {
        int a2 = android.support.v4.view.n.a(motionEvent);
        if (android.support.v4.view.n.c(motionEvent, a2) == this.H) {
            int i2 = a2 == 0 ? 1 : 0;
            this.E = android.support.v4.view.n.e(motionEvent, i2);
            this.H = android.support.v4.view.n.c(motionEvent, i2);
            VelocityTracker velocityTracker = this.I;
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
        return z && b0.b(view, -i2);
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
                    Log.e(h0, "arrowScroll tried to find focus based on non-child current focused view " + sb.toString());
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
            int i3 = a(this.f11692d, findNextFocus).top;
            int i4 = a(this.f11692d, view).top;
            if (view == null || i3 < i4) {
                z2 = findNextFocus.requestFocus();
            } else {
                z2 = g();
            }
        } else if (i2 == 130) {
            int i5 = a(this.f11692d, findNextFocus).bottom;
            int i6 = a(this.f11692d, view).bottom;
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
