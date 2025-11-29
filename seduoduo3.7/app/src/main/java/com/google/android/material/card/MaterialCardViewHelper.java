package com.google.android.material.card;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.util.AttributeSet;
import androidx.annotation.ColorInt;
import androidx.annotation.Dimension;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StyleRes;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import com.google.android.material.C3162R;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.ripple.RippleUtils;
import com.google.android.material.shape.CornerTreatment;
import com.google.android.material.shape.CutCornerTreatment;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.RoundedCornerTreatment;
import com.google.android.material.shape.ShapeAppearanceModel;

/* loaded from: classes.dex */
public class MaterialCardViewHelper {

    /* renamed from: a */
    public static final int[] f22504a = {16842912};

    /* renamed from: b */
    public static final double f22505b = Math.cos(Math.toRadians(45.0d));
    @NonNull

    /* renamed from: c */
    public final MaterialCardView f22506c;
    @NonNull

    /* renamed from: e */
    public final MaterialShapeDrawable f22508e;
    @NonNull

    /* renamed from: f */
    public final MaterialShapeDrawable f22509f;
    @Dimension

    /* renamed from: g */
    public int f22510g;
    @Dimension

    /* renamed from: h */
    public int f22511h;
    @Dimension

    /* renamed from: i */
    public int f22512i;
    @Nullable

    /* renamed from: j */
    public Drawable f22513j;
    @Nullable

    /* renamed from: k */
    public Drawable f22514k;
    @Nullable

    /* renamed from: l */
    public ColorStateList f22515l;
    @Nullable

    /* renamed from: m */
    public ColorStateList f22516m;
    @Nullable

    /* renamed from: n */
    public ShapeAppearanceModel f22517n;
    @Nullable

    /* renamed from: o */
    public ColorStateList f22518o;
    @Nullable

    /* renamed from: p */
    public Drawable f22519p;
    @Nullable

    /* renamed from: q */
    public LayerDrawable f22520q;
    @Nullable

    /* renamed from: r */
    public MaterialShapeDrawable f22521r;
    @Nullable

    /* renamed from: s */
    public MaterialShapeDrawable f22522s;

    /* renamed from: u */
    public boolean f22524u;
    @NonNull

    /* renamed from: d */
    public final Rect f22507d = new Rect();

    /* renamed from: t */
    public boolean f22523t = false;

    public MaterialCardViewHelper(@NonNull MaterialCardView materialCardView, AttributeSet attributeSet, int i, @StyleRes int i2) {
        this.f22506c = materialCardView;
        this.f22508e = new MaterialShapeDrawable(materialCardView.getContext(), attributeSet, i, i2);
        this.f22508e.m20202a(materialCardView.getContext());
        this.f22508e.m20184b(-12303292);
        ShapeAppearanceModel.Builder n = this.f22508e.getShapeAppearanceModel().m20112n();
        TypedArray obtainStyledAttributes = materialCardView.getContext().obtainStyledAttributes(attributeSet, C3162R.styleable.CardView, i, C3162R.C3169style.CardView);
        if (obtainStyledAttributes.hasValue(C3162R.styleable.CardView_cardCornerRadius)) {
            n.m20110a(obtainStyledAttributes.getDimension(C3162R.styleable.CardView_cardCornerRadius, 0.0f));
        }
        this.f22509f = new MaterialShapeDrawable();
        m21313a(n.m20111a());
        obtainStyledAttributes.recycle();
    }

    /* renamed from: A */
    public boolean m21332A() {
        return this.f22523t;
    }

    /* renamed from: B */
    public boolean m21331B() {
        return this.f22524u;
    }

    /* renamed from: C */
    public final boolean m21330C() {
        return this.f22506c.getPreventCornerOverlap() && !m21301d();
    }

    /* renamed from: D */
    public final boolean m21329D() {
        return this.f22506c.getPreventCornerOverlap() && m21301d() && this.f22506c.getUseCompatPadding();
    }

    /* renamed from: E */
    public void m21328E() {
        Drawable drawable = this.f22513j;
        this.f22513j = this.f22506c.isClickable() ? m21286q() : this.f22509f;
        Drawable drawable2 = this.f22513j;
        if (drawable != drawable2) {
            m21302c(drawable2);
        }
    }

    /* renamed from: F */
    public void m21327F() {
        int a = (int) ((m21330C() || m21329D() ? m21322a() : 0.0f) - m21284s());
        MaterialCardView materialCardView = this.f22506c;
        Rect rect = this.f22507d;
        materialCardView.m21337b(rect.left + a, rect.top + a, rect.right + a, rect.bottom + a);
    }

    /* renamed from: G */
    public void m21326G() {
        this.f22508e.m20185b(this.f22506c.getCardElevation());
    }

