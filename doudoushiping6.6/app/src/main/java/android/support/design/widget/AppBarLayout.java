package android.support.design.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0213ak;
import android.support.annotation.AbstractC0225au;
import android.support.annotation.RestrictTo;
import android.support.design.C0318R;
import android.support.design.widget.CoordinatorLayout;
import android.support.p019v4.math.MathUtils;
import android.support.p019v4.util.ObjectsCompat;
import android.support.p019v4.view.AbsSavedState;
import android.support.p019v4.view.OnApplyWindowInsetsListener;
import android.support.p019v4.view.ViewCompat;
import android.support.p019v4.view.WindowInsetsCompat;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.LinearLayout;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

@CoordinatorLayout.AbstractC0390b(m71438a = Behavior.class)
/* loaded from: classes3.dex */
public class AppBarLayout extends LinearLayout {

    /* renamed from: a */
    static final int f1064a = 0;

    /* renamed from: b */
    static final int f1065b = 1;

    /* renamed from: c */
    static final int f1066c = 2;

    /* renamed from: d */
    static final int f1067d = 4;

    /* renamed from: e */
    static final int f1068e = 8;

    /* renamed from: f */
    private static final int f1069f = -1;

    /* renamed from: g */
    private int f1070g;

    /* renamed from: h */
    private int f1071h;

    /* renamed from: i */
    private int f1072i;

    /* renamed from: j */
    private boolean f1073j;

    /* renamed from: k */
    private int f1074k;

    /* renamed from: l */
    private WindowInsetsCompat f1075l;

    /* renamed from: m */
    private List<AbstractC0347a> f1076m;

    /* renamed from: n */
    private boolean f1077n;

    /* renamed from: o */
    private boolean f1078o;

    /* renamed from: p */
    private int[] f1079p;

    /* renamed from: android.support.design.widget.AppBarLayout$a */
    /* loaded from: classes3.dex */
    public interface AbstractC0347a {
        void onOffsetChanged(AppBarLayout appBarLayout, int i);
    }

    @Deprecated
    public float getTargetElevation() {
        return 0.0f;
    }

    public AppBarLayout(Context context) {
        this(context, null);
    }

