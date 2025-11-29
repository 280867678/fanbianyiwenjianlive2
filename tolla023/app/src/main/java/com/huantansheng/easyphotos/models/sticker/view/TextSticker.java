package com.huantansheng.easyphotos.models.sticker.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.content.C0464b;
import java.util.Objects;
import p063c.p221k.p222a.C3128b;
import p063c.p221k.p222a.C3130d;
import p063c.p221k.p222a.C3135i;
import p063c.p221k.p222a.C3136j;
import p063c.p221k.p222a.p226n.p230c.p232c.AbstractC3154a;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes.dex */
public class TextSticker extends View {

    /* renamed from: A */
    private int f20162A;

    /* renamed from: D */
    private float f20165D;

    /* renamed from: G */
    private StaticLayout f20166G;

    /* renamed from: H */
    private int f20167H;

    /* renamed from: I */
    private Canvas f20168I;

    /* renamed from: J */
    private Path f20169J;

    /* renamed from: b */
    private String f20171b;

    /* renamed from: c */
    private float f20172c;

    /* renamed from: d */
    private float f20173d;

    /* renamed from: e */
    private Bitmap f20174e;

    /* renamed from: f */
    private Bitmap f20175f;

    /* renamed from: g */
    private Bitmap f20176g;

    /* renamed from: h */
    private int f20177h;

    /* renamed from: i */
    private Matrix f20178i;

    /* renamed from: j */
    private float[] f20179j;

    /* renamed from: k */
    private float[] f20180k;

    /* renamed from: l */
    private TextPaint f20181l;

    /* renamed from: m */
    private Paint f20182m;

    /* renamed from: n */
    private Paint f20183n;

    /* renamed from: p */
    private float f20185p;

    /* renamed from: q */
    private float f20186q;

    /* renamed from: r */
    private float f20187r;

    /* renamed from: s */
    private float f20188s;

    /* renamed from: t */
    private EnumC5225b f20189t;

    /* renamed from: v */
    private GestureDetector f20191v;

    /* renamed from: w */
    private float f20192w;

    /* renamed from: x */
    private float f20193x;

    /* renamed from: y */
    private AbstractC3154a f20194y;

    /* renamed from: z */
    private int f20195z;

    /* renamed from: a */
    public boolean f20170a = false;

    /* renamed from: o */
    private boolean f20184o = true;

    /* renamed from: u */
    private boolean f20190u = false;

    /* renamed from: B */
    private int f20163B = IjkMediaCodecInfo.RANK_SECURE;

