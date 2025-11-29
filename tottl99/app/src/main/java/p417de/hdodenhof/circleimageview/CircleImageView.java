package p417de.hdodenhof.circleimageview;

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

/* renamed from: de.hdodenhof.circleimageview.CircleImageView */
/* loaded from: classes2.dex */
public class CircleImageView extends ImageView {

    /* renamed from: a */
    private static final ImageView.ScaleType f26208a = ImageView.ScaleType.CENTER_CROP;

    /* renamed from: b */
    private static final Bitmap.Config f26209b = Bitmap.Config.ARGB_8888;

    /* renamed from: c */
    private final RectF f26210c;

    /* renamed from: d */
    private final RectF f26211d;

    /* renamed from: e */
    private final Matrix f26212e;

    /* renamed from: f */
    private final Paint f26213f;

    /* renamed from: g */
    private final Paint f26214g;

    /* renamed from: h */
    private final Paint f26215h;

    /* renamed from: i */
    private int f26216i;

    /* renamed from: j */
    private int f26217j;

    /* renamed from: k */
    private int f26218k;

    /* renamed from: l */
    private Bitmap f26219l;

    /* renamed from: m */
    private BitmapShader f26220m;

    /* renamed from: n */
    private int f26221n;

    /* renamed from: o */
    private int f26222o;

    /* renamed from: p */
    private float f26223p;

    /* renamed from: q */
    private float f26224q;

    /* renamed from: r */
    private ColorFilter f26225r;

    /* renamed from: s */
    private boolean f26226s;

    /* renamed from: t */
    private boolean f26227t;

    /* renamed from: u */
    private boolean f26228u;

