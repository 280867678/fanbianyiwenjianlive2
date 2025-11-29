package com.google.android.material.appbar;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.p026f.MathUtils;
import androidx.core.p029h.ObjectsCompat;
import androidx.core.view.NestedScrollingChild;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.C3846R;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.p202a.C3850a;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

@CoordinatorLayout.DefaultBehavior(Behavior.class)
/* loaded from: classes.dex */
public class AppBarLayout extends LinearLayout {

    /* renamed from: a */
    static final int f21700a = 0;

    /* renamed from: b */
    static final int f21701b = 1;

    /* renamed from: c */
    static final int f21702c = 2;

    /* renamed from: d */
    static final int f21703d = 4;

    /* renamed from: e */
    static final int f21704e = 8;

    /* renamed from: f */
    private static final int f21705f = -1;

    /* renamed from: g */
    private int f21706g;

    /* renamed from: h */
    private int f21707h;

    /* renamed from: i */
    private int f21708i;

    /* renamed from: j */
    private boolean f21709j;

    /* renamed from: k */
    private int f21710k;

    /* renamed from: l */
    private WindowInsetsCompat f21711l;

    /* renamed from: m */
    private List<AbstractC3856a> f21712m;

    /* renamed from: n */
    private boolean f21713n;

    /* renamed from: o */
    private boolean f21714o;

    /* renamed from: p */
    private boolean f21715p;

    /* renamed from: q */
    private boolean f21716q;

    /* renamed from: r */
    private int[] f21717r;

    /* renamed from: com.google.android.material.appbar.AppBarLayout$a */
    /* loaded from: classes.dex */
    public interface AbstractC3856a<T extends AppBarLayout> {
        /* renamed from: a */
        void mo5879a(T t, int i);
    }

