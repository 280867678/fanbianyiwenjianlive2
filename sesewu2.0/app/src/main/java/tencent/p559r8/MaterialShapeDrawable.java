package tencent.p559r8;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import java.util.BitSet;
import java.util.Objects;
import tencent.p249h8.ElevationOverlayProvider;
import tencent.p528q8.ShadowRenderer;
import tencent.p559r8.C5082o;
import tencent.p559r8.ShapeAppearancePathProvider;

/* renamed from: tencent.r8.h */
/* loaded from: classes.dex */
public class MaterialShapeDrawable extends Drawable implements Shapeable {

    /* renamed from: w */
    public static final String f19613w = MaterialShapeDrawable.class.getSimpleName();

    /* renamed from: x */
    public static final Paint f19614x = new Paint(1);

    /* renamed from: a */
    public C5077b f19615a;

    /* renamed from: b */
    public final C5082o.AbstractC5088f[] f19616b;

    /* renamed from: c */
    public final C5082o.AbstractC5088f[] f19617c;

    /* renamed from: d */
    public final BitSet f19618d;

    /* renamed from: e */
    public boolean f19619e;

    /* renamed from: f */
    public final Matrix f19620f;

    /* renamed from: g */
    public final Path f19621g;

    /* renamed from: h */
    public final Path f19622h;

    /* renamed from: i */
    public final RectF f19623i;

    /* renamed from: j */
    public final RectF f19624j;

    /* renamed from: k */
    public final Region f19625k;

    /* renamed from: l */
    public final Region f19626l;

    /* renamed from: m */
    public ShapeAppearanceModel f19627m;

    /* renamed from: n */
    public final Paint f19628n;

    /* renamed from: o */
    public final Paint f19629o;

    /* renamed from: p */
    public final ShadowRenderer f19630p;

    /* renamed from: q */
    public final ShapeAppearancePathProvider.AbstractC5081b f19631q;

    /* renamed from: r */
    public final ShapeAppearancePathProvider f19632r;

    /* renamed from: s */
    public PorterDuffColorFilter f19633s;

    /* renamed from: t */
    public PorterDuffColorFilter f19634t;

    /* renamed from: u */
    public final RectF f19635u;

    /* renamed from: v */
    public boolean f19636v;

    /* compiled from: MaterialShapeDrawable.java */
    /* renamed from: tencent.r8.h$a */
    /* loaded from: classes.dex */
    public class C5076a implements ShapeAppearancePathProvider.AbstractC5081b {
        public C5076a() {
        }
    }

    public MaterialShapeDrawable() {
        this(new ShapeAppearanceModel());
    }

    /* renamed from: A */
    public final boolean m3879A() {
        PorterDuffColorFilter porterDuffColorFilter = this.f19633s;
        PorterDuffColorFilter porterDuffColorFilter2 = this.f19634t;
        C5077b bVar = this.f19615a;
        this.f19633s = m3875d(bVar.f19643g, bVar.f19644h, this.f19628n, true);
        C5077b bVar2 = this.f19615a;
        this.f19634t = m3875d(bVar2.f19642f, bVar2.f19644h, this.f19629o, false);
        C5077b bVar3 = this.f19615a;
        if (bVar3.f19657u) {
            this.f19630p.m4711a(bVar3.f19643g.getColorForState(getState(), 0));
        }
        return !Objects.equals(porterDuffColorFilter, this.f19633s) || !Objects.equals(porterDuffColorFilter2, this.f19634t);
    }

    /* renamed from: B */
    public final void m3878B() {
        C5077b bVar = this.f19615a;
        float f = bVar.f19651o + bVar.f19652p;
        bVar.f19654r = (int) Math.ceil(0.75f * f);
        this.f19615a.f19655s = (int) Math.ceil(f * 0.25f);
        m3879A();
        super.invalidateSelf();
    }

