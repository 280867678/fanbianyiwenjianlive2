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
import com.niming.weipa.C5205R;

/* loaded from: classes2.dex */
public class CircleImageView extends ImageView {

    /* renamed from: a */
    private static final ImageView.ScaleType f32728a = ImageView.ScaleType.CENTER_CROP;

    /* renamed from: b */
    private static final Bitmap.Config f32729b = Bitmap.Config.ARGB_8888;

    /* renamed from: c */
    private static final int f32730c = 2;

    /* renamed from: d */
    private static final int f32731d = 0;

    /* renamed from: e */
    private static final int f32732e = -16777216;

    /* renamed from: f */
    private static final int f32733f = 0;

    /* renamed from: g */
    private static final boolean f32734g = false;

    /* renamed from: A */
    private boolean f32735A;

    /* renamed from: h */
    private final RectF f32736h;

    /* renamed from: i */
    private final RectF f32737i;

    /* renamed from: j */
    private final Matrix f32738j;

    /* renamed from: k */
    private final Paint f32739k;

    /* renamed from: l */
    private final Paint f32740l;

    /* renamed from: m */
    private final Paint f32741m;

    /* renamed from: n */
    private int f32742n;

    /* renamed from: o */
    private int f32743o;

    /* renamed from: p */
    private int f32744p;

    /* renamed from: q */
    private Bitmap f32745q;

    /* renamed from: r */
    private BitmapShader f32746r;

    /* renamed from: s */
    private int f32747s;

    /* renamed from: t */
    private int f32748t;

    /* renamed from: u */
    private float f32749u;

    /* renamed from: v */
    private float f32750v;

    /* renamed from: w */
    private ColorFilter f32751w;

    /* renamed from: x */
    private boolean f32752x;

    /* renamed from: y */
    private boolean f32753y;

    /* renamed from: z */
    private boolean f32754z;

    public CircleImageView(Context context) {
        super(context);
        this.f32736h = new RectF();
        this.f32737i = new RectF();
        this.f32738j = new Matrix();
        this.f32739k = new Paint();
        this.f32740l = new Paint();
        this.f32741m = new Paint();
        this.f32742n = -16777216;
        this.f32743o = 0;
        this.f32744p = 0;
        m6369c();
    }

