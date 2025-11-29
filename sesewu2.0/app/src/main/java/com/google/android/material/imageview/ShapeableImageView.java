package com.google.android.material.imageview;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.appcompat.widget.AppCompatImageView;
import tencent.p333k.AppCompatResources;
import tencent.p559r8.AbsoluteCornerSize;
import tencent.p559r8.MaterialShapeDrawable;
import tencent.p559r8.ShapeAppearanceModel;
import tencent.p559r8.ShapeAppearancePathProvider;
import tencent.p559r8.Shapeable;
import tencent.p651u7.C5582a;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p745x8.MaterialThemeOverlay;

/* loaded from: classes.dex */
public class ShapeableImageView extends AppCompatImageView implements Shapeable {

    /* renamed from: c */
    public final ShapeAppearancePathProvider f2232c;

    /* renamed from: d */
    public final RectF f2233d;

    /* renamed from: e */
    public final RectF f2234e;

    /* renamed from: f */
    public final Paint f2235f;

    /* renamed from: g */
    public final Paint f2236g;

    /* renamed from: h */
    public final Path f2237h;

    /* renamed from: i */
    public ColorStateList f2238i;

    /* renamed from: j */
    public MaterialShapeDrawable f2239j;

    /* renamed from: k */
    public ShapeAppearanceModel f2240k;

    /* renamed from: l */
    public float f2241l;

    /* renamed from: m */
    public Path f2242m;

    /* renamed from: n */
    public int f2243n;

    /* renamed from: o */
    public int f2244o;

    /* renamed from: p */
    public int f2245p;

    /* renamed from: q */
    public int f2246q;

    /* renamed from: r */
    public int f2247r;

    /* renamed from: s */
    public int f2248s;

    /* renamed from: t */
    public boolean f2249t;

    @TargetApi(21)
    /* renamed from: com.google.android.material.imageview.ShapeableImageView$a */
    /* loaded from: classes.dex */
    public class C0398a extends ViewOutlineProvider {

        /* renamed from: a */
        public final Rect f2250a = new Rect();

