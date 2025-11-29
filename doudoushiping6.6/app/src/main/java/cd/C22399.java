package cd;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.support.p019v4.util.ArrayMap;

/* renamed from: cd.̖̖̙̖̙ */
/* loaded from: classes6.dex */
public class C22399 {

    /* renamed from: ̖̖̗̗̙̗ */
    private static final Matrix f68036 = new Matrix();
    private int mChangingConfigurations;

    /* renamed from: ̖̖̗̗̖̗ */
    float f68037;

    /* renamed from: ̖̖̗̗̖̙ */
    private PathMeasure f68038;

    /* renamed from: ̖̖̗̗̙̖ */
    String f68039;

    /* renamed from: ̖̖̗̗̙̙ */
    private final Path f68040;

    /* renamed from: ̖̖̗̙̗̗ */
    private Paint f68041;

    /* renamed from: ̖̙̖̗̗̖ */
    float f68042;

    /* renamed from: ̖̙̖̗̗̗ */
    final C22382 f68043;

    /* renamed from: ̖̙̗̖̖̙ */
    private final Matrix f68044;

    /* renamed from: ̖̙̙̗̗̖ */
    private final Path f68045;

    /* renamed from: ̙̖̗̖̙̗ */
    float f68046;

    /* renamed from: ̙̖̗̙̖̖ */
    private Paint f68047;

    /* renamed from: ̙̖̗̙̗̙ */
    int f68048;

    /* renamed from: ̙̙̗̖̖̙ */
    float f68049;

    /* renamed from: ̙̙̗̖̙̙ */
    final ArrayMap<String, Object> f68050;

    /* renamed from: ̖ */
    private static float m69570(float f, float f2, float f3, float f4) {
        return (f * f4) - (f2 * f3);
    }

    /* renamed from: ̖ */
    public static /* synthetic */ Paint m69569(C22399 r0) {
        return r0.f68041;
    }

    /* renamed from: ̖ */
    public static /* synthetic */ Paint m69568(C22399 r0, Paint paint) {
        r0.f68041 = paint;
        return paint;
    }

    /* renamed from: ̗ */
    public static /* synthetic */ Paint m69563(C22399 r0) {
        return r0.f68047;
    }

    /* renamed from: ̗ */
    public static /* synthetic */ Paint m69562(C22399 r0, Paint paint) {
        r0.f68047 = paint;
        return paint;
    }

    public C22399() {
        this.f68044 = new Matrix();
        this.f68049 = 0.0f;
        this.f68042 = 0.0f;
        this.f68046 = 0.0f;
        this.f68037 = 0.0f;
        this.f68048 = 255;
        this.f68039 = null;
        this.f68050 = new ArrayMap<>();
        this.f68043 = new C22382();
        this.f68045 = new Path();
        this.f68040 = new Path();
    }

    public void setRootAlpha(int i) {
        this.f68048 = i;
    }

    public int getRootAlpha() {
        return this.f68048;
    }

    public void setAlpha(float f) {
        setRootAlpha((int) (f * 255.0f));
    }

    public float getAlpha() {
        return getRootAlpha() / 255.0f;
    }

    public C22399(C22399 r4) {
        this.f68044 = new Matrix();
        this.f68049 = 0.0f;
        this.f68042 = 0.0f;
        this.f68046 = 0.0f;
        this.f68037 = 0.0f;
        this.f68048 = 255;
        this.f68039 = null;
        this.f68050 = new ArrayMap<>();
        this.f68043 = new C22382(r4.f68043, this.f68050);
        this.f68045 = new Path(r4.f68045);
        this.f68040 = new Path(r4.f68040);
        this.f68049 = r4.f68049;
        this.f68042 = r4.f68042;
        this.f68046 = r4.f68046;
        this.f68037 = r4.f68037;
        this.mChangingConfigurations = r4.mChangingConfigurations;
        this.f68048 = r4.f68048;
        this.f68039 = r4.f68039;
        String str = r4.f68039;
        if (str != null) {
            this.f68050.put(str, this);
        }
    }