    public CircleImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CircleImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f32736h = new RectF();
        this.f32737i = new RectF();
        this.f32738j = new Matrix();
        this.f32739k = new Paint();
        this.f32740l = new Paint();
        this.f32741m = new Paint();
        this.f32742n = -16777216;
        this.f32743o = 0;
        this.f32744p = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5205R.styleable.CircleImageView, i, 0);
        this.f32743o = obtainStyledAttributes.getDimensionPixelSize(2, 0);
        this.f32742n = obtainStyledAttributes.getColor(0, -16777216);
        this.f32754z = obtainStyledAttributes.getBoolean(1, false);
        if (obtainStyledAttributes.hasValue(3)) {
            this.f32744p = obtainStyledAttributes.getColor(3, 0);
        } else if (obtainStyledAttributes.hasValue(4)) {
            this.f32744p = obtainStyledAttributes.getColor(4, 0);
        }
        obtainStyledAttributes.recycle();
        m6369c();
    }

    /* renamed from: c */
    private void m6369c() {
        super.setScaleType(f32728a);
        this.f32752x = true;
        if (Build.VERSION.SDK_INT >= 21) {
            setOutlineProvider(new C6576a());
        }
        if (this.f32753y) {
            m6366f();
            this.f32753y = false;
        }
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return f32728a;
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (scaleType != f32728a) {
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
        if (this.f32735A) {
            super.onDraw(canvas);
        } else if (this.f32745q != null) {
            if (this.f32744p != 0) {
                canvas.drawCircle(this.f32736h.centerX(), this.f32736h.centerY(), this.f32749u, this.f32741m);
            }
            canvas.drawCircle(this.f32736h.centerX(), this.f32736h.centerY(), this.f32749u, this.f32739k);
            if (this.f32743o > 0) {
                canvas.drawCircle(this.f32737i.centerX(), this.f32737i.centerY(), this.f32750v, this.f32740l);
            }
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        m6366f();
    }

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        super.setPadding(i, i2, i3, i4);
        m6366f();
    }

    @Override // android.view.View
    public void setPaddingRelative(int i, int i2, int i3, int i4) {
        super.setPaddingRelative(i, i2, i3, i4);
        m6366f();
    }

    public int getBorderColor() {
        return this.f32742n;
    }

    public void setBorderColor(@ColorInt int i) {
        if (i != this.f32742n) {
            this.f32742n = i;
            this.f32740l.setColor(this.f32742n);
            invalidate();
        }
    }

    @Deprecated
    public void setBorderColorResource(@ColorRes int i) {
        setBorderColor(getContext().getResources().getColor(i));
    }

    public int getCircleBackgroundColor() {
        return this.f32744p;
    }

    public void setCircleBackgroundColor(@ColorInt int i) {
        if (i != this.f32744p) {
            this.f32744p = i;
            this.f32741m.setColor(i);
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
        return this.f32743o;
    }

    public void setBorderWidth(int i) {
        if (i != this.f32743o) {
            this.f32743o = i;
            m6366f();
        }
    }

    /* renamed from: a */
    public boolean m6373a() {
        return this.f32754z;
    }

    public void setBorderOverlay(boolean z) {
        if (z != this.f32754z) {
            this.f32754z = z;
            m6366f();
        }
    }

    /* renamed from: b */
    public boolean m6370b() {
        return this.f32735A;
    }

    public void setDisableCircularTransformation(boolean z) {
        if (this.f32735A != z) {
            this.f32735A = z;
            m6367e();
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        m6367e();
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        m6367e();
    }

    @Override // android.widget.ImageView
    public void setImageResource(@DrawableRes int i) {
        super.setImageResource(i);
        m6367e();
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        m6367e();
    }

    @Override // android.widget.ImageView
    public void setColorFilter(ColorFilter colorFilter) {
        if (colorFilter != this.f32751w) {
            this.f32751w = colorFilter;
            m6368d();
            invalidate();
        }
    }

    @Override // android.widget.ImageView
    public ColorFilter getColorFilter() {
        return this.f32751w;
    }

    /* renamed from: d */
    private void m6368d() {
        Paint paint = this.f32739k;
        if (paint != null) {
            paint.setColorFilter(this.f32751w);
        }
    }

    /* renamed from: a */
    private Bitmap m6372a(Drawable drawable) {
        Bitmap bitmap;
        if (drawable == null) {
            return null;
        }
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        try {
            if (drawable instanceof ColorDrawable) {
                bitmap = Bitmap.createBitmap(2, 2, f32729b);
            } else {
                bitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), f32729b);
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
    private void m6367e() {
        if (this.f32735A) {
            this.f32745q = null;
        } else {
            this.f32745q = m6372a(getDrawable());
        }
        m6366f();
    }

    /* renamed from: f */
    private void m6366f() {
        int i;
        if (!this.f32752x) {
            this.f32753y = true;
        } else if (getWidth() != 0 || getHeight() != 0) {
            Bitmap bitmap = this.f32745q;
            if (bitmap == null) {
                invalidate();
                return;
            }
            this.f32746r = new BitmapShader(bitmap, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP);
            this.f32739k.setAntiAlias(true);
            this.f32739k.setShader(this.f32746r);
            this.f32740l.setStyle(Paint.Style.STROKE);
            this.f32740l.setAntiAlias(true);
            this.f32740l.setColor(this.f32742n);
            this.f32740l.setStrokeWidth(this.f32743o);
            this.f32741m.setStyle(Paint.Style.FILL);
            this.f32741m.setAntiAlias(true);
            this.f32741m.setColor(this.f32744p);
            this.f32748t = this.f32745q.getHeight();
            this.f32747s = this.f32745q.getWidth();
            this.f32737i.set(m6365g());
            this.f32750v = Math.min((this.f32737i.height() - this.f32743o) / 2.0f, (this.f32737i.width() - this.f32743o) / 2.0f);
            this.f32736h.set(this.f32737i);
            if (!this.f32754z && (i = this.f32743o) > 0) {
                this.f32736h.inset(i - 1.0f, i - 1.0f);
            }
            this.f32749u = Math.min(this.f32736h.height() / 2.0f, this.f32736h.width() / 2.0f);
            m6368d();
            m6364h();
            invalidate();
        }
    }

    /* renamed from: g */
    private RectF m6365g() {
        int width;
        int height;
        int min = Math.min((getWidth() - getPaddingLeft()) - getPaddingRight(), (getHeight() - getPaddingTop()) - getPaddingBottom());
        float paddingLeft = getPaddingLeft() + ((width - min) / 2.0f);
        float paddingTop = getPaddingTop() + ((height - min) / 2.0f);
        float f = min;
        return new RectF(paddingLeft, paddingTop, paddingLeft + f, f + paddingTop);
    }

    /* renamed from: h */
    private void m6364h() {
        float f;
        float f2;
        this.f32738j.set(null);
        float f3 = 0.0f;
        if (this.f32747s * this.f32736h.height() > this.f32736h.width() * this.f32748t) {
            f2 = this.f32736h.height() / this.f32748t;
            f = (this.f32736h.width() - (this.f32747s * f2)) * 0.5f;
        } else {
            f2 = this.f32736h.width() / this.f32747s;
            f3 = (this.f32736h.height() - (this.f32748t * f2)) * 0.5f;
            f = 0.0f;
        }
        this.f32738j.setScale(f2, f2);
        this.f32738j.postTranslate(((int) (f + 0.5f)) + this.f32736h.left, ((int) (f3 + 0.5f)) + this.f32736h.top);
        this.f32746r.setLocalMatrix(this.f32738j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @RequiresApi(api = 21)
    /* renamed from: com.niming.weipa.widget.CircleImageView$a */
    /* loaded from: classes2.dex */
    public class C6576a extends ViewOutlineProvider {
        private C6576a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            Rect rect = new Rect();
            CircleImageView.this.f32737i.roundOut(rect);
            outline.setRoundRect(rect, rect.width() / 2.0f);
        }
    }
}