    /* renamed from: com.google.android.material.appbar.AppBarLayout$b */
    /* loaded from: classes.dex */
    public interface AbstractC3857b extends AbstractC3856a<AppBarLayout> {
        @Override // com.google.android.material.appbar.AppBarLayout.AbstractC3856a
        /* renamed from: a */
        void mo5879a(AppBarLayout appBarLayout, int i);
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
        this.f21706g = -1;
        this.f21707h = -1;
        this.f21708i = -1;
        this.f21710k = 0;
        setOrientation(1);
        if (Build.VERSION.SDK_INT >= 21) {
            ViewUtilsLollipop.m15385a(this);
            ViewUtilsLollipop.m15383a(this, attributeSet, 0, C3846R.style.Widget_Design_AppBarLayout);
        }
        TypedArray a = ThemeEnforcement.m14635a(context, attributeSet, C3846R.styleable.AppBarLayout, 0, C3846R.style.Widget_Design_AppBarLayout, new int[0]);
        ViewCompat.m35300a(this, a.getDrawable(C3846R.styleable.AppBarLayout_android_background));
        if (a.hasValue(C3846R.styleable.AppBarLayout_expanded)) {
            m15488a(a.getBoolean(C3846R.styleable.AppBarLayout_expanded, false), false, false);
        }
        if (Build.VERSION.SDK_INT >= 21 && a.hasValue(C3846R.styleable.AppBarLayout_elevation)) {
            ViewUtilsLollipop.m15384a(this, a.getDimensionPixelSize(C3846R.styleable.AppBarLayout_elevation, 0));
        }
        if (Build.VERSION.SDK_INT >= 26) {
            if (a.hasValue(C3846R.styleable.AppBarLayout_android_keyboardNavigationCluster)) {
                setKeyboardNavigationCluster(a.getBoolean(C3846R.styleable.AppBarLayout_android_keyboardNavigationCluster, false));
            }
            if (a.hasValue(C3846R.styleable.AppBarLayout_android_touchscreenBlocksFocus)) {
                setTouchscreenBlocksFocus(a.getBoolean(C3846R.styleable.AppBarLayout_android_touchscreenBlocksFocus, false));
            }
        }
        this.f21716q = a.getBoolean(C3846R.styleable.AppBarLayout_liftOnScroll, false);
        a.recycle();
        ViewCompat.m35289a(this, new OnApplyWindowInsetsListener() { // from class: com.google.android.material.appbar.AppBarLayout.1
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat amVar) {
                return AppBarLayout.this.m15493a(amVar);
            }
        });
    }

    /* renamed from: a */
    public void m15492a(AbstractC3856a aVar) {
        if (this.f21712m == null) {
            this.f21712m = new ArrayList();
        }
        if (aVar != null && !this.f21712m.contains(aVar)) {
            this.f21712m.add(aVar);
        }
    }

    /* renamed from: a */
    public void m15491a(AbstractC3857b bVar) {
        m15492a((AbstractC3856a) bVar);
    }

    /* renamed from: b */
    public void m15486b(AbstractC3856a aVar) {
        List<AbstractC3856a> list = this.f21712m;
        if (list != null && aVar != null) {
            list.remove(aVar);
        }
    }

    /* renamed from: b */
    public void m15485b(AbstractC3857b bVar) {
        m15486b((AbstractC3856a) bVar);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        m15477g();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        m15477g();
        boolean z2 = false;
        this.f21709j = false;
        int childCount = getChildCount();
        int i5 = 0;
        while (true) {
            if (i5 >= childCount) {
                break;
            } else if (((LayoutParams) getChildAt(i5).getLayoutParams()).m15444b() != null) {
                this.f21709j = true;
                break;
            } else {
                i5++;
            }
        }
        if (!this.f21713n) {
            if (this.f21716q || m15478f()) {
                z2 = true;
            }
            m15480d(z2);
        }
    }

    /* renamed from: f */
    private boolean m15478f() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (((LayoutParams) getChildAt(i).getLayoutParams()).m15443c()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: g */
    private void m15477g() {
        this.f21706g = -1;
        this.f21707h = -1;
        this.f21708i = -1;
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
        m15489a(z, ViewCompat.m35274ae(this));
    }

    /* renamed from: a */
    public void m15489a(boolean z, boolean z2) {
        m15488a(z, z2, true);
    }

    /* renamed from: a */
    private void m15488a(boolean z, boolean z2, boolean z3) {
        int i = 0;
        int i2 = (z ? 1 : 2) | (z2 ? 4 : 0);
        if (z3) {
            i = 8;
        }
        this.f21710k = i2 | i;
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
    boolean m15487b() {
        return this.f21709j;
    }

    public final int getTotalScrollRange() {
        int i = this.f21706g;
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
            int i4 = layoutParams.f21744j;
            if ((i4 & 1) == 0) {
                break;
            }
            i3 += measuredHeight + layoutParams.topMargin + layoutParams.bottomMargin;
            if ((i4 & 2) != 0) {
                i3 -= ViewCompat.m35345E(childAt);
                break;
            }
            i2++;
        }
        int max = Math.max(0, i3 - getTopInset());
        this.f21706g = max;
        return max;
    }

    /* renamed from: c */
    boolean m15483c() {
        return getTotalScrollRange() != 0;
    }

    int getUpNestedPreScrollRange() {
        return getTotalScrollRange();
    }

    int getDownNestedPreScrollRange() {
        int i = this.f21707h;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int i3 = layoutParams.f21744j;
            if ((i3 & 5) == 5) {
                int i4 = i2 + layoutParams.topMargin + layoutParams.bottomMargin;
                if ((i3 & 8) != 0) {
                    i2 = i4 + ViewCompat.m35345E(childAt);
                } else if ((i3 & 2) != 0) {
                    i2 = i4 + (measuredHeight - ViewCompat.m35345E(childAt));
                } else {
                    i2 = i4 + (measuredHeight - getTopInset());
                }
            } else if (i2 > 0) {
                break;
            }
        }
        int max = Math.max(0, i2);
        this.f21707h = max;
        return max;
    }

    int getDownNestedScrollRange() {
        int i = this.f21708i;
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
            int i4 = layoutParams.f21744j;
            if ((i4 & 1) == 0) {
                break;
            }
            i3 += measuredHeight;
            if ((i4 & 2) != 0) {
                i3 -= ViewCompat.m35345E(childAt) + getTopInset();
                break;
            }
            i2++;
        }
        int max = Math.max(0, i3);
        this.f21708i = max;
        return max;
    }

    /* renamed from: a */
    void m15496a(int i) {
        List<AbstractC3856a> list = this.f21712m;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                AbstractC3856a aVar = this.f21712m.get(i2);
                if (aVar != null) {
                    aVar.mo5879a(this, i);
                }
            }
        }
    }

    public final int getMinimumHeightForVisibleOverlappingContent() {
        int topInset = getTopInset();
        int E = ViewCompat.m35345E(this);
        if (E != 0) {
            return (E * 2) + topInset;
        }
        int childCount = getChildCount();
        int E2 = childCount >= 1 ? ViewCompat.m35345E(getChildAt(childCount - 1)) : 0;
        return E2 != 0 ? (E2 * 2) + topInset : getHeight() / 3;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int i) {
        if (this.f21717r == null) {
            this.f21717r = new int[4];
        }
        int[] iArr = this.f21717r;
        int[] onCreateDrawableState = super.onCreateDrawableState(i + iArr.length);
        iArr[0] = this.f21714o ? C3846R.attr.state_liftable : -C3846R.attr.state_liftable;
        iArr[1] = (!this.f21714o || !this.f21715p) ? -C3846R.attr.state_lifted : C3846R.attr.state_lifted;
        iArr[2] = this.f21714o ? C3846R.attr.state_collapsible : -C3846R.attr.state_collapsible;
        iArr[3] = (!this.f21714o || !this.f21715p) ? -C3846R.attr.state_collapsed : C3846R.attr.state_collapsed;
        return mergeDrawableStates(onCreateDrawableState, iArr);
    }

    /* renamed from: a */
    public boolean m15490a(boolean z) {
        this.f21713n = true;
        return m15480d(z);
    }

    /* renamed from: d */
    private boolean m15480d(boolean z) {
        if (this.f21714o == z) {
            return false;
        }
        this.f21714o = z;
        refreshDrawableState();
        return true;
    }

    /* renamed from: b */
    public boolean m15484b(boolean z) {
        return m15482c(z);
    }

    /* renamed from: c */
    boolean m15482c(boolean z) {
        if (this.f21715p == z) {
            return false;
        }
        this.f21715p = z;
        refreshDrawableState();
        return true;
    }

    public void setLiftOnScroll(boolean z) {
        this.f21716q = z;
    }

    /* renamed from: d */
    public boolean m15481d() {
        return this.f21716q;
    }

    @Deprecated
    public void setTargetElevation(float f) {
        if (Build.VERSION.SDK_INT >= 21) {
            ViewUtilsLollipop.m15384a(this, f);
        }
    }

    int getPendingAction() {
        return this.f21710k;
    }

    /* renamed from: e */
    void m15479e() {
        this.f21710k = 0;
    }

    @VisibleForTesting
    final int getTopInset() {
        WindowInsetsCompat amVar = this.f21711l;
        if (amVar != null) {
            return amVar.m34785b();
        }
        return 0;
    }

    /* renamed from: a */
    WindowInsetsCompat m15493a(WindowInsetsCompat amVar) {
        WindowInsetsCompat amVar2 = ViewCompat.m35329U(this) ? amVar : null;
        if (!ObjectsCompat.m35571a(this.f21711l, amVar2)) {
            this.f21711l = amVar2;
            m15477g();
        }
        return amVar;
    }

    /* loaded from: classes.dex */
    public static class LayoutParams extends LinearLayout.LayoutParams {

        /* renamed from: a */
        public static final int f21735a = 1;

        /* renamed from: b */
        public static final int f21736b = 2;

        /* renamed from: c */
        public static final int f21737c = 4;

        /* renamed from: d */
        public static final int f21738d = 8;

        /* renamed from: e */
        public static final int f21739e = 16;

        /* renamed from: f */
        public static final int f21740f = 32;

        /* renamed from: g */
        static final int f21741g = 5;

        /* renamed from: h */
        static final int f21742h = 17;

        /* renamed from: i */
        static final int f21743i = 10;

        /* renamed from: j */
        int f21744j;

        /* renamed from: k */
        Interpolator f21745k;

        @Retention(RetentionPolicy.SOURCE)
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* loaded from: classes.dex */
        public @interface ScrollFlags {
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f21744j = 1;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3846R.styleable.AppBarLayout_Layout);
            this.f21744j = obtainStyledAttributes.getInt(C3846R.styleable.AppBarLayout_Layout_layout_scrollFlags, 0);
            if (obtainStyledAttributes.hasValue(C3846R.styleable.AppBarLayout_Layout_layout_scrollInterpolator)) {
                this.f21745k = AnimationUtils.loadInterpolator(context, obtainStyledAttributes.getResourceId(C3846R.styleable.AppBarLayout_Layout_layout_scrollInterpolator, 0));
            }
            obtainStyledAttributes.recycle();
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.f21744j = 1;
        }

        public LayoutParams(int i, int i2, float f) {
            super(i, i2, f);
            this.f21744j = 1;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f21744j = 1;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f21744j = 1;
        }

        @RequiresApi(19)
        public LayoutParams(LinearLayout.LayoutParams layoutParams) {
            super(layoutParams);
            this.f21744j = 1;
        }

        @RequiresApi(19)
        public LayoutParams(LayoutParams layoutParams) {
            super((LinearLayout.LayoutParams) layoutParams);
            this.f21744j = 1;
            this.f21744j = layoutParams.f21744j;
            this.f21745k = layoutParams.f21745k;
        }

        /* renamed from: a */
        public void m15446a(int i) {
            this.f21744j = i;
        }

        /* renamed from: a */
        public int m15447a() {
            return this.f21744j;
        }

        /* renamed from: a */
        public void m15445a(Interpolator interpolator) {
            this.f21745k = interpolator;
        }

        /* renamed from: b */
        public Interpolator m15444b() {
            return this.f21745k;
        }

        /* renamed from: c */
        boolean m15443c() {
            int i = this.f21744j;
            return (i & 1) == 1 && (i & 10) != 0;
        }
    }

    /* loaded from: classes.dex */
    public static class Behavior extends BaseBehavior<AppBarLayout> {

        /* renamed from: com.google.android.material.appbar.AppBarLayout$Behavior$a */
        /* loaded from: classes.dex */
        public static abstract class AbstractC3855a extends BaseBehavior.AbstractC3854a<AppBarLayout> {
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo15451a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, Parcelable parcelable) {
            super.mo15451a(coordinatorLayout, (CoordinatorLayout) appBarLayout, parcelable);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo6184a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i) {
            super.mo6184a(coordinatorLayout, (CoordinatorLayout) appBarLayout, view, i);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo15450a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i, int i2, int i3, int i4, int i5) {
            super.mo15450a(coordinatorLayout, (CoordinatorLayout) appBarLayout, view, i, i2, i3, i4, i5);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo6183a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i, int i2, int[] iArr, int i3) {
            super.mo6183a(coordinatorLayout, (CoordinatorLayout) appBarLayout, view, i, i2, iArr, i3);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo15449a(@Nullable BaseBehavior.AbstractC3854a aVar) {
            super.mo15449a(aVar);
        }

        @Override // com.google.android.material.appbar.ViewOffsetBehavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ boolean mo15398a(int i) {
            return super.mo15398a(i);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ boolean mo6186a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i) {
            return super.mo6186a(coordinatorLayout, (CoordinatorLayout) appBarLayout, i);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ boolean mo15452a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i, int i2, int i3, int i4) {
            return super.mo15452a(coordinatorLayout, (CoordinatorLayout) appBarLayout, i, i2, i3, i4);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ boolean mo6182a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, View view2, int i, int i2) {
            return super.mo6182a(coordinatorLayout, (CoordinatorLayout) appBarLayout, view, view2, i, i2);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: b */
        public /* bridge */ /* synthetic */ Parcelable mo15448b(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            return super.mo15448b(coordinatorLayout, (CoordinatorLayout) appBarLayout);
        }

        @Override // com.google.android.material.appbar.ViewOffsetBehavior
        /* renamed from: b */
        public /* bridge */ /* synthetic */ boolean mo15397b(int i) {
            return super.mo15397b(i);
        }

        @Override // com.google.android.material.appbar.ViewOffsetBehavior
        /* renamed from: d */
        public /* bridge */ /* synthetic */ int mo15395d() {
            return super.mo15395d();
        }

        @Override // com.google.android.material.appbar.ViewOffsetBehavior
        /* renamed from: e */
        public /* bridge */ /* synthetic */ int mo15394e() {
            return super.mo15394e();
        }

        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public static class BaseBehavior<T extends AppBarLayout> extends HeaderBehavior<T> {

        /* renamed from: b */
        private static final int f21719b = 600;

        /* renamed from: c */
        private static final int f21720c = -1;

        /* renamed from: d */
        private int f21721d;

        /* renamed from: e */
        private int f21722e;

        /* renamed from: f */
        private ValueAnimator f21723f;

        /* renamed from: g */
        private int f21724g = -1;

        /* renamed from: h */
        private boolean f21725h;

        /* renamed from: i */
        private float f21726i;

        /* renamed from: j */
        private WeakReference<View> f21727j;

        /* renamed from: k */
        private AbstractC3854a f21728k;

        /* renamed from: com.google.android.material.appbar.AppBarLayout$BaseBehavior$a */
        /* loaded from: classes.dex */
        public static abstract class AbstractC3854a<T extends AppBarLayout> {
            /* renamed from: a */
            public abstract boolean m15453a(@NonNull T t);
        }

        /* renamed from: a */
        private static boolean m15476a(int i, int i2) {
            return (i & i2) == i2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.material.appbar.HeaderBehavior
        /* renamed from: a */
        /* bridge */ /* synthetic */ int mo15416a(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3) {
            return m15469a(coordinatorLayout, (CoordinatorLayout) ((AppBarLayout) view), i, i2, i3);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo15280a(CoordinatorLayout coordinatorLayout, View view, Parcelable parcelable) {
            mo15451a(coordinatorLayout, (CoordinatorLayout) ((AppBarLayout) view), parcelable);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo6189a(CoordinatorLayout coordinatorLayout, View view, View view2, int i) {
            mo6184a(coordinatorLayout, (CoordinatorLayout) ((AppBarLayout) view), view2, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo15473a(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int i3, int i4, int i5) {
            mo15450a(coordinatorLayout, (CoordinatorLayout) ((AppBarLayout) view), view2, i, i2, i3, i4, i5);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo6188a(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int[] iArr, int i3) {
            mo6183a(coordinatorLayout, (CoordinatorLayout) ((AppBarLayout) view), view2, i, i2, iArr, i3);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.material.appbar.ViewOffsetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ boolean mo6159a(CoordinatorLayout coordinatorLayout, View view, int i) {
            return mo6186a(coordinatorLayout, (CoordinatorLayout) ((AppBarLayout) view), i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ boolean mo15407a(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int i4) {
            return mo15452a(coordinatorLayout, (CoordinatorLayout) ((AppBarLayout) view), i, i2, i3, i4);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ boolean mo6187a(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i, int i2) {
            return mo6182a(coordinatorLayout, (CoordinatorLayout) ((AppBarLayout) view), view2, view3, i, i2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.material.appbar.HeaderBehavior
        /* renamed from: b */
        /* synthetic */ int mo15413b(View view) {
            return m15459c((BaseBehavior<T>) ((AppBarLayout) view));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.material.appbar.HeaderBehavior
        /* renamed from: c */
        /* synthetic */ int mo15410c(View view) {
            return m15462b((BaseBehavior<T>) ((AppBarLayout) view));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: d */
        public /* synthetic */ Parcelable mo15265d(CoordinatorLayout coordinatorLayout, View view) {
            return mo15448b(coordinatorLayout, (CoordinatorLayout) ((AppBarLayout) view));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.material.appbar.HeaderBehavior
        /* renamed from: d */
        /* synthetic */ boolean mo15409d(View view) {
            return m15465a((BaseBehavior<T>) ((AppBarLayout) view));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.material.appbar.HeaderBehavior
        /* renamed from: e */
        /* synthetic */ void mo15408e(CoordinatorLayout coordinatorLayout, View view) {
            m15472a(coordinatorLayout, (CoordinatorLayout) ((AppBarLayout) view));
        }

        public BaseBehavior() {
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        /* renamed from: a */
        public boolean mo6182a(CoordinatorLayout coordinatorLayout, T t, View view, View view2, int i, int i2) {
            ValueAnimator valueAnimator;
            boolean z = (i & 2) != 0 && (t.m15481d() || m15467a(coordinatorLayout, (CoordinatorLayout) t, view));
            if (z && (valueAnimator = this.f21723f) != null) {
                valueAnimator.cancel();
            }
            this.f21727j = null;
            this.f21722e = i2;
            return z;
        }

        /* renamed from: a */
        private boolean m15467a(CoordinatorLayout coordinatorLayout, T t, View view) {
            return t.m15483c() && coordinatorLayout.getHeight() - view.getHeight() <= t.getHeight();
        }

        /* renamed from: a */
        public void mo6183a(CoordinatorLayout coordinatorLayout, T t, View view, int i, int i2, int[] iArr, int i3) {
            int i4;
            int i5;
            if (i2 != 0) {
                if (i2 < 0) {
                    int i6 = -t.getTotalScrollRange();
                    i4 = t.getDownNestedPreScrollRange() + i6;
                    i5 = i6;
                } else {
                    i5 = -t.getUpNestedPreScrollRange();
                    i4 = 0;
                }
                if (i5 != i4) {
                    iArr[1] = m15412b(coordinatorLayout, (CoordinatorLayout) t, i2, i5, i4);
                    m15475a(i2, (int) t, view, i3);
                }
            }
        }

        /* renamed from: a */
        public void mo15450a(CoordinatorLayout coordinatorLayout, T t, View view, int i, int i2, int i3, int i4, int i5) {
            if (i4 < 0) {
                m15412b(coordinatorLayout, (CoordinatorLayout) t, i4, -t.getDownNestedScrollRange(), 0);
                m15475a(i4, (int) t, view, i5);
            }
            if (t.m15481d()) {
                t.m15482c(view.getScrollY() > 0);
            }
        }

        /* renamed from: a */
        private void m15475a(int i, T t, View view, int i2) {
            if (i2 == 1) {
                int c = mo15411c();
                if ((i < 0 && c == 0) || (i > 0 && c == (-t.getDownNestedScrollRange()))) {
                    ViewCompat.m35201l(view, 1);
                }
            }
        }

        /* renamed from: a */
        public void mo6184a(CoordinatorLayout coordinatorLayout, T t, View view, int i) {
            if (this.f21722e == 0 || i == 1) {
                m15460c(coordinatorLayout, (CoordinatorLayout) t);
            }
            this.f21727j = new WeakReference<>(view);
        }

        /* renamed from: a */
        public void mo15449a(@Nullable AbstractC3854a aVar) {
            this.f21728k = aVar;
        }

        /* renamed from: a */
        private void m15471a(CoordinatorLayout coordinatorLayout, T t, int i, float f) {
            int i2;
            int abs = Math.abs(mo15411c() - i);
            float abs2 = Math.abs(f);
            if (abs2 > 0.0f) {
                i2 = Math.round((abs / abs2) * 1000.0f) * 3;
            } else {
                i2 = (int) (((abs / t.getHeight()) + 1.0f) * 150.0f);
            }
            m15470a(coordinatorLayout, (CoordinatorLayout) t, i, i2);
        }

        /* renamed from: a */
        private void m15470a(final CoordinatorLayout coordinatorLayout, final T t, int i, int i2) {
            int c = mo15411c();
            if (c == i) {
                ValueAnimator valueAnimator = this.f21723f;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.f21723f.cancel();
                    return;
                }
                return;
            }
            ValueAnimator valueAnimator2 = this.f21723f;
            if (valueAnimator2 == null) {
                this.f21723f = new ValueAnimator();
                this.f21723f.setInterpolator(C3850a.f21681e);
                this.f21723f.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.appbar.AppBarLayout.BaseBehavior.1
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        BaseBehavior.this.m15415a_(coordinatorLayout, t, ((Integer) valueAnimator3.getAnimatedValue()).intValue());
                    }
                });
            } else {
                valueAnimator2.cancel();
            }
            this.f21723f.setDuration(Math.min(i2, 600));
            this.f21723f.setIntValues(c, i);
            this.f21723f.start();
        }

        /* renamed from: a */
        private int m15464a(T t, int i) {
            int childCount = t.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = t.getChildAt(i2);
                int top2 = childAt.getTop();
                int bottom = childAt.getBottom();
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (m15476a(layoutParams.m15447a(), 32)) {
                    top2 -= layoutParams.topMargin;
                    bottom += layoutParams.bottomMargin;
                }
                int i3 = -i;
                if (top2 <= i3 && bottom >= i3) {
                    return i2;
                }
            }
            return -1;
        }

        /* renamed from: c */
        private void m15460c(CoordinatorLayout coordinatorLayout, T t) {
            int c = mo15411c();
            int a = m15464a((BaseBehavior<T>) t, c);
            if (a >= 0) {
                View childAt = t.getChildAt(a);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                int a2 = layoutParams.m15447a();
                if ((a2 & 17) == 17) {
                    int i = -childAt.getTop();
                    int i2 = -childAt.getBottom();
                    if (a == t.getChildCount() - 1) {
                        i2 += t.getTopInset();
                    }
                    if (m15476a(a2, 2)) {
                        i2 += ViewCompat.m35345E(childAt);
                    } else if (m15476a(a2, 5)) {
                        int E = ViewCompat.m35345E(childAt) + i2;
                        if (c < E) {
                            i = E;
                        } else {
                            i2 = E;
                        }
                    }
                    if (m15476a(a2, 32)) {
                        i += layoutParams.topMargin;
                        i2 -= layoutParams.bottomMargin;
                    }
                    if (c < (i2 + i) / 2) {
                        i = i2;
                    }
                    m15471a(coordinatorLayout, (CoordinatorLayout) t, MathUtils.m35774a(i, -t.getTotalScrollRange(), 0), 0.0f);
                }
            }
        }

        /* renamed from: a */
        public boolean mo15452a(CoordinatorLayout coordinatorLayout, T t, int i, int i2, int i3, int i4) {
            if (((CoordinatorLayout.C0324c) t.getLayoutParams()).height != -2) {
                return super.mo15407a(coordinatorLayout, (CoordinatorLayout) t, i, i2, i3, i4);
            }
            coordinatorLayout.m36596a(t, i, i2, View.MeasureSpec.makeMeasureSpec(0, 0), i4);
            return true;
        }

        /* renamed from: a */
        public boolean mo6186a(CoordinatorLayout coordinatorLayout, T t, int i) {
            int i2;
            boolean a = super.mo6159a(coordinatorLayout, (CoordinatorLayout) t, i);
            int pendingAction = t.getPendingAction();
            int i3 = this.f21724g;
            if (i3 >= 0 && (pendingAction & 8) == 0) {
                View childAt = t.getChildAt(i3);
                int i4 = -childAt.getBottom();
                if (this.f21725h) {
                    i2 = i4 + ViewCompat.m35345E(childAt) + t.getTopInset();
                } else {
                    i2 = i4 + Math.round(childAt.getHeight() * this.f21726i);
                }
                m15415a_(coordinatorLayout, t, i2);
            } else if (pendingAction != 0) {
                boolean z = (pendingAction & 4) != 0;
                if ((pendingAction & 2) != 0) {
                    int i5 = -t.getUpNestedPreScrollRange();
                    if (z) {
                        m15471a(coordinatorLayout, (CoordinatorLayout) t, i5, 0.0f);
                    } else {
                        m15415a_(coordinatorLayout, t, i5);
                    }
                } else if ((pendingAction & 1) != 0) {
                    if (z) {
                        m15471a(coordinatorLayout, (CoordinatorLayout) t, 0, 0.0f);
                    } else {
                        m15415a_(coordinatorLayout, t, 0);
                    }
                }
            }
            t.m15479e();
            this.f21724g = -1;
            mo15397b(MathUtils.m35774a(mo15394e(), -t.getTotalScrollRange(), 0));
            m15468a(coordinatorLayout, (CoordinatorLayout) t, mo15394e(), 0, true);
            t.m15496a(mo15394e());
            return a;
        }

        /* renamed from: a */
        boolean m15465a(T t) {
            AbstractC3854a aVar = this.f21728k;
            if (aVar != null) {
                return aVar.m15453a(t);
            }
            WeakReference<View> weakReference = this.f21727j;
            if (weakReference == null) {
                return true;
            }
            View view = weakReference.get();
            return view != null && view.isShown() && !view.canScrollVertically(-1);
        }

        /* renamed from: a */
        void m15472a(CoordinatorLayout coordinatorLayout, T t) {
            m15460c(coordinatorLayout, (CoordinatorLayout) t);
        }

        /* renamed from: b */
        int m15462b(T t) {
            return -t.getDownNestedScrollRange();
        }

        /* renamed from: c */
        int m15459c(T t) {
            return t.getTotalScrollRange();
        }

        /* renamed from: a */
        int m15469a(CoordinatorLayout coordinatorLayout, T t, int i, int i2, int i3) {
            int c = mo15411c();
            int i4 = 0;
            if (i2 == 0 || c < i2 || c > i3) {
                this.f21721d = 0;
            } else {
                int a = MathUtils.m35774a(i, i2, i3);
                if (c != a) {
                    int b = t.m15487b() ? m15461b((BaseBehavior<T>) t, a) : a;
                    boolean b2 = mo15397b(b);
                    i4 = c - a;
                    this.f21721d = a - b;
                    if (!b2 && t.m15487b()) {
                        coordinatorLayout.m36581b(t);
                    }
                    t.m15496a(mo15394e());
                    m15468a(coordinatorLayout, (CoordinatorLayout) t, a, a < c ? -1 : 1, false);
                }
            }
            return i4;
        }

        @VisibleForTesting
        /* renamed from: b */
        boolean m15463b() {
            ValueAnimator valueAnimator = this.f21723f;
            return valueAnimator != null && valueAnimator.isRunning();
        }

        /* renamed from: b */
        private int m15461b(T t, int i) {
            int abs = Math.abs(i);
            int childCount = t.getChildCount();
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i3 >= childCount) {
                    break;
                }
                View childAt = t.getChildAt(i3);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                Interpolator b = layoutParams.m15444b();
                if (abs < childAt.getTop() || abs > childAt.getBottom()) {
                    i3++;
                } else if (b != null) {
                    int a = layoutParams.m15447a();
                    if ((a & 1) != 0) {
                        i2 = 0 + childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
                        if ((a & 2) != 0) {
                            i2 -= ViewCompat.m35345E(childAt);
                        }
                    }
                    if (ViewCompat.m35329U(childAt)) {
                        i2 -= t.getTopInset();
                    }
                    if (i2 > 0) {
                        float f = i2;
                        return Integer.signum(i) * (childAt.getTop() + Math.round(f * b.getInterpolation((abs - childAt.getTop()) / f)));
                    }
                }
            }
            return i;
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x0059  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x005b  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x0066  */
        /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private void m15468a(androidx.coordinatorlayout.widget.CoordinatorLayout r6, T r7, int r8, int r9, boolean r10) {
            /*
                r5 = this;
                android.view.View r0 = m15458c(r7, r8)
                if (r0 == 0) goto L_0x0073
                android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
                com.google.android.material.appbar.AppBarLayout$LayoutParams r1 = (com.google.android.material.appbar.AppBarLayout.LayoutParams) r1
                int r1 = r1.m15447a()
                r2 = r1 & 1
                r3 = 1
                r4 = 0
                if (r2 == 0) goto L_0x0046
                int r2 = androidx.core.view.ViewCompat.m35345E(r0)
                if (r9 <= 0) goto L_0x0031
                r9 = r1 & 12
                if (r9 == 0) goto L_0x0031
                int r8 = -r8
                int r9 = r0.getBottom()
                int r9 = r9 - r2
                int r0 = r7.getTopInset()
                int r9 = r9 - r0
                if (r8 < r9) goto L_0x002f
                r8 = 1
                goto L_0x0047
            L_0x002f:
                r8 = 0
                goto L_0x0047
            L_0x0031:
                r9 = r1 & 2
                if (r9 == 0) goto L_0x0046
                int r8 = -r8
                int r9 = r0.getBottom()
                int r9 = r9 - r2
                int r0 = r7.getTopInset()
                int r9 = r9 - r0
                if (r8 < r9) goto L_0x0044
                r8 = 1
                goto L_0x0047
            L_0x0044:
                r8 = 0
                goto L_0x0047
            L_0x0046:
                r8 = 0
            L_0x0047:
                boolean r9 = r7.m15481d()
                if (r9 == 0) goto L_0x005c
                android.view.View r9 = r5.m15474a(r6)
                if (r9 == 0) goto L_0x005c
                int r8 = r9.getScrollY()
                if (r8 <= 0) goto L_0x005b
                r8 = 1
                goto L_0x005c
            L_0x005b:
                r8 = 0
            L_0x005c:
                boolean r8 = r7.m15482c(r8)
                int r9 = android.os.Build.VERSION.SDK_INT
                r0 = 11
                if (r9 < r0) goto L_0x0073
                if (r10 != 0) goto L_0x0070
                if (r8 == 0) goto L_0x0073
                boolean r6 = r5.m15457d(r6, r7)
                if (r6 == 0) goto L_0x0073
            L_0x0070:
                r7.jumpDrawablesToCurrentState()
            L_0x0073:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.AppBarLayout.BaseBehavior.m15468a(androidx.coordinatorlayout.widget.CoordinatorLayout, com.google.android.material.appbar.AppBarLayout, int, int, boolean):void");
        }

        /* renamed from: d */
        private boolean m15457d(CoordinatorLayout coordinatorLayout, T t) {
            List<View> d = coordinatorLayout.m36570d(t);
            int size = d.size();
            for (int i = 0; i < size; i++) {
                CoordinatorLayout.Behavior b = ((CoordinatorLayout.C0324c) d.get(i).getLayoutParams()).m36538b();
                if (b instanceof ScrollingViewBehavior) {
                    return ((ScrollingViewBehavior) b).m15403c() != 0;
                }
            }
            return false;
        }

        /* renamed from: c */
        private static View m15458c(AppBarLayout appBarLayout, int i) {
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

        @Nullable
        /* renamed from: a */
        private View m15474a(CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = coordinatorLayout.getChildAt(i);
                if (childAt instanceof NestedScrollingChild) {
                    return childAt;
                }
            }
            return null;
        }

        @Override // com.google.android.material.appbar.HeaderBehavior
        /* renamed from: c */
        int mo15411c() {
            return mo15394e() + this.f21721d;
        }

        /* renamed from: b */
        public Parcelable mo15448b(CoordinatorLayout coordinatorLayout, T t) {
            Parcelable d = super.mo15265d(coordinatorLayout, (CoordinatorLayout) t);
            int e = mo15394e();
            int childCount = t.getChildCount();
            boolean z = false;
            for (int i = 0; i < childCount; i++) {
                View childAt = t.getChildAt(i);
                int bottom = childAt.getBottom() + e;
                if (childAt.getTop() + e <= 0 && bottom >= 0) {
                    SavedState savedState = new SavedState(d);
                    savedState.f21732a = i;
                    if (bottom == ViewCompat.m35345E(childAt) + t.getTopInset()) {
                        z = true;
                    }
                    savedState.f21734c = z;
                    savedState.f21733b = bottom / childAt.getHeight();
                    return savedState;
                }
            }
            return d;
        }

        /* renamed from: a */
        public void mo15451a(CoordinatorLayout coordinatorLayout, T t, Parcelable parcelable) {
            if (parcelable instanceof SavedState) {
                SavedState savedState = (SavedState) parcelable;
                super.mo15280a(coordinatorLayout, (CoordinatorLayout) t, savedState.getSuperState());
                this.f21724g = savedState.f21732a;
                this.f21726i = savedState.f21733b;
                this.f21725h = savedState.f21734c;
                return;
            }
            super.mo15280a(coordinatorLayout, (CoordinatorLayout) t, parcelable);
            this.f21724g = -1;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* loaded from: classes.dex */
        public static class SavedState extends AbsSavedState {
            public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: com.google.android.material.appbar.AppBarLayout.BaseBehavior.SavedState.1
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
            int f21732a;

            /* renamed from: b */
            float f21733b;

            /* renamed from: c */
            boolean f21734c;

            public SavedState(Parcel parcel, ClassLoader classLoader) {
                super(parcel, classLoader);
                this.f21732a = parcel.readInt();
                this.f21733b = parcel.readFloat();
                this.f21734c = parcel.readByte() != 0;
            }

            public SavedState(Parcelable parcelable) {
                super(parcelable);
            }

            @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i) {
                super.writeToParcel(parcel, i);
                parcel.writeInt(this.f21732a);
                parcel.writeFloat(this.f21733b);
                parcel.writeByte(this.f21734c ? (byte) 1 : (byte) 0);
            }
        }
    }

    /* loaded from: classes.dex */
    public static class ScrollingViewBehavior extends HeaderScrollingViewBehavior {
        @Override // com.google.android.material.appbar.ViewOffsetBehavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ boolean mo15398a(int i) {
            return super.mo15398a(i);
        }

        @Override // com.google.android.material.appbar.ViewOffsetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ boolean mo6159a(CoordinatorLayout coordinatorLayout, View view, int i) {
            return super.mo6159a(coordinatorLayout, (CoordinatorLayout) view, i);
        }

        @Override // com.google.android.material.appbar.HeaderScrollingViewBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ boolean mo15407a(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int i4) {
            return super.mo15407a(coordinatorLayout, view, i, i2, i3, i4);
        }

        @Override // com.google.android.material.appbar.ViewOffsetBehavior
        /* renamed from: b */
        public /* bridge */ /* synthetic */ boolean mo15397b(int i) {
            return super.mo15397b(i);
        }

        @Override // com.google.android.material.appbar.ViewOffsetBehavior
        /* renamed from: d */
        public /* bridge */ /* synthetic */ int mo15395d() {
            return super.mo15395d();
        }

        @Override // com.google.android.material.appbar.ViewOffsetBehavior
        /* renamed from: e */
        public /* bridge */ /* synthetic */ int mo15394e() {
            return super.mo15394e();
        }

        public ScrollingViewBehavior() {
        }

        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3846R.styleable.ScrollingViewBehavior_Layout);
            m15402c(obtainStyledAttributes.getDimensionPixelSize(C3846R.styleable.ScrollingViewBehavior_Layout_behavior_overlapTop, 0));
            obtainStyledAttributes.recycle();
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: a */
        public boolean mo6158a(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return view2 instanceof AppBarLayout;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: b */
        public boolean mo6150b(CoordinatorLayout coordinatorLayout, View view, View view2) {
            m15442a(view, view2);
            m15438b(view, view2);
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: a */
        public boolean mo15441a(CoordinatorLayout coordinatorLayout, View view, Rect rect, boolean z) {
            AppBarLayout a = mo15404b(coordinatorLayout.m36575c(view));
            if (a != null) {
                rect.offset(view.getLeft(), view.getTop());
                Rect rect2 = this.f21790a;
                rect2.set(0, 0, coordinatorLayout.getWidth(), coordinatorLayout.getHeight());
                if (!rect2.contains(rect)) {
                    a.m15489a(false, !z);
                    return true;
                }
            }
            return false;
        }

        /* renamed from: a */
        private void m15442a(View view, View view2) {
            CoordinatorLayout.Behavior b = ((CoordinatorLayout.C0324c) view2.getLayoutParams()).m36538b();
            if (b instanceof BaseBehavior) {
                ViewCompat.m35195n(view, (((view2.getBottom() - view.getTop()) + ((BaseBehavior) b).f21721d) + m15406b()) - m15399d(view2));
            }
        }

        @Override // com.google.android.material.appbar.HeaderScrollingViewBehavior
        /* renamed from: b */
        float mo15405b(View view) {
            int i;
            if (view instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view;
                int totalScrollRange = appBarLayout.getTotalScrollRange();
                int downNestedPreScrollRange = appBarLayout.getDownNestedPreScrollRange();
                int a = m15440a(appBarLayout);
                if ((downNestedPreScrollRange == 0 || totalScrollRange + a > downNestedPreScrollRange) && (i = totalScrollRange - downNestedPreScrollRange) != 0) {
                    return (a / i) + 1.0f;
                }
            }
            return 0.0f;
        }

        /* renamed from: a */
        private static int m15440a(AppBarLayout appBarLayout) {
            CoordinatorLayout.Behavior b = ((CoordinatorLayout.C0324c) appBarLayout.getLayoutParams()).m36538b();
            if (b instanceof BaseBehavior) {
                return ((BaseBehavior) b).mo15411c();
            }
            return 0;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public AppBarLayout mo15404b(List<View> list) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                View view = list.get(i);
                if (view instanceof AppBarLayout) {
                    return (AppBarLayout) view;
                }
            }
            return null;
        }

        @Override // com.google.android.material.appbar.HeaderScrollingViewBehavior
        /* renamed from: c */
        int mo15401c(View view) {
            if (view instanceof AppBarLayout) {
                return ((AppBarLayout) view).getTotalScrollRange();
            }
            return super.mo15401c(view);
        }

        /* renamed from: b */
        private void m15438b(View view, View view2) {
            if (view2 instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view2;
                if (appBarLayout.m15481d()) {
                    appBarLayout.m15482c(view.getScrollY() > 0);
                }
            }
        }
    }
}
