package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import androidx.constraintlayout.motion.widget.C0353q;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.C0405b;
import androidx.constraintlayout.widget.C0408c;
import androidx.constraintlayout.widget.C0416f;
import androidx.constraintlayout.widget.C0417g;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Constraints;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import p006b.p021e.p022a.p023a.C0958g;
import p006b.p021e.p024b.p025k.AbstractC0990i;
import p006b.p021e.p024b.p025k.C0976a;
import p006b.p021e.p024b.p025k.C0982e;
import p006b.p021e.p024b.p025k.C0985f;
import p006b.p021e.p024b.p025k.C0986g;
import p006b.p021e.p024b.p025k.C0988h;
import p006b.p021e.p024b.p025k.C0991j;
import p006b.p021e.p024b.p025k.C0993l;
import p006b.p028g.p038l.AbstractC1149n;

/* loaded from: classes.dex */
public class MotionLayout extends ConstraintLayout implements AbstractC1149n {

    /* renamed from: x */
    public static boolean f1407x;

    /* renamed from: A0 */
    int f1409A0;

    /* renamed from: B0 */
    int f1411B0;

    /* renamed from: C0 */
    int f1413C0;

    /* renamed from: D0 */
    int f1415D0;

    /* renamed from: E0 */
    int f1416E0;

    /* renamed from: F0 */
    int f1417F0;

    /* renamed from: G0 */
    float f1419G0;

    /* renamed from: J0 */
    private C0313h f1425J0;

    /* renamed from: O */
    private long f1434O;

    /* renamed from: Q */
    private boolean f1438Q;

    /* renamed from: T */
    private AbstractC0314i f1441T;

    /* renamed from: U */
    private float f1442U;

    /* renamed from: V */
    private float f1443V;

    /* renamed from: a0 */
    C0309d f1445a0;

    /* renamed from: e0 */
    private C0317b f1449e0;

    /* renamed from: g0 */
    int f1451g0;

    /* renamed from: h0 */
    int f1452h0;

    /* renamed from: i0 */
    int f1453i0;

    /* renamed from: j0 */
    int f1454j0;

    /* renamed from: l0 */
    float f1456l0;

    /* renamed from: m0 */
    float f1457m0;

    /* renamed from: n0 */
    long f1458n0;

    /* renamed from: o0 */
    float f1459o0;

    /* renamed from: y */
    C0353q f1469y;

    /* renamed from: z */
    Interpolator f1471z;

    /* renamed from: A */
    float f1408A = 0.0f;

    /* renamed from: B */
    private int f1410B = -1;

    /* renamed from: C */
    int f1412C = -1;

    /* renamed from: D */
    private int f1414D = -1;

    /* renamed from: G */
    private int f1418G = 0;

    /* renamed from: H */
    private int f1420H = 0;

    /* renamed from: I */
    private boolean f1422I = true;

    /* renamed from: J */
    HashMap<View, C0350n> f1424J = new HashMap<>();

    /* renamed from: K */
    private long f1426K = 0;

    /* renamed from: L */
    private float f1428L = 1.0f;

    /* renamed from: M */
    float f1430M = 0.0f;

    /* renamed from: N */
    float f1432N = 0.0f;

    /* renamed from: P */
    float f1436P = 0.0f;

    /* renamed from: R */
    boolean f1439R = false;

    /* renamed from: S */
    boolean f1440S = false;

    /* renamed from: W */
    int f1444W = 0;

    /* renamed from: b0 */
    private boolean f1446b0 = false;

    /* renamed from: c0 */
    private C0958g f1447c0 = new C0958g();

    /* renamed from: d0 */
    private C0308c f1448d0 = new C0308c();

    /* renamed from: f0 */
    boolean f1450f0 = true;

    /* renamed from: k0 */
    boolean f1455k0 = false;

    /* renamed from: p0 */
    private boolean f1460p0 = false;

    /* renamed from: q0 */
    private ArrayList<MotionHelper> f1461q0 = null;

    /* renamed from: r0 */
    private ArrayList<MotionHelper> f1462r0 = null;

    /* renamed from: s0 */
    private ArrayList<AbstractC0314i> f1463s0 = null;

    /* renamed from: t0 */
    private int f1464t0 = 0;

    /* renamed from: u0 */
    private long f1465u0 = -1;

    /* renamed from: v0 */
    private float f1466v0 = 0.0f;

    /* renamed from: w0 */
    private int f1467w0 = 0;

    /* renamed from: x0 */
    private float f1468x0 = 0.0f;

    /* renamed from: y0 */
    boolean f1470y0 = false;

    /* renamed from: z0 */
    protected boolean f1472z0 = false;

    /* renamed from: H0 */
    private C0321e f1421H0 = new C0321e();

    /* renamed from: I0 */
    private boolean f1423I0 = false;

    /* renamed from: K0 */
    EnumC0315j f1427K0 = EnumC0315j.UNDEFINED;

    /* renamed from: L0 */
    C0310e f1429L0 = new C0310e();

    /* renamed from: M0 */
    private boolean f1431M0 = false;

    /* renamed from: N0 */
    private RectF f1433N0 = new RectF();

    /* renamed from: O0 */
    private View f1435O0 = null;

    /* renamed from: P0 */
    ArrayList<Integer> f1437P0 = new ArrayList<>();

    /* renamed from: androidx.constraintlayout.motion.widget.MotionLayout$a */
    /* loaded from: classes.dex */
    class RunnableC0306a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ View f1473a;

