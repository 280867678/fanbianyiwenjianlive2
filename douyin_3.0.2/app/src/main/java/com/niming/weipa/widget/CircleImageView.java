package com.niming.weipa.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.RequiresApi;
import com.niming.weipa.C4800R;

/* loaded from: classes2.dex */
public class CircleImageView extends ImageView {

    /* renamed from: a */
    private static final ImageView.ScaleType f29211a = ImageView.ScaleType.CENTER_CROP;

    /* renamed from: b */
    private static final Bitmap.Config f29212b = Bitmap.Config.ARGB_8888;

    /* renamed from: c */
    private static final int f29213c = 2;

    /* renamed from: d */
    private static final int f29214d = 0;

    /* renamed from: e */
    private static final int f29215e = -16777216;

    /* renamed from: f */
    private static final int f29216f = 0;

    /* renamed from: g */
    private static final boolean f29217g = false;

    /* renamed from: A */
    private boolean f29218A;

    /* renamed from: h */
    private final RectF f29219h;

    /* renamed from: i */
    private final RectF f29220i;

    /* renamed from: j */
    private final Matrix f29221j;

    /* renamed from: k */
    private final Paint f29222k;

    /* renamed from: l */
    private final Paint f29223l;

    /* renamed from: m */
    private final Paint f29224m;

    /* renamed from: n */
    private int f29225n;

    /* renamed from: o */
    private int f29226o;

    /* renamed from: p */
    private int f29227p;

    /* renamed from: q */
    private Bitmap f29228q;

    /* renamed from: r */
    private BitmapShader f29229r;

    /* renamed from: s */
    private int f29230s;

    /* renamed from: t */
    private int f29231t;

    /* renamed from: u */
    private float f29232u;

    /* renamed from: v */
    private float f29233v;

    /* renamed from: w */
    private ColorFilter f29234w;

    /* renamed from: x */
    private boolean f29235x;

    /* renamed from: y */
    private boolean f29236y;

    /* renamed from: z */
    private boolean f29237z;

    public CircleImageView(Context context) {
        super(context);
        this.f29219h = new RectF();
        this.f29220i = new RectF();
        this.f29221j = new Matrix();
        this.f29222k = new Paint();
        this.f29223l = new Paint();
        this.f29224m = new Paint();
        this.f29225n = -16777216;
        this.f29226o = 0;
        this.f29227p = 0;
        m6320c();
    }

