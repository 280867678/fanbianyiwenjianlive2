package androidx.viewpager.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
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
import android.widget.EdgeEffect;
import android.widget.Scroller;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.core.view.ViewCompat;
import androidx.core.view.n0;
import androidx.core.view.y;
import androidx.customview.view.AbsSavedState;
import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* loaded from: classes.dex */
public class ViewPager extends ViewGroup {
    private static final int A1 = 400;
    private static final int E1 = -1;
    private static final int F1 = 2;
    private static final int G1 = 0;
    private static final int H1 = 1;
    private static final int I1 = 2;
    public static final int K1 = 0;
    public static final int L1 = 1;
    public static final int M1 = 2;
    private static final String t1 = "ViewPager";
    private static final boolean u1 = false;
    private static final boolean v1 = false;
    private static final int w1 = 1;
    private static final int x1 = 600;
    private static final int y1 = 25;
    private static final int z1 = 16;
    private int A0;
    private Drawable B0;
    private int C0;
    private int D0;
    private int G0;
    private int H0;
    private boolean I0;
    private boolean J0;
    private boolean K0;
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
    private EdgeEffect d1;
    private EdgeEffect e1;
    private boolean h1;
    private int i1;
    private List<h> j1;
    private h k1;
    private h l1;
    private List<g> m1;
    private i n1;
    private int o0;
    private int o1;
    private int p1;
    private ArrayList<View> q1;
    androidx.viewpager.widget.a s0;
    int t0;
    private Scroller x0;
    private boolean y0;
    private j z0;
    static final int[] B1 = {16842931};
    private static final Comparator<e> C1 = new a();
    private static final Interpolator D1 = new b();
    private static final l J1 = new l();
    private final ArrayList<e> p0 = new ArrayList<>();
    private final e q0 = new e();
    private final Rect r0 = new Rect();
    private int u0 = -1;
    private Parcelable v0 = null;
    private ClassLoader w0 = null;
    private float E0 = -3.4028235E38f;
    private float F0 = Float.MAX_VALUE;
    private int L0 = 1;
    private int V0 = -1;
    private boolean f1 = true;
    private boolean g1 = false;
    private final Runnable r1 = new c();
    private int s1 = 0;

    @Target({ElementType.TYPE})
    @Inherited
    @Retention(RetentionPolicy.RUNTIME)
    /* loaded from: classes.dex */
    public @interface DecorView {
    }

    /* loaded from: classes.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        int o0;
        Parcelable p0;
        ClassLoader q0;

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

        public SavedState(@NonNull Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "FragmentPager.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " position=" + this.o0 + com.alipay.sdk.util.g.f3195d;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.o0);
            parcel.writeParcelable(this.p0, i);
        }

        SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            classLoader = classLoader == null ? SavedState.class.getClassLoader() : classLoader;
            this.o0 = parcel.readInt();
            this.p0 = parcel.readParcelable(classLoader);
            this.q0 = classLoader;
        }
    }

    /* loaded from: classes.dex */
    static class a implements Comparator<e> {
        a() {
        }

        /* renamed from: a */
        public int compare(e eVar, e eVar2) {
            return eVar.f2130b - eVar2.f2130b;
        }
    }

    /* loaded from: classes.dex */
    static class b implements Interpolator {
        b() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    }

