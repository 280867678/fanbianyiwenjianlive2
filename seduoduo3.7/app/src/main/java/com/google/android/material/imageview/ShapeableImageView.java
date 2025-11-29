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
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.Dimension;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.android.material.C3162R;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.shape.ShapeAppearancePathProvider;
import com.google.android.material.shape.Shapeable;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;

/* loaded from: classes.dex */
public class ShapeableImageView extends AppCompatImageView implements Shapeable {

    /* renamed from: c */
    public static final int f22926c = C3162R.C3169style.Widget_MaterialComponents_ShapeableImageView;

    /* renamed from: d */
    public final ShapeAppearancePathProvider f22927d;

    /* renamed from: e */
    public final RectF f22928e;

    /* renamed from: f */
    public final RectF f22929f;

    /* renamed from: g */
    public final Paint f22930g;

    /* renamed from: h */
    public final Paint f22931h;

    /* renamed from: i */
    public final Path f22932i;
    @Nullable

    /* renamed from: j */
    public ColorStateList f22933j;
    @Nullable

    /* renamed from: k */
    public MaterialShapeDrawable f22934k;

    /* renamed from: l */
    public ShapeAppearanceModel f22935l;
    @Dimension

    /* renamed from: m */
    public float f22936m;

    /* renamed from: n */
    public Path f22937n;
    @Dimension

    /* renamed from: o */
    public int f22938o;
    @Dimension

    /* renamed from: p */
    public int f22939p;
    @Dimension

    /* renamed from: q */
    public int f22940q;
    @Dimension

    /* renamed from: r */
    public int f22941r;
    @Dimension

    /* renamed from: s */
    public int f22942s;
    @Dimension

    /* renamed from: t */
    public int f22943t;

    /* renamed from: u */
    public boolean f22944u;

    @TargetApi(21)
    /* loaded from: classes.dex */
    class OutlineProvider extends ViewOutlineProvider {

        /* renamed from: a */
        public final Rect f22945a = new Rect();

