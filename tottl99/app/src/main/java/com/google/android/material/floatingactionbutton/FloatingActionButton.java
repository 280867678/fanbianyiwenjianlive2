package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.C0229g;
import androidx.appcompat.widget.C0236i;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.graphics.drawable.C0474a;
import androidx.core.widget.AbstractC0500l;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.floatingactionbutton.C4803d;
import com.google.android.material.internal.C4829c;
import com.google.android.material.internal.C4859n;
import com.google.android.material.internal.C4865s;
import com.google.android.material.internal.VisibilityAwareImageButton;
import com.google.android.material.theme.p326a.C5011a;
import java.util.List;
import p006b.p028g.p037k.C1063h;
import p006b.p028g.p038l.AbstractC1130u;
import p006b.p028g.p038l.C1132w;
import p063c.p118i.p119a.p166b.C2531b;
import p063c.p118i.p119a.p166b.C2533d;
import p063c.p118i.p119a.p166b.C2540k;
import p063c.p118i.p119a.p166b.C2541l;
import p063c.p118i.p119a.p166b.p168m.AbstractC2552k;
import p063c.p118i.p119a.p166b.p168m.C2549h;
import p063c.p118i.p119a.p166b.p175t.AbstractC2563a;
import p063c.p118i.p119a.p166b.p175t.C2564b;
import p063c.p118i.p119a.p166b.p177v.C2569c;
import p063c.p118i.p119a.p166b.p179x.AbstractC2580b;
import p063c.p118i.p119a.p166b.p180y.AbstractC2612p;
import p063c.p118i.p119a.p166b.p180y.C2596m;
import p063c.p118i.p119a.p166b.p181z.C2613a;

/* loaded from: classes.dex */
public class FloatingActionButton extends VisibilityAwareImageButton implements AbstractC1130u, AbstractC0500l, AbstractC2563a, AbstractC2612p, CoordinatorLayout.AbstractC0410b {

    /* renamed from: b */
    private static final int f18642b = C2540k.f11158l;

    /* renamed from: c */
    private ColorStateList f18643c;

    /* renamed from: d */
    private PorterDuff.Mode f18644d;

    /* renamed from: e */
    private ColorStateList f18645e;

    /* renamed from: f */
    private PorterDuff.Mode f18646f;

    /* renamed from: g */
    private ColorStateList f18647g;

    /* renamed from: h */
    private int f18648h;

    /* renamed from: i */
    private int f18649i;

    /* renamed from: j */
    private int f18650j;

    /* renamed from: k */
    private int f18651k;

    /* renamed from: l */
    private int f18652l;

    /* renamed from: m */
    boolean f18653m;

    /* renamed from: n */
    final Rect f18654n;

    /* renamed from: o */
    private final Rect f18655o;

    /* renamed from: p */
    private final C0236i f18656p;

    /* renamed from: q */
    private final C2564b f18657q;

    /* renamed from: r */
    private C4803d f18658r;

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public static class BaseBehavior<T extends FloatingActionButton> extends CoordinatorLayout.AbstractC0411c<T> {

        /* renamed from: a */
        private Rect f18659a;

        /* renamed from: b */
        private AbstractC4794b f18660b;

        /* renamed from: c */
        private boolean f18661c;

        public BaseBehavior() {
            this.f18661c = true;
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2541l.f11391V2);
            this.f18661c = obtainStyledAttributes.getBoolean(C2541l.f11401W2, true);
            obtainStyledAttributes.recycle();
        }