    public CircleImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CircleImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f29219h = new RectF();
        this.f29220i = new RectF();
        this.f29221j = new Matrix();
        this.f29222k = new Paint();
        this.f29223l = new Paint();
        this.f29224m = new Paint();
        this.f29225n = -16777216;
        this.f29226o = 0;
        this.f29227p = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4800R.styleable.CircleImageView, i, 0);
        this.f29226o = obtainStyledAttributes.getDimensionPixelSize(2, 0);
        this.f29225n = obtainStyledAttributes.getColor(0, -16777216);
        this.f29237z = obtainStyledAttributes.getBoolean(1, false);
        if (obtainStyledAttributes.hasValue(3)) {
            this.f29227p = obtainStyledAttributes.getColor(3, 0);
        } else if (obtainStyledAttributes.hasValue(4)) {
            this.f29227p = obtainStyledAttributes.getColor(4, 0);
        }
        obtainStyledAttributes.recycle();
        m6320c();
    }

    /* renamed from: c */
    private void m6320c() {
        super.setScaleType(f29211a);
        this.f29235x = true;
        if (Build.VERSION.SDK_INT >= 21) {
            setOutlineProvider(new C5533a());
        }
        if (this.f29236y) {
            m6317f();
            this.f29236y = false;
        }
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return f29211a;
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (scaleType != f29211a) {
            throw new IllegalArgumentException(String.format("ScaleType %s not supported.", scaleType));
        }
    }

    @Override // android.widget.ImageView
    public void setAdjustViewBounds(boolean z) {
        if (z) {
            throw new IllegalArgumentException("adjustViewBounds not supported.");
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.f29218A) {
            super.onDraw(canvas);
        } else if (this.f29228q != null) {
            if (this.f29227p != 0) {
                canvas.drawCircle(this.f29219h.centerX(), this.f29219h.centerY(), this.f29232u, this.f29224m);
            }
            canvas.drawCircle(this.f29219h.centerX(), this.f29219h.centerY(), this.f29232u, this.f29222k);
            if (this.f29226o > 0) {
                canvas.drawCircle(this.f29220i.centerX(), this.f29220i.centerY(), this.f29233v, this.f29223l);
            }
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        m6317f();
    }

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        super.setPadding(i, i2, i3, i4);
        m6317f();
    }

    @Override // android.view.View
    public void setPaddingRelative(int i, int i2, int i3, int i4) {
        super.setPaddingRelative(i, i2, i3, i4);
        m6317f();
    }

    public int getBorderColor() {
        return this.f29225n;
    }

    public void setBorderColor(@ColorInt int i) {
        if (i != this.f29225n) {
            this.f29225n = i;
            this.f29223l.setColor(this.f29225n);
            invalidate();
        }
    }

    @Deprecated
    public void setBorderColorResource(@ColorRes int i) {
        setBorderColor(getContext().getResources().getColor(i));
    }

    public int getCircleBackgroundColor() {
        return this.f29227p;
    }

    public void setCircleBackgroundColor(@ColorInt int i) {
        if (i != this.f29227p) {
            this.f29227p = i;
            this.f29224m.setColor(i);
            invalidate();
        }
    }

    public void setCircleBackgroundColorResource(@ColorRes int i) {
        setCircleBackgroundColor(getContext().getResources().getColor(i));
    }

    @Deprecated
    public int getFillColor() {
        return getCircleBackgroundColor();
    }

    @Deprecated
    public void setFillColor(@ColorInt int i) {
        setCircleBackgroundColor(i);
    }

    @Deprecated
    public void setFillColorResource(@ColorRes int i) {
        setCircleBackgroundColorResource(i);
    }

    public int getBorderWidth() {
        return this.f29226o;
    }

    public void setBorderWidth(int i) {
        if (i != this.f29226o) {
            this.f29226o = i;
            m6317f();
        }
    }

    /* renamed from: a */
    public boolean m6324a() {
        return this.f29237z;
    }

    public void setBorderOverlay(boolean z) {
        if (z != this.f29237z) {
            this.f29237z = z;
            m6317f();
        }
    }

    /* renamed from: b */
    public boolean m6321b() {
        return this.f29218A;
    }

    public void setDisableCircularTransformation(boolean z) {
        if (this.f29218A != z) {
            this.f29218A = z;
            m6318e();
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        m6318e();
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        m6318e();
    }

    @Override // android.widget.ImageView
    public void setImageResource(@DrawableRes int i) {
        super.setImageResource(i);
        m6318e();
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        m6318e();
    }

    @Override // android.widget.ImageView
    public void setColorFilter(ColorFilter colorFilter) {
        if (colorFilter != this.f29234w) {
            this.f29234w = colorFilter;
            m6319d();
            invalidate();
        }
    }

    @Override // android.widget.ImageView
    public ColorFilter getColorFilter() {
        return this.f29234w;
    }

    /* renamed from: d */
    private void m6319d() {
        Paint paint = this.f29222k;
        if (paint != null) {
            paint.setColorFilter(this.f29234w);
        }
    }

    /* renamed from: a */
    private Bitmap m6323a(Drawable drawable) {
        Bitmap bitmap;
        if (drawable == null) {
            return null;
        }
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        try {
            if (drawable instanceof ColorDrawable) {
                bitmap = Bitmap.createBitmap(2, 2, f29212b);
            } else {
                bitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), f29212b);
            }
            Canvas canvas = new Canvas(bitmap);
            drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            drawable.draw(canvas);
            return bitmap;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: e */
    private void m6318e() {
        if (this.f29218A) {
            this.f29228q = null;
        } else {
            this.f29228q = m6323a(getDrawable());
        }
        m6317f();
    }

    /* renamed from: f */
    private void m6317f() {
        int i;
        if (!this.f29235x) {
            this.f29236y = true;
        } else if (getWidth() != 0 || getHeight() != 0) {
            Bitmap bitmap = this.f29228q;
            if (bitmap == null) {
                invalidate();
                return;
            }
            this.f29229r = new BitmapShader(bitmap, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP);
            this.f29222k.setAntiAlias(true);
            this.f29222k.setShader(this.f29229r);
            this.f29223l.setStyle(Paint.Style.STROKE);
            this.f29223l.setAntiAlias(true);
            this.f29223l.setColor(this.f29225n);
            this.f29223l.setStrokeWidth(this.f29226o);
            this.f29224m.setStyle(Paint.Style.FILL);
            this.f29224m.setAntiAlias(true);
            this.f29224m.setColor(this.f29227p);
            this.f29231t = this.f29228q.getHeight();
            this.f29230s = this.f29228q.getWidth();
            this.f29220i.set(m6316g());
            this.f29233v = Math.min((this.f29220i.height() - this.f29226o) / 2.0f, (this.f29220i.width() - this.f29226o) / 2.0f);
            this.f29219h.set(this.f29220i);
            if (!this.f29237z && (i = this.f29226o) > 0) {
                this.f29219h.inset(i - 1.0f, i - 1.0f);
            }
            this.f29232u = Math.min(this.f29219h.height() / 2.0f, this.f29219h.width() / 2.0f);
            m6319d();
            m6315h();
            invalidate();
        }
    }

    /* renamed from: g */
    private RectF m6316g() {
        int width;
        int height;
        int min = Math.min((getWidth() - getPaddingLeft()) - getPaddingRight(), (getHeight() - getPaddingTop()) - getPaddingBottom());
        float paddingLeft = getPaddingLeft() + ((width - min) / 2.0f);
        float paddingTop = getPaddingTop() + ((height - min) / 2.0f);
        float f = min;
        return new RectF(paddingLeft, paddingTop, paddingLeft + f, f + paddingTop);
    }

    /* renamed from: h */
    private void m6315h() {
        float f;
        float f2;
        this.f29221j.set(null);
        float f3 = 0.0f;
        if (this.f29230s * this.f29219h.height() > this.f29219h.width() * this.f29231t) {
            f2 = this.f29219h.height() / this.f29231t;
            f = (this.f29219h.width() - (this.f29230s * f2)) * 0.5f;
        } else {
            f2 = this.f29219h.width() / this.f29230s;
            f3 = (this.f29219h.height() - (this.f29231t * f2)) * 0.5f;
            f = 0.0f;
        }
        this.f29221j.setScale(f2, f2);
        this.f29221j.postTranslate(((int) (f + 0.5f)) + this.f29219h.left, ((int) (f3 + 0.5f)) + this.f29219h.top);
        this.f29229r.setLocalMatrix(this.f29221j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @RequiresApi(api = 21)
    /* renamed from: com.niming.weipa.widget.CircleImageView$a */
    /* loaded from: classes2.dex */
    public class C5533a extends ViewOutlineProvider {
        private C5533a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            Rect rect = new Rect();
            CircleImageView.this.f29220i.roundOut(rect);
            outline.setRoundRect(rect, rect.width() / 2.0f);
        }
    }
}