    /* renamed from: H */
    public void m21325H() {
        if (!m21332A()) {
            this.f22506c.setBackgroundInternal(m21315a(this.f22508e));
        }
        this.f22506c.setForeground(m21315a(this.f22513j));
    }

    /* renamed from: I */
    public final void m21324I() {
        Drawable drawable;
        if (!RippleUtils.f23320a || (drawable = this.f22519p) == null) {
            MaterialShapeDrawable materialShapeDrawable = this.f22521r;
            if (materialShapeDrawable != null) {
                materialShapeDrawable.m20200a(this.f22515l);
                return;
            }
            return;
        }
        ((RippleDrawable) drawable).setColor(this.f22515l);
    }

    /* renamed from: J */
    public void m21323J() {
        this.f22509f.m20206a(this.f22512i, this.f22518o);
    }

    /* renamed from: a */
    public void m21316a(@NonNull TypedArray typedArray) {
        this.f22518o = MaterialResources.m20256a(this.f22506c.getContext(), typedArray, C3162R.styleable.MaterialCardView_strokeColor);
        if (this.f22518o == null) {
            this.f22518o = ColorStateList.valueOf(-1);
        }
        this.f22512i = typedArray.getDimensionPixelSize(C3162R.styleable.MaterialCardView_strokeWidth, 0);
        this.f22524u = typedArray.getBoolean(C3162R.styleable.MaterialCardView_android_checkable, false);
        this.f22506c.setLongClickable(this.f22524u);
        this.f22516m = MaterialResources.m20256a(this.f22506c.getContext(), typedArray, C3162R.styleable.MaterialCardView_checkedIconTint);
        m21307b(MaterialResources.m20251b(this.f22506c.getContext(), typedArray, C3162R.styleable.MaterialCardView_checkedIcon));
        m21309b(typedArray.getDimensionPixelSize(C3162R.styleable.MaterialCardView_checkedIconSize, 0));
        m21320a(typedArray.getDimensionPixelSize(C3162R.styleable.MaterialCardView_checkedIconMargin, 0));
        this.f22515l = MaterialResources.m20256a(this.f22506c.getContext(), typedArray, C3162R.styleable.MaterialCardView_rippleColor);
        if (this.f22515l == null) {
            this.f22515l = ColorStateList.valueOf(MaterialColors.m21056a(this.f22506c, C3162R.attr.colorControlHighlight));
        }
        m21308b(MaterialResources.m20256a(this.f22506c.getContext(), typedArray, C3162R.styleable.MaterialCardView_cardForegroundColor));
        m21324I();
        m21326G();
        m21323J();
        this.f22506c.setBackgroundInternal(m21315a(this.f22508e));
        this.f22513j = this.f22506c.isClickable() ? m21286q() : this.f22509f;
        this.f22506c.setForeground(m21315a(this.f22513j));
    }

    /* renamed from: b */
    public void m21308b(@Nullable ColorStateList colorStateList) {
        MaterialShapeDrawable materialShapeDrawable = this.f22509f;
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        materialShapeDrawable.m20200a(colorStateList);
    }

    /* renamed from: c */
    public void m21304c(@Dimension int i) {
        if (i != this.f22512i) {
            this.f22512i = i;
            m21323J();
        }
    }

    /* renamed from: d */
    public void m21300d(@Nullable ColorStateList colorStateList) {
        this.f22515l = colorStateList;
        m21324I();
    }

    /* renamed from: e */
    public void m21298e(ColorStateList colorStateList) {
        if (this.f22518o != colorStateList) {
            this.f22518o = colorStateList;
            m21323J();
        }
    }

