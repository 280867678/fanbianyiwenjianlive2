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
import p063c.p219j.p220a.C3104b;
import p063c.p219j.p220a.C3106d;
import p063c.p219j.p220a.C3111i;
import p063c.p219j.p220a.C3112j;
import p063c.p219j.p220a.p224n.p228c.p230c.AbstractC3130a;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes.dex */
public class TextSticker extends View {

    /* renamed from: A */
    private int f19989A;

    /* renamed from: D */
    private float f19992D;

    /* renamed from: G */
    private StaticLayout f19993G;

    /* renamed from: H */
    private int f19994H;

    /* renamed from: I */
    private Canvas f19995I;

    /* renamed from: J */
    private Path f19996J;

    /* renamed from: b */
    private String f19998b;

    /* renamed from: c */
    private float f19999c;

    /* renamed from: d */
    private float f20000d;

    /* renamed from: e */
    private Bitmap f20001e;

    /* renamed from: f */
    private Bitmap f20002f;

    /* renamed from: g */
    private Bitmap f20003g;

    /* renamed from: h */
    private int f20004h;

    /* renamed from: i */
    private Matrix f20005i;

    /* renamed from: j */
    private float[] f20006j;

    /* renamed from: k */
    private float[] f20007k;

    /* renamed from: l */
    private TextPaint f20008l;

    /* renamed from: m */
    private Paint f20009m;

    /* renamed from: n */
    private Paint f20010n;

    /* renamed from: p */
    private float f20012p;

    /* renamed from: q */
    private float f20013q;

    /* renamed from: r */
    private float f20014r;

    /* renamed from: s */
    private float f20015s;

    /* renamed from: t */
    private EnumC5152b f20016t;

    /* renamed from: v */
    private GestureDetector f20018v;

    /* renamed from: w */
    private float f20019w;

    /* renamed from: x */
    private float f20020x;

    /* renamed from: y */
    private AbstractC3130a f20021y;

    /* renamed from: z */
    private int f20022z;

    /* renamed from: a */
    public boolean f19997a = false;

    /* renamed from: o */
    private boolean f20011o = true;

    /* renamed from: u */
    private boolean f20017u = false;

    /* renamed from: B */
    private int f19990B = IjkMediaCodecInfo.RANK_SECURE;

