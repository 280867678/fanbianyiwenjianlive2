package com.google.android.material.shape;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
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
import androidx.annotation.AttrRes;
import androidx.annotation.ColorInt;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StyleRes;
import androidx.core.graphics.drawable.TintAwareDrawable;
import androidx.core.util.ObjectsCompat;
import com.google.android.material.C3162R;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.elevation.ElevationOverlayProvider;
import com.google.android.material.shadow.ShadowRenderer;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.shape.ShapeAppearancePathProvider;
import com.google.android.material.shape.ShapePath;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.BitSet;

/* loaded from: classes.dex */
public class MaterialShapeDrawable extends Drawable implements TintAwareDrawable, Shapeable {

    /* renamed from: a */
    public static final String f23369a = "MaterialShapeDrawable";

    /* renamed from: b */
    public static final Paint f23370b = new Paint(1);

    /* renamed from: c */
    public MaterialShapeDrawableState f23371c;

    /* renamed from: d */
    public final ShapePath.ShadowCompatOperation[] f23372d;

    /* renamed from: e */
    public final ShapePath.ShadowCompatOperation[] f23373e;

    /* renamed from: f */
    public final BitSet f23374f;

    /* renamed from: g */
    public boolean f23375g;

    /* renamed from: h */
    public final Matrix f23376h;

    /* renamed from: i */
    public final Path f23377i;

    /* renamed from: j */
    public final Path f23378j;

    /* renamed from: k */
    public final RectF f23379k;

    /* renamed from: l */
    public final RectF f23380l;

    /* renamed from: m */
    public final Region f23381m;

    /* renamed from: n */
    public final Region f23382n;

    /* renamed from: o */
    public ShapeAppearanceModel f23383o;

    /* renamed from: p */
    public final Paint f23384p;

    /* renamed from: q */
    public final Paint f23385q;

    /* renamed from: r */
    public final ShadowRenderer f23386r;
    @NonNull

    /* renamed from: s */
    public final ShapeAppearancePathProvider.PathListener f23387s;

    /* renamed from: t */
    public final ShapeAppearancePathProvider f23388t;
    @Nullable

    /* renamed from: u */
    public PorterDuffColorFilter f23389u;
    @Nullable

    /* renamed from: v */
    public PorterDuffColorFilter f23390v;
    @NonNull

    /* renamed from: w */
    public final RectF f23391w;

    /* renamed from: x */
    public boolean f23392x;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface CompatibilityShadowMode {
    }

    /* renamed from: a */
    public static int m20204a(int i, int i2) {
        return (i * (i2 + (i2 >>> 7))) >>> 8;
    }

    /* renamed from: A */
    public boolean m20212A() {
        return this.f23371c.f23394a.m20127a(m20170e());
    }

    /* renamed from: B */
    public boolean m20211B() {
        return Build.VERSION.SDK_INT < 21 || (!m20212A() && !this.f23377i.isConvex() && Build.VERSION.SDK_INT < 29);
    }

    /* renamed from: C */
    public final boolean m20210C() {
        PorterDuffColorFilter porterDuffColorFilter = this.f23389u;
        PorterDuffColorFilter porterDuffColorFilter2 = this.f23390v;
        MaterialShapeDrawableState materialShapeDrawableState = this.f23371c;
        this.f23389u = m20199a(materialShapeDrawableState.f23400g, materialShapeDrawableState.f23401h, this.f23384p, true);
        MaterialShapeDrawableState materialShapeDrawableState2 = this.f23371c;
        this.f23390v = m20199a(materialShapeDrawableState2.f23399f, materialShapeDrawableState2.f23401h, this.f23385q, false);
        MaterialShapeDrawableState materialShapeDrawableState3 = this.f23371c;
        if (materialShapeDrawableState3.f23414u) {
            this.f23386r.m20221a(materialShapeDrawableState3.f23400g.getColorForState(getState(), 0));
        }
        return !ObjectsCompat.m39792a(porterDuffColorFilter, this.f23389u) || !ObjectsCompat.m39792a(porterDuffColorFilter2, this.f23390v);
    }

