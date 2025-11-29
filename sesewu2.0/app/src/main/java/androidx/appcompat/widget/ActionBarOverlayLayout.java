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
import android.util.AttributeSet;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import com.qq.ssw6.R;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p241h0.Insets;
import tencent.p302j.WindowDecorActionBar;
import tencent.p426n.ViewPropertyAnimatorCompatSet;
import tencent.p457o.MenuPresenter;
import tencent.p458o0.NestedScrollingParent;
import tencent.p458o0.NestedScrollingParent2;
import tencent.p458o0.NestedScrollingParent3;
import tencent.p458o0.NestedScrollingParentHelper;
import tencent.p458o0.ViewCompat;
import tencent.p458o0.WindowInsetsCompat;
import tencent.p488p.DecorContentParent;
import tencent.p488p.DecorToolbar;
import tencent.p583s1.outline;

@SuppressLint({"UnknownNullness"})
/* loaded from: classes.dex */
public class ActionBarOverlayLayout extends ViewGroup implements DecorContentParent, NestedScrollingParent, NestedScrollingParent2, NestedScrollingParent3 {

    /* renamed from: P */
    public static final int[] f174P = {R.attr.actionBarSize, 16842841};

    /* renamed from: A */
    public ViewPropertyAnimator f175A;

    /* renamed from: B */
    public final AnimatorListenerAdapter f176B;

    /* renamed from: C */
    public final Runnable f177C;

    /* renamed from: D */
    public final Runnable f178D;

    /* renamed from: O */
    public final NestedScrollingParentHelper f179O;

    /* renamed from: a */
    public int f180a;

    /* renamed from: b */
    public int f181b;

    /* renamed from: c */
    public ContentFrameLayout f182c;

    /* renamed from: d */
    public ActionBarContainer f183d;

    /* renamed from: e */
    public DecorToolbar f184e;

    /* renamed from: f */
    public Drawable f185f;

    /* renamed from: g */
    public boolean f186g;

    /* renamed from: h */
    public boolean f187h;

    /* renamed from: i */
    public boolean f188i;

    /* renamed from: j */
    public boolean f189j;

    /* renamed from: k */
    public boolean f190k;

    /* renamed from: l */
    public int f191l;

    /* renamed from: m */
    public int f192m;

    /* renamed from: n */
    public final Rect f193n;

    /* renamed from: o */
    public final Rect f194o;

    /* renamed from: p */
    public final Rect f195p;

    /* renamed from: q */
    public final Rect f196q;

    /* renamed from: r */
    public final Rect f197r;

    /* renamed from: s */
    public final Rect f198s;

    /* renamed from: t */
    public final Rect f199t;

    /* renamed from: u */
    public WindowInsetsCompat f200u;

    /* renamed from: v */
    public WindowInsetsCompat f201v;

    /* renamed from: w */
    public WindowInsetsCompat f202w;

    /* renamed from: x */
    public WindowInsetsCompat f203x;

    /* renamed from: y */
    public AbstractC0030d f204y;

    /* renamed from: z */
    public OverScroller f205z;

