package androidx.coordinatorlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.coordinatorlayout.C0228R;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.util.ObjectsCompat;
import androidx.core.util.Pools;
import androidx.core.view.GravityCompat;
import androidx.core.view.NestedScrollingParent2;
import androidx.core.view.NestedScrollingParent3;
import androidx.core.view.NestedScrollingParentHelper;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.customview.view.AbsSavedState;
import com.tencent.smtt.sdk.WebView;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class CoordinatorLayout extends ViewGroup implements NestedScrollingParent2, NestedScrollingParent3 {

    /* renamed from: a */
    public static final String f2913a;

    /* renamed from: b */
    public static final Class<?>[] f2914b;

    /* renamed from: c */
    public static final ThreadLocal<Map<String, Constructor<Behavior>>> f2915c;

    /* renamed from: d */
    public static final Comparator<View> f2916d;

    /* renamed from: e */
    public static final Pools.Pool<Rect> f2917e;

    /* renamed from: f */
    public final List<View> f2918f;

    /* renamed from: g */
    public final DirectedAcyclicGraph<View> f2919g;

    /* renamed from: h */
    public final List<View> f2920h;

    /* renamed from: i */
    public final List<View> f2921i;

    /* renamed from: j */
    public Paint f2922j;

    /* renamed from: k */
    public final int[] f2923k;

    /* renamed from: l */
    public final int[] f2924l;

    /* renamed from: m */
    public boolean f2925m;

    /* renamed from: n */
    public boolean f2926n;

    /* renamed from: o */
    public int[] f2927o;

    /* renamed from: p */
    public View f2928p;

    /* renamed from: q */
    public View f2929q;

    /* renamed from: r */
    public OnPreDrawListener f2930r;

    /* renamed from: s */
    public boolean f2931s;

    /* renamed from: t */
    public WindowInsetsCompat f2932t;

    /* renamed from: u */
    public boolean f2933u;

    /* renamed from: v */
    public Drawable f2934v;

    /* renamed from: w */
    public ViewGroup.OnHierarchyChangeListener f2935w;

    /* renamed from: x */
    public OnApplyWindowInsetsListener f2936x;

    /* renamed from: y */
    public final NestedScrollingParentHelper f2937y;

    /* loaded from: classes.dex */
    public interface AttachedBehavior {
        @NonNull
        Behavior getBehavior();
    }

    /* loaded from: classes.dex */
    public static abstract class Behavior<V extends View> {
        public Behavior() {
        }

        @NonNull
        /* renamed from: a */
        public WindowInsetsCompat m40391a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull WindowInsetsCompat windowInsetsCompat) {
            return windowInsetsCompat;
        }

        /* renamed from: a */
        public void mo21516a() {
        }

        /* renamed from: a */
        public void mo19381a(@NonNull LayoutParams layoutParams) {
        }

        /* renamed from: a */
        public void mo21504a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull Parcelable parcelable) {
        }

        @Deprecated
        /* renamed from: a */
        public void m40396a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view, int i, int i2, int i3, int i4) {
        }

        @Deprecated
        /* renamed from: a */
        public void m40394a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view, int i, int i2, @NonNull int[] iArr) {
        }

        @Deprecated
        /* renamed from: a */
        public void m40393a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view, @NonNull View view2, int i) {
        }

        /* renamed from: a */
        public boolean m40398a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v) {
            return m40388c(coordinatorLayout, v) > 0.0f;
        }

        /* renamed from: a */
        public boolean mo19398a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, int i) {
            return false;
        }

        /* renamed from: a */
        public boolean mo21704a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, int i, int i2, int i3, int i4) {
            return false;
        }

        /* renamed from: a */
        public boolean mo20772a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull Rect rect) {
            return false;
        }

        /* renamed from: a */
        public boolean mo21741a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull Rect rect, boolean z) {
            return false;
        }

        /* renamed from: a */
        public boolean mo19873a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull MotionEvent motionEvent) {
            return false;
        }

        /* renamed from: a */
        public boolean mo19369a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view) {
            return false;
        }

        /* renamed from: a */
        public boolean mo21503a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view, float f, float f2) {
            return false;
        }

        /* renamed from: a */
        public boolean m40397a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view, float f, float f2, boolean z) {
            return false;
        }

        @ColorInt
        /* renamed from: b */
        public int m40390b(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v) {
            return WebView.NIGHT_MODE_COLOR;
        }

        /* renamed from: b */
        public boolean mo19367b(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull MotionEvent motionEvent) {
            return false;
        }

        /* renamed from: b */
        public boolean mo19395b(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view) {
            return false;
        }

        @Deprecated
        /* renamed from: b */
        public boolean m40389b(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view, @NonNull View view2, int i) {
            return false;
        }

        /* renamed from: b */
        public boolean mo21490b(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view, @NonNull View view2, int i, int i2) {
            if (i2 == 0) {
                return m40389b(coordinatorLayout, v, view, view2, i);
            }
            return false;
        }

        /* renamed from: c */
        public float m40388c(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v) {
            return 0.0f;
        }

        /* renamed from: c */
        public void mo21738c(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view) {
        }

        @Nullable
        /* renamed from: d */
        public Parcelable mo21477d(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v) {
            return View.BaseSavedState.EMPTY_STATE;
        }

        @Deprecated
        /* renamed from: d */
        public void m40387d(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view) {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
        }

        /* renamed from: a */
        public void m40392a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view, @NonNull View view2, int i, int i2) {
            if (i2 == 0) {
                m40393a(coordinatorLayout, (CoordinatorLayout) v, view, view2, i);
            }
        }

        /* renamed from: a */
        public void mo21502a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view, int i) {
            if (i == 0) {
                m40387d(coordinatorLayout, v, view);
            }
        }

        @Deprecated
        /* renamed from: a */
        public void m40395a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view, int i, int i2, int i3, int i4, int i5) {
            if (i5 == 0) {
                m40396a(coordinatorLayout, (CoordinatorLayout) v, view, i, i2, i3, i4);
            }
        }

        /* renamed from: a */
        public void mo21501a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view, int i, int i2, int i3, int i4, int i5, @NonNull int[] iArr) {
            iArr[0] = iArr[0] + i3;
            iArr[1] = iArr[1] + i4;
            m40395a(coordinatorLayout, v, view, i, i2, i3, i4, i5);
        }

        /* renamed from: a */
        public void mo21500a(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v, @NonNull View view, int i, int i2, @NonNull int[] iArr, int i3) {
            if (i3 == 0) {
                m40394a(coordinatorLayout, (CoordinatorLayout) v, view, i, i2, iArr);
            }
        }
    }

    @Retention(RetentionPolicy.RUNTIME)
    @Deprecated
    /* loaded from: classes.dex */
    public @interface DefaultBehavior {
        Class<? extends Behavior> value();
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface DispatchChangeEvent {
    }

    /* loaded from: classes.dex */
    private class HierarchyChangeListener implements ViewGroup.OnHierarchyChangeListener {
        public HierarchyChangeListener() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View view, View view2) {
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = CoordinatorLayout.this.f2935w;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewAdded(view, view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
            CoordinatorLayout.this.m40421b(2);
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = CoordinatorLayout.this.f2935w;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewRemoved(view, view2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class OnPreDrawListener implements ViewTreeObserver.OnPreDrawListener {
        public OnPreDrawListener() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            CoordinatorLayout.this.m40421b(0);
            return true;
        }
    }

    /* loaded from: classes.dex */
    static class ViewElevationComparator implements Comparator<View> {
        /* renamed from: a */
        public int compare(View view, View view2) {
            float E = ViewCompat.m39672E(view);
            float E2 = ViewCompat.m39672E(view2);
            if (E > E2) {
                return -1;
            }
            return E < E2 ? 1 : 0;
        }
    }

    static {
        Package r0 = CoordinatorLayout.class.getPackage();
        f2913a = r0 != null ? r0.getName() : null;
        if (Build.VERSION.SDK_INT >= 21) {
            f2916d = new ViewElevationComparator();
        } else {
            f2916d = null;
        }
        f2914b = new Class[]{Context.class, AttributeSet.class};
        f2915c = new ThreadLocal<>();
        f2917e = new Pools.SynchronizedPool(12);
    }

    public CoordinatorLayout(@NonNull Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public static int m40438a(int i, int i2, int i3) {
        return i < i2 ? i2 : i > i3 ? i3 : i;
    }

    /* renamed from: a */
    public static void m40436a(@NonNull Rect rect) {
        rect.setEmpty();
        f2917e.mo32038a(rect);
    }

    /* renamed from: c */
    public static int m40415c(int i) {
        if (i == 0) {
            return 17;
        }
        return i;
    }

    /* renamed from: d */
    public static int m40410d(int i) {
        if ((i & 7) == 0) {
            i |= 8388611;
        }
        return (i & 112) == 0 ? i | 48 : i;
    }

    @NonNull
    /* renamed from: d */
    public static Rect m40411d() {
        Rect a = f2917e.mo32039a();
        return a == null ? new Rect() : a;
    }

    /* renamed from: e */
    public static int m40406e(int i) {
        if (i == 0) {
            return 8388661;
        }
        return i;
    }

    /* renamed from: b */
    public final WindowInsetsCompat m40416b(WindowInsetsCompat windowInsetsCompat) {
        if (ObjectsCompat.m39792a(this.f2932t, windowInsetsCompat)) {
            return windowInsetsCompat;
        }
        this.f2932t = windowInsetsCompat;
        boolean z = true;
        this.f2933u = windowInsetsCompat != null && windowInsetsCompat.m39481j() > 0;
        if (this.f2933u || getBackground() != null) {
            z = false;
        }
        setWillNotDraw(z);
        WindowInsetsCompat a = m40424a(windowInsetsCompat);
        requestLayout();
        return a;
    }

    /* renamed from: c */
    public void m40412c(View view, Rect rect) {
        ((LayoutParams) view.getLayoutParams()).m40383a(rect);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof LayoutParams) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        Behavior behavior = layoutParams.f2938a;
        if (behavior != null) {
            float c = behavior.m40388c(this, view);
            if (c > 0.0f) {
                if (this.f2922j == null) {
                    this.f2922j = new Paint();
                }
                this.f2922j.setColor(layoutParams.f2938a.m40390b(this, view));
                this.f2922j.setAlpha(m40438a(Math.round(c * 255.0f), 0, 255));
                int save = canvas.save();
                if (view.isOpaque()) {
                    canvas.clipRect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), Region.Op.DIFFERENCE);
                }
                canvas.drawRect(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom(), this.f2922j);
                canvas.restoreToCount(save);
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f2934v;
        boolean z = false;
        if (drawable != null && drawable.isStateful()) {
            z = false | drawable.setState(drawableState);
        }
        if (z) {
            invalidate();
        }
    }

    /* renamed from: e */
    public final void m40404e(View view, int i) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int i2 = layoutParams.f2946i;
        if (i2 != i) {
            ViewCompat.m39612d(view, i - i2);
            layoutParams.f2946i = i;
        }
    }

    /* renamed from: f */
    public final void m40402f(View view, int i) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int i2 = layoutParams.f2947j;
        if (i2 != i) {
            ViewCompat.m39609e(view, i - i2);
            layoutParams.f2947j = i;
        }
    }

    /* renamed from: g */
    public final void m40401g() {
        this.f2918f.clear();
        this.f2919g.m40365a();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            LayoutParams d = m40409d(childAt);
            d.m40379a(this, childAt);
            this.f2919g.m40364a((DirectedAcyclicGraph<View>) childAt);
            for (int i2 = 0; i2 < childCount; i2++) {
                if (i2 != i) {
                    View childAt2 = getChildAt(i2);
                    if (d.m40378a(this, childAt, childAt2)) {
                        if (!this.f2919g.m40359b(childAt2)) {
                            this.f2919g.m40364a((DirectedAcyclicGraph<View>) childAt2);
                        }
                        this.f2919g.m40363a(childAt2, childAt);
                    }
                }
            }
        }
        this.f2918f.addAll(this.f2919g.m40358c());
        Collections.reverse(this.f2918f);
    }

    @VisibleForTesting
    public final List<View> getDependencySortedChildren() {
        m40401g();
        return Collections.unmodifiableList(this.f2918f);
    }

    public final WindowInsetsCompat getLastWindowInsets() {
        return this.f2932t;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f2937y.m39687a();
    }

    @Nullable
    public Drawable getStatusBarBackground() {
        return this.f2934v;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingTop() + getPaddingBottom());
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingLeft() + getPaddingRight());
    }

    /* renamed from: h */
    public void m40400h() {
        if (this.f2926n && this.f2930r != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f2930r);
        }
        this.f2931s = false;
    }

    /* renamed from: i */
    public final void m40399i() {
        if (Build.VERSION.SDK_INT >= 21) {
            if (ViewCompat.m39594o(this)) {
                if (this.f2936x == null) {
                    this.f2936x = new OnApplyWindowInsetsListener() { // from class: androidx.coordinatorlayout.widget.CoordinatorLayout.1
                        @Override // androidx.core.view.OnApplyWindowInsetsListener
                        /* renamed from: a */
                        public WindowInsetsCompat mo19878a(View view, WindowInsetsCompat windowInsetsCompat) {
                            return CoordinatorLayout.this.m40416b(windowInsetsCompat);
                        }
                    };
                }
                ViewCompat.m39640a(this, this.f2936x);
                setSystemUiVisibility(1280);
                return;
            }
            ViewCompat.m39640a(this, (OnApplyWindowInsetsListener) null);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m40422a(false);
        if (this.f2931s) {
            if (this.f2930r == null) {
                this.f2930r = new OnPreDrawListener();
            }
            getViewTreeObserver().addOnPreDrawListener(this.f2930r);
        }
        if (this.f2932t == null && ViewCompat.m39594o(this)) {
            ViewCompat.m39661P(this);
        }
        this.f2926n = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m40422a(false);
        if (this.f2931s && this.f2930r != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f2930r);
        }
        View view = this.f2929q;
        if (view != null) {
            onStopNestedScroll(view);
        }
        this.f2926n = false;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f2933u && this.f2934v != null) {
            WindowInsetsCompat windowInsetsCompat = this.f2932t;
            int j = windowInsetsCompat != null ? windowInsetsCompat.m39481j() : 0;
            if (j > 0) {
                this.f2934v.setBounds(0, 0, getWidth(), j);
                this.f2934v.draw(canvas);
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            m40422a(true);
        }
        boolean a = m40435a(motionEvent, 0);
        if (actionMasked == 1 || actionMasked == 3) {
            m40422a(true);
        }
        return a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Behavior d;
        int r = ViewCompat.m39591r(this);
        int size = this.f2918f.size();
        for (int i5 = 0; i5 < size; i5++) {
            View view = this.f2918f.get(i5);
            if (view.getVisibility() != 8 && ((d = ((LayoutParams) view.getLayoutParams()).m40371d()) == null || !d.mo19398a(this, (CoordinatorLayout) view, r))) {
                m40408d(view, r);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x0117, code lost:
        if (r0.mo21704a(r30, (androidx.coordinatorlayout.widget.CoordinatorLayout) r20, r11, r21, r23, 0) == false) goto L45;
     */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x011a  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMeasure(int r31, int r32) {
        /*
            Method dump skipped, instructions count: 388
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        Behavior d;
        int childCount = getChildCount();
        boolean z2 = false;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.m40385a(0) && (d = layoutParams.m40371d()) != null) {
                    z2 |= d.m40397a(this, (CoordinatorLayout) childAt, view, f, f2, z);
                }
            }
        }
        if (z2) {
            m40421b(1);
        }
        return z2;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedPreFling(View view, float f, float f2) {
        Behavior d;
        int childCount = getChildCount();
        boolean z = false;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.m40385a(0) && (d = layoutParams.m40371d()) != null) {
                    z |= d.mo21503a(this, (CoordinatorLayout) childAt, view, f, f2);
                }
            }
        }
        return z;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        mo39231a(view, i, i2, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        mo39233a(view, i, i2, i3, i4, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScrollAccepted(View view, View view2, int i) {
        mo39229a(view, view2, i, 0);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.m39150a());
        SparseArray<Parcelable> sparseArray = savedState.f2956c;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            int id = childAt.getId();
            Behavior d = m40409d(childAt).m40371d();
            if (!(id == -1 || d == null || (parcelable2 = sparseArray.get(id)) == null)) {
                d.mo21504a(this, (CoordinatorLayout) childAt, parcelable2);
            }
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Parcelable d;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            int id = childAt.getId();
            Behavior d2 = ((LayoutParams) childAt.getLayoutParams()).m40371d();
            if (!(id == -1 || d2 == null || (d = d2.mo21477d(this, childAt)) == null)) {
                sparseArray.append(id, d);
            }
        }
        savedState.f2956c = sparseArray;
        return savedState;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onStartNestedScroll(View view, View view2, int i) {
        return mo39220b(view, view2, i, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onStopNestedScroll(View view) {
        mo39235a(view, 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0012, code lost:
        if (r3 != false) goto L7;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004c  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            int r2 = r18.getActionMasked()
            android.view.View r3 = r0.f2928p
            r4 = 1
            r5 = 0
            if (r3 != 0) goto L15
            boolean r3 = r0.m40435a(r1, r4)
            if (r3 == 0) goto L2b
            goto L16
        L15:
            r3 = 0
        L16:
            android.view.View r6 = r0.f2928p
            android.view.ViewGroup$LayoutParams r6 = r6.getLayoutParams()
            androidx.coordinatorlayout.widget.CoordinatorLayout$LayoutParams r6 = (androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams) r6
            androidx.coordinatorlayout.widget.CoordinatorLayout$Behavior r6 = r6.m40371d()
            if (r6 == 0) goto L2b
            android.view.View r7 = r0.f2928p
            boolean r6 = r6.mo19367b(r0, r7, r1)
            goto L2c
        L2b:
            r6 = 0
        L2c:
            android.view.View r7 = r0.f2928p
            r8 = 0
            if (r7 != 0) goto L37
            boolean r1 = super.onTouchEvent(r18)
            r6 = r6 | r1
            goto L4a
        L37:
            if (r3 == 0) goto L4a
            long r11 = android.os.SystemClock.uptimeMillis()
            r13 = 3
            r14 = 0
            r15 = 0
            r16 = 0
            r9 = r11
            android.view.MotionEvent r8 = android.view.MotionEvent.obtain(r9, r11, r13, r14, r15, r16)
            super.onTouchEvent(r8)
        L4a:
            if (r8 == 0) goto L4f
            r8.recycle()
        L4f:
            if (r2 == r4) goto L54
            r1 = 3
            if (r2 != r1) goto L57
        L54:
            r0.m40422a(r5)
        L57:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        Behavior d = ((LayoutParams) view.getLayoutParams()).m40371d();
        if (d == null || !d.mo21741a(this, (CoordinatorLayout) view, rect, z)) {
            return super.requestChildRectangleOnScreen(view, rect, z);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        if (z && !this.f2925m) {
            m40422a(false);
            this.f2925m = true;
        }
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean z) {
        super.setFitsSystemWindows(z);
        m40399i();
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f2935w = onHierarchyChangeListener;
    }

    public void setStatusBarBackground(@Nullable Drawable drawable) {
        Drawable drawable2 = this.f2934v;
        if (drawable2 != drawable) {
            Drawable drawable3 = null;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            if (drawable != null) {
                drawable3 = drawable.mutate();
            }
            this.f2934v = drawable3;
            Drawable drawable4 = this.f2934v;
            if (drawable4 != null) {
                if (drawable4.isStateful()) {
                    this.f2934v.setState(getDrawableState());
                }
                DrawableCompat.m39968a(this.f2934v, ViewCompat.m39591r(this));
                this.f2934v.setVisible(getVisibility() == 0, false);
                this.f2934v.setCallback(this);
            }
            ViewCompat.m39662O(this);
        }
    }

    public void setStatusBarBackgroundColor(@ColorInt int i) {
        setStatusBarBackground(new ColorDrawable(i));
    }

    public void setStatusBarBackgroundResource(@DrawableRes int i) {
        setStatusBarBackground(i != 0 ? ContextCompat.m40140c(getContext(), i) : null);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.f2934v;
        if (drawable != null && drawable.isVisible() != z) {
            this.f2934v.setVisible(z, false);
        }
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f2934v;
    }

    public CoordinatorLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, C0228R.attr.coordinatorLayoutStyle);
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    /* loaded from: classes.dex */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {

        /* renamed from: a */
        public Behavior f2938a;

        /* renamed from: b */
        public boolean f2939b;

        /* renamed from: c */
        public int f2940c;

        /* renamed from: d */
        public int f2941d;

        /* renamed from: e */
        public int f2942e;

        /* renamed from: f */
        public int f2943f;

        /* renamed from: g */
        public int f2944g;

        /* renamed from: h */
        public int f2945h;

        /* renamed from: i */
        public int f2946i;

        /* renamed from: j */
        public int f2947j;

        /* renamed from: k */
        public View f2948k;

        /* renamed from: l */
        public View f2949l;

        /* renamed from: m */
        public boolean f2950m;

        /* renamed from: n */
        public boolean f2951n;

        /* renamed from: o */
        public boolean f2952o;

        /* renamed from: p */
        public boolean f2953p;

        /* renamed from: q */
        public final Rect f2954q;

        /* renamed from: r */
        public Object f2955r;

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.f2939b = false;
            this.f2940c = 0;
            this.f2941d = 0;
            this.f2942e = -1;
            this.f2943f = -1;
            this.f2944g = 0;
            this.f2945h = 0;
            this.f2954q = new Rect();
        }

        /* renamed from: a */
        public void m40380a(@Nullable Behavior behavior) {
            Behavior behavior2 = this.f2938a;
            if (behavior2 != behavior) {
                if (behavior2 != null) {
                    behavior2.mo21516a();
                }
                this.f2938a = behavior;
                this.f2955r = null;
                this.f2939b = true;
                if (behavior != null) {
                    behavior.mo19381a(this);
                }
            }
        }

        /* renamed from: b */
        public boolean m40376b() {
            if (this.f2938a == null) {
                this.f2950m = false;
            }
            return this.f2950m;
        }

        @IdRes
        /* renamed from: c */
        public int m40372c() {
            return this.f2943f;
        }

        @Nullable
        /* renamed from: d */
        public Behavior m40371d() {
            return this.f2938a;
        }

        /* renamed from: e */
        public boolean m40370e() {
            return this.f2953p;
        }

        /* renamed from: f */
        public Rect m40369f() {
            return this.f2954q;
        }

        /* renamed from: g */
        public void m40368g() {
            this.f2953p = false;
        }

        /* renamed from: h */
        public void m40367h() {
            this.f2950m = false;
        }

        /* renamed from: b */
        public boolean m40373b(CoordinatorLayout coordinatorLayout, View view) {
            boolean z = this.f2950m;
            if (z) {
                return true;
            }
            Behavior behavior = this.f2938a;
            boolean a = (behavior != null ? behavior.m40398a(coordinatorLayout, view) : false) | z;
            this.f2950m = a;
            return a;
        }

        /* renamed from: a */
        public void m40383a(Rect rect) {
            this.f2954q.set(rect);
        }

        /* renamed from: b */
        public void m40375b(int i) {
            m40384a(i, false);
        }

        /* renamed from: a */
        public boolean m40386a() {
            return this.f2948k == null && this.f2943f != -1;
        }

        /* renamed from: b */
        public final boolean m40374b(View view, CoordinatorLayout coordinatorLayout) {
            if (this.f2948k.getId() != this.f2943f) {
                return false;
            }
            View view2 = this.f2948k;
            for (ViewParent parent = view2.getParent(); parent != coordinatorLayout; parent = parent.getParent()) {
                if (parent == null || parent == view) {
                    this.f2949l = null;
                    this.f2948k = null;
                    return false;
                }
                if (parent instanceof View) {
                    view2 = (View) parent;
                }
            }
            this.f2949l = view2;
            return true;
        }

        /* renamed from: a */
        public void m40384a(int i, boolean z) {
            if (i == 0) {
                this.f2951n = z;
            } else if (i == 1) {
                this.f2952o = z;
            }
        }

        public LayoutParams(@NonNull Context context, @Nullable AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f2939b = false;
            this.f2940c = 0;
            this.f2941d = 0;
            this.f2942e = -1;
            this.f2943f = -1;
            this.f2944g = 0;
            this.f2945h = 0;
            this.f2954q = new Rect();
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0228R.styleable.CoordinatorLayout_Layout);
            this.f2940c = obtainStyledAttributes.getInteger(C0228R.styleable.CoordinatorLayout_Layout_android_layout_gravity, 0);
            this.f2943f = obtainStyledAttributes.getResourceId(C0228R.styleable.CoordinatorLayout_Layout_layout_anchor, -1);
            this.f2941d = obtainStyledAttributes.getInteger(C0228R.styleable.CoordinatorLayout_Layout_layout_anchorGravity, 0);
            this.f2942e = obtainStyledAttributes.getInteger(C0228R.styleable.CoordinatorLayout_Layout_layout_keyline, -1);
            this.f2944g = obtainStyledAttributes.getInt(C0228R.styleable.CoordinatorLayout_Layout_layout_insetEdge, 0);
            this.f2945h = obtainStyledAttributes.getInt(C0228R.styleable.CoordinatorLayout_Layout_layout_dodgeInsetEdges, 0);
            this.f2939b = obtainStyledAttributes.hasValue(C0228R.styleable.CoordinatorLayout_Layout_layout_behavior);
            if (this.f2939b) {
                this.f2938a = CoordinatorLayout.m40437a(context, attributeSet, obtainStyledAttributes.getString(C0228R.styleable.CoordinatorLayout_Layout_layout_behavior));
            }
            obtainStyledAttributes.recycle();
            Behavior behavior = this.f2938a;
            if (behavior != null) {
                behavior.mo19381a(this);
            }
        }

        /* renamed from: a */
        public boolean m40385a(int i) {
            if (i == 0) {
                return this.f2951n;
            }
            if (i != 1) {
                return false;
            }
            return this.f2952o;
        }

        /* renamed from: a */
        public void m40377a(boolean z) {
            this.f2953p = z;
        }

        /* renamed from: a */
        public boolean m40378a(CoordinatorLayout coordinatorLayout, View view, View view2) {
            Behavior behavior;
            return view2 == this.f2949l || m40382a(view2, ViewCompat.m39591r(coordinatorLayout)) || ((behavior = this.f2938a) != null && behavior.mo19369a(coordinatorLayout, (CoordinatorLayout) view, view2));
        }

        /* renamed from: a */
        public View m40379a(CoordinatorLayout coordinatorLayout, View view) {
            if (this.f2943f == -1) {
                this.f2949l = null;
                this.f2948k = null;
                return null;
            }
            if (this.f2948k == null || !m40374b(view, coordinatorLayout)) {
                m40381a(view, coordinatorLayout);
            }
            return this.f2948k;
        }

        /* renamed from: a */
        public final void m40381a(View view, CoordinatorLayout coordinatorLayout) {
            this.f2948k = coordinatorLayout.findViewById(this.f2943f);
            View view2 = this.f2948k;
            if (view2 != null) {
                if (view2 != coordinatorLayout) {
                    for (ViewParent parent = view2.getParent(); parent != coordinatorLayout && parent != null; parent = parent.getParent()) {
                        if (parent != view) {
                            if (parent instanceof View) {
                                view2 = (View) parent;
                            }
                        } else if (coordinatorLayout.isInEditMode()) {
                            this.f2949l = null;
                            this.f2948k = null;
                            return;
                        } else {
                            throw new IllegalStateException("Anchor must not be a descendant of the anchored view");
                        }
                    }
                    this.f2949l = view2;
                } else if (coordinatorLayout.isInEditMode()) {
                    this.f2949l = null;
                    this.f2948k = null;
                } else {
                    throw new IllegalStateException("View can not be anchored to the the parent CoordinatorLayout");
                }
            } else if (coordinatorLayout.isInEditMode()) {
                this.f2949l = null;
                this.f2948k = null;
            } else {
                throw new IllegalStateException("Could not find CoordinatorLayout descendant view with id " + coordinatorLayout.getResources().getResourceName(this.f2943f) + " to anchor view " + view);
            }
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ViewGroup.MarginLayoutParams) layoutParams);
            this.f2939b = false;
            this.f2940c = 0;
            this.f2941d = 0;
            this.f2942e = -1;
            this.f2943f = -1;
            this.f2944g = 0;
            this.f2945h = 0;
            this.f2954q = new Rect();
        }

        /* renamed from: a */
        public final boolean m40382a(View view, int i) {
            int a = GravityCompat.m39734a(((LayoutParams) view.getLayoutParams()).f2944g, i);
            return a != 0 && (GravityCompat.m39734a(this.f2945h, i) & a) == a;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f2939b = false;
            this.f2940c = 0;
            this.f2941d = 0;
            this.f2942e = -1;
            this.f2943f = -1;
            this.f2944g = 0;
            this.f2945h = 0;
            this.f2954q = new Rect();
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f2939b = false;
            this.f2940c = 0;
            this.f2941d = 0;
            this.f2942e = -1;
            this.f2943f = -1;
            this.f2944g = 0;
            this.f2945h = 0;
            this.f2954q = new Rect();
        }
    }

    public CoordinatorLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i) {
        super(context, attributeSet, i);
        TypedArray typedArray;
        this.f2918f = new ArrayList();
        this.f2919g = new DirectedAcyclicGraph<>();
        this.f2920h = new ArrayList();
        this.f2921i = new ArrayList();
        this.f2923k = new int[2];
        this.f2924l = new int[2];
        this.f2937y = new NestedScrollingParentHelper(this);
        if (i == 0) {
            typedArray = context.obtainStyledAttributes(attributeSet, C0228R.styleable.CoordinatorLayout, 0, C0228R.C0233style.Widget_Support_CoordinatorLayout);
        } else {
            typedArray = context.obtainStyledAttributes(attributeSet, C0228R.styleable.CoordinatorLayout, i, 0);
        }
        if (Build.VERSION.SDK_INT >= 29) {
            if (i == 0) {
                saveAttributeDataForStyleable(context, C0228R.styleable.CoordinatorLayout, attributeSet, typedArray, 0, C0228R.C0233style.Widget_Support_CoordinatorLayout);
            } else {
                saveAttributeDataForStyleable(context, C0228R.styleable.CoordinatorLayout, attributeSet, typedArray, i, 0);
            }
        }
        int resourceId = typedArray.getResourceId(C0228R.styleable.CoordinatorLayout_keylines, 0);
        if (resourceId != 0) {
            Resources resources = context.getResources();
            this.f2927o = resources.getIntArray(resourceId);
            float f = resources.getDisplayMetrics().density;
            int length = this.f2927o.length;
            for (int i2 = 0; i2 < length; i2++) {
                int[] iArr = this.f2927o;
                iArr[i2] = (int) (iArr[i2] * f);
            }
        }
        this.f2934v = typedArray.getDrawable(C0228R.styleable.CoordinatorLayout_statusBarBackground);
        typedArray.recycle();
        m40399i();
        super.setOnHierarchyChangeListener(new HierarchyChangeListener());
        if (ViewCompat.m39593p(this) == 0) {
            ViewCompat.m39602h(this, 1);
        }
    }

    /* renamed from: a */
    public final void m40422a(boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            Behavior d = ((LayoutParams) childAt.getLayoutParams()).m40371d();
            if (d != null) {
                long uptimeMillis = SystemClock.uptimeMillis();
                MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                if (z) {
                    d.mo19873a(this, (CoordinatorLayout) childAt, obtain);
                } else {
                    d.mo19367b(this, (CoordinatorLayout) childAt, obtain);
                }
                obtain.recycle();
            }
        }
        for (int i2 = 0; i2 < childCount; i2++) {
            ((LayoutParams) getChildAt(i2).getLayoutParams()).m40367h();
        }
        this.f2928p = null;
        this.f2925m = false;
    }

    @NonNull
    /* renamed from: c */
    public List<View> m40414c(@NonNull View view) {
        List c = this.f2919g.m40357c(view);
        this.f2921i.clear();
        if (c != null) {
            this.f2921i.addAll(c);
        }
        return this.f2921i;
    }

    /* renamed from: d */
    public LayoutParams m40409d(View view) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (!layoutParams.f2939b) {
            if (view instanceof AttachedBehavior) {
                Behavior behavior = ((AttachedBehavior) view).getBehavior();
                if (behavior == null) {
                    Log.e("CoordinatorLayout", "Attached behavior class is null");
                }
                layoutParams.m40380a(behavior);
                layoutParams.f2939b = true;
            } else {
                DefaultBehavior defaultBehavior = null;
                for (Class<?> cls = view.getClass(); cls != null; cls = cls.getSuperclass()) {
                    defaultBehavior = (DefaultBehavior) cls.getAnnotation(DefaultBehavior.class);
                    if (defaultBehavior != null) {
                        break;
                    }
                }
                if (defaultBehavior != null) {
                    try {
                        layoutParams.m40380a(defaultBehavior.value().getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
                    } catch (Exception e) {
                        Log.e("CoordinatorLayout", "Default behavior class " + defaultBehavior.value().getName() + " could not be instantiated. Did you forget a default constructor?", e);
                    }
                }
                layoutParams.f2939b = true;
            }
        }
        return layoutParams;
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LayoutParams) {
            return new LayoutParams((LayoutParams) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new LayoutParams(layoutParams);
    }

    /* renamed from: e */
    public final boolean m40405e(View view) {
        return this.f2919g.m40355e(view);
    }

    /* renamed from: f */
    public void m40403f() {
        int childCount = getChildCount();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= childCount) {
                break;
            } else if (m40405e(getChildAt(i))) {
                z = true;
                break;
            } else {
                i++;
            }
        }
        if (z == this.f2931s) {
            return;
        }
        if (z) {
            m40407e();
        } else {
            m40400h();
        }
    }

    /* renamed from: e */
    public void m40407e() {
        if (this.f2926n) {
            if (this.f2930r == null) {
                this.f2930r = new OnPreDrawListener();
            }
            getViewTreeObserver().addOnPreDrawListener(this.f2930r);
        }
        this.f2931s = true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: androidx.coordinatorlayout.widget.CoordinatorLayout.SavedState.1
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
        };

        /* renamed from: c */
        public SparseArray<Parcelable> f2956c;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            int readInt = parcel.readInt();
            int[] iArr = new int[readInt];
            parcel.readIntArray(iArr);
            Parcelable[] readParcelableArray = parcel.readParcelableArray(classLoader);
            this.f2956c = new SparseArray<>(readInt);
            for (int i = 0; i < readInt; i++) {
                this.f2956c.append(iArr[i], readParcelableArray[i]);
            }
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            SparseArray<Parcelable> sparseArray = this.f2956c;
            int size = sparseArray != null ? sparseArray.size() : 0;
            parcel.writeInt(size);
            int[] iArr = new int[size];
            Parcelable[] parcelableArr = new Parcelable[size];
            for (int i2 = 0; i2 < size; i2++) {
                iArr[i2] = this.f2956c.keyAt(i2);
                parcelableArr[i2] = this.f2956c.valueAt(i2);
            }
            parcel.writeIntArray(iArr);
            parcel.writeParcelableArray(parcelableArr, i);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    /* renamed from: b */
    public void m40417b(View view, Rect rect) {
        rect.set(((LayoutParams) view.getLayoutParams()).m40369f());
    }

    /* renamed from: c */
    public void m40413c(View view, int i) {
        Behavior d;
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (layoutParams.f2948k != null) {
            Rect d2 = m40411d();
            Rect d3 = m40411d();
            Rect d4 = m40411d();
            m40429a(layoutParams.f2948k, d2);
            boolean z = false;
            m40426a(view, false, d3);
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            m40430a(view, i, d2, d4, layoutParams, measuredWidth, measuredHeight);
            if (!(d4.left == d3.left && d4.top == d3.top)) {
                z = true;
            }
            m40425a(layoutParams, d4, measuredWidth, measuredHeight);
            int i2 = d4.left - d3.left;
            int i3 = d4.top - d3.top;
            if (i2 != 0) {
                ViewCompat.m39612d(view, i2);
            }
            if (i3 != 0) {
                ViewCompat.m39609e(view, i3);
            }
            if (z && (d = layoutParams.m40371d()) != null) {
                d.mo19395b(this, (CoordinatorLayout) view, layoutParams.f2948k);
            }
            m40436a(d2);
            m40436a(d3);
            m40436a(d4);
        }
    }

    /* renamed from: b */
    public final void m40418b(View view, int i, int i2) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int a = GravityCompat.m39734a(m40406e(layoutParams.f2940c), i2);
        int i3 = a & 7;
        int i4 = a & 112;
        int width = getWidth();
        int height = getHeight();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        if (i2 == 1) {
            i = width - i;
        }
        int a2 = m40439a(i) - measuredWidth;
        int i5 = 0;
        if (i3 == 1) {
            a2 += measuredWidth / 2;
        } else if (i3 == 5) {
            a2 += measuredWidth;
        }
        if (i4 == 16) {
            i5 = 0 + (measuredHeight / 2);
        } else if (i4 == 80) {
            i5 = measuredHeight + 0;
        }
        int max = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, Math.min(a2, ((width - getPaddingRight()) - measuredWidth) - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin));
        int max2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, Math.min(i5, ((height - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin));
        view.layout(max, max2, measuredWidth + max, measuredHeight + max2);
    }

    /* renamed from: a */
    public final void m40423a(List<View> list) {
        list.clear();
        boolean isChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i = childCount - 1; i >= 0; i--) {
            list.add(getChildAt(isChildrenDrawingOrderEnabled ? getChildDrawingOrder(childCount, i) : i));
        }
        Comparator<View> comparator = f2916d;
        if (comparator != null) {
            Collections.sort(list, comparator);
        }
    }

    /* renamed from: d */
    public void m40408d(@NonNull View view, int i) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (!layoutParams.m40386a()) {
            View view2 = layoutParams.f2948k;
            if (view2 != null) {
                m40427a(view, view2, i);
                return;
            }
            int i2 = layoutParams.f2942e;
            if (i2 >= 0) {
                m40418b(view, i2, i);
            } else {
                m40419b(view, i);
            }
        } else {
            throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
        }
    }

    /* renamed from: a */
    public final boolean m40435a(MotionEvent motionEvent, int i) {
        int actionMasked = motionEvent.getActionMasked();
        List<View> list = this.f2920h;
        m40423a(list);
        int size = list.size();
        MotionEvent motionEvent2 = null;
        boolean z = false;
        boolean z2 = false;
        for (int i2 = 0; i2 < size; i2++) {
            View view = list.get(i2);
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            Behavior d = layoutParams.m40371d();
            boolean z3 = true;
            if (!(z || z2) || actionMasked == 0) {
                if (!z && d != null) {
                    if (i == 0) {
                        z = d.mo19873a(this, (CoordinatorLayout) view, motionEvent);
                    } else if (i == 1) {
                        z = d.mo19367b(this, (CoordinatorLayout) view, motionEvent);
                    }
                    if (z) {
                        this.f2928p = view;
                    }
                }
                boolean b = layoutParams.m40376b();
                boolean b2 = layoutParams.m40373b(this, view);
                if (!b2 || b) {
                    z3 = false;
                }
                if (b2 && !z3) {
                    break;
                }
                z2 = z3;
            } else if (d != null) {
                if (motionEvent2 == null) {
                    long uptimeMillis = SystemClock.uptimeMillis();
                    motionEvent2 = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                }
                if (i == 0) {
                    d.mo19873a(this, (CoordinatorLayout) view, motionEvent2);
                } else if (i == 1) {
                    d.mo19367b(this, (CoordinatorLayout) view, motionEvent2);
                }
            }
        }
        list.clear();
        return z;
    }

    /* renamed from: b */
    public final void m40419b(View view, int i) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        Rect d = m40411d();
        d.set(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, getPaddingTop() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, (getHeight() - getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
        if (this.f2932t != null && ViewCompat.m39594o(this) && !ViewCompat.m39594o(view)) {
            d.left += this.f2932t.m39483h();
            d.top += this.f2932t.m39481j();
            d.right -= this.f2932t.m39482i();
            d.bottom -= this.f2932t.m39484g();
        }
        Rect d2 = m40411d();
        GravityCompat.m39733a(m40410d(layoutParams.f2940c), view.getMeasuredWidth(), view.getMeasuredHeight(), d, d2, i);
        view.layout(d2.left, d2.top, d2.right, d2.bottom);
        m40436a(d);
        m40436a(d2);
    }

    /* renamed from: a */
    public final int m40439a(int i) {
        int[] iArr = this.f2927o;
        if (iArr == null) {
            Log.e("CoordinatorLayout", "No keylines defined for " + this + " - attempted index lookup " + i);
            return 0;
        } else if (i >= 0 && i < iArr.length) {
            return iArr[i];
        } else {
            Log.e("CoordinatorLayout", "Keyline index " + i + " out of range for " + this);
            return 0;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static Behavior m40437a(Context context, AttributeSet attributeSet, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.startsWith(".")) {
            str = context.getPackageName() + str;
        } else if (str.indexOf(46) < 0 && !TextUtils.isEmpty(f2913a)) {
            str = f2913a + '.' + str;
        }
        try {
            Map<String, Constructor<Behavior>> map = f2915c.get();
            if (map == null) {
                map = new HashMap<>();
                f2915c.set(map);
            }
            Constructor<Behavior> constructor = map.get(str);
            if (constructor == null) {
                constructor = Class.forName(str, false, context.getClassLoader()).getConstructor(f2914b);
                constructor.setAccessible(true);
                map.put(str, constructor);
            }
            return constructor.newInstance(context, attributeSet);
        } catch (Exception e) {
            throw new RuntimeException("Could not inflate Behavior subclass " + str, e);
        }
    }

    /* renamed from: b */
    public final void m40421b(int i) {
        boolean z;
        int r = ViewCompat.m39591r(this);
        int size = this.f2918f.size();
        Rect d = m40411d();
        Rect d2 = m40411d();
        Rect d3 = m40411d();
        for (int i2 = 0; i2 < size; i2++) {
            View view = this.f2918f.get(i2);
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            if (i != 0 || view.getVisibility() != 8) {
                for (int i3 = 0; i3 < i2; i3++) {
                    if (layoutParams.f2949l == this.f2918f.get(i3)) {
                        m40413c(view, r);
                    }
                }
                m40426a(view, true, d2);
                if (layoutParams.f2944g != 0 && !d2.isEmpty()) {
                    int a = GravityCompat.m39734a(layoutParams.f2944g, r);
                    int i4 = a & 112;
                    if (i4 == 48) {
                        d.top = Math.max(d.top, d2.bottom);
                    } else if (i4 == 80) {
                        d.bottom = Math.max(d.bottom, getHeight() - d2.top);
                    }
                    int i5 = a & 7;
                    if (i5 == 3) {
                        d.left = Math.max(d.left, d2.right);
                    } else if (i5 == 5) {
                        d.right = Math.max(d.right, getWidth() - d2.left);
                    }
                }
                if (layoutParams.f2945h != 0 && view.getVisibility() == 0) {
                    m40428a(view, d, r);
                }
                if (i != 2) {
                    m40417b(view, d3);
                    if (!d3.equals(d2)) {
                        m40412c(view, d2);
                    }
                }
                for (int i6 = i2 + 1; i6 < size; i6++) {
                    View view2 = this.f2918f.get(i6);
                    LayoutParams layoutParams2 = (LayoutParams) view2.getLayoutParams();
                    Behavior d4 = layoutParams2.m40371d();
                    if (d4 != null && d4.mo19369a(this, (CoordinatorLayout) view2, view)) {
                        if (i != 0 || !layoutParams2.m40370e()) {
                            if (i != 2) {
                                z = d4.mo19395b(this, (CoordinatorLayout) view2, view);
                            } else {
                                d4.mo21738c(this, view2, view);
                                z = true;
                            }
                            if (i == 1) {
                                layoutParams2.m40377a(z);
                            }
                        } else {
                            layoutParams2.m40368g();
                        }
                    }
                }
            }
        }
        m40436a(d);
        m40436a(d2);
        m40436a(d3);
    }

    /* renamed from: a */
    public void m40429a(View view, Rect rect) {
        ViewGroupUtils.m40354a(this, view, rect);
    }

    /* renamed from: a */
    public void m40432a(View view, int i, int i2, int i3, int i4) {
        measureChildWithMargins(view, i, i2, i3, i4);
    }

    /* renamed from: a */
    public final WindowInsetsCompat m40424a(WindowInsetsCompat windowInsetsCompat) {
        Behavior d;
        if (windowInsetsCompat.m39479l()) {
            return windowInsetsCompat;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (ViewCompat.m39594o(childAt) && (d = ((LayoutParams) childAt.getLayoutParams()).m40371d()) != null) {
                windowInsetsCompat = d.m40391a(this, (CoordinatorLayout) childAt, windowInsetsCompat);
                if (windowInsetsCompat.m39479l()) {
                    break;
                }
            }
        }
        return windowInsetsCompat;
    }

    /* renamed from: a */
    public void m40426a(View view, boolean z, Rect rect) {
        if (view.isLayoutRequested() || view.getVisibility() == 8) {
            rect.setEmpty();
        } else if (z) {
            m40429a(view, rect);
        } else {
            rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    /* renamed from: a */
    public final void m40430a(View view, int i, Rect rect, Rect rect2, LayoutParams layoutParams, int i2, int i3) {
        int i4;
        int i5;
        int a = GravityCompat.m39734a(m40415c(layoutParams.f2940c), i);
        int a2 = GravityCompat.m39734a(m40410d(layoutParams.f2941d), i);
        int i6 = a & 7;
        int i7 = a & 112;
        int i8 = a2 & 7;
        int i9 = a2 & 112;
        if (i8 == 1) {
            i4 = rect.left + (rect.width() / 2);
        } else if (i8 != 5) {
            i4 = rect.left;
        } else {
            i4 = rect.right;
        }
        if (i9 == 16) {
            i5 = rect.top + (rect.height() / 2);
        } else if (i9 != 80) {
            i5 = rect.top;
        } else {
            i5 = rect.bottom;
        }
        if (i6 == 1) {
            i4 -= i2 / 2;
        } else if (i6 != 5) {
            i4 -= i2;
        }
        if (i7 == 16) {
            i5 -= i3 / 2;
        } else if (i7 != 80) {
            i5 -= i3;
        }
        rect2.set(i4, i5, i2 + i4, i3 + i5);
    }

    @NonNull
    /* renamed from: b */
    public List<View> m40420b(@NonNull View view) {
        List<View> d = this.f2919g.m40356d(view);
        this.f2921i.clear();
        if (d != null) {
            this.f2921i.addAll(d);
        }
        return this.f2921i;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* renamed from: b */
    public boolean mo39220b(View view, View view2, int i, int i2) {
        int childCount = getChildCount();
        boolean z = false;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                Behavior d = layoutParams.m40371d();
                if (d != null) {
                    boolean b = d.mo21490b(this, childAt, view, view2, i, i2);
                    z |= b;
                    layoutParams.m40384a(i2, b);
                } else {
                    layoutParams.m40384a(i2, false);
                }
            }
        }
        return z;
    }

    /* renamed from: a */
    public final void m40425a(LayoutParams layoutParams, Rect rect, int i, int i2) {
        int width = getWidth();
        int height = getHeight();
        int max = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i) - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin));
        int max2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i2) - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin));
        rect.set(max, max2, i + max, i2 + max2);
    }

    /* renamed from: a */
    public void m40431a(View view, int i, Rect rect, Rect rect2) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        m40430a(view, i, rect, rect2, layoutParams, measuredWidth, measuredHeight);
        m40425a(layoutParams, rect2, measuredWidth, measuredHeight);
    }

    /* renamed from: a */
    public final void m40427a(View view, View view2, int i) {
        Rect d = m40411d();
        Rect d2 = m40411d();
        try {
            m40429a(view2, d);
            m40431a(view, i, d, d2);
            view.layout(d2.left, d2.top, d2.right, d2.bottom);
        } finally {
            m40436a(d);
            m40436a(d2);
        }
    }

    /* renamed from: a */
    public final void m40428a(View view, Rect rect, int i) {
        boolean z;
        boolean z2;
        int width;
        int i2;
        int i3;
        int i4;
        int height;
        int i5;
        int i6;
        int i7;
        if (ViewCompat.m39666K(view) && view.getWidth() > 0 && view.getHeight() > 0) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            Behavior d = layoutParams.m40371d();
            Rect d2 = m40411d();
            Rect d3 = m40411d();
            d3.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            if (d == null || !d.mo20772a(this, (CoordinatorLayout) view, d2)) {
                d2.set(d3);
            } else if (!d3.contains(d2)) {
                throw new IllegalArgumentException("Rect should be within the child's bounds. Rect:" + d2.toShortString() + " | Bounds:" + d3.toShortString());
            }
            m40436a(d3);
            if (d2.isEmpty()) {
                m40436a(d2);
                return;
            }
            int a = GravityCompat.m39734a(layoutParams.f2945h, i);
            if ((a & 48) != 48 || (i6 = (d2.top - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - layoutParams.f2947j) >= (i7 = rect.top)) {
                z = false;
            } else {
                m40402f(view, i7 - i6);
                z = true;
            }
            if ((a & 80) == 80 && (height = ((getHeight() - d2.bottom) - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin) + layoutParams.f2947j) < (i5 = rect.bottom)) {
                m40402f(view, height - i5);
                z = true;
            }
            if (!z) {
                m40402f(view, 0);
            }
            if ((a & 3) != 3 || (i3 = (d2.left - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) - layoutParams.f2946i) >= (i4 = rect.left)) {
                z2 = false;
            } else {
                m40404e(view, i4 - i3);
                z2 = true;
            }
            if ((a & 5) == 5 && (width = ((getWidth() - d2.right) - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin) + layoutParams.f2946i) < (i2 = rect.right)) {
                m40404e(view, width - i2);
                z2 = true;
            }
            if (!z2) {
                m40404e(view, 0);
            }
            m40436a(d2);
        }
    }

    /* renamed from: a */
    public void m40434a(@NonNull View view) {
        List c = this.f2919g.m40357c(view);
        if (!(c == null || c.isEmpty())) {
            for (int i = 0; i < c.size(); i++) {
                View view2 = (View) c.get(i);
                Behavior d = ((LayoutParams) view2.getLayoutParams()).m40371d();
                if (d != null) {
                    d.mo19395b(this, (CoordinatorLayout) view2, view);
                }
            }
        }
    }

    /* renamed from: a */
    public boolean m40433a(@NonNull View view, int i, int i2) {
        Rect d = m40411d();
        m40429a(view, d);
        try {
            return d.contains(i, i2);
        } finally {
            m40436a(d);
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* renamed from: a */
    public void mo39229a(View view, View view2, int i, int i2) {
        Behavior d;
        this.f2937y.m39683a(view, view2, i, i2);
        this.f2929q = view2;
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            if (layoutParams.m40385a(i2) && (d = layoutParams.m40371d()) != null) {
                d.m40392a(this, (CoordinatorLayout) childAt, view, view2, i, i2);
            }
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* renamed from: a */
    public void mo39235a(View view, int i) {
        this.f2937y.m39685a(view, i);
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            if (layoutParams.m40385a(i)) {
                Behavior d = layoutParams.m40371d();
                if (d != null) {
                    d.mo21502a(this, (CoordinatorLayout) childAt, view, i);
                }
                layoutParams.m40375b(i);
                layoutParams.m40368g();
            }
        }
        this.f2929q = null;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* renamed from: a */
    public void mo39233a(View view, int i, int i2, int i3, int i4, int i5) {
        mo39232a(view, i, i2, i3, i4, 0, this.f2924l);
    }

    @Override // androidx.core.view.NestedScrollingParent3
    /* renamed from: a */
    public void mo39232a(@NonNull View view, int i, int i2, int i3, int i4, int i5, @NonNull int[] iArr) {
        Behavior d;
        int i6;
        int i7;
        int childCount = getChildCount();
        boolean z = false;
        int i8 = 0;
        int i9 = 0;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.m40385a(i5) && (d = layoutParams.m40371d()) != null) {
                    int[] iArr2 = this.f2923k;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    d.mo21501a(this, childAt, view, i, i2, i3, i4, i5, iArr2);
                    if (i3 > 0) {
                        i6 = Math.max(i8, this.f2923k[0]);
                    } else {
                        i6 = Math.min(i8, this.f2923k[0]);
                    }
                    if (i4 > 0) {
                        i7 = Math.max(i9, this.f2923k[1]);
                    } else {
                        i7 = Math.min(i9, this.f2923k[1]);
                    }
                    i8 = i6;
                    i9 = i7;
                    z = true;
                }
            }
        }
        iArr[0] = iArr[0] + i8;
        iArr[1] = iArr[1] + i9;
        if (z) {
            m40421b(1);
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* renamed from: a */
    public void mo39231a(View view, int i, int i2, int[] iArr, int i3) {
        Behavior d;
        int i4;
        int i5;
        int childCount = getChildCount();
        boolean z = false;
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.m40385a(i3) && (d = layoutParams.m40371d()) != null) {
                    int[] iArr2 = this.f2923k;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    d.mo21500a(this, (CoordinatorLayout) childAt, view, i, i2, iArr2, i3);
                    if (i > 0) {
                        i4 = Math.max(i6, this.f2923k[0]);
                    } else {
                        i4 = Math.min(i6, this.f2923k[0]);
                    }
                    if (i2 > 0) {
                        i5 = Math.max(i7, this.f2923k[1]);
                    } else {
                        i5 = Math.min(i7, this.f2923k[1]);
                    }
                    i6 = i4;
                    i7 = i5;
                    z = true;
                }
            }
        }
        iArr[0] = i6;
        iArr[1] = i7;
        if (z) {
            m40421b(1);
        }
    }
}
