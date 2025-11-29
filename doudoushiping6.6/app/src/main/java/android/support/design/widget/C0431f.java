package android.support.design.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0213ak;
import android.support.design.C0318R;
import android.support.p019v4.content.ContextCompat;
import android.support.p019v4.graphics.drawable.DrawableCompat;
import android.support.p019v4.view.ViewCompat;
import android.view.ViewTreeObserver;
import android.view.animation.Interpolator;

/* JADX INFO: Access modifiers changed from: package-private */
@AbstractC0213ak(m72229a = 14)
/* renamed from: android.support.design.widget.f */
/* loaded from: classes3.dex */
public class C0431f {

    /* renamed from: b */
    static final long f1543b = 100;

    /* renamed from: c */
    static final long f1544c = 100;

    /* renamed from: d */
    static final int f1545d = 0;

    /* renamed from: e */
    static final int f1546e = 1;

    /* renamed from: f */
    static final int f1547f = 2;

    /* renamed from: o */
    static final int f1548o = 200;

    /* renamed from: h */
    C0442h f1554h;

    /* renamed from: i */
    Drawable f1555i;

    /* renamed from: j */
    Drawable f1556j;

    /* renamed from: k */
    C0427b f1557k;

    /* renamed from: l */
    Drawable f1558l;

    /* renamed from: m */
    float f1559m;

    /* renamed from: n */
    float f1560n;

    /* renamed from: t */
    final VisibilityAwareImageButton f1561t;

    /* renamed from: u */
    final AbstractC0443i f1562u;

    /* renamed from: w */
    private float f1564w;

    /* renamed from: y */
    private ViewTreeObserver.OnPreDrawListener f1566y;

    /* renamed from: a */
    static final Interpolator f1542a = C0426a.f1476c;

    /* renamed from: p */
    static final int[] f1549p = {16842919, 16842910};

    /* renamed from: q */
    static final int[] f1550q = {16842908, 16842910};

    /* renamed from: r */
    static final int[] f1551r = {16842910};

    /* renamed from: s */
    static final int[] f1552s = new int[0];

    /* renamed from: g */
    int f1553g = 0;

    /* renamed from: x */
    private final Rect f1565x = new Rect();

    /* renamed from: v */
    private final C0448k f1563v = new C0448k();

    /* renamed from: android.support.design.widget.f$c */
    /* loaded from: classes3.dex */
    interface AbstractC0437c {
        /* renamed from: a */
        void mo71201a();

        /* renamed from: b */
        void mo71200b();
    }

    /* renamed from: b */
    void mo71191b(Rect rect) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void mo71190d() {
    }

