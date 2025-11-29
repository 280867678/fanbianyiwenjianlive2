package com.google.android.material.button;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import androidx.annotation.Dimension;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import com.google.android.material.C3162R;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.ripple.RippleDrawableCompat;
import com.google.android.material.ripple.RippleUtils;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.shape.Shapeable;

/* loaded from: classes.dex */
public class MaterialButtonHelper {

    /* renamed from: a */
    public static final boolean f22458a;

    /* renamed from: b */
    public final MaterialButton f22459b;
    @NonNull

    /* renamed from: c */
    public ShapeAppearanceModel f22460c;

    /* renamed from: d */
    public int f22461d;

    /* renamed from: e */
    public int f22462e;

    /* renamed from: f */
    public int f22463f;

    /* renamed from: g */
    public int f22464g;

    /* renamed from: h */
    public int f22465h;

    /* renamed from: i */
    public int f22466i;
    @Nullable

    /* renamed from: j */
    public PorterDuff.Mode f22467j;
    @Nullable

    /* renamed from: k */
    public ColorStateList f22468k;
    @Nullable

    /* renamed from: l */
    public ColorStateList f22469l;
    @Nullable

    /* renamed from: m */
    public ColorStateList f22470m;
    @Nullable

    /* renamed from: n */
    public Drawable f22471n;

    /* renamed from: o */
    public boolean f22472o = false;

    /* renamed from: p */
    public boolean f22473p = false;

    /* renamed from: q */
    public boolean f22474q = false;

    /* renamed from: r */
    public boolean f22475r;

    /* renamed from: s */
    public LayerDrawable f22476s;

    /* renamed from: t */
    public int f22477t;

    static {
        f22458a = Build.VERSION.SDK_INT >= 21;
    }

    public MaterialButtonHelper(MaterialButton materialButton, @NonNull ShapeAppearanceModel shapeAppearanceModel) {
        this.f22459b = materialButton;
        this.f22460c = shapeAppearanceModel;
    }

    /* renamed from: a */
    public void m21404a(@NonNull TypedArray typedArray) {
        this.f22461d = typedArray.getDimensionPixelOffset(C3162R.styleable.MaterialButton_android_insetLeft, 0);
        this.f22462e = typedArray.getDimensionPixelOffset(C3162R.styleable.MaterialButton_android_insetRight, 0);
        this.f22463f = typedArray.getDimensionPixelOffset(C3162R.styleable.MaterialButton_android_insetTop, 0);
        this.f22464g = typedArray.getDimensionPixelOffset(C3162R.styleable.MaterialButton_android_insetBottom, 0);
        if (typedArray.hasValue(C3162R.styleable.MaterialButton_cornerRadius)) {
            this.f22465h = typedArray.getDimensionPixelSize(C3162R.styleable.MaterialButton_cornerRadius, -1);
            m21401a(this.f22460c.m20135a(this.f22465h));
            this.f22474q = true;
        }
        this.f22466i = typedArray.getDimensionPixelSize(C3162R.styleable.MaterialButton_strokeWidth, 0);
        this.f22467j = ViewUtils.m20482a(typedArray.getInt(C3162R.styleable.MaterialButton_backgroundTintMode, -1), PorterDuff.Mode.SRC_IN);
        this.f22468k = MaterialResources.m20256a(this.f22459b.getContext(), typedArray, C3162R.styleable.MaterialButton_backgroundTint);
        this.f22469l = MaterialResources.m20256a(this.f22459b.getContext(), typedArray, C3162R.styleable.MaterialButton_strokeColor);
        this.f22470m = MaterialResources.m20256a(this.f22459b.getContext(), typedArray, C3162R.styleable.MaterialButton_rippleColor);
        this.f22475r = typedArray.getBoolean(C3162R.styleable.MaterialButton_android_checkable, false);
        this.f22477t = typedArray.getDimensionPixelSize(C3162R.styleable.MaterialButton_elevation, 0);
        int x = ViewCompat.m39585x(this.f22459b);
        int paddingTop = this.f22459b.getPaddingTop();
        int w = ViewCompat.m39586w(this.f22459b);
        int paddingBottom = this.f22459b.getPaddingBottom();
        if (typedArray.hasValue(C3162R.styleable.MaterialButton_android_background)) {
            m21375p();
        } else {
            m21374q();
        }
        ViewCompat.m39623b(this.f22459b, x + this.f22461d, paddingTop + this.f22463f, w + this.f22462e, paddingBottom + this.f22464g);
    }