    /* renamed from: ̗ */
    private void m69565(C22382 r10, Matrix matrix, Canvas canvas, int i, int i2, ColorFilter colorFilter) {
        Matrix matrix2;
        Matrix matrix3;
        Matrix matrix4;
        Matrix matrix5;
        matrix2 = r10.f67963;
        matrix2.set(matrix);
        matrix3 = r10.f67963;
        matrix4 = r10.f67965;
        matrix3.preConcat(matrix4);
        canvas.save();
        for (int i3 = 0; i3 < r10.f67970.size(); i3++) {
            Object obj = r10.f67970.get(i3);
            if (obj instanceof C22382) {
                matrix5 = r10.f67963;
                m69565((C22382) obj, matrix5, canvas, i, i2, colorFilter);
            } else if (obj instanceof C22378) {
                m69564(r10, (C22378) obj, canvas, i, i2, colorFilter);
            }
        }
        canvas.restore();
    }

    /* renamed from: ̗ */
    public void m69567(Canvas canvas, int i, int i2, ColorFilter colorFilter) {
        m69565(this.f68043, f68036, canvas, i, i2, colorFilter);
    }

    /* renamed from: ̗ */
    private void m69564(C22382 r8, C22378 r9, Canvas canvas, int i, int i2, ColorFilter colorFilter) {
        Matrix matrix;
        float f = i / this.f68046;
        float f2 = i2 / this.f68037;
        float min = Math.min(f, f2);
        matrix = r8.f67963;
        this.f68044.set(matrix);
        this.f68044.postScale(f, f2);
        float f3 = m69566(matrix);
        if (f3 != 0.0f) {
            r9.m69594(this.f68045);
            Path path = this.f68045;
            this.f68040.reset();
            if (r9.mo72654()) {
                this.f68040.addPath(path, this.f68044);
                canvas.clipPath(this.f68040);
                return;
            }
            C22386 r92 = (C22386) r9;
            if (!(r92.f67996 == 0.0f && r92.f67990 == 1.0f)) {
                float f4 = (r92.f67996 + r92.f67992) % 1.0f;
                float f5 = (r92.f67990 + r92.f67992) % 1.0f;
                if (this.f68038 == null) {
                    this.f68038 = new PathMeasure();
                }
                this.f68038.setPath(this.f68045, false);
                float length = this.f68038.getLength();
                float f6 = f4 * length;
                float f7 = f5 * length;
                path.reset();
                if (f6 > f7) {
                    this.f68038.getSegment(f6, length, path, true);
                    this.f68038.getSegment(0.0f, f7, path, true);
                } else {
                    this.f68038.getSegment(f6, f7, path, true);
                }
                path.rLineTo(0.0f, 0.0f);
            }
            this.f68040.addPath(path, this.f68044);
            if (r92.f67987 != 0) {
                if (this.f68047 == null) {
                    this.f68047 = new Paint();
                    this.f68047.setStyle(Paint.Style.FILL);
                    this.f68047.setAntiAlias(true);
                }
                Paint paint = this.f68047;
                paint.setColor(C22369.m72670(r92.f67987, r92.f67991));
                paint.setColorFilter(colorFilter);
                this.f68040.setFillType(r92.f67988 == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                canvas.drawPath(this.f68040, paint);
            }
            if (r92.f67997 != 0) {
                if (this.f68041 == null) {
                    this.f68041 = new Paint();
                    this.f68041.setStyle(Paint.Style.STROKE);
                    this.f68041.setAntiAlias(true);
                }
                Paint paint2 = this.f68041;
                if (r92.f67995 != null) {
                    paint2.setStrokeJoin(r92.f67995);
                }
                if (r92.f67989 != null) {
                    paint2.setStrokeCap(r92.f67989);
                }
                paint2.setStrokeMiter(r92.f67994);
                paint2.setColor(C22369.m72670(r92.f67997, r92.f67993));
                paint2.setColorFilter(colorFilter);
                paint2.setStrokeWidth(r92.mStrokeWidth * min * f3);
                canvas.drawPath(this.f68040, paint2);
            }
        }
    }

    /* renamed from: ̗ */
    private float m69566(Matrix matrix) {
        float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
        matrix.mapVectors(fArr);
        float f = m69570(fArr[0], fArr[1], fArr[2], fArr[3]);
        float max = Math.max((float) Math.hypot(fArr[0], fArr[1]), (float) Math.hypot(fArr[2], fArr[3]));
        if (max > 0.0f) {
            return Math.abs(f) / max;
        }
        return 0.0f;
    }
}
