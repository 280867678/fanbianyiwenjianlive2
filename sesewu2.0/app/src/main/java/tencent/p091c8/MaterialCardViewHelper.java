package tencent.p091c8;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import androidx.cardview.widget.CardView;
import com.google.android.material.card.MaterialCardView;
import com.qq.ssw6.R;
import java.util.Objects;
import tencent.p497p8.RippleUtils;
import tencent.p559r8.CornerTreatment;
import tencent.p559r8.CutCornerTreatment;
import tencent.p559r8.MaterialShapeDrawable;
import tencent.p559r8.RoundedCornerTreatment;
import tencent.p559r8.ShapeAppearanceModel;
import tencent.p612t.CardViewApi21Impl;
import tencent.p651u7.C5582a;

/* renamed from: tencent.c8.a */
/* loaded from: classes.dex */
public class MaterialCardViewHelper {

    /* renamed from: t */
    public static final int[] f6637t = {16842912};

    /* renamed from: u */
    public static final double f6638u = Math.cos(Math.toRadians(45.0d));

    /* renamed from: a */
    public final MaterialCardView f6639a;

    /* renamed from: c */
    public final MaterialShapeDrawable f6641c;

    /* renamed from: d */
    public final MaterialShapeDrawable f6642d;

    /* renamed from: e */
    public int f6643e;

    /* renamed from: f */
    public int f6644f;

    /* renamed from: g */
    public int f6645g;

    /* renamed from: h */
    public Drawable f6646h;

    /* renamed from: i */
    public Drawable f6647i;

    /* renamed from: j */
    public ColorStateList f6648j;

    /* renamed from: k */
    public ColorStateList f6649k;

    /* renamed from: l */
    public ShapeAppearanceModel f6650l;

    /* renamed from: m */
    public ColorStateList f6651m;

    /* renamed from: n */
    public Drawable f6652n;

    /* renamed from: o */
    public LayerDrawable f6653o;

    /* renamed from: p */
    public MaterialShapeDrawable f6654p;

    /* renamed from: q */
    public MaterialShapeDrawable f6655q;

    /* renamed from: s */
    public boolean f6657s;

    /* renamed from: b */
    public final Rect f6640b = new Rect();

    /* renamed from: r */
    public boolean f6656r = false;

    /* compiled from: MaterialCardViewHelper.java */
    /* renamed from: tencent.c8.a$a */
    /* loaded from: classes.dex */
    public class C1280a extends InsetDrawable {
        public C1280a(MaterialCardViewHelper aVar, Drawable drawable, int i, int i2, int i3, int i4) {
            super(drawable, i, i2, i3, i4);
        }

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
    }

    public MaterialCardViewHelper(MaterialCardView materialCardView, AttributeSet attributeSet, int i, int i2) {
        this.f6639a = materialCardView;
        MaterialShapeDrawable hVar = new MaterialShapeDrawable(materialCardView.getContext(), attributeSet, i, i2);
        this.f6641c = hVar;
        hVar.m3865n(materialCardView.getContext());
        hVar.m3859t(-12303292);
        ShapeAppearanceModel lVar = hVar.f19615a.f19637a;
        Objects.requireNonNull(lVar);
        ShapeAppearanceModel.C5079b bVar = new ShapeAppearanceModel.C5079b(lVar);
        TypedArray obtainStyledAttributes = materialCardView.getContext().obtainStyledAttributes(attributeSet, C5582a.f21246h, i, R.style.CardView);
        if (obtainStyledAttributes.hasValue(3)) {
            bVar.m3842c(obtainStyledAttributes.getDimension(3, 0.0f));
        }
        this.f6642d = new MaterialShapeDrawable();
        m9480h(bVar.m3844a());
        obtainStyledAttributes.recycle();
    }

    /* renamed from: a */
    public final float m9487a() {
        float b = m9486b(this.f6650l.f19663a, this.f6641c.m3867l());
        CornerTreatment dVar = this.f6650l.f19664b;
        MaterialShapeDrawable hVar = this.f6641c;
        float max = Math.max(b, m9486b(dVar, hVar.f19615a.f19637a.f19668f.mo3851a(hVar.m3871h())));
        CornerTreatment dVar2 = this.f6650l.f19665c;
        MaterialShapeDrawable hVar2 = this.f6641c;
        float b2 = m9486b(dVar2, hVar2.f19615a.f19637a.f19669g.mo3851a(hVar2.m3871h()));
        CornerTreatment dVar3 = this.f6650l.f19666d;
        MaterialShapeDrawable hVar3 = this.f6641c;
        return Math.max(max, Math.max(b2, m9486b(dVar3, hVar3.f19615a.f19637a.f19670h.mo3851a(hVar3.m3871h()))));
    }

    /* renamed from: b */
    public final float m9486b(CornerTreatment dVar, float f) {
        if (dVar instanceof RoundedCornerTreatment) {
            return (float) ((1.0d - f6638u) * f);
        }
        if (dVar instanceof CutCornerTreatment) {
            return f / 2.0f;
        }
        return 0.0f;
    }

