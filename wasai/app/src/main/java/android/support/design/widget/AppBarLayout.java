package android.support.design.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.design.C0101a;
import android.support.design.internal.ThemeEnforcement;
import android.support.design.widget.CoordinatorLayout;
import android.support.p025v4.p028b.C0300a;
import android.support.p025v4.p033f.ObjectsCompat;
import android.support.p025v4.view.AbsSavedState;
import android.support.p025v4.view.NestedScrollingChild;
import android.support.p025v4.view.OnApplyWindowInsetsListener;
import android.support.p025v4.view.ViewCompat;
import android.support.p025v4.view.WindowInsetsCompat;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.LinearLayout;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

@CoordinatorLayout.AbstractC0177c(m25252a = Behavior.class)
/* loaded from: classes.dex */
public class AppBarLayout extends LinearLayout {

    /* renamed from: d */
    private boolean f1044d;

    /* renamed from: f */
    private WindowInsetsCompat f1046f;

    /* renamed from: g */
    private List<AbstractC0145a> f1047g;

    /* renamed from: h */
    private boolean f1048h;

    /* renamed from: i */
    private boolean f1049i;

    /* renamed from: j */
    private boolean f1050j;

    /* renamed from: k */
    private boolean f1051k;

    /* renamed from: l */
    private int[] f1052l;

    /* renamed from: a */
    private int f1041a = -1;

    /* renamed from: b */
    private int f1042b = -1;

    /* renamed from: c */
    private int f1043c = -1;

    /* renamed from: e */
    private int f1045e = 0;

    /* renamed from: android.support.design.widget.AppBarLayout$a */
    /* loaded from: classes.dex */
    public interface AbstractC0145a<T extends AppBarLayout> {
        /* renamed from: a */
        void mo6485a(T t, int i);
    }

    /* renamed from: android.support.design.widget.AppBarLayout$c */
    /* loaded from: classes.dex */
    public interface AbstractC0147c extends AbstractC0145a<AppBarLayout> {
    }

    @Deprecated
    public float getTargetElevation() {
        return 0.0f;
    }

