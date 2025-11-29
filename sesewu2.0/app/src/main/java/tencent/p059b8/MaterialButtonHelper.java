package tencent.p059b8;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import com.google.android.material.button.MaterialButton;
import com.qq.ssw6.R;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p458o0.ViewCompat;
import tencent.p497p8.RippleUtils;
import tencent.p559r8.MaterialShapeDrawable;
import tencent.p559r8.ShapeAppearanceModel;
import tencent.p559r8.Shapeable;
import tencent.p682v7.AnimatorSetCompat;

/* renamed from: tencent.b8.a */
/* loaded from: classes.dex */
public class MaterialButtonHelper {

    /* renamed from: a */
    public final MaterialButton f5945a;

    /* renamed from: b */
    public ShapeAppearanceModel f5946b;

    /* renamed from: c */
    public int f5947c;

    /* renamed from: d */
    public int f5948d;

    /* renamed from: e */
    public int f5949e;

    /* renamed from: f */
    public int f5950f;

    /* renamed from: g */
    public int f5951g;

    /* renamed from: h */
    public int f5952h;

    /* renamed from: i */
    public PorterDuff.Mode f5953i;

    /* renamed from: j */
    public ColorStateList f5954j;

    /* renamed from: k */
    public ColorStateList f5955k;

    /* renamed from: l */
    public ColorStateList f5956l;

    /* renamed from: m */
    public Drawable f5957m;

    /* renamed from: n */
    public boolean f5958n = false;

    /* renamed from: o */
    public boolean f5959o = false;

    /* renamed from: p */
    public boolean f5960p = false;

    /* renamed from: q */
    public boolean f5961q;

    /* renamed from: r */
    public LayerDrawable f5962r;

    /* renamed from: s */
    public int f5963s;

    public MaterialButtonHelper(MaterialButton materialButton, ShapeAppearanceModel lVar) {
        this.f5945a = materialButton;
        this.f5946b = lVar;
    }

    /* renamed from: a */
    public Shapeable m9716a() {
        LayerDrawable layerDrawable = this.f5962r;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        if (this.f5962r.getNumberOfLayers() > 2) {
            return (Shapeable) this.f5962r.getDrawable(2);
        }
        return (Shapeable) this.f5962r.getDrawable(1);
    }

    /* renamed from: b */
    public MaterialShapeDrawable m9715b() {
        return m9714c(false);
    }

    /* renamed from: c */
    public final MaterialShapeDrawable m9714c(boolean z) {
        LayerDrawable layerDrawable = this.f5962r;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return (MaterialShapeDrawable) ((LayerDrawable) ((InsetDrawable) this.f5962r.getDrawable(0)).getDrawable()).getDrawable(!z ? 1 : 0);
    }

    /* renamed from: d */
    public final MaterialShapeDrawable m9713d() {
        return m9714c(true);
    }

    /* renamed from: e */
    public void m9712e(ShapeAppearanceModel lVar) {
        this.f5946b = lVar;
        if (m9715b() != null) {
            MaterialShapeDrawable b = m9715b();
            b.f19615a.f19637a = lVar;
            b.invalidateSelf();
        }
        if (m9713d() != null) {
            MaterialShapeDrawable d = m9713d();
            d.f19615a.f19637a = lVar;
            d.invalidateSelf();
        }
        if (m9716a() != null) {
            m9716a().setShapeAppearanceModel(lVar);
        }
    }

    /* renamed from: f */
    public final void m9711f(int i, int i2) {
        MaterialButton materialButton = this.f5945a;
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        int paddingStart = materialButton.getPaddingStart();
        int paddingTop = this.f5945a.getPaddingTop();
        int paddingEnd = this.f5945a.getPaddingEnd();
        int paddingBottom = this.f5945a.getPaddingBottom();
        int i3 = this.f5949e;
        int i4 = this.f5950f;
        this.f5950f = i2;
        this.f5949e = i;
        if (!this.f5959o) {
            m9710g();
        }
        this.f5945a.setPaddingRelative(paddingStart, (paddingTop + i) - i3, paddingEnd, (paddingBottom + i2) - i4);
    }

    /* renamed from: g */
    public final void m9710g() {
        MaterialButton materialButton = this.f5945a;
        MaterialShapeDrawable hVar = new MaterialShapeDrawable(this.f5946b);
        hVar.m3865n(this.f5945a.getContext());
        hVar.setTintList(this.f5954j);
        PorterDuff.Mode mode = this.f5953i;
        if (mode != null) {
            hVar.setTintMode(mode);
        }
        hVar.m3856w(this.f5952h, this.f5955k);
        MaterialShapeDrawable hVar2 = new MaterialShapeDrawable(this.f5946b);
        hVar2.setTint(0);
        hVar2.m3857v(this.f5952h, this.f5958n ? AnimatorSetCompat.m2369L(this.f5945a, R.attr.colorSurface) : 0);
        MaterialShapeDrawable hVar3 = new MaterialShapeDrawable(this.f5946b);
        this.f5957m = hVar3;
        hVar3.setTint(-1);
        RippleDrawable rippleDrawable = new RippleDrawable(RippleUtils.m4939c(this.f5956l), new InsetDrawable((Drawable) new LayerDrawable(new Drawable[]{hVar2, hVar}), this.f5947c, this.f5949e, this.f5948d, this.f5950f), this.f5957m);
        this.f5962r = rippleDrawable;
        materialButton.setInternalBackground(rippleDrawable);
        MaterialShapeDrawable b = m9715b();
        if (b != null) {
            b.m3863p(this.f5963s);
        }
    }

    /* renamed from: h */
    public final void m9709h() {
        MaterialShapeDrawable b = m9715b();
        MaterialShapeDrawable d = m9713d();
        if (b != null) {
            b.m3856w(this.f5952h, this.f5955k);
            if (d != null) {
                d.m3857v(this.f5952h, this.f5958n ? AnimatorSetCompat.m2369L(this.f5945a, R.attr.colorSurface) : 0);
            }
        }
    }
}