    /* renamed from: h */
    boolean mo71189h() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0431f(VisibilityAwareImageButton visibilityAwareImageButton, AbstractC0443i iVar) {
        this.f1561t = visibilityAwareImageButton;
        this.f1562u = iVar;
        this.f1563v.m71144a(f1549p, m71216a(new C0436b()));
        this.f1563v.m71144a(f1550q, m71216a(new C0436b()));
        this.f1563v.m71144a(f1551r, m71216a(new C0438d()));
        this.f1563v.m71144a(f1552s, m71216a(new C0435a()));
        this.f1564w = this.f1561t.getRotation();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo71195a(ColorStateList colorStateList, PorterDuff.Mode mode, int i, int i2) {
        Drawable[] drawableArr;
        this.f1555i = DrawableCompat.wrap(m71207k());
        DrawableCompat.setTintList(this.f1555i, colorStateList);
        if (mode != null) {
            DrawableCompat.setTintMode(this.f1555i, mode);
        }
        this.f1556j = DrawableCompat.wrap(m71207k());
        DrawableCompat.setTintList(this.f1556j, m71214b(i));
        if (i2 > 0) {
            this.f1557k = m71220a(i2, colorStateList);
            drawableArr = new Drawable[]{this.f1557k, this.f1555i, this.f1556j};
        } else {
            this.f1557k = null;
            drawableArr = new Drawable[]{this.f1555i, this.f1556j};
        }
        this.f1558l = new LayerDrawable(drawableArr);
        Context context = this.f1561t.getContext();
        Drawable drawable = this.f1558l;
        float a = this.f1562u.mo71169a();
        float f = this.f1559m;
        this.f1554h = new C0442h(context, drawable, a, f, f + this.f1560n);
        this.f1554h.m71180a(false);
        this.f1562u.mo71167a(this.f1554h);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m71219a(ColorStateList colorStateList) {
        Drawable drawable = this.f1555i;
        if (drawable != null) {
            DrawableCompat.setTintList(drawable, colorStateList);
        }
        C0427b bVar = this.f1557k;
        if (bVar != null) {
            bVar.m71274a(colorStateList);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m71218a(PorterDuff.Mode mode) {
        Drawable drawable = this.f1555i;
        if (drawable != null) {
            DrawableCompat.setTintMode(drawable, mode);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo71196a(int i) {
        Drawable drawable = this.f1556j;
        if (drawable != null) {
            DrawableCompat.setTintList(drawable, m71214b(i));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m71221a(float f) {
        if (this.f1559m != f) {
            this.f1559m = f;
            mo71197a(f, this.f1560n);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public float mo71198a() {
        return this.f1559m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final void m71215b(float f) {
        if (this.f1560n != f) {
            this.f1560n = f;
            mo71197a(this.f1559m, f);
        }
    }

    /* renamed from: a */
    void mo71197a(float f, float f2) {
        C0442h hVar = this.f1554h;
        if (hVar != null) {
            hVar.m71184a(f, this.f1560n + f);
            m71211e();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo71193a(int[] iArr) {
        this.f1563v.m71145a(iArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void mo71192b() {
        this.f1563v.m71147a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m71217a(@AbstractC0209ag final AbstractC0437c cVar, final boolean z) {
        if (!m71205n()) {
            this.f1561t.animate().cancel();
            if (m71203p()) {
                this.f1553g = 1;
                this.f1561t.animate().scaleX(0.0f).scaleY(0.0f).alpha(0.0f).setDuration(200L).setInterpolator(C0426a.f1476c).setListener(new AnimatorListenerAdapter() { // from class: android.support.design.widget.f.1

                    /* renamed from: d */
                    private boolean f1570d;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                        C0431f.this.f1561t.m71280a(0, z);
                        this.f1570d = false;
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(Animator animator) {
                        this.f1570d = true;
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        C0431f fVar = C0431f.this;
                        fVar.f1553g = 0;
                        if (!this.f1570d) {
                            fVar.f1561t.m71280a(z ? 8 : 4, z);
                            AbstractC0437c cVar2 = cVar;
                            if (cVar2 != null) {
                                cVar2.mo71200b();
                            }
                        }
                    }
                });
                return;
            }
            this.f1561t.m71280a(z ? 8 : 4, z);
            if (cVar != null) {
                cVar.mo71200b();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m71213b(@AbstractC0209ag final AbstractC0437c cVar, final boolean z) {
        if (!m71206m()) {
            this.f1561t.animate().cancel();
            if (m71203p()) {
                this.f1553g = 2;
                if (this.f1561t.getVisibility() != 0) {
                    this.f1561t.setAlpha(0.0f);
                    this.f1561t.setScaleY(0.0f);
                    this.f1561t.setScaleX(0.0f);
                }
                this.f1561t.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(200L).setInterpolator(C0426a.f1477d).setListener(new AnimatorListenerAdapter() { // from class: android.support.design.widget.f.2
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                        C0431f.this.f1561t.m71280a(0, z);
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        C0431f.this.f1553g = 0;
                        AbstractC0437c cVar2 = cVar;
                        if (cVar2 != null) {
                            cVar2.mo71201a();
                        }
                    }
                });
                return;
            }
            this.f1561t.m71280a(0, z);
            this.f1561t.setAlpha(1.0f);
            this.f1561t.setScaleY(1.0f);
            this.f1561t.setScaleX(1.0f);
            if (cVar != null) {
                cVar.mo71201a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public final Drawable m71212c() {
        return this.f1558l;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public final void m71211e() {
        Rect rect = this.f1565x;
        mo71194a(rect);
        mo71191b(rect);
        this.f1562u.mo71168a(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* renamed from: a */
    void mo71194a(Rect rect) {
        this.f1554h.getPadding(rect);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public void m71210f() {
        if (mo71189h()) {
            m71204o();
            this.f1561t.getViewTreeObserver().addOnPreDrawListener(this.f1566y);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public void m71209g() {
        if (this.f1566y != null) {
            this.f1561t.getViewTreeObserver().removeOnPreDrawListener(this.f1566y);
            this.f1566y = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public C0427b m71220a(int i, ColorStateList colorStateList) {
        Context context = this.f1561t.getContext();
        C0427b i2 = mo71188i();
        i2.m71275a(ContextCompat.getColor(context, C0318R.color.design_fab_stroke_top_outer_color), ContextCompat.getColor(context, C0318R.color.design_fab_stroke_top_inner_color), ContextCompat.getColor(context, C0318R.color.design_fab_stroke_end_inner_color), ContextCompat.getColor(context, C0318R.color.design_fab_stroke_end_outer_color));
        i2.m71276a(i);
        i2.m71274a(colorStateList);
        return i2;
    }

    /* renamed from: i */
    C0427b mo71188i() {
        return new C0427b();
    }

    /* renamed from: j */
    void m71208j() {
        float rotation = this.f1561t.getRotation();
        if (this.f1564w != rotation) {
            this.f1564w = rotation;
            m71202q();
        }
    }

    /* renamed from: o */
    private void m71204o() {
        if (this.f1566y == null) {
            this.f1566y = new ViewTreeObserver.OnPreDrawListener() { // from class: android.support.design.widget.f.3
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public boolean onPreDraw() {
                    C0431f.this.m71208j();
                    return true;
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public GradientDrawable m71207k() {
        GradientDrawable l = mo71187l();
        l.setShape(1);
        l.setColor(-1);
        return l;
    }

    /* renamed from: l */
    GradientDrawable mo71187l() {
        return new GradientDrawable();
    }

    /* renamed from: m */
    boolean m71206m() {
        return this.f1561t.getVisibility() != 0 ? this.f1553g == 2 : this.f1553g != 1;
    }

    /* renamed from: n */
    boolean m71205n() {
        return this.f1561t.getVisibility() == 0 ? this.f1553g == 1 : this.f1553g != 2;
    }

    /* renamed from: a */
    private ValueAnimator m71216a(@AbstractC0208af AbstractC0439e eVar) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(f1542a);
        valueAnimator.setDuration(100L);
        valueAnimator.addListener(eVar);
        valueAnimator.addUpdateListener(eVar);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        return valueAnimator;
    }

    /* renamed from: android.support.design.widget.f$e */
    /* loaded from: classes3.dex */
    private abstract class AbstractC0439e extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        private boolean f1578a;

        /* renamed from: c */
        private float f1580c;

        /* renamed from: d */
        private float f1581d;

        /* renamed from: a */
        protected abstract float mo71199a();

        private AbstractC0439e() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (!this.f1578a) {
                this.f1580c = C0431f.this.f1554h.m71179b();
                this.f1581d = mo71199a();
                this.f1578a = true;
            }
            C0442h hVar = C0431f.this.f1554h;
            float f = this.f1580c;
            hVar.m71175c(f + ((this.f1581d - f) * valueAnimator.getAnimatedFraction()));
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C0431f.this.f1554h.m71175c(this.f1581d);
            this.f1578a = false;
        }
    }

    /* renamed from: android.support.design.widget.f$d */
    /* loaded from: classes3.dex */
    private class C0438d extends AbstractC0439e {
        C0438d() {
            super();
        }

        @Override // android.support.design.widget.C0431f.AbstractC0439e
        /* renamed from: a */
        protected float mo71199a() {
            return C0431f.this.f1559m;
        }
    }

    /* renamed from: android.support.design.widget.f$b */
    /* loaded from: classes3.dex */
    private class C0436b extends AbstractC0439e {
        C0436b() {
            super();
        }

        @Override // android.support.design.widget.C0431f.AbstractC0439e
        /* renamed from: a */
        protected float mo71199a() {
            return C0431f.this.f1559m + C0431f.this.f1560n;
        }
    }

    /* renamed from: android.support.design.widget.f$a */
    /* loaded from: classes3.dex */
    private class C0435a extends AbstractC0439e {
        @Override // android.support.design.widget.C0431f.AbstractC0439e
        /* renamed from: a */
        protected float mo71199a() {
            return 0.0f;
        }

        C0435a() {
            super();
        }
    }

    /* renamed from: b */
    private static ColorStateList m71214b(int i) {
        return new ColorStateList(new int[][]{f1550q, f1549p, new int[0]}, new int[]{i, i, 0});
    }

    /* renamed from: p */
    private boolean m71203p() {
        return ViewCompat.isLaidOut(this.f1561t) && !this.f1561t.isInEditMode();
    }

    /* renamed from: q */
    private void m71202q() {
        if (Build.VERSION.SDK_INT == 19) {
            if (this.f1564w % 90.0f != 0.0f) {
                if (this.f1561t.getLayerType() != 1) {
                    this.f1561t.setLayerType(1, null);
                }
            } else if (this.f1561t.getLayerType() != 0) {
                this.f1561t.setLayerType(0, null);
            }
        }
        C0442h hVar = this.f1554h;
        if (hVar != null) {
            hVar.m71178b(-this.f1564w);
        }
        C0427b bVar = this.f1557k;
        if (bVar != null) {
            bVar.m71273b(-this.f1564w);
        }
    }
}