        public OutlineProvider() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            if (ShapeableImageView.this.f22935l != null) {
                if (ShapeableImageView.this.f22934k == null) {
                    ShapeableImageView shapeableImageView = ShapeableImageView.this;
                    shapeableImageView.f22934k = new MaterialShapeDrawable(shapeableImageView.f22935l);
                }
                ShapeableImageView.this.f22928e.round(this.f22945a);
                ShapeableImageView.this.f22934k.setBounds(this.f22945a);
                ShapeableImageView.this.f22934k.getOutline(outline);
            }
        }
    }

    public ShapeableImageView(Context context) {
        this(context, null, 0);
    }

    /* renamed from: d */
    public final boolean m20677d() {
        return Build.VERSION.SDK_INT >= 17 && getLayoutDirection() == 1;
    }

    @Dimension
    public int getContentPaddingBottom() {
        return this.f22941r;
    }

    @Dimension
    public final int getContentPaddingEnd() {
        int i = this.f22943t;
        return i != Integer.MIN_VALUE ? i : m20677d() ? this.f22938o : this.f22940q;
    }

    @Dimension
    public int getContentPaddingLeft() {
        int i;
        int i2;
        if (m20684a()) {
            if (m20677d() && (i2 = this.f22943t) != Integer.MIN_VALUE) {
                return i2;
            }
            if (!m20677d() && (i = this.f22942s) != Integer.MIN_VALUE) {
                return i;
            }
        }
        return this.f22938o;
    }

    @Dimension
    public int getContentPaddingRight() {
        int i;
        int i2;
        if (m20684a()) {
            if (m20677d() && (i2 = this.f22942s) != Integer.MIN_VALUE) {
                return i2;
            }
            if (!m20677d() && (i = this.f22943t) != Integer.MIN_VALUE) {
                return i;
            }
        }
        return this.f22940q;
    }

    @Dimension
    public final int getContentPaddingStart() {
        int i = this.f22942s;
        return i != Integer.MIN_VALUE ? i : m20677d() ? this.f22940q : this.f22938o;
    }

    @Dimension
    public int getContentPaddingTop() {
        return this.f22939p;
    }

    @Override // android.view.View
    @Dimension
    public int getPaddingBottom() {
        return super.getPaddingBottom() - getContentPaddingBottom();
    }

    @Override // android.view.View
    @Dimension
    public int getPaddingEnd() {
        return super.getPaddingEnd() - getContentPaddingEnd();
    }

    @Override // android.view.View
    @Dimension
    public int getPaddingLeft() {
        return super.getPaddingLeft() - getContentPaddingLeft();
    }

    @Override // android.view.View
    @Dimension
    public int getPaddingRight() {
        return super.getPaddingRight() - getContentPaddingRight();
    }

    @Override // android.view.View
    @Dimension
    public int getPaddingStart() {
        return super.getPaddingStart() - getContentPaddingStart();
    }

    @Override // android.view.View
    @Dimension
    public int getPaddingTop() {
        return super.getPaddingTop() - getContentPaddingTop();
    }

    @Override // com.google.android.material.shape.Shapeable
    @NonNull
    public ShapeAppearanceModel getShapeAppearanceModel() {
        return this.f22935l;
    }

    @Nullable
    public ColorStateList getStrokeColor() {
        return this.f22933j;
    }

    @Dimension
    public float getStrokeWidth() {
        return this.f22936m;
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
        canvas.drawPath(this.f22937n, this.f22931h);
        m20682a(canvas);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (!this.f22944u) {
            if (Build.VERSION.SDK_INT <= 19 || isLayoutDirectionResolved()) {
                this.f22944u = true;
                if (Build.VERSION.SDK_INT < 21 || (!isPaddingRelative() && !m20684a())) {
                    setPadding(super.getPaddingLeft(), super.getPaddingTop(), super.getPaddingRight(), super.getPaddingBottom());
                } else {
                    setPaddingRelative(super.getPaddingStart(), super.getPaddingTop(), super.getPaddingEnd(), super.getPaddingBottom());
                }
            }
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        m20683a(i, i2);
    }

    @Override // android.view.View
    public void setPadding(@Dimension int i, @Dimension int i2, @Dimension int i3, @Dimension int i4) {
        super.setPadding(i + getContentPaddingLeft(), i2 + getContentPaddingTop(), i3 + getContentPaddingRight(), i4 + getContentPaddingBottom());
    }

    @Override // android.view.View
    public void setPaddingRelative(@Dimension int i, @Dimension int i2, @Dimension int i3, @Dimension int i4) {
        super.setPaddingRelative(i + getContentPaddingStart(), i2 + getContentPaddingTop(), i3 + getContentPaddingEnd(), i4 + getContentPaddingBottom());
    }

    @Override // com.google.android.material.shape.Shapeable
    public void setShapeAppearanceModel(@NonNull ShapeAppearanceModel shapeAppearanceModel) {
        this.f22935l = shapeAppearanceModel;
        MaterialShapeDrawable materialShapeDrawable = this.f22934k;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.setShapeAppearanceModel(shapeAppearanceModel);
        }
        m20683a(getWidth(), getHeight());
        invalidate();
        if (Build.VERSION.SDK_INT >= 21) {
            invalidateOutline();
        }
    }

    public void setStrokeColor(@Nullable ColorStateList colorStateList) {
        this.f22933j = colorStateList;
        invalidate();
    }

    public void setStrokeColorResource(@ColorRes int i) {
        setStrokeColor(AppCompatResources.m42476b(getContext(), i));
    }

    public void setStrokeWidth(@Dimension float f) {
        if (this.f22936m != f) {
            this.f22936m = f;
            invalidate();
        }
    }

    public void setStrokeWidthResource(@DimenRes int i) {
        setStrokeWidth(getResources().getDimensionPixelSize(i));
    }

    public ShapeableImageView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ShapeableImageView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(MaterialThemeOverlay.m19522b(context, attributeSet, i, f22926c), attributeSet, i);
        this.f22927d = ShapeAppearancePathProvider.m20075a();
        this.f22932i = new Path();
        this.f22944u = false;
        Context context2 = getContext();
        this.f22931h = new Paint();
        this.f22931h.setAntiAlias(true);
        this.f22931h.setColor(-1);
        this.f22931h.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.f22928e = new RectF();
        this.f22929f = new RectF();
        this.f22937n = new Path();
        TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, C3162R.styleable.ShapeableImageView, i, f22926c);
        this.f22933j = MaterialResources.m20256a(context2, obtainStyledAttributes, C3162R.styleable.ShapeableImageView_strokeColor);
        this.f22936m = obtainStyledAttributes.getDimensionPixelSize(C3162R.styleable.ShapeableImageView_strokeWidth, 0);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(C3162R.styleable.ShapeableImageView_contentPadding, 0);
        this.f22938o = dimensionPixelSize;
        this.f22939p = dimensionPixelSize;
        this.f22940q = dimensionPixelSize;
        this.f22941r = dimensionPixelSize;
        this.f22938o = obtainStyledAttributes.getDimensionPixelSize(C3162R.styleable.ShapeableImageView_contentPaddingLeft, dimensionPixelSize);
        this.f22939p = obtainStyledAttributes.getDimensionPixelSize(C3162R.styleable.ShapeableImageView_contentPaddingTop, dimensionPixelSize);
        this.f22940q = obtainStyledAttributes.getDimensionPixelSize(C3162R.styleable.ShapeableImageView_contentPaddingRight, dimensionPixelSize);
        this.f22941r = obtainStyledAttributes.getDimensionPixelSize(C3162R.styleable.ShapeableImageView_contentPaddingBottom, dimensionPixelSize);
        this.f22942s = obtainStyledAttributes.getDimensionPixelSize(C3162R.styleable.ShapeableImageView_contentPaddingStart, Integer.MIN_VALUE);
        this.f22943t = obtainStyledAttributes.getDimensionPixelSize(C3162R.styleable.ShapeableImageView_contentPaddingEnd, Integer.MIN_VALUE);
        obtainStyledAttributes.recycle();
        this.f22930g = new Paint();
        this.f22930g.setStyle(Paint.Style.STROKE);
        this.f22930g.setAntiAlias(true);
        this.f22935l = ShapeAppearanceModel.m20131a(context2, attributeSet, i, f22926c).m20111a();
        if (Build.VERSION.SDK_INT >= 21) {
            setOutlineProvider(new OutlineProvider());
        }
    }

    /* renamed from: a */
    public final boolean m20684a() {
        return (this.f22942s == Integer.MIN_VALUE && this.f22943t == Integer.MIN_VALUE) ? false : true;
    }

    /* renamed from: a */
    public final void m20683a(int i, int i2) {
        this.f22928e.set(getPaddingLeft(), getPaddingTop(), i - getPaddingRight(), i2 - getPaddingBottom());
        this.f22927d.m20069a(this.f22935l, 1.0f, this.f22928e, this.f22932i);
        this.f22937n.rewind();
        this.f22937n.addPath(this.f22932i);
        this.f22929f.set(0.0f, 0.0f, i, i2);
        this.f22937n.addRect(this.f22929f, Path.Direction.CCW);
    }

    /* renamed from: a */
    public final void m20682a(Canvas canvas) {
        if (this.f22933j != null) {
            this.f22930g.setStrokeWidth(this.f22936m);
            int colorForState = this.f22933j.getColorForState(getDrawableState(), this.f22933j.getDefaultColor());
            if (this.f22936m > 0.0f && colorForState != 0) {
                this.f22930g.setColor(colorForState);
                canvas.drawPath(this.f22932i, this.f22930g);
            }
        }
    }
}
