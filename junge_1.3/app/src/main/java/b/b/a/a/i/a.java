package b.b.a.a.i;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import b.b.a.a.x.g;
import b.b.a.a.x.j;
import b.b.a.a.x.n;
import com.google.android.material.button.MaterialButton;
import com.junge.algorithmAide.R;

/* loaded from: classes.dex */
public class a {
    public static final boolean s;

    /* renamed from: a  reason: collision with root package name */
    public final MaterialButton f2118a;

    /* renamed from: b  reason: collision with root package name */
    public j f2119b;

    /* renamed from: c  reason: collision with root package name */
    public int f2120c;

    /* renamed from: d  reason: collision with root package name */
    public int f2121d;

    /* renamed from: e  reason: collision with root package name */
    public int f2122e;

    /* renamed from: f  reason: collision with root package name */
    public int f2123f;

    /* renamed from: g  reason: collision with root package name */
    public int f2124g;
    public int h;
    public PorterDuff.Mode i;
    public ColorStateList j;
    public ColorStateList k;
    public ColorStateList l;
    public Drawable m;
    public boolean n = false;
    public boolean o = false;
    public boolean p = false;
    public boolean q;
    public LayerDrawable r;

    static {
        s = Build.VERSION.SDK_INT >= 21;
    }

    public a(MaterialButton materialButton, j jVar) {
        this.f2118a = materialButton;
        this.f2119b = jVar;
    }

    public n a() {
        LayerDrawable layerDrawable = this.r;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        return (n) (this.r.getNumberOfLayers() > 2 ? this.r.getDrawable(2) : this.r.getDrawable(1));
    }

    public g b() {
        return c(false);
    }

    public final g c(boolean z) {
        LayerDrawable layerDrawable = this.r;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return (g) (s ? (LayerDrawable) ((InsetDrawable) this.r.getDrawable(0)).getDrawable() : this.r).getDrawable(!z ? 1 : 0);
    }

    public final g d() {
        return c(true);
    }

    public void e(j jVar) {
        this.f2119b = jVar;
        if (b() != null) {
            g b2 = b();
            b2.f2342b.f2349a = jVar;
            b2.invalidateSelf();
        }
        if (d() != null) {
            g d2 = d();
            d2.f2342b.f2349a = jVar;
            d2.invalidateSelf();
        }
        if (a() != null) {
            a().setShapeAppearanceModel(jVar);
        }
    }

    public final void f() {
        g b2 = b();
        g d2 = d();
        if (b2 != null) {
            b2.s(this.h, this.k);
            if (d2 != null) {
                d2.r(this.h, this.n ? b.b.a.a.a.v(this.f2118a, R.attr.colorSurface) : 0);
            }
        }
    }
}