    /* renamed from: b */
    public void m21397b(int i, int i2) {
        Drawable drawable = this.f22471n;
        if (drawable != null) {
            drawable.setBounds(this.f22461d, this.f22463f, i2 - this.f22462e, i - this.f22464g);
        }
    }

    /* renamed from: c */
    public void m21391c(@Nullable ColorStateList colorStateList) {
        if (this.f22468k != colorStateList) {
            this.f22468k = colorStateList;
            if (m21385f() != null) {
                DrawableCompat.m39966a(m21385f(), this.f22468k);
            }
        }
    }

    /* renamed from: d */
    public void m21388d(@Dimension int i) {
        m21406a(i, this.f22464g);
    }

    /* renamed from: e */
    public void m21386e(int i) {
        if (this.f22466i != i) {
            this.f22466i = i;
            m21373r();
        }
    }

    @Nullable
    /* renamed from: f */
    public MaterialShapeDrawable m21385f() {
        return m21400a(false);
    }

    @Nullable
    /* renamed from: g */
    public ColorStateList m21384g() {
        return this.f22470m;
    }

    @NonNull
    /* renamed from: h */
    public ShapeAppearanceModel m21383h() {
        return this.f22460c;
    }

    @Nullable
    /* renamed from: i */
    public ColorStateList m21382i() {
        return this.f22469l;
    }

    /* renamed from: j */
    public int m21381j() {
        return this.f22466i;
    }

    /* renamed from: k */
    public ColorStateList m21380k() {
        return this.f22468k;
    }

    /* renamed from: l */
    public PorterDuff.Mode m21379l() {
        return this.f22467j;
    }

    @Nullable
    /* renamed from: m */
    public final MaterialShapeDrawable m21378m() {
        return m21400a(true);
    }

    /* renamed from: n */
    public boolean m21377n() {
        return this.f22473p;
    }

    /* renamed from: o */
    public boolean m21376o() {
        return this.f22475r;
    }

    /* renamed from: p */
    public void m21375p() {
        this.f22473p = true;
        this.f22459b.setSupportBackgroundTintList(this.f22468k);
        this.f22459b.setSupportBackgroundTintMode(this.f22467j);
    }

    /* renamed from: q */
    public final void m21374q() {
        this.f22459b.setInternalBackground(m21408a());
        MaterialShapeDrawable f = m21385f();
        if (f != null) {
            f.m20185b(this.f22477t);
        }
    }

    /* renamed from: r */
    public final void m21373r() {
        MaterialShapeDrawable f = m21385f();
        MaterialShapeDrawable m = m21378m();
        if (f != null) {
            f.m20206a(this.f22466i, this.f22469l);
            if (m != null) {
                m.m20207a(this.f22466i, this.f22472o ? MaterialColors.m21056a(this.f22459b, C3162R.attr.colorSurface) : 0);
            }
        }
    }

    /* renamed from: d */
    public int m21389d() {
        return this.f22463f;
    }

    /* renamed from: b */
    public void m21396b(@Nullable ColorStateList colorStateList) {
        if (this.f22469l != colorStateList) {
            this.f22469l = colorStateList;
            m21373r();
        }
    }

    @Nullable
    /* renamed from: e */
    public Shapeable m21387e() {
        LayerDrawable layerDrawable = this.f22476s;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        if (this.f22476s.getNumberOfLayers() > 2) {
            return (Shapeable) this.f22476s.getDrawable(2);
        }
        return (Shapeable) this.f22476s.getDrawable(1);
    }

    /* renamed from: c */
    public void m21390c(boolean z) {
        this.f22472o = z;
        m21373r();
    }

    /* renamed from: b */
    public void m21398b(int i) {
        if (!this.f22474q || this.f22465h != i) {
            this.f22465h = i;
            this.f22474q = true;
            m21401a(this.f22460c.m20135a(i));
        }
    }

    /* renamed from: c */
    public void m21392c(@Dimension int i) {
        m21406a(this.f22463f, i);
    }

    /* renamed from: c */
    public int m21393c() {
        return this.f22464g;
    }

    /* renamed from: b */
    public int m21399b() {
        return this.f22465h;
    }

    /* renamed from: b */
    public void m21394b(boolean z) {
        this.f22475r = z;
    }

    /* renamed from: b */
    public final void m21395b(@NonNull ShapeAppearanceModel shapeAppearanceModel) {
        if (m21385f() != null) {
            m21385f().setShapeAppearanceModel(shapeAppearanceModel);
        }
        if (m21378m() != null) {
            m21378m().setShapeAppearanceModel(shapeAppearanceModel);
        }
        if (m21387e() != null) {
            m21387e().setShapeAppearanceModel(shapeAppearanceModel);
        }
    }