    @NonNull
    /* renamed from: f */
    public final Drawable m21297f() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        this.f22521r = m21295h();
        this.f22521r.m20200a(this.f22515l);
        stateListDrawable.addState(new int[]{16842919}, this.f22521r);
        return stateListDrawable;
    }

    @NonNull
    /* renamed from: g */
    public final Drawable m21296g() {
        if (!RippleUtils.f23320a) {
            return m21297f();
        }
        this.f22522s = m21295h();
        return new RippleDrawable(this.f22515l, null, this.f22522s);
    }

    @NonNull
    /* renamed from: h */
    public final MaterialShapeDrawable m21295h() {
        return new MaterialShapeDrawable(this.f22517n);
    }

    /* renamed from: i */
    public void m21294i() {
        Drawable drawable = this.f22519p;
        if (drawable != null) {
            Rect bounds = drawable.getBounds();
            int i = bounds.bottom;
            this.f22519p.setBounds(bounds.left, bounds.top, bounds.right, i - 1);
            this.f22519p.setBounds(bounds.left, bounds.top, bounds.right, i);
        }
    }

    @NonNull
    /* renamed from: j */
    public MaterialShapeDrawable m21293j() {
        return this.f22508e;
    }

    /* renamed from: k */
    public ColorStateList m21292k() {
        return this.f22508e.m20164h();
    }

    /* renamed from: l */
    public ColorStateList m21291l() {
        return this.f22509f.m20164h();
    }

    @Nullable
    /* renamed from: m */
    public Drawable m21290m() {
        return this.f22514k;
    }

    @Dimension
    /* renamed from: n */
    public int m21289n() {
        return this.f22510g;
    }

    @Dimension
    /* renamed from: o */
    public int m21288o() {
        return this.f22511h;
    }

    @Nullable
    /* renamed from: p */
    public ColorStateList m21287p() {
        return this.f22516m;
    }

    @NonNull
    /* renamed from: q */
    public final Drawable m21286q() {
        if (this.f22519p == null) {
            this.f22519p = m21296g();
        }
        if (this.f22520q == null) {
            this.f22520q = new LayerDrawable(new Drawable[]{this.f22519p, this.f22509f, m21299e()});
            this.f22520q.setId(2, C3162R.C3166id.mtrl_card_checked_layer_id);
        }
        return this.f22520q;
    }

    /* renamed from: r */
    public float m21285r() {
        return this.f22508e.m20154r();
    }

    /* renamed from: s */
    public final float m21284s() {
        if (!this.f22506c.getPreventCornerOverlap()) {
            return 0.0f;
        }
        if (Build.VERSION.SDK_INT < 21 || this.f22506c.getUseCompatPadding()) {
            return (float) ((1.0d - f22505b) * this.f22506c.getCardViewRadius());
        }
        return 0.0f;
    }

    /* renamed from: t */
    public float m21283t() {
        return this.f22508e.m20163i();
    }

    @Nullable
    /* renamed from: u */
    public ColorStateList m21282u() {
        return this.f22515l;
    }

    /* renamed from: v */
    public ShapeAppearanceModel m21281v() {
        return this.f22517n;
    }

    @ColorInt
    /* renamed from: w */
    public int m21280w() {
        ColorStateList colorStateList = this.f22518o;
        if (colorStateList == null) {
            return -1;
        }
        return colorStateList.getDefaultColor();
    }

    @Nullable
    /* renamed from: x */
    public ColorStateList m21279x() {
        return this.f22518o;
    }

    @Dimension
    /* renamed from: y */
    public int m21278y() {
        return this.f22512i;
    }

    @NonNull
    /* renamed from: z */
    public Rect m21277z() {
        return this.f22507d;
    }

    /* renamed from: d */
    public final boolean m21301d() {
        return Build.VERSION.SDK_INT >= 21 && this.f22508e.m20212A();
    }

    /* renamed from: b */
    public void m21310b(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        this.f22508e.m20178c(f);
        MaterialShapeDrawable materialShapeDrawable = this.f22509f;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.m20178c(f);
        }
        MaterialShapeDrawable materialShapeDrawable2 = this.f22522s;
        if (materialShapeDrawable2 != null) {
            materialShapeDrawable2.m20178c(f);
        }
    }

    /* renamed from: c */
    public void m21303c(@Nullable ColorStateList colorStateList) {
        this.f22516m = colorStateList;
        Drawable drawable = this.f22514k;
        if (drawable != null) {
            DrawableCompat.m39966a(drawable, colorStateList);
        }
    }

    @NonNull
    /* renamed from: e */
    public final Drawable m21299e() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        Drawable drawable = this.f22514k;
        if (drawable != null) {
            stateListDrawable.addState(f22504a, drawable);
        }
        return stateListDrawable;
    }

    /* renamed from: c */
    public final void m21302c(Drawable drawable) {
        if (Build.VERSION.SDK_INT < 23 || !(this.f22506c.getForeground() instanceof InsetDrawable)) {
            this.f22506c.setForeground(m21315a(drawable));
        } else {
            ((InsetDrawable) this.f22506c.getForeground()).setDrawable(drawable);
        }
    }

    /* renamed from: b */
    public void m21306b(boolean z) {
        this.f22524u = z;
    }

    /* renamed from: b */
    public void m21307b(@Nullable Drawable drawable) {
        this.f22514k = drawable;
        if (drawable != null) {
            this.f22514k = DrawableCompat.m39953i(drawable.mutate());
            DrawableCompat.m39966a(this.f22514k, this.f22516m);
        }
        if (this.f22520q != null) {
            this.f22520q.setDrawableByLayerId(C3162R.C3166id.mtrl_card_checked_layer_id, m21299e());
        }
    }

    /* renamed from: c */
    public final float m21305c() {
        return (this.f22506c.getMaxCardElevation() * 1.5f) + (m21329D() ? m21322a() : 0.0f);
    }

    /* renamed from: b */
    public void m21309b(@Dimension int i) {
        this.f22511h = i;
    }

    /* renamed from: b */
    public final float m21311b() {
        return this.f22506c.getMaxCardElevation() + (m21329D() ? m21322a() : 0.0f);
    }

    /* renamed from: a */
    public void m21312a(boolean z) {
        this.f22523t = z;
    }

    /* renamed from: a */
    public void m21317a(ColorStateList colorStateList) {
        this.f22508e.m20200a(colorStateList);
    }

    /* renamed from: a */
    public void m21318a(int i, int i2, int i3, int i4) {
        this.f22507d.set(i, i2, i3, i4);
        m21327F();
    }

    /* renamed from: a */
    public void m21321a(float f) {
        m21313a(this.f22517n.m20135a(f));
        this.f22513j.invalidateSelf();
        if (m21329D() || m21330C()) {
            m21327F();
        }
        if (m21329D()) {
            m21325H();
        }
    }

    /* renamed from: a */
    public void m21320a(@Dimension int i) {
        this.f22510g = i;
    }

    /* renamed from: a */
    public void m21319a(int i, int i2) {
        int i3;
        int i4;
        if (this.f22520q != null) {
            int i5 = this.f22510g;
            int i6 = this.f22511h;
            int i7 = (i - i5) - i6;
            int i8 = (i2 - i5) - i6;
            if ((Build.VERSION.SDK_INT < 21) || this.f22506c.getUseCompatPadding()) {
                i8 -= (int) Math.ceil(m21305c() * 2.0f);
                i7 -= (int) Math.ceil(m21311b() * 2.0f);
            }
            int i9 = i8;
            int i10 = this.f22510g;
            if (ViewCompat.m39591r(this.f22506c) == 1) {
                i3 = i7;
                i4 = i10;
            } else {
                i4 = i7;
                i3 = i10;
            }
            this.f22520q.setLayerInset(2, i4, this.f22510g, i3, i9);
        }
    }

    /* renamed from: a */
    public void m21313a(@NonNull ShapeAppearanceModel shapeAppearanceModel) {
        this.f22517n = shapeAppearanceModel;
        this.f22508e.setShapeAppearanceModel(shapeAppearanceModel);
        MaterialShapeDrawable materialShapeDrawable = this.f22508e;
        materialShapeDrawable.m20188a(!materialShapeDrawable.m20212A());
        MaterialShapeDrawable materialShapeDrawable2 = this.f22509f;
        if (materialShapeDrawable2 != null) {
            materialShapeDrawable2.setShapeAppearanceModel(shapeAppearanceModel);
        }
        MaterialShapeDrawable materialShapeDrawable3 = this.f22522s;
        if (materialShapeDrawable3 != null) {
            materialShapeDrawable3.setShapeAppearanceModel(shapeAppearanceModel);
        }
        MaterialShapeDrawable materialShapeDrawable4 = this.f22521r;
        if (materialShapeDrawable4 != null) {
            materialShapeDrawable4.setShapeAppearanceModel(shapeAppearanceModel);
        }
    }

    @NonNull
    /* renamed from: a */
    public final Drawable m21315a(Drawable drawable) {
        int i;
        int i2;
        if ((Build.VERSION.SDK_INT < 21) || this.f22506c.getUseCompatPadding()) {
            i = (int) Math.ceil(m21305c());
            i2 = (int) Math.ceil(m21311b());
        } else {
            i2 = 0;
            i = 0;
        }
        return new InsetDrawable(drawable, i2, i, i2, i) { // from class: com.google.android.material.card.MaterialCardViewHelper.1
            @Override // android.graphics.drawable.Drawable
            public int getMinimumHeight() {
                return -1;
            }

            @Override // android.graphics.drawable.Drawable
            public int getMinimumWidth() {
                return -1;
            }

            @Override // android.graphics.drawable.InsetDrawable, android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
            public boolean getPadding(Rect rect) {
                return false;
            }
        };
    }

    /* renamed from: a */
    public final float m21322a() {
        return Math.max(Math.max(m21314a(this.f22517n.m20116j(), this.f22508e.m20154r()), m21314a(this.f22517n.m20114l(), this.f22508e.m20153s())), Math.max(m21314a(this.f22517n.m20121e(), this.f22508e.m20174d()), m21314a(this.f22517n.m20123c(), this.f22508e.m20179c())));
    }

    /* renamed from: a */
    public final float m21314a(CornerTreatment cornerTreatment, float f) {
        if (cornerTreatment instanceof RoundedCornerTreatment) {
            return (float) ((1.0d - f22505b) * f);
        }
        if (cornerTreatment instanceof CutCornerTreatment) {
            return f / 2.0f;
        }
        return 0.0f;
    }
}