    public AppBarLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOrientation(1);
        if (Build.VERSION.SDK_INT >= 21) {
            ViewUtilsLollipop.m24934a(this);
            ViewUtilsLollipop.m24932a(this, attributeSet, 0, C0101a.C0109h.Widget_Design_AppBarLayout);
        }
        TypedArray a = ThemeEnforcement.m25469a(context, attributeSet, C0101a.C0110i.AppBarLayout, 0, C0101a.C0109h.Widget_Design_AppBarLayout, new int[0]);
        ViewCompat.m23692a(this, a.getDrawable(C0101a.C0110i.AppBarLayout_android_background));
        if (a.hasValue(C0101a.C0110i.AppBarLayout_expanded)) {
            m25426a(a.getBoolean(C0101a.C0110i.AppBarLayout_expanded, false), false, false);
        }
        if (Build.VERSION.SDK_INT >= 21 && a.hasValue(C0101a.C0110i.AppBarLayout_elevation)) {
            ViewUtilsLollipop.m24933a(this, a.getDimensionPixelSize(C0101a.C0110i.AppBarLayout_elevation, 0));
        }
        if (Build.VERSION.SDK_INT >= 26) {
            if (a.hasValue(C0101a.C0110i.AppBarLayout_android_keyboardNavigationCluster)) {
                setKeyboardNavigationCluster(a.getBoolean(C0101a.C0110i.AppBarLayout_android_keyboardNavigationCluster, false));
            }
            if (a.hasValue(C0101a.C0110i.AppBarLayout_android_touchscreenBlocksFocus)) {
                setTouchscreenBlocksFocus(a.getBoolean(C0101a.C0110i.AppBarLayout_android_touchscreenBlocksFocus, false));
            }
        }
        this.f1051k = a.getBoolean(C0101a.C0110i.AppBarLayout_liftOnScroll, false);
        a.recycle();
        ViewCompat.m23689a(this, new OnApplyWindowInsetsListener() { // from class: android.support.design.widget.AppBarLayout.1
            @Override // android.support.p025v4.view.OnApplyWindowInsetsListener
            /* renamed from: a */
            public WindowInsetsCompat mo3359a(View view, WindowInsetsCompat adVar) {
                return AppBarLayout.this.m25431a(adVar);
            }
        });
    }

    /* renamed from: a */
    public void m25433a(AbstractC0145a aVar) {
        if (this.f1047g == null) {
            this.f1047g = new ArrayList();
        }
        if (aVar != null && !this.f1047g.contains(aVar)) {
            this.f1047g.add(aVar);
        }
    }

    /* renamed from: a */
    public void m25432a(AbstractC0147c cVar) {
        m25433a((AbstractC0145a) cVar);
    }

    /* renamed from: b */
    public void m25424b(AbstractC0145a aVar) {
        List<AbstractC0145a> list = this.f1047g;
        if (list != null && aVar != null) {
            list.remove(aVar);
        }
    }

    /* renamed from: b */
    public void m25423b(AbstractC0147c cVar) {
        m25424b((AbstractC0145a) cVar);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        m25417g();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        m25417g();
        boolean z2 = false;
        this.f1044d = false;
        int childCount = getChildCount();
        int i5 = 0;
        while (true) {
            if (i5 >= childCount) {
                break;
            } else if (((C0146b) getChildAt(i5).getLayoutParams()).m25381b() != null) {
                this.f1044d = true;
                break;
            } else {
                i5++;
            }
        }
        if (!this.f1048h) {
            if (this.f1051k || m25418f()) {
                z2 = true;
            }
            m25422b(z2);
        }
    }

    /* renamed from: f */
    private boolean m25418f() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (((C0146b) getChildAt(i).getLayoutParams()).m25380c()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: g */
    private void m25417g() {
        this.f1041a = -1;
        this.f1042b = -1;
        this.f1043c = -1;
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
        m25427a(z, ViewCompat.m23651w(this));
    }

    /* renamed from: a */
    public void m25427a(boolean z, boolean z2) {
        m25426a(z, z2, true);
    }

    /* renamed from: a */
    private void m25426a(boolean z, boolean z2, boolean z3) {
        int i = 0;
        int i2 = (z ? 1 : 2) | (z2 ? 4 : 0);
        if (z3) {
            i = 8;
        }
        this.f1045e = i2 | i;
        requestLayout();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0146b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public C0146b generateDefaultLayoutParams() {
        return new C0146b(-1, -2);
    }

    /* renamed from: a */
    public C0146b generateLayoutParams(AttributeSet attributeSet) {
        return new C0146b(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public C0146b generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (Build.VERSION.SDK_INT >= 19 && (layoutParams instanceof LinearLayout.LayoutParams)) {
            return new C0146b((LinearLayout.LayoutParams) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new C0146b((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new C0146b(layoutParams);
    }

    /* renamed from: b */
    boolean m25425b() {
        return this.f1044d;
    }

    public final int getTotalScrollRange() {
        int i = this.f1041a;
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
            C0146b bVar = (C0146b) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int i4 = bVar.f1068a;
            if ((i4 & 1) == 0) {
                break;
            }
            i3 += measuredHeight + bVar.topMargin + bVar.bottomMargin;
            if ((i4 & 2) != 0) {
                i3 -= ViewCompat.m23664j(childAt);
                break;
            }
            i2++;
        }
        int max = Math.max(0, i3 - getTopInset());
        this.f1041a = max;
        return max;
    }

    /* renamed from: c */
    boolean m25421c() {
        return getTotalScrollRange() != 0;
    }

    int getUpNestedPreScrollRange() {
        return getTotalScrollRange();
    }

    int getDownNestedPreScrollRange() {
        int i = this.f1042b;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            C0146b bVar = (C0146b) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int i3 = bVar.f1068a;
            if ((i3 & 5) == 5) {
                int i4 = i2 + bVar.topMargin + bVar.bottomMargin;
                if ((i3 & 8) != 0) {
                    i2 = i4 + ViewCompat.m23664j(childAt);
                } else if ((i3 & 2) != 0) {
                    i2 = i4 + (measuredHeight - ViewCompat.m23664j(childAt));
                } else {
                    i2 = i4 + (measuredHeight - getTopInset());
                }
            } else if (i2 > 0) {
                break;
            }
        }
        int max = Math.max(0, i2);
        this.f1042b = max;
        return max;
    }

    int getDownNestedScrollRange() {
        int i = this.f1043c;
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
            C0146b bVar = (C0146b) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight() + bVar.topMargin + bVar.bottomMargin;
            int i4 = bVar.f1068a;
            if ((i4 & 1) == 0) {
                break;
            }
            i3 += measuredHeight;
            if ((i4 & 2) != 0) {
                i3 -= ViewCompat.m23664j(childAt) + getTopInset();
                break;
            }
            i2++;
        }
        int max = Math.max(0, i3);
        this.f1043c = max;
        return max;
    }

    /* renamed from: a */
    void m25434a(int i) {
        List<AbstractC0145a> list = this.f1047g;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                AbstractC0145a aVar = this.f1047g.get(i2);
                if (aVar != null) {
                    aVar.mo6485a(this, i);
                }
            }
        }
    }

    public final int getMinimumHeightForVisibleOverlappingContent() {
        int topInset = getTopInset();
        int j = ViewCompat.m23664j(this);
        if (j != 0) {
            return (j * 2) + topInset;
        }
        int childCount = getChildCount();
        int j2 = childCount >= 1 ? ViewCompat.m23664j(getChildAt(childCount - 1)) : 0;
        return j2 != 0 ? (j2 * 2) + topInset : getHeight() / 3;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int i) {
        if (this.f1052l == null) {
            this.f1052l = new int[4];
        }
        int[] iArr = this.f1052l;
        int[] onCreateDrawableState = super.onCreateDrawableState(i + iArr.length);
        iArr[0] = this.f1049i ? C0101a.C0103b.state_liftable : -C0101a.C0103b.state_liftable;
        iArr[1] = (!this.f1049i || !this.f1050j) ? -C0101a.C0103b.state_lifted : C0101a.C0103b.state_lifted;
        iArr[2] = this.f1049i ? C0101a.C0103b.state_collapsible : -C0101a.C0103b.state_collapsible;
        iArr[3] = (!this.f1049i || !this.f1050j) ? -C0101a.C0103b.state_collapsed : C0101a.C0103b.state_collapsed;
        return mergeDrawableStates(onCreateDrawableState, iArr);
    }

    /* renamed from: b */
    private boolean m25422b(boolean z) {
        if (this.f1049i == z) {
            return false;
        }
        this.f1049i = z;
        refreshDrawableState();
        return true;
    }

    /* renamed from: a */
    boolean m25428a(boolean z) {
        if (this.f1050j == z) {
            return false;
        }
        this.f1050j = z;
        refreshDrawableState();
        return true;
    }

    public void setLiftOnScroll(boolean z) {
        this.f1051k = z;
    }

    /* renamed from: d */
    public boolean m25420d() {
        return this.f1051k;
    }

    @Deprecated
    public void setTargetElevation(float f) {
        if (Build.VERSION.SDK_INT >= 21) {
            ViewUtilsLollipop.m24933a(this, f);
        }
    }

    int getPendingAction() {
        return this.f1045e;
    }

    /* renamed from: e */
    void m25419e() {
        this.f1045e = 0;
    }

    final int getTopInset() {
        WindowInsetsCompat adVar = this.f1046f;
        if (adVar != null) {
            return adVar.m23768b();
        }
        return 0;
    }

    /* renamed from: a */
    WindowInsetsCompat m25431a(WindowInsetsCompat adVar) {
        WindowInsetsCompat adVar2 = ViewCompat.m23658p(this) ? adVar : null;
        if (!ObjectsCompat.m24269a(this.f1046f, adVar2)) {
            this.f1046f = adVar2;
            m25417g();
        }
        return adVar;
    }

    /* renamed from: android.support.design.widget.AppBarLayout$b */
    /* loaded from: classes.dex */
    public static class C0146b extends LinearLayout.LayoutParams {

        /* renamed from: a */
        int f1068a;

        /* renamed from: b */
        Interpolator f1069b;

        public C0146b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f1068a = 1;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0101a.C0110i.AppBarLayout_Layout);
            this.f1068a = obtainStyledAttributes.getInt(C0101a.C0110i.AppBarLayout_Layout_layout_scrollFlags, 0);
            if (obtainStyledAttributes.hasValue(C0101a.C0110i.AppBarLayout_Layout_layout_scrollInterpolator)) {
                this.f1069b = AnimationUtils.loadInterpolator(context, obtainStyledAttributes.getResourceId(C0101a.C0110i.AppBarLayout_Layout_layout_scrollInterpolator, 0));
            }
            obtainStyledAttributes.recycle();
        }

        public C0146b(int i, int i2) {
            super(i, i2);
            this.f1068a = 1;
        }

        public C0146b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1068a = 1;
        }

        public C0146b(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f1068a = 1;
        }

        public C0146b(LinearLayout.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1068a = 1;
        }

        /* renamed from: a */
        public int m25382a() {
            return this.f1068a;
        }

        /* renamed from: b */
        public Interpolator m25381b() {
            return this.f1069b;
        }

        /* renamed from: c */
        boolean m25380c() {
            int i = this.f1068a;
            return (i & 1) == 1 && (i & 10) != 0;
        }
    }

    /* loaded from: classes.dex */
    public static class Behavior extends BaseBehavior<AppBarLayout> {
        @Override // android.support.design.widget.AppBarLayout.BaseBehavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo25392a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, Parcelable parcelable) {
            super.mo25392a(coordinatorLayout, (CoordinatorLayout) appBarLayout, parcelable);
        }

        @Override // android.support.design.widget.AppBarLayout.BaseBehavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo25391a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i) {
            super.mo25391a(coordinatorLayout, (CoordinatorLayout) appBarLayout, view, i);
        }

        @Override // android.support.design.widget.AppBarLayout.BaseBehavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo25390a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i, int i2, int i3, int i4, int i5) {
            super.mo25390a(coordinatorLayout, (CoordinatorLayout) appBarLayout, view, i, i2, i3, i4, i5);
        }

        @Override // android.support.design.widget.AppBarLayout.BaseBehavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo25389a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i, int i2, int[] iArr, int i3) {
            super.mo25389a(coordinatorLayout, (CoordinatorLayout) appBarLayout, view, i, i2, iArr, i3);
        }

        @Override // android.support.design.widget.ViewOffsetBehavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ boolean mo24944a(int i) {
            return super.mo24944a(i);
        }

        @Override // android.support.design.widget.AppBarLayout.BaseBehavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ boolean mo25394a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i) {
            return super.mo25394a(coordinatorLayout, (CoordinatorLayout) appBarLayout, i);
        }

        @Override // android.support.design.widget.AppBarLayout.BaseBehavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ boolean mo25393a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i, int i2, int i3, int i4) {
            return super.mo25393a(coordinatorLayout, (CoordinatorLayout) appBarLayout, i, i2, i3, i4);
        }

        @Override // android.support.design.widget.AppBarLayout.BaseBehavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ boolean mo25388a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, View view2, int i, int i2) {
            return super.mo25388a(coordinatorLayout, (CoordinatorLayout) appBarLayout, view, view2, i, i2);
        }

        @Override // android.support.design.widget.ViewOffsetBehavior
        /* renamed from: b */
        public /* bridge */ /* synthetic */ int mo24942b() {
            return super.mo24942b();
        }

        @Override // android.support.design.widget.AppBarLayout.BaseBehavior
        /* renamed from: b */
        public /* bridge */ /* synthetic */ Parcelable mo25387b(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            return super.mo25387b(coordinatorLayout, (CoordinatorLayout) appBarLayout);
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
        private int f1054b;

        /* renamed from: c */
        private int f1055c;

        /* renamed from: d */
        private ValueAnimator f1056d;

        /* renamed from: e */
        private int f1057e = -1;

        /* renamed from: f */
        private boolean f1058f;

        /* renamed from: g */
        private float f1059g;

        /* renamed from: h */
        private WeakReference<View> f1060h;

        /* renamed from: i */
        private AbstractC0142a f1061i;

        /* renamed from: android.support.design.widget.AppBarLayout$BaseBehavior$a */
        /* loaded from: classes.dex */
        public static abstract class AbstractC0142a<T extends AppBarLayout> {
            /* renamed from: a */
            public abstract boolean m25398a(T t);
        }

        /* renamed from: a */
        private static boolean m25416a(int i, int i2) {
            return (i & i2) == i2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.support.design.widget.HeaderBehavior
        /* renamed from: a */
        /* bridge */ /* synthetic */ int mo25002a(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3) {
            return m25407a(coordinatorLayout, (CoordinatorLayout) ((AppBarLayout) view), i, i2, i3);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.support.design.widget.HeaderBehavior
        /* renamed from: a */
        /* synthetic */ int mo25000a(View view) {
            return m25402c((BaseBehavior<T>) ((AppBarLayout) view));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.support.design.widget.HeaderBehavior
        /* renamed from: a */
        /* bridge */ /* synthetic */ void mo25004a(CoordinatorLayout coordinatorLayout, View view) {
            m25410a(coordinatorLayout, (CoordinatorLayout) ((AppBarLayout) view));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.support.design.widget.CoordinatorLayout.AbstractC0176b
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo25272a(CoordinatorLayout coordinatorLayout, View view, Parcelable parcelable) {
            mo25392a(coordinatorLayout, (CoordinatorLayout) ((AppBarLayout) view), parcelable);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.support.design.widget.CoordinatorLayout.AbstractC0176b
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo25268a(CoordinatorLayout coordinatorLayout, View view, View view2, int i) {
            mo25391a(coordinatorLayout, (CoordinatorLayout) ((AppBarLayout) view), view2, i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.support.design.widget.CoordinatorLayout.AbstractC0176b
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo25266a(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int i3, int i4, int i5) {
            mo25390a(coordinatorLayout, (CoordinatorLayout) ((AppBarLayout) view), view2, i, i2, i3, i4, i5);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.support.design.widget.CoordinatorLayout.AbstractC0176b
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo25264a(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int[] iArr, int i3) {
            mo25389a(coordinatorLayout, (CoordinatorLayout) ((AppBarLayout) view), view2, i, i2, iArr, i3);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.support.design.widget.ViewOffsetBehavior, android.support.design.widget.CoordinatorLayout.AbstractC0176b
        /* renamed from: a */
        public /* bridge */ /* synthetic */ boolean mo24943a(CoordinatorLayout coordinatorLayout, View view, int i) {
            return mo25394a(coordinatorLayout, (CoordinatorLayout) ((AppBarLayout) view), i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.support.design.widget.CoordinatorLayout.AbstractC0176b
        /* renamed from: a */
        public /* bridge */ /* synthetic */ boolean mo24992a(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int i4) {
            return mo25393a(coordinatorLayout, (CoordinatorLayout) ((AppBarLayout) view), i, i2, i3, i4);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.support.design.widget.CoordinatorLayout.AbstractC0176b
        /* renamed from: a */
        public /* bridge */ /* synthetic */ boolean mo25262a(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i, int i2) {
            return mo25388a(coordinatorLayout, (CoordinatorLayout) ((AppBarLayout) view), view2, view3, i, i2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.support.design.widget.HeaderBehavior
        /* renamed from: b */
        /* bridge */ /* synthetic */ int mo24996b(View view) {
            return m25404b((BaseBehavior<T>) ((AppBarLayout) view));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.support.design.widget.CoordinatorLayout.AbstractC0176b
        /* renamed from: b */
        public /* bridge */ /* synthetic */ Parcelable mo25261b(CoordinatorLayout coordinatorLayout, View view) {
            return mo25387b(coordinatorLayout, (CoordinatorLayout) ((AppBarLayout) view));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.support.design.widget.HeaderBehavior
        /* renamed from: c */
        /* synthetic */ boolean mo24995c(View view) {
            return m25413a((BaseBehavior<T>) ((AppBarLayout) view));
        }

        public BaseBehavior() {
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        /* renamed from: a */
        public boolean mo25388a(CoordinatorLayout coordinatorLayout, T t, View view, View view2, int i, int i2) {
            ValueAnimator valueAnimator;
            boolean z = (i & 2) != 0 && (t.m25420d() || m25405a(coordinatorLayout, (CoordinatorLayout) t, view));
            if (z && (valueAnimator = this.f1056d) != null) {
                valueAnimator.cancel();
            }
            this.f1060h = null;
            this.f1055c = i2;
            return z;
        }

        /* renamed from: a */
        private boolean m25405a(CoordinatorLayout coordinatorLayout, T t, View view) {
            return t.m25421c() && coordinatorLayout.getHeight() - view.getHeight() <= t.getHeight();
        }

        /* renamed from: a */
        public void mo25389a(CoordinatorLayout coordinatorLayout, T t, View view, int i, int i2, int[] iArr, int i3) {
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
                    iArr[1] = m24998b(coordinatorLayout, (CoordinatorLayout) t, i2, i5, i4);
                    m25415a(i2, (int) t, view, i3);
                }
            }
        }

        /* renamed from: a */
        public void mo25390a(CoordinatorLayout coordinatorLayout, T t, View view, int i, int i2, int i3, int i4, int i5) {
            if (i4 < 0) {
                m24998b(coordinatorLayout, (CoordinatorLayout) t, i4, -t.getDownNestedScrollRange(), 0);
                m25415a(i4, (int) t, view, i5);
            }
            if (t.m25420d()) {
                t.m25428a(view.getScrollY() > 0);
            }
        }

        /* renamed from: a */
        private void m25415a(int i, T t, View view, int i2) {
            if (i2 == 1) {
                int a = mo25005a();
                if ((i < 0 && a == 0) || (i > 0 && a == (-t.getDownNestedScrollRange()))) {
                    ViewCompat.m23674d(view, 1);
                }
            }
        }

        /* renamed from: a */
        public void mo25391a(CoordinatorLayout coordinatorLayout, T t, View view, int i) {
            if (this.f1055c == 0 || i == 1) {
                m25400c(coordinatorLayout, (CoordinatorLayout) t);
            }
            this.f1060h = new WeakReference<>(view);
        }

        /* renamed from: a */
        private void m25409a(CoordinatorLayout coordinatorLayout, T t, int i, float f) {
            int i2;
            int abs = Math.abs(mo25005a() - i);
            float abs2 = Math.abs(f);
            if (abs2 > 0.0f) {
                i2 = Math.round((abs / abs2) * 1000.0f) * 3;
            } else {
                i2 = (int) (((abs / t.getHeight()) + 1.0f) * 150.0f);
            }
            m25408a(coordinatorLayout, (CoordinatorLayout) t, i, i2);
        }

        /* renamed from: a */
        private void m25408a(final CoordinatorLayout coordinatorLayout, final T t, int i, int i2) {
            int a = mo25005a();
            if (a == i) {
                ValueAnimator valueAnimator = this.f1056d;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.f1056d.cancel();
                    return;
                }
                return;
            }
            ValueAnimator valueAnimator2 = this.f1056d;
            if (valueAnimator2 == null) {
                this.f1056d = new ValueAnimator();
                this.f1056d.setInterpolator(android.support.design.p015a.AnimationUtils.f826e);
                this.f1056d.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: android.support.design.widget.AppBarLayout.BaseBehavior.1
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        BaseBehavior.this.m24999a_(coordinatorLayout, t, ((Integer) valueAnimator3.getAnimatedValue()).intValue());
                    }
                });
            } else {
                valueAnimator2.cancel();
            }
            this.f1056d.setDuration(Math.min(i2, 600));
            this.f1056d.setIntValues(a, i);
            this.f1056d.start();
        }

        /* renamed from: a */
        private int m25412a(T t, int i) {
            int childCount = t.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = t.getChildAt(i2);
                int top = childAt.getTop();
                int bottom = childAt.getBottom();
                C0146b bVar = (C0146b) childAt.getLayoutParams();
                if (m25416a(bVar.m25382a(), 32)) {
                    top -= bVar.topMargin;
                    bottom += bVar.bottomMargin;
                }
                int i3 = -i;
                if (top <= i3 && bottom >= i3) {
                    return i2;
                }
            }
            return -1;
        }

        /* renamed from: c */
        private void m25400c(CoordinatorLayout coordinatorLayout, T t) {
            int a = mo25005a();
            int a2 = m25412a((BaseBehavior<T>) t, a);
            if (a2 >= 0) {
                View childAt = t.getChildAt(a2);
                C0146b bVar = (C0146b) childAt.getLayoutParams();
                int a3 = bVar.m25382a();
                if ((a3 & 17) == 17) {
                    int i = -childAt.getTop();
                    int i2 = -childAt.getBottom();
                    if (a2 == t.getChildCount() - 1) {
                        i2 += t.getTopInset();
                    }
                    if (m25416a(a3, 2)) {
                        i2 += ViewCompat.m23664j(childAt);
                    } else if (m25416a(a3, 5)) {
                        int j = ViewCompat.m23664j(childAt) + i2;
                        if (a < j) {
                            i = j;
                        } else {
                            i2 = j;
                        }
                    }
                    if (m25416a(a3, 32)) {
                        i += bVar.topMargin;
                        i2 -= bVar.bottomMargin;
                    }
                    if (a < (i2 + i) / 2) {
                        i = i2;
                    }
                    m25409a(coordinatorLayout, (CoordinatorLayout) t, C0300a.m24485a(i, -t.getTotalScrollRange(), 0), 0.0f);
                }
            }
        }

        /* renamed from: a */
        public boolean mo25393a(CoordinatorLayout coordinatorLayout, T t, int i, int i2, int i3, int i4) {
            if (((CoordinatorLayout.C0179e) t.getLayoutParams()).height != -2) {
                return super.mo24992a(coordinatorLayout, (CoordinatorLayout) t, i, i2, i3, i4);
            }
            coordinatorLayout.m25305a(t, i, i2, View.MeasureSpec.makeMeasureSpec(0, 0), i4);
            return true;
        }

        /* renamed from: a */
        public boolean mo25394a(CoordinatorLayout coordinatorLayout, T t, int i) {
            int i2;
            boolean a = super.mo24943a(coordinatorLayout, (CoordinatorLayout) t, i);
            int pendingAction = t.getPendingAction();
            int i3 = this.f1057e;
            if (i3 >= 0 && (pendingAction & 8) == 0) {
                View childAt = t.getChildAt(i3);
                int i4 = -childAt.getBottom();
                if (this.f1058f) {
                    i2 = i4 + ViewCompat.m23664j(childAt) + t.getTopInset();
                } else {
                    i2 = i4 + Math.round(childAt.getHeight() * this.f1059g);
                }
                m24999a_(coordinatorLayout, t, i2);
            } else if (pendingAction != 0) {
                boolean z = (pendingAction & 4) != 0;
                if ((pendingAction & 2) != 0) {
                    int i5 = -t.getUpNestedPreScrollRange();
                    if (z) {
                        m25409a(coordinatorLayout, (CoordinatorLayout) t, i5, 0.0f);
                    } else {
                        m24999a_(coordinatorLayout, t, i5);
                    }
                } else if ((pendingAction & 1) != 0) {
                    if (z) {
                        m25409a(coordinatorLayout, (CoordinatorLayout) t, 0, 0.0f);
                    } else {
                        m24999a_(coordinatorLayout, t, 0);
                    }
                }
            }
            t.m25419e();
            this.f1057e = -1;
            mo24944a(C0300a.m24485a(mo24942b(), -t.getTotalScrollRange(), 0));
            m25406a(coordinatorLayout, (CoordinatorLayout) t, mo24942b(), 0, true);
            t.m25434a(mo24942b());
            return a;
        }

        /* renamed from: a */
        boolean m25413a(T t) {
            AbstractC0142a aVar = this.f1061i;
            if (aVar != null) {
                return aVar.m25398a(t);
            }
            WeakReference<View> weakReference = this.f1060h;
            if (weakReference == null) {
                return true;
            }
            View view = weakReference.get();
            return view != null && view.isShown() && !view.canScrollVertically(-1);
        }

        /* renamed from: a */
        void m25410a(CoordinatorLayout coordinatorLayout, T t) {
            m25400c(coordinatorLayout, (CoordinatorLayout) t);
        }

        /* renamed from: b */
        int m25404b(T t) {
            return -t.getDownNestedScrollRange();
        }

        /* renamed from: c */
        int m25402c(T t) {
            return t.getTotalScrollRange();
        }

        /* renamed from: a */
        int m25407a(CoordinatorLayout coordinatorLayout, T t, int i, int i2, int i3) {
            int a = mo25005a();
            int i4 = 0;
            if (i2 == 0 || a < i2 || a > i3) {
                this.f1054b = 0;
            } else {
                int a2 = C0300a.m24485a(i, i2, i3);
                if (a != a2) {
                    int b = t.m25425b() ? m25403b((BaseBehavior<T>) t, a2) : a2;
                    boolean a3 = mo24944a(b);
                    i4 = a - a2;
                    this.f1054b = a2 - b;
                    if (!a3 && t.m25425b()) {
                        coordinatorLayout.m25292b(t);
                    }
                    t.m25434a(mo24942b());
                    m25406a(coordinatorLayout, (CoordinatorLayout) t, a2, a2 < a ? -1 : 1, false);
                }
            }
            return i4;
        }

        /* renamed from: b */
        private int m25403b(T t, int i) {
            int abs = Math.abs(i);
            int childCount = t.getChildCount();
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i3 >= childCount) {
                    break;
                }
                View childAt = t.getChildAt(i3);
                C0146b bVar = (C0146b) childAt.getLayoutParams();
                Interpolator b = bVar.m25381b();
                if (abs < childAt.getTop() || abs > childAt.getBottom()) {
                    i3++;
                } else if (b != null) {
                    int a = bVar.m25382a();
                    if ((a & 1) != 0) {
                        i2 = 0 + childAt.getHeight() + bVar.topMargin + bVar.bottomMargin;
                        if ((a & 2) != 0) {
                            i2 -= ViewCompat.m23664j(childAt);
                        }
                    }
                    if (ViewCompat.m23658p(childAt)) {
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
        private void m25406a(android.support.design.widget.CoordinatorLayout r6, T r7, int r8, int r9, boolean r10) {
            /*
                r5 = this;
                android.view.View r0 = m25401c(r7, r8)
                if (r0 == 0) goto L_0x0073
                android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
                android.support.design.widget.AppBarLayout$b r1 = (android.support.design.widget.AppBarLayout.C0146b) r1
                int r1 = r1.m25382a()
                r2 = r1 & 1
                r3 = 1
                r4 = 0
                if (r2 == 0) goto L_0x0046
                int r2 = android.support.p025v4.view.ViewCompat.m23664j(r0)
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
                boolean r9 = r7.m25420d()
                if (r9 == 0) goto L_0x005c
                android.view.View r9 = r5.m25411a(r6)
                if (r9 == 0) goto L_0x005c
                int r8 = r9.getScrollY()
                if (r8 <= 0) goto L_0x005b
                r8 = 1
                goto L_0x005c
            L_0x005b:
                r8 = 0
            L_0x005c:
                boolean r8 = r7.m25428a(r8)
                int r9 = android.os.Build.VERSION.SDK_INT
                r0 = 11
                if (r9 < r0) goto L_0x0073
                if (r10 != 0) goto L_0x0070
                if (r8 == 0) goto L_0x0073
                boolean r6 = r5.m25399d(r6, r7)
                if (r6 == 0) goto L_0x0073
            L_0x0070:
                r7.jumpDrawablesToCurrentState()
            L_0x0073:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: android.support.design.widget.AppBarLayout.BaseBehavior.m25406a(android.support.design.widget.CoordinatorLayout, android.support.design.widget.AppBarLayout, int, int, boolean):void");
        }

        /* renamed from: d */
        private boolean m25399d(CoordinatorLayout coordinatorLayout, T t) {
            List<View> d = coordinatorLayout.m25282d(t);
            int size = d.size();
            for (int i = 0; i < size; i++) {
                CoordinatorLayout.AbstractC0176b b = ((CoordinatorLayout.C0179e) d.get(i).getLayoutParams()).m25241b();
                if (b instanceof ScrollingViewBehavior) {
                    return ((ScrollingViewBehavior) b).m24985d() != 0;
                }
            }
            return false;
        }

        /* renamed from: c */
        private static View m25401c(AppBarLayout appBarLayout, int i) {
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

        /* renamed from: a */
        private View m25411a(CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = coordinatorLayout.getChildAt(i);
                if (childAt instanceof NestedScrollingChild) {
                    return childAt;
                }
            }
            return null;
        }

        @Override // android.support.design.widget.HeaderBehavior
        /* renamed from: a */
        int mo25005a() {
            return mo24942b() + this.f1054b;
        }

        /* renamed from: b */
        public Parcelable mo25387b(CoordinatorLayout coordinatorLayout, T t) {
            Parcelable b = super.mo25261b(coordinatorLayout, (CoordinatorLayout) t);
            int b2 = mo24942b();
            int childCount = t.getChildCount();
            boolean z = false;
            for (int i = 0; i < childCount; i++) {
                View childAt = t.getChildAt(i);
                int bottom = childAt.getBottom() + b2;
                if (childAt.getTop() + b2 <= 0 && bottom >= 0) {
                    C0143b bVar = new C0143b(b);
                    bVar.f1065a = i;
                    if (bottom == ViewCompat.m23664j(childAt) + t.getTopInset()) {
                        z = true;
                    }
                    bVar.f1067c = z;
                    bVar.f1066b = bottom / childAt.getHeight();
                    return bVar;
                }
            }
            return b;
        }

        /* renamed from: a */
        public void mo25392a(CoordinatorLayout coordinatorLayout, T t, Parcelable parcelable) {
            if (parcelable instanceof C0143b) {
                C0143b bVar = (C0143b) parcelable;
                super.mo25272a(coordinatorLayout, (CoordinatorLayout) t, bVar.m23825a());
                this.f1057e = bVar.f1065a;
                this.f1059g = bVar.f1066b;
                this.f1058f = bVar.f1067c;
                return;
            }
            super.mo25272a(coordinatorLayout, (CoordinatorLayout) t, parcelable);
            this.f1057e = -1;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: android.support.design.widget.AppBarLayout$BaseBehavior$b */
        /* loaded from: classes.dex */
        public static class C0143b extends AbsSavedState {
            public static final Parcelable.Creator<C0143b> CREATOR = new Parcelable.ClassLoaderCreator<C0143b>() { // from class: android.support.design.widget.AppBarLayout.BaseBehavior.b.1
                /* renamed from: a */
                public C0143b createFromParcel(Parcel parcel, ClassLoader classLoader) {
                    return new C0143b(parcel, classLoader);
                }

                /* renamed from: a */
                public C0143b createFromParcel(Parcel parcel) {
                    return new C0143b(parcel, null);
                }

                /* renamed from: a */
                public C0143b[] newArray(int i) {
                    return new C0143b[i];
                }
            };

            /* renamed from: a */
            int f1065a;

            /* renamed from: b */
            float f1066b;

            /* renamed from: c */
            boolean f1067c;

            public C0143b(Parcel parcel, ClassLoader classLoader) {
                super(parcel, classLoader);
                this.f1065a = parcel.readInt();
                this.f1066b = parcel.readFloat();
                this.f1067c = parcel.readByte() != 0;
            }

            public C0143b(Parcelable parcelable) {
                super(parcelable);
            }

            @Override // android.support.p025v4.view.AbsSavedState, android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i) {
                super.writeToParcel(parcel, i);
                parcel.writeInt(this.f1065a);
                parcel.writeFloat(this.f1066b);
                parcel.writeByte(this.f1067c ? (byte) 1 : (byte) 0);
            }
        }
    }

    /* loaded from: classes.dex */
    public static class ScrollingViewBehavior extends HeaderScrollingViewBehavior {
        @Override // android.support.design.widget.ViewOffsetBehavior
        /* renamed from: a */
        public /* bridge */ /* synthetic */ boolean mo24944a(int i) {
            return super.mo24944a(i);
        }

        @Override // android.support.design.widget.ViewOffsetBehavior, android.support.design.widget.CoordinatorLayout.AbstractC0176b
        /* renamed from: a */
        public /* bridge */ /* synthetic */ boolean mo24943a(CoordinatorLayout coordinatorLayout, View view, int i) {
            return super.mo24943a(coordinatorLayout, (CoordinatorLayout) view, i);
        }

        @Override // android.support.design.widget.HeaderScrollingViewBehavior, android.support.design.widget.CoordinatorLayout.AbstractC0176b
        /* renamed from: a */
        public /* bridge */ /* synthetic */ boolean mo24992a(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int i4) {
            return super.mo24992a(coordinatorLayout, view, i, i2, i3, i4);
        }

        @Override // android.support.design.widget.ViewOffsetBehavior
        /* renamed from: b */
        public /* bridge */ /* synthetic */ int mo24942b() {
            return super.mo24942b();
        }

        public ScrollingViewBehavior() {
        }

        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0101a.C0110i.ScrollingViewBehavior_Layout);
            m24990b(obtainStyledAttributes.getDimensionPixelSize(C0101a.C0110i.ScrollingViewBehavior_Layout_behavior_overlapTop, 0));
            obtainStyledAttributes.recycle();
        }

        @Override // android.support.design.widget.CoordinatorLayout.AbstractC0176b
        /* renamed from: a */
        public boolean mo3536a(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return view2 instanceof AppBarLayout;
        }

        @Override // android.support.design.widget.CoordinatorLayout.AbstractC0176b
        /* renamed from: b */
        public boolean mo3534b(CoordinatorLayout coordinatorLayout, View view, View view2) {
            m25385a(view, view2);
            m25383b(view, view2);
            return false;
        }

        @Override // android.support.design.widget.CoordinatorLayout.AbstractC0176b
        /* renamed from: a */
        public boolean mo25273a(CoordinatorLayout coordinatorLayout, View view, Rect rect, boolean z) {
            AppBarLayout a = mo24988b(coordinatorLayout.m25286c(view));
            if (a != null) {
                rect.offset(view.getLeft(), view.getTop());
                Rect rect2 = this.f1468a;
                rect2.set(0, 0, coordinatorLayout.getWidth(), coordinatorLayout.getHeight());
                if (!rect2.contains(rect)) {
                    a.m25427a(false, !z);
                    return true;
                }
            }
            return false;
        }

        /* renamed from: a */
        private void m25385a(View view, View view2) {
            CoordinatorLayout.AbstractC0176b b = ((CoordinatorLayout.C0179e) view2.getLayoutParams()).m25241b();
            if (b instanceof BaseBehavior) {
                ViewCompat.m23672e(view, (((view2.getBottom() - view.getTop()) + ((BaseBehavior) b).f1054b) + m24993a()) - m24986c(view2));
            }
        }

        @Override // android.support.design.widget.HeaderScrollingViewBehavior
        /* renamed from: a */
        float mo24991a(View view) {
            int i;
            if (view instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view;
                int totalScrollRange = appBarLayout.getTotalScrollRange();
                int downNestedPreScrollRange = appBarLayout.getDownNestedPreScrollRange();
                int a = m25386a(appBarLayout);
                if ((downNestedPreScrollRange == 0 || totalScrollRange + a > downNestedPreScrollRange) && (i = totalScrollRange - downNestedPreScrollRange) != 0) {
                    return (a / i) + 1.0f;
                }
            }
            return 0.0f;
        }

        /* renamed from: a */
        private static int m25386a(AppBarLayout appBarLayout) {
            CoordinatorLayout.AbstractC0176b b = ((CoordinatorLayout.C0179e) appBarLayout.getLayoutParams()).m25241b();
            if (b instanceof BaseBehavior) {
                return ((BaseBehavior) b).mo25005a();
            }
            return 0;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public AppBarLayout mo24988b(List<View> list) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                View view = list.get(i);
                if (view instanceof AppBarLayout) {
                    return (AppBarLayout) view;
                }
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // android.support.design.widget.HeaderScrollingViewBehavior
        /* renamed from: b */
        public int mo24989b(View view) {
            if (view instanceof AppBarLayout) {
                return ((AppBarLayout) view).getTotalScrollRange();
            }
            return super.mo24989b(view);
        }

        /* renamed from: b */
        private void m25383b(View view, View view2) {
            if (view2 instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view2;
                if (appBarLayout.m25420d()) {
                    appBarLayout.m25428a(view.getScrollY() > 0);
                }
            }
        }
    }
}
