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
import com.google.android.material.floatingactionbutton.C4827d;
import com.google.android.material.internal.C4853c;
import com.google.android.material.internal.C4883n;
import com.google.android.material.internal.C4889s;
import com.google.android.material.internal.VisibilityAwareImageButton;
import com.google.android.material.theme.p325a.C5035a;
import java.util.List;
import p006b.p028g.p037k.C1081h;
import p006b.p028g.p038l.AbstractC1148u;
import p006b.p028g.p038l.C1150w;
import p063c.p118i.p119a.p166b.C2549b;
import p063c.p118i.p119a.p166b.C2551d;
import p063c.p118i.p119a.p166b.C2558k;
import p063c.p118i.p119a.p166b.C2559l;
import p063c.p118i.p119a.p166b.p168m.AbstractC2570k;
import p063c.p118i.p119a.p166b.p168m.C2567h;
import p063c.p118i.p119a.p166b.p175t.AbstractC2581a;
import p063c.p118i.p119a.p166b.p175t.C2582b;
import p063c.p118i.p119a.p166b.p177v.C2587c;
import p063c.p118i.p119a.p166b.p179x.AbstractC2598b;
import p063c.p118i.p119a.p166b.p180y.AbstractC2630p;
import p063c.p118i.p119a.p166b.p180y.C2614m;
import p063c.p118i.p119a.p166b.p181z.C2631a;

/* loaded from: classes.dex */
public class FloatingActionButton extends VisibilityAwareImageButton implements AbstractC1148u, AbstractC0511l, AbstractC2581a, AbstractC2630p, CoordinatorLayout.AbstractC0421b {

    /* renamed from: b */
    private static final int f18655b = C2558k.f11164l;

    /* renamed from: c */
    private ColorStateList f18656c;

    /* renamed from: d */
    private PorterDuff.Mode f18657d;

    /* renamed from: e */
    private ColorStateList f18658e;

    /* renamed from: f */
    private PorterDuff.Mode f18659f;

    /* renamed from: g */
    private ColorStateList f18660g;

    /* renamed from: h */
    private int f18661h;

    /* renamed from: i */
    private int f18662i;

    /* renamed from: j */
    private int f18663j;

    /* renamed from: k */
    private int f18664k;

    /* renamed from: l */
    private int f18665l;

    /* renamed from: m */
    boolean f18666m;

    /* renamed from: n */
    final Rect f18667n;

    /* renamed from: o */
    private final Rect f18668o;

    /* renamed from: p */
    private final C0247i f18669p;

    /* renamed from: q */
    private final C2582b f18670q;

    /* renamed from: r */
    private C4827d f18671r;

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public static class BaseBehavior<T extends FloatingActionButton> extends CoordinatorLayout.AbstractC0422c<T> {

        /* renamed from: a */
        private Rect f18672a;

        /* renamed from: b */
        private AbstractC4818b f18673b;

        /* renamed from: c */
        private boolean f18674c;

        public BaseBehavior() {
            this.f18674c = true;
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2559l.f11397V2);
            this.f18674c = obtainStyledAttributes.getBoolean(C2559l.f11407W2, true);
            obtainStyledAttributes.recycle();
        }

