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
import androidx.core.p029f.MathUtils;
import androidx.core.p032h.ObjectsCompat;
import androidx.core.view.NestedScrollingChild;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.C4209R;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.p222a.C4213a;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

@CoordinatorLayout.DefaultBehavior(Behavior.class)
/* loaded from: classes.dex */
public class AppBarLayout extends LinearLayout {

    /* renamed from: a */
    static final int f23726a = 0;

    /* renamed from: b */
    static final int f23727b = 1;

    /* renamed from: c */
    static final int f23728c = 2;

    /* renamed from: d */
    static final int f23729d = 4;

    /* renamed from: e */
    static final int f23730e = 8;

    /* renamed from: f */
    private static final int f23731f = -1;

    /* renamed from: g */
    private int f23732g;

    /* renamed from: h */
    private int f23733h;

    /* renamed from: i */
    private int f23734i;

    /* renamed from: j */
    private boolean f23735j;

    /* renamed from: k */
    private int f23736k;

    /* renamed from: l */
    private WindowInsetsCompat f23737l;

    /* renamed from: m */
    private List<AbstractC4219a> f23738m;

    /* renamed from: n */
    private boolean f23739n;

    /* renamed from: o */
    private boolean f23740o;

    /* renamed from: p */
    private boolean f23741p;

    /* renamed from: q */
    private boolean f23742q;

    /* renamed from: r */
    private int[] f23743r;

    /* renamed from: com.google.android.material.appbar.AppBarLayout$a */
    /* loaded from: classes.dex */
    public interface AbstractC4219a<T extends AppBarLayout> {
        /* renamed from: a */
        void mo5800a(T t, int i);
    }

