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
    private static final ImageView.ScaleType f29057a = ImageView.ScaleType.CENTER_CROP;

    /* renamed from: b */
    private static final Bitmap.Config f29058b = Bitmap.Config.ARGB_8888;

    /* renamed from: c */
    private final RectF f29059c;

    /* renamed from: d */
    private final RectF f29060d;

    /* renamed from: e */
    private final Matrix f29061e;

    /* renamed from: f */
    private final Paint f29062f;

    /* renamed from: g */
    private final Paint f29063g;

    /* renamed from: h */
    private final Paint f29064h;

    /* renamed from: i */
    private int f29065i;

    /* renamed from: j */
    private int f29066j;

    /* renamed from: k */
    private int f29067k;

    /* renamed from: l */
    private Bitmap f29068l;

    /* renamed from: m */
    private BitmapShader f29069m;

    /* renamed from: n */
    private int f29070n;

    /* renamed from: o */
    private int f29071o;

    /* renamed from: p */
    private float f29072p;

    /* renamed from: q */
    private float f29073q;

    /* renamed from: r */
    private ColorFilter f29074r;

    /* renamed from: s */
    private boolean f29075s;

    /* renamed from: t */
    private boolean f29076t;

    /* renamed from: u */
    private boolean f29077u;

    /* renamed from: v */
    private boolean f29078v;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: de.hdodenhof.circleimageview.CircleImageView$b */
    /* loaded from: classes2.dex */
    public class C7075b extends ViewOutlineProvider {
        private C7075b() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            if (CircleImageView.this.f29078v) {
                ViewOutlineProvider.BACKGROUND.getOutline(view, outline);
                return;
            }
            Rect rect = new Rect();
            CircleImageView.this.f29060d.roundOut(rect);
            outline.setRoundRect(rect, rect.width() / 2.0f);
        }
    }

    public CircleImageView(Context context) {
        super(context);
        this.f29059c = new RectF();
        this.f29060d = new RectF();
        this.f29061e = new Matrix();
        this.f29062f = new Paint();
        this.f29063g = new Paint();
        this.f29064h = new Paint();
        this.f29065i = -16777216;
        this.f29066j = 0;
        this.f29067k = 0;
        m2249g();
    }

    public CircleImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CircleImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f29059c = new RectF();
        this.f29060d = new RectF();
        this.f29061e = new Matrix();
        this.f29062f = new Paint();
        this.f29063g = new Paint();
        this.f29064h = new Paint();
        this.f29065i = -16777216;
        this.f29066j = 0;
        this.f29067k = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C7076a.f29080a, i, 0);
        this.f29066j = obtainStyledAttributes.getDimensionPixelSize(C7076a.f29083d, 0);
        this.f29065i = obtainStyledAttributes.getColor(C7076a.f29081b, -16777216);
        this.f29077u = obtainStyledAttributes.getBoolean(C7076a.f29082c, false);
        this.f29067k = obtainStyledAttributes.getColor(C7076a.f29084e, 0);
        obtainStyledAttributes.recycle();
        m2249g();
    }

    /* renamed from: c */
    private void m2253c() {
        Paint paint = this.f29062f;
        if (paint != null) {
            paint.setColorFilter(this.f29074r);
        }
    }

    /* renamed from: d */
    private RectF m2252d() {
        int width;
        int height;
        int min = Math.min((getWidth() - getPaddingLeft()) - getPaddingRight(), (getHeight() - getPaddingTop()) - getPaddingBottom());
        float paddingLeft = getPaddingLeft() + ((width - min) / 2.0f);
        float paddingTop = getPaddingTop() + ((height - min) / 2.0f);
        float f = min;
        return new RectF(paddingLeft, paddingTop, paddingLeft + f, f + paddingTop);
    }

    /* renamed from: e */
    private Bitmap m2251e(Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        try {
            Bitmap createBitmap = drawable instanceof ColorDrawable ? Bitmap.createBitmap(2, 2, f29058b) : Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), f29058b);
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
    private boolean m2250f(float f, float f2) {
        return this.f29060d.isEmpty() || Math.pow((double) (f - this.f29060d.centerX()), 2.0d) + Math.pow((double) (f2 - this.f29060d.centerY()), 2.0d) <= Math.pow((double) this.f29073q, 2.0d);
    }

    /* renamed from: g */
    private void m2249g() {
        super.setScaleType(f29057a);
        this.f29075s = true;
        if (Build.VERSION.SDK_INT >= 21) {
            setOutlineProvider(new C7075b());
        }
        if (this.f29076t) {
            m2247i();
            this.f29076t = false;
        }
    }

    /* renamed from: h */
    private void m2248h() {
        this.f29068l = this.f29078v ? null : m2251e(getDrawable());
        m2247i();
    }

    /* renamed from: i */
    private void m2247i() {
        int i;
        if (!this.f29075s) {
            this.f29076t = true;
        } else if (getWidth() == 0 && getHeight() == 0) {
        } else {
            if (this.f29068l == null) {
                invalidate();
                return;
            }
            Bitmap bitmap = this.f29068l;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            this.f29069m = new BitmapShader(bitmap, tileMode, tileMode);
            this.f29062f.setAntiAlias(true);
            this.f29062f.setDither(true);
            this.f29062f.setFilterBitmap(true);
            this.f29062f.setShader(this.f29069m);
            this.f29063g.setStyle(Paint.Style.STROKE);
            this.f29063g.setAntiAlias(true);
            this.f29063g.setColor(this.f29065i);
            this.f29063g.setStrokeWidth(this.f29066j);
            this.f29064h.setStyle(Paint.Style.FILL);
            this.f29064h.setAntiAlias(true);
            this.f29064h.setColor(this.f29067k);
            this.f29071o = this.f29068l.getHeight();
            this.f29070n = this.f29068l.getWidth();
            this.f29060d.set(m2252d());
            this.f29073q = Math.min((this.f29060d.height() - this.f29066j) / 2.0f, (this.f29060d.width() - this.f29066j) / 2.0f);
            this.f29059c.set(this.f29060d);
            if (!this.f29077u && (i = this.f29066j) > 0) {
                this.f29059c.inset(i - 1.0f, i - 1.0f);
            }
            this.f29072p = Math.min(this.f29059c.height() / 2.0f, this.f29059c.width() / 2.0f);
            m2253c();
            m2246j();
            invalidate();
        }
    }

    /* renamed from: j */
    private void m2246j() {
        float width;
        float height;
        this.f29061e.set(null);
        float f = 0.0f;
        if (this.f29070n * this.f29059c.height() > this.f29059c.width() * this.f29071o) {
            width = this.f29059c.height() / this.f29071o;
            f = (this.f29059c.width() - (this.f29070n * width)) * 0.5f;
            height = 0.0f;
        } else {
            width = this.f29059c.width() / this.f29070n;
            height = (this.f29059c.height() - (this.f29071o * width)) * 0.5f;
        }
        this.f29061e.setScale(width, width);
        Matrix matrix = this.f29061e;
        RectF rectF = this.f29059c;
        matrix.postTranslate(((int) (f + 0.5f)) + rectF.left, ((int) (height + 0.5f)) + rectF.top);
        this.f29069m.setLocalMatrix(this.f29061e);
    }

    public int getBorderColor() {
        return this.f29065i;
    }

    public int getBorderWidth() {
        return this.f29066j;
    }

    public int getCircleBackgroundColor() {
        return this.f29067k;
    }

    @Override // android.widget.ImageView
    public ColorFilter getColorFilter() {
        return this.f29074r;
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return f29057a;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.f29078v) {
            super.onDraw(canvas);
        } else if (this.f29068l == null) {
        } else {
            if (this.f29067k != 0) {
                canvas.drawCircle(this.f29059c.centerX(), this.f29059c.centerY(), this.f29072p, this.f29064h);
            }
            canvas.drawCircle(this.f29059c.centerX(), this.f29059c.centerY(), this.f29072p, this.f29062f);
            if (this.f29066j <= 0) {
                return;
            }
            canvas.drawCircle(this.f29060d.centerX(), this.f29060d.centerY(), this.f29073q, this.f29063g);
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        m2247i();
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.f29078v ? super.onTouchEvent(motionEvent) : m2250f(motionEvent.getX(), motionEvent.getY()) && super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.ImageView
    public void setAdjustViewBounds(boolean z) {
        if (!z) {
            return;
        }
        throw new IllegalArgumentException("adjustViewBounds not supported.");
    }

    public void setBorderColor(int i) {
        if (i == this.f29065i) {
            return;
        }
        this.f29065i = i;
        this.f29063g.setColor(i);
        invalidate();
    }

    public void setBorderOverlay(boolean z) {
        if (z == this.f29077u) {
            return;
        }
        this.f29077u = z;
        m2247i();
    }

    public void setBorderWidth(int i) {
        if (i == this.f29066j) {
            return;
        }
        this.f29066j = i;
        m2247i();
    }

    public void setCircleBackgroundColor(int i) {
        if (i == this.f29067k) {
            return;
        }
        this.f29067k = i;
        this.f29064h.setColor(i);
        invalidate();
    }

    /* renamed from: setCircleBackgroundColorResource */
    public void m2245x2e2e11d1(int i) {
        setCircleBackgroundColor(getContext().getResources().getColor(i));
    }

    @Override // android.widget.ImageView
    public void setColorFilter(ColorFilter colorFilter) {
        if (colorFilter == this.f29074r) {
            return;
        }
        this.f29074r = colorFilter;
        m2253c();
        invalidate();
    }

    /* renamed from: setDisableCircularTransformation */
    public void m2244xe7de7b4e(boolean z) {
        if (this.f29078v == z) {
            return;
        }
        this.f29078v = z;
        m2248h();
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        m2248h();
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        m2248h();
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        super.setImageResource(i);
        m2248h();
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        m2248h();
    }

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        super.setPadding(i, i2, i3, i4);
        m2247i();
    }

    @Override // android.view.View
    public void setPaddingRelative(int i, int i2, int i3, int i4) {
        super.setPaddingRelative(i, i2, i3, i4);
        m2247i();
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (scaleType == f29057a) {
            return;
        }
        throw new IllegalArgumentException(String.format("ScaleType %s not supported.", scaleType));
    }
}
