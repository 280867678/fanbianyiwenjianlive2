package de.hdodenhof.circleimageview;

import android.annotation.SuppressLint;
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
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;

/* loaded from: classes2.dex */
public class CircleImageView extends ImageView {

    /* renamed from: a */
    private static final ImageView.ScaleType f29815a = ImageView.ScaleType.CENTER_CROP;

    /* renamed from: b */
    private static final Bitmap.Config f29816b = Bitmap.Config.ARGB_8888;

    /* renamed from: c */
    private final RectF f29817c;

    /* renamed from: d */
    private final RectF f29818d;

    /* renamed from: e */
    private final Matrix f29819e;

    /* renamed from: f */
    private final Paint f29820f;

    /* renamed from: g */
    private final Paint f29821g;

    /* renamed from: h */
    private final Paint f29822h;

    /* renamed from: i */
    private int f29823i;

    /* renamed from: j */
    private int f29824j;

    /* renamed from: k */
    private int f29825k;

    /* renamed from: l */
    private Bitmap f29826l;

    /* renamed from: m */
    private BitmapShader f29827m;

    /* renamed from: n */
    private int f29828n;

    /* renamed from: o */
    private int f29829o;

    /* renamed from: p */
    private float f29830p;

    /* renamed from: q */
    private float f29831q;

    /* renamed from: r */
    private ColorFilter f29832r;

    /* renamed from: s */
    private boolean f29833s;

    /* renamed from: t */
    private boolean f29834t;

    /* renamed from: u */
    private boolean f29835u;