    public AppBarLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1070g = -1;
        this.f1071h = -1;
        this.f1072i = -1;
        this.f1074k = 0;
        setOrientation(1);
        C0451l.m71142a(context);
        if (Build.VERSION.SDK_INT >= 21) {
            C0454o.m71132a(this);
            C0454o.m71130a(this, attributeSet, 0, C0318R.style.Widget_Design_AppBarLayout);
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0318R.styleable.AppBarLayout, 0, C0318R.style.Widget_Design_AppBarLayout);
        ViewCompat.setBackground(this, obtainStyledAttributes.getDrawable(C0318R.styleable.AppBarLayout_android_background));
        if (obtainStyledAttributes.hasValue(C0318R.styleable.AppBarLayout_expanded)) {
            m71624a(obtainStyledAttributes.getBoolean(C0318R.styleable.AppBarLayout_expanded, false), false, false);
        }
        if (Build.VERSION.SDK_INT >= 21 && obtainStyledAttributes.hasValue(C0318R.styleable.AppBarLayout_elevation)) {
            C0454o.m71131a(this, obtainStyledAttributes.getDimensionPixelSize(C0318R.styleable.AppBarLayout_elevation, 0));
        }
        if (Build.VERSION.SDK_INT >= 26) {
            if (obtainStyledAttributes.hasValue(C0318R.styleable.AppBarLayout_android_keyboardNavigationCluster)) {
                setKeyboardNavigationCluster(obtainStyledAttributes.getBoolean(C0318R.styleable.AppBarLayout_android_keyboardNavigationCluster, false));
            }
            if (obtainStyledAttributes.hasValue(C0318R.styleable.AppBarLayout_android_touchscreenBlocksFocus)) {
                setTouchscreenBlocksFocus(obtainStyledAttributes.getBoolean(C0318R.styleable.AppBarLayout_android_touchscreenBlocksFocus, false));
            }
        }
        obtainStyledAttributes.recycle();
        ViewCompat.setOnApplyWindowInsetsListener(this, new OnApplyWindowInsetsListener() { // from class: android.support.design.widget.AppBarLayout.1
            @Override // android.support.p019v4.view.OnApplyWindowInsetsListener
            public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return AppBarLayout.this.m71628a(windowInsetsCompat);
            }
        });
    }

    public void addOnOffsetChangedListener(AbstractC0347a aVar) {
        if (this.f1076m == null) {
            this.f1076m = new ArrayList();
        }
        if (aVar != null && !this.f1076m.contains(aVar)) {
            this.f1076m.add(aVar);
        }
    }

    public void removeOnOffsetChangedListener(AbstractC0347a aVar) {
        List<AbstractC0347a> list = this.f1076m;
        if (list != null && aVar != null) {
            list.remove(aVar);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        m71618f();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        m71618f();
        int i5 = 0;
        this.f1073j = false;
        int childCount = getChildCount();
        while (true) {
            if (i5 >= childCount) {
                break;
            } else if (((LayoutParams) getChildAt(i5).getLayoutParams()).m71589b() != null) {
                this.f1073j = true;
                break;
            } else {
                i5++;
            }
        }
        m71619e();
    }

    /* renamed from: e */
    private void m71619e() {
        int childCount = getChildCount();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= childCount) {
                break;
            } else if (((LayoutParams) getChildAt(i).getLayoutParams()).m71588c()) {
                z = true;
                break;
            } else {
                i++;
            }
        }
        m71622b(z);
    }

    /* renamed from: f */
    private void m71618f() {
        this.f1070g = -1;
        this.f1071h = -1;
        this.f1072i = -1;
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i) {
        if (i == 1) {
            super.setOrientation(i);
            return;
        }
        throw new IllegalArgumentException("AppBarLayout is always vertical and does not support horizontal orientation");
    }

    public void setExpanded(boolean z) {
        setExpanded(z, ViewCompat.isLaidOut(this));
    }

    public void setExpanded(boolean z, boolean z2) {
        m71624a(z, z2, true);
    }

    /* renamed from: a */
    private void m71624a(boolean z, boolean z2, boolean z3) {
        int i = 0;
        int i2 = (z ? 1 : 2) | (z2 ? 4 : 0);
        if (z3) {
            i = 8;
        }
        this.f1074k = i2 | i;
        requestLayout();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -2);
    }

    /* renamed from: a */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (Build.VERSION.SDK_INT >= 19 && (layoutParams instanceof LinearLayout.LayoutParams)) {
            return new LayoutParams((LinearLayout.LayoutParams) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new LayoutParams(layoutParams);
    }

    /* renamed from: b */
    boolean m71623b() {
        return this.f1073j;
    }

    public final int getTotalScrollRange() {
        int i = this.f1070g;
        if (i != -1) {
            return i;
        }
        int childCount = getChildCount();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 >= childCount) {
                break;
            }
            View childAt = getChildAt(i2);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int i4 = layoutParams.f1104i;
            if ((i4 & 1) == 0) {
                break;
            }
            i3 += measuredHeight + layoutParams.topMargin + layoutParams.bottomMargin;
            if ((i4 & 2) != 0) {
                i3 -= ViewCompat.getMinimumHeight(childAt);
                break;
            }
            i2++;
        }
        int max = Math.max(0, i3 - getTopInset());
        this.f1070g = max;
        return max;
    }

    /* renamed from: c */
    boolean m71621c() {
        return getTotalScrollRange() != 0;
    }

    int getUpNestedPreScrollRange() {
        return getTotalScrollRange();
    }

    int getDownNestedPreScrollRange() {
        int i;
        int i2 = this.f1071h;
        if (i2 != -1) {
            return i2;
        }
        int i3 = 0;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int i4 = layoutParams.f1104i;
            if ((i4 & 5) == 5) {
                int i5 = i3 + layoutParams.topMargin + layoutParams.bottomMargin;
                if ((i4 & 8) != 0) {
                    i3 = i5 + ViewCompat.getMinimumHeight(childAt);
                } else {
                    if ((i4 & 2) != 0) {
                        i = ViewCompat.getMinimumHeight(childAt);
                    } else {
                        i = getTopInset();
                    }
                    i3 = i5 + (measuredHeight - i);
                }
            } else if (i3 > 0) {
                break;
            }
        }
        int max = Math.max(0, i3);
        this.f1071h = max;
        return max;
    }

    int getDownNestedScrollRange() {
        int i = this.f1072i;
        if (i != -1) {
            return i;
        }
        int childCount = getChildCount();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i2 >= childCount) {
                break;
            }
            View childAt = getChildAt(i2);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int i4 = layoutParams.f1104i;
            if ((i4 & 1) == 0) {
                break;
            }
            i3 += measuredHeight;
            if ((i4 & 2) != 0) {
                i3 -= ViewCompat.getMinimumHeight(childAt) + getTopInset();
                break;
            }
            i2++;
        }
        int max = Math.max(0, i3);
        this.f1072i = max;
        return max;
    }

    /* renamed from: a */
    void m71629a(int i) {
        List<AbstractC0347a> list = this.f1076m;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                AbstractC0347a aVar = this.f1076m.get(i2);
                if (aVar != null) {
                    aVar.onOffsetChanged(this, i);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int getMinimumHeightForVisibleOverlappingContent() {
        int topInset = getTopInset();
        int minimumHeight = ViewCompat.getMinimumHeight(this);
        if (minimumHeight == 0) {
            int childCount = getChildCount();
            minimumHeight = childCount >= 1 ? ViewCompat.getMinimumHeight(getChildAt(childCount - 1)) : 0;
            if (minimumHeight == 0) {
                return getHeight() / 3;
            }
        }
        return (minimumHeight * 2) + topInset;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int i) {
        if (this.f1079p == null) {
            this.f1079p = new int[2];
        }
        int[] iArr = this.f1079p;
        int[] onCreateDrawableState = super.onCreateDrawableState(i + iArr.length);
        iArr[0] = this.f1077n ? C0318R.attr.state_collapsible : -C0318R.attr.state_collapsible;
        iArr[1] = (!this.f1077n || !this.f1078o) ? -C0318R.attr.state_collapsed : C0318R.attr.state_collapsed;
        return mergeDrawableStates(onCreateDrawableState, iArr);
    }

    /* renamed from: b */
    private boolean m71622b(boolean z) {
        if (this.f1077n == z) {
            return false;
        }
        this.f1077n = z;
        refreshDrawableState();
        return true;
    }

    /* renamed from: a */
    boolean m71625a(boolean z) {
        if (this.f1078o == z) {
            return false;
        }
        this.f1078o = z;
        refreshDrawableState();
        return true;
    }

    @Deprecated
    public void setTargetElevation(float f) {
        if (Build.VERSION.SDK_INT >= 21) {
            C0454o.m71131a(this, f);
        }
    }

    int getPendingAction() {
        return this.f1074k;
    }

    /* renamed from: d */
    void m71620d() {
        this.f1074k = 0;
    }

    @AbstractC0225au
    final int getTopInset() {
        WindowInsetsCompat windowInsetsCompat = this.f1075l;
        if (windowInsetsCompat != null) {
            return windowInsetsCompat.getSystemWindowInsetTop();
        }
        return 0;
    }

    /* renamed from: a */
    WindowInsetsCompat m71628a(WindowInsetsCompat windowInsetsCompat) {
        WindowInsetsCompat windowInsetsCompat2 = ViewCompat.getFitsSystemWindows(this) ? windowInsetsCompat : null;
        if (!ObjectsCompat.equals(this.f1075l, windowInsetsCompat2)) {
            this.f1075l = windowInsetsCompat2;
            m71618f();
        }
        return windowInsetsCompat;
    }

    /* loaded from: classes3.dex */
    public static class LayoutParams extends LinearLayout.LayoutParams {

        /* renamed from: a */
        public static final int f1096a = 1;

        /* renamed from: b */
        public static final int f1097b = 2;

        /* renamed from: c */
        public static final int f1098c = 4;

        /* renamed from: d */
        public static final int f1099d = 8;

        /* renamed from: e */
        public static final int f1100e = 16;

        /* renamed from: f */
        static final int f1101f = 5;

        /* renamed from: g */
        static final int f1102g = 17;

        /* renamed from: h */
        static final int f1103h = 10;

        /* renamed from: i */
        int f1104i;

        /* renamed from: j */
        Interpolator f1105j;

        @Retention(RetentionPolicy.SOURCE)
        @RestrictTo(m72232a = {RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: android.support.design.widget.AppBarLayout$LayoutParams$a */
        /* loaded from: classes3.dex */
        public @interface AbstractC0346a {
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f1104i = 1;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0318R.styleable.AppBarLayout_Layout);
            this.f1104i = obtainStyledAttributes.getInt(C0318R.styleable.AppBarLayout_Layout_layout_scrollFlags, 0);
            if (obtainStyledAttributes.hasValue(C0318R.styleable.AppBarLayout_Layout_layout_scrollInterpolator)) {
                this.f1105j = AnimationUtils.loadInterpolator(context, obtainStyledAttributes.getResourceId(C0318R.styleable.AppBarLayout_Layout_layout_scrollInterpolator, 0));
            }
            obtainStyledAttributes.recycle();
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.f1104i = 1;
        }

        public LayoutParams(int i, int i2, float f) {
            super(i, i2, f);
            this.f1104i = 1;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1104i = 1;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f1104i = 1;
        }

        @AbstractC0213ak(m72229a = 19)
        public LayoutParams(LinearLayout.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1104i = 1;
        }

        @AbstractC0213ak(m72229a = 19)
        public LayoutParams(LayoutParams layoutParams) {
            super((LinearLayout.LayoutParams) layoutParams);
            this.f1104i = 1;
            this.f1104i = layoutParams.f1104i;
            this.f1105j = layoutParams.f1105j;
        }

        /* renamed from: a */
        public void m71591a(int i) {
            this.f1104i = i;
        }

        /* renamed from: a */
        public int m71592a() {
            return this.f1104i;
        }

        /* renamed from: a */
        public void m71590a(Interpolator interpolator) {
            this.f1105j = interpolator;
        }

        /* renamed from: b */
        public Interpolator m71589b() {
            return this.f1105j;
        }

        /* renamed from: c */
        boolean m71588c() {
            int i = this.f1104i;
            return (i & 1) == 1 && (i & 10) != 0;
        }
    }

    /* loaded from: classes3.dex */
    public static class Behavior extends HeaderBehavior<AppBarLayout> {

        /* renamed from: b */
        private static final int f1081b = 600;

        /* renamed from: c */
        private static final int f1082c = -1;

        /* renamed from: d */
        private int f1083d;

        /* renamed from: e */
        private ValueAnimator f1084e;

        /* renamed from: f */
        private int f1085f = -1;

        /* renamed from: g */
        private boolean f1086g;

        /* renamed from: h */
        private float f1087h;

        /* renamed from: i */
        private WeakReference<View> f1088i;

        /* renamed from: j */
        private AbstractC0345a f1089j;

        /* renamed from: android.support.design.widget.AppBarLayout$Behavior$a */
        /* loaded from: classes3.dex */
        public static abstract class AbstractC0345a {
            /* renamed from: a */
            public abstract boolean m71593a(@AbstractC0208af AppBarLayout appBarLayout);
        }

        /* renamed from: a */
        private static boolean m71616a(int i, int i2) {
            return (i & i2) == i2;
        }

        @Override // android.support.design.widget.ViewOffsetBehavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ boolean mo71285a(int i) {
            return super.mo71285a(i);
        }

        @Override // android.support.design.widget.ViewOffsetBehavior
        /* renamed from: b */
        public /* bridge */ /* synthetic */ boolean mo71284b(int i) {
            return super.mo71284b(i);
        }

        @Override // android.support.design.widget.ViewOffsetBehavior
        /* renamed from: c */
        public /* bridge */ /* synthetic */ int mo71282c() {
            return super.mo71282c();
        }

        @Override // android.support.design.widget.ViewOffsetBehavior
        /* renamed from: d */
        public /* bridge */ /* synthetic */ int mo71281d() {
            return super.mo71281d();
        }

        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        /* renamed from: a */
        public boolean mo35610a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, View view2, int i, int i2) {
            ValueAnimator valueAnimator;
            boolean z = (i & 2) != 0 && appBarLayout.m71621c() && coordinatorLayout.getHeight() - view.getHeight() <= appBarLayout.getHeight();
            if (z && (valueAnimator = this.f1084e) != null) {
                valueAnimator.cancel();
            }
            this.f1088i = null;
            return z;
        }

        /* renamed from: a */
        public void mo35611a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i, int i2, int[] iArr, int i3) {
            int i4;
            int i5;
            if (i2 != 0) {
                if (i2 < 0) {
                    int i6 = -appBarLayout.getTotalScrollRange();
                    i4 = appBarLayout.getDownNestedPreScrollRange() + i6;
                    i5 = i6;
                } else {
                    i5 = -appBarLayout.getUpNestedPreScrollRange();
                    i4 = 0;
                }
                if (i5 != i4) {
                    iArr[1] = m71383b(coordinatorLayout, (CoordinatorLayout) appBarLayout, i2, i5, i4);
                }
            }
        }

        /* renamed from: a */
        public void mo42041a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i, int i2, int i3, int i4, int i5) {
            if (i4 < 0) {
                m71383b(coordinatorLayout, (CoordinatorLayout) appBarLayout, i4, -appBarLayout.getDownNestedScrollRange(), 0);
            }
        }

        /* renamed from: a */
        public void mo35612a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i) {
            if (i == 0) {
                m71598c(coordinatorLayout, appBarLayout);
            }
            this.f1088i = new WeakReference<>(view);
        }

        /* renamed from: a */
        public void m71615a(@AbstractC0209ag AbstractC0345a aVar) {
            this.f1089j = aVar;
        }

        /* renamed from: a */
        private void m71610a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i, float f) {
            int i2;
            int abs = Math.abs(mo71384b() - i);
            float abs2 = Math.abs(f);
            if (abs2 > 0.0f) {
                i2 = Math.round((abs / abs2) * 1000.0f) * 3;
            } else {
                i2 = (int) (((abs / appBarLayout.getHeight()) + 1.0f) * 150.0f);
            }
            m71609a(coordinatorLayout, appBarLayout, i, i2);
        }

        /* renamed from: a */
        private void m71609a(final CoordinatorLayout coordinatorLayout, final AppBarLayout appBarLayout, int i, int i2) {
            int b = mo71384b();
            if (b == i) {
                ValueAnimator valueAnimator = this.f1084e;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.f1084e.cancel();
                    return;
                }
                return;
            }
            ValueAnimator valueAnimator2 = this.f1084e;
            if (valueAnimator2 == null) {
                this.f1084e = new ValueAnimator();
                this.f1084e.setInterpolator(C0426a.f1478e);
                this.f1084e.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: android.support.design.widget.AppBarLayout.Behavior.1
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        Behavior.this.m71385a_(coordinatorLayout, appBarLayout, ((Integer) valueAnimator3.getAnimatedValue()).intValue());
                    }
                });
            } else {
                valueAnimator2.cancel();
            }
            this.f1084e.setDuration(Math.min(i2, 600));
            this.f1084e.setIntValues(b, i);
            this.f1084e.start();
        }

        /* renamed from: a */
        private int m71612a(AppBarLayout appBarLayout, int i) {
            int childCount = appBarLayout.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = appBarLayout.getChildAt(i2);
                int i3 = -i;
                if (childAt.getTop() <= i3 && childAt.getBottom() >= i3) {
                    return i2;
                }
            }
            return -1;
        }

        /* renamed from: c */
        private void m71598c(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            int b = mo71384b();
            int a = m71612a(appBarLayout, b);
            if (a >= 0) {
                View childAt = appBarLayout.getChildAt(a);
                int a2 = ((LayoutParams) childAt.getLayoutParams()).m71592a();
                if ((a2 & 17) == 17) {
                    int i = -childAt.getTop();
                    int i2 = -childAt.getBottom();
                    if (a == appBarLayout.getChildCount() - 1) {
                        i2 += appBarLayout.getTopInset();
                    }
                    if (m71616a(a2, 2)) {
                        i2 += ViewCompat.getMinimumHeight(childAt);
                    } else if (m71616a(a2, 5)) {
                        int minimumHeight = ViewCompat.getMinimumHeight(childAt) + i2;
                        if (b < minimumHeight) {
                            i = minimumHeight;
                        } else {
                            i2 = minimumHeight;
                        }
                    }
                    if (b < (i2 + i) / 2) {
                        i = i2;
                    }
                    m71610a(coordinatorLayout, appBarLayout, MathUtils.clamp(i, -appBarLayout.getTotalScrollRange(), 0), 0.0f);
                }
            }
        }

        /* renamed from: a */
        public boolean mo42043a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i, int i2, int i3, int i4) {
            if (((CoordinatorLayout.C0393e) appBarLayout.getLayoutParams()).height != -2) {
                return super.mo42043a(coordinatorLayout, (CoordinatorLayout) appBarLayout, i, i2, i3, i4);
            }
            coordinatorLayout.m71493a(appBarLayout, i, i2, View.MeasureSpec.makeMeasureSpec(0, 0), i4);
            return true;
        }

        /* renamed from: a */
        public boolean mo35614a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i) {
            int i2;
            boolean a = super.mo35614a(coordinatorLayout, (CoordinatorLayout) appBarLayout, i);
            int pendingAction = appBarLayout.getPendingAction();
            int i3 = this.f1085f;
            if (i3 >= 0 && (pendingAction & 8) == 0) {
                View childAt = appBarLayout.getChildAt(i3);
                int i4 = -childAt.getBottom();
                if (this.f1086g) {
                    i2 = ViewCompat.getMinimumHeight(childAt) + appBarLayout.getTopInset();
                } else {
                    i2 = Math.round(childAt.getHeight() * this.f1087h);
                }
                m71385a_(coordinatorLayout, appBarLayout, i4 + i2);
            } else if (pendingAction != 0) {
                boolean z = (pendingAction & 4) != 0;
                if ((pendingAction & 2) != 0) {
                    int i5 = -appBarLayout.getUpNestedPreScrollRange();
                    if (z) {
                        m71610a(coordinatorLayout, appBarLayout, i5, 0.0f);
                    } else {
                        m71385a_(coordinatorLayout, appBarLayout, i5);
                    }
                } else if ((pendingAction & 1) != 0) {
                    if (z) {
                        m71610a(coordinatorLayout, appBarLayout, 0, 0.0f);
                    } else {
                        m71385a_(coordinatorLayout, appBarLayout, 0);
                    }
                }
            }
            appBarLayout.m71620d();
            this.f1085f = -1;
            mo71284b(MathUtils.clamp(mo71281d(), -appBarLayout.getTotalScrollRange(), 0));
            m71606a(coordinatorLayout, appBarLayout, mo71281d(), 0, true);
            appBarLayout.m71629a(mo71281d());
            return a;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public boolean mo71381c(AppBarLayout appBarLayout) {
            AbstractC0345a aVar = this.f1089j;
            if (aVar != null) {
                return aVar.m71593a(appBarLayout);
            }
            WeakReference<View> weakReference = this.f1088i;
            if (weakReference == null) {
                return true;
            }
            View view = weakReference.get();
            return view != null && view.isShown() && !view.canScrollVertically(-1);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo71389a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            m71598c(coordinatorLayout, appBarLayout);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: b  reason: avoid collision after fix types in other method */
        public int mo71382b(AppBarLayout appBarLayout) {
            return -appBarLayout.getDownNestedScrollRange();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: c  reason: avoid collision after fix types in other method */
        public int mo71386a(AppBarLayout appBarLayout) {
            return appBarLayout.getTotalScrollRange();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public int mo71387a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i, int i2, int i3) {
            int b = mo71384b();
            int i4 = 0;
            if (i2 == 0 || b < i2 || b > i3) {
                this.f1083d = 0;
            } else {
                int clamp = MathUtils.clamp(i, i2, i3);
                if (b != clamp) {
                    int b2 = appBarLayout.m71623b() ? m71602b(appBarLayout, clamp) : clamp;
                    boolean b3 = mo71284b(b2);
                    i4 = b - clamp;
                    this.f1083d = clamp - b2;
                    if (!b3 && appBarLayout.m71623b()) {
                        coordinatorLayout.m71479b(appBarLayout);
                    }
                    appBarLayout.m71629a(mo71281d());
                    m71606a(coordinatorLayout, appBarLayout, clamp, clamp < b ? -1 : 1, false);
                }
            }
            return i4;
        }

        @AbstractC0225au
        /* renamed from: a */
        boolean m71617a() {
            ValueAnimator valueAnimator = this.f1084e;
            return valueAnimator != null && valueAnimator.isRunning();
        }

        /* renamed from: b */
        private int m71602b(AppBarLayout appBarLayout, int i) {
            int abs = Math.abs(i);
            int childCount = appBarLayout.getChildCount();
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i3 >= childCount) {
                    break;
                }
                View childAt = appBarLayout.getChildAt(i3);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                Interpolator b = layoutParams.m71589b();
                if (abs < childAt.getTop() || abs > childAt.getBottom()) {
                    i3++;
                } else if (b != null) {
                    int a = layoutParams.m71592a();
                    if ((a & 1) != 0) {
                        i2 = 0 + childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
                        if ((a & 2) != 0) {
                            i2 -= ViewCompat.getMinimumHeight(childAt);
                        }
                    }
                    if (ViewCompat.getFitsSystemWindows(childAt)) {
                        i2 -= appBarLayout.getTopInset();
                    }
                    if (i2 > 0) {
                        float f = i2;
                        return Integer.signum(i) * (childAt.getTop() + Math.round(f * b.getInterpolation((abs - childAt.getTop()) / f)));
                    }
                }
            }
            return i;
        }

        /* renamed from: a */
        private void m71606a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i, int i2, boolean z) {
            View c = m71599c(appBarLayout, i);
            if (c != null) {
                int a = ((LayoutParams) c.getLayoutParams()).m71592a();
                boolean z2 = false;
                if ((a & 1) != 0) {
                    int minimumHeight = ViewCompat.getMinimumHeight(c);
                    if (i2 <= 0 || (a & 12) == 0 ? !((a & 2) == 0 || (-i) < (c.getBottom() - minimumHeight) - appBarLayout.getTopInset()) : (-i) >= (c.getBottom() - minimumHeight) - appBarLayout.getTopInset()) {
                        z2 = true;
                    }
                }
                boolean a2 = appBarLayout.m71625a(z2);
                if (Build.VERSION.SDK_INT < 11) {
                    return;
                }
                if (z || (a2 && m71597d(coordinatorLayout, appBarLayout))) {
                    appBarLayout.jumpDrawablesToCurrentState();
                }
            }
        }

        /* renamed from: d */
        private boolean m71597d(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            List<View> d = coordinatorLayout.m71468d(appBarLayout);
            int size = d.size();
            for (int i = 0; i < size; i++) {
                CoordinatorLayout.Behavior b = ((CoordinatorLayout.C0393e) d.get(i).getLayoutParams()).m71427b();
                if (b instanceof ScrollingViewBehavior) {
                    return ((ScrollingViewBehavior) b).m71378b() != 0;
                }
            }
            return false;
        }

        /* renamed from: c */
        private static View m71599c(AppBarLayout appBarLayout, int i) {
            int abs = Math.abs(i);
            int childCount = appBarLayout.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = appBarLayout.getChildAt(i2);
                if (abs >= childAt.getTop() && abs <= childAt.getBottom()) {
                    return childAt;
                }
            }
            return null;
        }

        @Override // android.support.design.widget.HeaderBehavior
        /* renamed from: b */
        int mo71384b() {
            return mo71281d() + this.f1083d;
        }

        /* renamed from: b */
        public Parcelable mo71452b(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            Parcelable b = super.mo71452b(coordinatorLayout, (CoordinatorLayout) appBarLayout);
            int d = mo71281d();
            int childCount = appBarLayout.getChildCount();
            boolean z = false;
            for (int i = 0; i < childCount; i++) {
                View childAt = appBarLayout.getChildAt(i);
                int bottom = childAt.getBottom() + d;
                if (childAt.getTop() + d <= 0 && bottom >= 0) {
                    SavedState savedState = new SavedState(b);
                    savedState.f1093a = i;
                    if (bottom == ViewCompat.getMinimumHeight(childAt) + appBarLayout.getTopInset()) {
                        z = true;
                    }
                    savedState.f1095c = z;
                    savedState.f1094b = bottom / childAt.getHeight();
                    return savedState;
                }
            }
            return b;
        }

        /* renamed from: a */
        public void mo71459a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, Parcelable parcelable) {
            if (parcelable instanceof SavedState) {
                SavedState savedState = (SavedState) parcelable;
                super.mo71459a(coordinatorLayout, (CoordinatorLayout) appBarLayout, savedState.getSuperState());
                this.f1085f = savedState.f1093a;
                this.f1087h = savedState.f1094b;
                this.f1086g = savedState.f1095c;
                return;
            }
            super.mo71459a(coordinatorLayout, (CoordinatorLayout) appBarLayout, parcelable);
            this.f1085f = -1;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* loaded from: classes3.dex */
        public static class SavedState extends AbsSavedState {
            public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: android.support.design.widget.AppBarLayout.Behavior.SavedState.1
                /* renamed from: a */
                public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                    return new SavedState(parcel, classLoader);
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
            int f1093a;

            /* renamed from: b */
            float f1094b;

            /* renamed from: c */
            boolean f1095c;

            public SavedState(Parcel parcel, ClassLoader classLoader) {
                super(parcel, classLoader);
                this.f1093a = parcel.readInt();
                this.f1094b = parcel.readFloat();
                this.f1095c = parcel.readByte() != 0;
            }

            public SavedState(Parcelable parcelable) {
                super(parcelable);
            }

            @Override // android.support.p019v4.view.AbsSavedState, android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i) {
                super.writeToParcel(parcel, i);
                parcel.writeInt(this.f1093a);
                parcel.writeFloat(this.f1094b);
                parcel.writeByte(this.f1095c ? (byte) 1 : (byte) 0);
            }
        }
    }

    /* loaded from: classes3.dex */
    public static class ScrollingViewBehavior extends HeaderScrollingViewBehavior {
        @Override // android.support.design.widget.ViewOffsetBehavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ boolean mo71285a(int i) {
            return super.mo71285a(i);
        }

        @Override // android.support.design.widget.ViewOffsetBehavior, android.support.design.widget.CoordinatorLayout.Behavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ boolean mo35614a(CoordinatorLayout coordinatorLayout, View view, int i) {
            return super.mo35614a(coordinatorLayout, (CoordinatorLayout) view, i);
        }

        @Override // android.support.design.widget.HeaderScrollingViewBehavior, android.support.design.widget.CoordinatorLayout.Behavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ boolean mo42043a(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int i4) {
            return super.mo42043a(coordinatorLayout, view, i, i2, i3, i4);
        }

        @Override // android.support.design.widget.ViewOffsetBehavior
        /* renamed from: b */
        public /* bridge */ /* synthetic */ boolean mo71284b(int i) {
            return super.mo71284b(i);
        }

        @Override // android.support.design.widget.ViewOffsetBehavior
        /* renamed from: c */
        public /* bridge */ /* synthetic */ int mo71282c() {
            return super.mo71282c();
        }

        @Override // android.support.design.widget.ViewOffsetBehavior
        /* renamed from: d */
        public /* bridge */ /* synthetic */ int mo71281d() {
            return super.mo71281d();
        }

        public ScrollingViewBehavior() {
        }

        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0318R.styleable.ScrollingViewBehavior_Layout);
            m71375c(obtainStyledAttributes.getDimensionPixelSize(C0318R.styleable.ScrollingViewBehavior_Layout_behavior_overlapTop, 0));
            obtainStyledAttributes.recycle();
        }

        @Override // android.support.design.widget.CoordinatorLayout.Behavior
        /* renamed from: a */
        public boolean mo42042a(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return view2 instanceof AppBarLayout;
        }

        @Override // android.support.design.widget.CoordinatorLayout.Behavior
        /* renamed from: b */
        public boolean mo42039b(CoordinatorLayout coordinatorLayout, View view, View view2) {
            m71585e(coordinatorLayout, view, view2);
            return false;
        }

        @Override // android.support.design.widget.CoordinatorLayout.Behavior
        /* renamed from: a */
        public boolean mo71460a(CoordinatorLayout coordinatorLayout, View view, Rect rect, boolean z) {
            AppBarLayout a = mo71376b(coordinatorLayout.m71473c(view));
            if (a != null) {
                rect.offset(view.getLeft(), view.getTop());
                Rect rect2 = this.f1331a;
                rect2.set(0, 0, coordinatorLayout.getWidth(), coordinatorLayout.getHeight());
                if (!rect2.contains(rect)) {
                    a.setExpanded(false, !z);
                    return true;
                }
            }
            return false;
        }

        /* renamed from: e */
        private void m71585e(CoordinatorLayout coordinatorLayout, View view, View view2) {
            CoordinatorLayout.Behavior b = ((CoordinatorLayout.C0393e) view2.getLayoutParams()).m71427b();
            if (b instanceof Behavior) {
                ViewCompat.offsetTopAndBottom(view, (((view2.getBottom() - view.getTop()) + ((Behavior) b).f1083d) + m71380a()) - m71374c(view2));
            }
        }

        @Override // android.support.design.widget.HeaderScrollingViewBehavior
        /* renamed from: a */
        float mo71379a(View view) {
            int i;
            if (view instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view;
                int totalScrollRange = appBarLayout.getTotalScrollRange();
                int downNestedPreScrollRange = appBarLayout.getDownNestedPreScrollRange();
                int a = m71587a(appBarLayout);
                if ((downNestedPreScrollRange == 0 || totalScrollRange + a > downNestedPreScrollRange) && (i = totalScrollRange - downNestedPreScrollRange) != 0) {
                    return (a / i) + 1.0f;
                }
            }
            return 0.0f;
        }

        /* renamed from: a */
        private static int m71587a(AppBarLayout appBarLayout) {
            CoordinatorLayout.Behavior b = ((CoordinatorLayout.C0393e) appBarLayout.getLayoutParams()).m71427b();
            if (b instanceof Behavior) {
                return ((Behavior) b).mo71384b();
            }
            return 0;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public AppBarLayout mo71376b(List<View> list) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                View view = list.get(i);
                if (view instanceof AppBarLayout) {
                    return (AppBarLayout) view;
                }
            }
            return null;
        }

        @Override // android.support.design.widget.HeaderScrollingViewBehavior
        /* renamed from: b */
        int mo71377b(View view) {
            if (view instanceof AppBarLayout) {
                return ((AppBarLayout) view).getTotalScrollRange();
            }
            return super.mo71377b(view);
        }
    }
}