    /* renamed from: C */
    private int f19991C = 100;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.huantansheng.easyphotos.models.sticker.view.TextSticker$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C5151a {

        /* renamed from: a */
        static final /* synthetic */ int[] f20023a;

        static {
            int[] iArr = new int[EnumC5152b.values().length];
            f20023a = iArr;
            try {
                iArr[EnumC5152b.DELETE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20023a[EnumC5152b.EDITOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20023a[EnumC5152b.SCALE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f20023a[EnumC5152b.ROTATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f20023a[EnumC5152b.IMAGE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f20023a[EnumC5152b.OUT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* renamed from: com.huantansheng.easyphotos.models.sticker.view.TextSticker$b */
    /* loaded from: classes.dex */
    public enum EnumC5152b {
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
    public class C5153c extends GestureDetector.SimpleOnGestureListener {
        private C5153c() {
            TextSticker.this = r1;
        }

        /* synthetic */ C5153c(TextSticker textSticker, C5151a c5151a) {
            this();
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            if (C5151a.f20023a[TextSticker.this.f20016t.ordinal()] == 5) {
                TextSticker.this.m8095q();
            }
            return super.onDoubleTap(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            TextSticker textSticker = TextSticker.this;
            textSticker.f19997a = true;
            textSticker.m8100l((int) motionEvent.getX(), (int) motionEvent.getY());
            if (TextSticker.this.f20016t == EnumC5152b.IMAGE) {
                TextSticker.this.m8112J();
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
            int i = C5151a.f20023a[TextSticker.this.f20016t.ordinal()];
            if (i != 3) {
                if (i == 5) {
                    if (motionEvent2.getPointerCount() == 2) {
                        if (TextSticker.this.f20012p + TextSticker.this.f20013q + TextSticker.this.f20014r + TextSticker.this.f20015s == 0.0f) {
                            TextSticker.this.m8113I(motionEvent2.getX(0), motionEvent2.getY(0), motionEvent2.getX(1), motionEvent2.getY(1));
                        }
                        TextSticker.this.m8098n(motionEvent2);
                    } else if (motionEvent2.getPointerCount() == 1) {
                        TextSticker.this.m8121A(-f, -f2);
                    }
                }
            }
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            if (C5151a.f20023a[TextSticker.this.f20016t.ordinal()] == 1) {
                TextSticker.this.m8097o();
            }
            return true;
        }
    }

    public TextSticker(Context context, String str, int i, int i2) {
        super(context);
        this.f19998b = str;
        if (TextUtils.isEmpty(str)) {
            this.f19998b = context.getString(C3112j.f12990q);
        }
        this.f19996J = new Path();
        this.f19994H = getResources().getDisplayMetrics().widthPixels / 2;
        m8093s();
        m8090v();
        m8117E();
        m8088x(i, i2);
        m8089w();
        m8119C();
        m8091u();
        m8092t();
        this.f20019w = m8099m(new Point((int) this.f19999c, (int) this.f20000d), new Point(((int) this.f19999c) / 2, ((int) this.f20000d) / 2));
        this.f20020x = 1000.0f;
        this.f20018v = new GestureDetector(context, new C5153c(this, null));
    }

    /* renamed from: A */
    public void m8121A(float f, float f2) {
        this.f20005i.postTranslate(f, f2);
        m8086z();
    }

    /* renamed from: C */
    private void m8119C() {
        C3104b.m15047e(this.f20001e);
        this.f20001e = Bitmap.createBitmap((int) this.f19999c, (int) this.f20000d, Bitmap.Config.ARGB_4444);
        Canvas canvas = new Canvas(this.f20001e);
        this.f19995I = canvas;
        this.f19993G.draw(canvas);
    }

    /* renamed from: D */
    private void m8118D() {
        float f = this.f19999c;
        float f2 = this.f20000d;
        this.f20006j = new float[]{0.0f, 0.0f, f, 0.0f, f, f2, 0.0f, f2, f / 2.0f, f2 / 2.0f};
    }

    /* renamed from: E */
    private void m8117E() {
        StaticLayout staticLayout;
        this.f19993G = new StaticLayout(this.f19998b, this.f20008l, this.f19994H, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, true);
        float f = this.f19990B;
        this.f19999c = f;
        this.f20000d = this.f19991C;
        if (f < staticLayout.getWidth()) {
            this.f19999c = this.f19993G.getWidth();
        }
        if (this.f20000d < this.f19993G.getHeight()) {
            this.f20000d = this.f19993G.getHeight();
        }
        this.f19992D = this.f19990B / this.f19999c;
    }

    /* renamed from: G */
    private void m8115G(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() == 2) {
            float m8099m = m8099m(new Point((int) motionEvent.getX(0), (int) motionEvent.getY(0)), new Point((int) motionEvent.getX(1), (int) motionEvent.getY(1)));
            if (this.f20020x == 1000.0f) {
                this.f20020x = m8099m;
            }
            float[] fArr = this.f20007k;
            this.f20005i.postRotate(m8099m - this.f20020x, fArr[8], fArr[9]);
            m8086z();
            this.f20020x = m8099m;
            return;
        }
        Point point = new Point((int) motionEvent.getX(), (int) motionEvent.getY());
        float[] fArr2 = this.f20007k;
        float m8099m2 = m8099m(point, new Point((int) fArr2[8], (int) fArr2[9]));
        float[] fArr3 = this.f20007k;
        this.f20005i.postRotate(m8099m2 - this.f20019w, fArr3[8], fArr3[9]);
        m8086z();
        this.f20019w = m8099m2;
    }

    /* renamed from: H */
    private void m8114H(MotionEvent motionEvent) {
        float f;
        float x;
        float y;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        if (motionEvent.getPointerCount() == 2) {
            f3 = this.f20014r;
            f4 = this.f20015s;
            f5 = this.f20012p;
            f = this.f20013q;
            x = motionEvent.getX(1);
            y = motionEvent.getY(1);
            f2 = motionEvent.getX(0);
            f6 = motionEvent.getY(0);
        } else {
            float[] fArr = this.f20007k;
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
        float m8094r = m8094r(x, y, f2, f6) / m8094r(f3, f4, f5, f);
        if (getScaleValue() >= this.f19992D || m8094r >= 1.0f) {
            Matrix matrix = this.f20005i;
            float[] fArr2 = this.f20007k;
            matrix.postScale(m8094r, m8094r, fArr2[8], fArr2[9]);
            m8086z();
            if (motionEvent.getPointerCount() != 2) {
                return;
            }
            m8113I(f2, f6, x, y);
        }
    }

    /* renamed from: I */
    public void m8113I(float f, float f2, float f3, float f4) {
        this.f20012p = f;
        this.f20013q = f2;
        this.f20014r = f3;
        this.f20015s = f4;
    }

    /* renamed from: J */
    public void m8112J() {
        bringToFront();
        invalidate();
        this.f20021y.mo15016c();
    }

    /* renamed from: l */
    public void m8100l(int i, int i2) {
        EnumC5152b enumC5152b;
        int i3 = this.f20004h;
        RectF rectF = new RectF((i - (i3 / 2)) - 40, (i2 - (i3 / 2)) - 40, (i3 / 2) + i + 40, (i3 / 2) + i2 + 40);
        new Rect();
        float[] fArr = this.f20007k;
        if (rectF.contains(fArr[2] - 20.0f, fArr[3])) {
            enumC5152b = EnumC5152b.DELETE;
        } else {
            float[] fArr2 = this.f20007k;
            if (rectF.contains(fArr2[4] + 20.0f, fArr2[5])) {
                enumC5152b = EnumC5152b.SCALE;
            } else {
                RectF rectF2 = new RectF();
                this.f19996J.computeBounds(rectF2, true);
                Region region = new Region();
                region.setPath(this.f19996J, new Region((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom));
                if (region.contains(i, i2)) {
                    if (this.f20017u) {
                        this.f20017u = false;
                    }
                    if (!this.f20011o) {
                        this.f20011o = true;
                        this.f20021y.mo15017b();
                        postInvalidate();
                    }
                    enumC5152b = EnumC5152b.IMAGE;
                } else {
                    if (this.f20011o) {
                        this.f20011o = false;
                        postInvalidate();
                    }
                    if (!this.f20017u) {
                        this.f20017u = true;
                    }
                    enumC5152b = EnumC5152b.OUT;
                }
            }
        }
        this.f20016t = enumC5152b;
    }

    /* renamed from: n */
    public void m8098n(MotionEvent motionEvent) {
        m8114H(motionEvent);
        m8115G(motionEvent);
    }

    /* renamed from: p */
    private void m8096p(Canvas canvas) {
        this.f19996J.reset();
        Path path = this.f19996J;
        float[] fArr = this.f20007k;
        path.moveTo(fArr[0], fArr[1]);
        Path path2 = this.f19996J;
        float[] fArr2 = this.f20007k;
        path2.lineTo(fArr2[2], fArr2[3]);
        Path path3 = this.f19996J;
        float[] fArr3 = this.f20007k;
        path3.lineTo(fArr3[4], fArr3[5]);
        Path path4 = this.f19996J;
        float[] fArr4 = this.f20007k;
        path4.lineTo(fArr4[6], fArr4[7]);
        Path path5 = this.f19996J;
        float[] fArr5 = this.f20007k;
        path5.lineTo(fArr5[0], fArr5[1]);
        int i = 0;
        while (true) {
            if (i >= 7) {
                break;
            }
            float[] fArr6 = this.f20007k;
            if (i == 6) {
                canvas.drawLine(fArr6[i], fArr6[i + 1], fArr6[0], fArr6[1], this.f20010n);
                break;
            }
            int i2 = i + 2;
            canvas.drawLine(fArr6[i], fArr6[i + 1], fArr6[i2], fArr6[i + 3], this.f20010n);
            i = i2;
        }
        Bitmap bitmap = this.f20002f;
        float[] fArr7 = this.f20007k;
        float f = fArr7[2];
        int i3 = this.f20004h;
        canvas.drawBitmap(bitmap, f - (i3 / 2), fArr7[3] - (i3 / 2), this.f20009m);
        Bitmap bitmap2 = this.f20003g;
        float[] fArr8 = this.f20007k;
        float f2 = fArr8[4];
        int i4 = this.f20004h;
        canvas.drawBitmap(bitmap2, f2 - (i4 / 2), fArr8[5] - (i4 / 2), this.f20009m);
    }

    /* renamed from: q */
    public void m8095q() {
        this.f20021y.mo15018a();
    }

    /* renamed from: r */
    private float m8094r(float f, float f2, float f3, float f4) {
        float f5 = f - f3;
        float f6 = f2 - f4;
        return (float) Math.sqrt((f5 * f5) + (f6 * f6));
    }

    /* renamed from: s */
    private void m8093s() {
        this.f20002f = BitmapFactory.decodeResource(getResources(), C3111i.f12973b);
        this.f20003g = BitmapFactory.decodeResource(getResources(), C3111i.f12972a);
        this.f20004h = this.f20002f.getWidth();
    }

    /* renamed from: t */
    private void m8092t() {
        this.f20005i.postTranslate(this.f20022z, this.f19989A);
        this.f20005i.mapPoints(this.f20007k, this.f20006j);
    }

    /* renamed from: u */
    private void m8091u() {
        this.f20005i = new Matrix();
    }

    /* renamed from: v */
    private void m8090v() {
        TextPaint textPaint = new TextPaint();
        this.f20008l = textPaint;
        textPaint.setAntiAlias(true);
        this.f20008l.setDither(true);
        this.f20008l.setFilterBitmap(true);
        this.f20008l.setTypeface(Typeface.DEFAULT_BOLD);
        this.f20008l.setTextSize(getResources().getDimensionPixelSize(C3106d.f12872a));
        this.f20008l.setColor(-1);
        Paint paint = new Paint();
        this.f20009m = paint;
        paint.setAntiAlias(true);
        this.f20009m.setDither(true);
        this.f20009m.setFilterBitmap(true);
        Paint paint2 = new Paint();
        this.f20010n = paint2;
        paint2.setAntiAlias(true);
        this.f20009m.setDither(true);
        this.f20009m.setFilterBitmap(true);
        this.f20010n.setStrokeWidth(1.0f);
        this.f20010n.setColor(C0464b.m24647b(getContext(), 17170443));
    }

    /* renamed from: w */
    private void m8089w() {
        float f = this.f19999c;
        float f2 = this.f20000d;
        float[] fArr = {0.0f, 0.0f, f, 0.0f, f, f2, 0.0f, f2, f / 2.0f, f2 / 2.0f};
        this.f20006j = fArr;
        this.f20007k = (float[]) fArr.clone();
    }

    /* renamed from: x */
    private void m8088x(int i, int i2) {
        int i3 = i - (((int) this.f19999c) / 2);
        this.f20022z = i3;
        if (i3 < 100) {
            this.f20022z = i / 2;
        }
        int i4 = i2 - (((int) this.f20000d) / 2);
        this.f19989A = i4;
        if (i4 < 100) {
            this.f19989A = i2 / 2;
        }
    }

    /* renamed from: z */
    private void m8086z() {
        this.f20005i.mapPoints(this.f20007k, this.f20006j);
        postInvalidate();
    }

    /* renamed from: B */
    public void m8120B(float f, float f2) {
        float[] fArr = this.f20007k;
        m8121A(f - fArr[8], f2 - fArr[1]);
    }

    /* renamed from: F */
    public void m8116F(String str) {
        this.f19998b = str;
        m8117E();
        m8118D();
        m8119C();
        m8086z();
    }

    public float getScaleValue() {
        float[] fArr = this.f20006j;
        float f = ((fArr[8] - fArr[0]) * (fArr[8] - fArr[0])) + ((fArr[9] - fArr[1]) * (fArr[9] - fArr[1]));
        float[] fArr2 = this.f20007k;
        return (float) Math.sqrt((((fArr2[8] - fArr2[0]) * (fArr2[8] - fArr2[0])) + ((fArr2[9] - fArr2[1]) * (fArr2[9] - fArr2[1]))) / f);
    }

    public String getText() {
        return this.f19998b;
    }

    public int getTextAlpha() {
        return this.f20008l.getAlpha();
    }

    public int getTextColor() {
        return this.f20008l.getColor();
    }

    /* renamed from: m */
    public float m8099m(Point point, Point point2) {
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
    public void m8097o() {
        Objects.requireNonNull(this.f20021y, "OnStickerClickListener listener is null");
        setVisibility(8);
        C3104b.m15047e(this.f20001e);
        this.f20021y.onDelete();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawBitmap(this.f20001e, this.f20005i, this.f20009m);
        if (this.f20011o) {
            m8096p(canvas);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.f20018v.onTouchEvent(motionEvent);
        if (1 == motionEvent.getAction() || 6 == motionEvent.getAction() || 6 == motionEvent.getAction() || 262 == motionEvent.getAction()) {
            m8113I(0.0f, 0.0f, 0.0f, 0.0f);
            this.f20020x = 1000.0f;
            float[] fArr = this.f20007k;
            Point point = new Point((int) fArr[4], (int) fArr[5]);
            float[] fArr2 = this.f20007k;
            this.f20019w = m8099m(point, new Point((int) fArr2[8], (int) fArr2[9]));
        }
        return !this.f20017u;
    }

    public void setOnStickerClickListener(AbstractC3130a abstractC3130a) {
        this.f20021y = abstractC3130a;
    }

    public void setTextAlpha(int i) {
        this.f20008l.setAlpha(i);
        m8117E();
        m8118D();
        m8119C();
        m8086z();
    }

    public void setTextColor(int i) {
        this.f20008l.setColor(i);
        m8117E();
        m8118D();
        m8119C();
        m8086z();
    }

    public void setUsing(boolean z) {
        this.f20011o = z;
        postInvalidate();
    }

    /* renamed from: y */
    public boolean m8087y() {
        return this.f20011o;
    }
}
