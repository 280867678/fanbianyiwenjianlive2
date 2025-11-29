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
import androidx.appcompat.widget.C0240g;
import androidx.appcompat.widget.C0247i;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.graphics.drawable.C0485a;
import androidx.core.widget.AbstractC0511l;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.floatingactionbutton.C4900d;
import com.google.android.material.internal.C4926c;
import com.google.android.material.internal.C4956n;
import com.google.android.material.internal.C4962s;
import com.google.android.material.internal.VisibilityAwareImageButton;
import com.google.android.material.theme.p330a.C5108a;
import java.util.List;
import p006b.p028g.p037k.C1089h;
import p006b.p028g.p038l.AbstractC1156u;
import p006b.p028g.p038l.C1158w;
import p063c.p120j.p121a.p168b.C2573b;
import p063c.p120j.p121a.p168b.C2575d;
import p063c.p120j.p121a.p168b.C2582k;
import p063c.p120j.p121a.p168b.C2583l;
import p063c.p120j.p121a.p168b.p170m.AbstractC2594k;
import p063c.p120j.p121a.p168b.p170m.C2591h;
import p063c.p120j.p121a.p168b.p177t.AbstractC2605a;
import p063c.p120j.p121a.p168b.p177t.C2606b;
import p063c.p120j.p121a.p168b.p179v.C2611c;
import p063c.p120j.p121a.p168b.p181x.AbstractC2622b;
import p063c.p120j.p121a.p168b.p182y.AbstractC2654p;
import p063c.p120j.p121a.p168b.p182y.C2638m;
import p063c.p120j.p121a.p168b.p183z.C2655a;

/* loaded from: classes.dex */
public class FloatingActionButton extends VisibilityAwareImageButton implements AbstractC1156u, AbstractC0511l, AbstractC2605a, AbstractC2654p, CoordinatorLayout.AbstractC0421b {

    /* renamed from: b */
    private static final int f18828b = C2582k.f11192l;

    /* renamed from: c */
    private ColorStateList f18829c;

    /* renamed from: d */
    private PorterDuff.Mode f18830d;

    /* renamed from: e */
    private ColorStateList f18831e;

    /* renamed from: f */
    private PorterDuff.Mode f18832f;

    /* renamed from: g */
    private ColorStateList f18833g;

    /* renamed from: h */
    private int f18834h;

    /* renamed from: i */
    private int f18835i;

    /* renamed from: j */
    private int f18836j;

    /* renamed from: k */
    private int f18837k;

    /* renamed from: l */
    private int f18838l;

    /* renamed from: m */
    boolean f18839m;

    /* renamed from: n */
    final Rect f18840n;

    /* renamed from: o */
    private final Rect f18841o;

    /* renamed from: p */
    private final C0247i f18842p;

    /* renamed from: q */
    private final C2606b f18843q;

    /* renamed from: r */
    private C4900d f18844r;

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public static class BaseBehavior<T extends FloatingActionButton> extends CoordinatorLayout.AbstractC0422c<T> {

        /* renamed from: a */
        private Rect f18845a;

        /* renamed from: b */
        private AbstractC4891b f18846b;

        /* renamed from: c */
        private boolean f18847c;

        public BaseBehavior() {
            this.f18847c = true;
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2583l.f11425V2);
            this.f18847c = obtainStyledAttributes.getBoolean(C2583l.f11435W2, true);
            obtainStyledAttributes.recycle();
        }

