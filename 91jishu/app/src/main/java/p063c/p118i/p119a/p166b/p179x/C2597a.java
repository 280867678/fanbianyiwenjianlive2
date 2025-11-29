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
import p006b.p028g.p029d.C1017a;

/* renamed from: c.i.a.b.x.a */
/* loaded from: classes.dex */
public class C2597a {

    /* renamed from: a */
    private static final int[] f11839a = new int[3];

    /* renamed from: b */
    private static final float[] f11840b = {0.0f, 0.5f, 1.0f};

    /* renamed from: c */
    private static final int[] f11841c = new int[4];

    /* renamed from: d */
    private static final float[] f11842d = {0.0f, 0.0f, 0.5f, 1.0f};

    /* renamed from: e */
    private final Paint f11843e;

    /* renamed from: f */
    private final Paint f11844f;

    /* renamed from: g */
    private final Paint f11845g;

    /* renamed from: h */
    private int f11846h;

    /* renamed from: i */
    private int f11847i;

    /* renamed from: j */
    private int f11848j;

    /* renamed from: k */
    private final Path f11849k;

    /* renamed from: l */
    private Paint f11850l;

    public C2597a() {
        this(-16777216);
    }

    public C2597a(int i) {
        this.f11849k = new Path();
        this.f11850l = new Paint();
        this.f11843e = new Paint();
        m16613d(i);
        this.f11850l.setColor(0);
        Paint paint = new Paint(4);
        this.f11844f = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f11845g = new Paint(paint);
    }

    /* renamed from: a */
    public void m16616a(Canvas canvas, Matrix matrix, RectF rectF, int i, float f, float f2) {
        boolean z = f2 < 0.0f;
        Path path = this.f11849k;
        if (z) {
            int[] iArr = f11841c;
            iArr[0] = 0;
            iArr[1] = this.f11848j;
            iArr[2] = this.f11847i;
            iArr[3] = this.f11846h;
        } else {
            path.rewind();
            path.moveTo(rectF.centerX(), rectF.centerY());
            path.arcTo(rectF, f, f2);
            path.close();
            float f3 = -i;
            rectF.inset(f3, f3);
            int[] iArr2 = f11841c;
            iArr2[0] = 0;
            iArr2[1] = this.f11846h;
            iArr2[2] = this.f11847i;
            iArr2[3] = this.f11848j;
        }
        float width = rectF.width() / 2.0f;
        if (width <= 0.0f) {
            return;
        }
        float f4 = 1.0f - (i / width);
        float[] fArr = f11842d;
        fArr[1] = f4;
        fArr[2] = ((1.0f - f4) / 2.0f) + f4;
        this.f11844f.setShader(new RadialGradient(rectF.centerX(), rectF.centerY(), width, f11841c, fArr, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        if (!z) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            canvas.drawPath(path, this.f11850l);
        }
        canvas.drawArc(rectF, f, f2, true, this.f11844f);
        canvas.restore();
    }

    /* renamed from: b */
    public void m16615b(Canvas canvas, Matrix matrix, RectF rectF, int i) {
        rectF.bottom += i;
        rectF.offset(0.0f, -i);
        int[] iArr = f11839a;
        iArr[0] = this.f11848j;
        iArr[1] = this.f11847i;
        iArr[2] = this.f11846h;
        Paint paint = this.f11845g;
        float f = rectF.left;
        paint.setShader(new LinearGradient(f, rectF.top, f, rectF.bottom, iArr, f11840b, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.drawRect(rectF, this.f11845g);
        canvas.restore();
    }

    /* renamed from: c */
    public Paint m16614c() {
        return this.f11843e;
    }

    /* renamed from: d */
    public void m16613d(int i) {
        this.f11846h = C1017a.m22022e(i, 68);
        this.f11847i = C1017a.m22022e(i, 20);
        this.f11848j = C1017a.m22022e(i, 0);
        this.f11843e.setColor(this.f11846h);
    }
}
