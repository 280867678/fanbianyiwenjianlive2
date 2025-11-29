package de.hdodenhof.circleimageview;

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
import android.support.annotation.AbstractC0213ak;
import android.support.annotation.AbstractC0237k;
import android.support.annotation.AbstractC0239m;
import android.support.annotation.AbstractC0242p;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;

/* loaded from: classes5.dex */
public class CircleImageView extends ImageView {

    /* renamed from: a */
    private static final ImageView.ScaleType f55586a = ImageView.ScaleType.CENTER_CROP;

    /* renamed from: b */
    private static final Bitmap.Config f55587b = Bitmap.Config.ARGB_8888;

    /* renamed from: c */
    private static final int f55588c = 2;

    /* renamed from: d */
    private static final int f55589d = 0;

    /* renamed from: e */
    private static final int f55590e = -16777216;

    /* renamed from: f */
    private static final int f55591f = 0;

    /* renamed from: g */
    private static final boolean f55592g = false;

    /* renamed from: A */
    private boolean f55593A;

    /* renamed from: h */
    private final RectF f55594h;

    /* renamed from: i */
    private final RectF f55595i;

    /* renamed from: j */
    private final Matrix f55596j;

    /* renamed from: k */
    private final Paint f55597k;

    /* renamed from: l */
    private final Paint f55598l;

    /* renamed from: m */
    private final Paint f55599m;

    /* renamed from: n */
    private int f55600n;

    /* renamed from: o */
    private int f55601o;

    /* renamed from: p */
    private int f55602p;

    /* renamed from: q */
    private Bitmap f55603q;

    /* renamed from: r */
    private BitmapShader f55604r;

    /* renamed from: s */
    private int f55605s;

    /* renamed from: t */
    private int f55606t;

    /* renamed from: u */
    private float f55607u;

    /* renamed from: v */
    private float f55608v;

    /* renamed from: w */
    private ColorFilter f55609w;

    /* renamed from: x */
    private boolean f55610x;

    /* renamed from: y */
    private boolean f55611y;

    /* renamed from: z */
    private boolean f55612z;

    public CircleImageView(Context context) {
        super(context);
        this.f55594h = new RectF();
        this.f55595i = new RectF();
        this.f55596j = new Matrix();
        this.f55597k = new Paint();
        this.f55598l = new Paint();
        this.f55599m = new Paint();
        this.f55600n = -16777216;
        this.f55601o = 0;
        this.f55602p = 0;
        m18219c();
    }

