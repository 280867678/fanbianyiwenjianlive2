package com.zhihu.matisse.internal.p456ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.p022v7.widget.AppCompatImageView;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.ImageView;
import com.one.cucumber.utils.C10723w;
import com.zhihu.matisse.C17369R;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* renamed from: com.zhihu.matisse.internal.ui.widget.CropImageView */
/* loaded from: classes5.dex */
public class CropImageView extends AppCompatImageView {

    /* renamed from: M */
    private static Handler f55381M = new HandlerC17420a();

    /* renamed from: N */
    private static AbstractC17421b f55382N = null;

    /* renamed from: l */
    private static final float f55383l = 4.0f;

    /* renamed from: m */
    private static final int f55384m = 0;

    /* renamed from: n */
    private static final int f55385n = 1;

    /* renamed from: o */
    private static final int f55386o = 2;

    /* renamed from: p */
    private static final int f55387p = 3;

    /* renamed from: q */
    private static final int f55388q = 4;

    /* renamed from: r */
    private static final int f55389r = 1001;

    /* renamed from: s */
    private static final int f55390s = 1002;

    /* renamed from: A */
    private PointF f55391A;

    /* renamed from: B */
    private PointF f55392B;

    /* renamed from: C */
    private PointF f55393C;

    /* renamed from: D */
    private PointF f55394D;

    /* renamed from: E */
    private int f55395E;

    /* renamed from: F */
    private long f55396F;

    /* renamed from: G */
    private double f55397G;

    /* renamed from: H */
    private float f55398H;

    /* renamed from: I */
    private int f55399I;

    /* renamed from: J */
    private float f55400J;

    /* renamed from: K */
    private boolean f55401K;

    /* renamed from: L */
    private boolean f55402L;

    /* renamed from: a */
    private Style[] f55403a;

    /* renamed from: b */
    private int f55404b;

    /* renamed from: c */
    private int f55405c;

    /* renamed from: d */
    private int f55406d;

    /* renamed from: e */
    private int f55407e;

    /* renamed from: f */
    private int f55408f;

    /* renamed from: g */
    private int f55409g;

    /* renamed from: h */
    private Style f55410h;

    /* renamed from: i */
    private Paint f55411i;

    /* renamed from: j */
    private Path f55412j;

    /* renamed from: k */
    private RectF f55413k;

    /* renamed from: t */
    private int f55414t;

    /* renamed from: u */
    private int f55415u;

    /* renamed from: v */
    private int f55416v;

    /* renamed from: w */
    private int f55417w;

    /* renamed from: x */
    private Matrix f55418x;

    /* renamed from: y */
    private Matrix f55419y;

    /* renamed from: z */
    private PointF f55420z;

    /* renamed from: com.zhihu.matisse.internal.ui.widget.CropImageView$Style */
    /* loaded from: classes5.dex */
    public enum Style {
        RECTANGLE,
        CIRCLE
    }

    /* renamed from: com.zhihu.matisse.internal.ui.widget.CropImageView$b */
    /* loaded from: classes5.dex */
    public interface AbstractC17421b {
        /* renamed from: a */
        void mo18298a(File file);

        /* renamed from: b */
        void mo18297b(File file);
    }

    /* renamed from: a */
    private float m18334a(int i, int i2, int i3, int i4, boolean z) {
        float f = i3 / i;
        float f2 = i4 / i2;
        if (z) {
            if (f <= f2) {
                return f2;
            }
        } else if (f >= f2) {
            return f2;
        }
        return f;
    }

    public CropImageView(Context context) {
        this(context, null);
    }