    /* renamed from: b */
    public final void m3877b(RectF rectF, Path path) {
        m3876c(rectF, path);
        if (this.f19615a.f19646j != 1.0f) {
            this.f19620f.reset();
            Matrix matrix = this.f19620f;
            float f = this.f19615a.f19646j;
            matrix.setScale(f, f, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(this.f19620f);
        }
        path.computeBounds(this.f19635u, true);
    }

    /* renamed from: c */
    public final void m3876c(RectF rectF, Path path) {
        ShapeAppearancePathProvider mVar = this.f19632r;
        C5077b bVar = this.f19615a;
        mVar.m3836b(bVar.f19637a, bVar.f19647k, rectF, this.f19631q, path);
    }

    /* renamed from: d */
    public final PorterDuffColorFilter m3875d(ColorStateList colorStateList, PorterDuff.Mode mode, Paint paint, boolean z) {
        int color;
        int e;
        if (colorStateList == null || mode == null) {
            return (!z || (e = m3874e((color = paint.getColor()))) == color) ? null : new PorterDuffColorFilter(e, PorterDuff.Mode.SRC_IN);
        }
        int colorForState = colorStateList.getColorForState(getState(), 0);
        if (z) {
            colorForState = m3874e(colorForState);
        }
        return new PorterDuffColorFilter(colorForState, mode);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00e8, code lost:
        if ((!m3864o() && !r10.f19621g.isConvex() && android.os.Build.VERSION.SDK_INT < 29) != false) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01a9  */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void draw(android.graphics.Canvas r11) {
        /*
            Method dump skipped, instructions count: 475
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p559r8.MaterialShapeDrawable.draw(android.graphics.Canvas):void");
    }

    /* renamed from: e */
    public int m3874e(int i) {
        C5077b bVar = this.f19615a;
        float f = bVar.f19651o + bVar.f19652p + bVar.f19650n;
        ElevationOverlayProvider aVar = bVar.f19638b;
        return aVar != null ? aVar.m8319a(i, f) : i;
    }

    /* renamed from: f */
    public final void m3873f(Canvas canvas) {
        if (this.f19618d.cardinality() > 0) {
            Log.w(f19613w, "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        if (this.f19615a.f19655s != 0) {
            canvas.drawPath(this.f19621g, this.f19630p.f17758a);
        }
        for (int i = 0; i < 4; i++) {
            C5082o.AbstractC5088f fVar = this.f19616b[i];
            ShadowRenderer aVar = this.f19630p;
            int i2 = this.f19615a.f19654r;
            Matrix matrix = C5082o.AbstractC5088f.f19724a;
            fVar.mo3826a(matrix, aVar, i2, canvas);
            this.f19617c[i].mo3826a(matrix, this.f19630p, this.f19615a.f19654r, canvas);
        }
        if (this.f19636v) {
            int i3 = m3870i();
            int j = m3869j();
            canvas.translate(-i3, -j);
            canvas.drawPath(this.f19621g, f19614x);
            canvas.translate(i3, j);
        }
    }

    /* renamed from: g */
    public final void m3872g(Canvas canvas, Paint paint, Path path, ShapeAppearanceModel lVar, RectF rectF) {
        if (lVar.m3846d(rectF)) {
            float a = lVar.f19668f.mo3851a(rectF) * this.f19615a.f19647k;
            canvas.drawRoundRect(rectF, a, a, paint);
            return;
        }
        canvas.drawPath(path, paint);
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f19615a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(Outline outline) {
        if (this.f19615a.f19653q != 2) {
            if (m3864o()) {
                outline.setRoundRect(getBounds(), m3867l() * this.f19615a.f19647k);
                return;
            }
            m3877b(m3871h(), this.f19621g);
            if (this.f19621g.isConvex() || Build.VERSION.SDK_INT >= 29) {
                try {
                    outline.setConvexPath(this.f19621g);
                } catch (IllegalArgumentException unused) {
                }
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        Rect rect2 = this.f19615a.f19645i;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        this.f19625k.set(getBounds());
        m3877b(m3871h(), this.f19621g);
        this.f19626l.setPath(this.f19621g, this.f19625k);
        this.f19625k.op(this.f19626l, Region.Op.DIFFERENCE);
        return this.f19625k;
    }

    /* renamed from: h */
    public RectF m3871h() {
        this.f19623i.set(getBounds());
        return this.f19623i;
    }

    /* renamed from: i */
    public int m3870i() {
        C5077b bVar = this.f19615a;
        return (int) (Math.sin(Math.toRadians(bVar.f19656t)) * bVar.f19655s);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        this.f19619e = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        ColorStateList colorStateList3;
        ColorStateList colorStateList4;
        return super.isStateful() || ((colorStateList = this.f19615a.f19643g) != null && colorStateList.isStateful()) || (((colorStateList2 = this.f19615a.f19642f) != null && colorStateList2.isStateful()) || (((colorStateList3 = this.f19615a.f19641e) != null && colorStateList3.isStateful()) || ((colorStateList4 = this.f19615a.f19640d) != null && colorStateList4.isStateful())));
    }

    /* renamed from: j */
    public int m3869j() {
        C5077b bVar = this.f19615a;
        return (int) (Math.cos(Math.toRadians(bVar.f19656t)) * bVar.f19655s);
    }

    /* renamed from: k */
    public final float m3868k() {
        if (m3866m()) {
            return this.f19629o.getStrokeWidth() / 2.0f;
        }
        return 0.0f;
    }

    /* renamed from: l */
    public float m3867l() {
        return this.f19615a.f19637a.f19667e.mo3851a(m3871h());
    }

    /* renamed from: m */
    public final boolean m3866m() {
        Paint.Style style = this.f19615a.f19658v;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.f19629o.getStrokeWidth() > 0.0f;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.f19615a = new C5077b(this.f19615a);
        return this;
    }

    /* renamed from: n */
    public void m3865n(Context context) {
        this.f19615a.f19638b = new ElevationOverlayProvider(context);
        m3878B();
    }

    /* renamed from: o */
    public boolean m3864o() {
        return this.f19615a.f19637a.m3846d(m3871h());
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.f19619e = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable, tencent.p342k8.TextDrawableHelper.AbstractC2868b
    public boolean onStateChange(int[] iArr) {
        boolean z = m3853z(iArr) || m3879A();
        if (z) {
            invalidateSelf();
        }
        return z;
    }

    /* renamed from: p */
    public void m3863p(float f) {
        C5077b bVar = this.f19615a;
        if (bVar.f19651o != f) {
            bVar.f19651o = f;
            m3878B();
        }
    }

    /* renamed from: q */
    public void m3862q(ColorStateList colorStateList) {
        C5077b bVar = this.f19615a;
        if (bVar.f19640d != colorStateList) {
            bVar.f19640d = colorStateList;
            onStateChange(getState());
        }
    }

    /* renamed from: r */
    public void m3861r(float f) {
        C5077b bVar = this.f19615a;
        if (bVar.f19647k != f) {
            bVar.f19647k = f;
            this.f19619e = true;
            invalidateSelf();
        }
    }

    /* renamed from: s */
    public void m3860s(Paint.Style style) {
        this.f19615a.f19658v = style;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        C5077b bVar = this.f19615a;
        if (bVar.f19649m != i) {
            bVar.f19649m = i;
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f19615a.f19639c = colorFilter;
        super.invalidateSelf();
    }

    @Override // tencent.p559r8.Shapeable
    public void setShapeAppearanceModel(ShapeAppearanceModel lVar) {
        this.f19615a.f19637a = lVar;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f19615a.f19643g = colorStateList;
        m3879A();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        C5077b bVar = this.f19615a;
        if (bVar.f19644h != mode) {
            bVar.f19644h = mode;
            m3879A();
            super.invalidateSelf();
        }
    }

    /* renamed from: t */
    public void m3859t(int i) {
        this.f19630p.m4711a(i);
        this.f19615a.f19657u = false;
        super.invalidateSelf();
    }

    /* renamed from: u */
    public void m3858u(int i) {
        C5077b bVar = this.f19615a;
        if (bVar.f19653q != i) {
            bVar.f19653q = i;
            super.invalidateSelf();
        }
    }

    /* renamed from: v */
    public void m3857v(float f, int i) {
        this.f19615a.f19648l = f;
        invalidateSelf();
        m3855x(ColorStateList.valueOf(i));
    }

    /* renamed from: w */
    public void m3856w(float f, ColorStateList colorStateList) {
        this.f19615a.f19648l = f;
        invalidateSelf();
        m3855x(colorStateList);
    }

    /* renamed from: x */
    public void m3855x(ColorStateList colorStateList) {
        C5077b bVar = this.f19615a;
        if (bVar.f19641e != colorStateList) {
            bVar.f19641e = colorStateList;
            onStateChange(getState());
        }
    }

    /* renamed from: y */
    public void m3854y(float f) {
        this.f19615a.f19648l = f;
        invalidateSelf();
    }

    /* renamed from: z */
    public final boolean m3853z(int[] iArr) {
        boolean z;
        int color;
        int colorForState;
        int color2;
        int colorForState2;
        if (this.f19615a.f19640d == null || color2 == (colorForState2 = this.f19615a.f19640d.getColorForState(iArr, (color2 = this.f19628n.getColor())))) {
            z = false;
        } else {
            this.f19628n.setColor(colorForState2);
            z = true;
        }
        if (this.f19615a.f19641e == null || color == (colorForState = this.f19615a.f19641e.getColorForState(iArr, (color = this.f19629o.getColor())))) {
            return z;
        }
        this.f19629o.setColor(colorForState);
        return true;
    }

    public MaterialShapeDrawable(ShapeAppearanceModel lVar) {
        this(new C5077b(lVar, null));
    }

    public MaterialShapeDrawable(C5077b bVar) {
        ShapeAppearancePathProvider mVar;
        this.f19616b = new C5082o.AbstractC5088f[4];
        this.f19617c = new C5082o.AbstractC5088f[4];
        this.f19618d = new BitSet(8);
        this.f19620f = new Matrix();
        this.f19621g = new Path();
        this.f19622h = new Path();
        this.f19623i = new RectF();
        this.f19624j = new RectF();
        this.f19625k = new Region();
        this.f19626l = new Region();
        Paint paint = new Paint(1);
        this.f19628n = paint;
        Paint paint2 = new Paint(1);
        this.f19629o = paint2;
        this.f19630p = new ShadowRenderer();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            mVar = ShapeAppearancePathProvider.C5080a.f19699a;
        } else {
            mVar = new ShapeAppearancePathProvider();
        }
        this.f19632r = mVar;
        this.f19635u = new RectF();
        this.f19636v = true;
        this.f19615a = bVar;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        Paint paint3 = f19614x;
        paint3.setColor(-1);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        m3879A();
        m3853z(getState());
        this.f19631q = new C5076a();
    }

    /* compiled from: MaterialShapeDrawable.java */
    /* renamed from: tencent.r8.h$b */
    /* loaded from: classes.dex */
    public static final class C5077b extends Drawable.ConstantState {

        /* renamed from: a */
        public ShapeAppearanceModel f19637a;

        /* renamed from: b */
        public ElevationOverlayProvider f19638b;

        /* renamed from: c */
        public ColorFilter f19639c;

        /* renamed from: d */
        public ColorStateList f19640d;

        /* renamed from: e */
        public ColorStateList f19641e;

        /* renamed from: f */
        public ColorStateList f19642f;

        /* renamed from: g */
        public ColorStateList f19643g;

        /* renamed from: h */
        public PorterDuff.Mode f19644h;

        /* renamed from: i */
        public Rect f19645i;

        /* renamed from: j */
        public float f19646j;

        /* renamed from: k */
        public float f19647k;

        /* renamed from: l */
        public float f19648l;

        /* renamed from: m */
        public int f19649m;

        /* renamed from: n */
        public float f19650n;

        /* renamed from: o */
        public float f19651o;

        /* renamed from: p */
        public float f19652p;

        /* renamed from: q */
        public int f19653q;

        /* renamed from: r */
        public int f19654r;

        /* renamed from: s */
        public int f19655s;

        /* renamed from: t */
        public int f19656t;

        /* renamed from: u */
        public boolean f19657u;

        /* renamed from: v */
        public Paint.Style f19658v;

        public C5077b(ShapeAppearanceModel lVar, ElevationOverlayProvider aVar) {
            this.f19640d = null;
            this.f19641e = null;
            this.f19642f = null;
            this.f19643g = null;
            this.f19644h = PorterDuff.Mode.SRC_IN;
            this.f19645i = null;
            this.f19646j = 1.0f;
            this.f19647k = 1.0f;
            this.f19649m = NeuQuant.maxnetpos;
            this.f19650n = 0.0f;
            this.f19651o = 0.0f;
            this.f19652p = 0.0f;
            this.f19653q = 0;
            this.f19654r = 0;
            this.f19655s = 0;
            this.f19656t = 0;
            this.f19657u = false;
            this.f19658v = Paint.Style.FILL_AND_STROKE;
            this.f19637a = lVar;
            this.f19638b = null;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            MaterialShapeDrawable hVar = new MaterialShapeDrawable(this);
            hVar.f19619e = true;
            return hVar;
        }

        public C5077b(C5077b bVar) {
            this.f19640d = null;
            this.f19641e = null;
            this.f19642f = null;
            this.f19643g = null;
            this.f19644h = PorterDuff.Mode.SRC_IN;
            this.f19645i = null;
            this.f19646j = 1.0f;
            this.f19647k = 1.0f;
            this.f19649m = NeuQuant.maxnetpos;
            this.f19650n = 0.0f;
            this.f19651o = 0.0f;
            this.f19652p = 0.0f;
            this.f19653q = 0;
            this.f19654r = 0;
            this.f19655s = 0;
            this.f19656t = 0;
            this.f19657u = false;
            this.f19658v = Paint.Style.FILL_AND_STROKE;
            this.f19637a = bVar.f19637a;
            this.f19638b = bVar.f19638b;
            this.f19648l = bVar.f19648l;
            this.f19639c = bVar.f19639c;
            this.f19640d = bVar.f19640d;
            this.f19641e = bVar.f19641e;
            this.f19644h = bVar.f19644h;
            this.f19643g = bVar.f19643g;
            this.f19649m = bVar.f19649m;
            this.f19646j = bVar.f19646j;
            this.f19655s = bVar.f19655s;
            this.f19653q = bVar.f19653q;
            this.f19657u = bVar.f19657u;
            this.f19647k = bVar.f19647k;
            this.f19650n = bVar.f19650n;
            this.f19651o = bVar.f19651o;
            this.f19652p = bVar.f19652p;
            this.f19654r = bVar.f19654r;
            this.f19656t = bVar.f19656t;
            this.f19642f = bVar.f19642f;
            this.f19658v = bVar.f19658v;
            if (bVar.f19645i != null) {
                this.f19645i = new Rect(bVar.f19645i);
            }
        }
    }

    public MaterialShapeDrawable(Context context, AttributeSet attributeSet, int i, int i2) {
        this(ShapeAppearanceModel.m3848b(context, attributeSet, i, i2, new AbsoluteCornerSize(0)).m3844a());
    }
}