        /* renamed from: F */
        private static boolean m9600F(View view) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.C0425f) {
                return ((CoordinatorLayout.C0425f) layoutParams).m24767f() instanceof BottomSheetBehavior;
            }
            return false;
        }

        /* renamed from: G */
        private void m9599G(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton) {
            Rect rect = floatingActionButton.f18667n;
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
                C1150w.m21558Y(floatingActionButton, i);
            }
            if (i2 == 0) {
                return;
            }
            C1150w.m21559X(floatingActionButton, i2);
        }

        /* renamed from: J */
        private boolean m9598J(View view, FloatingActionButton floatingActionButton) {
            return this.f18674c && ((CoordinatorLayout.C0425f) floatingActionButton.getLayoutParams()).m24768e() == view.getId() && floatingActionButton.getUserSetVisibility() == 0;
        }

        /* renamed from: K */
        private boolean m9597K(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, FloatingActionButton floatingActionButton) {
            if (!m9598J(appBarLayout, floatingActionButton)) {
                return false;
            }
            if (this.f18672a == null) {
                this.f18672a = new Rect();
            }
            Rect rect = this.f18672a;
            C4853c.m9401a(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.m10521xbdc95208()) {
                floatingActionButton.m9612l(this.f18673b, false);
                return true;
            }
            floatingActionButton.m9605s(this.f18673b, false);
            return true;
        }

        /* renamed from: L */
        private boolean m9596L(View view, FloatingActionButton floatingActionButton) {
            if (!m9598J(view, floatingActionButton)) {
                return false;
            }
            if (view.getTop() < (floatingActionButton.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.C0425f) floatingActionButton.getLayoutParams())).topMargin) {
                floatingActionButton.m9612l(this.f18673b, false);
                return true;
            }
            floatingActionButton.m9605s(this.f18673b, false);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
        /* renamed from: E */
        public boolean mo9595b(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, Rect rect) {
            Rect rect2 = floatingActionButton.f18667n;
            rect.set(floatingActionButton.getLeft() + rect2.left, floatingActionButton.getTop() + rect2.top, floatingActionButton.getRight() - rect2.right, floatingActionButton.getBottom() - rect2.bottom);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
        /* renamed from: H */
        public boolean mo8515h(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, View view) {
            if (view instanceof AppBarLayout) {
                m9597K(coordinatorLayout, (AppBarLayout) view, floatingActionButton);
                return false;
            } else if (!m9600F(view)) {
                return false;
            } else {
                m9596L(view, floatingActionButton);
                return false;
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
        /* renamed from: I */
        public boolean mo8514l(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, int i) {
            List<View> m24789v = coordinatorLayout.m24789v(floatingActionButton);
            int size = m24789v.size();
            for (int i2 = 0; i2 < size; i2++) {
                View view = m24789v.get(i2);
                if (!(view instanceof AppBarLayout)) {
                    if (m9600F(view) && m9596L(view, floatingActionButton)) {
                        break;
                    }
                } else if (m9597K(coordinatorLayout, (AppBarLayout) view, floatingActionButton)) {
                    break;
                }
            }
            coordinatorLayout.m24816M(floatingActionButton, i);
            m9599G(coordinatorLayout, floatingActionButton);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
        /* renamed from: g */
        public void mo8491g(CoordinatorLayout.C0425f c0425f) {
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
        public /* bridge */ /* synthetic */ boolean mo9594E(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, Rect rect) {
            return super.mo9595b(coordinatorLayout, floatingActionButton, rect);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        /* renamed from: H */
        public /* bridge */ /* synthetic */ boolean mo9593H(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, View view) {
            return super.mo8515h(coordinatorLayout, floatingActionButton, view);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        /* renamed from: I */
        public /* bridge */ /* synthetic */ boolean mo9592I(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, int i) {
            return super.mo8514l(coordinatorLayout, floatingActionButton, i);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0422c
        /* renamed from: g */
        public /* bridge */ /* synthetic */ void mo8491g(CoordinatorLayout.C0425f c0425f) {
            super.mo8491g(c0425f);
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.FloatingActionButton$a */
    /* loaded from: classes.dex */
    public class C4817a implements C4827d.AbstractC4837j {

        /* renamed from: a */
        final /* synthetic */ AbstractC4818b f18675a;

        C4817a(AbstractC4818b abstractC4818b) {
            FloatingActionButton.this = r1;
            this.f18675a = abstractC4818b;
        }

        @Override // com.google.android.material.floatingactionbutton.C4827d.AbstractC4837j
        /* renamed from: a */
        public void mo9520a() {
            this.f18675a.mo9590b(FloatingActionButton.this);
        }

        @Override // com.google.android.material.floatingactionbutton.C4827d.AbstractC4837j
        /* renamed from: b */
        public void mo9519b() {
            this.f18675a.mo9591a(FloatingActionButton.this);
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.FloatingActionButton$b */
    /* loaded from: classes.dex */
    public static abstract class AbstractC4818b {
        /* renamed from: a */
        public void mo9591a(FloatingActionButton floatingActionButton) {
        }

        /* renamed from: b */
        public void mo9590b(FloatingActionButton floatingActionButton) {
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.FloatingActionButton$c */
    /* loaded from: classes.dex */
    public class C4819c implements AbstractC2598b {
        C4819c() {
            FloatingActionButton.this = r1;
        }

        @Override // p063c.p118i.p119a.p166b.p179x.AbstractC2598b
        /* renamed from: a */
        public void mo9589a(int i, int i2, int i3, int i4) {
            FloatingActionButton.this.f18667n.set(i, i2, i3, i4);
            FloatingActionButton floatingActionButton = FloatingActionButton.this;
            floatingActionButton.setPadding(i + floatingActionButton.f18664k, i2 + FloatingActionButton.this.f18664k, i3 + FloatingActionButton.this.f18664k, i4 + FloatingActionButton.this.f18664k);
        }

        @Override // p063c.p118i.p119a.p166b.p179x.AbstractC2598b
        /* renamed from: b */
        public void mo9588b(Drawable drawable) {
            if (drawable != null) {
                FloatingActionButton.super.setBackgroundDrawable(drawable);
            }
        }

        @Override // p063c.p118i.p119a.p166b.p179x.AbstractC2598b
        /* renamed from: c */
        public boolean mo9587c() {
            return FloatingActionButton.this.f18666m;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.floatingactionbutton.FloatingActionButton$d */
    /* loaded from: classes.dex */
    public class C4820d<T extends FloatingActionButton> implements C4827d.AbstractC4836i {

        /* renamed from: a */
        private final AbstractC2570k<T> f18678a;

        C4820d(AbstractC2570k<T> abstractC2570k) {
            FloatingActionButton.this = r1;
            this.f18678a = abstractC2570k;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.material.floatingactionbutton.C4827d.AbstractC4836i
        /* renamed from: a */
        public void mo9522a() {
            this.f18678a.mo10329b(FloatingActionButton.this);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.material.floatingactionbutton.C4827d.AbstractC4836i
        /* renamed from: b */
        public void mo9521b() {
            this.f18678a.mo10330a(FloatingActionButton.this);
        }

        public boolean equals(Object obj) {
            return (obj instanceof C4820d) && ((C4820d) obj).f18678a.equals(this.f18678a);
        }

        public int hashCode() {
            return this.f18678a.hashCode();
        }
    }

    public FloatingActionButton(Context context) {
        this(context, null);
    }

    public FloatingActionButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2549b.f10918x);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public FloatingActionButton(Context context, AttributeSet attributeSet, int i) {
        super(C5035a.m8626c(context, attributeSet, i, r6), attributeSet, i);
        int i2 = f18655b;
        this.f18667n = new Rect();
        this.f18668o = new Rect();
        Context context2 = getContext();
        TypedArray m9304h = C4883n.m9304h(context2, attributeSet, C2559l.f11237F2, i, i2, new int[0]);
        this.f18656c = C2587c.m16646a(context2, m9304h, C2559l.f11257H2);
        this.f18657d = C4889s.m9286i(m9304h.getInt(C2559l.f11267I2, -1), null);
        this.f18660g = C2587c.m16646a(context2, m9304h, C2559l.f11367S2);
        this.f18662i = m9304h.getInt(C2559l.f11317N2, -1);
        this.f18663j = m9304h.getDimensionPixelSize(C2559l.f11307M2, 0);
        this.f18661h = m9304h.getDimensionPixelSize(C2559l.f11277J2, 0);
        float dimension = m9304h.getDimension(C2559l.f11287K2, 0.0f);
        float dimension2 = m9304h.getDimension(C2559l.f11337P2, 0.0f);
        float dimension3 = m9304h.getDimension(C2559l.f11357R2, 0.0f);
        this.f18666m = m9304h.getBoolean(C2559l.f11387U2, false);
        int dimensionPixelSize = getResources().getDimensionPixelSize(C2551d.f10966b0);
        this.f18665l = m9304h.getDimensionPixelSize(C2559l.f11347Q2, 0);
        C2567h m16757c = C2567h.m16757c(context2, m9304h, C2559l.f11377T2);
        C2567h m16757c2 = C2567h.m16757c(context2, m9304h, C2559l.f11327O2);
        C2614m m16488m = C2614m.m16529g(context2, attributeSet, i, i2, C2614m.f11909a).m16488m();
        boolean z = m9304h.getBoolean(C2559l.f11297L2, false);
        setEnabled(m9304h.getBoolean(C2559l.f11247G2, true));
        m9304h.recycle();
        C0247i c0247i = new C0247i(this);
        this.f18669p = c0247i;
        c0247i.m25679f(attributeSet, i);
        this.f18670q = new C2582b(this);
        getImpl().m9555X(m16488m);
        getImpl().mo9504x(this.f18656c, this.f18657d, this.f18660g, this.f18661h);
        getImpl().m9558T(dimensionPixelSize);
        getImpl().m9564N(dimension);
        getImpl().m9561Q(dimension2);
        getImpl().m9557U(dimension3);
        getImpl().m9559S(this.f18665l);
        getImpl().m9554Y(m16757c);
        getImpl().m9562P(m16757c2);
        getImpl().m9563O(z);
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    /* renamed from: g */
    private C4827d m9618g() {
        return Build.VERSION.SDK_INT >= 21 ? new C4840e(this, new C4819c()) : new C4827d(this, new C4819c());
    }

    private C4827d getImpl() {
        if (this.f18671r == null) {
            this.f18671r = m9618g();
        }
        return this.f18671r;
    }

    /* renamed from: j */
    private int m9614j(int i) {
        int i2 = this.f18663j;
        if (i2 != 0) {
            return i2;
        }
        Resources resources = getResources();
        if (i != -1) {
            return resources.getDimensionPixelSize(i != 1 ? C2551d.f10985l : C2551d.f10983k);
        }
        return Math.max(resources.getConfiguration().screenWidthDp, resources.getConfiguration().screenHeightDp) < 470 ? m9614j(1) : m9614j(0);
    }

    /* renamed from: o */
    private void m9609o(Rect rect) {
        int i = rect.left;
        Rect rect2 = this.f18667n;
        rect.left = i + rect2.left;
        rect.top += rect2.top;
        rect.right -= rect2.right;
        rect.bottom -= rect2.bottom;
    }

    /* renamed from: p */
    private void m9608p() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        ColorStateList colorStateList = this.f18658e;
        if (colorStateList == null) {
            C0485a.m24552c(drawable);
            return;
        }
        int colorForState = colorStateList.getColorForState(getDrawableState(), 0);
        PorterDuff.Mode mode = this.f18659f;
        if (mode == null) {
            mode = PorterDuff.Mode.SRC_IN;
        }
        drawable.mutate().setColorFilter(C0240g.m25733e(colorForState, mode));
    }

    /* renamed from: q */
    private static int m9607q(int i, int i2) {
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
    private C4827d.AbstractC4837j m9601t(AbstractC4818b abstractC4818b) {
        if (abstractC4818b == null) {
            return null;
        }
        return new C4817a(abstractC4818b);
    }

    /* renamed from: d */
    public void m9621d(Animator.AnimatorListener animatorListener) {
        getImpl().m9547d(animatorListener);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        getImpl().mo9515E(getDrawableState());
    }

    /* renamed from: e */
    public void m9620e(Animator.AnimatorListener animatorListener) {
        getImpl().m9546e(animatorListener);
    }

    /* renamed from: f */
    public void m9619f(AbstractC2570k<? extends FloatingActionButton> abstractC2570k) {
        getImpl().m9544f(new C4820d(abstractC2570k));
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return this.f18656c;
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return this.f18657d;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0421b
    /* renamed from: getBehavior */
    public CoordinatorLayout.AbstractC0422c<FloatingActionButton> mo26632getBehavior() {
        return new Behavior();
    }

    public float getCompatElevation() {
        return getImpl().mo9506n();
    }

    /* renamed from: getCompatHoveredFocusedTranslationZ */
    public float m9617x95210a9d() {
        return getImpl().m9532q();
    }

    public float getCompatPressedTranslationZ() {
        return getImpl().m9530t();
    }

    public Drawable getContentBackground() {
        return getImpl().m9537k();
    }

    public int getCustomSize() {
        return this.f18663j;
    }

    public int getExpandedComponentIdHint() {
        return this.f18670q.m16662b();
    }

    public C2567h getHideMotionSpec() {
        return getImpl().m9533p();
    }

    @Deprecated
    public int getRippleColor() {
        ColorStateList colorStateList = this.f18660g;
        if (colorStateList != null) {
            return colorStateList.getDefaultColor();
        }
        return 0;
    }

    public ColorStateList getRippleColorStateList() {
        return this.f18660g;
    }

    public C2614m getShapeAppearanceModel() {
        return (C2614m) C1081h.m21851c(getImpl().m9529u());
    }

    public C2567h getShowMotionSpec() {
        return getImpl().m9528v();
    }

    public int getSize() {
        return this.f18662i;
    }

    public int getSizeDimension() {
        return m9614j(this.f18662i);
    }

    @Override // p006b.p028g.p038l.AbstractC1148u
    public ColorStateList getSupportBackgroundTintList() {
        return getBackgroundTintList();
    }

    @Override // p006b.p028g.p038l.AbstractC1148u
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return getBackgroundTintMode();
    }

    @Override // androidx.core.widget.AbstractC0511l
    public ColorStateList getSupportImageTintList() {
        return this.f18658e;
    }

    @Override // androidx.core.widget.AbstractC0511l
    public PorterDuff.Mode getSupportImageTintMode() {
        return this.f18659f;
    }

    public boolean getUseCompatPadding() {
        return this.f18666m;
    }

    @Deprecated
    /* renamed from: h */
    public boolean m9616h(Rect rect) {
        if (C1150w.m21565S(this)) {
            rect.set(0, 0, getWidth(), getHeight());
            m9609o(rect);
            return true;
        }
        return false;
    }

    /* renamed from: i */
    public void m9615i(Rect rect) {
        rect.set(0, 0, getMeasuredWidth(), getMeasuredHeight());
        m9609o(rect);
    }

    @Override // p063c.p118i.p119a.p166b.p175t.AbstractC2581a
    public boolean isExpanded() {
        return this.f18670q.m16661c();
    }

    @Override // android.widget.ImageView, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        getImpl().mo9517A();
    }

    /* renamed from: k */
    public void m9613k(AbstractC4818b abstractC4818b) {
        m9612l(abstractC4818b, true);
    }

    /* renamed from: l */
    void m9612l(AbstractC4818b abstractC4818b, boolean z) {
        getImpl().m9527w(m9601t(abstractC4818b), z);
    }

    /* renamed from: m */
    public boolean m9611m() {
        return getImpl().m9526y();
    }

    /* renamed from: n */
    public boolean m9610n() {
        return getImpl().m9525z();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        getImpl().m9572B();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getImpl().m9571D();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i, int i2) {
        int sizeDimension = getSizeDimension();
        this.f18664k = (sizeDimension - this.f18665l) / 2;
        getImpl().m9543f0();
        int min = Math.min(m9607q(sizeDimension, i), m9607q(sizeDimension, i2));
        Rect rect = this.f18667n;
        setMeasuredDimension(rect.left + min + rect.right, min + rect.top + rect.bottom);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C2631a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C2631a c2631a = (C2631a) parcelable;
        super.onRestoreInstanceState(c2631a.m21450l());
        this.f18670q.m16660d((Bundle) C1081h.m21851c(c2631a.f11979c.get("expandableWidgetHelper")));
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Parcelable onSaveInstanceState = super.onSaveInstanceState();
        if (onSaveInstanceState == null) {
            onSaveInstanceState = new Bundle();
        }
        C2631a c2631a = new C2631a(onSaveInstanceState);
        c2631a.f11979c.put("expandableWidgetHelper", this.f18670q.m16659e());
        return c2631a;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || !m9616h(this.f18668o) || this.f18668o.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    /* renamed from: r */
    public void m9606r(AbstractC4818b abstractC4818b) {
        m9605s(abstractC4818b, true);
    }

    /* renamed from: s */
    void m9605s(AbstractC4818b abstractC4818b, boolean z) {
        getImpl().m9548c0(m9601t(abstractC4818b), z);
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
        if (this.f18656c != colorStateList) {
            this.f18656c = colorStateList;
            getImpl().m9566L(colorStateList);
        }
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        if (this.f18657d != mode) {
            this.f18657d = mode;
            getImpl().m9565M(mode);
        }
    }

    public void setCompatElevation(float f) {
        getImpl().m9564N(f);
    }

    public void setCompatElevationResource(int i) {
        setCompatElevation(getResources().getDimension(i));
    }

    /* renamed from: setCompatHoveredFocusedTranslationZ */
    public void m9604x674a07a9(float f) {
        getImpl().m9561Q(f);
    }

    /* renamed from: setCompatHoveredFocusedTranslationZResource */
    public void m9603x2d0676d7(int i) {
        m9604x674a07a9(getResources().getDimension(i));
    }

    public void setCompatPressedTranslationZ(float f) {
        getImpl().m9557U(f);
    }

    /* renamed from: setCompatPressedTranslationZResource */
    public void m9602x3ce61915(int i) {
        setCompatPressedTranslationZ(getResources().getDimension(i));
    }

    public void setCustomSize(int i) {
        if (i >= 0) {
            if (i == this.f18663j) {
                return;
            }
            this.f18663j = i;
            requestLayout();
            return;
        }
        throw new IllegalArgumentException("Custom size must be non-negative");
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        getImpl().m9541g0(f);
    }

    public void setEnsureMinTouchTargetSize(boolean z) {
        if (z != getImpl().m9534o()) {
            getImpl().m9563O(z);
            requestLayout();
        }
    }

    public void setExpandedComponentIdHint(int i) {
        this.f18670q.m16658f(i);
    }

    public void setHideMotionSpec(C2567h c2567h) {
        getImpl().m9562P(c2567h);
    }

    public void setHideMotionSpecResource(int i) {
        setHideMotionSpec(C2567h.m16756d(getContext(), i));
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (getDrawable() != drawable) {
            super.setImageDrawable(drawable);
            getImpl().m9545e0();
            if (this.f18658e == null) {
                return;
            }
            m9608p();
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        this.f18669p.m25678g(i);
        m9608p();
    }

    public void setRippleColor(int i) {
        setRippleColor(ColorStateList.valueOf(i));
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (this.f18660g != colorStateList) {
            this.f18660g = colorStateList;
            getImpl().mo9512V(this.f18660g);
        }
    }

    @Override // android.view.View
    public void setScaleX(float f) {
        super.setScaleX(f);
        getImpl().m9568I();
    }

    @Override // android.view.View
    public void setScaleY(float f) {
        super.setScaleY(f);
        getImpl().m9568I();
    }

    public void setShadowPaddingEnabled(boolean z) {
        getImpl().m9556W(z);
    }

    @Override // p063c.p118i.p119a.p166b.p180y.AbstractC2630p
    public void setShapeAppearanceModel(C2614m c2614m) {
        getImpl().m9555X(c2614m);
    }

    public void setShowMotionSpec(C2567h c2567h) {
        getImpl().m9554Y(c2567h);
    }

    public void setShowMotionSpecResource(int i) {
        setShowMotionSpec(C2567h.m16756d(getContext(), i));
    }

    public void setSize(int i) {
        this.f18663j = 0;
        if (i != this.f18662i) {
            this.f18662i = i;
            requestLayout();
        }
    }

    @Override // p006b.p028g.p038l.AbstractC1148u
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        setBackgroundTintList(colorStateList);
    }

    @Override // p006b.p028g.p038l.AbstractC1148u
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        setBackgroundTintMode(mode);
    }

    @Override // androidx.core.widget.AbstractC0511l
    public void setSupportImageTintList(ColorStateList colorStateList) {
        if (this.f18658e != colorStateList) {
            this.f18658e = colorStateList;
            m9608p();
        }
    }

    @Override // androidx.core.widget.AbstractC0511l
    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        if (this.f18659f != mode) {
            this.f18659f = mode;
            m9608p();
        }
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        super.setTranslationX(f);
        getImpl().m9567J();
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        getImpl().m9567J();
    }

    @Override // android.view.View
    public void setTranslationZ(float f) {
        super.setTranslationZ(f);
        getImpl().m9567J();
    }

    public void setUseCompatPadding(boolean z) {
        if (this.f18666m != z) {
            this.f18666m = z;
            getImpl().mo9516C();
        }
    }

    @Override // com.google.android.material.internal.VisibilityAwareImageButton, android.widget.ImageView, android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
    }
}