        RunnableC0306a(View view) {
            MotionLayout.this = r1;
            this.f1473a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f1473a.setNestedScrollingEnabled(true);
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.MotionLayout$b */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C0307b {

        /* renamed from: a */
        static final /* synthetic */ int[] f1475a;

        static {
            int[] iArr = new int[EnumC0315j.values().length];
            f1475a = iArr;
            try {
                iArr[EnumC0315j.UNDEFINED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1475a[EnumC0315j.SETUP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1475a[EnumC0315j.MOVING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1475a[EnumC0315j.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.motion.widget.MotionLayout$c */
    /* loaded from: classes.dex */
    public class C0308c extends AbstractanimationInterpolatorC0351o {

        /* renamed from: a */
        float f1476a = 0.0f;

        /* renamed from: b */
        float f1477b = 0.0f;

        /* renamed from: c */
        float f1478c;

        C0308c() {
            MotionLayout.this = r1;
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractanimationInterpolatorC0351o
        /* renamed from: a */
        public float mo23525a() {
            return MotionLayout.this.f1408A;
        }

        /* renamed from: b */
        public void m26357b(float f, float f2, float f3) {
            this.f1476a = f;
            this.f1477b = f2;
            this.f1478c = f3;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2;
            float f3 = this.f1476a;
            if (f3 > 0.0f) {
                float f4 = this.f1478c;
                if (f3 / f4 < f) {
                    f = f3 / f4;
                }
                MotionLayout.this.f1408A = f3 - (f4 * f);
                f2 = (f3 * f) - (((f4 * f) * f) / 2.0f);
            } else {
                float f5 = this.f1478c;
                if ((-f3) / f5 < f) {
                    f = (-f3) / f5;
                }
                MotionLayout.this.f1408A = (f5 * f) + f3;
                f2 = (f3 * f) + (((f5 * f) * f) / 2.0f);
            }
            return f2 + this.f1477b;
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.MotionLayout$d */
    /* loaded from: classes.dex */
    private class C0309d {

        /* renamed from: a */
        float[] f1480a;

        /* renamed from: d */
        Path f1483d;

        /* renamed from: e */
        Paint f1484e;

        /* renamed from: f */
        Paint f1485f;

        /* renamed from: g */
        Paint f1486g;

        /* renamed from: h */
        Paint f1487h;

        /* renamed from: i */
        Paint f1488i;

        /* renamed from: p */
        DashPathEffect f1495p;

        /* renamed from: q */
        int f1496q;

        /* renamed from: t */
        int f1499t;

        /* renamed from: k */
        final int f1490k = -21965;

        /* renamed from: l */
        final int f1491l = -2067046;

        /* renamed from: m */
        final int f1492m = -13391360;

        /* renamed from: n */
        final int f1493n = 1996488704;

        /* renamed from: o */
        final int f1494o = 10;

        /* renamed from: r */
        Rect f1497r = new Rect();

        /* renamed from: s */
        boolean f1498s = false;

        /* renamed from: j */
        private float[] f1489j = new float[8];

        /* renamed from: c */
        float[] f1482c = new float[100];

        /* renamed from: b */
        int[] f1481b = new int[50];

        public C0309d() {
            MotionLayout.this = r7;
            this.f1499t = 1;
            Paint paint = new Paint();
            this.f1484e = paint;
            paint.setAntiAlias(true);
            this.f1484e.setColor(-21965);
            this.f1484e.setStrokeWidth(2.0f);
            this.f1484e.setStyle(Paint.Style.STROKE);
            Paint paint2 = new Paint();
            this.f1485f = paint2;
            paint2.setAntiAlias(true);
            this.f1485f.setColor(-2067046);
            this.f1485f.setStrokeWidth(2.0f);
            this.f1485f.setStyle(Paint.Style.STROKE);
            Paint paint3 = new Paint();
            this.f1486g = paint3;
            paint3.setAntiAlias(true);
            this.f1486g.setColor(-13391360);
            this.f1486g.setStrokeWidth(2.0f);
            this.f1486g.setStyle(Paint.Style.STROKE);
            Paint paint4 = new Paint();
            this.f1487h = paint4;
            paint4.setAntiAlias(true);
            this.f1487h.setColor(-13391360);
            this.f1487h.setTextSize(r7.getContext().getResources().getDisplayMetrics().density * 12.0f);
            Paint paint5 = new Paint();
            this.f1488i = paint5;
            paint5.setAntiAlias(true);
            DashPathEffect dashPathEffect = new DashPathEffect(new float[]{4.0f, 8.0f}, 0.0f);
            this.f1495p = dashPathEffect;
            this.f1486g.setPathEffect(dashPathEffect);
            if (this.f1498s) {
                this.f1484e.setStrokeWidth(8.0f);
                this.f1488i.setStrokeWidth(8.0f);
                this.f1485f.setStrokeWidth(8.0f);
                this.f1499t = 4;
            }
        }

        /* renamed from: c */
        private void m26354c(Canvas canvas) {
            canvas.drawLines(this.f1480a, this.f1484e);
        }

        /* renamed from: d */
        private void m26353d(Canvas canvas) {
            boolean z = false;
            boolean z2 = false;
            for (int i = 0; i < this.f1496q; i++) {
                int[] iArr = this.f1481b;
                if (iArr[i] == 1) {
                    z = true;
                }
                if (iArr[i] == 2) {
                    z2 = true;
                }
            }
            if (z) {
                m26350g(canvas);
            }
            if (z2) {
                m26352e(canvas);
            }
        }

        /* renamed from: e */
        private void m26352e(Canvas canvas) {
            float[] fArr = this.f1480a;
            float f = fArr[0];
            float f2 = fArr[1];
            float f3 = fArr[fArr.length - 2];
            float f4 = fArr[fArr.length - 1];
            canvas.drawLine(Math.min(f, f3), Math.max(f2, f4), Math.max(f, f3), Math.max(f2, f4), this.f1486g);
            canvas.drawLine(Math.min(f, f3), Math.min(f2, f4), Math.min(f, f3), Math.max(f2, f4), this.f1486g);
        }

        /* renamed from: f */
        private void m26351f(Canvas canvas, float f, float f2) {
            float[] fArr = this.f1480a;
            float f3 = fArr[0];
            float f4 = fArr[1];
            float f5 = fArr[fArr.length - 2];
            float f6 = fArr[fArr.length - 1];
            float min = Math.min(f3, f5);
            float max = Math.max(f4, f6);
            float min2 = f - Math.min(f3, f5);
            float max2 = Math.max(f4, f6) - f2;
            String str = "" + (((int) (((min2 * 100.0f) / Math.abs(f5 - f3)) + 0.5d)) / 100.0f);
            m26345l(str, this.f1487h);
            canvas.drawText(str, ((min2 / 2.0f) - (this.f1497r.width() / 2)) + min, f2 - 20.0f, this.f1487h);
            canvas.drawLine(f, f2, Math.min(f3, f5), f2, this.f1486g);
            String str2 = "" + (((int) (((max2 * 100.0f) / Math.abs(f6 - f4)) + 0.5d)) / 100.0f);
            m26345l(str2, this.f1487h);
            canvas.drawText(str2, f + 5.0f, max - ((max2 / 2.0f) - (this.f1497r.height() / 2)), this.f1487h);
            canvas.drawLine(f, f2, f, Math.max(f4, f6), this.f1486g);
        }

        /* renamed from: g */
        private void m26350g(Canvas canvas) {
            float[] fArr = this.f1480a;
            canvas.drawLine(fArr[0], fArr[1], fArr[fArr.length - 2], fArr[fArr.length - 1], this.f1486g);
        }

        /* renamed from: h */
        private void m26349h(Canvas canvas, float f, float f2) {
            float[] fArr = this.f1480a;
            float f3 = fArr[0];
            float f4 = fArr[1];
            float f5 = fArr[fArr.length - 2];
            float f6 = fArr[fArr.length - 1];
            float hypot = (float) Math.hypot(f3 - f5, f4 - f6);
            float f7 = f5 - f3;
            float f8 = f6 - f4;
            float f9 = (((f - f3) * f7) + ((f2 - f4) * f8)) / (hypot * hypot);
            float f10 = f3 + (f7 * f9);
            float f11 = f4 + (f9 * f8);
            Path path = new Path();
            path.moveTo(f, f2);
            path.lineTo(f10, f11);
            float hypot2 = (float) Math.hypot(f10 - f, f11 - f2);
            String str = "" + (((int) ((hypot2 * 100.0f) / hypot)) / 100.0f);
            m26345l(str, this.f1487h);
            canvas.drawTextOnPath(str, path, (hypot2 / 2.0f) - (this.f1497r.width() / 2), -20.0f, this.f1487h);
            canvas.drawLine(f, f2, f10, f11, this.f1486g);
        }

        /* renamed from: i */
        private void m26348i(Canvas canvas, float f, float f2, int i, int i2) {
            String str = "" + (((int) ((((f - (i / 2)) * 100.0f) / (MotionLayout.this.getWidth() - i)) + 0.5d)) / 100.0f);
            m26345l(str, this.f1487h);
            canvas.drawText(str, ((f / 2.0f) - (this.f1497r.width() / 2)) + 0.0f, f2 - 20.0f, this.f1487h);
            canvas.drawLine(f, f2, Math.min(0.0f, 1.0f), f2, this.f1486g);
            String str2 = "" + (((int) ((((f2 - (i2 / 2)) * 100.0f) / (MotionLayout.this.getHeight() - i2)) + 0.5d)) / 100.0f);
            m26345l(str2, this.f1487h);
            canvas.drawText(str2, f + 5.0f, 0.0f - ((f2 / 2.0f) - (this.f1497r.height() / 2)), this.f1487h);
            canvas.drawLine(f, f2, f, Math.max(0.0f, 1.0f), this.f1486g);
        }

        /* renamed from: j */
        private void m26347j(Canvas canvas, C0350n c0350n) {
            this.f1483d.reset();
            for (int i = 0; i <= 50; i++) {
                c0350n.m26153e(i / 50, this.f1489j, 0);
                Path path = this.f1483d;
                float[] fArr = this.f1489j;
                path.moveTo(fArr[0], fArr[1]);
                Path path2 = this.f1483d;
                float[] fArr2 = this.f1489j;
                path2.lineTo(fArr2[2], fArr2[3]);
                Path path3 = this.f1483d;
                float[] fArr3 = this.f1489j;
                path3.lineTo(fArr3[4], fArr3[5]);
                Path path4 = this.f1483d;
                float[] fArr4 = this.f1489j;
                path4.lineTo(fArr4[6], fArr4[7]);
                this.f1483d.close();
            }
            this.f1484e.setColor(1140850688);
            canvas.translate(2.0f, 2.0f);
            canvas.drawPath(this.f1483d, this.f1484e);
            canvas.translate(-2.0f, -2.0f);
            this.f1484e.setColor(-65536);
            canvas.drawPath(this.f1483d, this.f1484e);
        }

        /* renamed from: k */
        private void m26346k(Canvas canvas, int i, int i2, C0350n c0350n) {
            int i3;
            int i4;
            float f;
            float f2;
            int i5;
            View view = c0350n.f1683a;
            if (view != null) {
                i3 = view.getWidth();
                i4 = c0350n.f1683a.getHeight();
            } else {
                i3 = 0;
                i4 = 0;
            }
            for (int i6 = 1; i6 < i2 - 1; i6++) {
                if (i != 4 || this.f1481b[i6 - 1] != 0) {
                    float[] fArr = this.f1482c;
                    int i7 = i6 * 2;
                    float f3 = fArr[i7];
                    float f4 = fArr[i7 + 1];
                    this.f1483d.reset();
                    this.f1483d.moveTo(f3, f4 + 10.0f);
                    this.f1483d.lineTo(f3 + 10.0f, f4);
                    this.f1483d.lineTo(f3, f4 - 10.0f);
                    this.f1483d.lineTo(f3 - 10.0f, f4);
                    this.f1483d.close();
                    int i8 = i6 - 1;
                    c0350n.m26147k(i8);
                    if (i == 4) {
                        int[] iArr = this.f1481b;
                        if (iArr[i8] == 1) {
                            m26349h(canvas, f3 - 0.0f, f4 - 0.0f);
                        } else if (iArr[i8] == 2) {
                            m26351f(canvas, f3 - 0.0f, f4 - 0.0f);
                        } else if (iArr[i8] == 3) {
                            i5 = 3;
                            f = f4;
                            f2 = f3;
                            m26348i(canvas, f3 - 0.0f, f4 - 0.0f, i3, i4);
                            canvas.drawPath(this.f1483d, this.f1488i);
                        }
                        f = f4;
                        f2 = f3;
                        i5 = 3;
                        canvas.drawPath(this.f1483d, this.f1488i);
                    } else {
                        f = f4;
                        f2 = f3;
                        i5 = 3;
                    }
                    if (i == 2) {
                        m26349h(canvas, f2 - 0.0f, f - 0.0f);
                    }
                    if (i == i5) {
                        m26351f(canvas, f2 - 0.0f, f - 0.0f);
                    }
                    if (i == 6) {
                        m26348i(canvas, f2 - 0.0f, f - 0.0f, i3, i4);
                    }
                    canvas.drawPath(this.f1483d, this.f1488i);
                }
            }
            float[] fArr2 = this.f1480a;
            if (fArr2.length > 1) {
                canvas.drawCircle(fArr2[0], fArr2[1], 8.0f, this.f1485f);
                float[] fArr3 = this.f1480a;
                canvas.drawCircle(fArr3[fArr3.length - 2], fArr3[fArr3.length - 1], 8.0f, this.f1485f);
            }
        }

        /* renamed from: a */
        public void m26356a(Canvas canvas, HashMap<View, C0350n> hashMap, int i, int i2) {
            if (hashMap == null || hashMap.size() == 0) {
                return;
            }
            canvas.save();
            if (!MotionLayout.this.isInEditMode() && (i2 & 1) == 2) {
                String str = MotionLayout.this.getContext().getResources().getResourceName(MotionLayout.this.f1414D) + ":" + MotionLayout.this.getProgress();
                canvas.drawText(str, 10.0f, MotionLayout.this.getHeight() - 30, this.f1487h);
                canvas.drawText(str, 11.0f, MotionLayout.this.getHeight() - 29, this.f1484e);
            }
            for (C0350n c0350n : hashMap.values()) {
                int m26150h = c0350n.m26150h();
                if (i2 > 0 && m26150h == 0) {
                    m26150h = 1;
                }
                if (m26150h != 0) {
                    this.f1496q = c0350n.m26155c(this.f1482c, this.f1481b);
                    if (m26150h >= 1) {
                        int i3 = i / 16;
                        float[] fArr = this.f1480a;
                        if (fArr == null || fArr.length != i3 * 2) {
                            this.f1480a = new float[i3 * 2];
                            this.f1483d = new Path();
                        }
                        int i4 = this.f1499t;
                        canvas.translate(i4, i4);
                        this.f1484e.setColor(1996488704);
                        this.f1488i.setColor(1996488704);
                        this.f1485f.setColor(1996488704);
                        this.f1486g.setColor(1996488704);
                        c0350n.m26154d(this.f1480a, i3);
                        m26355b(canvas, m26150h, this.f1496q, c0350n);
                        this.f1484e.setColor(-21965);
                        this.f1485f.setColor(-2067046);
                        this.f1488i.setColor(-2067046);
                        this.f1486g.setColor(-13391360);
                        int i5 = this.f1499t;
                        canvas.translate(-i5, -i5);
                        m26355b(canvas, m26150h, this.f1496q, c0350n);
                        if (m26150h == 5) {
                            m26347j(canvas, c0350n);
                        }
                    }
                }
            }
            canvas.restore();
        }

        /* renamed from: b */
        public void m26355b(Canvas canvas, int i, int i2, C0350n c0350n) {
            if (i == 4) {
                m26353d(canvas);
            }
            if (i == 2) {
                m26350g(canvas);
            }
            if (i == 3) {
                m26352e(canvas);
            }
            m26354c(canvas);
            m26346k(canvas, i, i2, c0350n);
        }

        /* renamed from: l */
        void m26345l(String str, Paint paint) {
            paint.getTextBounds(str, 0, str.length(), this.f1497r);
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.MotionLayout$e */
    /* loaded from: classes.dex */
    public class C0310e {

        /* renamed from: a */
        C0985f f1501a = new C0985f();

        /* renamed from: b */
        C0985f f1502b = new C0985f();

        /* renamed from: c */
        C0408c f1503c = null;

        /* renamed from: d */
        C0408c f1504d = null;

        /* renamed from: e */
        int f1505e;

        /* renamed from: f */
        int f1506f;

        C0310e() {
            MotionLayout.this = r1;
        }

        /* renamed from: i */
        private void m26336i(C0985f c0985f, C0408c c0408c) {
            SparseArray<C0982e> sparseArray = new SparseArray<>();
            Constraints.C0401a c0401a = new Constraints.C0401a(-2, -2);
            sparseArray.clear();
            sparseArray.put(0, c0985f);
            sparseArray.put(MotionLayout.this.getId(), c0985f);
            Iterator<C0982e> it = c0985f.m23152e1().iterator();
            while (it.hasNext()) {
                C0982e next = it.next();
                sparseArray.put(((View) next.m23299t()).getId(), next);
            }
            Iterator<C0982e> it2 = c0985f.m23152e1().iterator();
            while (it2.hasNext()) {
                C0982e next2 = it2.next();
                View view = (View) next2.m23299t();
                c0408c.m25906g(view.getId(), c0401a);
                next2.m23331Y0(c0408c.m25891v(view.getId()));
                next2.m23286z0(c0408c.m25896q(view.getId()));
                if (view instanceof ConstraintHelper) {
                    c0408c.m25908e((ConstraintHelper) view, next2, c0401a, sparseArray);
                    if (view instanceof Barrier) {
                        ((Barrier) view).m25967v();
                    }
                }
                if (Build.VERSION.SDK_INT >= 17) {
                    c0401a.resolveLayoutDirection(MotionLayout.this.getLayoutDirection());
                } else {
                    c0401a.resolveLayoutDirection(0);
                }
                MotionLayout.this.m25964d(false, view, next2, c0401a, sparseArray);
                next2.m23333X0(c0408c.m25892u(view.getId()) == 1 ? view.getVisibility() : c0408c.m25893t(view.getId()));
            }
            Iterator<C0982e> it3 = c0985f.m23152e1().iterator();
            while (it3.hasNext()) {
                C0982e next3 = it3.next();
                if (next3 instanceof C0993l) {
                    AbstractC0990i abstractC0990i = (AbstractC0990i) next3;
                    ((ConstraintHelper) next3.m23299t()).m25969t(c0985f, abstractC0990i, sparseArray);
                    ((C0993l) abstractC0990i).m23172h1();
                }
            }
        }

        /* renamed from: a */
        public void m26344a() {
            int childCount = MotionLayout.this.getChildCount();
            MotionLayout.this.f1424J.clear();
            for (int i = 0; i < childCount; i++) {
                View childAt = MotionLayout.this.getChildAt(i);
                MotionLayout.this.f1424J.put(childAt, new C0350n(childAt));
            }
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt2 = MotionLayout.this.getChildAt(i2);
                C0350n c0350n = MotionLayout.this.f1424J.get(childAt2);
                if (c0350n != null) {
                    if (this.f1503c != null) {
                        C0982e m26342c = m26342c(this.f1501a, childAt2);
                        if (m26342c != null) {
                            c0350n.m26138t(m26342c, this.f1503c);
                        } else if (MotionLayout.this.f1444W != 0) {
                            Log.e("MotionLayout", C0316a.m26318a() + "no widget for  " + C0316a.m26316c(childAt2) + " (" + childAt2.getClass().getName() + ")");
                        }
                    }
                    if (this.f1504d != null) {
                        C0982e m26342c2 = m26342c(this.f1502b, childAt2);
                        if (m26342c2 != null) {
                            c0350n.m26141q(m26342c2, this.f1504d);
                        } else if (MotionLayout.this.f1444W != 0) {
                            Log.e("MotionLayout", C0316a.m26318a() + "no widget for  " + C0316a.m26316c(childAt2) + " (" + childAt2.getClass().getName() + ")");
                        }
                    }
                }
            }
        }

        /* renamed from: b */
        void m26343b(C0985f c0985f, C0985f c0985f2) {
            ArrayList<C0982e> m23152e1 = c0985f.m23152e1();
            HashMap<C0982e, C0982e> hashMap = new HashMap<>();
            hashMap.put(c0985f, c0985f2);
            c0985f2.m23152e1().clear();
            c0985f2.mo23178m(c0985f, hashMap);
            Iterator<C0982e> it = m23152e1.iterator();
            while (it.hasNext()) {
                C0982e next = it.next();
                C0982e c0976a = next instanceof C0976a ? new C0976a() : next instanceof C0988h ? new C0988h() : next instanceof C0986g ? new C0986g() : next instanceof AbstractC0990i ? new C0991j() : new C0982e();
                c0985f2.m23153a(c0976a);
                hashMap.put(next, c0976a);
            }
            Iterator<C0982e> it2 = m23152e1.iterator();
            while (it2.hasNext()) {
                C0982e next2 = it2.next();
                hashMap.get(next2).mo23178m(next2, hashMap);
            }
        }

        /* renamed from: c */
        C0982e m26342c(C0985f c0985f, View view) {
            if (c0985f.m23299t() == view) {
                return c0985f;
            }
            ArrayList<C0982e> m23152e1 = c0985f.m23152e1();
            int size = m23152e1.size();
            for (int i = 0; i < size; i++) {
                C0982e c0982e = m23152e1.get(i);
                if (c0982e.m23299t() == view) {
                    return c0982e;
                }
            }
            return null;
        }

        /* renamed from: d */
        void m26341d(C0985f c0985f, C0408c c0408c, C0408c c0408c2) {
            this.f1503c = c0408c;
            this.f1504d = c0408c2;
            this.f1501a = new C0985f();
            this.f1502b = new C0985f();
            this.f1501a.m23277I1(((ConstraintLayout) MotionLayout.this).f1882c.m23258v1());
            this.f1502b.m23277I1(((ConstraintLayout) MotionLayout.this).f1882c.m23258v1());
            this.f1501a.m23149h1();
            this.f1502b.m23149h1();
            m26343b(((ConstraintLayout) MotionLayout.this).f1882c, this.f1501a);
            m26343b(((ConstraintLayout) MotionLayout.this).f1882c, this.f1502b);
            if (MotionLayout.this.f1432N > 0.5d) {
                if (c0408c != null) {
                    m26336i(this.f1501a, c0408c);
                }
                m26336i(this.f1502b, c0408c2);
            } else {
                m26336i(this.f1502b, c0408c2);
                if (c0408c != null) {
                    m26336i(this.f1501a, c0408c);
                }
            }
            this.f1501a.m23275K1(MotionLayout.this.m25956r());
            this.f1501a.m23273M1();
            this.f1502b.m23275K1(MotionLayout.this.m25956r());
            this.f1502b.m23273M1();
            ViewGroup.LayoutParams layoutParams = MotionLayout.this.getLayoutParams();
            if (layoutParams != null) {
                if (layoutParams.width == -2) {
                    C0985f c0985f2 = this.f1501a;
                    C0982e.EnumC0984b enumC0984b = C0982e.EnumC0984b.WRAP_CONTENT;
                    c0985f2.m23373D0(enumC0984b);
                    this.f1502b.m23373D0(enumC0984b);
                }
                if (layoutParams.height != -2) {
                    return;
                }
                C0985f c0985f3 = this.f1501a;
                C0982e.EnumC0984b enumC0984b2 = C0982e.EnumC0984b.WRAP_CONTENT;
                c0985f3.m23339U0(enumC0984b2);
                this.f1502b.m23339U0(enumC0984b2);
            }
        }

        /* renamed from: e */
        public boolean m26340e(int i, int i2) {
            return (i == this.f1505e && i2 == this.f1506f) ? false : true;
        }

        /* renamed from: f */
        public void m26339f(int i, int i2) {
            int mode = View.MeasureSpec.getMode(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            MotionLayout motionLayout = MotionLayout.this;
            motionLayout.f1416E0 = mode;
            motionLayout.f1417F0 = mode2;
            int optimizationLevel = motionLayout.getOptimizationLevel();
            MotionLayout motionLayout2 = MotionLayout.this;
            if (motionLayout2.f1412C == motionLayout2.getStartState()) {
                MotionLayout.this.m25952v(this.f1502b, optimizationLevel, i, i2);
                if (this.f1503c != null) {
                    MotionLayout.this.m25952v(this.f1501a, optimizationLevel, i, i2);
                }
            } else {
                if (this.f1503c != null) {
                    MotionLayout.this.m25952v(this.f1501a, optimizationLevel, i, i2);
                }
                MotionLayout.this.m25952v(this.f1502b, optimizationLevel, i, i2);
            }
            boolean z = false;
            if (((MotionLayout.this.getParent() instanceof MotionLayout) && mode == 1073741824 && mode2 == 1073741824) ? false : true) {
                MotionLayout motionLayout3 = MotionLayout.this;
                motionLayout3.f1416E0 = mode;
                motionLayout3.f1417F0 = mode2;
                if (motionLayout3.f1412C == motionLayout3.getStartState()) {
                    MotionLayout.this.m25952v(this.f1502b, optimizationLevel, i, i2);
                    if (this.f1503c != null) {
                        MotionLayout.this.m25952v(this.f1501a, optimizationLevel, i, i2);
                    }
                } else {
                    if (this.f1503c != null) {
                        MotionLayout.this.m25952v(this.f1501a, optimizationLevel, i, i2);
                    }
                    MotionLayout.this.m25952v(this.f1502b, optimizationLevel, i, i2);
                }
                MotionLayout.this.f1409A0 = this.f1501a.m23340U();
                MotionLayout.this.f1411B0 = this.f1501a.m23289y();
                MotionLayout.this.f1413C0 = this.f1502b.m23340U();
                MotionLayout.this.f1415D0 = this.f1502b.m23289y();
                MotionLayout motionLayout4 = MotionLayout.this;
                motionLayout4.f1472z0 = (motionLayout4.f1409A0 == motionLayout4.f1413C0 && motionLayout4.f1411B0 == motionLayout4.f1415D0) ? false : true;
            }
            MotionLayout motionLayout5 = MotionLayout.this;
            int i3 = motionLayout5.f1409A0;
            int i4 = motionLayout5.f1411B0;
            int i5 = motionLayout5.f1416E0;
            if (i5 == Integer.MIN_VALUE || i5 == 0) {
                i3 = (int) (i3 + (motionLayout5.f1419G0 * (motionLayout5.f1413C0 - i3)));
            }
            int i6 = motionLayout5.f1417F0;
            if (i6 == Integer.MIN_VALUE || i6 == 0) {
                i4 = (int) (i4 + (motionLayout5.f1419G0 * (motionLayout5.f1415D0 - i4)));
            }
            boolean z2 = this.f1501a.m23282D1() || this.f1502b.m23282D1();
            if (this.f1501a.m23284B1() || this.f1502b.m23284B1()) {
                z = true;
            }
            MotionLayout.this.m25953u(i, i2, i3, i4, z2, z);
        }

        /* renamed from: g */
        public void m26338g() {
            m26339f(MotionLayout.this.f1418G, MotionLayout.this.f1420H);
            MotionLayout.this.m26364s0();
        }

        /* renamed from: h */
        public void m26337h(int i, int i2) {
            this.f1505e = i;
            this.f1506f = i2;
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.MotionLayout$f */
    /* loaded from: classes.dex */
    public interface AbstractC0311f {
        /* renamed from: a */
        void mo26335a(MotionEvent motionEvent);

        /* renamed from: b */
        float mo26334b();

        /* renamed from: c */
        float mo26333c();

        /* renamed from: d */
        void mo26332d(int i);

        void recycle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.constraintlayout.motion.widget.MotionLayout$g */
    /* loaded from: classes.dex */
    public static class C0312g implements AbstractC0311f {

        /* renamed from: a */
        private static C0312g f1508a = new C0312g();

        /* renamed from: b */
        VelocityTracker f1509b;

        private C0312g() {
        }

        /* renamed from: e */
        public static C0312g m26331e() {
            f1508a.f1509b = VelocityTracker.obtain();
            return f1508a;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.AbstractC0311f
        /* renamed from: a */
        public void mo26335a(MotionEvent motionEvent) {
            VelocityTracker velocityTracker = this.f1509b;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.AbstractC0311f
        /* renamed from: b */
        public float mo26334b() {
            VelocityTracker velocityTracker = this.f1509b;
            if (velocityTracker != null) {
                return velocityTracker.getYVelocity();
            }
            return 0.0f;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.AbstractC0311f
        /* renamed from: c */
        public float mo26333c() {
            VelocityTracker velocityTracker = this.f1509b;
            if (velocityTracker != null) {
                return velocityTracker.getXVelocity();
            }
            return 0.0f;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.AbstractC0311f
        /* renamed from: d */
        public void mo26332d(int i) {
            VelocityTracker velocityTracker = this.f1509b;
            if (velocityTracker != null) {
                velocityTracker.computeCurrentVelocity(i);
            }
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.AbstractC0311f
        public void recycle() {
            VelocityTracker velocityTracker = this.f1509b;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f1509b = null;
            }
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.MotionLayout$h */
    /* loaded from: classes.dex */
    public class C0313h {

        /* renamed from: a */
        float f1510a = Float.NaN;

        /* renamed from: b */
        float f1511b = Float.NaN;

        /* renamed from: c */
        int f1512c = -1;

        /* renamed from: d */
        int f1513d = -1;

        /* renamed from: e */
        final String f1514e = "motion.progress";

        /* renamed from: f */
        final String f1515f = "motion.velocity";

        /* renamed from: g */
        final String f1516g = "motion.StartState";

        /* renamed from: h */
        final String f1517h = "motion.EndState";

        C0313h() {
            MotionLayout.this = r1;
        }

        /* renamed from: a */
        void m26330a() {
            int i = this.f1512c;
            if (i != -1 || this.f1513d != -1) {
                if (i == -1) {
                    MotionLayout.this.m26360w0(this.f1513d);
                } else {
                    int i2 = this.f1513d;
                    if (i2 == -1) {
                        MotionLayout.this.m26366q0(i, -1, -1);
                    } else {
                        MotionLayout.this.m26365r0(i, i2);
                    }
                }
                MotionLayout.this.setState(EnumC0315j.SETUP);
            }
            if (Float.isNaN(this.f1511b)) {
                if (Float.isNaN(this.f1510a)) {
                    return;
                }
                MotionLayout.this.setProgress(this.f1510a);
                return;
            }
            MotionLayout.this.m26367p0(this.f1510a, this.f1511b);
            this.f1510a = Float.NaN;
            this.f1511b = Float.NaN;
            this.f1512c = -1;
            this.f1513d = -1;
        }

        /* renamed from: b */
        public Bundle m26329b() {
            Bundle bundle = new Bundle();
            bundle.putFloat("motion.progress", this.f1510a);
            bundle.putFloat("motion.velocity", this.f1511b);
            bundle.putInt("motion.StartState", this.f1512c);
            bundle.putInt("motion.EndState", this.f1513d);
            return bundle;
        }

        /* renamed from: c */
        public void m26328c() {
            this.f1513d = MotionLayout.this.f1414D;
            this.f1512c = MotionLayout.this.f1410B;
            this.f1511b = MotionLayout.this.getVelocity();
            this.f1510a = MotionLayout.this.getProgress();
        }

        /* renamed from: d */
        public void m26327d(int i) {
            this.f1513d = i;
        }

        /* renamed from: e */
        public void m26326e(float f) {
            this.f1510a = f;
        }

        /* renamed from: f */
        public void m26325f(int i) {
            this.f1512c = i;
        }

        /* renamed from: g */
        public void m26324g(Bundle bundle) {
            this.f1510a = bundle.getFloat("motion.progress");
            this.f1511b = bundle.getFloat("motion.velocity");
            this.f1512c = bundle.getInt("motion.StartState");
            this.f1513d = bundle.getInt("motion.EndState");
        }

        /* renamed from: h */
        public void m26323h(float f) {
            this.f1511b = f;
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.MotionLayout$i */
    /* loaded from: classes.dex */
    public interface AbstractC0314i {
        /* renamed from: a */
        void mo26322a(MotionLayout motionLayout, int i, int i2, float f);

        /* renamed from: b */
        void mo26321b(MotionLayout motionLayout, int i, int i2);

        /* renamed from: c */
        void mo26320c(MotionLayout motionLayout, int i, boolean z, float f);

        /* renamed from: d */
        void mo26319d(MotionLayout motionLayout, int i);
    }

    /* renamed from: androidx.constraintlayout.motion.widget.MotionLayout$j */
    /* loaded from: classes.dex */
    public enum EnumC0315j {
        UNDEFINED,
        SETUP,
        MOVING,
        FINISHED
    }

    public MotionLayout(Context context) {
        super(context);
        m26373j0(null);
    }

    public MotionLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m26373j0(attributeSet);
    }

    public MotionLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m26373j0(attributeSet);
    }

    /* renamed from: W */
    private void m26386W() {
        C0353q c0353q = this.f1469y;
        if (c0353q == null) {
            Log.e("MotionLayout", "CHECK: motion scene not set! set \"app:layoutDescription=\"@xml/file\"");
            return;
        }
        int m26079x = c0353q.m26079x();
        C0353q c0353q2 = this.f1469y;
        m26385X(m26079x, c0353q2.m26094i(c0353q2.m26079x()));
        SparseIntArray sparseIntArray = new SparseIntArray();
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        Iterator<C0353q.C0355b> it = this.f1469y.m26091l().iterator();
        while (it.hasNext()) {
            C0353q.C0355b next = it.next();
            if (next == this.f1469y.f1727c) {
                Log.v("MotionLayout", "CHECK: CURRENT");
            }
            m26384Y(next);
            int m26075B = next.m26075B();
            int m26045z = next.m26045z();
            String m26317b = C0316a.m26317b(getContext(), m26075B);
            String m26317b2 = C0316a.m26317b(getContext(), m26045z);
            if (sparseIntArray.get(m26075B) == m26045z) {
                Log.e("MotionLayout", "CHECK: two transitions with the same start and end " + m26317b + "->" + m26317b2);
            }
            if (sparseIntArray2.get(m26045z) == m26075B) {
                Log.e("MotionLayout", "CHECK: you can't have reverse transitions" + m26317b + "->" + m26317b2);
            }
            sparseIntArray.put(m26075B, m26045z);
            sparseIntArray2.put(m26045z, m26075B);
            if (this.f1469y.m26094i(m26075B) == null) {
                Log.e("MotionLayout", " no such constraintSetStart " + m26317b);
            }
            if (this.f1469y.m26094i(m26045z) == null) {
                Log.e("MotionLayout", " no such constraintSetEnd " + m26317b);
            }
        }
    }

    /* renamed from: X */
    private void m26385X(int i, C0408c c0408c) {
        String m26317b = C0316a.m26317b(getContext(), i);
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            int id = childAt.getId();
            if (id == -1) {
                Log.w("MotionLayout", "CHECK: " + m26317b + " ALL VIEWS SHOULD HAVE ID's " + childAt.getClass().getName() + " does not!");
            }
            if (c0408c.m25897p(id) == null) {
                Log.w("MotionLayout", "CHECK: " + m26317b + " NO CONSTRAINTS for " + C0316a.m26316c(childAt));
            }
        }
        int[] m25895r = c0408c.m25895r();
        for (int i3 = 0; i3 < m25895r.length; i3++) {
            int i4 = m25895r[i3];
            String m26317b2 = C0316a.m26317b(getContext(), i4);
            if (findViewById(m25895r[i3]) == null) {
                Log.w("MotionLayout", "CHECK: " + m26317b + " NO View matches id " + m26317b2);
            }
            if (c0408c.m25896q(i4) == -1) {
                Log.w("MotionLayout", "CHECK: " + m26317b + "(" + m26317b2 + ") no LAYOUT_HEIGHT");
            }
            if (c0408c.m25891v(i4) == -1) {
                Log.w("MotionLayout", "CHECK: " + m26317b + "(" + m26317b2 + ") no LAYOUT_HEIGHT");
            }
        }
    }

    /* renamed from: Y */
    private void m26384Y(C0353q.C0355b c0355b) {
        Log.v("MotionLayout", "CHECK: transition = " + c0355b.m26050u(getContext()));
        Log.v("MotionLayout", "CHECK: transition.setDuration = " + c0355b.m26046y());
        if (c0355b.m26075B() == c0355b.m26045z()) {
            Log.e("MotionLayout", "CHECK: start and end constraint set should not be the same!");
        }
    }

    /* renamed from: Z */
    private void m26383Z() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            C0350n c0350n = this.f1424J.get(childAt);
            if (c0350n != null) {
                c0350n.m26139s(childAt);
            }
        }
    }

    /* renamed from: b0 */
    private void m26381b0() {
        boolean z;
        float signum = Math.signum(this.f1436P - this.f1432N);
        long nanoTime = getNanoTime();
        Interpolator interpolator = this.f1471z;
        float f = this.f1432N + (!(interpolator instanceof C0958g) ? ((((float) (nanoTime - this.f1434O)) * signum) * 1.0E-9f) / this.f1428L : 0.0f);
        if (this.f1438Q) {
            f = this.f1436P;
        }
        int i = (signum > 0.0f ? 1 : (signum == 0.0f ? 0 : -1));
        if ((i <= 0 || f < this.f1436P) && (signum > 0.0f || f > this.f1436P)) {
            z = false;
        } else {
            f = this.f1436P;
            z = true;
        }
        if (interpolator != null && !z) {
            f = this.f1446b0 ? interpolator.getInterpolation(((float) (nanoTime - this.f1426K)) * 1.0E-9f) : interpolator.getInterpolation(f);
        }
        if ((i > 0 && f >= this.f1436P) || (signum <= 0.0f && f <= this.f1436P)) {
            f = this.f1436P;
        }
        this.f1419G0 = f;
        int childCount = getChildCount();
        long nanoTime2 = getNanoTime();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            C0350n c0350n = this.f1424J.get(childAt);
            if (c0350n != null) {
                c0350n.m26143o(childAt, f, nanoTime2, this.f1421H0);
            }
        }
        if (this.f1472z0) {
            requestLayout();
        }
    }

    /* renamed from: c0 */
    private void m26380c0() {
        ArrayList<AbstractC0314i> arrayList;
        if ((this.f1441T != null || ((arrayList = this.f1463s0) != null && !arrayList.isEmpty())) && this.f1468x0 != this.f1430M) {
            if (this.f1467w0 != -1) {
                AbstractC0314i abstractC0314i = this.f1441T;
                if (abstractC0314i != null) {
                    abstractC0314i.mo26321b(this, this.f1410B, this.f1414D);
                }
                ArrayList<AbstractC0314i> arrayList2 = this.f1463s0;
                if (arrayList2 != null) {
                    Iterator<AbstractC0314i> it = arrayList2.iterator();
                    while (it.hasNext()) {
                        it.next().mo26321b(this, this.f1410B, this.f1414D);
                    }
                }
                this.f1470y0 = true;
            }
            this.f1467w0 = -1;
            float f = this.f1430M;
            this.f1468x0 = f;
            AbstractC0314i abstractC0314i2 = this.f1441T;
            if (abstractC0314i2 != null) {
                abstractC0314i2.mo26322a(this, this.f1410B, this.f1414D, f);
            }
            ArrayList<AbstractC0314i> arrayList3 = this.f1463s0;
            if (arrayList3 != null) {
                Iterator<AbstractC0314i> it2 = arrayList3.iterator();
                while (it2.hasNext()) {
                    it2.next().mo26322a(this, this.f1410B, this.f1414D, this.f1430M);
                }
            }
            this.f1470y0 = true;
        }
    }

    /* renamed from: i0 */
    private boolean m26374i0(float f, float f2, View view, MotionEvent motionEvent) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                if (m26374i0(view.getLeft() + f, view.getTop() + f2, viewGroup.getChildAt(i), motionEvent)) {
                    return true;
                }
            }
        }
        this.f1433N0.set(view.getLeft() + f, view.getTop() + f2, f + view.getRight(), f2 + view.getBottom());
        if (motionEvent.getAction() == 0) {
            if (this.f1433N0.contains(motionEvent.getX(), motionEvent.getY()) && view.onTouchEvent(motionEvent)) {
                return true;
            }
        } else if (view.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    /* renamed from: j0 */
    private void m26373j0(AttributeSet attributeSet) {
        C0353q c0353q;
        int i;
        f1407x = isInEditMode();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0416f.f2206I6);
            int indexCount = obtainStyledAttributes.getIndexCount();
            boolean z = true;
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = obtainStyledAttributes.getIndex(i2);
                if (index == C0416f.f2233L6) {
                    this.f1469y = new C0353q(getContext(), this, obtainStyledAttributes.getResourceId(index, -1));
                } else if (index == C0416f.f2224K6) {
                    this.f1412C = obtainStyledAttributes.getResourceId(index, -1);
                } else if (index == C0416f.f2251N6) {
                    this.f1436P = obtainStyledAttributes.getFloat(index, 0.0f);
                    this.f1439R = true;
                } else if (index == C0416f.f2215J6) {
                    z = obtainStyledAttributes.getBoolean(index, z);
                } else if (index == C0416f.f2260O6) {
                    if (this.f1444W == 0) {
                        i = obtainStyledAttributes.getBoolean(index, false) ? 2 : 0;
                        this.f1444W = i;
                    }
                } else if (index == C0416f.f2242M6) {
                    i = obtainStyledAttributes.getInt(index, 0);
                    this.f1444W = i;
                }
            }
            obtainStyledAttributes.recycle();
            if (this.f1469y == null) {
                Log.e("MotionLayout", "WARNING NO app:layoutDescription tag");
            }
            if (!z) {
                this.f1469y = null;
            }
        }
        if (this.f1444W != 0) {
            m26386W();
        }
        if (this.f1412C != -1 || (c0353q = this.f1469y) == null) {
            return;
        }
        this.f1412C = c0353q.m26079x();
        this.f1410B = this.f1469y.m26079x();
        this.f1414D = this.f1469y.m26089n();
    }

    /* renamed from: n0 */
    private void m26369n0() {
        ArrayList<AbstractC0314i> arrayList;
        if (this.f1441T != null || ((arrayList = this.f1463s0) != null && !arrayList.isEmpty())) {
            this.f1470y0 = false;
            Iterator<Integer> it = this.f1437P0.iterator();
            while (it.hasNext()) {
                Integer next = it.next();
                AbstractC0314i abstractC0314i = this.f1441T;
                if (abstractC0314i != null) {
                    abstractC0314i.mo26319d(this, next.intValue());
                }
                ArrayList<AbstractC0314i> arrayList2 = this.f1463s0;
                if (arrayList2 != null) {
                    Iterator<AbstractC0314i> it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        it2.next().mo26319d(this, next.intValue());
                    }
                }
            }
            this.f1437P0.clear();
        }
    }

    /* renamed from: s0 */
    public void m26364s0() {
        int childCount = getChildCount();
        this.f1429L0.m26344a();
        boolean z = true;
        this.f1439R = true;
        int width = getWidth();
        int height = getHeight();
        int m26095h = this.f1469y.m26095h();
        int i = 0;
        if (m26095h != -1) {
            for (int i2 = 0; i2 < childCount; i2++) {
                C0350n c0350n = this.f1424J.get(getChildAt(i2));
                if (c0350n != null) {
                    c0350n.m26140r(m26095h);
                }
            }
        }
        for (int i3 = 0; i3 < childCount; i3++) {
            C0350n c0350n2 = this.f1424J.get(getChildAt(i3));
            if (c0350n2 != null) {
                this.f1469y.m26086q(c0350n2);
                c0350n2.m26136v(width, height, this.f1428L, getNanoTime());
            }
        }
        float m26080w = this.f1469y.m26080w();
        if (m26080w != 0.0f) {
            boolean z2 = ((double) m26080w) < 0.0d;
            float abs = Math.abs(m26080w);
            float f = -3.4028235E38f;
            float f2 = Float.MAX_VALUE;
            int i4 = 0;
            float f3 = Float.MAX_VALUE;
            float f4 = -3.4028235E38f;
            while (true) {
                if (i4 >= childCount) {
                    z = false;
                    break;
                }
                C0350n c0350n3 = this.f1424J.get(getChildAt(i4));
                if (!Float.isNaN(c0350n3.f1693k)) {
                    break;
                }
                float m26149i = c0350n3.m26149i();
                float m26148j = c0350n3.m26148j();
                float f5 = z2 ? m26148j - m26149i : m26148j + m26149i;
                f3 = Math.min(f3, f5);
                f4 = Math.max(f4, f5);
                i4++;
            }
            if (!z) {
                while (i < childCount) {
                    C0350n c0350n4 = this.f1424J.get(getChildAt(i));
                    float m26149i2 = c0350n4.m26149i();
                    float m26148j2 = c0350n4.m26148j();
                    float f6 = z2 ? m26148j2 - m26149i2 : m26148j2 + m26149i2;
                    c0350n4.f1695m = 1.0f / (1.0f - abs);
                    c0350n4.f1694l = abs - (((f6 - f3) * abs) / (f4 - f3));
                    i++;
                }
                return;
            }
            for (int i5 = 0; i5 < childCount; i5++) {
                C0350n c0350n5 = this.f1424J.get(getChildAt(i5));
                if (!Float.isNaN(c0350n5.f1693k)) {
                    f2 = Math.min(f2, c0350n5.f1693k);
                    f = Math.max(f, c0350n5.f1693k);
                }
            }
            while (i < childCount) {
                C0350n c0350n6 = this.f1424J.get(getChildAt(i));
                if (!Float.isNaN(c0350n6.f1693k)) {
                    c0350n6.f1695m = 1.0f / (1.0f - abs);
                    float f7 = c0350n6.f1693k;
                    c0350n6.f1694l = abs - (z2 ? ((f - f7) / (f - f2)) * abs : ((f7 - f2) * abs) / (f - f2));
                }
                i++;
            }
        }
    }

    /* renamed from: y0 */
    private static boolean m26358y0(float f, float f2, float f3) {
        if (f > 0.0f) {
            float f4 = f / f3;
            return f2 + ((f * f4) - (((f3 * f4) * f4) / 2.0f)) > 1.0f;
        }
        float f5 = (-f) / f3;
        return f2 + ((f * f5) + (((f3 * f5) * f5) / 2.0f)) < 0.0f;
    }

    /* renamed from: V */
    void m26387V(float f) {
        C0353q c0353q = this.f1469y;
        if (c0353q == null) {
            return;
        }
        float f2 = this.f1432N;
        float f3 = this.f1430M;
        if (f2 != f3 && this.f1438Q) {
            this.f1432N = f3;
        }
        float f4 = this.f1432N;
        if (f4 == f) {
            return;
        }
        this.f1446b0 = false;
        this.f1436P = f;
        this.f1428L = c0353q.m26090m() / 1000.0f;
        setProgress(this.f1436P);
        this.f1471z = this.f1469y.m26087p();
        this.f1438Q = false;
        this.f1426K = getNanoTime();
        this.f1439R = true;
        this.f1430M = f4;
        this.f1432N = f4;
        invalidate();
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x020a, code lost:
        if (r1 != r2) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x020d, code lost:
        r6 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x020e, code lost:
        r22.f1412C = r2;
        r7 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x021a, code lost:
        if (r1 != r2) goto L21;
     */
    /* renamed from: a0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m26382a0(boolean z) {
        float f;
        boolean z2;
        int i;
        float interpolation;
        int i2;
        if (this.f1434O == -1) {
            this.f1434O = getNanoTime();
        }
        float f2 = this.f1432N;
        if (f2 > 0.0f && f2 < 1.0f) {
            this.f1412C = -1;
        }
        boolean z3 = true;
        boolean z4 = false;
        if (this.f1460p0 || (this.f1439R && (z || this.f1436P != f2))) {
            float signum = Math.signum(this.f1436P - f2);
            long nanoTime = getNanoTime();
            Interpolator interpolator = this.f1471z;
            if (!(interpolator instanceof AbstractanimationInterpolatorC0351o)) {
                f = ((((float) (nanoTime - this.f1434O)) * signum) * 1.0E-9f) / this.f1428L;
                this.f1408A = f;
            } else {
                f = 0.0f;
            }
            float f3 = this.f1432N + f;
            if (this.f1438Q) {
                f3 = this.f1436P;
            }
            int i3 = (signum > 0.0f ? 1 : (signum == 0.0f ? 0 : -1));
            if ((i3 <= 0 || f3 < this.f1436P) && (signum > 0.0f || f3 > this.f1436P)) {
                z2 = false;
            } else {
                f3 = this.f1436P;
                this.f1439R = false;
                z2 = true;
            }
            this.f1432N = f3;
            this.f1430M = f3;
            this.f1434O = nanoTime;
            if (interpolator != null && !z2) {
                if (this.f1446b0) {
                    interpolation = interpolator.getInterpolation(((float) (nanoTime - this.f1426K)) * 1.0E-9f);
                    this.f1432N = interpolation;
                    this.f1434O = nanoTime;
                    Interpolator interpolator2 = this.f1471z;
                    if (interpolator2 instanceof AbstractanimationInterpolatorC0351o) {
                        float mo23525a = ((AbstractanimationInterpolatorC0351o) interpolator2).mo23525a();
                        this.f1408A = mo23525a;
                        if (Math.abs(mo23525a) * this.f1428L <= 1.0E-5f) {
                            this.f1439R = false;
                        }
                        if (mo23525a > 0.0f && interpolation >= 1.0f) {
                            this.f1432N = 1.0f;
                            this.f1439R = false;
                            interpolation = 1.0f;
                        }
                        if (mo23525a < 0.0f && interpolation <= 0.0f) {
                            this.f1432N = 0.0f;
                            this.f1439R = false;
                            f3 = 0.0f;
                        }
                    }
                } else {
                    interpolation = interpolator.getInterpolation(f3);
                    Interpolator interpolator3 = this.f1471z;
                    this.f1408A = interpolator3 instanceof AbstractanimationInterpolatorC0351o ? ((AbstractanimationInterpolatorC0351o) interpolator3).mo23525a() : ((interpolator3.getInterpolation(f3 + f) - interpolation) * signum) / f;
                }
                f3 = interpolation;
            }
            if (Math.abs(this.f1408A) > 1.0E-5f) {
                setState(EnumC0315j.MOVING);
            }
            if ((i3 > 0 && f3 >= this.f1436P) || (signum <= 0.0f && f3 <= this.f1436P)) {
                f3 = this.f1436P;
                this.f1439R = false;
            }
            int i4 = (f3 > 1.0f ? 1 : (f3 == 1.0f ? 0 : -1));
            if (i4 >= 0 || f3 <= 0.0f) {
                this.f1439R = false;
                setState(EnumC0315j.FINISHED);
            }
            int childCount = getChildCount();
            this.f1460p0 = false;
            long nanoTime2 = getNanoTime();
            this.f1419G0 = f3;
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                C0350n c0350n = this.f1424J.get(childAt);
                if (c0350n != null) {
                    this.f1460p0 = c0350n.m26143o(childAt, f3, nanoTime2, this.f1421H0) | this.f1460p0;
                }
            }
            boolean z5 = (i3 > 0 && f3 >= this.f1436P) || (signum <= 0.0f && f3 <= this.f1436P);
            if (!this.f1460p0 && !this.f1439R && z5) {
                setState(EnumC0315j.FINISHED);
            }
            if (this.f1472z0) {
                requestLayout();
            }
            this.f1460p0 = (!z5) | this.f1460p0;
            if (f3 <= 0.0f && (i = this.f1410B) != -1 && this.f1412C != i) {
                this.f1412C = i;
                this.f1469y.m26094i(i).m25910c(this);
                setState(EnumC0315j.FINISHED);
                z4 = true;
            }
            if (f3 >= 1.0d) {
                int i6 = this.f1412C;
                int i7 = this.f1414D;
                if (i6 != i7) {
                    this.f1412C = i7;
                    this.f1469y.m26094i(i7).m25910c(this);
                    setState(EnumC0315j.FINISHED);
                    z4 = true;
                }
            }
            if (this.f1460p0 || this.f1439R) {
                invalidate();
            } else if ((i3 > 0 && i4 == 0) || (signum < 0.0f && f3 == 0.0f)) {
                setState(EnumC0315j.FINISHED);
            }
            if ((!this.f1460p0 && this.f1439R && i3 > 0 && i4 == 0) || (signum < 0.0f && f3 == 0.0f)) {
                m26370m0();
            }
        }
        float f4 = this.f1432N;
        if (f4 >= 1.0f) {
            int i8 = this.f1412C;
            i2 = this.f1414D;
        } else if (f4 <= 0.0f) {
            int i9 = this.f1412C;
            i2 = this.f1410B;
        }
        this.f1431M0 |= z4;
        if (z4 && !this.f1423I0) {
            requestLayout();
        }
        this.f1430M = this.f1432N;
    }

    /* renamed from: d0 */
    protected void m26379d0() {
        int i;
        ArrayList<AbstractC0314i> arrayList;
        if ((this.f1441T != null || ((arrayList = this.f1463s0) != null && !arrayList.isEmpty())) && this.f1467w0 == -1) {
            this.f1467w0 = this.f1412C;
            if (!this.f1437P0.isEmpty()) {
                ArrayList<Integer> arrayList2 = this.f1437P0;
                i = arrayList2.get(arrayList2.size() - 1).intValue();
            } else {
                i = -1;
            }
            int i2 = this.f1412C;
            if (i != i2 && i2 != -1) {
                this.f1437P0.add(Integer.valueOf(i2));
            }
        }
        m26369n0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00a7  */
    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void dispatchDraw(Canvas canvas) {
        long j;
        m26382a0(false);
        super.dispatchDraw(canvas);
        if (this.f1469y == null) {
            return;
        }
        if ((this.f1444W & 1) == 1 && !isInEditMode()) {
            this.f1464t0++;
            long nanoTime = getNanoTime();
            long j2 = this.f1465u0;
            if (j2 != -1) {
                if (nanoTime - j2 > 200000000) {
                    this.f1466v0 = ((int) ((this.f1464t0 / (((float) j) * 1.0E-9f)) * 100.0f)) / 100.0f;
                    this.f1464t0 = 0;
                }
                Paint paint = new Paint();
                paint.setTextSize(42.0f);
                StringBuilder sb = new StringBuilder();
                sb.append(this.f1466v0 + " fps " + C0316a.m26315d(this, this.f1410B) + " -> ");
                sb.append(C0316a.m26315d(this, this.f1414D));
                sb.append(" (progress: ");
                sb.append(((int) (getProgress() * 1000.0f)) / 10.0f);
                sb.append(" ) state=");
                int i = this.f1412C;
                sb.append(i != -1 ? "undefined" : C0316a.m26315d(this, i));
                String sb2 = sb.toString();
                paint.setColor(-16777216);
                canvas.drawText(sb2, 11.0f, getHeight() - 29, paint);
                paint.setColor(-7864184);
                canvas.drawText(sb2, 10.0f, getHeight() - 30, paint);
            }
            this.f1465u0 = nanoTime;
            Paint paint2 = new Paint();
            paint2.setTextSize(42.0f);
            StringBuilder sb3 = new StringBuilder();
            sb3.append(this.f1466v0 + " fps " + C0316a.m26315d(this, this.f1410B) + " -> ");
            sb3.append(C0316a.m26315d(this, this.f1414D));
            sb3.append(" (progress: ");
            sb3.append(((int) (getProgress() * 1000.0f)) / 10.0f);
            sb3.append(" ) state=");
            int i2 = this.f1412C;
            sb3.append(i2 != -1 ? "undefined" : C0316a.m26315d(this, i2));
            String sb22 = sb3.toString();
            paint2.setColor(-16777216);
            canvas.drawText(sb22, 11.0f, getHeight() - 29, paint2);
            paint2.setColor(-7864184);
            canvas.drawText(sb22, 10.0f, getHeight() - 30, paint2);
        }
        if (this.f1444W <= 1) {
            return;
        }
        if (this.f1445a0 == null) {
            this.f1445a0 = new C0309d();
        }
        this.f1445a0.m26356a(canvas, this.f1424J, this.f1469y.m26090m(), this.f1444W);
    }

    @Override // p006b.p028g.p038l.AbstractC1149n
    /* renamed from: e */
    public void mo22657e(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        if (this.f1455k0 || i != 0 || i2 != 0) {
            iArr[0] = iArr[0] + i3;
            iArr[1] = iArr[1] + i4;
        }
        this.f1455k0 = false;
    }

    /* renamed from: e0 */
    public void m26378e0(int i, boolean z, float f) {
        AbstractC0314i abstractC0314i = this.f1441T;
        if (abstractC0314i != null) {
            abstractC0314i.mo26320c(this, i, z, f);
        }
        ArrayList<AbstractC0314i> arrayList = this.f1463s0;
        if (arrayList != null) {
            Iterator<AbstractC0314i> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().mo26320c(this, i, z, f);
            }
        }
    }

    /* renamed from: f0 */
    public void m26377f0(int i, float f, float f2, float f3, float[] fArr) {
        String resourceName;
        HashMap<View, C0350n> hashMap = this.f1424J;
        View m25959j = m25959j(i);
        C0350n c0350n = hashMap.get(m25959j);
        if (c0350n != null) {
            c0350n.m26151g(f, f2, f3, fArr);
            float y = m25959j.getY();
            int i2 = ((f - this.f1442U) > 0.0f ? 1 : ((f - this.f1442U) == 0.0f ? 0 : -1));
            this.f1442U = f;
            this.f1443V = y;
            return;
        }
        if (m25959j == null) {
            resourceName = "" + i;
        } else {
            resourceName = m25959j.getContext().getResources().getResourceName(i);
        }
        Log.w("MotionLayout", "WARNING could not find view id " + resourceName);
    }

    /* renamed from: g0 */
    public C0353q.C0355b m26376g0(int i) {
        return this.f1469y.m26078y(i);
    }

    public int[] getConstraintSetIds() {
        C0353q c0353q = this.f1469y;
        if (c0353q == null) {
            return null;
        }
        return c0353q.m26092k();
    }

    public int getCurrentState() {
        return this.f1412C;
    }

    public ArrayList<C0353q.C0355b> getDefinedTransitions() {
        C0353q c0353q = this.f1469y;
        if (c0353q == null) {
            return null;
        }
        return c0353q.m26091l();
    }

    public C0317b getDesignTool() {
        if (this.f1449e0 == null) {
            this.f1449e0 = new C0317b(this);
        }
        return this.f1449e0;
    }

    public int getEndState() {
        return this.f1414D;
    }

    protected long getNanoTime() {
        return System.nanoTime();
    }

    public float getProgress() {
        return this.f1432N;
    }

    public int getStartState() {
        return this.f1410B;
    }

    public float getTargetPosition() {
        return this.f1436P;
    }

    public Bundle getTransitionState() {
        if (this.f1425J0 == null) {
            this.f1425J0 = new C0313h();
        }
        this.f1425J0.m26328c();
        return this.f1425J0.m26329b();
    }

    public long getTransitionTimeMs() {
        C0353q c0353q = this.f1469y;
        if (c0353q != null) {
            this.f1428L = c0353q.m26090m() / 1000.0f;
        }
        return this.f1428L * 1000.0f;
    }

    public float getVelocity() {
        return this.f1408A;
    }

    /* renamed from: h0 */
    public void m26375h0(View view, float f, float f2, float[] fArr, int i) {
        float f3;
        float f4 = this.f1408A;
        float f5 = this.f1432N;
        if (this.f1471z != null) {
            float signum = Math.signum(this.f1436P - f5);
            float interpolation = this.f1471z.getInterpolation(this.f1432N + 1.0E-5f);
            float interpolation2 = this.f1471z.getInterpolation(this.f1432N);
            f4 = (signum * ((interpolation - interpolation2) / 1.0E-5f)) / this.f1428L;
            f3 = interpolation2;
        } else {
            f3 = f5;
        }
        Interpolator interpolator = this.f1471z;
        if (interpolator instanceof AbstractanimationInterpolatorC0351o) {
            f4 = ((AbstractanimationInterpolatorC0351o) interpolator).mo23525a();
        }
        C0350n c0350n = this.f1424J.get(view);
        if ((i & 1) == 0) {
            c0350n.m26146l(f3, view.getWidth(), view.getHeight(), f, f2, fArr);
        } else {
            c0350n.m26151g(f3, f, f2, fArr);
        }
        if (i < 2) {
            fArr[0] = fArr[0] * f4;
            fArr[1] = fArr[1] * f4;
        }
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return Build.VERSION.SDK_INT >= 19 ? super.isAttachedToWindow() : getWindowToken() != null;
    }

    @Override // p006b.p028g.p038l.AbstractC1148m
    /* renamed from: k */
    public void mo22662k(View view, int i, int i2, int i3, int i4, int i5) {
    }

    /* renamed from: k0 */
    public boolean m26372k0() {
        return this.f1422I;
    }

    @Override // p006b.p028g.p038l.AbstractC1148m
    /* renamed from: l */
    public boolean mo22661l(View view, View view2, int i, int i2) {
        C0353q.C0355b c0355b;
        C0353q c0353q = this.f1469y;
        return (c0353q == null || (c0355b = c0353q.f1727c) == null || c0355b.m26074C() == null || (this.f1469y.f1727c.m26074C().m26011d() & 2) != 0) ? false : true;
    }

    /* renamed from: l0 */
    public AbstractC0311f m26371l0() {
        return C0312g.m26331e();
    }

    @Override // p006b.p028g.p038l.AbstractC1148m
    /* renamed from: m */
    public void mo22660m(View view, View view2, int i, int i2) {
    }

    /* renamed from: m0 */
    public void m26370m0() {
        C0353q c0353q = this.f1469y;
        if (c0353q == null) {
            return;
        }
        if (c0353q.m26097f(this, this.f1412C)) {
            requestLayout();
            return;
        }
        int i = this.f1412C;
        if (i != -1) {
            this.f1469y.m26098e(this, i);
        }
        if (!this.f1469y.m26103Q()) {
            return;
        }
        this.f1469y.m26105O();
    }

    @Override // p006b.p028g.p038l.AbstractC1148m
    /* renamed from: n */
    public void mo22659n(View view, int i) {
        C0353q c0353q = this.f1469y;
        if (c0353q == null) {
            return;
        }
        float f = this.f1456l0;
        float f2 = this.f1459o0;
        c0353q.m26113G(f / f2, this.f1457m0 / f2);
    }

    @Override // p006b.p028g.p038l.AbstractC1148m
    /* renamed from: o */
    public void mo22658o(View view, int i, int i2, int[] iArr, int i3) {
        C0353q.C0355b c0355b;
        C0389t m26074C;
        int m26004k;
        C0353q c0353q = this.f1469y;
        if (c0353q == null || (c0355b = c0353q.f1727c) == null || !c0355b.m26073D()) {
            return;
        }
        C0353q.C0355b c0355b2 = this.f1469y.f1727c;
        if (c0355b2 != null && c0355b2.m26073D() && (m26074C = c0355b2.m26074C()) != null && (m26004k = m26074C.m26004k()) != -1 && view.getId() != m26004k) {
            return;
        }
        C0353q c0353q2 = this.f1469y;
        if (c0353q2 != null && c0353q2.m26083t()) {
            float f = this.f1430M;
            if ((f == 1.0f || f == 0.0f) && view.canScrollVertically(-1)) {
                return;
            }
        }
        if (c0355b2.m26074C() != null && (this.f1469y.f1727c.m26074C().m26011d() & 1) != 0) {
            float m26082u = this.f1469y.m26082u(i, i2);
            float f2 = this.f1432N;
            if ((f2 <= 0.0f && m26082u < 0.0f) || (f2 >= 1.0f && m26082u > 0.0f)) {
                if (Build.VERSION.SDK_INT < 21) {
                    return;
                }
                view.setNestedScrollingEnabled(false);
                view.post(new RunnableC0306a(view));
                return;
            }
        }
        float f3 = this.f1430M;
        long nanoTime = getNanoTime();
        float f4 = i;
        this.f1456l0 = f4;
        float f5 = i2;
        this.f1457m0 = f5;
        this.f1459o0 = (float) ((nanoTime - this.f1458n0) * 1.0E-9d);
        this.f1458n0 = nanoTime;
        this.f1469y.m26114F(f4, f5);
        if (f3 != this.f1430M) {
            iArr[0] = i;
            iArr[1] = i2;
        }
        m26382a0(false);
        if (iArr[0] == 0 && iArr[1] == 0) {
            return;
        }
        this.f1455k0 = true;
    }

    /* renamed from: o0 */
    public void m26368o0() {
        this.f1429L0.m26338g();
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        C0353q.C0355b c0355b;
        int i;
        super.onAttachedToWindow();
        C0353q c0353q = this.f1469y;
        if (c0353q != null && (i = this.f1412C) != -1) {
            C0408c m26094i = c0353q.m26094i(i);
            this.f1469y.m26110J(this);
            if (m26094i != null) {
                m26094i.m25909d(this);
            }
            this.f1410B = this.f1412C;
        }
        m26370m0();
        C0313h c0313h = this.f1425J0;
        if (c0313h != null) {
            c0313h.m26330a();
            return;
        }
        C0353q c0353q2 = this.f1469y;
        if (c0353q2 == null || (c0355b = c0353q2.f1727c) == null || c0355b.m26047x() != 4) {
            return;
        }
        m26362u0();
        setState(EnumC0315j.SETUP);
        setState(EnumC0315j.MOVING);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        C0353q.C0355b c0355b;
        C0389t m26074C;
        int m26004k;
        RectF m26005j;
        C0353q c0353q = this.f1469y;
        if (c0353q != null && this.f1422I && (c0355b = c0353q.f1727c) != null && c0355b.m26073D() && (m26074C = c0355b.m26074C()) != null && ((motionEvent.getAction() != 0 || (m26005j = m26074C.m26005j(this, new RectF())) == null || m26005j.contains(motionEvent.getX(), motionEvent.getY())) && (m26004k = m26074C.m26004k()) != -1)) {
            View view = this.f1435O0;
            if (view == null || view.getId() != m26004k) {
                this.f1435O0 = findViewById(m26004k);
            }
            View view2 = this.f1435O0;
            if (view2 != null) {
                this.f1433N0.set(view2.getLeft(), this.f1435O0.getTop(), this.f1435O0.getRight(), this.f1435O0.getBottom());
                if (this.f1433N0.contains(motionEvent.getX(), motionEvent.getY()) && !m26374i0(0.0f, 0.0f, this.f1435O0, motionEvent)) {
                    return onTouchEvent(motionEvent);
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.f1423I0 = true;
        try {
            if (this.f1469y == null) {
                super.onLayout(z, i, i2, i3, i4);
                return;
            }
            int i5 = i3 - i;
            int i6 = i4 - i2;
            if (this.f1453i0 != i5 || this.f1454j0 != i6) {
                m26368o0();
                m26382a0(true);
            }
            this.f1453i0 = i5;
            this.f1454j0 = i6;
            this.f1451g0 = i5;
            this.f1452h0 = i6;
        } finally {
            this.f1423I0 = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public void onMeasure(int i, int i2) {
        if (this.f1469y == null) {
            super.onMeasure(i, i2);
            return;
        }
        boolean z = false;
        boolean z2 = (this.f1418G == i && this.f1420H == i2) ? false : true;
        if (this.f1431M0) {
            this.f1431M0 = false;
            m26370m0();
            m26369n0();
            z2 = true;
        }
        if (this.f1887h) {
            z2 = true;
        }
        this.f1418G = i;
        this.f1420H = i2;
        int m26079x = this.f1469y.m26079x();
        int m26089n = this.f1469y.m26089n();
        if ((z2 || this.f1429L0.m26340e(m26079x, m26089n)) && this.f1410B != -1) {
            super.onMeasure(i, i2);
            this.f1429L0.m26341d(this.f1882c, this.f1469y.m26094i(m26079x), this.f1469y.m26094i(m26089n));
            this.f1429L0.m26338g();
            this.f1429L0.m26337h(m26079x, m26089n);
        } else {
            z = true;
        }
        if (this.f1472z0 || z) {
            int paddingTop = getPaddingTop() + getPaddingBottom();
            int m23340U = this.f1882c.m23340U() + getPaddingLeft() + getPaddingRight();
            int m23289y = this.f1882c.m23289y() + paddingTop;
            int i3 = this.f1416E0;
            if (i3 == Integer.MIN_VALUE || i3 == 0) {
                int i4 = this.f1409A0;
                m23340U = (int) (i4 + (this.f1419G0 * (this.f1413C0 - i4)));
                requestLayout();
            }
            int i5 = this.f1417F0;
            if (i5 == Integer.MIN_VALUE || i5 == 0) {
                int i6 = this.f1411B0;
                m23289y = (int) (i6 + (this.f1419G0 * (this.f1415D0 - i6)));
                requestLayout();
            }
            setMeasuredDimension(m23340U, m23289y);
        }
        m26381b0();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1150o
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, p006b.p028g.p038l.AbstractC1150o
    public boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i) {
        C0353q c0353q = this.f1469y;
        if (c0353q != null) {
            c0353q.m26108L(m25956r());
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        C0353q c0353q = this.f1469y;
        if (c0353q == null || !this.f1422I || !c0353q.m26103Q()) {
            return super.onTouchEvent(motionEvent);
        }
        C0353q.C0355b c0355b = this.f1469y.f1727c;
        if (c0355b != null && !c0355b.m26073D()) {
            return super.onTouchEvent(motionEvent);
        }
        this.f1469y.m26112H(motionEvent, getCurrentState(), this);
        return true;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        if (view instanceof MotionHelper) {
            MotionHelper motionHelper = (MotionHelper) view;
            if (this.f1463s0 == null) {
                this.f1463s0 = new ArrayList<>();
            }
            this.f1463s0.add(motionHelper);
            if (motionHelper.m26410x()) {
                if (this.f1461q0 == null) {
                    this.f1461q0 = new ArrayList<>();
                }
                this.f1461q0.add(motionHelper);
            }
            if (!motionHelper.m26411w()) {
                return;
            }
            if (this.f1462r0 == null) {
                this.f1462r0 = new ArrayList<>();
            }
            this.f1462r0.add(motionHelper);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        ArrayList<MotionHelper> arrayList = this.f1461q0;
        if (arrayList != null) {
            arrayList.remove(view);
        }
        ArrayList<MotionHelper> arrayList2 = this.f1462r0;
        if (arrayList2 != null) {
            arrayList2.remove(view);
        }
    }

    /* renamed from: p0 */
    public void m26367p0(float f, float f2) {
        if (!isAttachedToWindow()) {
            if (this.f1425J0 == null) {
                this.f1425J0 = new C0313h();
            }
            this.f1425J0.m26326e(f);
            this.f1425J0.m26323h(f2);
            return;
        }
        setProgress(f);
        setState(EnumC0315j.MOVING);
        this.f1408A = f2;
        m26387V(1.0f);
    }

    /* renamed from: q0 */
    public void m26366q0(int i, int i2, int i3) {
        setState(EnumC0315j.SETUP);
        this.f1412C = i;
        this.f1410B = -1;
        this.f1414D = -1;
        C0405b c0405b = this.f1890k;
        if (c0405b != null) {
            c0405b.m25920d(i, i2, i3);
            return;
        }
        C0353q c0353q = this.f1469y;
        if (c0353q == null) {
            return;
        }
        c0353q.m26094i(i).m25909d(this);
    }

    /* renamed from: r0 */
    public void m26365r0(int i, int i2) {
        if (!isAttachedToWindow()) {
            if (this.f1425J0 == null) {
                this.f1425J0 = new C0313h();
            }
            this.f1425J0.m26325f(i);
            this.f1425J0.m26327d(i2);
            return;
        }
        C0353q c0353q = this.f1469y;
        if (c0353q == null) {
            return;
        }
        this.f1410B = i;
        this.f1414D = i2;
        c0353q.m26107M(i, i2);
        this.f1429L0.m26341d(this.f1882c, this.f1469y.m26094i(i), this.f1469y.m26094i(i2));
        m26368o0();
        this.f1432N = 0.0f;
        m26361v0();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View, android.view.ViewParent
    public void requestLayout() {
        C0353q c0353q;
        C0353q.C0355b c0355b;
        if (this.f1472z0 || this.f1412C != -1 || (c0353q = this.f1469y) == null || (c0355b = c0353q.f1727c) == null || c0355b.m26076A() != 0) {
            super.requestLayout();
        }
    }

    public void setDebugMode(int i) {
        this.f1444W = i;
        invalidate();
    }

    public void setInteractionEnabled(boolean z) {
        this.f1422I = z;
    }

    public void setInterpolatedProgress(float f) {
        if (this.f1469y != null) {
            setState(EnumC0315j.MOVING);
            Interpolator m26087p = this.f1469y.m26087p();
            if (m26087p != null) {
                setProgress(m26087p.getInterpolation(f));
                return;
            }
        }
        setProgress(f);
    }

    public void setOnHide(float f) {
        ArrayList<MotionHelper> arrayList = this.f1462r0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.f1462r0.get(i).setProgress(f);
            }
        }
    }

    public void setOnShow(float f) {
        ArrayList<MotionHelper> arrayList = this.f1461q0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.f1461q0.get(i).setProgress(f);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0033, code lost:
        if (r5.f1432N == 0.0f) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0035, code lost:
        r0 = androidx.constraintlayout.motion.widget.MotionLayout.EnumC0315j.FINISHED;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0044, code lost:
        if (r5.f1432N == 1.0f) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setProgress(float f) {
        EnumC0315j enumC0315j;
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        if (i < 0 || f > 1.0f) {
            Log.w("MotionLayout", "Warning! Progress is defined for values between 0.0 and 1.0 inclusive");
        }
        if (!isAttachedToWindow()) {
            if (this.f1425J0 == null) {
                this.f1425J0 = new C0313h();
            }
            this.f1425J0.m26326e(f);
            return;
        }
        if (i <= 0) {
            this.f1412C = this.f1410B;
        } else if (f >= 1.0f) {
            this.f1412C = this.f1414D;
        } else {
            this.f1412C = -1;
            enumC0315j = EnumC0315j.MOVING;
        }
        setState(enumC0315j);
        if (this.f1469y == null) {
            return;
        }
        this.f1438Q = true;
        this.f1436P = f;
        this.f1430M = f;
        this.f1434O = -1L;
        this.f1426K = -1L;
        this.f1471z = null;
        this.f1439R = true;
        invalidate();
    }

    public void setScene(C0353q c0353q) {
        this.f1469y = c0353q;
        c0353q.m26108L(m25956r());
        m26368o0();
    }

    public void setState(EnumC0315j enumC0315j) {
        EnumC0315j enumC0315j2 = EnumC0315j.FINISHED;
        if (enumC0315j == enumC0315j2 && this.f1412C == -1) {
            return;
        }
        EnumC0315j enumC0315j3 = this.f1427K0;
        this.f1427K0 = enumC0315j;
        EnumC0315j enumC0315j4 = EnumC0315j.MOVING;
        if (enumC0315j3 == enumC0315j4 && enumC0315j == enumC0315j4) {
            m26380c0();
        }
        int i = C0307b.f1475a[enumC0315j3.ordinal()];
        if (i == 1 || i == 2) {
            if (enumC0315j == enumC0315j4) {
                m26380c0();
            }
            if (enumC0315j != enumC0315j2) {
                return;
            }
        } else if (i != 3 || enumC0315j != enumC0315j2) {
            return;
        }
        m26379d0();
    }

    public void setTransition(int i) {
        if (this.f1469y != null) {
            C0353q.C0355b m26376g0 = m26376g0(i);
            this.f1410B = m26376g0.m26075B();
            this.f1414D = m26376g0.m26045z();
            if (!isAttachedToWindow()) {
                if (this.f1425J0 == null) {
                    this.f1425J0 = new C0313h();
                }
                this.f1425J0.m26325f(this.f1410B);
                this.f1425J0.m26327d(this.f1414D);
                return;
            }
            float f = Float.NaN;
            int i2 = this.f1412C;
            float f2 = 0.0f;
            if (i2 == this.f1410B) {
                f = 0.0f;
            } else if (i2 == this.f1414D) {
                f = 1.0f;
            }
            this.f1469y.m26106N(m26376g0);
            this.f1429L0.m26341d(this.f1882c, this.f1469y.m26094i(this.f1410B), this.f1469y.m26094i(this.f1414D));
            m26368o0();
            if (!Float.isNaN(f)) {
                f2 = f;
            }
            this.f1432N = f2;
            if (!Float.isNaN(f)) {
                setProgress(f);
                return;
            }
            Log.v("MotionLayout", C0316a.m26318a() + " transitionToStart ");
            m26361v0();
        }
    }

    public void setTransition(C0353q.C0355b c0355b) {
        this.f1469y.m26106N(c0355b);
        setState(EnumC0315j.SETUP);
        float f = this.f1412C == this.f1469y.m26089n() ? 1.0f : 0.0f;
        this.f1432N = f;
        this.f1430M = f;
        this.f1436P = f;
        this.f1434O = c0355b.m26072E(1) ? -1L : getNanoTime();
        int m26079x = this.f1469y.m26079x();
        int m26089n = this.f1469y.m26089n();
        if (m26079x == this.f1410B && m26089n == this.f1414D) {
            return;
        }
        this.f1410B = m26079x;
        this.f1414D = m26089n;
        this.f1469y.m26107M(m26079x, m26089n);
        this.f1429L0.m26341d(this.f1882c, this.f1469y.m26094i(this.f1410B), this.f1469y.m26094i(this.f1414D));
        this.f1429L0.m26337h(this.f1410B, this.f1414D);
        this.f1429L0.m26338g();
        m26368o0();
    }

    public void setTransitionDuration(int i) {
        C0353q c0353q = this.f1469y;
        if (c0353q == null) {
            Log.e("MotionLayout", "MotionScene not defined");
        } else {
            c0353q.m26109K(i);
        }
    }

    public void setTransitionListener(AbstractC0314i abstractC0314i) {
        this.f1441T = abstractC0314i;
    }

    public void setTransitionState(Bundle bundle) {
        if (this.f1425J0 == null) {
            this.f1425J0 = new C0313h();
        }
        this.f1425J0.m26324g(bundle);
        if (isAttachedToWindow()) {
            this.f1425J0.m26330a();
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    /* renamed from: t */
    protected void mo25954t(int i) {
        this.f1890k = null;
    }

    /* renamed from: t0 */
    public void m26363t0(int i, float f, float f2) {
        Interpolator interpolator;
        if (this.f1469y == null || this.f1432N == f) {
            return;
        }
        this.f1446b0 = true;
        this.f1426K = getNanoTime();
        float m26090m = this.f1469y.m26090m() / 1000.0f;
        this.f1428L = m26090m;
        this.f1436P = f;
        this.f1439R = true;
        if (i != 0 && i != 1 && i != 2) {
            if (i != 4) {
                if (i == 5) {
                    if (!m26358y0(f2, this.f1432N, this.f1469y.m26085r())) {
                        this.f1447c0.m23523c(this.f1432N, f, f2, this.f1428L, this.f1469y.m26085r(), this.f1469y.m26084s());
                        this.f1408A = 0.0f;
                    }
                }
                this.f1438Q = false;
                this.f1426K = getNanoTime();
                invalidate();
            }
            this.f1448d0.m26357b(f2, this.f1432N, this.f1469y.m26085r());
            interpolator = this.f1448d0;
            this.f1471z = interpolator;
            this.f1438Q = false;
            this.f1426K = getNanoTime();
            invalidate();
        }
        if (i == 1) {
            f = 0.0f;
        } else if (i == 2) {
            f = 1.0f;
        }
        this.f1447c0.m23523c(this.f1432N, f, f2, m26090m, this.f1469y.m26085r(), this.f1469y.m26084s());
        int i2 = this.f1412C;
        this.f1436P = f;
        this.f1412C = i2;
        interpolator = this.f1447c0;
        this.f1471z = interpolator;
        this.f1438Q = false;
        this.f1426K = getNanoTime();
        invalidate();
    }

    @Override // android.view.View
    public String toString() {
        Context context = getContext();
        return C0316a.m26317b(context, this.f1410B) + "->" + C0316a.m26317b(context, this.f1414D) + " (pos:" + this.f1432N + " Dpos/Dt:" + this.f1408A;
    }

    /* renamed from: u0 */
    public void m26362u0() {
        m26387V(1.0f);
    }

    /* renamed from: v0 */
    public void m26361v0() {
        m26387V(0.0f);
    }

    /* renamed from: w0 */
    public void m26360w0(int i) {
        if (isAttachedToWindow()) {
            m26359x0(i, -1, -1);
            return;
        }
        if (this.f1425J0 == null) {
            this.f1425J0 = new C0313h();
        }
        this.f1425J0.m26327d(i);
    }

    /* renamed from: x0 */
    public void m26359x0(int i, int i2, int i3) {
        C0417g c0417g;
        int m25870a;
        C0353q c0353q = this.f1469y;
        if (c0353q != null && (c0417g = c0353q.f1726b) != null && (m25870a = c0417g.m25870a(this.f1412C, i, i2, i3)) != -1) {
            i = m25870a;
        }
        int i4 = this.f1412C;
        if (i4 == i) {
            return;
        }
        if (this.f1410B == i) {
            m26387V(0.0f);
        } else if (this.f1414D == i) {
            m26387V(1.0f);
        } else {
            this.f1414D = i;
            if (i4 != -1) {
                m26365r0(i4, i);
                m26387V(1.0f);
                this.f1432N = 0.0f;
                m26362u0();
                return;
            }
            this.f1446b0 = false;
            this.f1436P = 1.0f;
            this.f1430M = 0.0f;
            this.f1432N = 0.0f;
            this.f1434O = getNanoTime();
            this.f1426K = getNanoTime();
            this.f1438Q = false;
            this.f1471z = null;
            this.f1428L = this.f1469y.m26090m() / 1000.0f;
            this.f1410B = -1;
            this.f1469y.m26107M(-1, this.f1414D);
            this.f1469y.m26079x();
            int childCount = getChildCount();
            this.f1424J.clear();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                this.f1424J.put(childAt, new C0350n(childAt));
            }
            this.f1439R = true;
            this.f1429L0.m26341d(this.f1882c, null, this.f1469y.m26094i(i));
            m26368o0();
            this.f1429L0.m26344a();
            m26383Z();
            int width = getWidth();
            int height = getHeight();
            for (int i6 = 0; i6 < childCount; i6++) {
                C0350n c0350n = this.f1424J.get(getChildAt(i6));
                this.f1469y.m26086q(c0350n);
                c0350n.m26136v(width, height, this.f1428L, getNanoTime());
            }
            float m26080w = this.f1469y.m26080w();
            if (m26080w != 0.0f) {
                float f = Float.MAX_VALUE;
                float f2 = -3.4028235E38f;
                for (int i7 = 0; i7 < childCount; i7++) {
                    C0350n c0350n2 = this.f1424J.get(getChildAt(i7));
                    float m26148j = c0350n2.m26148j() + c0350n2.m26149i();
                    f = Math.min(f, m26148j);
                    f2 = Math.max(f2, m26148j);
                }
                for (int i8 = 0; i8 < childCount; i8++) {
                    C0350n c0350n3 = this.f1424J.get(getChildAt(i8));
                    float m26149i = c0350n3.m26149i();
                    float m26148j2 = c0350n3.m26148j();
                    c0350n3.f1695m = 1.0f / (1.0f - m26080w);
                    c0350n3.f1694l = m26080w - ((((m26149i + m26148j2) - f) * m26080w) / (f2 - f));
                }
            }
            this.f1430M = 0.0f;
            this.f1432N = 0.0f;
            this.f1439R = true;
            invalidate();
        }
    }
}