        /* renamed from: F */
        private static boolean m10510F(View view) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.C0425f) {
                return ((CoordinatorLayout.C0425f) layoutParams).m25802f() instanceof BottomSheetBehavior;
            }
            return false;
        }

        /* renamed from: G */
        private void m10509G(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton) {
            Rect rect = floatingActionButton.f18840n;
            if (rect == null || rect.centerX() <= 0 || rect.centerY() <= 0) {
                return;
            }
            CoordinatorLayout.C0425f c0425f = (CoordinatorLayout.C0425f) floatingActionButton.getLayoutParams();
            int i = 0;
            int i2 = floatingActionButton.getRight() >= coordinatorLayout.getWidth() - ((ViewGroup.MarginLayoutParams) c0425f).rightMargin ? rect.right : floatingActionButton.getLeft() <= ((ViewGroup.MarginLayoutParams) c0425f).leftMargin ? -rect.left : 0;
            if (floatingActionButton.getBottom() >= coordinatorLayout.getHeight() - ((ViewGroup.MarginLayoutParams) c0425f).bottomMargin) {
                i = rect.bottom;
            } else if (floatingActionButton.getTop() <= ((ViewGroup.MarginLayoutParams) c0425f).topMargin) {
                i = -rect.top;
            }
            if (i != 0) {
                C1158w.m22603Y(floatingActionButton, i);
            }
            if (i2 == 0) {
                return;
            }
            C1158w.m22604X(floatingActionButton, i2);
        }

        /* renamed from: J */
        private boolean m10508J(View view, FloatingActionButton floatingActionButton) {
            return this.f18847c && ((CoordinatorLayout.C0425f) floatingActionButton.getLayoutParams()).m25803e() == view.getId() && floatingActionButton.getUserSetVisibility() == 0;
        }

        /* renamed from: K */
        private boolean m10507K(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, FloatingActionButton floatingActionButton) {
            if (!m10508J(appBarLayout, floatingActionButton)) {
                return false;
            }
            if (this.f18845a == null) {
                this.f18845a = new Rect();
            }
            Rect rect = this.f18845a;
            C4926c.m10311a(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.m11431xbdc95208()) {
                floatingActionButton.m10522l(this.f18846b, false);
                return true;
            }
            floatingActionButton.m10515s(this.f18846b, false);
            return true;
        }

        /* renamed from: L */
        private boolean m10506L(View view, FloatingActionButton floatingActionButton) {
            if (!m10508J(view, floatingActionButton)) {
                return false;
            }
            if (view.getTop() < (floatingActionButton.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.C0425f) floatingActionButton.getLayoutParams())).topMargin) {
                floatingActionButton.m10522l(this.f18846b, false);
                return true;
            }
            floatingActionButton.m10515s(this.f18846b, false);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
        /* renamed from: E */
        public boolean mo10505b(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, Rect rect) {
            Rect rect2 = floatingActionButton.f18840n;
            rect.set(floatingActionButton.getLeft() + rect2.left, floatingActionButton.getTop() + rect2.top, floatingActionButton.getRight() - rect2.right, floatingActionButton.getBottom() - rect2.bottom);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
        /* renamed from: H */
        public boolean mo9425h(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, View view) {
            if (view instanceof AppBarLayout) {
                m10507K(coordinatorLayout, (AppBarLayout) view, floatingActionButton);
                return false;
            } else if (!m10510F(view)) {
                return false;
            } else {
                m10506L(view, floatingActionButton);
                return false;
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
        /* renamed from: I */
        public boolean mo9424l(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, int i) {
            List<View> m25824v = coordinatorLayout.m25824v(floatingActionButton);
            int size = m25824v.size();
            for (int i2 = 0; i2 < size; i2++) {
                View view = m25824v.get(i2);
                if (!(view instanceof AppBarLayout)) {
                    if (m10510F(view) && m10506L(view, floatingActionButton)) {
                        break;
                    }
                } else if (m10507K(coordinatorLayout, (AppBarLayout) view, floatingActionButton)) {
                    break;
                }
            }
            coordinatorLayout.m25851M(floatingActionButton, i);
            m10509G(coordinatorLayout, floatingActionButton);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
        /* renamed from: g */
        public void mo9401g(CoordinatorLayout.C0425f c0425f) {
            if (c0425f.f2657h == 0) {
                c0425f.f2657h = 80;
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
        public /* bridge */ /* synthetic */ boolean mo10504E(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, Rect rect) {
            return super.mo10505b(coordinatorLayout, floatingActionButton, rect);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        /* renamed from: H */
        public /* bridge */ /* synthetic */ boolean mo10503H(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, View view) {
            return super.mo9425h(coordinatorLayout, floatingActionButton, view);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        /* renamed from: I */
        public /* bridge */ /* synthetic */ boolean mo10502I(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, int i) {
            return super.mo9424l(coordinatorLayout, floatingActionButton, i);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
        /* renamed from: g */
        public /* bridge */ /* synthetic */ void mo9401g(CoordinatorLayout.C0425f c0425f) {
            super.mo9401g(c0425f);
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.FloatingActionButton$a */
    /* loaded from: classes.dex */
    public class C4890a implements C4900d.AbstractC4910j {

        /* renamed from: a */
        final /* synthetic */ AbstractC4891b f18848a;

        C4890a(AbstractC4891b abstractC4891b) {
            FloatingActionButton.this = r1;
            this.f18848a = abstractC4891b;
        }

        @Override // com.google.android.material.floatingactionbutton.C4900d.AbstractC4910j
        /* renamed from: a */
        public void mo10430a() {
            this.f18848a.mo10500b(FloatingActionButton.this);
        }

        @Override // com.google.android.material.floatingactionbutton.C4900d.AbstractC4910j
        /* renamed from: b */
        public void mo10429b() {
            this.f18848a.mo10501a(FloatingActionButton.this);
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.FloatingActionButton$b */
    /* loaded from: classes.dex */
    public static abstract class AbstractC4891b {
        /* renamed from: a */
        public void mo10501a(FloatingActionButton floatingActionButton) {
        }

        /* renamed from: b */
        public void mo10500b(FloatingActionButton floatingActionButton) {
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.FloatingActionButton$c */
    /* loaded from: classes.dex */
    public class C4892c implements AbstractC2622b {
        C4892c() {
            FloatingActionButton.this = r1;
        }

        @Override // p063c.p120j.p121a.p168b.p181x.AbstractC2622b
        /* renamed from: a */
        public void mo10499a(int i, int i2, int i3, int i4) {
            FloatingActionButton.this.f18840n.set(i, i2, i3, i4);
            FloatingActionButton floatingActionButton = FloatingActionButton.this;
            floatingActionButton.setPadding(i + floatingActionButton.f18837k, i2 + FloatingActionButton.this.f18837k, i3 + FloatingActionButton.this.f18837k, i4 + FloatingActionButton.this.f18837k);
        }

        @Override // p063c.p120j.p121a.p168b.p181x.AbstractC2622b
        /* renamed from: b */
        public void mo10498b(Drawable drawable) {
            if (drawable != null) {
                FloatingActionButton.super.setBackgroundDrawable(drawable);
            }
        }

        @Override // p063c.p120j.p121a.p168b.p181x.AbstractC2622b
        /* renamed from: c */
        public boolean mo10497c() {
            return FloatingActionButton.this.f18839m;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.floatingactionbutton.FloatingActionButton$d */
    /* loaded from: classes.dex */
    public class C4893d<T extends FloatingActionButton> implements C4900d.AbstractC4909i {

        /* renamed from: a */
        private final AbstractC2594k<T> f18851a;

        C4893d(AbstractC2594k<T> abstractC2594k) {
            FloatingActionButton.this = r1;
            this.f18851a = abstractC2594k;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.material.floatingactionbutton.C4900d.AbstractC4909i
        /* renamed from: a */
        public void mo10432a() {
            this.f18851a.mo11239b(FloatingActionButton.this);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.material.floatingactionbutton.C4900d.AbstractC4909i
        /* renamed from: b */
        public void mo10431b() {
            this.f18851a.mo11240a(FloatingActionButton.this);
        }

        public boolean equals(Object obj) {
            return (obj instanceof C4893d) && ((C4893d) obj).f18851a.equals(this.f18851a);
        }

        public int hashCode() {
            return this.f18851a.hashCode();
        }
    }

    public FloatingActionButton(Context context) {
        this(context, null);
    }

    public FloatingActionButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2573b.f10946x);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public FloatingActionButton(Context context, AttributeSet attributeSet, int i) {
        super(C5108a.m9536c(context, attributeSet, i, r6), attributeSet, i);
        int i2 = f18828b;
        this.f18840n = new Rect();
        this.f18841o = new Rect();
        Context context2 = getContext();
        TypedArray m10214h = C4956n.m10214h(context2, attributeSet, C2583l.f11265F2, i, i2, new int[0]);
        this.f18829c = C2611c.m17653a(context2, m10214h, C2583l.f11285H2);
        this.f18830d = C4962s.m10196i(m10214h.getInt(C2583l.f11295I2, -1), null);
        this.f18833g = C2611c.m17653a(context2, m10214h, C2583l.f11395S2);
        this.f18835i = m10214h.getInt(C2583l.f11345N2, -1);
        this.f18836j = m10214h.getDimensionPixelSize(C2583l.f11335M2, 0);
        this.f18834h = m10214h.getDimensionPixelSize(C2583l.f11305J2, 0);
        float dimension = m10214h.getDimension(C2583l.f11315K2, 0.0f);
        float dimension2 = m10214h.getDimension(C2583l.f11365P2, 0.0f);
        float dimension3 = m10214h.getDimension(C2583l.f11385R2, 0.0f);
        this.f18839m = m10214h.getBoolean(C2583l.f11415U2, false);
        int dimensionPixelSize = getResources().getDimensionPixelSize(C2575d.f10994b0);
        this.f18838l = m10214h.getDimensionPixelSize(C2583l.f11375Q2, 0);
        C2591h m17764c = C2591h.m17764c(context2, m10214h, C2583l.f11405T2);
        C2591h m17764c2 = C2591h.m17764c(context2, m10214h, C2583l.f11355O2);
        C2638m m17495m = C2638m.m17536g(context2, attributeSet, i, i2, C2638m.f11937a).m17495m();
        boolean z = m10214h.getBoolean(C2583l.f11325L2, false);
        setEnabled(m10214h.getBoolean(C2583l.f11275G2, true));
        m10214h.recycle();
        C0247i c0247i = new C0247i(this);
        this.f18842p = c0247i;
        c0247i.m26714f(attributeSet, i);
        this.f18843q = new C2606b(this);
        getImpl().m10465X(m17495m);
        getImpl().mo10414x(this.f18829c, this.f18830d, this.f18833g, this.f18834h);
        getImpl().m10468T(dimensionPixelSize);
        getImpl().m10474N(dimension);
        getImpl().m10471Q(dimension2);
        getImpl().m10467U(dimension3);
        getImpl().m10469S(this.f18838l);
        getImpl().m10464Y(m17764c);
        getImpl().m10472P(m17764c2);
        getImpl().m10473O(z);
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    /* renamed from: g */
    private C4900d m10528g() {
        return Build.VERSION.SDK_INT >= 21 ? new C4913e(this, new C4892c()) : new C4900d(this, new C4892c());
    }

    private C4900d getImpl() {
        if (this.f18844r == null) {
            this.f18844r = m10528g();
        }
        return this.f18844r;
    }

    /* renamed from: j */
    private int m10524j(int i) {
        int i2 = this.f18836j;
        if (i2 != 0) {
            return i2;
        }
        Resources resources = getResources();
        if (i != -1) {
            return resources.getDimensionPixelSize(i != 1 ? C2575d.f11013l : C2575d.f11011k);
        }
        return Math.max(resources.getConfiguration().screenWidthDp, resources.getConfiguration().screenHeightDp) < 470 ? m10524j(1) : m10524j(0);
    }

    /* renamed from: o */
    private void m10519o(Rect rect) {
        int i = rect.left;
        Rect rect2 = this.f18840n;
        rect.left = i + rect2.left;
        rect.top += rect2.top;
        rect.right -= rect2.right;
        rect.bottom -= rect2.bottom;
    }

    /* renamed from: p */
    private void m10518p() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        ColorStateList colorStateList = this.f18831e;
        if (colorStateList == null) {
            C0485a.m25587c(drawable);
            return;
        }
        int colorForState = colorStateList.getColorForState(getDrawableState(), 0);
        PorterDuff.Mode mode = this.f18832f;
        if (mode == null) {
            mode = PorterDuff.Mode.SRC_IN;
        }
        drawable.mutate().setColorFilter(C0240g.m26768e(colorForState, mode));
    }

    /* renamed from: q */
    private static int m10517q(int i, int i2) {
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
    private C4900d.AbstractC4910j m10511t(AbstractC4891b abstractC4891b) {
        if (abstractC4891b == null) {
            return null;
        }
        return new C4890a(abstractC4891b);
    }

    /* renamed from: d */
    public void m10531d(Animator.AnimatorListener animatorListener) {
        getImpl().m10457d(animatorListener);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        getImpl().mo10425E(getDrawableState());
    }

    /* renamed from: e */
    public void m10530e(Animator.AnimatorListener animatorListener) {
        getImpl().m10456e(animatorListener);
    }

    /* renamed from: f */
    public void m10529f(AbstractC2594k<? extends FloatingActionButton> abstractC2594k) {
        getImpl().m10454f(new C4893d(abstractC2594k));
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return this.f18829c;
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return this.f18830d;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0421b
    /* renamed from: getBehavior */
    public CoordinatorLayout.AbstractC0422c<FloatingActionButton> mo27667getBehavior() {
        return new Behavior();
    }

    public float getCompatElevation() {
        return getImpl().mo10416n();
    }

    /* renamed from: getCompatHoveredFocusedTranslationZ */
    public float m10527x95210a9d() {
        return getImpl().m10442q();
    }

    public float getCompatPressedTranslationZ() {
        return getImpl().m10440t();
    }

    public Drawable getContentBackground() {
        return getImpl().m10447k();
    }

    public int getCustomSize() {
        return this.f18836j;
    }

    public int getExpandedComponentIdHint() {
        return this.f18843q.m17669b();
    }

    public C2591h getHideMotionSpec() {
        return getImpl().m10443p();
    }

    @Deprecated
    public int getRippleColor() {
        ColorStateList colorStateList = this.f18833g;
        if (colorStateList != null) {
            return colorStateList.getDefaultColor();
        }
        return 0;
    }

    public ColorStateList getRippleColorStateList() {
        return this.f18833g;
    }

    public C2638m getShapeAppearanceModel() {
        return (C2638m) C1089h.m22896c(getImpl().m10439u());
    }

    public C2591h getShowMotionSpec() {
        return getImpl().m10438v();
    }

    public int getSize() {
        return this.f18835i;
    }

    public int getSizeDimension() {
        return m10524j(this.f18835i);
    }

    @Override // p006b.p028g.p038l.AbstractC1156u
    public ColorStateList getSupportBackgroundTintList() {
        return getBackgroundTintList();
    }

    @Override // p006b.p028g.p038l.AbstractC1156u
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return getBackgroundTintMode();
    }

    @Override // androidx.core.widget.AbstractC0511l
    public ColorStateList getSupportImageTintList() {
        return this.f18831e;
    }

    @Override // androidx.core.widget.AbstractC0511l
    public PorterDuff.Mode getSupportImageTintMode() {
        return this.f18832f;
    }

    public boolean getUseCompatPadding() {
        return this.f18839m;
    }

    @Deprecated
    /* renamed from: h */
    public boolean m10526h(Rect rect) {
        if (C1158w.m22610S(this)) {
            rect.set(0, 0, getWidth(), getHeight());
            m10519o(rect);
            return true;
        }
        return false;
    }

    /* renamed from: i */
    public void m10525i(Rect rect) {
        rect.set(0, 0, getMeasuredWidth(), getMeasuredHeight());
        m10519o(rect);
    }

    @Override // p063c.p120j.p121a.p168b.p177t.AbstractC2605a
    public boolean isExpanded() {
        return this.f18843q.m17668c();
    }

    @Override // android.widget.ImageView, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        getImpl().mo10427A();
    }

    /* renamed from: k */
    public void m10523k(AbstractC4891b abstractC4891b) {
        m10522l(abstractC4891b, true);
    }

    /* renamed from: l */
    void m10522l(AbstractC4891b abstractC4891b, boolean z) {
        getImpl().m10437w(m10511t(abstractC4891b), z);
    }

    /* renamed from: m */
    public boolean m10521m() {
        return getImpl().m10436y();
    }

    /* renamed from: n */
    public boolean m10520n() {
        return getImpl().m10435z();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        getImpl().m10482B();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getImpl().m10481D();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i, int i2) {
        int sizeDimension = getSizeDimension();
        this.f18837k = (sizeDimension - this.f18838l) / 2;
        getImpl().m10453f0();
        int min = Math.min(m10517q(sizeDimension, i), m10517q(sizeDimension, i2));
        Rect rect = this.f18840n;
        setMeasuredDimension(rect.left + min + rect.right, min + rect.top + rect.bottom);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C2655a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C2655a c2655a = (C2655a) parcelable;
        super.onRestoreInstanceState(c2655a.m22495n());
        this.f18843q.m17667d((Bundle) C1089h.m22896c(c2655a.f12007c.get("expandableWidgetHelper")));
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Parcelable onSaveInstanceState = super.onSaveInstanceState();
        if (onSaveInstanceState == null) {
            onSaveInstanceState = new Bundle();
        }
        C2655a c2655a = new C2655a(onSaveInstanceState);
        c2655a.f12007c.put("expandableWidgetHelper", this.f18843q.m17666e());
        return c2655a;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || !m10526h(this.f18841o) || this.f18841o.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    /* renamed from: r */
    public void m10516r(AbstractC4891b abstractC4891b) {
        m10515s(abstractC4891b, true);
    }

    /* renamed from: s */
    void m10515s(AbstractC4891b abstractC4891b, boolean z) {
        getImpl().m10458c0(m10511t(abstractC4891b), z);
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
        if (this.f18829c != colorStateList) {
            this.f18829c = colorStateList;
            getImpl().m10476L(colorStateList);
        }
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        if (this.f18830d != mode) {
            this.f18830d = mode;
            getImpl().m10475M(mode);
        }
    }

    public void setCompatElevation(float f) {
        getImpl().m10474N(f);
    }

    public void setCompatElevationResource(int i) {
        setCompatElevation(getResources().getDimension(i));
    }

    /* renamed from: setCompatHoveredFocusedTranslationZ */
    public void m10514x674a07a9(float f) {
        getImpl().m10471Q(f);
    }

    /* renamed from: setCompatHoveredFocusedTranslationZResource */
    public void m10513x2d0676d7(int i) {
        m10514x674a07a9(getResources().getDimension(i));
    }

    public void setCompatPressedTranslationZ(float f) {
        getImpl().m10467U(f);
    }

    /* renamed from: setCompatPressedTranslationZResource */
    public void m10512x3ce61915(int i) {
        setCompatPressedTranslationZ(getResources().getDimension(i));
    }

    public void setCustomSize(int i) {
        if (i >= 0) {
            if (i == this.f18836j) {
                return;
            }
            this.f18836j = i;
            requestLayout();
            return;
        }
        throw new IllegalArgumentException("Custom size must be non-negative");
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        getImpl().m10451g0(f);
    }

    public void setEnsureMinTouchTargetSize(boolean z) {
        if (z != getImpl().m10444o()) {
            getImpl().m10473O(z);
            requestLayout();
        }
    }

    public void setExpandedComponentIdHint(int i) {
        this.f18843q.m17665f(i);
    }

    public void setHideMotionSpec(C2591h c2591h) {
        getImpl().m10472P(c2591h);
    }

    public void setHideMotionSpecResource(int i) {
        setHideMotionSpec(C2591h.m17763d(getContext(), i));
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (getDrawable() != drawable) {
            super.setImageDrawable(drawable);
            getImpl().m10455e0();
            if (this.f18831e == null) {
                return;
            }
            m10518p();
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        this.f18842p.m26713g(i);
        m10518p();
    }

    public void setRippleColor(int i) {
        setRippleColor(ColorStateList.valueOf(i));
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (this.f18833g != colorStateList) {
            this.f18833g = colorStateList;
            getImpl().mo10422V(this.f18833g);
        }
    }

    @Override // android.view.View
    public void setScaleX(float f) {
        super.setScaleX(f);
        getImpl().m10478I();
    }

    @Override // android.view.View
    public void setScaleY(float f) {
        super.setScaleY(f);
        getImpl().m10478I();
    }

    public void setShadowPaddingEnabled(boolean z) {
        getImpl().m10466W(z);
    }

    @Override // p063c.p120j.p121a.p168b.p182y.AbstractC2654p
    public void setShapeAppearanceModel(C2638m c2638m) {
        getImpl().m10465X(c2638m);
    }

    public void setShowMotionSpec(C2591h c2591h) {
        getImpl().m10464Y(c2591h);
    }

    public void setShowMotionSpecResource(int i) {
        setShowMotionSpec(C2591h.m17763d(getContext(), i));
    }

    public void setSize(int i) {
        this.f18836j = 0;
        if (i != this.f18835i) {
            this.f18835i = i;
            requestLayout();
        }
    }

    @Override // p006b.p028g.p038l.AbstractC1156u
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        setBackgroundTintList(colorStateList);
    }

    @Override // p006b.p028g.p038l.AbstractC1156u
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        setBackgroundTintMode(mode);
    }

    @Override // androidx.core.widget.AbstractC0511l
    public void setSupportImageTintList(ColorStateList colorStateList) {
        if (this.f18831e != colorStateList) {
            this.f18831e = colorStateList;
            m10518p();
        }
    }

    @Override // androidx.core.widget.AbstractC0511l
    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        if (this.f18832f != mode) {
            this.f18832f = mode;
            m10518p();
        }
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        super.setTranslationX(f);
        getImpl().m10477J();
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        getImpl().m10477J();
    }

    @Override // android.view.View
    public void setTranslationZ(float f) {
        super.setTranslationZ(f);
        getImpl().m10477J();
    }

    public void setUseCompatPadding(boolean z) {
        if (this.f18839m != z) {
            this.f18839m = z;
            getImpl().mo10426C();
        }
    }

    @Override // com.google.android.material.internal.VisibilityAwareImageButton, android.widget.ImageView, android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
    }
}
