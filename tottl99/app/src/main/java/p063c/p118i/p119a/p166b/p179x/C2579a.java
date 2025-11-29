package p063c.p118i.p119a.p166b.p179x;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import p006b.p028g.p029d.C0999a;

/* renamed from: c.i.a.b.x.a */
/* loaded from: classes.dex */
public class C2579a {

    /* renamed from: a */
    private static final int[] f11833a = new int[3];

    /* renamed from: b */
    private static final float[] f11834b = {0.0f, 0.5f, 1.0f};

    /* renamed from: c */
    private static final int[] f11835c = new int[4];

    /* renamed from: d */
    private static final float[] f11836d = {0.0f, 0.0f, 0.5f, 1.0f};

    /* renamed from: e */
    private final Paint f11837e;

    /* renamed from: f */
    private final Paint f11838f;

    /* renamed from: g */
    private final Paint f11839g;

    /* renamed from: h */
    private int f11840h;

    /* renamed from: i */
    private int f11841i;

    /* renamed from: j */
    private int f11842j;

    /* renamed from: k */
    private final Path f11843k;

    /* renamed from: l */
    private Paint f11844l;

    public C2579a() {
        this(-16777216);
    }

    public C2579a(int i) {
        this.f11843k = new Path();
        this.f11844l = new Paint();
        this.f11837e = new Paint();
        mo9272d(i);
        this.f11844l.setColor(0);
        Paint paint = new Paint(4);
        this.f11838f = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f11839g = new Paint(paint);
    }

    /* renamed from: a */
    public void mo9269a(Canvas canvas, Matrix matrix, RectF rectF, int i, float f, float f2) {
        boolean z = f2 < 0.0f;
        Path path = this.f11843k;
        if (z) {
            int[] iArr = f11835c;
            iArr[0] = 0;
            iArr[1] = this.f11842j;
            iArr[2] = this.f11841i;
            iArr[3] = this.f11840h;
        } else {
            path.rewind();
            path.moveTo(rectF.centerX(), rectF.centerY());
            path.arcTo(rectF, f, f2);
            path.close();
            float f3 = -i;
            rectF.inset(f3, f3);
            int[] iArr2 = f11835c;
            iArr2[0] = 0;
            iArr2[1] = this.f11840h;
            iArr2[2] = this.f11841i;
            iArr2[3] = this.f11842j;
        }
        float width = rectF.width() / 2.0f;
        if (width <= 0.0f) {
            return;
        }
        float f4 = 1.0f - (i / width);
        float[] fArr = f11836d;
        fArr[1] = f4;
        fArr[2] = ((1.0f - f4) / 2.0f) + f4;
        this.f11838f.setShader(new RadialGradient(rectF.centerX(), rectF.centerY(), width, f11835c, fArr, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        if (!z) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            canvas.drawPath(path, this.f11844l);
        }
        canvas.drawArc(rectF, f, f2, true, this.f11838f);
        canvas.restore();
    }

    /* renamed from: b */
    public void mo9270b(Canvas canvas, Matrix matrix, RectF rectF, int i) {
        rectF.bottom += i;
        rectF.offset(0.0f, -i);
        int[] iArr = f11833a;
        iArr[0] = this.f11842j;
        iArr[1] = this.f11841i;
        iArr[2] = this.f11840h;
        Paint paint = this.f11839g;
        float f = rectF.left;
        paint.setShader(new LinearGradient(f, rectF.top, f, rectF.bottom, iArr, f11834b, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.drawRect(rectF, this.f11839g);
        canvas.restore();
    }

    /* renamed from: c */
    public Paint mo9271c() {
        return this.f11837e;
    }

    /* renamed from: d */
    public void mo9272d(int i) {
        this.f11840h = C0999a.m5763e(i, 68);
        this.f11841i = C0999a.m5763e(i, 20);
        this.f11842j = C0999a.m5763e(i, 0);
        this.f11837e.setColor(this.f11840h);
    }
}