    /* renamed from: c */
    public final float m9485c() {
        return this.f6639a.getMaxCardElevation() + (m9478j() ? m9487a() : 0.0f);
    }

    /* renamed from: d */
    public final float m9484d() {
        return (this.f6639a.getMaxCardElevation() * 1.5f) + (m9478j() ? m9487a() : 0.0f);
    }

    /* renamed from: e */
    public final Drawable m9483e() {
        if (this.f6652n == null) {
            int[] iArr = RippleUtils.f17140a;
            this.f6655q = new MaterialShapeDrawable(this.f6650l);
            this.f6652n = new RippleDrawable(this.f6648j, null, this.f6655q);
        }
        if (this.f6653o == null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            Drawable drawable = this.f6647i;
            if (drawable != null) {
                stateListDrawable.addState(f6637t, drawable);
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{this.f6652n, this.f6642d, stateListDrawable});
            this.f6653o = layerDrawable;
            layerDrawable.setId(2, R.id.mtrl_card_checked_layer_id);
        }
        return this.f6653o;
    }

    /* renamed from: f */
    public final Drawable m9482f(Drawable drawable) {
        int i;
        int i2 = 0;
        if (this.f6639a.getUseCompatPadding()) {
            i = (int) Math.ceil(m9484d());
            i2 = (int) Math.ceil(m9485c());
        } else {
            i = 0;
        }
        return new C1280a(this, drawable, i2, i, i2, i);
    }

    /* renamed from: g */
    public void m9481g(Drawable drawable) {
        this.f6647i = drawable;
        if (drawable != null) {
            Drawable mutate = drawable.mutate();
            this.f6647i = mutate;
            mutate.setTintList(this.f6649k);
        }
        if (this.f6653o != null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            Drawable drawable2 = this.f6647i;
            if (drawable2 != null) {
                stateListDrawable.addState(f6637t, drawable2);
            }
            this.f6653o.setDrawableByLayerId(R.id.mtrl_card_checked_layer_id, stateListDrawable);
        }
    }

    /* renamed from: h */
    public void m9480h(ShapeAppearanceModel lVar) {
        this.f6650l = lVar;
        MaterialShapeDrawable hVar = this.f6641c;
        hVar.f19615a.f19637a = lVar;
        hVar.invalidateSelf();
        MaterialShapeDrawable hVar2 = this.f6641c;
        hVar2.f19636v = !hVar2.m3864o();
        MaterialShapeDrawable hVar3 = this.f6642d;
        if (hVar3 != null) {
            hVar3.f19615a.f19637a = lVar;
            hVar3.invalidateSelf();
        }
        MaterialShapeDrawable hVar4 = this.f6655q;
        if (hVar4 != null) {
            hVar4.f19615a.f19637a = lVar;
            hVar4.invalidateSelf();
        }
        MaterialShapeDrawable hVar5 = this.f6654p;
        if (hVar5 != null) {
            hVar5.f19615a.f19637a = lVar;
            hVar5.invalidateSelf();
        }
    }

    /* renamed from: i */
    public final boolean m9479i() {
        return this.f6639a.getPreventCornerOverlap() && !this.f6641c.m3864o();
    }

    /* renamed from: j */
    public final boolean m9478j() {
        return this.f6639a.getPreventCornerOverlap() && this.f6641c.m3864o() && this.f6639a.getUseCompatPadding();
    }

    /* renamed from: k */
    public void m9477k() {
        float f = 0.0f;
        float a = m9479i() || m9478j() ? m9487a() : 0.0f;
        if (this.f6639a.getPreventCornerOverlap() && this.f6639a.getUseCompatPadding()) {
            f = (float) ((1.0d - f6638u) * this.f6639a.getCardViewRadius());
        }
        int i = (int) (a - f);
        MaterialCardView materialCardView = this.f6639a;
        Rect rect = this.f6640b;
        materialCardView.f508e.set(rect.left + i, rect.top + i, rect.right + i, rect.bottom + i);
        ((CardViewApi21Impl) CardView.f503i).m3430c(materialCardView.f510g);
    }

    /* renamed from: l */
    public void m9476l() {
        if (!this.f6656r) {
            this.f6639a.setBackgroundInternal(m9482f(this.f6641c));
        }
        this.f6639a.setForeground(m9482f(this.f6646h));
    }

    /* renamed from: m */
    public final void m9475m() {
        int[] iArr = RippleUtils.f17140a;
        Drawable drawable = this.f6652n;
        if (drawable != null) {
            ((RippleDrawable) drawable).setColor(this.f6648j);
            return;
        }
        MaterialShapeDrawable hVar = this.f6654p;
        if (hVar != null) {
            hVar.m3862q(this.f6648j);
        }
    }

    /* renamed from: n */
    public void m9474n() {
        this.f6642d.m3856w(this.f6645g, this.f6651m);
    }
}