    public CircleImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CircleImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f55594h = new RectF();
        this.f55595i = new RectF();
        this.f55596j = new Matrix();
        this.f55597k = new Paint();
        this.f55598l = new Paint();
        this.f55599m = new Paint();
        this.f55600n = -16777216;
        this.f55601o = 0;
        this.f55602p = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C17460R.styleable.CircleImageView, i, 0);
        this.f55601o = obtainStyledAttributes.getDimensionPixelSize(C17460R.styleable.CircleImageView_civ_border_width, 0);
        this.f55600n = obtainStyledAttributes.getColor(C17460R.styleable.CircleImageView_civ_border_color, -16777216);
        this.f55612z = obtainStyledAttributes.getBoolean(C17460R.styleable.CircleImageView_civ_border_overlay, false);
        if (obtainStyledAttributes.hasValue(C17460R.styleable.CircleImageView_civ_circle_background_color)) {
            this.f55602p = obtainStyledAttributes.getColor(C17460R.styleable.CircleImageView_civ_circle_background_color, 0);
        } else if (obtainStyledAttributes.hasValue(C17460R.styleable.CircleImageView_civ_fill_color)) {
            this.f55602p = obtainStyledAttributes.getColor(C17460R.styleable.CircleImageView_civ_fill_color, 0);
        }
        obtainStyledAttributes.recycle();
        m18219c();
    }

    /* renamed from: c */
    private void m18219c() {
        super.setScaleType(f55586a);
        this.f55610x = true;
        if (Build.VERSION.SDK_INT >= 21) {
            setOutlineProvider(new C17459a());
        }
        if (this.f55611y) {
            m18216f();
            this.f55611y = false;
        }
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return f55586a;
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (scaleType != f55586a) {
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
        if (this.f55593A) {
            super.onDraw(canvas);
        } else if (this.f55603q != null) {
            if (this.f55602p != 0) {
                canvas.drawCircle(this.f55594h.centerX(), this.f55594h.centerY(), this.f55607u, this.f55599m);
            }
            canvas.drawCircle(this.f55594h.centerX(), this.f55594h.centerY(), this.f55607u, this.f55597k);
            if (this.f55601o > 0) {
                canvas.drawCircle(this.f55595i.centerX(), this.f55595i.centerY(), this.f55608v, this.f55598l);
            }
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        m18216f();
    }

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        super.setPadding(i, i2, i3, i4);
        m18216f();
    }

    @Override // android.view.View
    public void setPaddingRelative(int i, int i2, int i3, int i4) {
        super.setPaddingRelative(i, i2, i3, i4);
        m18216f();
    }

    public int getBorderColor() {
        return this.f55600n;
    }

    public void setBorderColor(@AbstractC0237k int i) {
        if (i != this.f55600n) {
            this.f55600n = i;
            this.f55598l.setColor(this.f55600n);
            invalidate();
        }
    }

    @Deprecated
    public void setBorderColorResource(@AbstractC0239m int i) {
        setBorderColor(getContext().getResources().getColor(i));
    }

    public int getCircleBackgroundColor() {
        return this.f55602p;
    }

    public void setCircleBackgroundColor(@AbstractC0237k int i) {
        if (i != this.f55602p) {
            this.f55602p = i;
            this.f55599m.setColor(i);
            invalidate();
        }
    }

    public void setCircleBackgroundColorResource(@AbstractC0239m int i) {
        setCircleBackgroundColor(getContext().getResources().getColor(i));
    }

    @Deprecated
    public int getFillColor() {
        return getCircleBackgroundColor();
    }

    @Deprecated
    public void setFillColor(@AbstractC0237k int i) {
        setCircleBackgroundColor(i);
    }

    @Deprecated
    public void setFillColorResource(@AbstractC0239m int i) {
        setCircleBackgroundColorResource(i);
    }

    public int getBorderWidth() {
        return this.f55601o;
    }

    public void setBorderWidth(int i) {
        if (i != this.f55601o) {
            this.f55601o = i;
            m18216f();
        }
    }

    /* renamed from: a */
    public boolean m18223a() {
        return this.f55612z;
    }

    public void setBorderOverlay(boolean z) {
        if (z != this.f55612z) {
            this.f55612z = z;
            m18216f();
        }
    }

    /* renamed from: b */
    public boolean m18220b() {
        return this.f55593A;
    }

    public void setDisableCircularTransformation(boolean z) {
        if (this.f55593A != z) {
            this.f55593A = z;
            m18217e();
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        m18217e();
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        m18217e();
    }

    @Override // android.widget.ImageView
    public void setImageResource(@AbstractC0242p int i) {
        super.setImageResource(i);
        m18217e();
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        m18217e();
    }

    @Override // android.widget.ImageView
    public void setColorFilter(ColorFilter colorFilter) {
        if (colorFilter != this.f55609w) {
            this.f55609w = colorFilter;
            m18218d();
            invalidate();
        }
    }

    @Override // android.widget.ImageView
    public ColorFilter getColorFilter() {
        return this.f55609w;
    }

    /* renamed from: d */
    private void m18218d() {
        Paint paint = this.f55597k;
        if (paint != null) {
            paint.setColorFilter(this.f55609w);
        }
    }

    /* renamed from: a */
    private Bitmap m18222a(Drawable drawable) {
        Bitmap bitmap;
        if (drawable == null) {
            return null;
        }
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        try {
            if (drawable instanceof ColorDrawable) {
                bitmap = Bitmap.createBitmap(2, 2, f55587b);
            } else {
                bitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), f55587b);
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
    private void m18217e() {
        if (this.f55593A) {
            this.f55603q = null;
        } else {
            this.f55603q = m18222a(getDrawable());
        }
        m18216f();
    }

    /* renamed from: f */
    private void m18216f() {
        int i;
        if (!this.f55610x) {
            this.f55611y = true;
        } else if (getWidth() != 0 || getHeight() != 0) {
            Bitmap bitmap = this.f55603q;
            if (bitmap == null) {
                invalidate();
                return;
            }
            this.f55604r = new BitmapShader(bitmap, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP);
            this.f55597k.setAntiAlias(true);
            this.f55597k.setShader(this.f55604r);
            this.f55598l.setStyle(Paint.Style.STROKE);
            this.f55598l.setAntiAlias(true);
            this.f55598l.setColor(this.f55600n);
            this.f55598l.setStrokeWidth(this.f55601o);
            this.f55599m.setStyle(Paint.Style.FILL);
            this.f55599m.setAntiAlias(true);
            this.f55599m.setColor(this.f55602p);
            this.f55606t = this.f55603q.getHeight();
            this.f55605s = this.f55603q.getWidth();
            this.f55595i.set(m18215g());
            this.f55608v = Math.min((this.f55595i.height() - this.f55601o) / 2.0f, (this.f55595i.width() - this.f55601o) / 2.0f);
            this.f55594h.set(this.f55595i);
            if (!this.f55612z && (i = this.f55601o) > 0) {
                this.f55594h.inset(i - 1.0f, i - 1.0f);
            }
            this.f55607u = Math.min(this.f55594h.height() / 2.0f, this.f55594h.width() / 2.0f);
            m18218d();
            m18214h();
            invalidate();
        }
    }

    /* renamed from: g */
    private RectF m18215g() {
        int width;
        int height;
        int min = Math.min((getWidth() - getPaddingLeft()) - getPaddingRight(), (getHeight() - getPaddingTop()) - getPaddingBottom());
        float paddingLeft = getPaddingLeft() + ((width - min) / 2.0f);
        float paddingTop = getPaddingTop() + ((height - min) / 2.0f);
        float f = min;
        return new RectF(paddingLeft, paddingTop, paddingLeft + f, f + paddingTop);
    }

    /* renamed from: h */
    private void m18214h() {
        float f;
        float f2;
        this.f55596j.set(null);
        float f3 = 0.0f;
        if (this.f55605s * this.f55594h.height() > this.f55594h.width() * this.f55606t) {
            f2 = this.f55594h.height() / this.f55606t;
            f = (this.f55594h.width() - (this.f55605s * f2)) * 0.5f;
        } else {
            f2 = this.f55594h.width() / this.f55605s;
            f3 = (this.f55594h.height() - (this.f55606t * f2)) * 0.5f;
            f = 0.0f;
        }
        this.f55596j.setScale(f2, f2);
        this.f55596j.postTranslate(((int) (f + 0.5f)) + this.f55594h.left, ((int) (f3 + 0.5f)) + this.f55594h.top);
        this.f55604r.setLocalMatrix(this.f55596j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @AbstractC0213ak(m72228b = 21)
    /* renamed from: de.hdodenhof.circleimageview.CircleImageView$a */
    /* loaded from: classes5.dex */
    public class C17459a extends ViewOutlineProvider {
        private C17459a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            Rect rect = new Rect();
            CircleImageView.this.f55595i.roundOut(rect);
            outline.setRoundRect(rect, rect.width() / 2.0f);
        }
    }
}
