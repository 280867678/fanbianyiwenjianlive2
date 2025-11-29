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
import androidx.core.content.C0453b;
import java.util.Objects;
import p063c.p219j.p220a.C3086b;
import p063c.p219j.p220a.C3088d;
import p063c.p219j.p220a.C3093i;
import p063c.p219j.p220a.C3094j;
import p063c.p219j.p220a.p224n.p228c.p230c.AbstractC3112a;
import p485tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes.dex */
public class TextSticker extends View {

    /* renamed from: A */
    private int f19976A;

    /* renamed from: D */
    private float f19979D;

    /* renamed from: G */
    private StaticLayout f19980G;

    /* renamed from: H */
    private int f19981H;

    /* renamed from: I */
    private Canvas f19982I;

    /* renamed from: J */
    private Path f19983J;

    /* renamed from: b */
    private String f19985b;

    /* renamed from: c */
    private float f19986c;

    /* renamed from: d */
    private float f19987d;

    /* renamed from: e */
    private Bitmap f19988e;

    /* renamed from: f */
    private Bitmap f19989f;

    /* renamed from: g */
    private Bitmap f19990g;

    /* renamed from: h */
    private int f19991h;

    /* renamed from: i */
    private Matrix f19992i;

    /* renamed from: j */
    private float[] f19993j;

    /* renamed from: k */
    private float[] f19994k;

    /* renamed from: l */
    private TextPaint f19995l;

    /* renamed from: m */
    private Paint f19996m;

    /* renamed from: n */
    private Paint f19997n;

    /* renamed from: p */
    private float f19999p;

    /* renamed from: q */
    private float f20000q;

    /* renamed from: r */
    private float f20001r;

    /* renamed from: s */
    private float f20002s;

    /* renamed from: t */
    private EnumC5127b f20003t;

    /* renamed from: v */
    private GestureDetector f20005v;

    /* renamed from: w */
    private float f20006w;

    /* renamed from: x */
    private float f20007x;

    /* renamed from: y */
    private AbstractC3112a f20008y;

    /* renamed from: z */
    private int f20009z;

    /* renamed from: a */
    public boolean f19984a = false;

    /* renamed from: o */
    private boolean f19998o = true;

    /* renamed from: u */
    private boolean f20004u = false;

    /* renamed from: B */
    private int f19977B = IjkMediaCodecInfo.RANK_SECURE;