    public CropImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CropImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f55403a = new Style[]{Style.RECTANGLE, Style.CIRCLE};
        this.f55404b = -1358954496;
        this.f55405c = -1434419072;
        this.f55406d = 1;
        this.f55407e = 250;
        this.f55408f = 250;
        this.f55409g = 0;
        this.f55410h = this.f55403a[this.f55409g];
        this.f55411i = new Paint();
        this.f55412j = new Path();
        this.f55413k = new RectF();
        this.f55418x = new Matrix();
        this.f55419y = new Matrix();
        this.f55420z = new PointF();
        this.f55391A = new PointF();
        this.f55392B = new PointF();
        this.f55393C = new PointF();
        this.f55394D = new PointF();
        this.f55395E = 0;
        this.f55396F = 0L;
        this.f55397G = 0.0d;
        this.f55398H = 1.0f;
        this.f55399I = 0;
        this.f55400J = f55383l;
        this.f55401K = false;
        this.f55402L = false;
        this.f55407e = (int) TypedValue.applyDimension(1, this.f55407e, getResources().getDisplayMetrics());
        this.f55408f = (int) TypedValue.applyDimension(1, this.f55408f, getResources().getDisplayMetrics());
        this.f55406d = (int) TypedValue.applyDimension(1, this.f55406d, getResources().getDisplayMetrics());
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C17369R.styleable.CropImageView);
        this.f55404b = obtainStyledAttributes.getColor(C17369R.styleable.CropImageView_cropMaskColor, this.f55404b);
        this.f55405c = obtainStyledAttributes.getColor(C17369R.styleable.CropImageView_cropBorderColor, this.f55405c);
        this.f55406d = obtainStyledAttributes.getDimensionPixelSize(C17369R.styleable.CropImageView_cropBorderWidth, this.f55406d);
        this.f55407e = obtainStyledAttributes.getDimensionPixelSize(C17369R.styleable.CropImageView_cropFocusWidth, this.f55407e);
        this.f55408f = obtainStyledAttributes.getDimensionPixelSize(C17369R.styleable.CropImageView_cropFocusHeight, this.f55408f);
        this.f55409g = obtainStyledAttributes.getInteger(C17369R.styleable.CropImageView_cropStyle, this.f55409g);
        this.f55410h = this.f55403a[this.f55409g];
        obtainStyledAttributes.recycle();
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    @Override // android.support.p022v7.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        m18325b();
    }

    @Override // android.support.p022v7.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        m18325b();
    }

    @Override // android.support.p022v7.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i) {
        super.setImageResource(i);
        m18325b();
    }

    @Override // android.support.p022v7.widget.AppCompatImageView, android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        m18325b();
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f55401K = true;
        m18325b();
    }

    /* renamed from: b */
    private void m18325b() {
        Drawable drawable = getDrawable();
        if (this.f55401K && drawable != null) {
            this.f55395E = 0;
            this.f55418x = getImageMatrix();
            int intrinsicWidth = drawable.getIntrinsicWidth();
            this.f55416v = intrinsicWidth;
            this.f55414t = intrinsicWidth;
            int intrinsicHeight = drawable.getIntrinsicHeight();
            this.f55417w = intrinsicHeight;
            this.f55415u = intrinsicHeight;
            int width = getWidth();
            int height = getHeight();
            this.f55394D = new PointF(width / 2, height / 2);
            if (this.f55410h == Style.CIRCLE) {
                int min = Math.min(this.f55407e, this.f55408f);
                this.f55407e = min;
                this.f55408f = min;
            }
            this.f55413k.left = this.f55394D.x - (this.f55407e / 2);
            this.f55413k.right = this.f55394D.x + (this.f55407e / 2);
            this.f55413k.top = this.f55394D.y - (this.f55408f / 2);
            RectF rectF = this.f55413k;
            float f = this.f55394D.y;
            int i = this.f55408f;
            rectF.bottom = f + (i / 2);
            float a = m18334a(this.f55414t, this.f55415u, this.f55407e, i, true);
            this.f55400J = f55383l * a;
            float a2 = m18334a(this.f55414t, this.f55415u, width, height, false);
            if (a2 > a) {
                a = a2;
            }
            this.f55418x.setScale(a, a, this.f55414t / 2, this.f55415u / 2);
            float[] fArr = new float[9];
            this.f55418x.getValues(fArr);
            this.f55418x.postTranslate(this.f55394D.x - (fArr[2] + ((this.f55414t * fArr[0]) / 2.0f)), this.f55394D.y - (fArr[5] + ((this.f55415u * fArr[4]) / 2.0f)));
            setImageMatrix(this.f55418x);
            invalidate();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (Style.RECTANGLE == this.f55410h) {
            this.f55412j.addRect(this.f55413k, Path.Direction.CCW);
            canvas.save();
            canvas.clipRect(0, 0, getWidth(), getHeight());
            canvas.clipPath(this.f55412j, Region.Op.DIFFERENCE);
            canvas.drawColor(this.f55404b);
            canvas.restore();
        } else if (Style.CIRCLE == this.f55410h) {
            this.f55412j.addCircle(this.f55394D.x, this.f55394D.y, Math.min((this.f55413k.right - this.f55413k.left) / 2.0f, (this.f55413k.bottom - this.f55413k.top) / 2.0f), Path.Direction.CCW);
            canvas.save();
            canvas.clipRect(0, 0, getWidth(), getHeight());
            canvas.clipPath(this.f55412j, Region.Op.DIFFERENCE);
            canvas.drawColor(this.f55404b);
            canvas.restore();
        }
        this.f55411i.setColor(this.f55405c);
        this.f55411i.setStyle(Paint.Style.STROKE);
        this.f55411i.setStrokeWidth(this.f55406d);
        this.f55411i.setAntiAlias(true);
        canvas.drawPath(this.f55412j, this.f55411i);
        this.f55412j.reset();
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x002b, code lost:
        if (r2 != 6) goto L16;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r22) {
        /*
            Method dump skipped, instructions count: 880
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zhihu.matisse.internal.p456ui.widget.CropImageView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* renamed from: c */
    private void m18324c() {
        float[] fArr = new float[9];
        this.f55418x.getValues(fArr);
        float abs = Math.abs(fArr[0]) + Math.abs(fArr[1]);
        float a = m18334a(this.f55416v, this.f55417w, this.f55407e, this.f55408f, true);
        this.f55400J = f55383l * a;
        if (abs < a) {
            float f = a / abs;
            this.f55418x.postScale(f, f);
            return;
        }
        float f2 = this.f55400J;
        if (abs > f2) {
            float f3 = f2 / abs;
            this.f55418x.postScale(f3, f3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004b  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m18323d() {
        /*
            r5 = this;
            android.graphics.RectF r0 = new android.graphics.RectF
            int r1 = r5.f55414t
            float r1 = (float) r1
            int r2 = r5.f55415u
            float r2 = (float) r2
            r3 = 0
            r0.<init>(r3, r3, r1, r2)
            android.graphics.Matrix r1 = r5.f55418x
            r1.mapRect(r0)
            float r1 = r0.left
            android.graphics.RectF r2 = r5.f55413k
            float r2 = r2.left
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 <= 0) goto L24
            float r1 = r0.left
            float r1 = -r1
            android.graphics.RectF r2 = r5.f55413k
            float r2 = r2.left
        L22:
            float r1 = r1 + r2
            goto L37
        L24:
            float r1 = r0.right
            android.graphics.RectF r2 = r5.f55413k
            float r2 = r2.right
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 >= 0) goto L36
            float r1 = r0.right
            float r1 = -r1
            android.graphics.RectF r2 = r5.f55413k
            float r2 = r2.right
            goto L22
        L36:
            r1 = 0
        L37:
            float r2 = r0.top
            android.graphics.RectF r4 = r5.f55413k
            float r4 = r4.top
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 <= 0) goto L4b
            float r0 = r0.top
            float r0 = -r0
            android.graphics.RectF r2 = r5.f55413k
            float r2 = r2.top
        L48:
            float r3 = r0 + r2
            goto L5d
        L4b:
            float r2 = r0.bottom
            android.graphics.RectF r4 = r5.f55413k
            float r4 = r4.bottom
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 >= 0) goto L5d
            float r0 = r0.bottom
            float r0 = -r0
            android.graphics.RectF r2 = r5.f55413k
            float r2 = r2.bottom
            goto L48
        L5d:
            android.graphics.Matrix r0 = r5.f55418x
            r0.postTranslate(r1, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zhihu.matisse.internal.p456ui.widget.CropImageView.m18323d():void");
    }

    /* renamed from: e */
    private float m18322e() {
        float[] fArr = new float[9];
        this.f55418x.getValues(fArr);
        return this.f55400J / (Math.abs(fArr[0]) + Math.abs(fArr[1]));
    }

    /* renamed from: a */
    private float m18335a(float f, float f2, float f3, float f4) {
        float f5 = f - f3;
        float f6 = f2 - f4;
        return (float) Math.sqrt((f5 * f5) + (f6 * f6));
    }

    /* renamed from: a */
    private float m18329a(PointF pointF, PointF pointF2) {
        return m18335a(pointF.x, pointF.y, pointF2.x, pointF2.y);
    }

    /* renamed from: a */
    private void m18336a(float f, float f2) {
        float[] fArr = new float[9];
        this.f55418x.getValues(fArr);
        float abs = Math.abs(fArr[0]) + Math.abs(fArr[1]);
        float a = m18334a(this.f55416v, this.f55417w, this.f55407e, this.f55408f, true);
        float f3 = this.f55400J;
        if (abs < f3) {
            float min = Math.min(a + abs, f3) / abs;
            this.f55418x.postScale(min, min, f, f2);
        } else {
            float f4 = a / abs;
            this.f55418x.postScale(f4, f4, f, f2);
            m18323d();
        }
        setImageMatrix(this.f55418x);
    }

    /* renamed from: a */
    public Bitmap m18333a(int i, int i2, boolean z) {
        if (i <= 0 || i2 < 0) {
            return null;
        }
        return m18330a(m18332a(((BitmapDrawable) getDrawable()).getBitmap(), this.f55399I * 90), this.f55413k, getImageMatrixRect(), i, i2, z);
    }

    /* renamed from: a */
    public Bitmap m18332a(Bitmap bitmap, int i) {
        if (!(i == 0 || bitmap == null)) {
            Matrix matrix = new Matrix();
            matrix.setRotate(i, bitmap.getWidth() / 2.0f, bitmap.getHeight() / 2.0f);
            try {
                Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                if (bitmap != createBitmap) {
                    return createBitmap;
                }
            } catch (OutOfMemoryError e) {
                e.printStackTrace();
            }
        }
        return bitmap;
    }

    private RectF getImageMatrixRect() {
        RectF rectF = new RectF();
        rectF.set(0.0f, 0.0f, getDrawable().getIntrinsicWidth(), getDrawable().getIntrinsicHeight());
        this.f55418x.mapRect(rectF);
        return rectF;
    }

    /* renamed from: a */
    private Bitmap m18330a(Bitmap bitmap, RectF rectF, RectF rectF2, int i, int i2, boolean z) {
        if (rectF2 == null || bitmap == null) {
            return null;
        }
        float width = rectF2.width() / bitmap.getWidth();
        int i3 = (int) ((rectF.left - rectF2.left) / width);
        int i4 = (int) ((rectF.top - rectF2.top) / width);
        int width2 = (int) (rectF.width() / width);
        int height = (int) (rectF.height() / width);
        if (i3 < 0) {
            i3 = 0;
        }
        if (i4 < 0) {
            i4 = 0;
        }
        if (i3 + width2 > bitmap.getWidth()) {
            width2 = bitmap.getWidth() - i3;
        }
        if (i4 + height > bitmap.getHeight()) {
            height = bitmap.getHeight() - i4;
        }
        try {
            Bitmap createBitmap = Bitmap.createBitmap(bitmap, i3, i4, width2, height);
            if (i == width2 && i2 == height) {
                return createBitmap;
            }
            bitmap = Bitmap.createScaledBitmap(createBitmap, i, i2, true);
            if (this.f55410h != Style.CIRCLE || z) {
                return bitmap;
            }
            int min = Math.min(i, i2);
            int i5 = min / 2;
            Bitmap createBitmap2 = Bitmap.createBitmap(min, min, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap2);
            BitmapShader bitmapShader = new BitmapShader(bitmap, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP);
            Paint paint = new Paint();
            paint.setShader(bitmapShader);
            canvas.drawCircle(i / 2.0f, i2 / 2.0f, i5, paint);
            return createBitmap2;
        } catch (OutOfMemoryError e) {
            e.printStackTrace();
            return bitmap;
        }
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [com.zhihu.matisse.internal.ui.widget.CropImageView$1] */
    /* renamed from: a */
    public void m18327a(File file, int i, int i2, boolean z) {
        if (!this.f55402L) {
            this.f55402L = true;
            final Bitmap a = m18333a(i, i2, z);
            final Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
            final File a2 = m18326a(file, "IMG_", C10723w.f36402a);
            if (this.f55410h == Style.CIRCLE && !z) {
                compressFormat = Bitmap.CompressFormat.PNG;
                a2 = m18326a(file, "IMG_", ".png");
            }
            new Thread() { // from class: com.zhihu.matisse.internal.ui.widget.CropImageView.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    CropImageView.this.m18331a(a, compressFormat, a2);
                }
            }.start();
        }
    }

    /* renamed from: a */
    private File m18326a(File file, String str, String str2) {
        if (!file.exists() || !file.isDirectory()) {
            file.mkdirs();
        }
        try {
            File file2 = new File(file, ".nomedia");
            if (!file2.exists()) {
                file2.createNewFile();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.CHINA);
        return new File(file, str + simpleDateFormat.format(new Date(System.currentTimeMillis())) + str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m18331a(Bitmap bitmap, Bitmap.CompressFormat compressFormat, File file) {
        OutputStream outputStream = null;
        try {
            try {
                try {
                    outputStream = getContext().getContentResolver().openOutputStream(Uri.fromFile(file));
                    if (outputStream != null) {
                        bitmap.compress(compressFormat, 90, outputStream);
                    }
                    Message.obtain(f55381M, 1001, file).sendToTarget();
                } catch (Throwable th) {
                    if (outputStream != null) {
                        try {
                            outputStream.close();
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (IOException e2) {
                e2.printStackTrace();
                Message.obtain(f55381M, 1002, file).sendToTarget();
                if (outputStream != null) {
                    outputStream.close();
                }
            }
            if (outputStream != null) {
                outputStream.close();
            }
        } catch (IOException e3) {
            e3.printStackTrace();
        }
        this.f55402L = false;
        bitmap.recycle();
    }

    /* renamed from: com.zhihu.matisse.internal.ui.widget.CropImageView$a */
    /* loaded from: classes5.dex */
    private static class HandlerC17420a extends Handler {
        public HandlerC17420a() {
            super(Looper.getMainLooper());
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            File file = (File) message.obj;
            int i = message.what;
            if (i != 1001) {
                if (i == 1002 && CropImageView.f55382N != null) {
                    CropImageView.f55382N.mo18297b(file);
                }
            } else if (CropImageView.f55382N != null) {
                CropImageView.f55382N.mo18298a(file);
            }
        }
    }

    public void setOnBitmapSaveCompleteListener(AbstractC17421b bVar) {
        f55382N = bVar;
    }

    public int getFocusWidth() {
        return this.f55407e;
    }

    public void setFocusWidth(int i) {
        this.f55407e = i;
        m18325b();
    }

    public int getFocusHeight() {
        return this.f55408f;
    }

    public void setFocusHeight(int i) {
        this.f55408f = i;
        m18325b();
    }

    public int getMaskColor() {
        return this.f55404b;
    }

    public void setMaskColor(int i) {
        this.f55404b = i;
        invalidate();
    }

    public int getFocusColor() {
        return this.f55405c;
    }

    public void setBorderColor(int i) {
        this.f55405c = i;
        invalidate();
    }

    public float getBorderWidth() {
        return this.f55406d;
    }

    public void setBorderWidth(int i) {
        this.f55406d = i;
        invalidate();
    }

    public void setFocusStyle(Style style) {
        this.f55410h = style;
        invalidate();
    }

    public Style getFocusStyle() {
        return this.f55410h;
    }
}