    /* renamed from: v */
    private boolean f29836v;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: de.hdodenhof.circleimageview.CircleImageView$b */
    /* loaded from: classes2.dex */
    public class C7417b extends ViewOutlineProvider {
        private C7417b() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            if (CircleImageView.this.f29836v) {
                ViewOutlineProvider.BACKGROUND.getOutline(view, outline);
                return;
            }
            Rect rect = new Rect();
            CircleImageView.this.f29818d.roundOut(rect);
            outline.setRoundRect(rect, rect.width() / 2.0f);
        }
    }

    public CircleImageView(Context context) {
        super(context);
        this.f29817c = new RectF();
        this.f29818d = new RectF();
        this.f29819e = new Matrix();
        this.f29820f = new Paint();
        this.f29821g = new Paint();
        this.f29822h = new Paint();
        this.f29823i = -16777216;
        this.f29824j = 0;
        this.f29825k = 0;
        m2378g();
    }

    public CircleImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CircleImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f29817c = new RectF();
        this.f29818d = new RectF();
        this.f29819e = new Matrix();
        this.f29820f = new Paint();
        this.f29821g = new Paint();
        this.f29822h = new Paint();
        this.f29823i = -16777216;
        this.f29824j = 0;
        this.f29825k = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C7418a.f29838a, i, 0);
        this.f29824j = obtainStyledAttributes.getDimensionPixelSize(C7418a.f29841d, 0);
        this.f29823i = obtainStyledAttributes.getColor(C7418a.f29839b, -16777216);
        this.f29835u = obtainStyledAttributes.getBoolean(C7418a.f29840c, false);
        this.f29825k = obtainStyledAttributes.getColor(C7418a.f29842e, 0);
        obtainStyledAttributes.recycle();
        m2378g();
    }

    /* renamed from: c */
    private void m2382c() {
        Paint paint = this.f29820f;
        if (paint != null) {
            paint.setColorFilter(this.f29832r);
        }
    }

    /* renamed from: d */
    private RectF m2381d() {
        int width;
        int height;
        int min = Math.min((getWidth() - getPaddingLeft()) - getPaddingRight(), (getHeight() - getPaddingTop()) - getPaddingBottom());
        float paddingLeft = getPaddingLeft() + ((width - min) / 2.0f);
        float paddingTop = getPaddingTop() + ((height - min) / 2.0f);
        float f = min;
        return new RectF(paddingLeft, paddingTop, paddingLeft + f, f + paddingTop);
    }

    /* renamed from: e */
    private Bitmap m2380e(Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        try {
            Bitmap createBitmap = drawable instanceof ColorDrawable ? Bitmap.createBitmap(2, 2, f29816b) : Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), f29816b);
            Canvas canvas = new Canvas(createBitmap);
            drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            drawable.draw(canvas);
            return createBitmap;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: f */
    private boolean m2379f(float f, float f2) {
        return this.f29818d.isEmpty() || Math.pow((double) (f - this.f29818d.centerX()), 2.0d) + Math.pow((double) (f2 - this.f29818d.centerY()), 2.0d) <= Math.pow((double) this.f29831q, 2.0d);
    }

    /* renamed from: g */
    private void m2378g() {
        super.setScaleType(f29815a);
        this.f29833s = true;
        if (Build.VERSION.SDK_INT >= 21) {
            setOutlineProvider(new C7417b());
        }
        if (this.f29834t) {
            m2376i();
            this.f29834t = false;
        }
    }

    /* renamed from: h */
    private void m2377h() {
        this.f29826l = this.f29836v ? null : m2380e(getDrawable());
        m2376i();
    }

    /* renamed from: i */
    private void m2376i() {
        int i;
        if (!this.f29833s) {
            this.f29834t = true;
        } else if (getWidth() == 0 && getHeight() == 0) {
        } else {
            if (this.f29826l == null) {
                invalidate();
                return;
            }
            Bitmap bitmap = this.f29826l;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            this.f29827m = new BitmapShader(bitmap, tileMode, tileMode);
            this.f29820f.setAntiAlias(true);
            this.f29820f.setDither(true);
            this.f29820f.setFilterBitmap(true);
            this.f29820f.setShader(this.f29827m);
            this.f29821g.setStyle(Paint.Style.STROKE);
            this.f29821g.setAntiAlias(true);
            this.f29821g.setColor(this.f29823i);
            this.f29821g.setStrokeWidth(this.f29824j);
            this.f29822h.setStyle(Paint.Style.FILL);
            this.f29822h.setAntiAlias(true);
            this.f29822h.setColor(this.f29825k);
            this.f29829o = this.f29826l.getHeight();
            this.f29828n = this.f29826l.getWidth();
            this.f29818d.set(m2381d());
            this.f29831q = Math.min((this.f29818d.height() - this.f29824j) / 2.0f, (this.f29818d.width() - this.f29824j) / 2.0f);
            this.f29817c.set(this.f29818d);
            if (!this.f29835u && (i = this.f29824j) > 0) {
                this.f29817c.inset(i - 1.0f, i - 1.0f);
            }
            this.f29830p = Math.min(this.f29817c.height() / 2.0f, this.f29817c.width() / 2.0f);
            m2382c();
            m2375j();
            invalidate();
        }
    }

    /* renamed from: j */
    private void m2375j() {
        float width;
        float height;
        this.f29819e.set(null);
        float f = 0.0f;
        if (this.f29828n * this.f29817c.height() > this.f29817c.width() * this.f29829o) {
            width = this.f29817c.height() / this.f29829o;
            f = (this.f29817c.width() - (this.f29828n * width)) * 0.5f;
            height = 0.0f;
        } else {
            width = this.f29817c.width() / this.f29828n;
            height = (this.f29817c.height() - (this.f29829o * width)) * 0.5f;
        }
        this.f29819e.setScale(width, width);
        Matrix matrix = this.f29819e;
        RectF rectF = this.f29817c;
        matrix.postTranslate(((int) (f + 0.5f)) + rectF.left, ((int) (height + 0.5f)) + rectF.top);
        this.f29827m.setLocalMatrix(this.f29819e);
    }

    public int getBorderColor() {
        return this.f29823i;
    }

    public int getBorderWidth() {
        return this.f29824j;
    }

    public int getCircleBackgroundColor() {
        return this.f29825k;
    }

    @Override // android.widget.ImageView
    public ColorFilter getColorFilter() {
        return this.f29832r;
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return f29815a;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.f29836v) {
            super.onDraw(canvas);
        } else if (this.f29826l == null) {
        } else {
            if (this.f29825k != 0) {
                canvas.drawCircle(this.f29817c.centerX(), this.f29817c.centerY(), this.f29830p, this.f29822h);
            }
            canvas.drawCircle(this.f29817c.centerX(), this.f29817c.centerY(), this.f29830p, this.f29820f);
            if (this.f29824j <= 0) {
                return;
            }
            canvas.drawCircle(this.f29818d.centerX(), this.f29818d.centerY(), this.f29831q, this.f29821g);
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        m2376i();
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.f29836v ? super.onTouchEvent(motionEvent) : m2379f(motionEvent.getX(), motionEvent.getY()) && super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.ImageView
    public void setAdjustViewBounds(boolean z) {
        if (!z) {
            return;
        }
        throw new IllegalArgumentException("adjustViewBounds not supported.");
    }

    public void setBorderColor(int i) {
        if (i == this.f29823i) {
            return;
        }
        this.f29823i = i;
        this.f29821g.setColor(i);
        invalidate();
    }

    public void setBorderOverlay(boolean z) {
        if (z == this.f29835u) {
            return;
        }
        this.f29835u = z;
        m2376i();
    }

    public void setBorderWidth(int i) {
        if (i == this.f29824j) {
            return;
        }
        this.f29824j = i;
        m2376i();
    }

    public void setCircleBackgroundColor(int i) {
        if (i == this.f29825k) {
            return;
        }
        this.f29825k = i;
        this.f29822h.setColor(i);
        invalidate();
    }

    /* renamed from: setCircleBackgroundColorResource */
    public void m2374x2e2e11d1(int i) {
        setCircleBackgroundColor(getContext().getResources().getColor(i));
    }

    @Override // android.widget.ImageView
    public void setColorFilter(ColorFilter colorFilter) {
        if (colorFilter == this.f29832r) {
            return;
        }
        this.f29832r = colorFilter;
        m2382c();
        invalidate();
    }

    /* renamed from: setDisableCircularTransformation */
    public void m2373xe7de7b4e(boolean z) {
        if (this.f29836v == z) {
            return;
        }
        this.f29836v = z;
        m2377h();
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        m2377h();
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        m2377h();
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        super.setImageResource(i);
        m2377h();
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        m2377h();
    }

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        super.setPadding(i, i2, i3, i4);
        m2376i();
    }

    @Override // android.view.View
    public void setPaddingRelative(int i, int i2, int i3, int i4) {
        super.setPaddingRelative(i, i2, i3, i4);
        m2376i();
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (scaleType == f29815a) {
            return;
        }
        throw new IllegalArgumentException(String.format("ScaleType %s not supported.", scaleType));
    }
}