    /* renamed from: C */
    private int f19978C = 100;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.huantansheng.easyphotos.models.sticker.view.TextSticker$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C5126a {

        /* renamed from: a */
        static final /* synthetic */ int[] f20010a;

        static {
            int[] iArr = new int[EnumC5127b.values().length];
            f20010a = iArr;
            try {
                iArr[EnumC5127b.DELETE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20010a[EnumC5127b.EDITOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20010a[EnumC5127b.SCALE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f20010a[EnumC5127b.ROTATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f20010a[EnumC5127b.IMAGE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f20010a[EnumC5127b.OUT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* renamed from: com.huantansheng.easyphotos.models.sticker.view.TextSticker$b */
    /* loaded from: classes.dex */
    public enum EnumC5127b {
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
    public class C5128c extends GestureDetector.SimpleOnGestureListener {
        private C5128c() {
            TextSticker.this = r1;
        }

        /* synthetic */ C5128c(TextSticker textSticker, C5126a c5126a) {
            this();
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            if (C5126a.f20010a[TextSticker.this.f20003t.ordinal()] == 5) {
                TextSticker.this.m23117q();
            }
            return super.onDoubleTap(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            TextSticker textSticker = TextSticker.this;
            textSticker.f19984a = true;
            textSticker.m23114l((int) motionEvent.getX(), (int) motionEvent.getY());
            if (TextSticker.this.f20003t == EnumC5127b.IMAGE) {
                TextSticker.this.m23102J();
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
            int i = C5126a.f20010a[TextSticker.this.f20003t.ordinal()];
            if (i != 3) {
                if (i == 5) {
                    if (motionEvent2.getPointerCount() == 2) {
                        if (TextSticker.this.f19999p + TextSticker.this.f20000q + TextSticker.this.f20001r + TextSticker.this.f20002s == 0.0f) {
                            TextSticker.this.m23101I(motionEvent2.getX(0), motionEvent2.getY(0), motionEvent2.getX(1), motionEvent2.getY(1));
                        }
                        TextSticker.this.m23115n(motionEvent2);
                    } else if (motionEvent2.getPointerCount() == 1) {
                        TextSticker.this.m23095A(-f, -f2);
                    }
                }
            }
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            if (C5126a.f20010a[TextSticker.this.f20003t.ordinal()] == 1) {
                TextSticker.this.mo18672o();
            }
            return true;
        }
    }

    public TextSticker(Context context, String str, int i, int i2) {
        super(context);
        this.f19985b = str;
        if (TextUtils.isEmpty(str)) {
            this.f19985b = context.getString(C3094j.f12984q);
        }
        this.f19983J = new Path();
        this.f19981H = getResources().getDisplayMetrics().widthPixels / 2;
        m23119s();
        m23122v();
        m23098E();
        m23124x(i, i2);
        m23123w();
        m23096C();
        m23121u();
        m23120t();
        this.f20006w = mo18671m(new Point((int) this.f19986c, (int) this.f19987d), new Point(((int) this.f19986c) / 2, ((int) this.f19987d) / 2));
        this.f20007x = 1000.0f;
        this.f20005v = new GestureDetector(context, new C5128c(this, null));
    }

    /* renamed from: A */
    public void m23095A(float f, float f2) {
        this.f19992i.postTranslate(f, f2);
        m23125z();
    }

    /* renamed from: C */
    private void m23096C() {
        C3086b.m14712e(this.f19988e);
        this.f19988e = Bitmap.createBitmap((int) this.f19986c, (int) this.f19987d, Bitmap.Config.ARGB_4444);
        Canvas canvas = new Canvas(this.f19988e);
        this.f19982I = canvas;
        this.f19980G.draw(canvas);
    }

    /* renamed from: D */
    private void m23097D() {
        float f = this.f19986c;
        float f2 = this.f19987d;
        this.f19993j = new float[]{0.0f, 0.0f, f, 0.0f, f, f2, 0.0f, f2, f / 2.0f, f2 / 2.0f};
    }

    /* renamed from: E */
    private void m23098E() {
        StaticLayout staticLayout;
        this.f19980G = new StaticLayout(this.f19985b, this.f19995l, this.f19981H, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, true);
        float f = this.f19977B;
        this.f19986c = f;
        this.f19987d = this.f19978C;
        if (f < staticLayout.getWidth()) {
            this.f19986c = this.f19980G.getWidth();
        }
        if (this.f19987d < this.f19980G.getHeight()) {
            this.f19987d = this.f19980G.getHeight();
        }
        this.f19979D = this.f19977B / this.f19986c;
    }

    /* renamed from: G */
    private void m23099G(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() == 2) {
            float mo18671m = mo18671m(new Point((int) motionEvent.getX(0), (int) motionEvent.getY(0)), new Point((int) motionEvent.getX(1), (int) motionEvent.getY(1)));
            if (this.f20007x == 1000.0f) {
                this.f20007x = mo18671m;
            }
            float[] fArr = this.f19994k;
            this.f19992i.postRotate(mo18671m - this.f20007x, fArr[8], fArr[9]);
            m23125z();
            this.f20007x = mo18671m;
            return;
        }
        Point point = new Point((int) motionEvent.getX(), (int) motionEvent.getY());
        float[] fArr2 = this.f19994k;
        float mo18671m2 = mo18671m(point, new Point((int) fArr2[8], (int) fArr2[9]));
        float[] fArr3 = this.f19994k;
        this.f19992i.postRotate(mo18671m2 - this.f20006w, fArr3[8], fArr3[9]);
        m23125z();
        this.f20006w = mo18671m2;
    }

    /* renamed from: H */
    private void m23100H(MotionEvent motionEvent) {
        float f;
        float x;
        float y;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        if (motionEvent.getPointerCount() == 2) {
            f3 = this.f20001r;
            f4 = this.f20002s;
            f5 = this.f19999p;
            f = this.f20000q;
            x = motionEvent.getX(1);
            y = motionEvent.getY(1);
            f2 = motionEvent.getX(0);
            f6 = motionEvent.getY(0);
        } else {
            float[] fArr = this.f19994k;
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
        float m23118r = m23118r(x, y, f2, f6) / m23118r(f3, f4, f5, f);
        if (getScaleValue() >= this.f19979D || m23118r >= 1.0f) {
            Matrix matrix = this.f19992i;
            float[] fArr2 = this.f19994k;
            matrix.postScale(m23118r, m23118r, fArr2[8], fArr2[9]);
            m23125z();
            if (motionEvent.getPointerCount() != 2) {
                return;
            }
            m23101I(f2, f6, x, y);
        }
    }

    /* renamed from: I */
    public void m23101I(float f, float f2, float f3, float f4) {
        this.f19999p = f;
        this.f20000q = f2;
        this.f20001r = f3;
        this.f20002s = f4;
    }

    /* renamed from: J */
    public void m23102J() {
        bringToFront();
        invalidate();
        this.f20008y.mo10544c();
    }

    /* renamed from: l */
    public void m23114l(int i, int i2) {
        EnumC5127b enumC5127b;
        int i3 = this.f19991h;
        RectF rectF = new RectF((i - (i3 / 2)) - 40, (i2 - (i3 / 2)) - 40, (i3 / 2) + i + 40, (i3 / 2) + i2 + 40);
        new Rect();
        float[] fArr = this.f19994k;
        if (rectF.contains(fArr[2] - 20.0f, fArr[3])) {
            enumC5127b = EnumC5127b.DELETE;
        } else {
            float[] fArr2 = this.f19994k;
            if (rectF.contains(fArr2[4] + 20.0f, fArr2[5])) {
                enumC5127b = EnumC5127b.SCALE;
            } else {
                RectF rectF2 = new RectF();
                this.f19983J.computeBounds(rectF2, true);
                Region region = new Region();
                region.setPath(this.f19983J, new Region((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom));
                if (region.contains(i, i2)) {
                    if (this.f20004u) {
                        this.f20004u = false;
                    }
                    if (!this.f19998o) {
                        this.f19998o = true;
                        this.f20008y.mo10543b();
                        postInvalidate();
                    }
                    enumC5127b = EnumC5127b.IMAGE;
                } else {
                    if (this.f19998o) {
                        this.f19998o = false;
                        postInvalidate();
                    }
                    if (!this.f20004u) {
                        this.f20004u = true;
                    }
                    enumC5127b = EnumC5127b.OUT;
                }
            }
        }
        this.f20003t = enumC5127b;
    }

    /* renamed from: n */
    public void m23115n(MotionEvent motionEvent) {
        m23100H(motionEvent);
        m23099G(motionEvent);
    }

    /* renamed from: p */
    private void m23116p(Canvas canvas) {
        this.f19983J.reset();
        Path path = this.f19983J;
        float[] fArr = this.f19994k;
        path.moveTo(fArr[0], fArr[1]);
        Path path2 = this.f19983J;
        float[] fArr2 = this.f19994k;
        path2.lineTo(fArr2[2], fArr2[3]);
        Path path3 = this.f19983J;
        float[] fArr3 = this.f19994k;
        path3.lineTo(fArr3[4], fArr3[5]);
        Path path4 = this.f19983J;
        float[] fArr4 = this.f19994k;
        path4.lineTo(fArr4[6], fArr4[7]);
        Path path5 = this.f19983J;
        float[] fArr5 = this.f19994k;
        path5.lineTo(fArr5[0], fArr5[1]);
        int i = 0;
        while (true) {
            if (i >= 7) {
                break;
            }
            float[] fArr6 = this.f19994k;
            if (i == 6) {
                canvas.drawLine(fArr6[i], fArr6[i + 1], fArr6[0], fArr6[1], this.f19997n);
                break;
            }
            int i2 = i + 2;
            canvas.drawLine(fArr6[i], fArr6[i + 1], fArr6[i2], fArr6[i + 3], this.f19997n);
            i = i2;
        }
        Bitmap bitmap = this.f19989f;
        float[] fArr7 = this.f19994k;
        float f = fArr7[2];
        int i3 = this.f19991h;
        canvas.drawBitmap(bitmap, f - (i3 / 2), fArr7[3] - (i3 / 2), this.f19996m);
        Bitmap bitmap2 = this.f19990g;
        float[] fArr8 = this.f19994k;
        float f2 = fArr8[4];
        int i4 = this.f19991h;
        canvas.drawBitmap(bitmap2, f2 - (i4 / 2), fArr8[5] - (i4 / 2), this.f19996m);
    }

    /* renamed from: q */
    public void m23117q() {
        this.f20008y.mo10542a();
    }

    /* renamed from: r */
    private float m23118r(float f, float f2, float f3, float f4) {
        float f5 = f - f3;
        float f6 = f2 - f4;
        return (float) Math.sqrt((f5 * f5) + (f6 * f6));
    }

    /* renamed from: s */
    private void m23119s() {
        this.f19989f = BitmapFactory.decodeResource(getResources(), C3093i.f12967b);
        this.f19990g = BitmapFactory.decodeResource(getResources(), C3093i.f12966a);
        this.f19991h = this.f19989f.getWidth();
    }

    /* renamed from: t */
    private void m23120t() {
        this.f19992i.postTranslate(this.f20009z, this.f19976A);
        this.f19992i.mapPoints(this.f19994k, this.f19993j);
    }

    /* renamed from: u */
    private void m23121u() {
        this.f19992i = new Matrix();
    }

    /* renamed from: v */
    private void m23122v() {
        TextPaint textPaint = new TextPaint();
        this.f19995l = textPaint;
        textPaint.setAntiAlias(true);
        this.f19995l.setDither(true);
        this.f19995l.setFilterBitmap(true);
        this.f19995l.setTypeface(Typeface.DEFAULT_BOLD);
        this.f19995l.setTextSize(getResources().getDimensionPixelSize(C3088d.f12866a));
        this.f19995l.setColor(-1);
        Paint paint = new Paint();
        this.f19996m = paint;
        paint.setAntiAlias(true);
        this.f19996m.setDither(true);
        this.f19996m.setFilterBitmap(true);
        Paint paint2 = new Paint();
        this.f19997n = paint2;
        paint2.setAntiAlias(true);
        this.f19996m.setDither(true);
        this.f19996m.setFilterBitmap(true);
        this.f19997n.setStrokeWidth(1.0f);
        this.f19997n.setColor(C0453b.m2466b(getContext(), 17170443));
    }

    /* renamed from: w */
    private void m23123w() {
        float f = this.f19986c;
        float f2 = this.f19987d;
        float[] fArr = {0.0f, 0.0f, f, 0.0f, f, f2, 0.0f, f2, f / 2.0f, f2 / 2.0f};
        this.f19993j = fArr;
        this.f19994k = (float[]) fArr.clone();
    }

    /* renamed from: x */
    private void m23124x(int i, int i2) {
        int i3 = i - (((int) this.f19986c) / 2);
        this.f20009z = i3;
        if (i3 < 100) {
            this.f20009z = i / 2;
        }
        int i4 = i2 - (((int) this.f19987d) / 2);
        this.f19976A = i4;
        if (i4 < 100) {
            this.f19976A = i2 / 2;
        }
    }

    /* renamed from: z */
    private void m23125z() {
        this.f19992i.mapPoints(this.f19994k, this.f19993j);
        postInvalidate();
    }

    /* renamed from: B */
    public void mo18665B(float f, float f2) {
        float[] fArr = this.f19994k;
        m23095A(f - fArr[8], f2 - fArr[1]);
    }

    /* renamed from: F */
    public void mo18666F(String str) {
        this.f19985b = str;
        m23098E();
        m23097D();
        m23096C();
        m23125z();
    }

    public float getScaleValue() {
        float[] fArr = this.f19993j;
        float f = ((fArr[8] - fArr[0]) * (fArr[8] - fArr[0])) + ((fArr[9] - fArr[1]) * (fArr[9] - fArr[1]));
        float[] fArr2 = this.f19994k;
        return (float) Math.sqrt((((fArr2[8] - fArr2[0]) * (fArr2[8] - fArr2[0])) + ((fArr2[9] - fArr2[1]) * (fArr2[9] - fArr2[1]))) / f);
    }

    public String getText() {
        return this.f19985b;
    }

    public int getTextAlpha() {
        return this.f19995l.getAlpha();
    }

    public int getTextColor() {
        return this.f19995l.getColor();
    }

    /* renamed from: m */
    public float mo18671m(Point point, Point point2) {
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
    public void mo18672o() {
        Objects.requireNonNull(this.f20008y, "OnStickerClickListener listener is null");
        setVisibility(8);
        C3086b.m14712e(this.f19988e);
        this.f20008y.onDelete();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawBitmap(this.f19988e, this.f19992i, this.f19996m);
        if (this.f19998o) {
            m23116p(canvas);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.f20005v.onTouchEvent(motionEvent);
        if (1 == motionEvent.getAction() || 6 == motionEvent.getAction() || 6 == motionEvent.getAction() || 262 == motionEvent.getAction()) {
            m23101I(0.0f, 0.0f, 0.0f, 0.0f);
            this.f20007x = 1000.0f;
            float[] fArr = this.f19994k;
            Point point = new Point((int) fArr[4], (int) fArr[5]);
            float[] fArr2 = this.f19994k;
            this.f20006w = mo18671m(point, new Point((int) fArr2[8], (int) fArr2[9]));
        }
        return !this.f20004u;
    }

    public void setOnStickerClickListener(AbstractC3112a abstractC3112a) {
        this.f20008y = abstractC3112a;
    }

    public void setTextAlpha(int i) {
        this.f19995l.setAlpha(i);
        m23098E();
        m23097D();
        m23096C();
        m23125z();
    }

    public void setTextColor(int i) {
        this.f19995l.setColor(i);
        m23098E();
        m23097D();
        m23096C();
        m23125z();
    }

    public void setUsing(boolean z) {
        this.f19998o = z;
        postInvalidate();
    }

    /* renamed from: y */
    public boolean mo18679y() {
        return this.f19998o;
    }
}