        public C0398a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            ShapeableImageView shapeableImageView = ShapeableImageView.this;
            if (shapeableImageView.f2240k != null) {
                if (shapeableImageView.f2239j == null) {
                    shapeableImageView.f2239j = new MaterialShapeDrawable(ShapeableImageView.this.f2240k);
                }
                ShapeableImageView.this.f2233d.round(this.f2250a);
                ShapeableImageView.this.f2239j.setBounds(this.f2250a);
                ShapeableImageView.this.f2239j.getOutline(outline);
            }
        }
    }

    public ShapeableImageView(Context context) {
        this(context, null, 0);
    }

    /* renamed from: c */
    public final boolean m11757c() {
        return (this.f2247r == Integer.MIN_VALUE && this.f2248s == Integer.MIN_VALUE) ? false : true;
    }

    /* renamed from: d */
    public final boolean m11756d() {
        return getLayoutDirection() == 1;
    }

    /* renamed from: e */
    public final void m11755e(int i, int i2) {
        this.f2233d.set(getPaddingLeft(), getPaddingTop(), i - getPaddingRight(), i2 - getPaddingBottom());
        this.f2232c.m3837a(this.f2240k, 1.0f, this.f2233d, this.f2237h);
        this.f2242m.rewind();
        this.f2242m.addPath(this.f2237h);
        this.f2234e.set(0.0f, 0.0f, i, i2);
        this.f2242m.addRect(this.f2234e, Path.Direction.CCW);
    }

    public int getContentPaddingBottom() {
        return this.f2246q;
    }

    public final int getContentPaddingEnd() {
        int i = this.f2248s;
        return i != Integer.MIN_VALUE ? i : m11756d() ? this.f2243n : this.f2245p;
    }

    public int getContentPaddingLeft() {
        int i;
        int i2;
        if (m11757c()) {
            if (m11756d() && (i2 = this.f2248s) != Integer.MIN_VALUE) {
                return i2;
            }
            if (!m11756d() && (i = this.f2247r) != Integer.MIN_VALUE) {
                return i;
            }
        }
        return this.f2243n;
    }

    public int getContentPaddingRight() {
        int i;
        int i2;
        if (m11757c()) {
            if (m11756d() && (i2 = this.f2247r) != Integer.MIN_VALUE) {
                return i2;
            }
            if (!m11756d() && (i = this.f2248s) != Integer.MIN_VALUE) {
                return i;
            }
        }
        return this.f2245p;
    }

    public final int getContentPaddingStart() {
        int i = this.f2247r;
        return i != Integer.MIN_VALUE ? i : m11756d() ? this.f2245p : this.f2243n;
    }

    public int getContentPaddingTop() {
        return this.f2244o;
    }

    @Override // android.view.View
    public int getPaddingBottom() {
        return super.getPaddingBottom() - getContentPaddingBottom();
    }

    @Override // android.view.View
    public int getPaddingEnd() {
        return super.getPaddingEnd() - getContentPaddingEnd();
    }

    @Override // android.view.View
    public int getPaddingLeft() {
        return super.getPaddingLeft() - getContentPaddingLeft();
    }

    @Override // android.view.View
    public int getPaddingRight() {
        return super.getPaddingRight() - getContentPaddingRight();
    }

    @Override // android.view.View
    public int getPaddingStart() {
        return super.getPaddingStart() - getContentPaddingStart();
    }

    @Override // android.view.View
    public int getPaddingTop() {
        return super.getPaddingTop() - getContentPaddingTop();
    }

    public ShapeAppearanceModel getShapeAppearanceModel() {
        return this.f2240k;
    }

    public ColorStateList getStrokeColor() {
        return this.f2238i;
    }

    public float getStrokeWidth() {
        return this.f2241l;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        setLayerType(2, null);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        setLayerType(0, null);
        super.onDetachedFromWindow();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawPath(this.f2242m, this.f2236g);
        if (this.f2238i != null) {
            this.f2235f.setStrokeWidth(this.f2241l);
            int colorForState = this.f2238i.getColorForState(getDrawableState(), this.f2238i.getDefaultColor());
            if (this.f2241l > 0.0f && colorForState != 0) {
                this.f2235f.setColor(colorForState);
                canvas.drawPath(this.f2237h, this.f2235f);
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (!this.f2249t && isLayoutDirectionResolved()) {
            this.f2249t = true;
            if (isPaddingRelative() || m11757c()) {
                setPaddingRelative(super.getPaddingStart(), super.getPaddingTop(), super.getPaddingEnd(), super.getPaddingBottom());
            } else {
                setPadding(super.getPaddingLeft(), super.getPaddingTop(), super.getPaddingRight(), super.getPaddingBottom());
            }
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        m11755e(i, i2);
    }

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        super.setPadding(getContentPaddingLeft() + i, getContentPaddingTop() + i2, getContentPaddingRight() + i3, getContentPaddingBottom() + i4);
    }

    @Override // android.view.View
    public void setPaddingRelative(int i, int i2, int i3, int i4) {
        super.setPaddingRelative(getContentPaddingStart() + i, getContentPaddingTop() + i2, getContentPaddingEnd() + i3, getContentPaddingBottom() + i4);
    }

    @Override // tencent.p559r8.Shapeable
    public void setShapeAppearanceModel(ShapeAppearanceModel lVar) {
        this.f2240k = lVar;
        MaterialShapeDrawable hVar = this.f2239j;
        if (hVar != null) {
            hVar.f19615a.f19637a = lVar;
            hVar.invalidateSelf();
        }
        m11755e(getWidth(), getHeight());
        invalidate();
        invalidateOutline();
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        this.f2238i = colorStateList;
        invalidate();
    }

    public void setStrokeColorResource(int i) {
        Context context = getContext();
        ThreadLocal<TypedValue> threadLocal = AppCompatResources.f12326a;
        setStrokeColor(context.getColorStateList(i));
    }

    public void setStrokeWidth(float f) {
        if (this.f2241l != f) {
            this.f2241l = f;
            invalidate();
        }
    }

    public void setStrokeWidthResource(int i) {
        setStrokeWidth(getResources().getDimensionPixelSize(i));
    }

    public ShapeableImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ShapeableImageView(Context context, AttributeSet attributeSet, int i) {
        super(MaterialThemeOverlay.m1260a(context, attributeSet, i, 2131755811), attributeSet, i);
        this.f2232c = ShapeAppearancePathProvider.C5080a.f19699a;
        this.f2237h = new Path();
        this.f2249t = false;
        Context context2 = getContext();
        Paint paint = new Paint();
        this.f2236g = paint;
        paint.setAntiAlias(true);
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.f2233d = new RectF();
        this.f2234e = new RectF();
        this.f2242m = new Path();
        TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, C5582a.f21228R, i, 2131755811);
        this.f2238i = AnimatorSetCompat.m2368M(context2, obtainStyledAttributes, 9);
        this.f2241l = obtainStyledAttributes.getDimensionPixelSize(10, 0);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f2243n = dimensionPixelSize;
        this.f2244o = dimensionPixelSize;
        this.f2245p = dimensionPixelSize;
        this.f2246q = dimensionPixelSize;
        this.f2243n = obtainStyledAttributes.getDimensionPixelSize(3, dimensionPixelSize);
        this.f2244o = obtainStyledAttributes.getDimensionPixelSize(6, dimensionPixelSize);
        this.f2245p = obtainStyledAttributes.getDimensionPixelSize(4, dimensionPixelSize);
        this.f2246q = obtainStyledAttributes.getDimensionPixelSize(1, dimensionPixelSize);
        this.f2247r = obtainStyledAttributes.getDimensionPixelSize(5, Integer.MIN_VALUE);
        this.f2248s = obtainStyledAttributes.getDimensionPixelSize(2, Integer.MIN_VALUE);
        obtainStyledAttributes.recycle();
        Paint paint2 = new Paint();
        this.f2235f = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setAntiAlias(true);
        this.f2240k = ShapeAppearanceModel.m3848b(context2, attributeSet, i, 2131755811, new AbsoluteCornerSize(0)).m3844a();
        setOutlineProvider(new C0398a());
    }
}
