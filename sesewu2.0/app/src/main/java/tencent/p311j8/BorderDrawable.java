package tencent.p311j8;

import android.annotation.TargetApi;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import tencent.p241h0.ColorUtils;
import tencent.p559r8.ShapeAppearanceModel;
import tencent.p559r8.ShapeAppearancePathProvider;

/* renamed from: tencent.j8.c */
/* loaded from: classes.dex */
public class BorderDrawable extends Drawable {

    /* renamed from: b */
    public final Paint f11607b;

    /* renamed from: h */
    public float f11613h;

    /* renamed from: i */
    public int f11614i;

    /* renamed from: j */
    public int f11615j;

    /* renamed from: k */
    public int f11616k;

    /* renamed from: l */
    public int f11617l;

    /* renamed from: m */
    public int f11618m;

    /* renamed from: o */
    public ShapeAppearanceModel f11620o;

    /* renamed from: p */
    public ColorStateList f11621p;

    /* renamed from: a */
    public final ShapeAppearancePathProvider f11606a = ShapeAppearancePathProvider.C5080a.f19699a;

    /* renamed from: c */
    public final Path f11608c = new Path();

    /* renamed from: d */
    public final Rect f11609d = new Rect();

    /* renamed from: e */
    public final RectF f11610e = new RectF();

    /* renamed from: f */
    public final RectF f11611f = new RectF();

    /* renamed from: g */
    public final C2604b f11612g = new C2604b(null);

    /* renamed from: n */
    public boolean f11619n = true;

    /* compiled from: BorderDrawable.java */
    /* renamed from: tencent.j8.c$b */
    /* loaded from: classes.dex */
    public class C2604b extends Drawable.ConstantState {
        public C2604b(C2603a aVar) {
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return BorderDrawable.this;
        }
    }

    public BorderDrawable(ShapeAppearanceModel lVar) {
        this.f11620o = lVar;
        Paint paint = new Paint(1);
        this.f11607b = paint;
        paint.setStyle(Paint.Style.STROKE);
    }

    /* renamed from: a */
    public RectF m7798a() {
        this.f11611f.set(getBounds());
        return this.f11611f;
    }

    /* renamed from: b */
    public void m7797b(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.f11618m = colorStateList.getColorForState(getState(), this.f11618m);
        }
        this.f11621p = colorStateList;
        this.f11619n = true;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f11619n) {
            Paint paint = this.f11607b;
            Rect rect = this.f11609d;
            copyBounds(rect);
            float height = this.f11613h / rect.height();
            paint.setShader(new LinearGradient(0.0f, rect.top, 0.0f, rect.bottom, new int[]{ColorUtils.m8384a(this.f11614i, this.f11618m), ColorUtils.m8384a(this.f11615j, this.f11618m), ColorUtils.m8384a(ColorUtils.m8382c(this.f11615j, 0), this.f11618m), ColorUtils.m8384a(ColorUtils.m8382c(this.f11617l, 0), this.f11618m), ColorUtils.m8384a(this.f11617l, this.f11618m), ColorUtils.m8384a(this.f11616k, this.f11618m)}, new float[]{0.0f, height, 0.5f, 0.5f, 1.0f - height, 1.0f}, Shader.TileMode.CLAMP));
            this.f11619n = false;
        }
        float strokeWidth = this.f11607b.getStrokeWidth() / 2.0f;
        copyBounds(this.f11609d);
        this.f11610e.set(this.f11609d);
        float min = Math.min(this.f11620o.f19667e.mo3851a(m7798a()), this.f11610e.width() / 2.0f);
        if (this.f11620o.m3846d(m7798a())) {
            this.f11610e.inset(strokeWidth, strokeWidth);
            canvas.drawRoundRect(this.f11610e, min, min, this.f11607b);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f11612g;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f11613h > 0.0f ? -3 : -2;
    }

    @Override // android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(Outline outline) {
        if (this.f11620o.m3846d(m7798a())) {
            outline.setRoundRect(getBounds(), this.f11620o.f19667e.mo3851a(m7798a()));
            return;
        }
        copyBounds(this.f11609d);
        this.f11610e.set(this.f11609d);
        this.f11606a.m3837a(this.f11620o, 1.0f, this.f11610e, this.f11608c);
        if (this.f11608c.isConvex()) {
            outline.setConvexPath(this.f11608c);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        if (!this.f11620o.m3846d(m7798a())) {
            return true;
        }
        int round = Math.round(this.f11613h);
        rect.set(round, round, round, round);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.f11621p;
        return (colorStateList != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.f11619n = true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        int colorForState;
        ColorStateList colorStateList = this.f11621p;
        if (!(colorStateList == null || (colorForState = colorStateList.getColorForState(iArr, this.f11618m)) == this.f11618m)) {
            this.f11619n = true;
            this.f11618m = colorForState;
        }
        if (this.f11619n) {
            invalidateSelf();
        }
        return this.f11619n;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f11607b.setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f11607b.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