    /* loaded from: classes.dex */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewPager.this.setScrollState(0);
            ViewPager.this.i();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class d implements y {

        /* renamed from: a  reason: collision with root package name */
        private final Rect f2127a = new Rect();

        d() {
        }

        @Override // androidx.core.view.y
        public n0 onApplyWindowInsets(View view, n0 n0Var) {
            n0 b2 = ViewCompat.b(view, n0Var);
            if (b2.u()) {
                return b2;
            }
            Rect rect = this.f2127a;
            rect.left = b2.m();
            rect.top = b2.o();
            rect.right = b2.n();
            rect.bottom = b2.l();
            int childCount = ViewPager.this.getChildCount();
            for (int i = 0; i < childCount; i++) {
                n0 a2 = ViewCompat.a(ViewPager.this.getChildAt(i), b2);
                rect.left = Math.min(a2.m(), rect.left);
                rect.top = Math.min(a2.o(), rect.top);
                rect.right = Math.min(a2.n(), rect.right);
                rect.bottom = Math.min(a2.l(), rect.bottom);
            }
            return b2.b(rect.left, rect.top, rect.right, rect.bottom);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class e {

        /* renamed from: a  reason: collision with root package name */
        Object f2129a;

        /* renamed from: b  reason: collision with root package name */
        int f2130b;

        /* renamed from: c  reason: collision with root package name */
        boolean f2131c;

        /* renamed from: d  reason: collision with root package name */
        float f2132d;
        float e;

        e() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class f extends androidx.core.view.a {
        f() {
        }

        private boolean canScroll() {
            androidx.viewpager.widget.a aVar = ViewPager.this.s0;
            return aVar != null && aVar.a() > 1;
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            androidx.viewpager.widget.a aVar;
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            accessibilityEvent.setClassName(ViewPager.class.getName());
            accessibilityEvent.setScrollable(canScroll());
            if (accessibilityEvent.getEventType() == 4096 && (aVar = ViewPager.this.s0) != null) {
                accessibilityEvent.setItemCount(aVar.a());
                accessibilityEvent.setFromIndex(ViewPager.this.t0);
                accessibilityEvent.setToIndex(ViewPager.this.t0);
            }
        }

        @Override // androidx.core.view.a
        public void onInitializeAccessibilityNodeInfo(View view, androidx.core.view.o0.d dVar) {
            super.onInitializeAccessibilityNodeInfo(view, dVar);
            dVar.a((CharSequence) ViewPager.class.getName());
            dVar.s(canScroll());
            if (ViewPager.this.canScrollHorizontally(1)) {
                dVar.a(4096);
            }
            if (ViewPager.this.canScrollHorizontally(-1)) {
                dVar.a(8192);
            }
        }

        @Override // androidx.core.view.a
        public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            if (super.performAccessibilityAction(view, i, bundle)) {
                return true;
            }
            if (i != 4096) {
                if (i != 8192 || !ViewPager.this.canScrollHorizontally(-1)) {
                    return false;
                }
                ViewPager viewPager = ViewPager.this;
                viewPager.setCurrentItem(viewPager.t0 - 1);
                return true;
            } else if (!ViewPager.this.canScrollHorizontally(1)) {
                return false;
            } else {
                ViewPager viewPager2 = ViewPager.this;
                viewPager2.setCurrentItem(viewPager2.t0 + 1);
                return true;
            }
        }
    }

    /* loaded from: classes.dex */
    public interface g {
        void a(@NonNull ViewPager viewPager, @Nullable androidx.viewpager.widget.a aVar, @Nullable androidx.viewpager.widget.a aVar2);
    }

    /* loaded from: classes.dex */
    public interface h {
        void onPageScrollStateChanged(int i);

        void onPageScrolled(int i, float f, @Px int i2);

        void onPageSelected(int i);
    }

    /* loaded from: classes.dex */
    public interface i {
        void transformPage(@NonNull View view, float f);
    }

    /* loaded from: classes.dex */
    private class j extends DataSetObserver {
        j() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            ViewPager.this.c();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            ViewPager.this.c();
        }
    }

    /* loaded from: classes.dex */
    public static class k implements h {
        @Override // androidx.viewpager.widget.ViewPager.h
        public void onPageScrollStateChanged(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public void onPageScrolled(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public void onPageSelected(int i) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class l implements Comparator<View> {
        l() {
        }

        /* renamed from: a */
        public int compare(View view, View view2) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            LayoutParams layoutParams2 = (LayoutParams) view2.getLayoutParams();
            boolean z = layoutParams.f2123a;
            if (z != layoutParams2.f2123a) {
                return z ? 1 : -1;
            }
            return layoutParams.e - layoutParams2.e;
        }
    }

    public ViewPager(@NonNull Context context) {
        super(context);
        e();
    }

    private void d(int i2) {
        h hVar = this.k1;
        if (hVar != null) {
            hVar.onPageSelected(i2);
        }
        List<h> list = this.j1;
        if (list != null) {
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                h hVar2 = this.j1.get(i3);
                if (hVar2 != null) {
                    hVar2.onPageSelected(i2);
                }
            }
        }
        h hVar3 = this.l1;
        if (hVar3 != null) {
            hVar3.onPageSelected(i2);
        }
    }

    private boolean f(int i2) {
        if (this.p0.size() != 0) {
            e k2 = k();
            int clientWidth = getClientWidth();
            int i3 = this.A0;
            int i4 = clientWidth + i3;
            float f2 = clientWidth;
            int i5 = k2.f2130b;
            float f3 = ((i2 / f2) - k2.e) / (k2.f2132d + (i3 / f2));
            this.h1 = false;
            a(i5, f3, (int) (i4 * f3));
            if (this.h1) {
                return true;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        } else if (this.f1) {
            return false;
        } else {
            this.h1 = false;
            a(0, 0.0f, 0);
            if (this.h1) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private void j() {
        this.M0 = false;
        this.N0 = false;
        VelocityTracker velocityTracker = this.W0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.W0 = null;
        }
    }

    private e k() {
        int i2;
        int clientWidth = getClientWidth();
        float scrollX = clientWidth > 0 ? getScrollX() / clientWidth : 0.0f;
        float f2 = clientWidth > 0 ? this.A0 / clientWidth : 0.0f;
        e eVar = null;
        int i3 = 0;
        boolean z = true;
        int i4 = -1;
        float f3 = 0.0f;
        float f4 = 0.0f;
        while (i3 < this.p0.size()) {
            e eVar2 = this.p0.get(i3);
            if (!z && eVar2.f2130b != (i2 = i4 + 1)) {
                eVar2 = this.q0;
                eVar2.e = f3 + f4 + f2;
                eVar2.f2130b = i2;
                eVar2.f2132d = this.s0.b(eVar2.f2130b);
                i3--;
            }
            f3 = eVar2.e;
            float f5 = eVar2.f2132d + f3 + f2;
            if (!z && scrollX < f3) {
                return eVar;
            }
            if (scrollX < f5 || i3 == this.p0.size() - 1) {
                return eVar2;
            }
            i4 = eVar2.f2130b;
            f4 = eVar2.f2132d;
            i3++;
            eVar = eVar2;
            z = false;
        }
        return eVar;
    }

    private void l() {
        int i2 = 0;
        while (i2 < getChildCount()) {
            if (!((LayoutParams) getChildAt(i2).getLayoutParams()).f2123a) {
                removeViewAt(i2);
                i2--;
            }
            i2++;
        }
    }

    private boolean m() {
        this.V0 = -1;
        j();
        this.d1.onRelease();
        this.e1.onRelease();
        return this.d1.isFinished() || this.e1.isFinished();
    }

    private void n() {
        if (this.p1 != 0) {
            ArrayList<View> arrayList = this.q1;
            if (arrayList == null) {
                this.q1 = new ArrayList<>();
            } else {
                arrayList.clear();
            }
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                this.q1.add(getChildAt(i2));
            }
            Collections.sort(this.q1, J1);
        }
    }

    private void setScrollingCacheEnabled(boolean z) {
        if (this.J0 != z) {
            this.J0 = z;
        }
    }

    public void a(@NonNull g gVar) {
        if (this.m1 == null) {
            this.m1 = new ArrayList();
        }
        this.m1.add(gVar);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i2, int i3) {
        e b2;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i4 = 0; i4 < getChildCount(); i4++) {
                View childAt = getChildAt(i4);
                if (childAt.getVisibility() == 0 && (b2 = b(childAt)) != null && b2.f2130b == this.t0) {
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
            if (childAt.getVisibility() == 0 && (b2 = b(childAt)) != null && b2.f2130b == this.t0) {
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
        layoutParams2.f2123a |= c(view);
        if (!this.I0) {
            super.addView(view, i2, layoutParams);
        } else if (layoutParams2 == null || !layoutParams2.f2123a) {
            layoutParams2.f2126d = true;
            addViewInLayout(view, i2, layoutParams);
        } else {
            throw new IllegalStateException("Cannot add pager decor view during layout");
        }
    }

    public void b(@NonNull g gVar) {
        List<g> list = this.m1;
        if (list != null) {
            list.remove(gVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public h c(h hVar) {
        h hVar2 = this.l1;
        this.l1 = hVar;
        return hVar2;
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i2) {
        if (this.s0 == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        return i2 < 0 ? scrollX > ((int) (((float) clientWidth) * this.E0)) : i2 > 0 && scrollX < ((int) (((float) clientWidth) * this.F0));
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof LayoutParams) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        this.y0 = true;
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
            if (!f(currX)) {
                this.x0.abortAnimation();
                scrollTo(0, currY);
            }
        }
        ViewCompat.x0(this);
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
            if (childAt.getVisibility() == 0 && (b2 = b(childAt)) != null && b2.f2130b == this.t0 && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        androidx.viewpager.widget.a aVar;
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        boolean z = false;
        if (overScrollMode == 0 || (overScrollMode == 1 && (aVar = this.s0) != null && aVar.a() > 1)) {
            if (!this.d1.isFinished()) {
                int save = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate((-height) + getPaddingTop(), this.E0 * width);
                this.d1.setSize(height, width);
                z = false | this.d1.draw(canvas);
                canvas.restoreToCount(save);
            }
            if (!this.e1.isFinished()) {
                int save2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.F0 + 1.0f)) * width2);
                this.e1.setSize(height2, width2);
                z |= this.e1.draw(canvas);
                canvas.restoreToCount(save2);
            }
        } else {
            this.d1.finish();
            this.e1.finish();
        }
        if (z) {
            ViewCompat.x0(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.B0;
        if (drawable != null && drawable.isStateful()) {
            drawable.setState(getDrawableState());
        }
    }

    void e() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        this.x0 = new Scroller(context, D1);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f2 = context.getResources().getDisplayMetrics().density;
        this.Q0 = viewConfiguration.getScaledPagingTouchSlop();
        this.X0 = (int) (400.0f * f2);
        this.Y0 = viewConfiguration.getScaledMaximumFlingVelocity();
        this.d1 = new EdgeEffect(context);
        this.e1 = new EdgeEffect(context);
        this.Z0 = (int) (25.0f * f2);
        this.a1 = (int) (2.0f * f2);
        this.O0 = (int) (f2 * 16.0f);
        ViewCompat.a(this, new f());
        if (ViewCompat.u(this) == 0) {
            ViewCompat.l((View) this, 1);
        }
        ViewCompat.a(this, new d());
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

    @Nullable
    public androidx.viewpager.widget.a getAdapter() {
        return this.s0;
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i2, int i3) {
        if (this.p1 == 2) {
            i3 = (i2 - 1) - i3;
        }
        return ((LayoutParams) this.q1.get(i3).getLayoutParams()).f;
    }

    public int getCurrentItem() {
        return this.t0;
    }

    public int getOffscreenPageLimit() {
        return this.L0;
    }

    public int getPageMargin() {
        return this.A0;
    }

    boolean h() {
        androidx.viewpager.widget.a aVar = this.s0;
        if (aVar == null || this.t0 >= aVar.a() - 1) {
            return false;
        }
        a(this.t0 + 1, true);
        return true;
    }

    void i() {
        c(this.t0);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f1 = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.r1);
        Scroller scroller = this.x0;
        if (scroller != null && !scroller.isFinished()) {
            this.x0.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int width;
        float f2;
        super.onDraw(canvas);
        if (this.A0 > 0 && this.B0 != null && this.p0.size() > 0 && this.s0 != null) {
            int scrollX = getScrollX();
            float width2 = getWidth();
            float f3 = this.A0 / width2;
            int i2 = 0;
            e eVar = this.p0.get(0);
            float f4 = eVar.e;
            int size = this.p0.size();
            int i3 = this.p0.get(size - 1).f2130b;
            for (int i4 = eVar.f2130b; i4 < i3; i4++) {
                while (i4 > eVar.f2130b && i2 < size) {
                    i2++;
                    eVar = this.p0.get(i2);
                }
                if (i4 == eVar.f2130b) {
                    float f5 = eVar.e;
                    float f6 = eVar.f2132d;
                    f2 = (f5 + f6) * width2;
                    f4 = f5 + f6 + f3;
                } else {
                    float b2 = this.s0.b(i4);
                    f2 = (f4 + b2) * width2;
                    f4 += b2 + f3;
                }
                if (this.A0 + f2 > scrollX) {
                    f3 = f3;
                    this.B0.setBounds(Math.round(f2), this.C0, Math.round(this.A0 + f2), this.D0);
                    this.B0.draw(canvas);
                } else {
                    f3 = f3;
                }
                if (f2 > scrollX + width) {
                    return;
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1) {
            m();
            return false;
        }
        if (action != 0) {
            if (this.M0) {
                return true;
            }
            if (this.N0) {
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
            this.V0 = motionEvent.getPointerId(0);
            this.N0 = false;
            this.y0 = true;
            this.x0.computeScrollOffset();
            if (this.s1 != 2 || Math.abs(this.x0.getFinalX() - this.x0.getCurrX()) <= this.a1) {
                a(false);
                this.M0 = false;
            } else {
                this.x0.abortAnimation();
                this.K0 = false;
                i();
                this.M0 = true;
                c(true);
                setScrollState(1);
            }
        } else if (action == 2) {
            int i2 = this.V0;
            if (i2 != -1) {
                int findPointerIndex = motionEvent.findPointerIndex(i2);
                float x2 = motionEvent.getX(findPointerIndex);
                float f2 = x2 - this.R0;
                float abs = Math.abs(f2);
                float y2 = motionEvent.getY(findPointerIndex);
                float abs2 = Math.abs(y2 - this.U0);
                int i3 = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
                if (i3 == 0 || a(this.R0, f2) || !a(this, false, (int) f2, (int) x2, (int) y2)) {
                    if (abs > this.Q0 && abs * 0.5f > abs2) {
                        this.M0 = true;
                        c(true);
                        setScrollState(1);
                        float f3 = this.T0;
                        float f4 = this.Q0;
                        this.R0 = i3 > 0 ? f3 + f4 : f3 - f4;
                        this.S0 = y2;
                        setScrollingCacheEnabled(true);
                    } else if (abs2 > this.Q0) {
                        this.N0 = true;
                    }
                    if (this.M0 && c(x2)) {
                        ViewCompat.x0(this);
                    }
                } else {
                    this.R0 = x2;
                    this.S0 = y2;
                    this.N0 = true;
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
        return this.M0;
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
        int scrollX = getScrollX();
        int i10 = paddingBottom;
        int i11 = 0;
        int i12 = paddingTop;
        int i13 = paddingLeft;
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.f2123a) {
                    int i15 = layoutParams.f2124b;
                    int i16 = i15 & 7;
                    int i17 = i15 & 112;
                    if (i16 == 1) {
                        i6 = Math.max((i8 - childAt.getMeasuredWidth()) / 2, i13);
                    } else if (i16 == 3) {
                        i13 = childAt.getMeasuredWidth() + i13;
                        i6 = i13;
                    } else if (i16 != 5) {
                        i6 = i13;
                    } else {
                        i6 = (i8 - paddingRight) - childAt.getMeasuredWidth();
                        paddingRight += childAt.getMeasuredWidth();
                    }
                    if (i17 == 16) {
                        i7 = Math.max((i9 - childAt.getMeasuredHeight()) / 2, i12);
                    } else if (i17 == 48) {
                        i12 = childAt.getMeasuredHeight() + i12;
                        i7 = i12;
                    } else if (i17 != 80) {
                        i7 = i12;
                    } else {
                        i7 = (i9 - i10) - childAt.getMeasuredHeight();
                        i10 += childAt.getMeasuredHeight();
                    }
                    int i18 = i6 + scrollX;
                    childAt.layout(i18, i7, childAt.getMeasuredWidth() + i18, i7 + childAt.getMeasuredHeight());
                    i11++;
                }
            }
        }
        int i19 = (i8 - i13) - paddingRight;
        for (int i20 = 0; i20 < childCount; i20++) {
            View childAt2 = getChildAt(i20);
            if (childAt2.getVisibility() != 8) {
                LayoutParams layoutParams2 = (LayoutParams) childAt2.getLayoutParams();
                if (!layoutParams2.f2123a && (b2 = b(childAt2)) != null) {
                    float f2 = i19;
                    int i21 = ((int) (b2.e * f2)) + i13;
                    if (layoutParams2.f2126d) {
                        layoutParams2.f2126d = false;
                        childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (f2 * layoutParams2.f2125c), 1073741824), View.MeasureSpec.makeMeasureSpec((i9 - i12) - i10, 1073741824));
                    }
                    childAt2.layout(i21, i12, childAt2.getMeasuredWidth() + i21, childAt2.getMeasuredHeight() + i12);
                }
            }
        }
        this.C0 = i12;
        this.D0 = i9 - i10;
        this.i1 = i11;
        if (this.f1) {
            z2 = false;
            a(this.t0, false, 0, false);
        } else {
            z2 = false;
        }
        this.f1 = z2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00aa  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMeasure(int r14, int r15) {
        /*
            Method dump skipped, instructions count: 246
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.onMeasure(int, int):void");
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
            if (childAt.getVisibility() == 0 && (b2 = b(childAt)) != null && b2.f2130b == this.t0 && childAt.requestFocus(i2, rect)) {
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
        if (i2 != i4) {
            int i6 = this.A0;
            a(i2, i4, i6, i6);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        androidx.viewpager.widget.a aVar;
        if (this.b1) {
            return true;
        }
        boolean z = false;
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
            this.K0 = false;
            i();
            float x = motionEvent.getX();
            this.T0 = x;
            this.R0 = x;
            float y = motionEvent.getY();
            this.U0 = y;
            this.S0 = y;
            this.V0 = motionEvent.getPointerId(0);
        } else if (action != 1) {
            if (action == 2) {
                if (!this.M0) {
                    int findPointerIndex = motionEvent.findPointerIndex(this.V0);
                    if (findPointerIndex == -1) {
                        z = m();
                    } else {
                        float x2 = motionEvent.getX(findPointerIndex);
                        float abs = Math.abs(x2 - this.R0);
                        float y2 = motionEvent.getY(findPointerIndex);
                        float abs2 = Math.abs(y2 - this.S0);
                        if (abs > this.Q0 && abs > abs2) {
                            this.M0 = true;
                            c(true);
                            float f2 = this.T0;
                            this.R0 = x2 - f2 > 0.0f ? f2 + this.Q0 : f2 - this.Q0;
                            this.S0 = y2;
                            setScrollState(1);
                            setScrollingCacheEnabled(true);
                            ViewParent parent = getParent();
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                        }
                    }
                }
                if (this.M0) {
                    z = false | c(motionEvent.getX(motionEvent.findPointerIndex(this.V0)));
                }
            } else if (action != 3) {
                if (action == 5) {
                    int actionIndex = motionEvent.getActionIndex();
                    this.R0 = motionEvent.getX(actionIndex);
                    this.V0 = motionEvent.getPointerId(actionIndex);
                } else if (action == 6) {
                    a(motionEvent);
                    this.R0 = motionEvent.getX(motionEvent.findPointerIndex(this.V0));
                }
            } else if (this.M0) {
                a(this.t0, true, 0, false);
                z = m();
            }
        } else if (this.M0) {
            VelocityTracker velocityTracker = this.W0;
            velocityTracker.computeCurrentVelocity(1000, this.Y0);
            int xVelocity = (int) velocityTracker.getXVelocity(this.V0);
            this.K0 = true;
            int clientWidth = getClientWidth();
            int scrollX = getScrollX();
            e k2 = k();
            float f3 = clientWidth;
            a(a(k2.f2130b, ((scrollX / f3) - k2.e) / (k2.f2132d + (this.A0 / f3)), xVelocity, (int) (motionEvent.getX(motionEvent.findPointerIndex(this.V0)) - this.T0)), true, true, xVelocity);
            z = m();
        }
        if (z) {
            ViewCompat.x0(this);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.I0) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    public void setAdapter(@Nullable androidx.viewpager.widget.a aVar) {
        androidx.viewpager.widget.a aVar2 = this.s0;
        if (aVar2 != null) {
            aVar2.b((DataSetObserver) null);
            this.s0.b((ViewGroup) this);
            for (int i2 = 0; i2 < this.p0.size(); i2++) {
                e eVar = this.p0.get(i2);
                this.s0.a((ViewGroup) this, eVar.f2130b, eVar.f2129a);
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
            if (this.z0 == null) {
                this.z0 = new j();
            }
            this.s0.b(this.z0);
            this.K0 = false;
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
                i();
            } else {
                requestLayout();
            }
        }
        List<g> list = this.m1;
        if (!(list == null || list.isEmpty())) {
            int size = this.m1.size();
            for (int i3 = 0; i3 < size; i3++) {
                this.m1.get(i3).a(this, aVar3, aVar);
            }
        }
    }

    public void setCurrentItem(int i2) {
        this.K0 = false;
        a(i2, !this.f1, false);
    }

    public void setOffscreenPageLimit(int i2) {
        if (i2 < 1) {
            Log.w(t1, "Requested offscreen page limit " + i2 + " too small; defaulting to 1");
            i2 = 1;
        }
        if (i2 != this.L0) {
            this.L0 = i2;
            i();
        }
    }

    @Deprecated
    public void setOnPageChangeListener(h hVar) {
        this.k1 = hVar;
    }

    public void setPageMargin(int i2) {
        int i3 = this.A0;
        this.A0 = i2;
        int width = getWidth();
        a(width, width, i2, i3);
        requestLayout();
    }

    public void setPageMarginDrawable(@Nullable Drawable drawable) {
        this.B0 = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    void setScrollState(int i2) {
        if (this.s1 != i2) {
            this.s1 = i2;
            if (this.n1 != null) {
                b(i2 != 0);
            }
            e(i2);
        }
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.B0;
    }

    /* loaded from: classes.dex */
    public static class LayoutParams extends ViewGroup.LayoutParams {

        /* renamed from: a  reason: collision with root package name */
        public boolean f2123a;

        /* renamed from: b  reason: collision with root package name */
        public int f2124b;

        /* renamed from: c  reason: collision with root package name */
        float f2125c = 0.0f;

        /* renamed from: d  reason: collision with root package name */
        boolean f2126d;
        int e;
        int f;

        public LayoutParams() {
            super(-1, -1);
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ViewPager.B1);
            this.f2124b = obtainStyledAttributes.getInteger(0, 48);
            obtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public void b(@NonNull h hVar) {
        List<h> list = this.j1;
        if (list != null) {
            list.remove(hVar);
        }
    }

    void c() {
        int a2 = this.s0.a();
        this.o0 = a2;
        boolean z = this.p0.size() < (this.L0 * 2) + 1 && this.p0.size() < a2;
        int i2 = this.t0;
        int i3 = 0;
        boolean z2 = false;
        while (i3 < this.p0.size()) {
            e eVar = this.p0.get(i3);
            int a3 = this.s0.a(eVar.f2129a);
            if (a3 != -1) {
                if (a3 == -2) {
                    this.p0.remove(i3);
                    i3--;
                    if (!z2) {
                        this.s0.b((ViewGroup) this);
                        z2 = true;
                    }
                    this.s0.a((ViewGroup) this, eVar.f2130b, eVar.f2129a);
                    int i4 = this.t0;
                    if (i4 == eVar.f2130b) {
                        i2 = Math.max(0, Math.min(i4, a2 - 1));
                    }
                } else {
                    int i5 = eVar.f2130b;
                    if (i5 != a3) {
                        if (i5 == this.t0) {
                            i2 = a3;
                        }
                        eVar.f2130b = a3;
                    }
                }
                z = true;
            }
            i3++;
        }
        if (z2) {
            this.s0.a((ViewGroup) this);
        }
        Collections.sort(this.p0, C1);
        if (z) {
            int childCount = getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                LayoutParams layoutParams = (LayoutParams) getChildAt(i6).getLayoutParams();
                if (!layoutParams.f2123a) {
                    layoutParams.f2125c = 0.0f;
                }
            }
            a(i2, false, true);
            requestLayout();
        }
    }

    public void a(int i2, boolean z) {
        this.K0 = false;
        a(i2, z, false);
    }

    public void b() {
        List<h> list = this.j1;
        if (list != null) {
            list.clear();
        }
    }

    public void setPageMarginDrawable(@DrawableRes int i2) {
        setPageMarginDrawable(androidx.core.content.c.c(getContext(), i2));
    }

    void a(int i2, boolean z, boolean z2) {
        a(i2, z, z2, 0);
    }

    void a(int i2, boolean z, boolean z2, int i3) {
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
            int i4 = this.L0;
            int i5 = this.t0;
            if (i2 > i5 + i4 || i2 < i5 - i4) {
                for (int i6 = 0; i6 < this.p0.size(); i6++) {
                    this.p0.get(i6).f2131c = true;
                }
            }
            if (this.t0 == i2) {
                z3 = false;
            }
            if (this.f1) {
                this.t0 = i2;
                if (z3) {
                    d(i2);
                }
                requestLayout();
                return;
            }
            c(i2);
            a(i2, z, i3, z3);
        } else {
            setScrollingCacheEnabled(false);
        }
    }

    void b(int i2, int i3) {
        a(i2, i3, 0);
    }

    e b(View view) {
        for (int i2 = 0; i2 < this.p0.size(); i2++) {
            e eVar = this.p0.get(i2);
            if (this.s0.a(view, eVar.f2129a)) {
                return eVar;
            }
        }
        return null;
    }

    public void d() {
        if (this.b1) {
            if (this.s0 != null) {
                VelocityTracker velocityTracker = this.W0;
                velocityTracker.computeCurrentVelocity(1000, this.Y0);
                int xVelocity = (int) velocityTracker.getXVelocity(this.V0);
                this.K0 = true;
                int clientWidth = getClientWidth();
                int scrollX = getScrollX();
                e k2 = k();
                a(a(k2.f2130b, ((scrollX / clientWidth) - k2.e) / k2.f2132d, xVelocity, (int) (this.R0 - this.T0)), true, true, xVelocity);
            }
            j();
            this.b1 = false;
            return;
        }
        throw new IllegalStateException("No fake drag in progress. Call beginFakeDrag first.");
    }

    e b(int i2) {
        for (int i3 = 0; i3 < this.p0.size(); i3++) {
            e eVar = this.p0.get(i3);
            if (eVar.f2130b == i2) {
                return eVar;
            }
        }
        return null;
    }

    private void b(int i2, float f2, int i3) {
        h hVar = this.k1;
        if (hVar != null) {
            hVar.onPageScrolled(i2, f2, i3);
        }
        List<h> list = this.j1;
        if (list != null) {
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                h hVar2 = this.j1.get(i4);
                if (hVar2 != null) {
                    hVar2.onPageScrolled(i2, f2, i3);
                }
            }
        }
        h hVar3 = this.l1;
        if (hVar3 != null) {
            hVar3.onPageScrolled(i2, f2, i3);
        }
    }

    public boolean f() {
        return this.b1;
    }

    public ViewPager(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        e();
    }

    private void e(int i2) {
        h hVar = this.k1;
        if (hVar != null) {
            hVar.onPageScrollStateChanged(i2);
        }
        List<h> list = this.j1;
        if (list != null) {
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                h hVar2 = this.j1.get(i3);
                if (hVar2 != null) {
                    hVar2.onPageScrollStateChanged(i2);
                }
            }
        }
        h hVar3 = this.l1;
        if (hVar3 != null) {
            hVar3.onPageScrollStateChanged(i2);
        }
    }

    private void b(boolean z) {
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            getChildAt(i2).setLayerType(z ? this.o1 : 0, null);
        }
    }

    private void a(int i2, boolean z, int i3, boolean z2) {
        e b2 = b(i2);
        int clientWidth = b2 != null ? (int) (getClientWidth() * Math.max(this.E0, Math.min(b2.e, this.F0))) : 0;
        if (z) {
            a(clientWidth, 0, i3);
            if (z2) {
                d(i2);
                return;
            }
            return;
        }
        if (z2) {
            d(i2);
        }
        a(false);
        scrollTo(clientWidth, 0);
        f(clientWidth);
    }

    public void b(float f2) {
        ArrayList<e> arrayList;
        if (!this.b1) {
            throw new IllegalStateException("No fake drag in progress. Call beginFakeDrag first.");
        } else if (this.s0 != null) {
            this.R0 += f2;
            float scrollX = getScrollX() - f2;
            float clientWidth = getClientWidth();
            float f3 = this.E0 * clientWidth;
            float f4 = this.F0 * clientWidth;
            e eVar = this.p0.get(0);
            e eVar2 = this.p0.get(arrayList.size() - 1);
            if (eVar.f2130b != 0) {
                f3 = eVar.e * clientWidth;
            }
            if (eVar2.f2130b != this.s0.a() - 1) {
                f4 = eVar2.e * clientWidth;
            }
            if (scrollX < f3) {
                scrollX = f3;
            } else if (scrollX > f4) {
                scrollX = f4;
            }
            int i2 = (int) scrollX;
            this.R0 += scrollX - i2;
            scrollTo(i2, getScrollY());
            f(i2);
            MotionEvent obtain = MotionEvent.obtain(this.c1, SystemClock.uptimeMillis(), 2, this.R0, 0.0f, 0);
            this.W0.addMovement(obtain);
            obtain.recycle();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0060, code lost:
        if (r9 == r10) goto L_0x0067;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0066, code lost:
        r8 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void c(int r18) {
        /*
            Method dump skipped, instructions count: 617
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.c(int):void");
    }

    public void a(@NonNull h hVar) {
        if (this.j1 == null) {
            this.j1 = new ArrayList();
        }
        this.j1.add(hVar);
    }

    public void a(boolean z, @Nullable i iVar) {
        a(z, iVar, 2);
    }

    public void a(boolean z, @Nullable i iVar, int i2) {
        int i3 = 1;
        boolean z2 = iVar != null;
        boolean z3 = z2 != (this.n1 != null);
        this.n1 = iVar;
        setChildrenDrawingOrderEnabled(z2);
        if (z2) {
            if (z) {
                i3 = 2;
            }
            this.p1 = i3;
            this.o1 = i2;
        } else {
            this.p1 = 0;
        }
        if (z3) {
            i();
        }
    }

    float a(float f2) {
        return (float) Math.sin((f2 - 0.5f) * 0.47123894f);
    }

    void a(int i2, int i3, int i4) {
        int i5;
        int i6;
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        Scroller scroller = this.x0;
        if (scroller != null && !scroller.isFinished()) {
            i5 = this.y0 ? this.x0.getCurrX() : this.x0.getStartX();
            this.x0.abortAnimation();
            setScrollingCacheEnabled(false);
        } else {
            i5 = getScrollX();
        }
        int scrollY = getScrollY();
        int i7 = i2 - i5;
        int i8 = i3 - scrollY;
        if (i7 == 0 && i8 == 0) {
            a(false);
            i();
            setScrollState(0);
            return;
        }
        setScrollingCacheEnabled(true);
        setScrollState(2);
        int clientWidth = getClientWidth();
        int i9 = clientWidth / 2;
        float f2 = clientWidth;
        float f3 = i9;
        float a2 = f3 + (a(Math.min(1.0f, (Math.abs(i7) * 1.0f) / f2)) * f3);
        int abs = Math.abs(i4);
        if (abs > 0) {
            i6 = Math.round(Math.abs(a2 / abs) * 1000.0f) * 4;
        } else {
            i6 = (int) (((Math.abs(i7) / ((f2 * this.s0.b(this.t0)) + this.A0)) + 1.0f) * 100.0f);
        }
        int min = Math.min(i6, 600);
        this.y0 = false;
        this.x0.startScroll(i5, scrollY, i7, i8, min);
        ViewCompat.x0(this);
    }

    e a(int i2, int i3) {
        e eVar = new e();
        eVar.f2130b = i2;
        eVar.f2129a = this.s0.a((ViewGroup) this, i2);
        eVar.f2132d = this.s0.b(i2);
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
        int clientWidth = getClientWidth();
        float f2 = clientWidth > 0 ? this.A0 / clientWidth : 0.0f;
        if (eVar2 != null) {
            int i5 = eVar2.f2130b;
            int i6 = eVar.f2130b;
            if (i5 < i6) {
                float f3 = eVar2.e + eVar2.f2132d + f2;
                int i7 = i5 + 1;
                int i8 = 0;
                while (i7 <= eVar.f2130b && i8 < this.p0.size()) {
                    e eVar5 = this.p0.get(i8);
                    while (true) {
                        eVar4 = eVar5;
                        if (i7 <= eVar4.f2130b || i8 >= this.p0.size() - 1) {
                            break;
                        }
                        i8++;
                        eVar5 = this.p0.get(i8);
                    }
                    while (i7 < eVar4.f2130b) {
                        f3 += this.s0.b(i7) + f2;
                        i7++;
                    }
                    eVar4.e = f3;
                    f3 += eVar4.f2132d + f2;
                    i7++;
                }
            } else if (i5 > i6) {
                int size = this.p0.size() - 1;
                float f4 = eVar2.e;
                while (true) {
                    i5--;
                    if (i5 < eVar.f2130b || size < 0) {
                        break;
                    }
                    e eVar6 = this.p0.get(size);
                    while (true) {
                        eVar3 = eVar6;
                        if (i5 >= eVar3.f2130b || size <= 0) {
                            break;
                        }
                        size--;
                        eVar6 = this.p0.get(size);
                    }
                    while (i5 > eVar3.f2130b) {
                        f4 -= this.s0.b(i5) + f2;
                        i5--;
                    }
                    f4 -= eVar3.f2132d + f2;
                    eVar3.e = f4;
                }
            }
        }
        int size2 = this.p0.size();
        float f5 = eVar.e;
        int i9 = eVar.f2130b;
        int i10 = i9 - 1;
        this.E0 = i9 == 0 ? f5 : -3.4028235E38f;
        int i11 = a2 - 1;
        this.F0 = eVar.f2130b == i11 ? (eVar.e + eVar.f2132d) - 1.0f : Float.MAX_VALUE;
        int i12 = i2 - 1;
        while (i12 >= 0) {
            e eVar7 = this.p0.get(i12);
            while (true) {
                i4 = eVar7.f2130b;
                if (i10 <= i4) {
                    break;
                }
                i10--;
                f5 -= this.s0.b(i10) + f2;
            }
            f5 -= eVar7.f2132d + f2;
            eVar7.e = f5;
            if (i4 == 0) {
                this.E0 = f5;
            }
            i12--;
            i10--;
        }
        float f6 = eVar.e + eVar.f2132d + f2;
        int i13 = eVar.f2130b + 1;
        int i14 = i2 + 1;
        while (i14 < size2) {
            e eVar8 = this.p0.get(i14);
            while (true) {
                i3 = eVar8.f2130b;
                if (i13 >= i3) {
                    break;
                }
                i13++;
                f6 += this.s0.b(i13) + f2;
            }
            if (i3 == i11) {
                this.F0 = (eVar8.f2132d + f6) - 1.0f;
            }
            eVar8.e = f6;
            f6 += eVar8.f2132d + f2;
            i14++;
            i13++;
        }
        this.g1 = false;
    }

    private static boolean c(@NonNull View view) {
        return view.getClass().getAnnotation(DecorView.class) != null;
    }

    private void c(boolean z) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
    }

    private boolean c(float f2) {
        boolean z;
        boolean z2;
        float f3 = this.R0 - f2;
        this.R0 = f2;
        float scrollX = getScrollX() + f3;
        float clientWidth = getClientWidth();
        float f4 = this.E0 * clientWidth;
        float f5 = this.F0 * clientWidth;
        boolean z3 = false;
        e eVar = this.p0.get(0);
        ArrayList<e> arrayList = this.p0;
        e eVar2 = arrayList.get(arrayList.size() - 1);
        if (eVar.f2130b != 0) {
            f4 = eVar.e * clientWidth;
            z = false;
        } else {
            z = true;
        }
        if (eVar2.f2130b != this.s0.a() - 1) {
            f5 = eVar2.e * clientWidth;
            z2 = false;
        } else {
            z2 = true;
        }
        if (scrollX < f4) {
            if (z) {
                this.d1.onPull(Math.abs(f4 - scrollX) / clientWidth);
                z3 = true;
            }
            scrollX = f4;
        } else if (scrollX > f5) {
            if (z2) {
                this.e1.onPull(Math.abs(scrollX - f5) / clientWidth);
                z3 = true;
            }
            scrollX = f5;
        }
        int i2 = (int) scrollX;
        this.R0 += scrollX - i2;
        scrollTo(i2, getScrollY());
        f(i2);
        return z3;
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
            int min = (int) ((b2 != null ? Math.min(b2.e, this.F0) : 0.0f) * ((i2 - getPaddingLeft()) - getPaddingRight()));
            if (min != getScrollX()) {
                a(false);
                scrollTo(min, getScrollY());
            }
        } else if (!this.x0.isFinished()) {
            this.x0.setFinalX(getCurrentItem() * getClientWidth());
        } else {
            scrollTo((int) ((getScrollX() / (((i3 - getPaddingLeft()) - getPaddingRight()) + i5)) * (((i2 - getPaddingLeft()) - getPaddingRight()) + i4)), getScrollY());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0066  */
    @androidx.annotation.CallSuper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void a(int r13, float r14, int r15) {
        /*
            r12 = this;
            int r0 = r12.i1
            r1 = 0
            r2 = 1
            if (r0 <= 0) goto L_0x006d
            int r0 = r12.getScrollX()
            int r3 = r12.getPaddingLeft()
            int r4 = r12.getPaddingRight()
            int r5 = r12.getWidth()
            int r6 = r12.getChildCount()
            r7 = r4
            r4 = r3
            r3 = 0
        L_0x001d:
            if (r3 >= r6) goto L_0x006d
            android.view.View r8 = r12.getChildAt(r3)
            android.view.ViewGroup$LayoutParams r9 = r8.getLayoutParams()
            androidx.viewpager.widget.ViewPager$LayoutParams r9 = (androidx.viewpager.widget.ViewPager.LayoutParams) r9
            boolean r10 = r9.f2123a
            if (r10 != 0) goto L_0x002e
            goto L_0x006a
        L_0x002e:
            int r9 = r9.f2124b
            r9 = r9 & 7
            if (r9 == r2) goto L_0x004f
            r10 = 3
            if (r9 == r10) goto L_0x0049
            r10 = 5
            if (r9 == r10) goto L_0x003c
            r9 = r4
            goto L_0x005e
        L_0x003c:
            int r9 = r5 - r7
            int r10 = r8.getMeasuredWidth()
            int r9 = r9 - r10
            int r10 = r8.getMeasuredWidth()
            int r7 = r7 + r10
            goto L_0x005b
        L_0x0049:
            int r9 = r8.getWidth()
            int r9 = r9 + r4
            goto L_0x005e
        L_0x004f:
            int r9 = r8.getMeasuredWidth()
            int r9 = r5 - r9
            int r9 = r9 / 2
            int r9 = java.lang.Math.max(r9, r4)
        L_0x005b:
            r11 = r9
            r9 = r4
            r4 = r11
        L_0x005e:
            int r4 = r4 + r0
            int r10 = r8.getLeft()
            int r4 = r4 - r10
            if (r4 == 0) goto L_0x0069
            r8.offsetLeftAndRight(r4)
        L_0x0069:
            r4 = r9
        L_0x006a:
            int r3 = r3 + 1
            goto L_0x001d
        L_0x006d:
            r12.b(r13, r14, r15)
            androidx.viewpager.widget.ViewPager$i r13 = r12.n1
            if (r13 == 0) goto L_0x00a1
            int r13 = r12.getScrollX()
            int r14 = r12.getChildCount()
        L_0x007c:
            if (r1 >= r14) goto L_0x00a1
            android.view.View r15 = r12.getChildAt(r1)
            android.view.ViewGroup$LayoutParams r0 = r15.getLayoutParams()
            androidx.viewpager.widget.ViewPager$LayoutParams r0 = (androidx.viewpager.widget.ViewPager.LayoutParams) r0
            boolean r0 = r0.f2123a
            if (r0 == 0) goto L_0x008d
            goto L_0x009e
        L_0x008d:
            int r0 = r15.getLeft()
            int r0 = r0 - r13
            float r0 = (float) r0
            int r3 = r12.getClientWidth()
            float r3 = (float) r3
            float r0 = r0 / r3
            androidx.viewpager.widget.ViewPager$i r3 = r12.n1
            r3.transformPage(r15, r0)
        L_0x009e:
            int r1 = r1 + 1
            goto L_0x007c
        L_0x00a1:
            r12.h1 = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.a(int, float, int):void");
    }

    private void a(boolean z) {
        boolean z2 = this.s1 == 2;
        if (z2) {
            setScrollingCacheEnabled(false);
            if (!this.x0.isFinished()) {
                this.x0.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.x0.getCurrX();
                int currY = this.x0.getCurrY();
                if (!(scrollX == currX && scrollY == currY)) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        f(currX);
                    }
                }
            }
        }
        this.K0 = false;
        boolean z3 = z2;
        for (int i2 = 0; i2 < this.p0.size(); i2++) {
            e eVar = this.p0.get(i2);
            if (eVar.f2131c) {
                eVar.f2131c = false;
                z3 = true;
            }
        }
        if (!z3) {
            return;
        }
        if (z) {
            ViewCompat.a(this, this.r1);
        } else {
            this.r1.run();
        }
    }

    private boolean a(float f2, float f3) {
        return (f2 < ((float) this.P0) && f3 > 0.0f) || (f2 > ((float) (getWidth() - this.P0)) && f3 < 0.0f);
    }

    private int a(int i2, float f2, int i3, int i4) {
        if (Math.abs(i4) <= this.Z0 || Math.abs(i3) <= this.X0) {
            i2 += (int) (f2 + (i2 >= this.t0 ? 0.4f : 0.6f));
        } else if (i3 <= 0) {
            i2++;
        }
        if (this.p0.size() <= 0) {
            return i2;
        }
        ArrayList<e> arrayList = this.p0;
        return Math.max(this.p0.get(0).f2130b, Math.min(i2, arrayList.get(arrayList.size() - 1).f2130b));
    }

    public boolean a() {
        if (this.M0) {
            return false;
        }
        this.b1 = true;
        setScrollState(1);
        this.R0 = 0.0f;
        this.T0 = 0.0f;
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
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.V0) {
            int i2 = actionIndex == 0 ? 1 : 0;
            this.R0 = motionEvent.getX(i2);
            this.V0 = motionEvent.getPointerId(i2);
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
                int i6 = i3 + scrollX;
                if (i6 >= childAt.getLeft() && i6 < childAt.getRight() && (i5 = i4 + scrollY) >= childAt.getTop() && i5 < childAt.getBottom() && a(childAt, true, i2, i6 - childAt.getLeft(), i5 - childAt.getTop())) {
                    return true;
                }
            }
        }
        return z && view.canScrollHorizontally(-i2);
    }

    public boolean a(@NonNull KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 21) {
                if (keyCode != 22) {
                    if (keyCode == 61) {
                        if (keyEvent.hasNoModifiers()) {
                            return a(2);
                        }
                        if (keyEvent.hasModifiers(1)) {
                            return a(1);
                        }
                    }
                } else if (keyEvent.hasModifiers(2)) {
                    return h();
                } else {
                    return a(66);
                }
            } else if (keyEvent.hasModifiers(2)) {
                return g();
            } else {
                return a(17);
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
                    Log.e(t1, "arrowScroll tried to find focus based on non-child current focused view " + sb.toString());
                }
            }
            view = findFocus;
        }
        View findNextFocus = FocusFinder.getInstance().findNextFocus(this, view, i2);
        if (findNextFocus == null || findNextFocus == view) {
            if (i2 == 17 || i2 == 1) {
                z2 = g();
            } else if (i2 == 66 || i2 == 2) {
                z2 = h();
            }
        } else if (i2 == 17) {
            int i3 = a(this.r0, findNextFocus).left;
            int i4 = a(this.r0, view).left;
            if (view == null || i3 < i4) {
                z2 = findNextFocus.requestFocus();
            } else {
                z2 = g();
            }
        } else if (i2 == 66) {
            int i5 = a(this.r0, findNextFocus).left;
            int i6 = a(this.r0, view).left;
            if (view == null || i5 > i6) {
                z2 = findNextFocus.requestFocus();
            } else {
                z2 = h();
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