    /* renamed from: androidx.appcompat.widget.ActionBarOverlayLayout$a */
    /* loaded from: classes.dex */
    public class C0027a extends AnimatorListenerAdapter {
        public C0027a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f175A = null;
            actionBarOverlayLayout.f190k = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f175A = null;
            actionBarOverlayLayout.f190k = false;
        }
    }

    /* renamed from: androidx.appcompat.widget.ActionBarOverlayLayout$b */
    /* loaded from: classes.dex */
    public class RunnableC0028b implements Runnable {
        public RunnableC0028b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.m12530q();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f175A = actionBarOverlayLayout.f183d.animate().translationY(0.0f).setListener(ActionBarOverlayLayout.this.f176B);
        }
    }

    /* renamed from: androidx.appcompat.widget.ActionBarOverlayLayout$c */
    /* loaded from: classes.dex */
    public class RunnableC0029c implements Runnable {
        public RunnableC0029c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.m12530q();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.f175A = actionBarOverlayLayout.f183d.animate().translationY(-ActionBarOverlayLayout.this.f183d.getHeight()).setListener(ActionBarOverlayLayout.this.f176B);
        }
    }

    /* renamed from: androidx.appcompat.widget.ActionBarOverlayLayout$d */
    /* loaded from: classes.dex */
    public interface AbstractC0030d {
    }

    /* renamed from: androidx.appcompat.widget.ActionBarOverlayLayout$e */
    /* loaded from: classes.dex */
    public static class C0031e extends ViewGroup.MarginLayoutParams {
        public C0031e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public C0031e(int i, int i2) {
            super(i, i2);
        }

        public C0031e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    public ActionBarOverlayLayout(Context context) {
        this(context, null);
    }

    @Override // tencent.p488p.DecorContentParent
    /* renamed from: a */
    public void mo5116a(Menu menu, MenuPresenter.AbstractC3581a aVar) {
        m12528s();
        this.f184e.mo5107a(menu, aVar);
    }

    @Override // tencent.p488p.DecorContentParent
    /* renamed from: b */
    public boolean mo5115b() {
        m12528s();
        return this.f184e.mo5106b();
    }

    @Override // tencent.p458o0.NestedScrollingParent2
    /* renamed from: c */
    public void mo6549c(View view, View view2, int i, int i2) {
        if (i2 == 0) {
            onNestedScrollAccepted(view, view2, i);
        }
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0031e;
    }

    @Override // tencent.p488p.DecorContentParent
    /* renamed from: d */
    public void mo5114d() {
        m12528s();
        this.f184e.mo5104d();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int i;
        super.draw(canvas);
        if (this.f185f != null && !this.f186g) {
            if (this.f183d.getVisibility() == 0) {
                i = (int) (this.f183d.getTranslationY() + this.f183d.getBottom() + 0.5f);
            } else {
                i = 0;
            }
            this.f185f.setBounds(0, i, getWidth(), this.f185f.getIntrinsicHeight() + i);
            this.f185f.draw(canvas);
        }
    }

    @Override // tencent.p488p.DecorContentParent
    /* renamed from: e */
    public boolean mo5113e() {
        m12528s();
        return this.f184e.mo5103e();
    }

    @Override // tencent.p488p.DecorContentParent
    /* renamed from: f */
    public boolean mo5112f() {
        m12528s();
        return this.f184e.mo5102f();
    }

    @Override // android.view.View
    public boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // tencent.p488p.DecorContentParent
    /* renamed from: g */
    public boolean mo5111g() {
        m12528s();
        return this.f184e.mo5101g();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C0031e(-1, -1);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C0031e(getContext(), attributeSet);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f183d;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f179O.m6543a();
    }

    public CharSequence getTitle() {
        m12528s();
        return this.f184e.getTitle();
    }

    @Override // tencent.p488p.DecorContentParent
    /* renamed from: h */
    public boolean mo5110h() {
        m12528s();
        return this.f184e.mo5100h();
    }

    @Override // tencent.p458o0.NestedScrollingParent2
    /* renamed from: i */
    public void mo6548i(View view, int i) {
        if (i == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // tencent.p458o0.NestedScrollingParent2
    /* renamed from: j */
    public void mo6547j(View view, int i, int i2, int[] iArr, int i3) {
        if (i3 == 0) {
            onNestedPreScroll(view, i, i2, iArr);
        }
    }

    @Override // tencent.p488p.DecorContentParent
    /* renamed from: k */
    public void mo5109k(int i) {
        m12528s();
        if (i == 2) {
            this.f184e.mo5086v();
        } else if (i == 5) {
            this.f184e.mo5085w();
        } else if (i == 109) {
            setOverlayMode(true);
        }
    }

    @Override // tencent.p488p.DecorContentParent
    /* renamed from: l */
    public void mo5108l() {
        m12528s();
        this.f184e.mo5099i();
    }

    @Override // tencent.p458o0.NestedScrollingParent3
    /* renamed from: m */
    public void mo6544m(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        if (i5 == 0) {
            onNestedScroll(view, i, i2, i3, i4);
        }
    }

    @Override // tencent.p458o0.NestedScrollingParent2
    /* renamed from: n */
    public void mo6546n(View view, int i, int i2, int i3, int i4, int i5) {
        if (i5 == 0) {
            onNestedScroll(view, i, i2, i3, i4);
        }
    }

    @Override // tencent.p458o0.NestedScrollingParent2
    /* renamed from: o */
    public boolean mo6545o(View view, View view2, int i, int i2) {
        return i2 == 0 && onStartNestedScroll(view, view2, i);
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        m12528s();
        WindowInsetsCompat k = WindowInsetsCompat.m6582k(windowInsets, this);
        boolean p = m12531p(this.f183d, new Rect(k.m6590c(), k.m6588e(), k.m6589d(), k.m6591b()), true, true, false, true);
        Rect rect = this.f193n;
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        WindowInsets i = k.m6584i();
        if (i != null) {
            WindowInsetsCompat.m6582k(computeSystemWindowInsets(i, rect), this);
        } else {
            rect.setEmpty();
        }
        Rect rect2 = this.f193n;
        WindowInsetsCompat i2 = k.f15234a.mo6570i(rect2.left, rect2.top, rect2.right, rect2.bottom);
        this.f200u = i2;
        boolean z = true;
        if (!this.f201v.equals(i2)) {
            this.f201v = this.f200u;
            p = true;
        }
        if (!this.f194o.equals(this.f193n)) {
            this.f194o.set(this.f193n);
        } else {
            z = p;
        }
        if (z) {
            requestLayout();
        }
        return k.f15234a.mo6578a().m6592a().f15234a.mo6577b().m6584i();
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m12529r(getContext());
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        requestApplyInsets();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m12530q();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                C0031e eVar = (C0031e) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i6 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin + paddingLeft;
                int i7 = ((ViewGroup.MarginLayoutParams) eVar).topMargin + paddingTop;
                childAt.layout(i6, i7, measuredWidth + i6, measuredHeight + i7);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        WindowInsetsCompat.C3591d dVar;
        m12528s();
        measureChildWithMargins(this.f183d, i, 0, i2, 0);
        C0031e eVar = (C0031e) this.f183d.getLayoutParams();
        int max = Math.max(0, this.f183d.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin);
        int max2 = Math.max(0, this.f183d.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
        int combineMeasuredStates = View.combineMeasuredStates(0, this.f183d.getMeasuredState());
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        boolean z = (getWindowSystemUiVisibility() & 256) != 0;
        if (z) {
            i3 = this.f180a;
            if (this.f188i && this.f183d.getTabContainer() != null) {
                i3 += this.f180a;
            }
        } else {
            i3 = this.f183d.getVisibility() != 8 ? this.f183d.getMeasuredHeight() : 0;
        }
        this.f195p.set(this.f193n);
        WindowInsetsCompat b0Var = this.f200u;
        this.f202w = b0Var;
        if (this.f187h || z) {
            Insets a = Insets.m8381a(b0Var.m6590c(), this.f202w.m6588e() + i3, this.f202w.m6589d(), this.f202w.m6591b() + 0);
            WindowInsetsCompat b0Var2 = this.f202w;
            int i4 = Build.VERSION.SDK_INT;
            if (i4 >= 30) {
                dVar = new WindowInsetsCompat.C3590c(b0Var2);
            } else if (i4 >= 29) {
                dVar = new WindowInsetsCompat.C3589b(b0Var2);
            } else {
                dVar = new WindowInsetsCompat.C3588a(b0Var2);
            }
            dVar.mo6579c(a);
            this.f202w = dVar.mo6581a();
        } else {
            Rect rect = this.f195p;
            rect.top += i3;
            rect.bottom += 0;
            this.f202w = b0Var.f15234a.mo6570i(0, i3, 0, 0);
        }
        m12531p(this.f182c, this.f195p, true, true, true, true);
        if (!this.f203x.equals(this.f202w)) {
            WindowInsetsCompat b0Var3 = this.f202w;
            this.f203x = b0Var3;
            ViewCompat.m6536c(this.f182c, b0Var3);
        }
        measureChildWithMargins(this.f182c, i, 0, i2, 0);
        C0031e eVar2 = (C0031e) this.f182c.getLayoutParams();
        int max3 = Math.max(max, this.f182c.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) eVar2).leftMargin + ((ViewGroup.MarginLayoutParams) eVar2).rightMargin);
        int max4 = Math.max(max2, this.f182c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar2).topMargin + ((ViewGroup.MarginLayoutParams) eVar2).bottomMargin);
        int combineMeasuredStates2 = View.combineMeasuredStates(combineMeasuredStates, this.f182c.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + max3, getSuggestedMinimumWidth()), i, combineMeasuredStates2), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + max4, getSuggestedMinimumHeight()), i2, combineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        boolean z2 = false;
        if (!this.f189j || !z) {
            return false;
        }
        this.f205z.fling(0, 0, 0, (int) f2, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        if (this.f205z.getFinalY() > this.f183d.getHeight()) {
            z2 = true;
        }
        if (z2) {
            m12530q();
            this.f178D.run();
        } else {
            m12530q();
            this.f177C.run();
        }
        this.f190k = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        int i5 = this.f191l + i2;
        this.f191l = i5;
        setActionBarHideOffset(i5);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i) {
        WindowDecorActionBar tVar;
        ViewPropertyAnimatorCompatSet gVar;
        this.f179O.f15278a = i;
        this.f191l = getActionBarHideOffset();
        m12530q();
        AbstractC0030d dVar = this.f204y;
        if (dVar != null && (gVar = (tVar = (WindowDecorActionBar) dVar).f11135u) != null) {
            gVar.m6913a();
            tVar.f11135u = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i) {
        if ((i & 2) == 0 || this.f183d.getVisibility() != 0) {
            return false;
        }
        return this.f189j;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        if (this.f189j && !this.f190k) {
            if (this.f191l <= this.f183d.getHeight()) {
                m12530q();
                postDelayed(this.f177C, 600L);
            } else {
                m12530q();
                postDelayed(this.f178D, 600L);
            }
        }
        AbstractC0030d dVar = this.f204y;
        if (dVar != null) {
            Objects.requireNonNull((WindowDecorActionBar) dVar);
        }
    }

    @Override // android.view.View
    @Deprecated
    public void onWindowSystemUiVisibilityChanged(int i) {
        super.onWindowSystemUiVisibilityChanged(i);
        m12528s();
        int i2 = this.f192m ^ i;
        this.f192m = i;
        boolean z = (i & 4) == 0;
        boolean z2 = (i & 256) != 0;
        AbstractC0030d dVar = this.f204y;
        if (dVar != null) {
            ((WindowDecorActionBar) dVar).f11130p = !z2;
            if (z || !z2) {
                WindowDecorActionBar tVar = (WindowDecorActionBar) dVar;
                if (tVar.f11132r) {
                    tVar.f11132r = false;
                    tVar.m7958v(true);
                }
            } else {
                WindowDecorActionBar tVar2 = (WindowDecorActionBar) dVar;
                if (!tVar2.f11132r) {
                    tVar2.f11132r = true;
                    tVar2.m7958v(true);
                }
            }
        }
        if ((i2 & 256) != 0 && this.f204y != null) {
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            requestApplyInsets();
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        this.f181b = i;
        AbstractC0030d dVar = this.f204y;
        if (dVar != null) {
            ((WindowDecorActionBar) dVar).f11129o = i;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0016  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m12531p(android.view.View r3, android.graphics.Rect r4, boolean r5, boolean r6, boolean r7, boolean r8) {
        /*
            r2 = this;
            android.view.ViewGroup$LayoutParams r3 = r3.getLayoutParams()
            androidx.appcompat.widget.ActionBarOverlayLayout$e r3 = (androidx.appcompat.widget.ActionBarOverlayLayout.C0031e) r3
            r0 = 1
            if (r5 == 0) goto L13
            int r5 = r3.leftMargin
            int r1 = r4.left
            if (r5 == r1) goto L13
            r3.leftMargin = r1
            r5 = r0
            goto L14
        L13:
            r5 = 0
        L14:
            if (r6 == 0) goto L1f
            int r6 = r3.topMargin
            int r1 = r4.top
            if (r6 == r1) goto L1f
            r3.topMargin = r1
            r5 = r0
        L1f:
            if (r8 == 0) goto L2a
            int r6 = r3.rightMargin
            int r8 = r4.right
            if (r6 == r8) goto L2a
            r3.rightMargin = r8
            r5 = r0
        L2a:
            if (r7 == 0) goto L35
            int r6 = r3.bottomMargin
            int r4 = r4.bottom
            if (r6 == r4) goto L35
            r3.bottomMargin = r4
            goto L36
        L35:
            r0 = r5
        L36:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarOverlayLayout.m12531p(android.view.View, android.graphics.Rect, boolean, boolean, boolean, boolean):boolean");
    }

    /* renamed from: q */
    public void m12530q() {
        removeCallbacks(this.f177C);
        removeCallbacks(this.f178D);
        ViewPropertyAnimator viewPropertyAnimator = this.f175A;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    /* renamed from: r */
    public final void m12529r(Context context) {
        TypedArray obtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(f174P);
        boolean z = false;
        this.f180a = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = obtainStyledAttributes.getDrawable(1);
        this.f185f = drawable;
        setWillNotDraw(drawable == null);
        obtainStyledAttributes.recycle();
        if (context.getApplicationInfo().targetSdkVersion < 19) {
            z = true;
        }
        this.f186g = z;
        this.f205z = new OverScroller(context);
    }

    /* renamed from: s */
    public void m12528s() {
        DecorToolbar sVar;
        if (this.f182c == null) {
            this.f182c = (ContentFrameLayout) findViewById(R.id.action_bar_activity_content);
            this.f183d = (ActionBarContainer) findViewById(R.id.action_bar_container);
            View findViewById = findViewById(R.id.action_bar);
            if (findViewById instanceof DecorToolbar) {
                sVar = (DecorToolbar) findViewById;
            } else if (findViewById instanceof Toolbar) {
                sVar = ((Toolbar) findViewById).getWrapper();
            } else {
                StringBuilder T = outline.m3646T("Can't make a decor toolbar out of ");
                T.append(findViewById.getClass().getSimpleName());
                throw new IllegalStateException(T.toString());
            }
            this.f184e = sVar;
        }
    }

    public void setActionBarHideOffset(int i) {
        m12530q();
        this.f183d.setTranslationY(-Math.max(0, Math.min(i, this.f183d.getHeight())));
    }

    public void setActionBarVisibilityCallback(AbstractC0030d dVar) {
        this.f204y = dVar;
        if (getWindowToken() != null) {
            ((WindowDecorActionBar) this.f204y).f11129o = this.f181b;
            int i = this.f192m;
            if (i != 0) {
                onWindowSystemUiVisibilityChanged(i);
                AtomicInteger atomicInteger = ViewCompat.f15283a;
                requestApplyInsets();
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z) {
        this.f188i = z;
    }

    public void setHideOnContentScrollEnabled(boolean z) {
        if (z != this.f189j) {
            this.f189j = z;
            if (!z) {
                m12530q();
                setActionBarHideOffset(0);
            }
        }
    }

    public void setIcon(int i) {
        m12528s();
        this.f184e.setIcon(i);
    }

    public void setLogo(int i) {
        m12528s();
        this.f184e.mo5089s(i);
    }

    public void setOverlayMode(boolean z) {
        this.f187h = z;
        this.f186g = z && getContext().getApplicationInfo().targetSdkVersion < 19;
    }

    public void setShowingForActionMode(boolean z) {
    }

    public void setUiOptions(int i) {
    }

    @Override // tencent.p488p.DecorContentParent
    public void setWindowCallback(Window.Callback callback) {
        m12528s();
        this.f184e.setWindowCallback(callback);
    }

    @Override // tencent.p488p.DecorContentParent
    public void setWindowTitle(CharSequence charSequence) {
        m12528s();
        this.f184e.setWindowTitle(charSequence);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f181b = 0;
        this.f193n = new Rect();
        this.f194o = new Rect();
        this.f195p = new Rect();
        this.f196q = new Rect();
        this.f197r = new Rect();
        this.f198s = new Rect();
        this.f199t = new Rect();
        WindowInsetsCompat b0Var = WindowInsetsCompat.f15233b;
        this.f200u = b0Var;
        this.f201v = b0Var;
        this.f202w = b0Var;
        this.f203x = b0Var;
        this.f176B = new C0027a();
        this.f177C = new RunnableC0028b();
        this.f178D = new RunnableC0029c();
        m12529r(context);
        this.f179O = new NestedScrollingParentHelper();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C0031e(layoutParams);
    }

    public void setIcon(Drawable drawable) {
        m12528s();
        this.f184e.setIcon(drawable);
    }
}