    @NonNull
    /* renamed from: a */
    public final InsetDrawable m21402a(Drawable drawable) {
        return new InsetDrawable(drawable, this.f22461d, this.f22463f, this.f22462e, this.f22464g);
    }

    /* renamed from: a */
    public void m21403a(@Nullable PorterDuff.Mode mode) {
        if (this.f22467j != mode) {
            this.f22467j = mode;
            if (m21385f() != null && this.f22467j != null) {
                DrawableCompat.m39963a(m21385f(), this.f22467j);
            }
        }
    }

    /* renamed from: a */
    public final Drawable m21408a() {
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(this.f22460c);
        materialShapeDrawable.m20202a(this.f22459b.getContext());
        DrawableCompat.m39966a(materialShapeDrawable, this.f22468k);
        PorterDuff.Mode mode = this.f22467j;
        if (mode != null) {
            DrawableCompat.m39963a(materialShapeDrawable, mode);
        }
        materialShapeDrawable.m20206a(this.f22466i, this.f22469l);
        MaterialShapeDrawable materialShapeDrawable2 = new MaterialShapeDrawable(this.f22460c);
        materialShapeDrawable2.setTint(0);
        materialShapeDrawable2.m20207a(this.f22466i, this.f22472o ? MaterialColors.m21056a(this.f22459b, C3162R.attr.colorSurface) : 0);
        if (f22458a) {
            this.f22471n = new MaterialShapeDrawable(this.f22460c);
            DrawableCompat.m39960b(this.f22471n, -1);
            this.f22476s = new RippleDrawable(RippleUtils.m20228b(this.f22470m), m21402a(new LayerDrawable(new Drawable[]{materialShapeDrawable2, materialShapeDrawable})), this.f22471n);
            return this.f22476s;
        }
        this.f22471n = new RippleDrawableCompat(this.f22460c);
        DrawableCompat.m39966a(this.f22471n, RippleUtils.m20228b(this.f22470m));
        this.f22476s = new LayerDrawable(new Drawable[]{materialShapeDrawable2, materialShapeDrawable, this.f22471n});
        return m21402a(this.f22476s);
    }

    /* renamed from: a */
    public void m21407a(int i) {
        if (m21385f() != null) {
            m21385f().setTint(i);
        }
    }

    /* renamed from: a */
    public void m21405a(@Nullable ColorStateList colorStateList) {
        if (this.f22470m != colorStateList) {
            this.f22470m = colorStateList;
            if (f22458a && (this.f22459b.getBackground() instanceof RippleDrawable)) {
                ((RippleDrawable) this.f22459b.getBackground()).setColor(RippleUtils.m20228b(colorStateList));
            } else if (!f22458a && (this.f22459b.getBackground() instanceof RippleDrawableCompat)) {
                ((RippleDrawableCompat) this.f22459b.getBackground()).setTintList(RippleUtils.m20228b(colorStateList));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    /* renamed from: a */
    public final MaterialShapeDrawable m21400a(boolean z) {
        LayerDrawable layerDrawable = this.f22476s;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        if (f22458a) {
            return (MaterialShapeDrawable) ((LayerDrawable) ((InsetDrawable) this.f22476s.getDrawable(0)).getDrawable()).getDrawable(!z);
        }
        return (MaterialShapeDrawable) this.f22476s.getDrawable(!z ? 1 : 0);
    }

    /* renamed from: a */
    public void m21401a(@NonNull ShapeAppearanceModel shapeAppearanceModel) {
        this.f22460c = shapeAppearanceModel;
        m21395b(shapeAppearanceModel);
    }

    /* renamed from: a */
    public final void m21406a(@Dimension int i, @Dimension int i2) {
        int x = ViewCompat.m39585x(this.f22459b);
        int paddingTop = this.f22459b.getPaddingTop();
        int w = ViewCompat.m39586w(this.f22459b);
        int paddingBottom = this.f22459b.getPaddingBottom();
        int i3 = this.f22463f;
        int i4 = this.f22464g;
        this.f22464g = i2;
        this.f22463f = i;
        if (!this.f22473p) {
            m21374q();
        }
        ViewCompat.m39623b(this.f22459b, x, (paddingTop + i) - i3, w, (paddingBottom + i2) - i4);
    }
}
