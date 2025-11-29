package tencent.p681v6;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import java.util.Objects;

/* renamed from: tencent.v6.l0 */
/* loaded from: classes.dex */
public final class SubtitlePainter {

    /* renamed from: A */
    public int f22417A;

    /* renamed from: B */
    public int f22418B;

    /* renamed from: C */
    public int f22419C;

    /* renamed from: D */
    public int f22420D;

    /* renamed from: E */
    public StaticLayout f22421E;

    /* renamed from: F */
    public StaticLayout f22422F;

    /* renamed from: G */
    public int f22423G;

    /* renamed from: H */
    public int f22424H;

    /* renamed from: I */
    public int f22425I;

    /* renamed from: J */
    public Rect f22426J;

    /* renamed from: a */
    public final float f22427a;

    /* renamed from: b */
    public final float f22428b;

    /* renamed from: c */
    public final float f22429c;

    /* renamed from: d */
    public final float f22430d;

    /* renamed from: e */
    public final float f22431e;

    /* renamed from: f */
    public final TextPaint f22432f;

    /* renamed from: g */
    public final Paint f22433g;

    /* renamed from: h */
    public final Paint f22434h;

    /* renamed from: i */
    public CharSequence f22435i;

    /* renamed from: j */
    public Layout.Alignment f22436j;

    /* renamed from: k */
    public Bitmap f22437k;

    /* renamed from: l */
    public float f22438l;

    /* renamed from: m */
    public int f22439m;

    /* renamed from: n */
    public int f22440n;

    /* renamed from: o */
    public float f22441o;

    /* renamed from: p */
    public int f22442p;

    /* renamed from: q */
    public float f22443q;

    /* renamed from: r */
    public float f22444r;

    /* renamed from: s */
    public int f22445s;

    /* renamed from: t */
    public int f22446t;

    /* renamed from: u */
    public int f22447u;

    /* renamed from: v */
    public int f22448v;

    /* renamed from: w */
    public int f22449w;

    /* renamed from: x */
    public float f22450x;

    /* renamed from: y */
    public float f22451y;

    /* renamed from: z */
    public float f22452z;

    public SubtitlePainter(Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, new int[]{16843287, 16843288}, 0, 0);
        this.f22431e = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f22430d = obtainStyledAttributes.getFloat(1, 1.0f);
        obtainStyledAttributes.recycle();
        float round = Math.round((context.getResources().getDisplayMetrics().densityDpi * 2.0f) / 160.0f);
        this.f22427a = round;
        this.f22428b = round;
        this.f22429c = round;
        TextPaint textPaint = new TextPaint();
        this.f22432f = textPaint;
        textPaint.setAntiAlias(true);
        textPaint.setSubpixelText(true);
        Paint paint = new Paint();
        this.f22433g = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint();
        this.f22434h = paint2;
        paint2.setAntiAlias(true);
        paint2.setFilterBitmap(true);
    }

    /* renamed from: a */
    public final void m2395a(Canvas canvas, boolean z) {
        if (z) {
            StaticLayout staticLayout = this.f22421E;
            StaticLayout staticLayout2 = this.f22422F;
            if (staticLayout != null && staticLayout2 != null) {
                int save = canvas.save();
                canvas.translate(this.f22423G, this.f22424H);
                if (Color.alpha(this.f22447u) > 0) {
                    this.f22433g.setColor(this.f22447u);
                    canvas.drawRect(-this.f22425I, 0.0f, staticLayout.getWidth() + this.f22425I, staticLayout.getHeight(), this.f22433g);
                }
                int i = this.f22449w;
                boolean z2 = true;
                if (i == 1) {
                    this.f22432f.setStrokeJoin(Paint.Join.ROUND);
                    this.f22432f.setStrokeWidth(this.f22427a);
                    this.f22432f.setColor(this.f22448v);
                    this.f22432f.setStyle(Paint.Style.FILL_AND_STROKE);
                    staticLayout2.draw(canvas);
                } else if (i == 2) {
                    TextPaint textPaint = this.f22432f;
                    float f = this.f22428b;
                    float f2 = this.f22429c;
                    textPaint.setShadowLayer(f, f2, f2, this.f22448v);
                } else if (i == 3 || i == 4) {
                    if (i != 3) {
                        z2 = false;
                    }
                    int i2 = -1;
                    int i3 = z2 ? -1 : this.f22448v;
                    if (z2) {
                        i2 = this.f22448v;
                    }
                    float f3 = this.f22428b / 2.0f;
                    this.f22432f.setColor(this.f22445s);
                    this.f22432f.setStyle(Paint.Style.FILL);
                    float f4 = -f3;
                    this.f22432f.setShadowLayer(this.f22428b, f4, f4, i3);
                    staticLayout2.draw(canvas);
                    this.f22432f.setShadowLayer(this.f22428b, f3, f3, i2);
                }
                this.f22432f.setColor(this.f22445s);
                this.f22432f.setStyle(Paint.Style.FILL);
                staticLayout.draw(canvas);
                this.f22432f.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
                canvas.restoreToCount(save);
                return;
            }
            return;
        }
        Objects.requireNonNull(this.f22426J);
        Objects.requireNonNull(this.f22437k);
        canvas.drawBitmap(this.f22437k, (Rect) null, this.f22426J, this.f22434h);
    }
}
