package androidx.appcompat.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.appcompat.C0060R;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.core.graphics.Insets;
import androidx.core.view.NestedScrollingParent;
import androidx.core.view.NestedScrollingParent2;
import androidx.core.view.NestedScrollingParent3;
import androidx.core.view.NestedScrollingParentHelper;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

@SuppressLint({"UnknownNullness"})
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public class ActionBarOverlayLayout extends ViewGroup implements DecorContentParent, NestedScrollingParent, NestedScrollingParent2, NestedScrollingParent3 {

    /* renamed from: D */
    private static final int f922D = 600;

    /* renamed from: e */
    static final int[] f923e = {C0060R.attr.actionBarSize, 16842841};

    /* renamed from: f */
    private static final String f924f = "ActionBarOverlayLayout";
    @NonNull

    /* renamed from: A */
    private WindowInsetsCompat f925A;
    @NonNull

    /* renamed from: B */
    private WindowInsetsCompat f926B;

    /* renamed from: C */
    private AbstractC0171a f927C;

    /* renamed from: E */
    private OverScroller f928E;

    /* renamed from: F */
    private final Runnable f929F;

    /* renamed from: G */
    private final Runnable f930G;

    /* renamed from: H */
    private final NestedScrollingParentHelper f931H;

    /* renamed from: a */
    ActionBarContainer f932a;

    /* renamed from: b */
    boolean f933b;

    /* renamed from: c */
    ViewPropertyAnimator f934c;

    /* renamed from: d */
    final AnimatorListenerAdapter f935d;

    /* renamed from: g */
    private int f936g;

    /* renamed from: h */
    private int f937h;

    /* renamed from: i */
    private ContentFrameLayout f938i;

    /* renamed from: j */
    private DecorToolbar f939j;

    /* renamed from: k */
    private Drawable f940k;

    /* renamed from: l */
    private boolean f941l;

    /* renamed from: m */
    private boolean f942m;

    /* renamed from: n */
    private boolean f943n;

    /* renamed from: o */
    private boolean f944o;

    /* renamed from: p */
    private int f945p;

    /* renamed from: q */
    private int f946q;

    /* renamed from: r */
    private final Rect f947r;

    /* renamed from: s */
    private final Rect f948s;

    /* renamed from: t */
    private final Rect f949t;

    /* renamed from: u */
    private final Rect f950u;

    /* renamed from: v */
    private final Rect f951v;

    /* renamed from: w */
    private final Rect f952w;

    /* renamed from: x */
    private final Rect f953x;
    @NonNull

    /* renamed from: y */
    private WindowInsetsCompat f954y;
    @NonNull

    /* renamed from: z */
    private WindowInsetsCompat f955z;

    /* renamed from: androidx.appcompat.widget.ActionBarOverlayLayout$a */
    /* loaded from: classes.dex */
    public interface AbstractC0171a {
        /* renamed from: B */
        void mo43087B();

        /* renamed from: C */
        void mo43086C();

        /* renamed from: D */
        void mo43085D();

        /* renamed from: E */
        void mo43084E();

        /* renamed from: k */
        void mo43083k(boolean z);

        /* renamed from: n */
        void mo43082n(int i);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
    }

    public void setShowingForActionMode(boolean z) {
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    public void setUiOptions(int i) {
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public ActionBarOverlayLayout(@NonNull Context context) {
        this(context, null);
    }

    public ActionBarOverlayLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f937h = 0;
        this.f947r = new Rect();
        this.f948s = new Rect();
        this.f949t = new Rect();
        this.f950u = new Rect();
        this.f951v = new Rect();
        this.f952w = new Rect();
        this.f953x = new Rect();
        this.f954y = WindowInsetsCompat.f5398a;
        this.f955z = WindowInsetsCompat.f5398a;
        this.f925A = WindowInsetsCompat.f5398a;
        this.f926B = WindowInsetsCompat.f5398a;
        this.f935d = new AnimatorListenerAdapter() { // from class: androidx.appcompat.widget.ActionBarOverlayLayout.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
                actionBarOverlayLayout.f934c = null;
                actionBarOverlayLayout.f933b = false;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
                actionBarOverlayLayout.f934c = null;
                actionBarOverlayLayout.f933b = false;
            }
        };
        this.f929F = new Runnable() { // from class: androidx.appcompat.widget.ActionBarOverlayLayout.2
            @Override // java.lang.Runnable
            public void run() {
                ActionBarOverlayLayout.this.m43092e();
                ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
                actionBarOverlayLayout.f934c = actionBarOverlayLayout.f932a.animate().translationY(0.0f).setListener(ActionBarOverlayLayout.this.f935d);
            }
        };
        this.f930G = new Runnable() { // from class: androidx.appcompat.widget.ActionBarOverlayLayout.3
            @Override // java.lang.Runnable
            public void run() {
                ActionBarOverlayLayout.this.m43092e();
                ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
                actionBarOverlayLayout.f934c = actionBarOverlayLayout.f932a.animate().translationY(-ActionBarOverlayLayout.this.f932a.getHeight()).setListener(ActionBarOverlayLayout.this.f935d);
            }
        };
        m43099a(context);
        this.f931H = new NestedScrollingParentHelper(this);
    }

    /* renamed from: a */
    private void m43099a(Context context) {
        TypedArray obtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(f923e);
        boolean z = false;
        this.f936g = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f940k = obtainStyledAttributes.getDrawable(1);
        setWillNotDraw(this.f940k == null);
        obtainStyledAttributes.recycle();
        if (context.getApplicationInfo().targetSdkVersion < 19) {
            z = true;
        }
        this.f941l = z;
        this.f928E = new OverScroller(context);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m43092e();
    }

    public void setActionBarVisibilityCallback(AbstractC0171a aVar) {
        this.f927C = aVar;
        if (getWindowToken() != null) {
            this.f927C.mo43082n(this.f937h);
            int i = this.f946q;
            if (i != 0) {
                onWindowSystemUiVisibilityChanged(i);
                ViewCompat.m39098T(this);
            }
        }
    }

    public void setOverlayMode(boolean z) {
        this.f942m = z;
        this.f941l = z && getContext().getApplicationInfo().targetSdkVersion < 19;
    }

    /* renamed from: a */
    public boolean m43101a() {
        return this.f942m;
    }

    public void setHasNonEmbeddedTabs(boolean z) {
        this.f943n = z;
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m43099a(getContext());
        ViewCompat.m39098T(this);
    }

    @Override // android.view.View
    public void onWindowSystemUiVisibilityChanged(int i) {
        if (Build.VERSION.SDK_INT >= 16) {
            super.onWindowSystemUiVisibilityChanged(i);
        }
        m43094c();
        int i2 = this.f946q ^ i;
        this.f946q = i;
        boolean z = false;
        boolean z2 = (i & 4) == 0;
        if ((i & 256) != 0) {
            z = true;
        }
        AbstractC0171a aVar = this.f927C;
        if (aVar != null) {
            aVar.mo43083k(!z);
            if (z2 || !z) {
                this.f927C.mo43087B();
            } else {
                this.f927C.mo43086C();
            }
        }
        if ((i2 & 256) != 0 && this.f927C != null) {
            ViewCompat.m39098T(this);
        }
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        this.f937h = i;
        AbstractC0171a aVar = this.f927C;
        if (aVar != null) {
            aVar.mo43082n(i);
        }
    }

    /* renamed from: a */
    private boolean m43096a(@NonNull View view, @NonNull Rect rect, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (!z || layoutParams.leftMargin == rect.left) {
            z5 = false;
        } else {
            layoutParams.leftMargin = rect.left;
            z5 = true;
        }
        if (z2 && layoutParams.topMargin != rect.top) {
            layoutParams.topMargin = rect.top;
            z5 = true;
        }
        if (z4 && layoutParams.rightMargin != rect.right) {
            layoutParams.rightMargin = rect.right;
            z5 = true;
        }
        if (!z3 || layoutParams.bottomMargin == rect.bottom) {
            return z5;
        }
        layoutParams.bottomMargin = rect.bottom;
        return true;
    }

    @Override // android.view.View
    protected boolean fitSystemWindows(Rect rect) {
        if (Build.VERSION.SDK_INT >= 21) {
            return super.fitSystemWindows(rect);
        }
        m43094c();
        boolean a = m43096a((View) this.f932a, rect, true, true, false, true);
        this.f950u.set(rect);
        ViewUtils.m42659a(this, this.f950u, this.f947r);
        if (!this.f951v.equals(this.f950u)) {
            this.f951v.set(this.f950u);
            a = true;
        }
        if (!this.f948s.equals(this.f947r)) {
            this.f948s.set(this.f947r);
            a = true;
        }
        if (a) {
            requestLayout();
        }
        return true;
    }

    @Override // android.view.View
    @RequiresApi(21)
    public WindowInsets onApplyWindowInsets(@NonNull WindowInsets windowInsets) {
        m43094c();
        WindowInsetsCompat a = WindowInsetsCompat.m38539a(windowInsets);
        boolean a2 = m43096a((View) this.f932a, new Rect(a.m38542a(), a.m38536b(), a.m38534c(), a.m38533d()), true, true, false, true);
        ViewCompat.m39055a(this, a, this.f947r);
        this.f954y = a.m38535b(this.f947r.left, this.f947r.top, this.f947r.right, this.f947r.bottom);
        if (!this.f955z.equals(this.f954y)) {
            this.f955z = this.f954y;
            a2 = true;
        }
        if (!this.f948s.equals(this.f947r)) {
            this.f948s.set(this.f947r);
            a2 = true;
        }
        if (a2) {
            requestLayout();
        }
        return a.m38520q().m38528i().m38522o().m38514w();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -1);
    }

    /* renamed from: a */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int i3;
        m43094c();
        measureChildWithMargins(this.f932a, i, 0, i2, 0);
        LayoutParams layoutParams = (LayoutParams) this.f932a.getLayoutParams();
        int max = Math.max(0, this.f932a.getMeasuredWidth() + layoutParams.leftMargin + layoutParams.rightMargin);
        int max2 = Math.max(0, this.f932a.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin);
        int combineMeasuredStates = View.combineMeasuredStates(0, this.f932a.getMeasuredState());
        boolean z = (ViewCompat.m39099S(this) & 256) != 0;
        if (z) {
            i3 = this.f936g;
            if (this.f943n && this.f932a.getTabContainer() != null) {
                i3 += this.f936g;
            }
        } else {
            i3 = this.f932a.getVisibility() != 8 ? this.f932a.getMeasuredHeight() : 0;
        }
        this.f949t.set(this.f947r);
        if (Build.VERSION.SDK_INT >= 21) {
            this.f925A = this.f954y;
        } else {
            this.f952w.set(this.f950u);
        }
        if (!this.f942m && !z) {
            this.f949t.top += i3;
            this.f949t.bottom += 0;
            if (Build.VERSION.SDK_INT >= 21) {
                this.f925A = this.f925A.m38535b(0, i3, 0, 0);
            }
        } else if (Build.VERSION.SDK_INT >= 21) {
            this.f925A = new WindowInsetsCompat.C0615a(this.f925A).m38512a(Insets.m39440a(this.f925A.m38542a(), this.f925A.m38536b() + i3, this.f925A.m38534c(), this.f925A.m38533d() + 0)).m38513a();
        } else {
            this.f952w.top += i3;
            this.f952w.bottom += 0;
        }
        m43096a((View) this.f938i, this.f949t, true, true, true, true);
        if (Build.VERSION.SDK_INT >= 21 && !this.f926B.equals(this.f925A)) {
            WindowInsetsCompat anVar = this.f925A;
            this.f926B = anVar;
            ViewCompat.m39006b(this.f938i, anVar);
        } else if (Build.VERSION.SDK_INT < 21 && !this.f953x.equals(this.f952w)) {
            this.f953x.set(this.f952w);
            this.f938i.m42984a(this.f952w);
        }
        measureChildWithMargins(this.f938i, i, 0, i2, 0);
        LayoutParams layoutParams2 = (LayoutParams) this.f938i.getLayoutParams();
        int max3 = Math.max(max, this.f938i.getMeasuredWidth() + layoutParams2.leftMargin + layoutParams2.rightMargin);
        int max4 = Math.max(max2, this.f938i.getMeasuredHeight() + layoutParams2.topMargin + layoutParams2.bottomMargin);
        int combineMeasuredStates2 = View.combineMeasuredStates(combineMeasuredStates, this.f938i.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(max3 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i, combineMeasuredStates2), View.resolveSizeAndState(Math.max(max4 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i2, combineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i6 = layoutParams.leftMargin + paddingLeft;
                int i7 = layoutParams.topMargin + paddingTop;
                childAt.layout(i6, i7, measuredWidth + i6, measuredHeight + i7);
            }
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.f940k != null && !this.f941l) {
            int bottom = this.f932a.getVisibility() == 0 ? (int) (this.f932a.getBottom() + this.f932a.getTranslationY() + 0.5f) : 0;
            this.f940k.setBounds(0, bottom, getWidth(), this.f940k.getIntrinsicHeight() + bottom);
            this.f940k.draw(canvas);
        }
    }

    @Override // androidx.core.view.NestedScrollingParent3
    /* renamed from: a */
    public void mo38297a(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        mo38298a(view, i, i2, i3, i4, i5);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* renamed from: a */
    public boolean mo38294a(View view, View view2, int i, int i2) {
        return i2 == 0 && onStartNestedScroll(view, view2, i);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* renamed from: b */
    public void mo38285b(View view, View view2, int i, int i2) {
        if (i2 == 0) {
            onNestedScrollAccepted(view, view2, i);
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* renamed from: a */
    public void mo38300a(View view, int i) {
        if (i == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* renamed from: a */
    public void mo38298a(View view, int i, int i2, int i3, int i4, int i5) {
        if (i5 == 0) {
            onNestedScroll(view, i, i2, i3, i4);
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* renamed from: a */
    public void mo38296a(View view, int i, int i2, int[] iArr, int i3) {
        if (i3 == 0) {
            onNestedPreScroll(view, i, i2, iArr);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onStartNestedScroll(View view, View view2, int i) {
        if ((i & 2) == 0 || this.f932a.getVisibility() != 0) {
            return false;
        }
        return this.f944o;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScrollAccepted(View view, View view2, int i) {
        this.f931H.m38320a(view, view2, i);
        this.f945p = getActionBarHideOffset();
        m43092e();
        AbstractC0171a aVar = this.f927C;
        if (aVar != null) {
            aVar.mo43085D();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        this.f945p += i2;
        setActionBarHideOffset(this.f945p);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onStopNestedScroll(View view) {
        if (this.f944o && !this.f933b) {
            if (this.f945p <= this.f932a.getHeight()) {
                m43091o();
            } else {
                m43090p();
            }
        }
        AbstractC0171a aVar = this.f927C;
        if (aVar != null) {
            aVar.mo43084E();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (!this.f944o || !z) {
            return false;
        }
        if (m43100a(f2)) {
            m43088r();
        } else {
            m43089q();
        }
        this.f933b = true;
        return true;
    }

    @Override // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public int getNestedScrollAxes() {
        return this.f931H.m38323a();
    }

    /* renamed from: c */
    void m43094c() {
        if (this.f938i == null) {
            this.f938i = (ContentFrameLayout) findViewById(C0060R.C0062id.action_bar_activity_content);
            this.f932a = (ActionBarContainer) findViewById(C0060R.C0062id.action_bar_container);
            this.f939j = m43097a(findViewById(C0060R.C0062id.action_bar));
        }
    }

    /* renamed from: a */
    private DecorToolbar m43097a(View view) {
        if (view instanceof DecorToolbar) {
            return (DecorToolbar) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        throw new IllegalStateException("Can't make a decor toolbar out of " + view.getClass().getSimpleName());
    }

    public void setHideOnContentScrollEnabled(boolean z) {
        if (z != this.f944o) {
            this.f944o = z;
            if (!z) {
                m43092e();
                setActionBarHideOffset(0);
            }
        }
    }

    /* renamed from: d */
    public boolean m43093d() {
        return this.f944o;
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f932a;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    public void setActionBarHideOffset(int i) {
        m43092e();
        this.f932a.setTranslationY(-Math.max(0, Math.min(i, this.f932a.getHeight())));
    }

    /* renamed from: e */
    void m43092e() {
        removeCallbacks(this.f929F);
        removeCallbacks(this.f930G);
        ViewPropertyAnimator viewPropertyAnimator = this.f934c;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    /* renamed from: o */
    private void m43091o() {
        m43092e();
        postDelayed(this.f929F, 600L);
    }

    /* renamed from: p */
    private void m43090p() {
        m43092e();
        postDelayed(this.f930G, 600L);
    }

    /* renamed from: q */
    private void m43089q() {
        m43092e();
        this.f929F.run();
    }

    /* renamed from: r */
    private void m43088r() {
        m43092e();
        this.f930G.run();
    }

    /* renamed from: a */
    private boolean m43100a(float f) {
        this.f928E.fling(0, 0, 0, (int) f, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        return this.f928E.getFinalY() > this.f932a.getHeight();
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    public void setWindowCallback(Window.Callback callback) {
        m43094c();
        this.f939j.mo42483a(callback);
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    public void setWindowTitle(CharSequence charSequence) {
        m43094c();
        this.f939j.mo42479a(charSequence);
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    public CharSequence getTitle() {
        m43094c();
        return this.f939j.mo42463e();
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    /* renamed from: a */
    public void mo42504a(int i) {
        m43094c();
        if (i == 2) {
            this.f939j.mo42458g();
        } else if (i == 5) {
            this.f939j.mo42456h();
        } else if (i == 109) {
            setOverlayMode(true);
        }
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    /* renamed from: f */
    public boolean mo42500f() {
        m43094c();
        return this.f939j.mo42454i();
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    /* renamed from: g */
    public boolean mo42499g() {
        m43094c();
        return this.f939j.mo42452j();
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    public void setIcon(int i) {
        m43094c();
        this.f939j.mo42489a(i);
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    public void setIcon(Drawable drawable) {
        m43094c();
        this.f939j.mo42487a(drawable);
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    public void setLogo(int i) {
        m43094c();
        this.f939j.mo42476b(i);
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    /* renamed from: h */
    public boolean mo42498h() {
        m43094c();
        return this.f939j.mo42450k();
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    /* renamed from: i */
    public boolean mo42497i() {
        m43094c();
        return this.f939j.mo42449l();
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    /* renamed from: j */
    public boolean mo42496j() {
        m43094c();
        return this.f939j.mo42448m();
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    /* renamed from: k */
    public boolean mo42495k() {
        m43094c();
        return this.f939j.mo42447n();
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    /* renamed from: l */
    public boolean mo42494l() {
        m43094c();
        return this.f939j.mo42446o();
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    /* renamed from: m */
    public void mo42493m() {
        m43094c();
        this.f939j.mo42445p();
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    /* renamed from: a */
    public void mo42502a(Menu menu, MenuPresenter.AbstractC0163a aVar) {
        m43094c();
        this.f939j.mo42485a(menu, aVar);
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    /* renamed from: a */
    public void mo42503a(SparseArray<Parcelable> sparseArray) {
        m43094c();
        this.f939j.mo42486a(sparseArray);
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    /* renamed from: b */
    public void mo42501b(SparseArray<Parcelable> sparseArray) {
        m43094c();
        this.f939j.mo42474b(sparseArray);
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    /* renamed from: n */
    public void mo42492n() {
        m43094c();
        this.f939j.mo42444q();
    }

    /* loaded from: classes.dex */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }
    }
}