    /* renamed from: v */
    private boolean f26229v;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: de.hdodenhof.circleimageview.CircleImageView$b */
    /* loaded from: classes2.dex */
    public class C7048b extends ViewOutlineProvider {
        private C7048b() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            if (CircleImageView.this.f26229v) {
                ViewOutlineProvider.BACKGROUND.getOutline(view, outline);
                return;
            }
            Rect rect = new Rect();
            CircleImageView.this.f26211d.roundOut(rect);
            outline.setRoundRect(rect, rect.width() / 2.0f);
        }
    }

    public CircleImageView(Context context) {
        super(context);
        this.f26210c = new RectF();
        this.f26211d = new RectF();
        this.f26212e = new Matrix();
        this.f26213f = new Paint();
        this.f26214g = new Paint();
        this.f26215h = new Paint();
        this.f26216i = -16777216;
        this.f26217j = 0;
        this.f26218k = 0;
        m30208g();
    }

    public CircleImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CircleImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f26210c = new RectF();
        this.f26211d = new RectF();
        this.f26212e = new Matrix();
        this.f26213f = new Paint();
        this.f26214g = new Paint();
        this.f26215h = new Paint();
        this.f26216i = -16777216;
        this.f26217j = 0;
        this.f26218k = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C7049a.f26231a, i, 0);
        this.f26217j = obtainStyledAttributes.getDimensionPixelSize(C7049a.f26234d, 0);
        this.f26216i = obtainStyledAttributes.getColor(C7049a.f26232b, -16777216);
        this.f26228u = obtainStyledAttributes.getBoolean(C7049a.f26233c, false);
        this.f26218k = obtainStyledAttributes.getColor(C7049a.f26235e, 0);
        obtainStyledAttributes.recycle();
        m30208g();
    }

    /* renamed from: c */
    private void m30204c() {
        Paint paint = this.f26213f;
        if (paint != null) {
            paint.setColorFilter(this.f26225r);
        }
    }

    /* renamed from: d */
    private RectF m30205d() {
        int width;
        int height;
        int min = Math.min((getWidth() - getPaddingLeft()) - getPaddingRight(), (getHeight() - getPaddingTop()) - getPaddingBottom());
        float paddingLeft = getPaddingLeft() + ((width - min) / 2.0f);
        float paddingTop = getPaddingTop() + ((height - min) / 2.0f);
        float f = min;
        return new RectF(paddingLeft, paddingTop, paddingLeft + f, f + paddingTop);
    }

    /* renamed from: e */
    private Bitmap m30206e(Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        try {
            Bitmap createBitmap = drawable instanceof ColorDrawable ? Bitmap.createBitmap(2, 2, f26209b) : Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), f26209b);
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
    private boolean m30207f(float f, float f2) {
        return this.f26211d.isEmpty() || Math.pow((double) (f - this.f26211d.centerX()), 2.0d) + Math.pow((double) (f2 - this.f26211d.centerY()), 2.0d) <= Math.pow((double) this.f26224q, 2.0d);
    }

    /* renamed from: g */
    private void m30208g() {
        super.setScaleType(f26208a);
        this.f26226s = true;
        if (Build.VERSION.SDK_INT >= 21) {
            setOutlineProvider(new C7048b());
        }
        if (this.f26227t) {
            m30210i();
            this.f26227t = false;
        }
    }

    /* renamed from: h */
    private void m30209h() {
        this.f26219l = this.f26229v ? null : m30206e(getDrawable());
        m30210i();
    }

    /* renamed from: i */
    private void m30210i() {
        int i;
        if (!this.f26226s) {
            this.f26227t = true;
        } else if (getWidth() == 0 && getHeight() == 0) {
        } else {
            if (this.f26219l == null) {
                invalidate();
                return;
            }
            Bitmap bitmap = this.f26219l;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            this.f26220m = new BitmapShader(bitmap, tileMode, tileMode);
            this.f26213f.setAntiAlias(true);
            this.f26213f.setDither(true);
            this.f26213f.setFilterBitmap(true);
            this.f26213f.setShader(this.f26220m);
            this.f26214g.setStyle(Paint.Style.STROKE);
            this.f26214g.setAntiAlias(true);
            this.f26214g.setColor(this.f26216i);
            this.f26214g.setStrokeWidth(this.f26217j);
            this.f26215h.setStyle(Paint.Style.FILL);
            this.f26215h.setAntiAlias(true);
            this.f26215h.setColor(this.f26218k);
            this.f26222o = this.f26219l.getHeight();
            this.f26221n = this.f26219l.getWidth();
            this.f26211d.set(m30205d());
            this.f26224q = Math.min((this.f26211d.height() - this.f26217j) / 2.0f, (this.f26211d.width() - this.f26217j) / 2.0f);
            this.f26210c.set(this.f26211d);
            if (!this.f26228u && (i = this.f26217j) > 0) {
                this.f26210c.inset(i - 1.0f, i - 1.0f);
            }
            this.f26223p = Math.min(this.f26210c.height() / 2.0f, this.f26210c.width() / 2.0f);
            m30204c();
            m30211j();
            invalidate();
        }
    }

    /* renamed from: j */
    private void m30211j() {
        float width;
        float height;
        this.f26212e.set(null);
        float f = 0.0f;
        if (this.f26221n * this.f26210c.height() > this.f26210c.width() * this.f26222o) {
            width = this.f26210c.height() / this.f26222o;
            f = (this.f26210c.width() - (this.f26221n * width)) * 0.5f;
            height = 0.0f;
        } else {
            width = this.f26210c.width() / this.f26221n;
            height = (this.f26210c.height() - (this.f26222o * width)) * 0.5f;
        }
        this.f26212e.setScale(width, width);
        Matrix matrix = this.f26212e;
        RectF rectF = this.f26210c;
        matrix.postTranslate(((int) (f + 0.5f)) + rectF.left, ((int) (height + 0.5f)) + rectF.top);
        this.f26220m.setLocalMatrix(this.f26212e);
    }

    public int getBorderColor() {
        return this.f26216i;
    }

    public int getBorderWidth() {
        return this.f26217j;
    }

    public int getCircleBackgroundColor() {
        return this.f26218k;
    }

    @Override // android.widget.ImageView
    public ColorFilter getColorFilter() {
        return this.f26225r;
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return f26208a;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.f26229v) {
            super.onDraw(canvas);
        } else if (this.f26219l == null) {
        } else {
            if (this.f26218k != 0) {
                canvas.drawCircle(this.f26210c.centerX(), this.f26210c.centerY(), this.f26223p, this.f26215h);
            }
            canvas.drawCircle(this.f26210c.centerX(), this.f26210c.centerY(), this.f26223p, this.f26213f);
            if (this.f26217j <= 0) {
                return;
            }
            canvas.drawCircle(this.f26211d.centerX(), this.f26211d.centerY(), this.f26224q, this.f26214g);
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        m30210i();
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.f26229v ? super.onTouchEvent(motionEvent) : m30207f(motionEvent.getX(), motionEvent.getY()) && super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.ImageView
    public void setAdjustViewBounds(boolean z) {
        if (!z) {
            return;
        }
        throw new IllegalArgumentException("adjustViewBounds not supported.");
    }

    public void setBorderColor(int i) {
        if (i == this.f26216i) {
            return;
        }
        this.f26216i = i;
        this.f26214g.setColor(i);
        invalidate();
    }

    public void setBorderOverlay(boolean z) {
        if (z == this.f26228u) {
            return;
        }
        this.f26228u = z;
        m30210i();
    }

    public void setBorderWidth(int i) {
        if (i == this.f26217j) {
            return;
        }
        this.f26217j = i;
        m30210i();
    }

    public void setCircleBackgroundColor(int i) {
        if (i == this.f26218k) {
            return;
        }
        this.f26218k = i;
        this.f26215h.setColor(i);
        invalidate();
    }

    /* renamed from: setCircleBackgroundColorResource */
    public void m32904x2e2e11d1(int i) {
        setCircleBackgroundColor(getContext().getResources().getColor(i));
    }

    @Override // android.widget.ImageView
    public void setColorFilter(ColorFilter colorFilter) {
        if (colorFilter == this.f26225r) {
            return;
        }
        this.f26225r = colorFilter;
        m30204c();
        invalidate();
    }

    /* renamed from: setDisableCircularTransformation */
    public void m32903xe7de7b4e(boolean z) {
        if (this.f26229v == z) {
            return;
        }
        this.f26229v = z;
        m30209h();
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        m30209h();
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        m30209h();
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        super.setImageResource(i);
        m30209h();
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        m30209h();
    }

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        super.setPadding(i, i2, i3, i4);
        m30210i();
    }

    @Override // android.view.View
    public void setPaddingRelative(int i, int i2, int i3, int i4) {
        super.setPaddingRelative(i, i2, i3, i4);
        m30210i();
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (scaleType == f26208a) {
            return;
        }
        throw new IllegalArgumentException(String.format("ScaleType %s not supported.", scaleType));
    }
}