        /* renamed from: F */
        private static boolean m21382F(View view) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.C0414f) {
                return ((CoordinatorLayout.C0414f) layoutParams).mo2581f() instanceof BottomSheetBehavior;
            }
            return false;
        }

        /* renamed from: G */
        private void m21383G(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton) {
            Rect rect = floatingActionButton.f18654n;
            if (rect == null || rect.centerX() <= 0 || rect.centerY() <= 0) {
                return;
            }
            CoordinatorLayout.C0414f c0414f = (CoordinatorLayout.C0414f) floatingActionButton.getLayoutParams();
            int i = 0;
            int i2 = floatingActionButton.getRight() >= coordinatorLayout.getWidth() - ((ViewGroup.MarginLayoutParams) c0414f).rightMargin ? rect.right : floatingActionButton.getLeft() <= ((ViewGroup.MarginLayoutParams) c0414f).leftMargin ? -rect.left : 0;
            if (floatingActionButton.getBottom() >= coordinatorLayout.getHeight() - ((ViewGroup.MarginLayoutParams) c0414f).bottomMargin) {
                i = rect.bottom;
            } else if (floatingActionButton.getTop() <= ((ViewGroup.MarginLayoutParams) c0414f).topMargin) {
                i = -rect.top;
            }
            if (i != 0) {
                C1132w.m6290Y(floatingActionButton, i);
            }
            if (i2 == 0) {
                return;
            }
            C1132w.m6289X(floatingActionButton, i2);
        }

        /* renamed from: J */
        private boolean m21384J(View view, FloatingActionButton floatingActionButton) {
            return this.f18661c && ((CoordinatorLayout.C0414f) floatingActionButton.getLayoutParams()).mo2580e() == view.getId() && floatingActionButton.getUserSetVisibility() == 0;
        }

        /* renamed from: K */
        private boolean m21385K(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, FloatingActionButton floatingActionButton) {
            if (!m21384J(appBarLayout, floatingActionButton)) {
                return false;
            }
            if (this.f18659a == null) {
                this.f18659a = new Rect();
            }
            Rect rect = this.f18659a;
            C4829c.m21619a(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.m32977xbdc95208()) {
                floatingActionButton.mo17245l(this.f18660b, false);
                return true;
            }
            floatingActionButton.mo17255s(this.f18660b, false);
            return true;
        }

        /* renamed from: L */
        private boolean m21386L(View view, FloatingActionButton floatingActionButton) {
            if (!m21384J(view, floatingActionButton)) {
                return false;
            }
            if (view.getTop() < (floatingActionButton.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.C0414f) floatingActionButton.getLayoutParams())).topMargin) {
                floatingActionButton.mo17245l(this.f18660b, false);
                return true;
            }
            floatingActionButton.mo17255s(this.f18660b, false);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0411c
        /* renamed from: E */
        public boolean mo2548b(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, Rect rect) {
            Rect rect2 = floatingActionButton.f18654n;
            rect.set(floatingActionButton.getLeft() + rect2.left, floatingActionButton.getTop() + rect2.top, floatingActionButton.getRight() - rect2.right, floatingActionButton.getBottom() - rect2.bottom);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0411c
        /* renamed from: H */
        public boolean mo2554h(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, View view) {
            if (view instanceof AppBarLayout) {
                m21385K(coordinatorLayout, (AppBarLayout) view, floatingActionButton);
                return false;
            } else if (!m21382F(view)) {
                return false;
            } else {
                m21386L(view, floatingActionButton);
                return false;
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0411c
        /* renamed from: I */
        public boolean mo2558l(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, int i) {
            List<View> mo2537v = coordinatorLayout.mo2537v(floatingActionButton);
            int size = mo2537v.size();
            for (int i2 = 0; i2 < size; i2++) {
                View view = mo2537v.get(i2);
                if (!(view instanceof AppBarLayout)) {
                    if (m21382F(view) && m21386L(view, floatingActionButton)) {
                        break;
                    }
                } else if (m21385K(coordinatorLayout, (AppBarLayout) view, floatingActionButton)) {
                    break;
                }
            }
            coordinatorLayout.mo2496M(floatingActionButton, i);
            m21383G(coordinatorLayout, floatingActionButton);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0411c
        /* renamed from: g */
        public void mo2553g(CoordinatorLayout.C0414f c0414f) {
            if (c0414f.f2657h == 0) {
                c0414f.f2657h = 80;
            }
        }
    }

    /* loaded from: classes.dex */
    public static class Behavior extends BaseBehavior<FloatingActionButton> {
        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        /* renamed from: E */
        public /* bridge */ /* synthetic */ boolean mo17288E(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, Rect rect) {
            return super.mo2548b(coordinatorLayout, floatingActionButton, rect);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        /* renamed from: H */
        public /* bridge */ /* synthetic */ boolean mo17289H(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, View view) {
            return super.mo2554h(coordinatorLayout, floatingActionButton, view);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        /* renamed from: I */
        public /* bridge */ /* synthetic */ boolean mo17290I(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, int i) {
            return super.mo2558l(coordinatorLayout, floatingActionButton, i);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0411c
        /* renamed from: g */
        public /* bridge */ /* synthetic */ void mo2553g(CoordinatorLayout.C0414f c0414f) {
            super.mo2553g(c0414f);
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.FloatingActionButton$a */
    /* loaded from: classes.dex */
    public class C4793a implements C4803d.AbstractC4813j {

        /* renamed from: a */
        final /* synthetic */ AbstractC4794b f18662a;

        C4793a(AbstractC4794b abstractC4794b) {
            FloatingActionButton.this = r1;
            this.f18662a = abstractC4794b;
        }

        @Override // com.google.android.material.floatingactionbutton.C4803d.AbstractC4813j
        /* renamed from: a */
        public void mo17291a() {
            this.f18662a.mo16329b(FloatingActionButton.this);
        }

        @Override // com.google.android.material.floatingactionbutton.C4803d.AbstractC4813j
        /* renamed from: b */
        public void mo17292b() {
            this.f18662a.mo16328a(FloatingActionButton.this);
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.FloatingActionButton$b */
    /* loaded from: classes.dex */
    public static abstract class AbstractC4794b {
        /* renamed from: a */
        public void mo16328a(FloatingActionButton floatingActionButton) {
        }

        /* renamed from: b */
        public void mo16329b(FloatingActionButton floatingActionButton) {
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.FloatingActionButton$c */
    /* loaded from: classes.dex */
    public class C4795c implements AbstractC2580b {
        C4795c() {
            FloatingActionButton.this = r1;
        }

        @Override // p063c.p118i.p119a.p166b.p179x.AbstractC2580b
        /* renamed from: a */
        public void mo9273a(int i, int i2, int i3, int i4) {
            FloatingActionButton.this.f18654n.set(i, i2, i3, i4);
            FloatingActionButton floatingActionButton = FloatingActionButton.this;
            floatingActionButton.setPadding(i + floatingActionButton.f18651k, i2 + FloatingActionButton.this.f18651k, i3 + FloatingActionButton.this.f18651k, i4 + FloatingActionButton.this.f18651k);
        }

        @Override // p063c.p118i.p119a.p166b.p179x.AbstractC2580b
        /* renamed from: b */
        public void mo9274b(Drawable drawable) {
            if (drawable != null) {
                FloatingActionButton.super.setBackgroundDrawable(drawable);
            }
        }

        @Override // p063c.p118i.p119a.p166b.p179x.AbstractC2580b
        /* renamed from: c */
        public boolean mo9275c() {
            return FloatingActionButton.this.f18653m;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.floatingactionbutton.FloatingActionButton$d */
    /* loaded from: classes.dex */
    public class C4796d<T extends FloatingActionButton> implements C4803d.AbstractC4812i {

        /* renamed from: a */
        private final AbstractC2552k<T> f18665a;

        C4796d(AbstractC2552k<T> abstractC2552k) {
            FloatingActionButton.this = r1;
            this.f18665a = abstractC2552k;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.material.floatingactionbutton.C4803d.AbstractC4812i
        /* renamed from: a */
        public void mo17293a() {
            this.f18665a.mo9202b(FloatingActionButton.this);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.material.floatingactionbutton.C4803d.AbstractC4812i
        /* renamed from: b */
        public void mo17294b() {
            this.f18665a.mo9201a(FloatingActionButton.this);
        }

        public boolean equals(Object obj) {
            return (obj instanceof C4796d) && ((C4796d) obj).f18665a.equals(this.f18665a);
        }

        public int hashCode() {
            return this.f18665a.hashCode();
        }
    }

    public FloatingActionButton(Context context) {
        this(context, null);
    }

    public FloatingActionButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2531b.f10912x);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public FloatingActionButton(Context context, AttributeSet attributeSet, int i) {
        super(C5011a.m22460c(context, attributeSet, i, r6), attributeSet, i);
        int i2 = f18642b;
        this.f18654n = new Rect();
        this.f18655o = new Rect();
        Context context2 = getContext();
        TypedArray m21717h = C4859n.m21717h(context2, attributeSet, C2541l.f11231F2, i, i2, new int[0]);
        this.f18643c = C2569c.m12773a(context2, m21717h, C2541l.f11251H2);
        this.f18644d = C4865s.m21739i(m21717h.getInt(C2541l.f11261I2, -1), null);
        this.f18647g = C2569c.m12773a(context2, m21717h, C2541l.f11361S2);
        this.f18649i = m21717h.getInt(C2541l.f11311N2, -1);
        this.f18650j = m21717h.getDimensionPixelSize(C2541l.f11301M2, 0);
        this.f18648h = m21717h.getDimensionPixelSize(C2541l.f11271J2, 0);
        float dimension = m21717h.getDimension(C2541l.f11281K2, 0.0f);
        float dimension2 = m21717h.getDimension(C2541l.f11331P2, 0.0f);
        float dimension3 = m21717h.getDimension(C2541l.f11351R2, 0.0f);
        this.f18653m = m21717h.getBoolean(C2541l.f11381U2, false);
        int dimensionPixelSize = getResources().getDimensionPixelSize(C2533d.f10960b0);
        this.f18652l = m21717h.getDimensionPixelSize(C2541l.f11341Q2, 0);
        C2549h m12656c = C2549h.m12656c(context2, m21717h, C2541l.f11371T2);
        C2549h m12656c2 = C2549h.m12656c(context2, m21717h, C2541l.f11321O2);
        C2596m mo9370m = C2596m.m12910g(context2, attributeSet, i, i2, C2596m.f11903a).mo9370m();
        boolean z = m21717h.getBoolean(C2541l.f11291L2, false);
        setEnabled(m21717h.getBoolean(C2541l.f11241G2, true));
        m21717h.recycle();
        C0236i c0236i = new C0236i(this);
        this.f18656p = c0236i;
        c0236i.mo1763f(attributeSet, i);
        this.f18657q = new C2564b(this);
        getImpl().mo17349X(mo9370m);
        getImpl().mo17372x(this.f18643c, this.f18644d, this.f18647g, this.f18648h);
        getImpl().mo17345T(dimensionPixelSize);
        getImpl().mo17339N(dimension);
        getImpl().mo17342Q(dimension2);
        getImpl().mo17346U(dimension3);
        getImpl().mo17344S(this.f18652l);
        getImpl().mo17350Y(m12656c);
        getImpl().mo17341P(m12656c2);
        getImpl().mo17340O(z);
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    /* renamed from: g */
    private C4803d m21365g() {
        return Build.VERSION.SDK_INT >= 21 ? new C4816e(this, new C4795c()) : new C4803d(this, new C4795c());
    }

    private C4803d getImpl() {
        if (this.f18658r == null) {
            this.f18658r = m21365g();
        }
        return this.f18658r;
    }

    /* renamed from: j */
    private int m21366j(int i) {
        int i2 = this.f18650j;
        if (i2 != 0) {
            return i2;
        }
        Resources resources = getResources();
        if (i != -1) {
            return resources.getDimensionPixelSize(i != 1 ? C2533d.f10979l : C2533d.f10977k);
        }
        return Math.max(resources.getConfiguration().screenWidthDp, resources.getConfiguration().screenHeightDp) < 470 ? m21366j(1) : m21366j(0);
    }

    /* renamed from: o */
    private void m21367o(Rect rect) {
        int i = rect.left;
        Rect rect2 = this.f18654n;
        rect.left = i + rect2.left;
        rect.top += rect2.top;
        rect.right -= rect2.right;
        rect.bottom -= rect2.bottom;
    }

    /* renamed from: p */
    private void m21368p() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        ColorStateList colorStateList = this.f18645e;
        if (colorStateList == null) {
            C0474a.m2563c(drawable);
            return;
        }
        int colorForState = colorStateList.getColorForState(getDrawableState(), 0);
        PorterDuff.Mode mode = this.f18646f;
        if (mode == null) {
            mode = PorterDuff.Mode.SRC_IN;
        }
        drawable.mutate().setColorFilter(C0229g.m1172e(colorForState, mode));
    }

    /* renamed from: q */
    private static int m21369q(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                return i;
            }
            if (mode != 1073741824) {
                throw new IllegalArgumentException();
            }
            return size;
        }
        return Math.min(i, size);
    }

    /* renamed from: t */
    private C4803d.AbstractC4813j m21370t(AbstractC4794b abstractC4794b) {
        if (abstractC4794b == null) {
            return null;
        }
        return new C4793a(abstractC4794b);
    }

    /* renamed from: d */
    public void mo17221d(Animator.AnimatorListener animatorListener) {
        getImpl().mo17354d(animatorListener);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        getImpl().mo17330E(getDrawableState());
    }

    /* renamed from: e */
    public void mo17223e(Animator.AnimatorListener animatorListener) {
        getImpl().mo17356e(animatorListener);
    }

    /* renamed from: f */
    public void mo17224f(AbstractC2552k<? extends FloatingActionButton> abstractC2552k) {
        getImpl().mo17358f(new C4796d(abstractC2552k));
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return this.f18643c;
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return this.f18644d;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0410b
    /* renamed from: getBehavior */
    public CoordinatorLayout.AbstractC0411c<FloatingActionButton> mo33097getBehavior() {
        return new Behavior();
    }

    public float getCompatElevation() {
        return getImpl().mo17363n();
    }

    /* renamed from: getCompatHoveredFocusedTranslationZ */
    public float m32957x95210a9d() {
        return getImpl().mo17366q();
    }

    public float getCompatPressedTranslationZ() {
        return getImpl().mo17368t();
    }

    public Drawable getContentBackground() {
        return getImpl().mo17362k();
    }

    public int getCustomSize() {
        return this.f18650j;
    }

    public int getExpandedComponentIdHint() {
        return this.f18657q.mo9239b();
    }

    public C2549h getHideMotionSpec() {
        return getImpl().mo17365p();
    }

    @Deprecated
    public int getRippleColor() {
        ColorStateList colorStateList = this.f18647g;
        if (colorStateList != null) {
            return colorStateList.getDefaultColor();
        }
        return 0;
    }

    public ColorStateList getRippleColorStateList() {
        return this.f18647g;
    }

    public C2596m getShapeAppearanceModel() {
        return (C2596m) C1063h.m5965c(getImpl().mo17369u());
    }

    public C2549h getShowMotionSpec() {
        return getImpl().mo17370v();
    }

    public int getSize() {
        return this.f18649i;
    }

    public int getSizeDimension() {
        return m21366j(this.f18649i);
    }

    @Override // p006b.p028g.p038l.AbstractC1130u
    public ColorStateList getSupportBackgroundTintList() {
        return getBackgroundTintList();
    }

    @Override // p006b.p028g.p038l.AbstractC1130u
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return getBackgroundTintMode();
    }

    @Override // androidx.core.widget.AbstractC0500l
    public ColorStateList getSupportImageTintList() {
        return this.f18645e;
    }

    @Override // androidx.core.widget.AbstractC0500l
    public PorterDuff.Mode getSupportImageTintMode() {
        return this.f18646f;
    }

    public boolean getUseCompatPadding() {
        return this.f18653m;
    }

    @Deprecated
    /* renamed from: h */
    public boolean mo17241h(Rect rect) {
        if (C1132w.m6283S(this)) {
            rect.set(0, 0, getWidth(), getHeight());
            m21367o(rect);
            return true;
        }
        return false;
    }

    /* renamed from: i */
    public void mo17242i(Rect rect) {
        rect.set(0, 0, getMeasuredWidth(), getMeasuredHeight());
        m21367o(rect);
    }

    @Override // p063c.p118i.p119a.p166b.p175t.AbstractC2563a
    public boolean isExpanded() {
        return this.f18657q.mo9240c();
    }

    @Override // android.widget.ImageView, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        getImpl().mo17326A();
    }

    /* renamed from: k */
    public void mo17244k(AbstractC4794b abstractC4794b) {
        mo17245l(abstractC4794b, true);
    }

    /* renamed from: l */
    void mo17245l(AbstractC4794b abstractC4794b, boolean z) {
        getImpl().mo17371w(m21370t(abstractC4794b), z);
    }

    /* renamed from: m */
    public boolean mo17246m() {
        return getImpl().mo17373y();
    }

    /* renamed from: n */
    public boolean mo17247n() {
        return getImpl().mo17374z();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        getImpl().mo17327B();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getImpl().mo17329D();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i, int i2) {
        int sizeDimension = getSizeDimension();
        this.f18651k = (sizeDimension - this.f18652l) / 2;
        getImpl().mo17359f0();
        int min = Math.min(m21369q(sizeDimension, i), m21369q(sizeDimension, i2));
        Rect rect = this.f18654n;
        setMeasuredDimension(rect.left + min + rect.right, min + rect.top + rect.bottom);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C2613a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C2613a c2613a = (C2613a) parcelable;
        super.onRestoreInstanceState(c2613a.mo6138l());
        this.f18657q.mo9241d((Bundle) C1063h.m5965c(c2613a.f11973c.get("expandableWidgetHelper")));
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Parcelable onSaveInstanceState = super.onSaveInstanceState();
        if (onSaveInstanceState == null) {
            onSaveInstanceState = new Bundle();
        }
        C2613a c2613a = new C2613a(onSaveInstanceState);
        c2613a.f11973c.put("expandableWidgetHelper", this.f18657q.mo9242e());
        return c2613a;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || !mo17241h(this.f18655o) || this.f18655o.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    /* renamed from: r */
    public void mo17254r(AbstractC4794b abstractC4794b) {
        mo17255s(abstractC4794b, true);
    }

    /* renamed from: s */
    void mo17255s(AbstractC4794b abstractC4794b, boolean z) {
        getImpl().mo17353c0(m21370t(abstractC4794b), z);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        if (this.f18643c != colorStateList) {
            this.f18643c = colorStateList;
            getImpl().mo17337L(colorStateList);
        }
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        if (this.f18644d != mode) {
            this.f18644d = mode;
            getImpl().mo17338M(mode);
        }
    }

    public void setCompatElevation(float f) {
        getImpl().mo17339N(f);
    }

    public void setCompatElevationResource(int i) {
        setCompatElevation(getResources().getDimension(i));
    }

    /* renamed from: setCompatHoveredFocusedTranslationZ */
    public void m32956x674a07a9(float f) {
        getImpl().mo17342Q(f);
    }

    /* renamed from: setCompatHoveredFocusedTranslationZResource */
    public void m32955x2d0676d7(int i) {
        m32956x674a07a9(getResources().getDimension(i));
    }

    public void setCompatPressedTranslationZ(float f) {
        getImpl().mo17346U(f);
    }

    /* renamed from: setCompatPressedTranslationZResource */
    public void m32954x3ce61915(int i) {
        setCompatPressedTranslationZ(getResources().getDimension(i));
    }

    public void setCustomSize(int i) {
        if (i >= 0) {
            if (i == this.f18650j) {
                return;
            }
            this.f18650j = i;
            requestLayout();
            return;
        }
        throw new IllegalArgumentException("Custom size must be non-negative");
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        getImpl().mo17360g0(f);
    }

    public void setEnsureMinTouchTargetSize(boolean z) {
        if (z != getImpl().mo17364o()) {
            getImpl().mo17340O(z);
            requestLayout();
        }
    }

    public void setExpandedComponentIdHint(int i) {
        this.f18657q.mo9243f(i);
    }

    public void setHideMotionSpec(C2549h c2549h) {
        getImpl().mo17341P(c2549h);
    }

    public void setHideMotionSpecResource(int i) {
        setHideMotionSpec(C2549h.m12657d(getContext(), i));
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (getDrawable() != drawable) {
            super.setImageDrawable(drawable);
            getImpl().mo17357e0();
            if (this.f18645e == null) {
                return;
            }
            m21368p();
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        this.f18656p.mo1764g(i);
        m21368p();
    }

    public void setRippleColor(int i) {
        setRippleColor(ColorStateList.valueOf(i));
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (this.f18647g != colorStateList) {
            this.f18647g = colorStateList;
            getImpl().mo17347V(this.f18647g);
        }
    }

    @Override // android.view.View
    public void setScaleX(float f) {
        super.setScaleX(f);
        getImpl().mo17334I();
    }

    @Override // android.view.View
    public void setScaleY(float f) {
        super.setScaleY(f);
        getImpl().mo17334I();
    }

    public void setShadowPaddingEnabled(boolean z) {
        getImpl().mo17348W(z);
    }

    @Override // p063c.p118i.p119a.p166b.p180y.AbstractC2612p
    public void setShapeAppearanceModel(C2596m c2596m) {
        getImpl().mo17349X(c2596m);
    }

    public void setShowMotionSpec(C2549h c2549h) {
        getImpl().mo17350Y(c2549h);
    }

    public void setShowMotionSpecResource(int i) {
        setShowMotionSpec(C2549h.m12657d(getContext(), i));
    }

    public void setSize(int i) {
        this.f18650j = 0;
        if (i != this.f18649i) {
            this.f18649i = i;
            requestLayout();
        }
    }

    @Override // p006b.p028g.p038l.AbstractC1130u
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        setBackgroundTintList(colorStateList);
    }

    @Override // p006b.p028g.p038l.AbstractC1130u
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        setBackgroundTintMode(mode);
    }

    @Override // androidx.core.widget.AbstractC0500l
    public void setSupportImageTintList(ColorStateList colorStateList) {
        if (this.f18645e != colorStateList) {
            this.f18645e = colorStateList;
            m21368p();
        }
    }

    @Override // androidx.core.widget.AbstractC0500l
    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        if (this.f18646f != mode) {
            this.f18646f = mode;
            m21368p();
        }
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        super.setTranslationX(f);
        getImpl().mo17335J();
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        getImpl().mo17335J();
    }

    @Override // android.view.View
    public void setTranslationZ(float f) {
        super.setTranslationZ(f);
        getImpl().mo17335J();
    }

    public void setUseCompatPadding(boolean z) {
        if (this.f18653m != z) {
            this.f18653m = z;
            getImpl().mo17328C();
        }
    }

    @Override // com.google.android.material.internal.VisibilityAwareImageButton, android.widget.ImageView, android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
    }
}