    /* renamed from: D */
    public final void m20209D() {
        float u = m20151u();
        this.f23371c.f23411r = (int) Math.ceil(0.75f * u);
        this.f23371c.f23412s = (int) Math.ceil(u * 0.25f);
        m20210C();
        m20147y();
    }

    /* renamed from: d */
    public void m20172d(int i) {
        MaterialShapeDrawableState materialShapeDrawableState = this.f23371c;
        if (materialShapeDrawableState.f23410q != i) {
            materialShapeDrawableState.f23410q = i;
            m20147y();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        this.f23384p.setColorFilter(this.f23389u);
        int alpha = this.f23384p.getAlpha();
        this.f23384p.setAlpha(m20204a(alpha, this.f23371c.f23406m));
        this.f23385q.setColorFilter(this.f23390v);
        this.f23385q.setStrokeWidth(this.f23371c.f23405l);
        int alpha2 = this.f23385q.getAlpha();
        this.f23385q.setAlpha(m20204a(alpha2, this.f23371c.f23406m));
        if (this.f23375g) {
            m20186b();
            m20192a(m20170e(), this.f23377i);
            this.f23375g = false;
        }
        m20171d(canvas);
        if (m20149w()) {
            m20182b(canvas);
        }
        if (m20148x()) {
            m20176c(canvas);
        }
        this.f23384p.setAlpha(alpha);
        this.f23385q.setAlpha(alpha2);
    }

    /* renamed from: e */
    public void m20169e(float f) {
        this.f23371c.f23405l = f;
        invalidateSelf();
    }

    @NonNull
    /* renamed from: f */
    public final RectF m20166f() {
        this.f23380l.set(m20170e());
        float o = m20157o();
        this.f23380l.inset(o, o);
        return this.f23380l;
    }

    /* renamed from: g */
    public float m20165g() {
        return this.f23371c.f23408o;
    }

    @Override // android.graphics.drawable.Drawable
    @Nullable
    public Drawable.ConstantState getConstantState() {
        return this.f23371c;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(@NonNull Outline outline) {
        if (this.f23371c.f23410q != 2) {
            if (m20212A()) {
                outline.setRoundRect(getBounds(), m20154r() * this.f23371c.f23404k);
                return;
            }
            m20192a(m20170e(), this.f23377i);
            if (this.f23377i.isConvex() || Build.VERSION.SDK_INT >= 29) {
                try {
                    outline.setConvexPath(this.f23377i);
                } catch (IllegalArgumentException unused) {
                }
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(@NonNull Rect rect) {
        Rect rect2 = this.f23371c.f23402i;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // com.google.android.material.shape.Shapeable
    @NonNull
    public ShapeAppearanceModel getShapeAppearanceModel() {
        return this.f23371c.f23394a;
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        this.f23381m.set(getBounds());
        m20192a(m20170e(), this.f23377i);
        this.f23382n.setPath(this.f23377i, this.f23381m);
        this.f23381m.op(this.f23382n, Region.Op.DIFFERENCE);
        return this.f23381m;
    }

    @Nullable
    /* renamed from: h */
    public ColorStateList m20164h() {
        return this.f23371c.f23397d;
    }

    /* renamed from: i */
    public float m20163i() {
        return this.f23371c.f23404k;
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        this.f23375g = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        ColorStateList colorStateList3;
        ColorStateList colorStateList4;
        return super.isStateful() || ((colorStateList = this.f23371c.f23400g) != null && colorStateList.isStateful()) || (((colorStateList2 = this.f23371c.f23399f) != null && colorStateList2.isStateful()) || (((colorStateList3 = this.f23371c.f23398e) != null && colorStateList3.isStateful()) || ((colorStateList4 = this.f23371c.f23397d) != null && colorStateList4.isStateful())));
    }

    /* renamed from: j */
    public float m20162j() {
        return this.f23371c.f23407n;
    }

    /* renamed from: k */
    public int m20161k() {
        MaterialShapeDrawableState materialShapeDrawableState = this.f23371c;
        return (int) (materialShapeDrawableState.f23412s * Math.sin(Math.toRadians(materialShapeDrawableState.f23413t)));
    }

    /* renamed from: l */
    public int m20160l() {
        MaterialShapeDrawableState materialShapeDrawableState = this.f23371c;
        return (int) (materialShapeDrawableState.f23412s * Math.cos(Math.toRadians(materialShapeDrawableState.f23413t)));
    }

    /* renamed from: m */
    public int m20159m() {
        return this.f23371c.f23411r;
    }

    @Override // android.graphics.drawable.Drawable
    @NonNull
    public Drawable mutate() {
        this.f23371c = new MaterialShapeDrawableState(this.f23371c);
        return this;
    }

    @Nullable
    /* renamed from: n */
    public ColorStateList m20158n() {
        return this.f23371c.f23398e;
    }

    /* renamed from: o */
    public final float m20157o() {
        if (m20148x()) {
            return this.f23385q.getStrokeWidth() / 2.0f;
        }
        return 0.0f;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.f23375g = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable, com.google.android.material.internal.TextDrawableHelper.TextDrawableDelegate
    public boolean onStateChange(int[] iArr) {
        boolean z = m20187a(iArr) || m20210C();
        if (z) {
            invalidateSelf();
        }
        return z;
    }

    /* renamed from: p */
    public float m20156p() {
        return this.f23371c.f23405l;
    }

    @Nullable
    /* renamed from: q */
    public ColorStateList m20155q() {
        return this.f23371c.f23400g;
    }

    /* renamed from: r */
    public float m20154r() {
        return this.f23371c.f23394a.m20115k().mo20138a(m20170e());
    }

    /* renamed from: s */
    public float m20153s() {
        return this.f23371c.f23394a.m20113m().mo20138a(m20170e());
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(@IntRange(from = 0, to = 255) int i) {
        MaterialShapeDrawableState materialShapeDrawableState = this.f23371c;
        if (materialShapeDrawableState.f23406m != i) {
            materialShapeDrawableState.f23406m = i;
            m20147y();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
        this.f23371c.f23396c = colorFilter;
        m20147y();
    }

    @Override // com.google.android.material.shape.Shapeable
    public void setShapeAppearanceModel(@NonNull ShapeAppearanceModel shapeAppearanceModel) {
        this.f23371c.f23394a = shapeAppearanceModel;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTint(@ColorInt int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTintList(@Nullable ColorStateList colorStateList) {
        this.f23371c.f23400g = colorStateList;
        m20210C();
        m20147y();
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTintMode(@Nullable PorterDuff.Mode mode) {
        MaterialShapeDrawableState materialShapeDrawableState = this.f23371c;
        if (materialShapeDrawableState.f23401h != mode) {
            materialShapeDrawableState.f23401h = mode;
            m20210C();
            m20147y();
        }
    }

    /* renamed from: t */
    public float m20152t() {
        return this.f23371c.f23409p;
    }

    /* renamed from: u */
    public float m20151u() {
        return m20165g() + m20152t();
    }

    /* renamed from: v */
    public final boolean m20150v() {
        MaterialShapeDrawableState materialShapeDrawableState = this.f23371c;
        int i = materialShapeDrawableState.f23410q;
        return i != 1 && materialShapeDrawableState.f23411r > 0 && (i == 2 || m20211B());
    }

    /* renamed from: w */
    public final boolean m20149w() {
        Paint.Style style = this.f23371c.f23415v;
        return style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL;
    }

    /* renamed from: x */
    public final boolean m20148x() {
        Paint.Style style = this.f23371c.f23415v;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.f23385q.getStrokeWidth() > 0.0f;
    }

    /* renamed from: y */
    public final void m20147y() {
        super.invalidateSelf();
    }

    /* renamed from: z */
    public boolean m20146z() {
        ElevationOverlayProvider elevationOverlayProvider = this.f23371c.f23395b;
        return elevationOverlayProvider != null && elevationOverlayProvider.m20865a();
    }

    public MaterialShapeDrawable() {
        this(new ShapeAppearanceModel());
    }

    /* renamed from: b */
    public void m20183b(@Nullable ColorStateList colorStateList) {
        MaterialShapeDrawableState materialShapeDrawableState = this.f23371c;
        if (materialShapeDrawableState.f23398e != colorStateList) {
            materialShapeDrawableState.f23398e = colorStateList;
            onStateChange(getState());
        }
    }

    /* renamed from: c */
    public void m20178c(float f) {
        MaterialShapeDrawableState materialShapeDrawableState = this.f23371c;
        if (materialShapeDrawableState.f23404k != f) {
            materialShapeDrawableState.f23404k = f;
            this.f23375g = true;
            invalidateSelf();
        }
    }

    public MaterialShapeDrawable(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i, @StyleRes int i2) {
        this(ShapeAppearanceModel.m20131a(context, attributeSet, i, i2).m20111a());
    }

    @NonNull
    /* renamed from: a */
    public static MaterialShapeDrawable m20201a(Context context, float f) {
        int a = MaterialColors.m21057a(context, C3162R.attr.colorSurface, MaterialShapeDrawable.class.getSimpleName());
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable();
        materialShapeDrawable.m20202a(context);
        materialShapeDrawable.m20200a(ColorStateList.valueOf(a));
        materialShapeDrawable.m20185b(f);
        return materialShapeDrawable;
    }

    @NonNull
    /* renamed from: e */
    public RectF m20170e() {
        this.f23379k.set(getBounds());
        return this.f23379k;
    }

    public MaterialShapeDrawable(@NonNull ShapeAppearanceModel shapeAppearanceModel) {
        this(new MaterialShapeDrawableState(shapeAppearanceModel, null));
    }

    /* renamed from: d */
    public void m20173d(float f) {
        MaterialShapeDrawableState materialShapeDrawableState = this.f23371c;
        if (materialShapeDrawableState.f23407n != f) {
            materialShapeDrawableState.f23407n = f;
            m20209D();
        }
    }

    public MaterialShapeDrawable(@NonNull MaterialShapeDrawableState materialShapeDrawableState) {
        this.f23372d = new ShapePath.ShadowCompatOperation[4];
        this.f23373e = new ShapePath.ShadowCompatOperation[4];
        this.f23374f = new BitSet(8);
        this.f23376h = new Matrix();
        this.f23377i = new Path();
        this.f23378j = new Path();
        this.f23379k = new RectF();
        this.f23380l = new RectF();
        this.f23381m = new Region();
        this.f23382n = new Region();
        this.f23384p = new Paint(1);
        this.f23385q = new Paint(1);
        this.f23386r = new ShadowRenderer();
        this.f23388t = Looper.getMainLooper().getThread() == Thread.currentThread() ? ShapeAppearancePathProvider.m20075a() : new ShapeAppearancePathProvider();
        this.f23391w = new RectF();
        this.f23392x = true;
        this.f23371c = materialShapeDrawableState;
        this.f23385q.setStyle(Paint.Style.STROKE);
        this.f23384p.setStyle(Paint.Style.FILL);
        f23370b.setColor(-1);
        f23370b.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        m20210C();
        m20187a(getState());
        this.f23387s = new ShapeAppearancePathProvider.PathListener() { // from class: com.google.android.material.shape.MaterialShapeDrawable.1
            @Override // com.google.android.material.shape.ShapeAppearancePathProvider.PathListener
            /* renamed from: a */
            public void mo20061a(@NonNull ShapePath shapePath, Matrix matrix, int i) {
                MaterialShapeDrawable.this.f23374f.set(i, shapePath.m20059a());
                MaterialShapeDrawable.this.f23372d[i] = shapePath.m20054a(matrix);
            }

            @Override // com.google.android.material.shape.ShapeAppearancePathProvider.PathListener
            /* renamed from: b */
            public void mo20060b(@NonNull ShapePath shapePath, Matrix matrix, int i) {
                MaterialShapeDrawable.this.f23374f.set(i + 4, shapePath.m20059a());
                MaterialShapeDrawable.this.f23373e[i] = shapePath.m20054a(matrix);
            }
        };
    }

    /* renamed from: b */
    public void m20185b(float f) {
        MaterialShapeDrawableState materialShapeDrawableState = this.f23371c;
        if (materialShapeDrawableState.f23408o != f) {
            materialShapeDrawableState.f23408o = f;
            m20209D();
        }
    }

    /* renamed from: e */
    public void m20168e(int i) {
        MaterialShapeDrawableState materialShapeDrawableState = this.f23371c;
        if (materialShapeDrawableState.f23412s != i) {
            materialShapeDrawableState.f23412s = i;
            m20147y();
        }
    }

    /* renamed from: c */
    public void m20177c(int i) {
        MaterialShapeDrawableState materialShapeDrawableState = this.f23371c;
        if (materialShapeDrawableState.f23413t != i) {
            materialShapeDrawableState.f23413t = i;
            m20147y();
        }
    }

    /* renamed from: d */
    public final void m20171d(@NonNull Canvas canvas) {
        if (m20150v()) {
            canvas.save();
            m20167e(canvas);
            if (!this.f23392x) {
                m20197a(canvas);
                canvas.restore();
                return;
            }
            int width = (int) (this.f23391w.width() - getBounds().width());
            int height = (int) (this.f23391w.height() - getBounds().height());
            if (width < 0 || height < 0) {
                throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
            }
            Bitmap createBitmap = Bitmap.createBitmap(((int) this.f23391w.width()) + (this.f23371c.f23411r * 2) + width, ((int) this.f23391w.height()) + (this.f23371c.f23411r * 2) + height, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(createBitmap);
            float f = (getBounds().left - this.f23371c.f23411r) - width;
            float f2 = (getBounds().top - this.f23371c.f23411r) - height;
            canvas2.translate(-f, -f2);
            m20197a(canvas2);
            canvas.drawBitmap(createBitmap, f, f2, (Paint) null);
            createBitmap.recycle();
            canvas.restore();
        }
    }

    /* renamed from: b */
    public void m20184b(int i) {
        this.f23386r.m20221a(i);
        this.f23371c.f23414u = false;
        m20147y();
    }

    /* renamed from: e */
    public final void m20167e(@NonNull Canvas canvas) {
        int k = m20161k();
        int l = m20160l();
        if (Build.VERSION.SDK_INT < 21 && this.f23392x) {
            Rect clipBounds = canvas.getClipBounds();
            int i = this.f23371c.f23411r;
            clipBounds.inset(-i, -i);
            clipBounds.offset(k, l);
            canvas.clipRect(clipBounds, Region.Op.REPLACE);
        }
        canvas.translate(k, l);
    }

    /* renamed from: c */
    public final void m20176c(@NonNull Canvas canvas) {
        m20195a(canvas, this.f23385q, this.f23378j, this.f23383o, m20166f());
    }

    /* renamed from: a */
    public void m20200a(@Nullable ColorStateList colorStateList) {
        MaterialShapeDrawableState materialShapeDrawableState = this.f23371c;
        if (materialShapeDrawableState.f23397d != colorStateList) {
            materialShapeDrawableState.f23397d = colorStateList;
            onStateChange(getState());
        }
    }

    /* renamed from: b */
    public final void m20182b(@NonNull Canvas canvas) {
        m20195a(canvas, this.f23384p, this.f23377i, this.f23371c.f23394a, m20170e());
    }

    /* renamed from: b */
    public final void m20181b(@NonNull RectF rectF, @NonNull Path path) {
        ShapeAppearancePathProvider shapeAppearancePathProvider = this.f23388t;
        MaterialShapeDrawableState materialShapeDrawableState = this.f23371c;
        shapeAppearancePathProvider.m20068a(materialShapeDrawableState.f23394a, materialShapeDrawableState.f23404k, rectF, this.f23387s, path);
    }

    /* renamed from: c */
    public float m20179c() {
        return this.f23371c.f23394a.m20122d().mo20138a(m20170e());
    }

    /* renamed from: a */
    public void m20207a(float f, @ColorInt int i) {
        m20169e(f);
        m20183b(ColorStateList.valueOf(i));
    }

    /* renamed from: b */
    public final void m20186b() {
        final float f = -m20157o();
        this.f23383o = getShapeAppearanceModel().m20125a(new ShapeAppearanceModel.CornerSizeUnaryOperator() { // from class: com.google.android.material.shape.MaterialShapeDrawable.2
            @Override // com.google.android.material.shape.ShapeAppearanceModel.CornerSizeUnaryOperator
            @NonNull
            /* renamed from: a */
            public CornerSize mo19151a(@NonNull CornerSize cornerSize) {
                return cornerSize instanceof RelativeCornerSize ? cornerSize : new AdjustedCornerSize(f, cornerSize);
            }
        });
        this.f23388t.m20069a(this.f23383o, this.f23371c.f23404k, m20166f(), this.f23378j);
    }

    /* renamed from: a */
    public void m20206a(float f, @Nullable ColorStateList colorStateList) {
        m20169e(f);
        m20183b(colorStateList);
    }

    /* renamed from: a */
    public void m20208a(float f) {
        setShapeAppearanceModel(this.f23371c.f23394a.m20135a(f));
    }

    /* renamed from: a */
    public void m20191a(@NonNull CornerSize cornerSize) {
        setShapeAppearanceModel(this.f23371c.f23394a.m20126a(cornerSize));
    }

    /* renamed from: a */
    public void m20203a(int i, int i2, int i3, int i4) {
        MaterialShapeDrawableState materialShapeDrawableState = this.f23371c;
        if (materialShapeDrawableState.f23402i == null) {
            materialShapeDrawableState.f23402i = new Rect();
        }
        this.f23371c.f23402i.set(i, i2, i3, i4);
        invalidateSelf();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class MaterialShapeDrawableState extends Drawable.ConstantState {
        @NonNull

        /* renamed from: a */
        public ShapeAppearanceModel f23394a;
        @Nullable

        /* renamed from: b */
        public ElevationOverlayProvider f23395b;
        @Nullable

        /* renamed from: c */
        public ColorFilter f23396c;
        @Nullable

        /* renamed from: d */
        public ColorStateList f23397d;
        @Nullable

        /* renamed from: e */
        public ColorStateList f23398e;
        @Nullable

        /* renamed from: f */
        public ColorStateList f23399f;
        @Nullable

        /* renamed from: g */
        public ColorStateList f23400g;
        @Nullable

        /* renamed from: h */
        public PorterDuff.Mode f23401h;
        @Nullable

        /* renamed from: i */
        public Rect f23402i;

        /* renamed from: j */
        public float f23403j;

        /* renamed from: k */
        public float f23404k;

        /* renamed from: l */
        public float f23405l;

        /* renamed from: m */
        public int f23406m;

        /* renamed from: n */
        public float f23407n;

        /* renamed from: o */
        public float f23408o;

        /* renamed from: p */
        public float f23409p;

        /* renamed from: q */
        public int f23410q;

        /* renamed from: r */
        public int f23411r;

        /* renamed from: s */
        public int f23412s;

        /* renamed from: t */
        public int f23413t;

        /* renamed from: u */
        public boolean f23414u;

        /* renamed from: v */
        public Paint.Style f23415v;

        public MaterialShapeDrawableState(ShapeAppearanceModel shapeAppearanceModel, ElevationOverlayProvider elevationOverlayProvider) {
            this.f23397d = null;
            this.f23398e = null;
            this.f23399f = null;
            this.f23400g = null;
            this.f23401h = PorterDuff.Mode.SRC_IN;
            this.f23402i = null;
            this.f23403j = 1.0f;
            this.f23404k = 1.0f;
            this.f23406m = 255;
            this.f23407n = 0.0f;
            this.f23408o = 0.0f;
            this.f23409p = 0.0f;
            this.f23410q = 0;
            this.f23411r = 0;
            this.f23412s = 0;
            this.f23413t = 0;
            this.f23414u = false;
            this.f23415v = Paint.Style.FILL_AND_STROKE;
            this.f23394a = shapeAppearanceModel;
            this.f23395b = elevationOverlayProvider;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable() {
            MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(this);
            materialShapeDrawable.f23375g = true;
            return materialShapeDrawable;
        }

        public MaterialShapeDrawableState(@NonNull MaterialShapeDrawableState materialShapeDrawableState) {
            this.f23397d = null;
            this.f23398e = null;
            this.f23399f = null;
            this.f23400g = null;
            this.f23401h = PorterDuff.Mode.SRC_IN;
            this.f23402i = null;
            this.f23403j = 1.0f;
            this.f23404k = 1.0f;
            this.f23406m = 255;
            this.f23407n = 0.0f;
            this.f23408o = 0.0f;
            this.f23409p = 0.0f;
            this.f23410q = 0;
            this.f23411r = 0;
            this.f23412s = 0;
            this.f23413t = 0;
            this.f23414u = false;
            this.f23415v = Paint.Style.FILL_AND_STROKE;
            this.f23394a = materialShapeDrawableState.f23394a;
            this.f23395b = materialShapeDrawableState.f23395b;
            this.f23405l = materialShapeDrawableState.f23405l;
            this.f23396c = materialShapeDrawableState.f23396c;
            this.f23397d = materialShapeDrawableState.f23397d;
            this.f23398e = materialShapeDrawableState.f23398e;
            this.f23401h = materialShapeDrawableState.f23401h;
            this.f23400g = materialShapeDrawableState.f23400g;
            this.f23406m = materialShapeDrawableState.f23406m;
            this.f23403j = materialShapeDrawableState.f23403j;
            this.f23412s = materialShapeDrawableState.f23412s;
            this.f23410q = materialShapeDrawableState.f23410q;
            this.f23414u = materialShapeDrawableState.f23414u;
            this.f23404k = materialShapeDrawableState.f23404k;
            this.f23407n = materialShapeDrawableState.f23407n;
            this.f23408o = materialShapeDrawableState.f23408o;
            this.f23409p = materialShapeDrawableState.f23409p;
            this.f23411r = materialShapeDrawableState.f23411r;
            this.f23413t = materialShapeDrawableState.f23413t;
            this.f23399f = materialShapeDrawableState.f23399f;
            this.f23415v = materialShapeDrawableState.f23415v;
            Rect rect = materialShapeDrawableState.f23402i;
            if (rect != null) {
                this.f23402i = new Rect(rect);
            }
        }
    }

    /* renamed from: a */
    public void m20202a(Context context) {
        this.f23371c.f23395b = new ElevationOverlayProvider(context);
        m20209D();
    }

    @ColorInt
    /* renamed from: a */
    public int m20205a(@ColorInt int i) {
        float u = m20151u() + m20162j();
        ElevationOverlayProvider elevationOverlayProvider = this.f23371c.f23395b;
        return elevationOverlayProvider != null ? elevationOverlayProvider.m20860b(i, u) : i;
    }

    /* renamed from: a */
    public void m20188a(boolean z) {
        this.f23392x = z;
    }

    /* renamed from: d */
    public float m20174d() {
        return this.f23371c.f23394a.m20120f().mo20138a(m20170e());
    }

    /* renamed from: a */
    public void m20194a(Paint.Style style) {
        this.f23371c.f23415v = style;
        m20147y();
    }

    /* renamed from: a */
    public void m20196a(@NonNull Canvas canvas, @NonNull Paint paint, @NonNull Path path, @NonNull RectF rectF) {
        m20195a(canvas, paint, path, this.f23371c.f23394a, rectF);
    }

    /* renamed from: a */
    public final void m20195a(@NonNull Canvas canvas, @NonNull Paint paint, @NonNull Path path, @NonNull ShapeAppearanceModel shapeAppearanceModel, @NonNull RectF rectF) {
        if (shapeAppearanceModel.m20127a(rectF)) {
            float a = shapeAppearanceModel.m20113m().mo20138a(rectF) * this.f23371c.f23404k;
            canvas.drawRoundRect(rectF, a, a, paint);
            return;
        }
        canvas.drawPath(path, paint);
    }

    /* renamed from: a */
    public final void m20197a(@NonNull Canvas canvas) {
        if (this.f23374f.cardinality() > 0) {
            Log.w(f23369a, "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        if (this.f23371c.f23412s != 0) {
            canvas.drawPath(this.f23377i, this.f23386r.m20222a());
        }
        for (int i = 0; i < 4; i++) {
            this.f23372d[i].m20007a(this.f23386r, this.f23371c.f23411r, canvas);
            this.f23373e[i].m20007a(this.f23386r, this.f23371c.f23411r, canvas);
        }
        if (this.f23392x) {
            int k = m20161k();
            int l = m20160l();
            canvas.translate(-k, -l);
            canvas.drawPath(this.f23377i, f23370b);
            canvas.translate(k, l);
        }
    }

    /* renamed from: a */
    public final void m20192a(@NonNull RectF rectF, @NonNull Path path) {
        m20181b(rectF, path);
        if (this.f23371c.f23403j != 1.0f) {
            this.f23376h.reset();
            Matrix matrix = this.f23376h;
            float f = this.f23371c.f23403j;
            matrix.setScale(f, f, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(this.f23376h);
        }
        path.computeBounds(this.f23391w, true);
    }

    @NonNull
    /* renamed from: a */
    public final PorterDuffColorFilter m20199a(@Nullable ColorStateList colorStateList, @Nullable PorterDuff.Mode mode, @NonNull Paint paint, boolean z) {
        if (colorStateList == null || mode == null) {
            return m20193a(paint, z);
        }
        return m20198a(colorStateList, mode, z);
    }

    @Nullable
    /* renamed from: a */
    public final PorterDuffColorFilter m20193a(@NonNull Paint paint, boolean z) {
        int color;
        int a;
        if (!z || (a = m20205a((color = paint.getColor()))) == color) {
            return null;
        }
        return new PorterDuffColorFilter(a, PorterDuff.Mode.SRC_IN);
    }

    @NonNull
    /* renamed from: a */
    public final PorterDuffColorFilter m20198a(@NonNull ColorStateList colorStateList, @NonNull PorterDuff.Mode mode, boolean z) {
        int colorForState = colorStateList.getColorForState(getState(), 0);
        if (z) {
            colorForState = m20205a(colorForState);
        }
        return new PorterDuffColorFilter(colorForState, mode);
    }

    /* renamed from: a */
    public final boolean m20187a(int[] iArr) {
        boolean z;
        int color;
        int colorForState;
        int color2;
        int colorForState2;
        if (this.f23371c.f23397d == null || color2 == (colorForState2 = this.f23371c.f23397d.getColorForState(iArr, (color2 = this.f23384p.getColor())))) {
            z = false;
        } else {
            this.f23384p.setColor(colorForState2);
            z = true;
        }
        if (this.f23371c.f23398e == null || color == (colorForState = this.f23371c.f23398e.getColorForState(iArr, (color = this.f23385q.getColor())))) {
            return z;
        }
        this.f23385q.setColor(colorForState);
        return true;
    }
}
