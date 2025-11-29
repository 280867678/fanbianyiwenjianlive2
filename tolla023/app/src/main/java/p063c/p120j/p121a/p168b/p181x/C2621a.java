package p063c.p120j.p121a.p168b.p181x;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import p006b.p028g.p029d.C1025a;

/* renamed from: c.j.a.b.x.a */
/* loaded from: classes.dex */
public class C2621a {

    /* renamed from: a */
    private static final int[] f11867a = new int[3];

    /* renamed from: b */
    private static final float[] f11868b = {0.0f, 0.5f, 1.0f};

    /* renamed from: c */
    private static final int[] f11869c = new int[4];

    /* renamed from: d */
    private static final float[] f11870d = {0.0f, 0.0f, 0.5f, 1.0f};

    /* renamed from: e */
    private final Paint f11871e;

    /* renamed from: f */
    private final Paint f11872f;

    /* renamed from: g */
    private final Paint f11873g;

    /* renamed from: h */
    private int f11874h;

    /* renamed from: i */
    private int f11875i;

    /* renamed from: j */
    private int f11876j;

    /* renamed from: k */
    private final Path f11877k;

    /* renamed from: l */
    private Paint f11878l;

    public C2621a() {
        this(-16777216);
    }

    public C2621a(int i) {
        this.f11877k = new Path();
        this.f11878l = new Paint();
        this.f11871e = new Paint();
        m17620d(i);
        this.f11878l.setColor(0);
        Paint paint = new Paint(4);
        this.f11872f = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f11873g = new Paint(paint);
    }

    /* renamed from: a */
    public void m17623a(Canvas canvas, Matrix matrix, RectF rectF, int i, float f, float f2) {
        boolean z = f2 < 0.0f;
        Path path = this.f11877k;
        if (z) {
            int[] iArr = f11869c;
            iArr[0] = 0;
            iArr[1] = this.f11876j;
            iArr[2] = this.f11875i;
            iArr[3] = this.f11874h;
        } else {
            path.rewind();
            path.moveTo(rectF.centerX(), rectF.centerY());
            path.arcTo(rectF, f, f2);
            path.close();
            float f3 = -i;
            rectF.inset(f3, f3);
            int[] iArr2 = f11869c;
            iArr2[0] = 0;
            iArr2[1] = this.f11874h;
            iArr2[2] = this.f11875i;
            iArr2[3] = this.f11876j;
        }
        float width = rectF.width() / 2.0f;
        if (width <= 0.0f) {
            return;
        }
        float f4 = 1.0f - (i / width);
        float[] fArr = f11870d;
        fArr[1] = f4;
        fArr[2] = ((1.0f - f4) / 2.0f) + f4;
        this.f11872f.setShader(new RadialGradient(rectF.centerX(), rectF.centerY(), width, f11869c, fArr, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        if (!z) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            canvas.drawPath(path, this.f11878l);
        }
        canvas.drawArc(rectF, f, f2, true, this.f11872f);
        canvas.restore();
    }

    /* renamed from: b */
    public void m17622b(Canvas canvas, Matrix matrix, RectF rectF, int i) {
        rectF.bottom += i;
        rectF.offset(0.0f, -i);
        int[] iArr = f11867a;
        iArr[0] = this.f11876j;
        iArr[1] = this.f11875i;
        iArr[2] = this.f11874h;
        Paint paint = this.f11873g;
        float f = rectF.left;
        paint.setShader(new LinearGradient(f, rectF.top, f, rectF.bottom, iArr, f11868b, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.drawRect(rectF, this.f11873g);
        canvas.restore();
    }

    /* renamed from: c */
    public Paint m17621c() {
        return this.f11871e;
    }

    /* renamed from: d */
    public void m17620d(int i) {
        this.f11874h = C1025a.m23067e(i, 68);
        this.f11875i = C1025a.m23067e(i, 20);
        this.f11876j = C1025a.m23067e(i, 0);
        this.f11871e.setColor(this.f11874h);
    }
}