    /* renamed from: com.google.android.material.appbar.AppBarLayout$b */
    /* loaded from: classes.dex */
    public interface AbstractC4220b extends AbstractC4219a<AppBarLayout> {
        @Override // com.google.android.material.appbar.AppBarLayout.AbstractC4219a
        /* renamed from: a */
        void mo5800a(AppBarLayout appBarLayout, int i);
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
        this.f23732g = -1;
        this.f23733h = -1;
        this.f23734i = -1;
        this.f23736k = 0;
        setOrientation(1);
        if (Build.VERSION.SDK_INT >= 21) {
            ViewUtilsLollipop.m17970a(this);
            ViewUtilsLollipop.m17968a(this, attributeSet, 0, C4209R.style.Widget_Design_AppBarLayout);
        }
        TypedArray a = ThemeEnforcement.m17220a(context, attributeSet, C4209R.styleable.AppBarLayout, 0, C4209R.style.Widget_Design_AppBarLayout, new int[0]);
        ViewCompat.m39067a(this, a.getDrawable(C4209R.styleable.AppBarLayout_android_background));
        if (a.hasValue(C4209R.styleable.AppBarLayout_expanded)) {
            m18073a(a.getBoolean(C4209R.styleable.AppBarLayout_expanded, false), false, false);
        }
        if (Build.VERSION.SDK_INT >= 21 && a.hasValue(C4209R.styleable.AppBarLayout_elevation)) {
            ViewUtilsLollipop.m17969a(this, a.getDimensionPixelSize(C4209R.styleable.AppBarLayout_elevation, 0));
        }
        if (Build.VERSION.SDK_INT >= 26) {
            if (a.hasValue(C4209R.styleable.AppBarLayout_android_keyboardNavigationCluster)) {
                setKeyboardNavigationCluster(a.getBoolean(C4209R.styleable.AppBarLayout_android_keyboardNavigationCluster, false));
            }
            if (a.hasValue(C4209R.styleable.AppBarLayout_android_touchscreenBlocksFocus)) {
                setTouchscreenBlocksFocus(a.getBoolean(C4209R.styleable.AppBarLayout_android_touchscreenBlocksFocus, false));
            }
        }
        this.f23742q = a.getBoolean(C4209R.styleable.AppBarLayout_liftOnScroll, false);
        a.recycle();
        ViewCompat.m39054a(this, new OnApplyWindowInsetsListener() { // from class: com.google.android.material.appbar.AppBarLayout.1
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat anVar) {
                return AppBarLayout.this.m18078a(anVar);
            }
        });
    }

    /* renamed from: a */
    public void m18077a(AbstractC4219a aVar) {
        if (this.f23738m == null) {
            this.f23738m = new ArrayList();
        }
        if (aVar != null && !this.f23738m.contains(aVar)) {
            this.f23738m.add(aVar);
        }
    }

    /* renamed from: a */
    public void m18076a(AbstractC4220b bVar) {
        m18077a((AbstractC4219a) bVar);
    }

    /* renamed from: b */
    public void m18071b(AbstractC4219a aVar) {
        List<AbstractC4219a> list = this.f23738m;
        if (list != null && aVar != null) {
            list.remove(aVar);
        }
    }

    /* renamed from: b */
    public void m18070b(AbstractC4220b bVar) {
        m18071b((AbstractC4219a) bVar);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        m18062g();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        m18062g();
        boolean z2 = false;
        this.f23735j = false;
        int childCount = getChildCount();
        int i5 = 0;
        while (true) {
            if (i5 >= childCount) {
                break;
            } else if (((LayoutParams) getChildAt(i5).getLayoutParams()).m18029b() != null) {
                this.f23735j = true;
                break;
            } else {
                i5++;
            }
        }
        if (!this.f23739n) {
            if (this.f23742q || m18063f()) {
                z2 = true;
            }
            m18065d(z2);
        }
    }

    /* renamed from: f */
    private boolean m18063f() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (((LayoutParams) getChildAt(i).getLayoutParams()).m18028c()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: g */
    private void m18062g() {
        this.f23732g = -1;
        this.f23733h = -1;
        this.f23734i = -1;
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
        m18074a(z, ViewCompat.m39035ag(this));
    }

    /* renamed from: a */
    public void m18074a(boolean z, boolean z2) {
        m18073a(z, z2, true);
    }

    /* renamed from: a */
    private void m18073a(boolean z, boolean z2, boolean z3) {
        int i = 0;
        int i2 = (z ? 1 : 2) | (z2 ? 4 : 0);
        if (z3) {
            i = 8;
        }
        this.f23736k = i2 | i;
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
    boolean m18072b() {
        return this.f23735j;
    }

    public final int getTotalScrollRange() {
        int i = this.f23732g;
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
            int i4 = layoutParams.f23770j;
            if ((i4 & 1) == 0) {
                break;
            }
            i3 += measuredHeight + layoutParams.topMargin + layoutParams.bottomMargin;
            if ((i4 & 2) != 0) {
                i3 -= ViewCompat.m39113E(childAt);
                break;
            }
            i2++;
        }
        int max = Math.max(0, i3 - getTopInset());
        this.f23732g = max;
        return max;
    }

    /* renamed from: c */
    boolean m18068c() {
        return getTotalScrollRange() != 0;
    }

    int getUpNestedPreScrollRange() {
        return getTotalScrollRange();
    }

    int getDownNestedPreScrollRange() {
        int i = this.f23733h;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int i3 = layoutParams.f23770j;
            if ((i3 & 5) == 5) {
                int i4 = i2 + layoutParams.topMargin + layoutParams.bottomMargin;
                if ((i3 & 8) != 0) {
                    i2 = i4 + ViewCompat.m39113E(childAt);
                } else if ((i3 & 2) != 0) {
                    i2 = i4 + (measuredHeight - ViewCompat.m39113E(childAt));
                } else {
                    i2 = i4 + (measuredHeight - getTopInset());
                }
            } else if (i2 > 0) {
                break;
            }
        }
        int max = Math.max(0, i2);
        this.f23733h = max;
        return max;
    }

    int getDownNestedScrollRange() {
        int i = this.f23734i;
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
            int i4 = layoutParams.f23770j;
            if ((i4 & 1) == 0) {
                break;
            }
            i3 += measuredHeight;
            if ((i4 & 2) != 0) {
                i3 -= ViewCompat.m39113E(childAt) + getTopInset();
                break;
            }
            i2++;
        }
        int max = Math.max(0, i3);
        this.f23734i = max;
        return max;
    }

    /* renamed from: a */
    void m18081a(int i) {
        List<AbstractC4219a> list = this.f23738m;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                AbstractC4219a aVar = this.f23738m.get(i2);
                if (aVar != null) {
                    aVar.mo5800a(this, i);
                }
            }
        }
    }

    public final int getMinimumHeightForVisibleOverlappingContent() {
        int topInset = getTopInset();
        int E = ViewCompat.m39113E(this);
        if (E != 0) {
            return (E * 2) + topInset;
        }
        int childCount = getChildCount();
        int E2 = childCount >= 1 ? ViewCompat.m39113E(getChildAt(childCount - 1)) : 0;
        return E2 != 0 ? (E2 * 2) + topInset : getHeight() / 3;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int i) {
        if (this.f23743r == null) {
            this.f23743r = new int[4];
        }
        int[] iArr = this.f23743r;
        int[] onCreateDrawableState = super.onCreateDrawableState(i + iArr.length);
        iArr[0] = this.f23740o ? C4209R.attr.state_liftable : -C4209R.attr.state_liftable;
        iArr[1] = (!this.f23740o || !this.f23741p) ? -C4209R.attr.state_lifted : C4209R.attr.state_lifted;
        iArr[2] = this.f23740o ? C4209R.attr.state_collapsible : -C4209R.attr.state_collapsible;
        iArr[3] = (!this.f23740o || !this.f23741p) ? -C4209R.attr.state_collapsed : C4209R.attr.state_collapsed;
        return mergeDrawableStates(onCreateDrawableState, iArr);
    }

    /* renamed from: a */
    public boolean m18075a(boolean z) {
        this.f23739n = true;
        return m18065d(z);
    }

    /* renamed from: d */
    private boolean m18065d(boolean z) {
        if (this.f23740o == z) {
            return false;
        }
        this.f23740o = z;
        refreshDrawableState();
        return true;
    }

    /* renamed from: b */
    public boolean m18069b(boolean z) {
        return m18067c(z);
    }

    /* renamed from: c */
    boolean m18067c(boolean z) {
        if (this.f23741p == z) {
            return false;
        }
        this.f23741p = z;
        refreshDrawableState();
        return true;
    }

    public void setLiftOnScroll(boolean z) {
        this.f23742q = z;
    }

    /* renamed from: d */
    public boolean m18066d() {
        return this.f23742q;
    }

    @Deprecated
    public void setTargetElevation(float f) {
        if (Build.VERSION.SDK_INT >= 21) {
            ViewUtilsLollipop.m17969a(this, f);
        }
    }

    int getPendingAction() {
        return this.f23736k;
    }

    /* renamed from: e */
    void m18064e() {
        this.f23736k = 0;
    }

    @VisibleForTesting
    final int getTopInset() {
        WindowInsetsCompat anVar = this.f23737l;
        if (anVar != null) {
            return anVar.m38536b();
        }
        return 0;
    }

    /* renamed from: a */
    WindowInsetsCompat m18078a(WindowInsetsCompat anVar) {
        WindowInsetsCompat anVar2 = ViewCompat.m39097U(this) ? anVar : null;
        if (!ObjectsCompat.m39346a(this.f23737l, anVar2)) {
            this.f23737l = anVar2;
            m18062g();
        }
        return anVar;
    }

    /* loaded from: classes.dex */
    public static class LayoutParams extends LinearLayout.LayoutParams {

        /* renamed from: a */
        public static final int f23761a = 1;

        /* renamed from: b */
        public static final int f23762b = 2;

        /* renamed from: c */
        public static final int f23763c = 4;

        /* renamed from: d */
        public static final int f23764d = 8;

        /* renamed from: e */
        public static final int f23765e = 16;

        /* renamed from: f */
        public static final int f23766f = 32;

        /* renamed from: g */
        static final int f23767g = 5;

        /* renamed from: h */
        static final int f23768h = 17;

        /* renamed from: i */
        static final int f23769i = 10;

        /* renamed from: j */
        int f23770j;

        /* renamed from: k */
        Interpolator f23771k;

        @Retention(RetentionPolicy.SOURCE)
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* loaded from: classes.dex */
        public @interface ScrollFlags {
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f23770j = 1;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4209R.styleable.AppBarLayout_Layout);
            this.f23770j = obtainStyledAttributes.getInt(C4209R.styleable.AppBarLayout_Layout_layout_scrollFlags, 0);
            if (obtainStyledAttributes.hasValue(C4209R.styleable.AppBarLayout_Layout_layout_scrollInterpolator)) {
                this.f23771k = AnimationUtils.loadInterpolator(context, obtainStyledAttributes.getResourceId(C4209R.styleable.AppBarLayout_Layout_layout_scrollInterpolator, 0));
            }
            obtainStyledAttributes.recycle();
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.f23770j = 1;
        }

        public LayoutParams(int i, int i2, float f) {
            super(i, i2, f);
            this.f23770j = 1;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f23770j = 1;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f23770j = 1;
        }

        @RequiresApi(19)
        public LayoutParams(LinearLayout.LayoutParams layoutParams) {
            super(layoutParams);
            this.f23770j = 1;
        }

        @RequiresApi(19)
        public LayoutParams(LayoutParams layoutParams) {
            super((LinearLayout.LayoutParams) layoutParams);
            this.f23770j = 1;
            this.f23770j = layoutParams.f23770j;
            this.f23771k = layoutParams.f23771k;
        }

        /* renamed from: a */
        public void m18031a(int i) {
            this.f23770j = i;
        }

        /* renamed from: a */
        public int m18032a() {
            return this.f23770j;
        }

        /* renamed from: a */
        public void m18030a(Interpolator interpolator) {
            this.f23771k = interpolator;
        }

        /* renamed from: b */
        public Interpolator m18029b() {
            return this.f23771k;
        }

        /* renamed from: c */
        boolean m18028c() {
            int i = this.f23770j;
            return (i & 1) == 1 && (i & 10) != 0;
        }
    }

    /* loaded from: classes.dex */
    public static class Behavior extends BaseBehavior<AppBarLayout> {

        /* renamed from: com.google.android.material.appbar.AppBarLayout$Behavior$a */
        /* loaded from: classes.dex */
        public static abstract class AbstractC4218a extends BaseBehavior.AbstractC4217a<AppBarLayout> {
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo18036a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, Parcelable parcelable) {
            super.mo18036a(coordinatorLayout, (CoordinatorLayout) appBarLayout, parcelable);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo6111a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i) {
            super.mo6111a(coordinatorLayout, (CoordinatorLayout) appBarLayout, view, i);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo18035a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i, int i2, int i3, int i4, int i5) {
            super.mo18035a(coordinatorLayout, (CoordinatorLayout) appBarLayout, view, i, i2, i3, i4, i5);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo6110a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i, int i2, int[] iArr, int i3) {
            super.mo6110a(coordinatorLayout, (CoordinatorLayout) appBarLayout, view, i, i2, iArr, i3);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo18034a(@Nullable BaseBehavior.AbstractC4217a aVar) {
            super.mo18034a(aVar);
        }

        @Override // com.google.android.material.appbar.ViewOffsetBehavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ boolean mo17983a(int i) {
            return super.mo17983a(i);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ boolean mo6113a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i) {
            return super.mo6113a(coordinatorLayout, (CoordinatorLayout) appBarLayout, i);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ boolean mo18037a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i, int i2, int i3, int i4) {
            return super.mo18037a(coordinatorLayout, (CoordinatorLayout) appBarLayout, i, i2, i3, i4);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ boolean mo6109a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, View view2, int i, int i2) {
            return super.mo6109a(coordinatorLayout, (CoordinatorLayout) appBarLayout, view, view2, i, i2);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        /* renamed from: b */
        public /* bridge */ /* synthetic */ Parcelable mo18033b(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            return super.mo18033b(coordinatorLayout, (CoordinatorLayout) appBarLayout);
        }

        @Override // com.google.android.material.appbar.ViewOffsetBehavior
        /* renamed from: b */
        public /* bridge */ /* synthetic */ boolean mo17982b(int i) {
            return super.mo17982b(i);
        }

        @Override // com.google.android.material.appbar.ViewOffsetBehavior
        /* renamed from: d */
        public /* bridge */ /* synthetic */ int mo17980d() {
            return super.mo17980d();
        }

        @Override // com.google.android.material.appbar.ViewOffsetBehavior
        /* renamed from: e */
        public /* bridge */ /* synthetic */ int mo17979e() {
            return super.mo17979e();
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
        private static final int f23745b = 600;

        /* renamed from: c */
        private static final int f23746c = -1;

        /* renamed from: d */
        private int f23747d;

        /* renamed from: e */
        private int f23748e;

        /* renamed from: f */
        private ValueAnimator f23749f;

        /* renamed from: g */
        private int f23750g = -1;

        /* renamed from: h */
        private boolean f23751h;

        /* renamed from: i */
        private float f23752i;

        /* renamed from: j */
        private WeakReference<View> f23753j;

        /* renamed from: k */
        private AbstractC4217a f23754k;

        /* renamed from: com.google.android.material.appbar.AppBarLayout$BaseBehavior$a */
        /* loaded from: classes.dex */
        public static abstract class AbstractC4217a<T extends AppBarLayout> {
            /* renamed from: a */
            public abstract boolean m18038a(@NonNull T t);
        }

        /* renamed from: a */
        private static boolean m18061a(int i, int i2) {
            return (i & i2) == i2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.material.appbar.HeaderBehavior
        /* renamed from: a */
        /* bridge */ /* synthetic */ int mo18001a(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3) {
            return m18054a(coordinatorLayout, (CoordinatorLayout) ((AppBarLayout) view), i, i2, i3);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo17865a(CoordinatorLayout coordinatorLayout, View view, Parcelable parcelable) {
            mo18036a(coordinatorLayout, (CoordinatorLayout) ((AppBarLayout) view), parcelable);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo6116a(CoordinatorLayout coordinatorLayout, View view, View view2, int i) {
            mo6111a(coordinatorLayout, (CoordinatorLayout) ((AppBarLayout) view), view2, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo18058a(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int i3, int i4, int i5) {
            mo18035a(coordinatorLayout, (CoordinatorLayout) ((AppBarLayout) view), view2, i, i2, i3, i4, i5);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo6115a(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int[] iArr, int i3) {
            mo6110a(coordinatorLayout, (CoordinatorLayout) ((AppBarLayout) view), view2, i, i2, iArr, i3);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.material.appbar.ViewOffsetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ boolean mo6088a(CoordinatorLayout coordinatorLayout, View view, int i) {
            return mo6113a(coordinatorLayout, (CoordinatorLayout) ((AppBarLayout) view), i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ boolean mo17992a(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int i4) {
            return mo18037a(coordinatorLayout, (CoordinatorLayout) ((AppBarLayout) view), i, i2, i3, i4);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ boolean mo6114a(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i, int i2) {
            return mo6109a(coordinatorLayout, (CoordinatorLayout) ((AppBarLayout) view), view2, view3, i, i2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.material.appbar.HeaderBehavior
        /* renamed from: b */
        /* synthetic */ int mo17998b(View view) {
            return m18044c((BaseBehavior<T>) ((AppBarLayout) view));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.material.appbar.HeaderBehavior
        /* renamed from: c */
        /* synthetic */ int mo17995c(View view) {
            return m18047b((BaseBehavior<T>) ((AppBarLayout) view));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: d */
        public /* synthetic */ Parcelable mo17850d(CoordinatorLayout coordinatorLayout, View view) {
            return mo18033b(coordinatorLayout, (CoordinatorLayout) ((AppBarLayout) view));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.material.appbar.HeaderBehavior
        /* renamed from: d */
        /* synthetic */ boolean mo17994d(View view) {
            return m18050a((BaseBehavior<T>) ((AppBarLayout) view));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.material.appbar.HeaderBehavior
        /* renamed from: e */
        /* synthetic */ void mo17993e(CoordinatorLayout coordinatorLayout, View view) {
            m18057a(coordinatorLayout, (CoordinatorLayout) ((AppBarLayout) view));
        }

        public BaseBehavior() {
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        /* renamed from: a */
        public boolean mo6109a(CoordinatorLayout coordinatorLayout, T t, View view, View view2, int i, int i2) {
            ValueAnimator valueAnimator;
            boolean z = (i & 2) != 0 && (t.m18066d() || m18052a(coordinatorLayout, (CoordinatorLayout) t, view));
            if (z && (valueAnimator = this.f23749f) != null) {
                valueAnimator.cancel();
            }
            this.f23753j = null;
            this.f23748e = i2;
            return z;
        }

        /* renamed from: a */
        private boolean m18052a(CoordinatorLayout coordinatorLayout, T t, View view) {
            return t.m18068c() && coordinatorLayout.getHeight() - view.getHeight() <= t.getHeight();
        }

        /* renamed from: a */
        public void mo6110a(CoordinatorLayout coordinatorLayout, T t, View view, int i, int i2, int[] iArr, int i3) {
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
                    iArr[1] = m17997b(coordinatorLayout, (CoordinatorLayout) t, i2, i5, i4);
                    m18060a(i2, (int) t, view, i3);
                }
            }
        }

        /* renamed from: a */
        public void mo18035a(CoordinatorLayout coordinatorLayout, T t, View view, int i, int i2, int i3, int i4, int i5) {
            if (i4 < 0) {
                m17997b(coordinatorLayout, (CoordinatorLayout) t, i4, -t.getDownNestedScrollRange(), 0);
                m18060a(i4, (int) t, view, i5);
            }
            if (t.m18066d()) {
                t.m18067c(view.getScrollY() > 0);
            }
        }

        /* renamed from: a */
        private void m18060a(int i, T t, View view, int i2) {
            if (i2 == 1) {
                int c = mo17996c();
                if ((i < 0 && c == 0) || (i > 0 && c == (-t.getDownNestedScrollRange()))) {
                    ViewCompat.m38963l(view, 1);
                }
            }
        }

        /* renamed from: a */
        public void mo6111a(CoordinatorLayout coordinatorLayout, T t, View view, int i) {
            if (this.f23748e == 0 || i == 1) {
                m18045c(coordinatorLayout, (CoordinatorLayout) t);
            }
            this.f23753j = new WeakReference<>(view);
        }

        /* renamed from: a */
        public void mo18034a(@Nullable AbstractC4217a aVar) {
            this.f23754k = aVar;
        }

        /* renamed from: a */
        private void m18056a(CoordinatorLayout coordinatorLayout, T t, int i, float f) {
            int i2;
            int abs = Math.abs(mo17996c() - i);
            float abs2 = Math.abs(f);
            if (abs2 > 0.0f) {
                i2 = Math.round((abs / abs2) * 1000.0f) * 3;
            } else {
                i2 = (int) (((abs / t.getHeight()) + 1.0f) * 150.0f);
            }
            m18055a(coordinatorLayout, (CoordinatorLayout) t, i, i2);
        }

        /* renamed from: a */
        private void m18055a(final CoordinatorLayout coordinatorLayout, final T t, int i, int i2) {
            int c = mo17996c();
            if (c == i) {
                ValueAnimator valueAnimator = this.f23749f;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.f23749f.cancel();
                    return;
                }
                return;
            }
            ValueAnimator valueAnimator2 = this.f23749f;
            if (valueAnimator2 == null) {
                this.f23749f = new ValueAnimator();
                this.f23749f.setInterpolator(C4213a.f23707e);
                this.f23749f.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.appbar.AppBarLayout.BaseBehavior.1
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        BaseBehavior.this.m18000a_(coordinatorLayout, t, ((Integer) valueAnimator3.getAnimatedValue()).intValue());
                    }
                });
            } else {
                valueAnimator2.cancel();
            }
            this.f23749f.setDuration(Math.min(i2, 600));
            this.f23749f.setIntValues(c, i);
            this.f23749f.start();
        }

        /* renamed from: a */
        private int m18049a(T t, int i) {
            int childCount = t.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = t.getChildAt(i2);
                int top2 = childAt.getTop();
                int bottom = childAt.getBottom();
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (m18061a(layoutParams.m18032a(), 32)) {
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
        private void m18045c(CoordinatorLayout coordinatorLayout, T t) {
            int c = mo17996c();
            int a = m18049a((BaseBehavior<T>) t, c);
            if (a >= 0) {
                View childAt = t.getChildAt(a);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                int a2 = layoutParams.m18032a();
                if ((a2 & 17) == 17) {
                    int i = -childAt.getTop();
                    int i2 = -childAt.getBottom();
                    if (a == t.getChildCount() - 1) {
                        i2 += t.getTopInset();
                    }
                    if (m18061a(a2, 2)) {
                        i2 += ViewCompat.m39113E(childAt);
                    } else if (m18061a(a2, 5)) {
                        int E = ViewCompat.m39113E(childAt) + i2;
                        if (c < E) {
                            i = E;
                        } else {
                            i2 = E;
                        }
                    }
                    if (m18061a(a2, 32)) {
                        i += layoutParams.topMargin;
                        i2 -= layoutParams.bottomMargin;
                    }
                    if (c < (i2 + i) / 2) {
                        i = i2;
                    }
                    m18056a(coordinatorLayout, (CoordinatorLayout) t, MathUtils.m39564a(i, -t.getTotalScrollRange(), 0), 0.0f);
                }
            }
        }

        /* renamed from: a */
        public boolean mo18037a(CoordinatorLayout coordinatorLayout, T t, int i, int i2, int i3, int i4) {
            if (((CoordinatorLayout.C0437c) t.getLayoutParams()).height != -2) {
                return super.mo17992a(coordinatorLayout, (CoordinatorLayout) t, i, i2, i3, i4);
            }
            coordinatorLayout.m40431a(t, i, i2, View.MeasureSpec.makeMeasureSpec(0, 0), i4);
            return true;
        }

        /* renamed from: a */
        public boolean mo6113a(CoordinatorLayout coordinatorLayout, T t, int i) {
            int i2;
            boolean a = super.mo6088a(coordinatorLayout, (CoordinatorLayout) t, i);
            int pendingAction = t.getPendingAction();
            int i3 = this.f23750g;
            if (i3 >= 0 && (pendingAction & 8) == 0) {
                View childAt = t.getChildAt(i3);
                int i4 = -childAt.getBottom();
                if (this.f23751h) {
                    i2 = i4 + ViewCompat.m39113E(childAt) + t.getTopInset();
                } else {
                    i2 = i4 + Math.round(childAt.getHeight() * this.f23752i);
                }
                m18000a_(coordinatorLayout, t, i2);
            } else if (pendingAction != 0) {
                boolean z = (pendingAction & 4) != 0;
                if ((pendingAction & 2) != 0) {
                    int i5 = -t.getUpNestedPreScrollRange();
                    if (z) {
                        m18056a(coordinatorLayout, (CoordinatorLayout) t, i5, 0.0f);
                    } else {
                        m18000a_(coordinatorLayout, t, i5);
                    }
                } else if ((pendingAction & 1) != 0) {
                    if (z) {
                        m18056a(coordinatorLayout, (CoordinatorLayout) t, 0, 0.0f);
                    } else {
                        m18000a_(coordinatorLayout, t, 0);
                    }
                }
            }
            t.m18064e();
            this.f23750g = -1;
            mo17982b(MathUtils.m39564a(mo17979e(), -t.getTotalScrollRange(), 0));
            m18053a(coordinatorLayout, (CoordinatorLayout) t, mo17979e(), 0, true);
            t.m18081a(mo17979e());
            return a;
        }

        /* renamed from: a */
        boolean m18050a(T t) {
            AbstractC4217a aVar = this.f23754k;
            if (aVar != null) {
                return aVar.m18038a(t);
            }
            WeakReference<View> weakReference = this.f23753j;
            if (weakReference == null) {
                return true;
            }
            View view = weakReference.get();
            return view != null && view.isShown() && !view.canScrollVertically(-1);
        }

        /* renamed from: a */
        void m18057a(CoordinatorLayout coordinatorLayout, T t) {
            m18045c(coordinatorLayout, (CoordinatorLayout) t);
        }

        /* renamed from: b */
        int m18047b(T t) {
            return -t.getDownNestedScrollRange();
        }

        /* renamed from: c */
        int m18044c(T t) {
            return t.getTotalScrollRange();
        }

        /* renamed from: a */
        int m18054a(CoordinatorLayout coordinatorLayout, T t, int i, int i2, int i3) {
            int c = mo17996c();
            int i4 = 0;
            if (i2 == 0 || c < i2 || c > i3) {
                this.f23747d = 0;
            } else {
                int a = MathUtils.m39564a(i, i2, i3);
                if (c != a) {
                    int b = t.m18072b() ? m18046b((BaseBehavior<T>) t, a) : a;
                    boolean b2 = mo17982b(b);
                    i4 = c - a;
                    this.f23747d = a - b;
                    if (!b2 && t.m18072b()) {
                        coordinatorLayout.m40416b(t);
                    }
                    t.m18081a(mo17979e());
                    m18053a(coordinatorLayout, (CoordinatorLayout) t, a, a < c ? -1 : 1, false);
                }
            }
            return i4;
        }

        @VisibleForTesting
        /* renamed from: b */
        boolean m18048b() {
            ValueAnimator valueAnimator = this.f23749f;
            return valueAnimator != null && valueAnimator.isRunning();
        }

        /* renamed from: b */
        private int m18046b(T t, int i) {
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
                Interpolator b = layoutParams.m18029b();
                if (abs < childAt.getTop() || abs > childAt.getBottom()) {
                    i3++;
                } else if (b != null) {
                    int a = layoutParams.m18032a();
                    if ((a & 1) != 0) {
                        i2 = 0 + childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
                        if ((a & 2) != 0) {
                            i2 -= ViewCompat.m39113E(childAt);
                        }
                    }
                    if (ViewCompat.m39097U(childAt)) {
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
        private void m18053a(androidx.coordinatorlayout.widget.CoordinatorLayout r6, T r7, int r8, int r9, boolean r10) {
            /*
                r5 = this;
                android.view.View r0 = m18043c(r7, r8)
                if (r0 == 0) goto L_0x0073
                android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
                com.google.android.material.appbar.AppBarLayout$LayoutParams r1 = (com.google.android.material.appbar.AppBarLayout.LayoutParams) r1
                int r1 = r1.m18032a()
                r2 = r1 & 1
                r3 = 1
                r4 = 0
                if (r2 == 0) goto L_0x0046
                int r2 = androidx.core.view.ViewCompat.m39113E(r0)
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
                boolean r9 = r7.m18066d()
                if (r9 == 0) goto L_0x005c
                android.view.View r9 = r5.m18059a(r6)
                if (r9 == 0) goto L_0x005c
                int r8 = r9.getScrollY()
                if (r8 <= 0) goto L_0x005b
                r8 = 1
                goto L_0x005c
            L_0x005b:
                r8 = 0
            L_0x005c:
                boolean r8 = r7.m18067c(r8)
                int r9 = android.os.Build.VERSION.SDK_INT
                r0 = 11
                if (r9 < r0) goto L_0x0073
                if (r10 != 0) goto L_0x0070
                if (r8 == 0) goto L_0x0073
                boolean r6 = r5.m18042d(r6, r7)
                if (r6 == 0) goto L_0x0073
            L_0x0070:
                r7.jumpDrawablesToCurrentState()
            L_0x0073:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.AppBarLayout.BaseBehavior.m18053a(androidx.coordinatorlayout.widget.CoordinatorLayout, com.google.android.material.appbar.AppBarLayout, int, int, boolean):void");
        }

        /* renamed from: d */
        private boolean m18042d(CoordinatorLayout coordinatorLayout, T t) {
            List<View> d = coordinatorLayout.m40405d(t);
            int size = d.size();
            for (int i = 0; i < size; i++) {
                CoordinatorLayout.Behavior b = ((CoordinatorLayout.C0437c) d.get(i).getLayoutParams()).m40373b();
                if (b instanceof ScrollingViewBehavior) {
                    return ((ScrollingViewBehavior) b).m17988c() != 0;
                }
            }
            return false;
        }

        /* renamed from: c */
        private static View m18043c(AppBarLayout appBarLayout, int i) {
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
        private View m18059a(CoordinatorLayout coordinatorLayout) {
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
        int mo17996c() {
            return mo17979e() + this.f23747d;
        }

        /* renamed from: b */
        public Parcelable mo18033b(CoordinatorLayout coordinatorLayout, T t) {
            Parcelable d = super.mo17850d(coordinatorLayout, (CoordinatorLayout) t);
            int e = mo17979e();
            int childCount = t.getChildCount();
            boolean z = false;
            for (int i = 0; i < childCount; i++) {
                View childAt = t.getChildAt(i);
                int bottom = childAt.getBottom() + e;
                if (childAt.getTop() + e <= 0 && bottom >= 0) {
                    SavedState savedState = new SavedState(d);
                    savedState.f23758a = i;
                    if (bottom == ViewCompat.m39113E(childAt) + t.getTopInset()) {
                        z = true;
                    }
                    savedState.f23760c = z;
                    savedState.f23759b = bottom / childAt.getHeight();
                    return savedState;
                }
            }
            return d;
        }

        /* renamed from: a */
        public void mo18036a(CoordinatorLayout coordinatorLayout, T t, Parcelable parcelable) {
            if (parcelable instanceof SavedState) {
                SavedState savedState = (SavedState) parcelable;
                super.mo17865a(coordinatorLayout, (CoordinatorLayout) t, savedState.getSuperState());
                this.f23750g = savedState.f23758a;
                this.f23752i = savedState.f23759b;
                this.f23751h = savedState.f23760c;
                return;
            }
            super.mo17865a(coordinatorLayout, (CoordinatorLayout) t, parcelable);
            this.f23750g = -1;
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
            int f23758a;

            /* renamed from: b */
            float f23759b;

            /* renamed from: c */
            boolean f23760c;

            public SavedState(Parcel parcel, ClassLoader classLoader) {
                super(parcel, classLoader);
                this.f23758a = parcel.readInt();
                this.f23759b = parcel.readFloat();
                this.f23760c = parcel.readByte() != 0;
            }

            public SavedState(Parcelable parcelable) {
                super(parcelable);
            }

            @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i) {
                super.writeToParcel(parcel, i);
                parcel.writeInt(this.f23758a);
                parcel.writeFloat(this.f23759b);
                parcel.writeByte(this.f23760c ? (byte) 1 : (byte) 0);
            }
        }
    }

    /* loaded from: classes.dex */
    public static class ScrollingViewBehavior extends HeaderScrollingViewBehavior {
        @Override // com.google.android.material.appbar.ViewOffsetBehavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ boolean mo17983a(int i) {
            return super.mo17983a(i);
        }

        @Override // com.google.android.material.appbar.ViewOffsetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ boolean mo6088a(CoordinatorLayout coordinatorLayout, View view, int i) {
            return super.mo6088a(coordinatorLayout, (CoordinatorLayout) view, i);
        }

        @Override // com.google.android.material.appbar.HeaderScrollingViewBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ boolean mo17992a(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int i4) {
            return super.mo17992a(coordinatorLayout, view, i, i2, i3, i4);
        }

        @Override // com.google.android.material.appbar.ViewOffsetBehavior
        /* renamed from: b */
        public /* bridge */ /* synthetic */ boolean mo17982b(int i) {
            return super.mo17982b(i);
        }

        @Override // com.google.android.material.appbar.ViewOffsetBehavior
        /* renamed from: d */
        public /* bridge */ /* synthetic */ int mo17980d() {
            return super.mo17980d();
        }

        @Override // com.google.android.material.appbar.ViewOffsetBehavior
        /* renamed from: e */
        public /* bridge */ /* synthetic */ int mo17979e() {
            return super.mo17979e();
        }

        public ScrollingViewBehavior() {
        }

        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4209R.styleable.ScrollingViewBehavior_Layout);
            m17987c(obtainStyledAttributes.getDimensionPixelSize(C4209R.styleable.ScrollingViewBehavior_Layout_behavior_overlapTop, 0));
            obtainStyledAttributes.recycle();
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: a */
        public boolean mo6087a(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return view2 instanceof AppBarLayout;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: b */
        public boolean mo6079b(CoordinatorLayout coordinatorLayout, View view, View view2) {
            m18027a(view, view2);
            m18023b(view, view2);
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* renamed from: a */
        public boolean mo18026a(CoordinatorLayout coordinatorLayout, View view, Rect rect, boolean z) {
            AppBarLayout a = mo17989b(coordinatorLayout.m40410c(view));
            if (a != null) {
                rect.offset(view.getLeft(), view.getTop());
                Rect rect2 = this.f23816a;
                rect2.set(0, 0, coordinatorLayout.getWidth(), coordinatorLayout.getHeight());
                if (!rect2.contains(rect)) {
                    a.m18074a(false, !z);
                    return true;
                }
            }
            return false;
        }

        /* renamed from: a */
        private void m18027a(View view, View view2) {
            CoordinatorLayout.Behavior b = ((CoordinatorLayout.C0437c) view2.getLayoutParams()).m40373b();
            if (b instanceof BaseBehavior) {
                ViewCompat.m38957n(view, (((view2.getBottom() - view.getTop()) + ((BaseBehavior) b).f23747d) + m17991b()) - m17984d(view2));
            }
        }

        @Override // com.google.android.material.appbar.HeaderScrollingViewBehavior
        /* renamed from: b */
        float mo17990b(View view) {
            int i;
            if (view instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view;
                int totalScrollRange = appBarLayout.getTotalScrollRange();
                int downNestedPreScrollRange = appBarLayout.getDownNestedPreScrollRange();
                int a = m18025a(appBarLayout);
                if ((downNestedPreScrollRange == 0 || totalScrollRange + a > downNestedPreScrollRange) && (i = totalScrollRange - downNestedPreScrollRange) != 0) {
                    return (a / i) + 1.0f;
                }
            }
            return 0.0f;
        }

        /* renamed from: a */
        private static int m18025a(AppBarLayout appBarLayout) {
            CoordinatorLayout.Behavior b = ((CoordinatorLayout.C0437c) appBarLayout.getLayoutParams()).m40373b();
            if (b instanceof BaseBehavior) {
                return ((BaseBehavior) b).mo17996c();
            }
            return 0;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public AppBarLayout mo17989b(List<View> list) {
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
        int mo17986c(View view) {
            if (view instanceof AppBarLayout) {
                return ((AppBarLayout) view).getTotalScrollRange();
            }
            return super.mo17986c(view);
        }

        /* renamed from: b */
        private void m18023b(View view, View view2) {
            if (view2 instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view2;
                if (appBarLayout.m18066d()) {
                    appBarLayout.m18067c(view.getScrollY() > 0);
                }
            }
        }
    }
}