    /* renamed from: C */
    private int f20164C = 100;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.huantansheng.easyphotos.models.sticker.view.TextSticker$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C5224a {

        /* renamed from: a */
        static final /* synthetic */ int[] f20196a;

        static {
            int[] iArr = new int[EnumC5225b.values().length];
            f20196a = iArr;
            try {
                iArr[EnumC5225b.DELETE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20196a[EnumC5225b.EDITOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20196a[EnumC5225b.SCALE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f20196a[EnumC5225b.ROTATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f20196a[EnumC5225b.IMAGE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f20196a[EnumC5225b.OUT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* renamed from: com.huantansheng.easyphotos.models.sticker.view.TextSticker$b */
    /* loaded from: classes.dex */
    public enum EnumC5225b {
        DELETE,
        EDITOR,
        SCALE,
        ROTATE,
        IMAGE,
        OUT
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.huantansheng.easyphotos.models.sticker.view.TextSticker$c */
    /* loaded from: classes.dex */
    public class C5226c extends GestureDetector.SimpleOnGestureListener {
        private C5226c() {
            TextSticker.this = r1;
        }

        /* synthetic */ C5226c(TextSticker textSticker, C5224a c5224a) {
            this();
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            if (C5224a.f20196a[TextSticker.this.f20189t.ordinal()] == 5) {
                TextSticker.this.m9005q();
            }
            return super.onDoubleTap(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            TextSticker textSticker = TextSticker.this;
            textSticker.f20170a = true;
            textSticker.m9010l((int) motionEvent.getX(), (int) motionEvent.getY());
            if (TextSticker.this.f20189t == EnumC5225b.IMAGE) {
                TextSticker.this.m9022J();
            }
            return true;
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0066, code lost:
            if (r5.getPointerCount() > 1) goto L14;
         */
        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            int i = C5224a.f20196a[TextSticker.this.f20189t.ordinal()];
            if (i != 3) {
                if (i == 5) {
                    if (motionEvent2.getPointerCount() == 2) {
                        if (TextSticker.this.f20185p + TextSticker.this.f20186q + TextSticker.this.f20187r + TextSticker.this.f20188s == 0.0f) {
                            TextSticker.this.m9023I(motionEvent2.getX(0), motionEvent2.getY(0), motionEvent2.getX(1), motionEvent2.getY(1));
                        }
                        TextSticker.this.m9008n(motionEvent2);
                    } else if (motionEvent2.getPointerCount() == 1) {
                        TextSticker.this.m9031A(-f, -f2);
                    }
                }
            }
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            if (C5224a.f20196a[TextSticker.this.f20189t.ordinal()] == 1) {
                TextSticker.this.m9007o();
            }
            return true;
        }
    }

    public TextSticker(Context context, String str, int i, int i2) {
        super(context);
        this.f20171b = str;
        if (TextUtils.isEmpty(str)) {
            this.f20171b = context.getString(C3136j.f13018q);
        }
        this.f20169J = new Path();
        this.f20167H = getResources().getDisplayMetrics().widthPixels / 2;
        m9003s();
        m9000v();
        m9027E();
        m8998x(i, i2);
        m8999w();
        m9029C();
        m9001u();
        m9002t();
        this.f20192w = m9009m(new Point((int) this.f20172c, (int) this.f20173d), new Point(((int) this.f20172c) / 2, ((int) this.f20173d) / 2));
        this.f20193x = 1000.0f;
        this.f20191v = new GestureDetector(context, new C5226c(this, null));
    }

    /* renamed from: A */
    public void m9031A(float f, float f2) {
        this.f20178i.postTranslate(f, f2);
        m8996z();
    }

    /* renamed from: C */
    private void m9029C() {
        C3128b.m16048f(this.f20174e);
        this.f20174e = Bitmap.createBitmap((int) this.f20172c, (int) this.f20173d, Bitmap.Config.ARGB_4444);
        Canvas canvas = new Canvas(this.f20174e);
        this.f20168I = canvas;
        this.f20166G.draw(canvas);
    }

    /* renamed from: D */
    private void m9028D() {
        float f = this.f20172c;
        float f2 = this.f20173d;
        this.f20179j = new float[]{0.0f, 0.0f, f, 0.0f, f, f2, 0.0f, f2, f / 2.0f, f2 / 2.0f};
    }

    /* renamed from: E */
    private void m9027E() {
        StaticLayout staticLayout;
        this.f20166G = new StaticLayout(this.f20171b, this.f20181l, this.f20167H, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, true);
        float f = this.f20163B;
        this.f20172c = f;
        this.f20173d = this.f20164C;
        if (f < staticLayout.getWidth()) {
            this.f20172c = this.f20166G.getWidth();
        }
        if (this.f20173d < this.f20166G.getHeight()) {
            this.f20173d = this.f20166G.getHeight();
        }
        this.f20165D = this.f20163B / this.f20172c;
    }

    /* renamed from: G */
    private void m9025G(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() == 2) {
            float m9009m = m9009m(new Point((int) motionEvent.getX(0), (int) motionEvent.getY(0)), new Point((int) motionEvent.getX(1), (int) motionEvent.getY(1)));
            if (this.f20193x == 1000.0f) {
                this.f20193x = m9009m;
            }
            float[] fArr = this.f20180k;
            this.f20178i.postRotate(m9009m - this.f20193x, fArr[8], fArr[9]);
            m8996z();
            this.f20193x = m9009m;
            return;
        }
        Point point = new Point((int) motionEvent.getX(), (int) motionEvent.getY());
        float[] fArr2 = this.f20180k;
        float m9009m2 = m9009m(point, new Point((int) fArr2[8], (int) fArr2[9]));
        float[] fArr3 = this.f20180k;
        this.f20178i.postRotate(m9009m2 - this.f20192w, fArr3[8], fArr3[9]);
        m8996z();
        this.f20192w = m9009m2;
    }

    /* renamed from: H */
    private void m9024H(MotionEvent motionEvent) {
        float f;
        float x;
        float y;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        if (motionEvent.getPointerCount() == 2) {
            f3 = this.f20187r;
            f4 = this.f20188s;
            f5 = this.f20185p;
            f = this.f20186q;
            x = motionEvent.getX(1);
            y = motionEvent.getY(1);
            f2 = motionEvent.getX(0);
            f6 = motionEvent.getY(0);
        } else {
            float[] fArr = this.f20180k;
            float f7 = fArr[4];
            float f8 = fArr[5];
            float f9 = fArr[0];
            f = fArr[1];
            x = motionEvent.getX();
            y = motionEvent.getY();
            f2 = f9;
            f3 = f7;
            f4 = f8;
            f5 = f2;
            f6 = f;
        }
        float m9004r = m9004r(x, y, f2, f6) / m9004r(f3, f4, f5, f);
        if (getScaleValue() >= this.f20165D || m9004r >= 1.0f) {
            Matrix matrix = this.f20178i;
            float[] fArr2 = this.f20180k;
            matrix.postScale(m9004r, m9004r, fArr2[8], fArr2[9]);
            m8996z();
            if (motionEvent.getPointerCount() != 2) {
                return;
            }
            m9023I(f2, f6, x, y);
        }
    }

    /* renamed from: I */
    public void m9023I(float f, float f2, float f3, float f4) {
        this.f20185p = f;
        this.f20186q = f2;
        this.f20187r = f3;
        this.f20188s = f4;
    }

    /* renamed from: J */
    public void m9022J() {
        bringToFront();
        invalidate();
        this.f20194y.mo16017c();
    }

    /* renamed from: l */
    public void m9010l(int i, int i2) {
        EnumC5225b enumC5225b;
        int i3 = this.f20177h;
        RectF rectF = new RectF((i - (i3 / 2)) - 40, (i2 - (i3 / 2)) - 40, (i3 / 2) + i + 40, (i3 / 2) + i2 + 40);
        new Rect();
        float[] fArr = this.f20180k;
        if (rectF.contains(fArr[2] - 20.0f, fArr[3])) {
            enumC5225b = EnumC5225b.DELETE;
        } else {
            float[] fArr2 = this.f20180k;
            if (rectF.contains(fArr2[4] + 20.0f, fArr2[5])) {
                enumC5225b = EnumC5225b.SCALE;
            } else {
                RectF rectF2 = new RectF();
                this.f20169J.computeBounds(rectF2, true);
                Region region = new Region();
                region.setPath(this.f20169J, new Region((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom));
                if (region.contains(i, i2)) {
                    if (this.f20190u) {
                        this.f20190u = false;
                    }
                    if (!this.f20184o) {
                        this.f20184o = true;
                        this.f20194y.mo16018b();
                        postInvalidate();
                    }
                    enumC5225b = EnumC5225b.IMAGE;
                } else {
                    if (this.f20184o) {
                        this.f20184o = false;
                        postInvalidate();
                    }
                    if (!this.f20190u) {
                        this.f20190u = true;
                    }
                    enumC5225b = EnumC5225b.OUT;
                }
            }
        }
        this.f20189t = enumC5225b;
    }

    /* renamed from: n */
    public void m9008n(MotionEvent motionEvent) {
        m9024H(motionEvent);
        m9025G(motionEvent);
    }

    /* renamed from: p */
    private void m9006p(Canvas canvas) {
        this.f20169J.reset();
        Path path = this.f20169J;
        float[] fArr = this.f20180k;
        path.moveTo(fArr[0], fArr[1]);
        Path path2 = this.f20169J;
        float[] fArr2 = this.f20180k;
        path2.lineTo(fArr2[2], fArr2[3]);
        Path path3 = this.f20169J;
        float[] fArr3 = this.f20180k;
        path3.lineTo(fArr3[4], fArr3[5]);
        Path path4 = this.f20169J;
        float[] fArr4 = this.f20180k;
        path4.lineTo(fArr4[6], fArr4[7]);
        Path path5 = this.f20169J;
        float[] fArr5 = this.f20180k;
        path5.lineTo(fArr5[0], fArr5[1]);
        int i = 0;
        while (true) {
            if (i >= 7) {
                break;
            }
            float[] fArr6 = this.f20180k;
            if (i == 6) {
                canvas.drawLine(fArr6[i], fArr6[i + 1], fArr6[0], fArr6[1], this.f20183n);
                break;
            }
            int i2 = i + 2;
            canvas.drawLine(fArr6[i], fArr6[i + 1], fArr6[i2], fArr6[i + 3], this.f20183n);
            i = i2;
        }
        Bitmap bitmap = this.f20175f;
        float[] fArr7 = this.f20180k;
        float f = fArr7[2];
        int i3 = this.f20177h;
        canvas.drawBitmap(bitmap, f - (i3 / 2), fArr7[3] - (i3 / 2), this.f20182m);
        Bitmap bitmap2 = this.f20176g;
        float[] fArr8 = this.f20180k;
        float f2 = fArr8[4];
        int i4 = this.f20177h;
        canvas.drawBitmap(bitmap2, f2 - (i4 / 2), fArr8[5] - (i4 / 2), this.f20182m);
    }

    /* renamed from: q */
    public void m9005q() {
        this.f20194y.mo16019a();
    }

    /* renamed from: r */
    private float m9004r(float f, float f2, float f3, float f4) {
        float f5 = f - f3;
        float f6 = f2 - f4;
        return (float) Math.sqrt((f5 * f5) + (f6 * f6));
    }

    /* renamed from: s */
    private void m9003s() {
        this.f20175f = BitmapFactory.decodeResource(getResources(), C3135i.f13001b);
        this.f20176g = BitmapFactory.decodeResource(getResources(), C3135i.f13000a);
        this.f20177h = this.f20175f.getWidth();
    }

    /* renamed from: t */
    private void m9002t() {
        this.f20178i.postTranslate(this.f20195z, this.f20162A);
        this.f20178i.mapPoints(this.f20180k, this.f20179j);
    }

    /* renamed from: u */
    private void m9001u() {
        this.f20178i = new Matrix();
    }

    /* renamed from: v */
    private void m9000v() {
        TextPaint textPaint = new TextPaint();
        this.f20181l = textPaint;
        textPaint.setAntiAlias(true);
        this.f20181l.setDither(true);
        this.f20181l.setFilterBitmap(true);
        this.f20181l.setTypeface(Typeface.DEFAULT_BOLD);
        this.f20181l.setTextSize(getResources().getDimensionPixelSize(C3130d.f12900a));
        this.f20181l.setColor(-1);
        Paint paint = new Paint();
        this.f20182m = paint;
        paint.setAntiAlias(true);
        this.f20182m.setDither(true);
        this.f20182m.setFilterBitmap(true);
        Paint paint2 = new Paint();
        this.f20183n = paint2;
        paint2.setAntiAlias(true);
        this.f20182m.setDither(true);
        this.f20182m.setFilterBitmap(true);
        this.f20183n.setStrokeWidth(1.0f);
        this.f20183n.setColor(C0464b.m25682b(getContext(), 17170443));
    }

    /* renamed from: w */
    private void m8999w() {
        float f = this.f20172c;
        float f2 = this.f20173d;
        float[] fArr = {0.0f, 0.0f, f, 0.0f, f, f2, 0.0f, f2, f / 2.0f, f2 / 2.0f};
        this.f20179j = fArr;
        this.f20180k = (float[]) fArr.clone();
    }

    /* renamed from: x */
    private void m8998x(int i, int i2) {
        int i3 = i - (((int) this.f20172c) / 2);
        this.f20195z = i3;
        if (i3 < 100) {
            this.f20195z = i / 2;
        }
        int i4 = i2 - (((int) this.f20173d) / 2);
        this.f20162A = i4;
        if (i4 < 100) {
            this.f20162A = i2 / 2;
        }
    }

    /* renamed from: z */
    private void m8996z() {
        this.f20178i.mapPoints(this.f20180k, this.f20179j);
        postInvalidate();
    }

    /* renamed from: B */
    public void m9030B(float f, float f2) {
        float[] fArr = this.f20180k;
        m9031A(f - fArr[8], f2 - fArr[1]);
    }

    /* renamed from: F */
    public void m9026F(String str) {
        this.f20171b = str;
        m9027E();
        m9028D();
        m9029C();
        m8996z();
    }

    public float getScaleValue() {
        float[] fArr = this.f20179j;
        float f = ((fArr[8] - fArr[0]) * (fArr[8] - fArr[0])) + ((fArr[9] - fArr[1]) * (fArr[9] - fArr[1]));
        float[] fArr2 = this.f20180k;
        return (float) Math.sqrt((((fArr2[8] - fArr2[0]) * (fArr2[8] - fArr2[0])) + ((fArr2[9] - fArr2[1]) * (fArr2[9] - fArr2[1]))) / f);
    }

    public String getText() {
        return this.f20171b;
    }

    public int getTextAlpha() {
        return this.f20181l.getAlpha();
    }

    public int getTextColor() {
        return this.f20181l.getColor();
    }

    /* renamed from: m */
    public float m9009m(Point point, Point point2) {
        float f;
        float f2 = point.x - point2.x;
        float f3 = point.y - point2.y;
        float asin = (float) ((Math.asin(f2 / Math.sqrt((f2 * f2) + (f3 * f3))) * 180.0d) / 3.141592653589793d);
        if (!Float.isNaN(asin)) {
            int i = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
            if (i >= 0 && f3 <= 0.0f) {
                return asin;
            }
            int i2 = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
            if (i2 <= 0 && f3 <= 0.0f) {
                return asin;
            }
            if (i2 <= 0 && f3 >= 0.0f) {
                f = -180.0f;
            } else if (i >= 0 && f3 >= 0.0f) {
                f = 180.0f;
            }
            return f - asin;
        }
        return 0.0f;
    }

    /* renamed from: o */
    public void m9007o() {
        Objects.requireNonNull(this.f20194y, "OnStickerClickListener listener is null");
        setVisibility(8);
        C3128b.m16048f(this.f20174e);
        this.f20194y.onDelete();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawBitmap(this.f20174e, this.f20178i, this.f20182m);
        if (this.f20184o) {
            m9006p(canvas);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.f20191v.onTouchEvent(motionEvent);
        if (1 == motionEvent.getAction() || 6 == motionEvent.getAction() || 6 == motionEvent.getAction() || 262 == motionEvent.getAction()) {
            m9023I(0.0f, 0.0f, 0.0f, 0.0f);
            this.f20193x = 1000.0f;
            float[] fArr = this.f20180k;
            Point point = new Point((int) fArr[4], (int) fArr[5]);
            float[] fArr2 = this.f20180k;
            this.f20192w = m9009m(point, new Point((int) fArr2[8], (int) fArr2[9]));
        }
        return !this.f20190u;
    }

    public void setOnStickerClickListener(AbstractC3154a abstractC3154a) {
        this.f20194y = abstractC3154a;
    }

    public void setTextAlpha(int i) {
        this.f20181l.setAlpha(i);
        m9027E();
        m9028D();
        m9029C();
        m8996z();
    }

    public void setTextColor(int i) {
        this.f20181l.setColor(i);
        m9027E();
        m9028D();
        m9029C();
        m8996z();
    }

    public void setUsing(boolean z) {
        this.f20184o = z;
        postInvalidate();
    }

    /* renamed from: y */
    public boolean m8997y() {
        return this.f20184o;
    }
}
