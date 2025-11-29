package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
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
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Constraints;
import androidx.core.widget.NestedScrollView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import tencent.p020a0.C0820f;
import tencent.p020a0.ConstraintLayoutStates;
import tencent.p020a0.ConstraintSet;
import tencent.p020a0.StateSet;
import tencent.p458o0.NestedScrollingParent3;
import tencent.p581s.C5249a;
import tencent.p583s1.outline;
import tencent.p674v.StopLogic;
import tencent.p705w.C6032t;
import tencent.p705w.C6033u;
import tencent.p705w.DesignTool;
import tencent.p705w.KeyCache;
import tencent.p705w.MotionConstrainedPoint;
import tencent.p705w.MotionController;
import tencent.p705w.MotionInterpolator;
import tencent.p705w.MotionPaths;
import tencent.p705w.MotionScene;
import tencent.p705w.TouchResponse;
import tencent.p767y.Barrier;
import tencent.p767y.ConstraintWidget;
import tencent.p767y.ConstraintWidgetContainer;
import tencent.p767y.Flow;
import tencent.p767y.Guideline;
import tencent.p767y.Helper;
import tencent.p767y.HelperWidget;
import tencent.p767y.VirtualLayout;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes.dex */
public class MotionLayout extends ConstraintLayout implements NestedScrollingParent3 {

    /* renamed from: M0 */
    public static boolean f535M0;

    /* renamed from: A0 */
    public int f537A0;

    /* renamed from: B0 */
    public int f539B0;

    /* renamed from: C0 */
    public float f541C0;

    /* renamed from: F0 */
    public C0094g f545F0;

    /* renamed from: P */
    public long f553P;

    /* renamed from: R */
    public boolean f555R;

    /* renamed from: T */
    public AbstractC0095h f557T;

    /* renamed from: U */
    public float f558U;

    /* renamed from: V */
    public float f559V;

    /* renamed from: a0 */
    public C0090c f561a0;

    /* renamed from: e0 */
    public DesignTool f565e0;

    /* renamed from: f0 */
    public int f566f0;

    /* renamed from: g0 */
    public int f567g0;

    /* renamed from: i0 */
    public float f569i0;

    /* renamed from: j0 */
    public float f570j0;

    /* renamed from: k0 */
    public long f571k0;

    /* renamed from: l0 */
    public float f572l0;

    /* renamed from: r */
    public MotionScene f578r;

    /* renamed from: s */
    public Interpolator f580s;

    /* renamed from: w0 */
    public int f589w0;

    /* renamed from: x0 */
    public int f591x0;

    /* renamed from: y0 */
    public int f593y0;

    /* renamed from: z0 */
    public int f595z0;

    /* renamed from: t */
    public float f582t = 0.0f;

    /* renamed from: u */
    public int f584u = -1;

    /* renamed from: v */
    public int f586v = -1;

    /* renamed from: w */
    public int f588w = -1;

    /* renamed from: x */
    public int f590x = 0;

    /* renamed from: y */
    public int f592y = 0;

    /* renamed from: z */
    public boolean f594z = true;

    /* renamed from: A */
    public HashMap<View, MotionController> f536A = new HashMap<>();

    /* renamed from: B */
    public long f538B = 0;

    /* renamed from: C */
    public float f540C = 1.0f;

    /* renamed from: D */
    public float f542D = 0.0f;

    /* renamed from: O */
    public float f552O = 0.0f;

    /* renamed from: Q */
    public float f554Q = 0.0f;

    /* renamed from: S */
    public boolean f556S = false;

    /* renamed from: W */
    public int f560W = 0;

    /* renamed from: b0 */
    public boolean f562b0 = false;

    /* renamed from: c0 */
    public StopLogic f563c0 = new StopLogic();

    /* renamed from: d0 */
    public C0089b f564d0 = new C0089b();

    /* renamed from: h0 */
    public boolean f568h0 = false;

    /* renamed from: m0 */
    public boolean f573m0 = false;

    /* renamed from: n0 */
    public ArrayList<MotionHelper> f574n0 = null;

    /* renamed from: o0 */
    public ArrayList<MotionHelper> f575o0 = null;

    /* renamed from: p0 */
    public ArrayList<AbstractC0095h> f576p0 = null;

    /* renamed from: q0 */
    public int f577q0 = 0;

    /* renamed from: r0 */
    public long f579r0 = -1;

    /* renamed from: s0 */
    public float f581s0 = 0.0f;

    /* renamed from: t0 */
    public int f583t0 = 0;

    /* renamed from: u0 */
    public float f585u0 = 0.0f;

    /* renamed from: v0 */
    public boolean f587v0 = false;

    /* renamed from: D0 */
    public KeyCache f543D0 = new KeyCache();

    /* renamed from: E0 */
    public boolean f544E0 = false;

    /* renamed from: G0 */
    public EnumC0096i f546G0 = EnumC0096i.UNDEFINED;

    /* renamed from: H0 */
    public C0091d f547H0 = new C0091d();

    /* renamed from: I0 */
    public boolean f548I0 = false;

    /* renamed from: J0 */
    public RectF f549J0 = new RectF();

    /* renamed from: K0 */
    public View f550K0 = null;

    /* renamed from: L0 */
    public ArrayList<Integer> f551L0 = new ArrayList<>();

    /* renamed from: androidx.constraintlayout.motion.widget.MotionLayout$a */
    /* loaded from: classes.dex */
    public class RunnableC0088a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ View f596a;

        public RunnableC0088a(MotionLayout motionLayout, View view) {
            this.f596a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f596a.setNestedScrollingEnabled(true);
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.MotionLayout$b */
    /* loaded from: classes.dex */
    public class C0089b extends MotionInterpolator {

        /* renamed from: a */
        public float f597a = 0.0f;

        /* renamed from: b */
        public float f598b = 0.0f;

        /* renamed from: c */
        public float f599c;

        public C0089b() {
        }

        @Override // tencent.p705w.MotionInterpolator
        /* renamed from: a */
        public float mo2013a() {
            return MotionLayout.this.f582t;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = this.f597a;
            if (f2 > 0.0f) {
                float f3 = this.f599c;
                if (f2 / f3 < f) {
                    f = f2 / f3;
                }
                MotionLayout.this.f582t = f2 - (f3 * f);
                return ((f2 * f) - (((f3 * f) * f) / 2.0f)) + this.f598b;
            }
            float f4 = this.f599c;
            if ((-f2) / f4 < f) {
                f = (-f2) / f4;
            }
            MotionLayout.this.f582t = (f4 * f) + f2;
            return (((f4 * f) * f) / 2.0f) + (f2 * f) + this.f598b;
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.MotionLayout$c */
    /* loaded from: classes.dex */
    public class C0090c {

        /* renamed from: a */
        public float[] f600a;

        /* renamed from: d */
        public Path f603d;

        /* renamed from: e */
        public Paint f604e;

        /* renamed from: f */
        public Paint f605f;

        /* renamed from: g */
        public Paint f606g;

        /* renamed from: h */
        public Paint f607h;

        /* renamed from: i */
        public Paint f608i;

        /* renamed from: k */
        public DashPathEffect f610k;

        /* renamed from: l */
        public int f611l;

        /* renamed from: m */
        public Rect f612m = new Rect();

        /* renamed from: n */
        public int f613n = 1;

        /* renamed from: j */
        public float[] f609j = new float[8];

        /* renamed from: c */
        public float[] f602c = new float[100];

        /* renamed from: b */
        public int[] f601b = new int[50];

        public C0090c() {
            Paint paint = new Paint();
            this.f604e = paint;
            paint.setAntiAlias(true);
            this.f604e.setColor(-21965);
            this.f604e.setStrokeWidth(2.0f);
            this.f604e.setStyle(Paint.Style.STROKE);
            Paint paint2 = new Paint();
            this.f605f = paint2;
            paint2.setAntiAlias(true);
            this.f605f.setColor(-2067046);
            this.f605f.setStrokeWidth(2.0f);
            this.f605f.setStyle(Paint.Style.STROKE);
            Paint paint3 = new Paint();
            this.f606g = paint3;
            paint3.setAntiAlias(true);
            this.f606g.setColor(-13391360);
            this.f606g.setStrokeWidth(2.0f);
            this.f606g.setStyle(Paint.Style.STROKE);
            Paint paint4 = new Paint();
            this.f607h = paint4;
            paint4.setAntiAlias(true);
            this.f607h.setColor(-13391360);
            this.f607h.setTextSize(MotionLayout.this.getContext().getResources().getDisplayMetrics().density * 12.0f);
            Paint paint5 = new Paint();
            this.f608i = paint5;
            paint5.setAntiAlias(true);
            DashPathEffect dashPathEffect = new DashPathEffect(new float[]{4.0f, 8.0f}, 0.0f);
            this.f610k = dashPathEffect;
            this.f606g.setPathEffect(dashPathEffect);
        }

        /* renamed from: a */
        public void m12414a(Canvas canvas, int i, int i2, MotionController mVar) {
            int i3;
            int i4;
            int i5;
            float f;
            float f2;
            if (i == 4) {
                boolean z = false;
                boolean z2 = false;
                for (int i6 = 0; i6 < this.f611l; i6++) {
                    int[] iArr = this.f601b;
                    if (iArr[i6] == 1) {
                        z = true;
                    }
                    if (iArr[i6] == 2) {
                        z2 = true;
                    }
                }
                if (z) {
                    m12411d(canvas);
                }
                if (z2) {
                    m12413b(canvas);
                }
            }
            if (i == 2) {
                m12411d(canvas);
            }
            if (i == 3) {
                m12413b(canvas);
            }
            canvas.drawLines(this.f600a, this.f604e);
            View view = mVar.f22966a;
            if (view != null) {
                int width = view.getWidth();
                i3 = mVar.f22966a.getHeight();
                i4 = width;
            } else {
                i4 = 0;
                i3 = 0;
            }
            int i7 = 1;
            while (i7 < i2 - 1) {
                if (i == 4 && this.f601b[i7 - 1] == 0) {
                    i5 = i7;
                } else {
                    float[] fArr = this.f602c;
                    int i8 = i7 * 2;
                    float f3 = fArr[i8];
                    float f4 = fArr[i8 + 1];
                    this.f603d.reset();
                    this.f603d.moveTo(f3, f4 + 10.0f);
                    this.f603d.lineTo(f3 + 10.0f, f4);
                    this.f603d.lineTo(f3, f4 - 10.0f);
                    this.f603d.lineTo(f3 - 10.0f, f4);
                    this.f603d.close();
                    int i9 = i7 - 1;
                    mVar.f22985t.get(i9);
                    if (i == 4) {
                        int[] iArr2 = this.f601b;
                        if (iArr2[i9] == 1) {
                            m12410e(canvas, f3 - 0.0f, f4 - 0.0f);
                        } else if (iArr2[i9] == 2) {
                            m12412c(canvas, f3 - 0.0f, f4 - 0.0f);
                        } else if (iArr2[i9] == 3) {
                            f = f4;
                            f2 = f3;
                            i5 = i7;
                            m12409f(canvas, f3 - 0.0f, f4 - 0.0f, i4, i3);
                            canvas.drawPath(this.f603d, this.f608i);
                        }
                        f = f4;
                        f2 = f3;
                        i5 = i7;
                        canvas.drawPath(this.f603d, this.f608i);
                    } else {
                        f = f4;
                        f2 = f3;
                        i5 = i7;
                    }
                    if (i == 2) {
                        m12410e(canvas, f2 - 0.0f, f - 0.0f);
                    }
                    if (i == 3) {
                        m12412c(canvas, f2 - 0.0f, f - 0.0f);
                    }
                    if (i == 6) {
                        m12409f(canvas, f2 - 0.0f, f - 0.0f, i4, i3);
                    }
                    canvas.drawPath(this.f603d, this.f608i);
                }
                i7 = i5 + 1;
            }
            float[] fArr2 = this.f600a;
            if (fArr2.length > 1) {
                canvas.drawCircle(fArr2[0], fArr2[1], 8.0f, this.f605f);
                float[] fArr3 = this.f600a;
                canvas.drawCircle(fArr3[fArr3.length - 2], fArr3[fArr3.length - 1], 8.0f, this.f605f);
            }
        }

        /* renamed from: b */
        public final void m12413b(Canvas canvas) {
            float[] fArr = this.f600a;
            float f = fArr[0];
            float f2 = fArr[1];
            float f3 = fArr[fArr.length - 2];
            float f4 = fArr[fArr.length - 1];
            canvas.drawLine(Math.min(f, f3), Math.max(f2, f4), Math.max(f, f3), Math.max(f2, f4), this.f606g);
            canvas.drawLine(Math.min(f, f3), Math.min(f2, f4), Math.min(f, f3), Math.max(f2, f4), this.f606g);
        }

        /* renamed from: c */
        public final void m12412c(Canvas canvas, float f, float f2) {
            float[] fArr = this.f600a;
            float f3 = fArr[0];
            float f4 = fArr[1];
            float f5 = fArr[fArr.length - 2];
            float f6 = fArr[fArr.length - 1];
            float min = Math.min(f3, f5);
            float max = Math.max(f4, f6);
            float min2 = f - Math.min(f3, f5);
            float max2 = Math.max(f4, f6) - f2;
            StringBuilder T = outline.m3646T("");
            T.append(((int) (((min2 * 100.0f) / Math.abs(f5 - f3)) + 0.5d)) / 100.0f);
            String sb = T.toString();
            m12408g(sb, this.f607h);
            canvas.drawText(sb, ((min2 / 2.0f) - (this.f612m.width() / 2)) + min, f2 - 20.0f, this.f607h);
            canvas.drawLine(f, f2, Math.min(f3, f5), f2, this.f606g);
            StringBuilder T2 = outline.m3646T("");
            T2.append(((int) (((max2 * 100.0f) / Math.abs(f6 - f4)) + 0.5d)) / 100.0f);
            String sb2 = T2.toString();
            m12408g(sb2, this.f607h);
            canvas.drawText(sb2, f + 5.0f, max - ((max2 / 2.0f) - (this.f612m.height() / 2)), this.f607h);
            canvas.drawLine(f, f2, f, Math.max(f4, f6), this.f606g);
        }

        /* renamed from: d */
        public final void m12411d(Canvas canvas) {
            float[] fArr = this.f600a;
            canvas.drawLine(fArr[0], fArr[1], fArr[fArr.length - 2], fArr[fArr.length - 1], this.f606g);
        }

        /* renamed from: e */
        public final void m12410e(Canvas canvas, float f, float f2) {
            float[] fArr = this.f600a;
            float f3 = fArr[0];
            float f4 = fArr[1];
            float f5 = fArr[fArr.length - 2];
            float f6 = fArr[fArr.length - 1];
            float hypot = (float) Math.hypot(f3 - f5, f4 - f6);
            float f7 = f5 - f3;
            float f8 = f6 - f4;
            float f9 = (((f2 - f4) * f8) + ((f - f3) * f7)) / (hypot * hypot);
            float f10 = f3 + (f7 * f9);
            float f11 = f4 + (f9 * f8);
            Path path = new Path();
            path.moveTo(f, f2);
            path.lineTo(f10, f11);
            float hypot2 = (float) Math.hypot(f10 - f, f11 - f2);
            StringBuilder T = outline.m3646T("");
            T.append(((int) ((hypot2 * 100.0f) / hypot)) / 100.0f);
            String sb = T.toString();
            m12408g(sb, this.f607h);
            canvas.drawTextOnPath(sb, path, (hypot2 / 2.0f) - (this.f612m.width() / 2), -20.0f, this.f607h);
            canvas.drawLine(f, f2, f10, f11, this.f606g);
        }

        /* renamed from: f */
        public final void m12409f(Canvas canvas, float f, float f2, int i, int i2) {
            StringBuilder T = outline.m3646T("");
            T.append(((int) ((((f - (i / 2)) * 100.0f) / (MotionLayout.this.getWidth() - i)) + 0.5d)) / 100.0f);
            String sb = T.toString();
            m12408g(sb, this.f607h);
            canvas.drawText(sb, ((f / 2.0f) - (this.f612m.width() / 2)) + 0.0f, f2 - 20.0f, this.f607h);
            canvas.drawLine(f, f2, Math.min(0.0f, 1.0f), f2, this.f606g);
            StringBuilder T2 = outline.m3646T("");
            T2.append(((int) ((((f2 - (i2 / 2)) * 100.0f) / (MotionLayout.this.getHeight() - i2)) + 0.5d)) / 100.0f);
            String sb2 = T2.toString();
            m12408g(sb2, this.f607h);
            canvas.drawText(sb2, f + 5.0f, 0.0f - ((f2 / 2.0f) - (this.f612m.height() / 2)), this.f607h);
            canvas.drawLine(f, f2, f, Math.max(0.0f, 1.0f), this.f606g);
        }

        /* renamed from: g */
        public void m12408g(String str, Paint paint) {
            paint.getTextBounds(str, 0, str.length(), this.f612m);
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.MotionLayout$d */
    /* loaded from: classes.dex */
    public class C0091d {

        /* renamed from: a */
        public ConstraintWidgetContainer f614a = new ConstraintWidgetContainer();

        /* renamed from: b */
        public ConstraintWidgetContainer f615b = new ConstraintWidgetContainer();

        /* renamed from: c */
        public ConstraintSet f616c = null;

        /* renamed from: d */
        public ConstraintSet f617d = null;

        /* renamed from: e */
        public int f618e;

        /* renamed from: f */
        public int f619f;

        public C0091d() {
        }

        /* renamed from: a */
        public void m12407a() {
            int childCount = MotionLayout.this.getChildCount();
            MotionLayout.this.f536A.clear();
            for (int i = 0; i < childCount; i++) {
                View childAt = MotionLayout.this.getChildAt(i);
                MotionLayout.this.f536A.put(childAt, new MotionController(childAt));
            }
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt2 = MotionLayout.this.getChildAt(i2);
                MotionController mVar = MotionLayout.this.f536A.get(childAt2);
                if (mVar != null) {
                    if (this.f616c != null) {
                        ConstraintWidget c = m12405c(this.f614a, childAt2);
                        if (c != null) {
                            ConstraintSet cVar = this.f616c;
                            MotionPaths oVar = mVar.f22969d;
                            oVar.f22995c = 0.0f;
                            oVar.f22996d = 0.0f;
                            mVar.m2015d(oVar);
                            mVar.f22969d.m2009g(c.m1152u(), c.m1151v(), c.m1153t(), c.m1159n());
                            ConstraintSet.C0814a g = cVar.m9942g(mVar.f22967b);
                            mVar.f22969d.m2012a(g);
                            mVar.f22975j = g.f5161c.f5234f;
                            mVar.f22971f.m2019f(c, cVar, mVar.f22967b);
                        } else if (MotionLayout.this.f560W != 0) {
                            Log.e("MotionLayout", C5249a.m3673b() + "no widget for  " + C5249a.m3671d(childAt2) + " (" + childAt2.getClass().getName() + ")");
                        }
                    }
                    if (this.f617d != null) {
                        ConstraintWidget c2 = m12405c(this.f615b, childAt2);
                        if (c2 != null) {
                            ConstraintSet cVar2 = this.f617d;
                            MotionPaths oVar2 = mVar.f22970e;
                            oVar2.f22995c = 1.0f;
                            oVar2.f22996d = 1.0f;
                            mVar.m2015d(oVar2);
                            mVar.f22970e.m2009g(c2.m1152u(), c2.m1151v(), c2.m1153t(), c2.m1159n());
                            mVar.f22970e.m2012a(cVar2.m9942g(mVar.f22967b));
                            mVar.f22972g.m2019f(c2, cVar2, mVar.f22967b);
                        } else if (MotionLayout.this.f560W != 0) {
                            Log.e("MotionLayout", C5249a.m3673b() + "no widget for  " + C5249a.m3671d(childAt2) + " (" + childAt2.getClass().getName() + ")");
                        }
                    }
                }
            }
        }

        /* renamed from: b */
        public void m12406b(ConstraintWidgetContainer eVar, ConstraintWidgetContainer eVar2) {
            ConstraintWidget dVar;
            ArrayList<ConstraintWidget> arrayList = eVar.f25809C0;
            HashMap<ConstraintWidget, ConstraintWidget> hashMap = new HashMap<>();
            hashMap.put(eVar, eVar2);
            eVar2.f25809C0.clear();
            eVar2.mo1124i(eVar, hashMap);
            Iterator<ConstraintWidget> it = arrayList.iterator();
            while (it.hasNext()) {
                ConstraintWidget next = it.next();
                if (next instanceof Barrier) {
                    dVar = new Barrier();
                } else if (next instanceof Guideline) {
                    dVar = new Guideline();
                } else if (next instanceof Flow) {
                    dVar = new Flow();
                } else if (next instanceof Helper) {
                    dVar = new HelperWidget();
                } else {
                    dVar = new ConstraintWidget();
                }
                eVar2.m1117a(dVar);
                hashMap.put(next, dVar);
            }
            Iterator<ConstraintWidget> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ConstraintWidget next2 = it2.next();
                hashMap.get(next2).mo1124i(next2, hashMap);
            }
        }

        /* renamed from: c */
        public ConstraintWidget m12405c(ConstraintWidgetContainer eVar, View view) {
            if (eVar.f25682c0 == view) {
                return eVar;
            }
            ArrayList<ConstraintWidget> arrayList = eVar.f25809C0;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ConstraintWidget dVar = arrayList.get(i);
                if (dVar.f25682c0 == view) {
                    return dVar;
                }
            }
            return null;
        }

        /* renamed from: d */
        public void m12404d(ConstraintSet cVar, ConstraintSet cVar2) {
            ConstraintWidget.EnumC6848a aVar = ConstraintWidget.EnumC6848a.WRAP_CONTENT;
            this.f616c = cVar;
            this.f617d = cVar2;
            this.f614a = new ConstraintWidgetContainer();
            this.f615b = new ConstraintWidgetContainer();
            ConstraintWidgetContainer eVar = this.f614a;
            MotionLayout motionLayout = MotionLayout.this;
            boolean z = MotionLayout.f535M0;
            eVar.m1142Q(motionLayout.f688c.f25736F0);
            this.f615b.m1142Q(MotionLayout.this.f688c.f25736F0);
            this.f614a.f25809C0.clear();
            this.f615b.f25809C0.clear();
            m12406b(MotionLayout.this.f688c, this.f614a);
            m12406b(MotionLayout.this.f688c, this.f615b);
            if (MotionLayout.this.f552O > 0.5d) {
                if (cVar != null) {
                    m12402f(this.f614a, cVar);
                }
                m12402f(this.f615b, cVar2);
            } else {
                m12402f(this.f615b, cVar2);
                if (cVar != null) {
                    m12402f(this.f614a, cVar);
                }
            }
            this.f614a.f25737G0 = MotionLayout.this.m12372k();
            this.f614a.m1140S();
            this.f615b.f25737G0 = MotionLayout.this.m12372k();
            this.f615b.m1140S();
            ViewGroup.LayoutParams layoutParams = MotionLayout.this.getLayoutParams();
            if (layoutParams != null) {
                if (layoutParams.width == -2) {
                    this.f614a.f25662L[0] = aVar;
                    this.f615b.f25662L[0] = aVar;
                }
                if (layoutParams.height == -2) {
                    this.f614a.f25662L[1] = aVar;
                    this.f615b.f25662L[1] = aVar;
                }
            }
        }

        /* renamed from: e */
        public void m12403e() {
            MotionLayout motionLayout = MotionLayout.this;
            int i = motionLayout.f590x;
            int i2 = motionLayout.f592y;
            int mode = View.MeasureSpec.getMode(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            MotionLayout motionLayout2 = MotionLayout.this;
            motionLayout2.f537A0 = mode;
            motionLayout2.f539B0 = mode2;
            int optimizationLevel = motionLayout2.getOptimizationLevel();
            MotionLayout motionLayout3 = MotionLayout.this;
            if (motionLayout3.f586v == motionLayout3.getStartState()) {
                MotionLayout.this.m12369q(this.f615b, optimizationLevel, i, i2);
                if (this.f616c != null) {
                    MotionLayout.this.m12369q(this.f614a, optimizationLevel, i, i2);
                }
            } else {
                if (this.f616c != null) {
                    MotionLayout.this.m12369q(this.f614a, optimizationLevel, i, i2);
                }
                MotionLayout.this.m12369q(this.f615b, optimizationLevel, i, i2);
            }
            int i3 = 0;
            boolean z = true;
            if (((MotionLayout.this.getParent() instanceof MotionLayout) && mode == 1073741824 && mode2 == 1073741824) ? false : true) {
                MotionLayout motionLayout4 = MotionLayout.this;
                motionLayout4.f537A0 = mode;
                motionLayout4.f539B0 = mode2;
                if (motionLayout4.f586v == motionLayout4.getStartState()) {
                    MotionLayout.this.m12369q(this.f615b, optimizationLevel, i, i2);
                    if (this.f616c != null) {
                        MotionLayout.this.m12369q(this.f614a, optimizationLevel, i, i2);
                    }
                } else {
                    if (this.f616c != null) {
                        MotionLayout.this.m12369q(this.f614a, optimizationLevel, i, i2);
                    }
                    MotionLayout.this.m12369q(this.f615b, optimizationLevel, i, i2);
                }
                MotionLayout.this.f589w0 = this.f614a.m1153t();
                MotionLayout.this.f591x0 = this.f614a.m1159n();
                MotionLayout.this.f593y0 = this.f615b.m1153t();
                MotionLayout.this.f595z0 = this.f615b.m1159n();
                MotionLayout motionLayout5 = MotionLayout.this;
                motionLayout5.f587v0 = (motionLayout5.f589w0 == motionLayout5.f593y0 && motionLayout5.f591x0 == motionLayout5.f595z0) ? false : true;
            }
            MotionLayout motionLayout6 = MotionLayout.this;
            int i4 = motionLayout6.f589w0;
            int i5 = motionLayout6.f591x0;
            int i6 = motionLayout6.f537A0;
            if (i6 == Integer.MIN_VALUE || i6 == 0) {
                i4 = (int) ((motionLayout6.f541C0 * (motionLayout6.f593y0 - i4)) + i4);
            }
            int i7 = motionLayout6.f539B0;
            if (i7 == Integer.MIN_VALUE || i7 == 0) {
                i5 = (int) ((motionLayout6.f541C0 * (motionLayout6.f595z0 - i5)) + i5);
            }
            int i8 = i5;
            ConstraintWidgetContainer eVar = this.f614a;
            motionLayout6.m12370p(i, i2, i4, i8, eVar.f25746P0 || this.f615b.f25746P0, eVar.f25747Q0 || this.f615b.f25747Q0);
            MotionLayout motionLayout7 = MotionLayout.this;
            int childCount = motionLayout7.getChildCount();
            motionLayout7.f547H0.m12407a();
            motionLayout7.f556S = true;
            int width = motionLayout7.getWidth();
            int height = motionLayout7.getHeight();
            MotionScene.C6002b bVar = motionLayout7.f578r.f23009c;
            int i9 = bVar != null ? bVar.f23040p : -1;
            if (i9 != -1) {
                for (int i10 = 0; i10 < childCount; i10++) {
                    MotionController mVar = motionLayout7.f536A.get(motionLayout7.getChildAt(i10));
                    if (mVar != null) {
                        mVar.f22965A = i9;
                    }
                }
            }
            for (int i11 = 0; i11 < childCount; i11++) {
                MotionController mVar2 = motionLayout7.f536A.get(motionLayout7.getChildAt(i11));
                if (mVar2 != null) {
                    motionLayout7.f578r.m2001g(mVar2);
                    mVar2.m2014e(width, height, motionLayout7.getNanoTime());
                }
            }
            MotionScene.C6002b bVar2 = motionLayout7.f578r.f23009c;
            float f = bVar2 != null ? bVar2.f23033i : 0.0f;
            if (f != 0.0f) {
                boolean z2 = ((double) f) < 0.0d;
                float abs = Math.abs(f);
                float f2 = -3.4028235E38f;
                float f3 = Float.MAX_VALUE;
                float f4 = -3.4028235E38f;
                float f5 = Float.MAX_VALUE;
                int i12 = 0;
                while (true) {
                    if (i12 >= childCount) {
                        z = false;
                        break;
                    }
                    MotionController mVar3 = motionLayout7.f536A.get(motionLayout7.getChildAt(i12));
                    if (!Float.isNaN(mVar3.f22975j)) {
                        break;
                    }
                    MotionPaths oVar = mVar3.f22970e;
                    float f6 = oVar.f22997e;
                    float f7 = oVar.f22998f;
                    float f8 = z2 ? f7 - f6 : f7 + f6;
                    f5 = Math.min(f5, f8);
                    f4 = Math.max(f4, f8);
                    i12++;
                }
                if (z) {
                    for (int i13 = 0; i13 < childCount; i13++) {
                        MotionController mVar4 = motionLayout7.f536A.get(motionLayout7.getChildAt(i13));
                        if (!Float.isNaN(mVar4.f22975j)) {
                            f3 = Math.min(f3, mVar4.f22975j);
                            f2 = Math.max(f2, mVar4.f22975j);
                        }
                    }
                    while (i3 < childCount) {
                        MotionController mVar5 = motionLayout7.f536A.get(motionLayout7.getChildAt(i3));
                        if (!Float.isNaN(mVar5.f22975j)) {
                            mVar5.f22977l = 1.0f / (1.0f - abs);
                            if (z2) {
                                mVar5.f22976k = abs - (((f2 - mVar5.f22975j) / (f2 - f3)) * abs);
                            } else {
                                mVar5.f22976k = abs - (((mVar5.f22975j - f3) * abs) / (f2 - f3));
                            }
                        }
                        i3++;
                    }
                    return;
                }
                while (i3 < childCount) {
                    MotionController mVar6 = motionLayout7.f536A.get(motionLayout7.getChildAt(i3));
                    MotionPaths oVar2 = mVar6.f22970e;
                    float f9 = oVar2.f22997e;
                    float f10 = oVar2.f22998f;
                    float f11 = z2 ? f10 - f9 : f10 + f9;
                    mVar6.f22977l = 1.0f / (1.0f - abs);
                    mVar6.f22976k = abs - (((f11 - f5) * abs) / (f4 - f5));
                    i3++;
                }
            }
        }

        /* renamed from: f */
        public final void m12402f(ConstraintWidgetContainer eVar, ConstraintSet cVar) {
            SparseArray<ConstraintWidget> sparseArray = new SparseArray<>();
            Constraints.C0105a aVar = new Constraints.C0105a(-2, -2);
            sparseArray.clear();
            sparseArray.put(0, eVar);
            sparseArray.put(MotionLayout.this.getId(), eVar);
            Iterator<ConstraintWidget> it = eVar.f25809C0.iterator();
            while (it.hasNext()) {
                ConstraintWidget next = it.next();
                sparseArray.put(((View) next.f25682c0).getId(), next);
            }
            Iterator<ConstraintWidget> it2 = eVar.f25809C0.iterator();
            while (it2.hasNext()) {
                ConstraintWidget next2 = it2.next();
                View view = (View) next2.f25682c0;
                int id = view.getId();
                if (cVar.f5158c.containsKey(Integer.valueOf(id))) {
                    cVar.f5158c.get(Integer.valueOf(id)).m9939a(aVar);
                }
                next2.m1166I(cVar.m9942g(view.getId()).f5162d.f5196c);
                next2.m1171D(cVar.m9942g(view.getId()).f5162d.f5198d);
                if (view instanceof ConstraintHelper) {
                    ConstraintHelper constraintHelper = (ConstraintHelper) view;
                    int id2 = constraintHelper.getId();
                    if (cVar.f5158c.containsKey(Integer.valueOf(id2))) {
                        ConstraintSet.C0814a aVar2 = cVar.f5158c.get(Integer.valueOf(id2));
                        if (next2 instanceof HelperWidget) {
                            constraintHelper.mo12384l(aVar2, (HelperWidget) next2, aVar, sparseArray);
                        }
                    }
                    if (view instanceof androidx.constraintlayout.widget.Barrier) {
                        ((androidx.constraintlayout.widget.Barrier) view).m12379r();
                    }
                }
                aVar.resolveLayoutDirection(MotionLayout.this.getLayoutDirection());
                MotionLayout motionLayout = MotionLayout.this;
                boolean z = MotionLayout.f535M0;
                motionLayout.m12378b(false, view, next2, aVar, sparseArray);
                if (cVar.m9942g(view.getId()).f5160b.f5238c == 1) {
                    next2.f25686e0 = view.getVisibility();
                } else {
                    next2.f25686e0 = cVar.m9942g(view.getId()).f5160b.f5237b;
                }
            }
            Iterator<ConstraintWidget> it3 = eVar.f25809C0.iterator();
            while (it3.hasNext()) {
                ConstraintWidget next3 = it3.next();
                if (next3 instanceof VirtualLayout) {
                    Helper hVar = (Helper) next3;
                    ((ConstraintHelper) next3.f25682c0).m12380q(hVar, sparseArray);
                    VirtualLayout kVar = (VirtualLayout) hVar;
                    for (int i = 0; i < kVar.f25796D0; i++) {
                        ConstraintWidget dVar = kVar.f25795C0[i];
                    }
                }
            }
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.MotionLayout$e */
    /* loaded from: classes.dex */
    public interface AbstractC0092e {
    }

    /* renamed from: androidx.constraintlayout.motion.widget.MotionLayout$f */
    /* loaded from: classes.dex */
    public static class C0093f implements AbstractC0092e {

        /* renamed from: b */
        public static C0093f f620b = new C0093f();

        /* renamed from: a */
        public VelocityTracker f621a;
    }

    /* renamed from: androidx.constraintlayout.motion.widget.MotionLayout$g */
    /* loaded from: classes.dex */
    public class C0094g {

        /* renamed from: a */
        public float f622a = Float.NaN;

        /* renamed from: b */
        public float f623b = Float.NaN;

        /* renamed from: c */
        public int f624c = -1;

        /* renamed from: d */
        public int f625d = -1;

        public C0094g() {
        }

        /* renamed from: a */
        public void m12401a() {
            ConstraintSet cVar;
            ConstraintLayoutStates.C0812a aVar;
            int a;
            EnumC0096i iVar = EnumC0096i.SETUP;
            int i = this.f624c;
            if (!(i == -1 && this.f625d == -1)) {
                if (i == -1) {
                    MotionLayout.this.m12423E(this.f625d);
                } else {
                    int i2 = this.f625d;
                    if (i2 == -1) {
                        MotionLayout motionLayout = MotionLayout.this;
                        motionLayout.setState(iVar);
                        motionLayout.f586v = i;
                        motionLayout.f584u = -1;
                        motionLayout.f588w = -1;
                        ConstraintLayoutStates bVar = motionLayout.f696k;
                        ConstraintSet cVar2 = null;
                        if (bVar != null) {
                            float f = -1;
                            int i3 = bVar.f5140b;
                            if (i3 == i) {
                                if (i == -1) {
                                    aVar = bVar.f5142d.valueAt(0);
                                } else {
                                    aVar = bVar.f5142d.get(i3);
                                }
                                int i4 = bVar.f5141c;
                                if ((i4 == -1 || !aVar.f5145b.get(i4).m9949a(f, f)) && bVar.f5141c != (a = aVar.m9950a(f, f))) {
                                    if (a != -1) {
                                        cVar2 = aVar.f5145b.get(a).f5153f;
                                    }
                                    if (a != -1) {
                                        int i5 = aVar.f5145b.get(a).f5152e;
                                    }
                                    if (cVar2 != null) {
                                        bVar.f5141c = a;
                                        cVar2.m9947b(bVar.f5139a);
                                    }
                                }
                            } else {
                                bVar.f5140b = i;
                                ConstraintLayoutStates.C0812a aVar2 = bVar.f5142d.get(i);
                                int a2 = aVar2.m9950a(f, f);
                                if (a2 == -1) {
                                    cVar = aVar2.f5147d;
                                } else {
                                    cVar = aVar2.f5145b.get(a2).f5153f;
                                }
                                if (a2 != -1) {
                                    int i6 = aVar2.f5145b.get(a2).f5152e;
                                }
                                if (cVar == null) {
                                    Log.v("ConstraintLayoutStates", "NO Constraint set found ! id=" + i + ", dim =" + f + ", " + f);
                                } else {
                                    bVar.f5141c = a2;
                                    cVar.m9947b(bVar.f5139a);
                                }
                            }
                        } else {
                            MotionScene pVar = motionLayout.f578r;
                            if (pVar != null) {
                                pVar.m2006b(i).m9946c(motionLayout, true);
                                motionLayout.setConstraintSet(null);
                                motionLayout.requestLayout();
                            }
                        }
                    } else {
                        MotionLayout.this.m12425C(i, i2);
                    }
                }
                MotionLayout.this.setState(iVar);
            }
            if (!Float.isNaN(this.f623b)) {
                MotionLayout motionLayout2 = MotionLayout.this;
                float f2 = this.f622a;
                float f3 = this.f623b;
                if (!motionLayout2.isAttachedToWindow()) {
                    if (motionLayout2.f545F0 == null) {
                        motionLayout2.f545F0 = new C0094g();
                    }
                    C0094g gVar = motionLayout2.f545F0;
                    gVar.f622a = f2;
                    gVar.f623b = f3;
                } else {
                    motionLayout2.setProgress(f2);
                    motionLayout2.setState(EnumC0096i.MOVING);
                    motionLayout2.f582t = f3;
                    motionLayout2.m12422s(1.0f);
                }
                this.f622a = Float.NaN;
                this.f623b = Float.NaN;
                this.f624c = -1;
                this.f625d = -1;
            } else if (!Float.isNaN(this.f622a)) {
                MotionLayout.this.setProgress(this.f622a);
            }
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.MotionLayout$h */
    /* loaded from: classes.dex */
    public interface AbstractC0095h {
        /* renamed from: a */
        void mo12400a(MotionLayout motionLayout, int i, int i2, float f);

        /* renamed from: b */
        void mo12399b(MotionLayout motionLayout, int i, int i2);

        /* renamed from: c */
        void mo12398c(MotionLayout motionLayout, int i, boolean z, float f);

        /* renamed from: d */
        void mo12397d(MotionLayout motionLayout, int i);
    }

    /* renamed from: androidx.constraintlayout.motion.widget.MotionLayout$i */
    /* loaded from: classes.dex */
    public enum EnumC0096i {
        UNDEFINED,
        SETUP,
        MOVING,
        FINISHED
    }

    public MotionLayout(Context context) {
        super(context);
        m12416y(null);
    }

    /* renamed from: A */
    public final void m12427A() {
        ArrayList<AbstractC0095h> arrayList;
        if (this.f557T != null || ((arrayList = this.f576p0) != null && !arrayList.isEmpty())) {
            Iterator<Integer> it = this.f551L0.iterator();
            while (it.hasNext()) {
                Integer next = it.next();
                AbstractC0095h hVar = this.f557T;
                if (hVar != null) {
                    hVar.mo12397d(this, next.intValue());
                }
                ArrayList<AbstractC0095h> arrayList2 = this.f576p0;
                if (arrayList2 != null) {
                    Iterator<AbstractC0095h> it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        it2.next().mo12397d(this, next.intValue());
                    }
                }
            }
            this.f551L0.clear();
        }
    }

    /* renamed from: B */
    public void m12426B() {
        this.f547H0.m12403e();
        invalidate();
    }

    /* renamed from: C */
    public void m12425C(int i, int i2) {
        if (!isAttachedToWindow()) {
            if (this.f545F0 == null) {
                this.f545F0 = new C0094g();
            }
            C0094g gVar = this.f545F0;
            gVar.f624c = i;
            gVar.f625d = i2;
            return;
        }
        MotionScene pVar = this.f578r;
        if (pVar != null) {
            this.f584u = i;
            this.f588w = i2;
            pVar.m1995m(i, i2);
            this.f547H0.m12404d(this.f578r.m2006b(i), this.f578r.m2006b(i2));
            m12426B();
            this.f552O = 0.0f;
            m12422s(0.0f);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0052, code lost:
        if ((((r15 * r5) - (((r3 * r5) * r5) / 2.0f)) + r13) > 1.0f) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0060, code lost:
        if ((((((r3 * r1) * r1) / 2.0f) + (r15 * r1)) + r13) < 0.0f) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0063, code lost:
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0064, code lost:
        if (r0 == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0066, code lost:
        r13 = r12.f564d0;
        r14 = r12.f552O;
        r0 = r12.f578r.m2000h();
        r13.f597a = r15;
        r13.f598b = r14;
        r13.f599c = r0;
        r12.f580s = r12.f564d0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x007c, code lost:
        r5 = r12.f563c0;
        r6 = r12.f552O;
        r9 = r12.f540C;
        r10 = r12.f578r.m2000h();
        r13 = r12.f578r.f23009c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x008c, code lost:
        if (r13 == null) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x008e, code lost:
        r13 = r13.f23036l;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0090, code lost:
        if (r13 == null) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0092, code lost:
        r11 = r13.f23086p;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0096, code lost:
        r11 = 0.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0097, code lost:
        r5.m2959b(r6, r14, r15, r9, r10, r11);
        r12.f582t = 0.0f;
        r13 = r12.f586v;
        r12.f554Q = r14;
        r12.f586v = r13;
        r12.f580s = r12.f563c0;
     */
    /* renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m12424D(int r13, float r14, float r15) {
        /*
            Method dump skipped, instructions count: 250
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionLayout.m12424D(int, float, float):void");
    }

    /* renamed from: E */
    public void m12423E(int i) {
        StateSet gVar;
        if (!isAttachedToWindow()) {
            if (this.f545F0 == null) {
                this.f545F0 = new C0094g();
            }
            this.f545F0.f625d = i;
            return;
        }
        MotionScene pVar = this.f578r;
        if (!(pVar == null || (gVar = pVar.f23008b) == null)) {
            int i2 = this.f586v;
            float f = -1;
            StateSet.C0821a aVar = gVar.f5282b.get(i);
            if (aVar == null) {
                i2 = i;
            } else {
                int i3 = (f > (-1.0f) ? 1 : (f == (-1.0f) ? 0 : -1));
                if (i3 != 0 && i3 != 0) {
                    Iterator<StateSet.C0822b> it = aVar.f5284b.iterator();
                    StateSet.C0822b bVar = null;
                    while (true) {
                        if (it.hasNext()) {
                            StateSet.C0822b next = it.next();
                            if (next.m9926a(f, f)) {
                                if (i2 == next.f5290e) {
                                    break;
                                }
                                bVar = next;
                            }
                        } else {
                            i2 = bVar != null ? bVar.f5290e : aVar.f5285c;
                        }
                    }
                } else if (aVar.f5285c != i2) {
                    Iterator<StateSet.C0822b> it2 = aVar.f5284b.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (i2 == it2.next().f5290e) {
                                break;
                            }
                        } else {
                            i2 = aVar.f5285c;
                            break;
                        }
                    }
                }
            }
            if (i2 != -1) {
                i = i2;
            }
        }
        int i4 = this.f586v;
        if (i4 != i) {
            if (this.f584u == i) {
                m12422s(0.0f);
            } else if (this.f588w == i) {
                m12422s(1.0f);
            } else {
                this.f588w = i;
                if (i4 != -1) {
                    m12425C(i4, i);
                    m12422s(1.0f);
                    this.f552O = 0.0f;
                    m12422s(1.0f);
                    return;
                }
                this.f562b0 = false;
                this.f554Q = 1.0f;
                this.f542D = 0.0f;
                this.f552O = 0.0f;
                this.f553P = getNanoTime();
                this.f538B = getNanoTime();
                this.f555R = false;
                this.f580s = null;
                this.f540C = this.f578r.m2005c() / 1000.0f;
                this.f584u = -1;
                this.f578r.m1995m(-1, this.f588w);
                this.f578r.m1999i();
                int childCount = getChildCount();
                this.f536A.clear();
                for (int i5 = 0; i5 < childCount; i5++) {
                    View childAt = getChildAt(i5);
                    this.f536A.put(childAt, new MotionController(childAt));
                }
                this.f556S = true;
                this.f547H0.m12404d(null, this.f578r.m2006b(i));
                m12426B();
                this.f547H0.m12407a();
                int childCount2 = getChildCount();
                for (int i6 = 0; i6 < childCount2; i6++) {
                    View childAt2 = getChildAt(i6);
                    MotionController mVar = this.f536A.get(childAt2);
                    if (mVar != null) {
                        MotionPaths oVar = mVar.f22969d;
                        oVar.f22995c = 0.0f;
                        oVar.f22996d = 0.0f;
                        oVar.m2009g(childAt2.getX(), childAt2.getY(), childAt2.getWidth(), childAt2.getHeight());
                        MotionConstrainedPoint lVar = mVar.f22971f;
                        Objects.requireNonNull(lVar);
                        childAt2.getX();
                        childAt2.getY();
                        childAt2.getWidth();
                        childAt2.getHeight();
                        lVar.f22950c = childAt2.getVisibility();
                        lVar.f22948a = childAt2.getVisibility() != 0 ? 0.0f : childAt2.getAlpha();
                        lVar.f22951d = childAt2.getElevation();
                        lVar.f22952e = childAt2.getRotation();
                        lVar.f22953f = childAt2.getRotationX();
                        lVar.f22954g = childAt2.getRotationY();
                        lVar.f22955h = childAt2.getScaleX();
                        lVar.f22956i = childAt2.getScaleY();
                        lVar.f22957j = childAt2.getPivotX();
                        lVar.f22958k = childAt2.getPivotY();
                        lVar.f22959l = childAt2.getTranslationX();
                        lVar.f22960m = childAt2.getTranslationY();
                        lVar.f22961n = childAt2.getTranslationZ();
                    }
                }
                int width = getWidth();
                int height = getHeight();
                for (int i7 = 0; i7 < childCount; i7++) {
                    MotionController mVar2 = this.f536A.get(getChildAt(i7));
                    this.f578r.m2001g(mVar2);
                    mVar2.m2014e(width, height, getNanoTime());
                }
                MotionScene.C6002b bVar2 = this.f578r.f23009c;
                float f2 = bVar2 != null ? bVar2.f23033i : 0.0f;
                if (f2 != 0.0f) {
                    float f3 = Float.MAX_VALUE;
                    float f4 = -3.4028235E38f;
                    for (int i8 = 0; i8 < childCount; i8++) {
                        MotionPaths oVar2 = this.f536A.get(getChildAt(i8)).f22970e;
                        float f5 = oVar2.f22998f + oVar2.f22997e;
                        f3 = Math.min(f3, f5);
                        f4 = Math.max(f4, f5);
                    }
                    for (int i9 = 0; i9 < childCount; i9++) {
                        MotionController mVar3 = this.f536A.get(getChildAt(i9));
                        MotionPaths oVar3 = mVar3.f22970e;
                        float f6 = oVar3.f22997e;
                        float f7 = oVar3.f22998f;
                        mVar3.f22977l = 1.0f / (1.0f - f2);
                        mVar3.f22976k = f2 - ((((f6 + f7) - f3) * f2) / (f4 - f3));
                    }
                }
                this.f542D = 0.0f;
                this.f552O = 0.0f;
                this.f556S = true;
                invalidate();
            }
        }
    }

    @Override // tencent.p458o0.NestedScrollingParent2
    /* renamed from: c */
    public void mo6549c(View view, View view2, int i, int i2) {
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x033c  */
    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void dispatchDraw(android.graphics.Canvas r29) {
        /*
            Method dump skipped, instructions count: 1157
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionLayout.dispatchDraw(android.graphics.Canvas):void");
    }

    public int[] getConstraintSetIds() {
        MotionScene pVar = this.f578r;
        if (pVar == null) {
            return null;
        }
        int size = pVar.f23013g.size();
        int[] iArr = new int[size];
        for (int i = 0; i < size; i++) {
            iArr[i] = pVar.f23013g.keyAt(i);
        }
        return iArr;
    }

    public int getCurrentState() {
        return this.f586v;
    }

    public ArrayList<MotionScene.C6002b> getDefinedTransitions() {
        MotionScene pVar = this.f578r;
        if (pVar == null) {
            return null;
        }
        return pVar.f23010d;
    }

    public DesignTool getDesignTool() {
        if (this.f565e0 == null) {
            this.f565e0 = new DesignTool(this);
        }
        return this.f565e0;
    }

    public int getEndState() {
        return this.f588w;
    }

    public long getNanoTime() {
        return System.nanoTime();
    }

    public float getProgress() {
        return this.f552O;
    }

    public int getStartState() {
        return this.f584u;
    }

    public float getTargetPosition() {
        return this.f554Q;
    }

    public Bundle getTransitionState() {
        if (this.f545F0 == null) {
            this.f545F0 = new C0094g();
        }
        C0094g gVar = this.f545F0;
        MotionLayout motionLayout = MotionLayout.this;
        gVar.f625d = motionLayout.f588w;
        gVar.f624c = motionLayout.f584u;
        gVar.f623b = motionLayout.getVelocity();
        gVar.f622a = MotionLayout.this.getProgress();
        C0094g gVar2 = this.f545F0;
        Objects.requireNonNull(gVar2);
        Bundle bundle = new Bundle();
        bundle.putFloat("motion.progress", gVar2.f622a);
        bundle.putFloat("motion.velocity", gVar2.f623b);
        bundle.putInt("motion.StartState", gVar2.f624c);
        bundle.putInt("motion.EndState", gVar2.f625d);
        return bundle;
    }

    public long getTransitionTimeMs() {
        MotionScene pVar = this.f578r;
        if (pVar != null) {
            this.f540C = pVar.m2005c() / 1000.0f;
        }
        return this.f540C * 1000.0f;
    }

    public float getVelocity() {
        return this.f582t;
    }

    @Override // tencent.p458o0.NestedScrollingParent2
    /* renamed from: i */
    public void mo6548i(View view, int i) {
        C6033u uVar;
        float f;
        MotionScene pVar = this.f578r;
        if (pVar != null) {
            float f2 = this.f569i0;
            float f3 = this.f572l0;
            float f4 = f2 / f3;
            float f5 = this.f570j0 / f3;
            MotionScene.C6002b bVar = pVar.f23009c;
            if (bVar != null && (uVar = bVar.f23036l) != null) {
                boolean z = false;
                uVar.f23081k = false;
                float progress = uVar.f23085o.getProgress();
                uVar.f23085o.m12418w(uVar.f23074d, progress, uVar.f23078h, uVar.f23077g, uVar.f23082l);
                float f6 = uVar.f23079i;
                float[] fArr = uVar.f23082l;
                float f7 = fArr[0];
                float f8 = uVar.f23080j;
                float f9 = fArr[1];
                float f10 = 0.0f;
                if (f6 != 0.0f) {
                    f = (f4 * f6) / fArr[0];
                } else {
                    f = (f5 * f8) / fArr[1];
                }
                if (!Float.isNaN(f)) {
                    progress += f / 3.0f;
                }
                if (progress != 0.0f) {
                    boolean z2 = progress != 1.0f;
                    int i2 = uVar.f23073c;
                    if (i2 != 3) {
                        z = true;
                    }
                    if (z && z2) {
                        MotionLayout motionLayout = uVar.f23085o;
                        if (progress >= 0.5d) {
                            f10 = 1.0f;
                        }
                        motionLayout.m12424D(i2, f10, f);
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return super.isAttachedToWindow();
    }

    @Override // tencent.p458o0.NestedScrollingParent2
    /* renamed from: j */
    public void mo6547j(View view, int i, int i2, int[] iArr, int i3) {
        MotionScene.C6002b bVar;
        boolean z;
        C6033u uVar;
        float f;
        float f2;
        C6033u uVar2;
        C6033u uVar3;
        int i4;
        MotionScene pVar = this.f578r;
        if (pVar != null && (bVar = pVar.f23009c) != null && (!bVar.f23039o)) {
            if (!z || (uVar3 = bVar.f23036l) == null || (i4 = uVar3.f23075e) == -1 || view.getId() == i4) {
                MotionScene pVar2 = this.f578r;
                if (pVar2 != null) {
                    MotionScene.C6002b bVar2 = pVar2.f23009c;
                    if ((bVar2 == null || (uVar2 = bVar2.f23036l) == null) ? false : uVar2.f23088r) {
                        float f3 = this.f542D;
                        if ((f3 == 1.0f || f3 == 0.0f) && view.canScrollVertically(-1)) {
                            return;
                        }
                    }
                }
                if (bVar.f23036l != null) {
                    C6033u uVar4 = this.f578r.f23009c.f23036l;
                    if ((uVar4.f23090t & 1) != 0) {
                        float f4 = i;
                        float f5 = i2;
                        uVar4.f23085o.m12418w(uVar4.f23074d, uVar4.f23085o.getProgress(), uVar4.f23078h, uVar4.f23077g, uVar4.f23082l);
                        float f6 = uVar4.f23079i;
                        if (f6 != 0.0f) {
                            float[] fArr = uVar4.f23082l;
                            if (fArr[0] == 0.0f) {
                                fArr[0] = 1.0E-7f;
                            }
                            f2 = (f4 * f6) / fArr[0];
                        } else {
                            float[] fArr2 = uVar4.f23082l;
                            if (fArr2[1] == 0.0f) {
                                fArr2[1] = 1.0E-7f;
                            }
                            f2 = (f5 * uVar4.f23080j) / fArr2[1];
                        }
                        float f7 = this.f552O;
                        if ((f7 <= 0.0f && f2 < 0.0f) || (f7 >= 1.0f && f2 > 0.0f)) {
                            view.setNestedScrollingEnabled(false);
                            view.post(new RunnableC0088a(this, view));
                            return;
                        }
                    }
                }
                float f8 = this.f542D;
                long nanoTime = getNanoTime();
                float f9 = i;
                this.f569i0 = f9;
                float f10 = i2;
                this.f570j0 = f10;
                this.f572l0 = (float) ((nanoTime - this.f571k0) * 1.0E-9d);
                this.f571k0 = nanoTime;
                MotionScene.C6002b bVar3 = this.f578r.f23009c;
                if (!(bVar3 == null || (uVar = bVar3.f23036l) == null)) {
                    float progress = uVar.f23085o.getProgress();
                    if (!uVar.f23081k) {
                        uVar.f23081k = true;
                        uVar.f23085o.setProgress(progress);
                    }
                    uVar.f23085o.m12418w(uVar.f23074d, progress, uVar.f23078h, uVar.f23077g, uVar.f23082l);
                    float f11 = uVar.f23079i;
                    float[] fArr3 = uVar.f23082l;
                    if (Math.abs((uVar.f23080j * fArr3[1]) + (f11 * fArr3[0])) < 0.01d) {
                        float[] fArr4 = uVar.f23082l;
                        fArr4[0] = 0.01f;
                        fArr4[1] = 0.01f;
                    }
                    float f12 = uVar.f23079i;
                    if (f12 != 0.0f) {
                        f = (f9 * f12) / uVar.f23082l[0];
                    } else {
                        f = (f10 * uVar.f23080j) / uVar.f23082l[1];
                    }
                    float max = Math.max(Math.min(progress + f, 1.0f), 0.0f);
                    if (max != uVar.f23085o.getProgress()) {
                        uVar.f23085o.setProgress(max);
                    }
                }
                if (f8 != this.f542D) {
                    iArr[0] = i;
                    iArr[1] = i2;
                }
                m12421t(false);
                if (iArr[0] != 0 || iArr[1] != 0) {
                    this.f568h0 = true;
                }
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    /* renamed from: l */
    public void mo12371l(int i) {
        this.f696k = null;
    }

    @Override // tencent.p458o0.NestedScrollingParent3
    /* renamed from: m */
    public void mo6544m(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        if (!(!this.f568h0 && i == 0 && i2 == 0)) {
            iArr[0] = iArr[0] + i3;
            iArr[1] = iArr[1] + i4;
        }
        this.f568h0 = false;
    }

    @Override // tencent.p458o0.NestedScrollingParent2
    /* renamed from: n */
    public void mo6546n(View view, int i, int i2, int i3, int i4, int i5) {
    }

    @Override // tencent.p458o0.NestedScrollingParent2
    /* renamed from: o */
    public boolean mo6545o(View view, View view2, int i, int i2) {
        MotionScene.C6002b bVar;
        C6033u uVar;
        MotionScene pVar = this.f578r;
        return (pVar == null || (bVar = pVar.f23009c) == null || (uVar = bVar.f23036l) == null || (uVar.f23090t & 2) != 0) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int i;
        boolean z;
        super.onAttachedToWindow();
        MotionScene pVar = this.f578r;
        if (!(pVar == null || (i = this.f586v) == -1)) {
            ConstraintSet b = pVar.m2006b(i);
            MotionScene pVar2 = this.f578r;
            int i2 = 0;
            while (true) {
                if (i2 < pVar2.f23013g.size()) {
                    int keyAt = pVar2.f23013g.keyAt(i2);
                    int size = pVar2.f23015i.size();
                    for (int i3 = pVar2.f23015i.get(keyAt); i3 > 0; i3 = pVar2.f23015i.get(i3)) {
                        if (i3 != keyAt) {
                            size--;
                            if (size >= 0) {
                            }
                        }
                        z = true;
                        break;
                    }
                    z = false;
                    if (z) {
                        Log.e("MotionScene", "Cannot be derived from yourself");
                        break;
                    } else {
                        pVar2.m1996l(keyAt);
                        i2++;
                    }
                } else {
                    for (int i4 = 0; i4 < pVar2.f23013g.size(); i4++) {
                        ConstraintSet valueAt = pVar2.f23013g.valueAt(i4);
                        Objects.requireNonNull(valueAt);
                        int childCount = getChildCount();
                        for (int i5 = 0; i5 < childCount; i5++) {
                            View childAt = getChildAt(i5);
                            ConstraintLayout.C0102a aVar = (ConstraintLayout.C0102a) childAt.getLayoutParams();
                            int id = childAt.getId();
                            if (!valueAt.f5157b || id != -1) {
                                if (!valueAt.f5158c.containsKey(Integer.valueOf(id))) {
                                    valueAt.f5158c.put(Integer.valueOf(id), new ConstraintSet.C0814a());
                                }
                                ConstraintSet.C0814a aVar2 = valueAt.f5158c.get(Integer.valueOf(id));
                                if (!aVar2.f5162d.f5194b) {
                                    aVar2.m9938b(id, aVar);
                                    if (childAt instanceof ConstraintHelper) {
                                        aVar2.f5162d.f5201e0 = ((ConstraintHelper) childAt).getReferencedIds();
                                        if (childAt instanceof androidx.constraintlayout.widget.Barrier) {
                                            androidx.constraintlayout.widget.Barrier barrier = (androidx.constraintlayout.widget.Barrier) childAt;
                                            ConstraintSet.C0815b bVar = aVar2.f5162d;
                                            bVar.f5211j0 = barrier.f678j.f25610F0;
                                            bVar.f5195b0 = barrier.getType();
                                            aVar2.f5162d.f5197c0 = barrier.getMargin();
                                        }
                                    }
                                    aVar2.f5162d.f5194b = true;
                                }
                                ConstraintSet.C0817d dVar = aVar2.f5160b;
                                if (!dVar.f5236a) {
                                    dVar.f5237b = childAt.getVisibility();
                                    aVar2.f5160b.f5239d = childAt.getAlpha();
                                    aVar2.f5160b.f5236a = true;
                                }
                                ConstraintSet.C0818e eVar = aVar2.f5163e;
                                if (!eVar.f5242a) {
                                    eVar.f5242a = true;
                                    eVar.f5243b = childAt.getRotation();
                                    aVar2.f5163e.f5244c = childAt.getRotationX();
                                    aVar2.f5163e.f5245d = childAt.getRotationY();
                                    aVar2.f5163e.f5246e = childAt.getScaleX();
                                    aVar2.f5163e.f5247f = childAt.getScaleY();
                                    float pivotX = childAt.getPivotX();
                                    float pivotY = childAt.getPivotY();
                                    if (!(pivotX == 0.0d && pivotY == 0.0d)) {
                                        ConstraintSet.C0818e eVar2 = aVar2.f5163e;
                                        eVar2.f5248g = pivotX;
                                        eVar2.f5249h = pivotY;
                                    }
                                    aVar2.f5163e.f5250i = childAt.getTranslationX();
                                    aVar2.f5163e.f5251j = childAt.getTranslationY();
                                    aVar2.f5163e.f5252k = childAt.getTranslationZ();
                                    ConstraintSet.C0818e eVar3 = aVar2.f5163e;
                                    if (eVar3.f5253l) {
                                        eVar3.f5254m = childAt.getElevation();
                                    }
                                }
                            } else {
                                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                            }
                        }
                    }
                }
            }
            if (b != null) {
                b.m9946c(this, true);
                setConstraintSet(null);
                requestLayout();
            }
            this.f584u = this.f586v;
        }
        m12415z();
        C0094g gVar = this.f545F0;
        if (gVar != null) {
            gVar.m12401a();
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        MotionScene.C6002b bVar;
        C6033u uVar;
        int i;
        RectF a;
        MotionScene pVar = this.f578r;
        if (pVar != null && this.f594z && (bVar = pVar.f23009c) != null && (!bVar.f23039o) && (uVar = bVar.f23036l) != null && ((motionEvent.getAction() != 0 || (a = uVar.m1981a(this, new RectF())) == null || a.contains(motionEvent.getX(), motionEvent.getY())) && (i = uVar.f23075e) != -1)) {
            View view = this.f550K0;
            if (view == null || view.getId() != i) {
                this.f550K0 = findViewById(i);
            }
            View view2 = this.f550K0;
            if (view2 != null) {
                this.f549J0.set(view2.getLeft(), this.f550K0.getTop(), this.f550K0.getRight(), this.f550K0.getBottom());
                if (this.f549J0.contains(motionEvent.getX(), motionEvent.getY()) && !m12417x(0.0f, 0.0f, this.f550K0, motionEvent)) {
                    return onTouchEvent(motionEvent);
                }
            }
        }
        return false;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.f544E0 = true;
        try {
            if (this.f578r == null) {
                super.onLayout(z, i, i2, i3, i4);
                return;
            }
            int i5 = i3 - i;
            int i6 = i4 - i2;
            if (!(this.f566f0 == i5 && this.f567g0 == i6)) {
                m12426B();
                m12421t(true);
            }
            this.f566f0 = i5;
            this.f567g0 = i6;
        } finally {
            this.f544E0 = false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x004e, code lost:
        if (((r6 == r3.f618e && r7 == r3.f619f) ? false : true) != false) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:87:? A[RETURN, SYNTHETIC] */
    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMeasure(int r18, int r19) {
        /*
            Method dump skipped, instructions count: 361
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionLayout.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i) {
        C6033u uVar;
        MotionScene pVar = this.f578r;
        if (pVar != null) {
            boolean k = m12372k();
            pVar.f23021o = k;
            MotionScene.C6002b bVar = pVar.f23009c;
            if (bVar != null && (uVar = bVar.f23036l) != null) {
                uVar.m1980b(k);
            }
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        MotionScene.C6002b bVar;
        AbstractC0092e eVar;
        C6033u uVar;
        char c;
        char c2;
        float f;
        int i;
        char c3;
        char c4;
        char c5;
        char c6;
        float f2;
        RectF rectF;
        View findViewById;
        MotionEvent motionEvent2;
        MotionScene.C6002b bVar2;
        int i2;
        C6033u uVar2;
        RectF a;
        MotionScene pVar = this.f578r;
        if (pVar == null || !this.f594z || !pVar.m1994n()) {
            return super.onTouchEvent(motionEvent);
        }
        MotionScene pVar2 = this.f578r;
        if (pVar2.f23009c != null && !(!bVar.f23039o)) {
            return super.onTouchEvent(motionEvent);
        }
        int currentState = getCurrentState();
        Objects.requireNonNull(pVar2);
        RectF rectF2 = new RectF();
        if (pVar2.f23020n == null) {
            Objects.requireNonNull(pVar2.f23007a);
            C0093f.f620b.f621a = VelocityTracker.obtain();
            pVar2.f23020n = C0093f.f620b;
        }
        VelocityTracker velocityTracker = ((C0093f) pVar2.f23020n).f621a;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        if (currentState != -1) {
            int action = motionEvent.getAction();
            if (action == 0) {
                pVar2.f23022p = motionEvent.getRawX();
                pVar2.f23023q = motionEvent.getRawY();
                pVar2.f23018l = motionEvent;
                C6033u uVar3 = pVar2.f23009c.f23036l;
                if (uVar3 == null) {
                    return true;
                }
                MotionLayout motionLayout = pVar2.f23007a;
                int i3 = uVar3.f23076f;
                if (i3 == -1 || (findViewById = motionLayout.findViewById(i3)) == null) {
                    rectF = null;
                } else {
                    rectF2.set(findViewById.getLeft(), findViewById.getTop(), findViewById.getRight(), findViewById.getBottom());
                    rectF = rectF2;
                }
                if (rectF == null || rectF.contains(pVar2.f23018l.getX(), pVar2.f23018l.getY())) {
                    RectF a2 = pVar2.f23009c.f23036l.m1981a(pVar2.f23007a, rectF2);
                    if (a2 == null || a2.contains(pVar2.f23018l.getX(), pVar2.f23018l.getY())) {
                        pVar2.f23019m = false;
                    } else {
                        pVar2.f23019m = true;
                    }
                    C6033u uVar4 = pVar2.f23009c.f23036l;
                    float f3 = pVar2.f23022p;
                    float f4 = pVar2.f23023q;
                    uVar4.f23083m = f3;
                    uVar4.f23084n = f4;
                    return true;
                }
                pVar2.f23018l = null;
                return true;
            } else if (action == 2) {
                float rawY = motionEvent.getRawY() - pVar2.f23023q;
                float rawX = motionEvent.getRawX() - pVar2.f23022p;
                if ((rawX == 0.0d && rawY == 0.0d) || (motionEvent2 = pVar2.f23018l) == null) {
                    return true;
                }
                if (currentState != -1) {
                    StateSet gVar = pVar2.f23008b;
                    if (gVar == null || (i2 = gVar.m9928a(currentState, -1, -1)) == -1) {
                        i2 = currentState;
                    }
                    ArrayList arrayList = new ArrayList();
                    Iterator<MotionScene.C6002b> it = pVar2.f23010d.iterator();
                    while (it.hasNext()) {
                        MotionScene.C6002b next = it.next();
                        if (next.f23028d == i2 || next.f23027c == i2) {
                            arrayList.add(next);
                        }
                    }
                    RectF rectF3 = new RectF();
                    Iterator it2 = arrayList.iterator();
                    float f5 = 0.0f;
                    bVar2 = null;
                    while (it2.hasNext()) {
                        MotionScene.C6002b bVar3 = (MotionScene.C6002b) it2.next();
                        if (!bVar3.f23039o && (uVar2 = bVar3.f23036l) != null) {
                            uVar2.m1980b(pVar2.f23021o);
                            RectF a3 = bVar3.f23036l.m1981a(pVar2.f23007a, rectF3);
                            if ((a3 == null || a3.contains(motionEvent2.getX(), motionEvent2.getY())) && ((a = bVar3.f23036l.m1981a(pVar2.f23007a, rectF3)) == null || a.contains(motionEvent2.getX(), motionEvent2.getY()))) {
                                C6033u uVar5 = bVar3.f23036l;
                                float f6 = ((uVar5.f23080j * rawY) + (uVar5.f23079i * rawX)) * (bVar3.f23027c == currentState ? -1.0f : 1.1f);
                                if (f6 > f5) {
                                    f5 = f6;
                                    bVar2 = bVar3;
                                }
                            }
                        }
                    }
                } else {
                    bVar2 = pVar2.f23009c;
                }
                if (bVar2 != null) {
                    setTransition(bVar2);
                    RectF a4 = pVar2.f23009c.f23036l.m1981a(pVar2.f23007a, rectF2);
                    pVar2.f23019m = a4 != null && !a4.contains(pVar2.f23018l.getX(), pVar2.f23018l.getY());
                    C6033u uVar6 = pVar2.f23009c.f23036l;
                    float f7 = pVar2.f23022p;
                    float f8 = pVar2.f23023q;
                    uVar6.f23083m = f7;
                    uVar6.f23084n = f8;
                    uVar6.f23081k = false;
                }
            }
        }
        MotionScene.C6002b bVar4 = pVar2.f23009c;
        if (!(bVar4 == null || (uVar = bVar4.f23036l) == null || pVar2.f23019m)) {
            AbstractC0092e eVar2 = pVar2.f23020n;
            EnumC0096i iVar = EnumC0096i.FINISHED;
            C0093f fVar = (C0093f) eVar2;
            VelocityTracker velocityTracker2 = fVar.f621a;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(motionEvent);
            }
            int action2 = motionEvent.getAction();
            if (action2 == 0) {
                uVar.f23083m = motionEvent.getRawX();
                uVar.f23084n = motionEvent.getRawY();
                uVar.f23081k = false;
            } else if (action2 == 1) {
                uVar.f23081k = false;
                fVar.f621a.computeCurrentVelocity(IjkMediaCodecInfo.RANK_MAX);
                float xVelocity = fVar.f621a.getXVelocity();
                float yVelocity = fVar.f621a.getYVelocity();
                float progress = uVar.f23085o.getProgress();
                int i4 = uVar.f23074d;
                if (i4 != -1) {
                    uVar.f23085o.m12418w(i4, progress, uVar.f23078h, uVar.f23077g, uVar.f23082l);
                    c2 = 0;
                    c = 1;
                } else {
                    float min = Math.min(uVar.f23085o.getWidth(), uVar.f23085o.getHeight());
                    float[] fArr = uVar.f23082l;
                    c = 1;
                    fArr[1] = uVar.f23080j * min;
                    c2 = 0;
                    fArr[0] = min * uVar.f23079i;
                }
                float f9 = uVar.f23079i;
                float[] fArr2 = uVar.f23082l;
                float f10 = fArr2[c2];
                float f11 = fArr2[c];
                if (f9 != 0.0f) {
                    f = xVelocity / fArr2[c2];
                } else {
                    f = yVelocity / fArr2[c];
                }
                float f12 = !Float.isNaN(f) ? (f / 3.0f) + progress : progress;
                if (f12 != 0.0f && f12 != 1.0f && (i = uVar.f23073c) != 3) {
                    uVar.f23085o.m12424D(i, ((double) f12) < 0.5d ? 0.0f : 1.0f, f);
                    if (0.0f >= progress || 1.0f <= progress) {
                        uVar.f23085o.setState(iVar);
                    }
                } else if (0.0f >= f12 || 1.0f <= f12) {
                    uVar.f23085o.setState(iVar);
                }
            } else if (action2 == 2) {
                float rawY2 = motionEvent.getRawY() - uVar.f23084n;
                float rawX2 = motionEvent.getRawX() - uVar.f23083m;
                if (Math.abs((uVar.f23080j * rawY2) + (uVar.f23079i * rawX2)) > uVar.f23091u || uVar.f23081k) {
                    float progress2 = uVar.f23085o.getProgress();
                    if (!uVar.f23081k) {
                        uVar.f23081k = true;
                        uVar.f23085o.setProgress(progress2);
                    }
                    int i5 = uVar.f23074d;
                    if (i5 != -1) {
                        uVar.f23085o.m12418w(i5, progress2, uVar.f23078h, uVar.f23077g, uVar.f23082l);
                        c4 = 0;
                        c3 = 1;
                    } else {
                        float min2 = Math.min(uVar.f23085o.getWidth(), uVar.f23085o.getHeight());
                        float[] fArr3 = uVar.f23082l;
                        c3 = 1;
                        fArr3[1] = uVar.f23080j * min2;
                        c4 = 0;
                        fArr3[0] = min2 * uVar.f23079i;
                    }
                    float f13 = uVar.f23079i;
                    float[] fArr4 = uVar.f23082l;
                    if (Math.abs(((uVar.f23080j * fArr4[c3]) + (f13 * fArr4[c4])) * uVar.f23089s) < 0.01d) {
                        float[] fArr5 = uVar.f23082l;
                        c6 = 0;
                        fArr5[0] = 0.01f;
                        c5 = 1;
                        fArr5[1] = 0.01f;
                    } else {
                        c6 = 0;
                        c5 = 1;
                    }
                    if (uVar.f23079i != 0.0f) {
                        f2 = rawX2 / uVar.f23082l[c6];
                    } else {
                        f2 = rawY2 / uVar.f23082l[c5];
                    }
                    float max = Math.max(Math.min(progress2 + f2, 1.0f), 0.0f);
                    if (max != uVar.f23085o.getProgress()) {
                        uVar.f23085o.setProgress(max);
                        fVar.f621a.computeCurrentVelocity(IjkMediaCodecInfo.RANK_MAX);
                        uVar.f23085o.f582t = uVar.f23079i != 0.0f ? fVar.f621a.getXVelocity() / uVar.f23082l[0] : fVar.f621a.getYVelocity() / uVar.f23082l[1];
                    } else {
                        uVar.f23085o.f582t = 0.0f;
                    }
                    uVar.f23083m = motionEvent.getRawX();
                    uVar.f23084n = motionEvent.getRawY();
                }
            }
        }
        pVar2.f23022p = motionEvent.getRawX();
        pVar2.f23023q = motionEvent.getRawY();
        if (motionEvent.getAction() != 1 || (eVar = pVar2.f23020n) == null) {
            return true;
        }
        C0093f fVar2 = (C0093f) eVar;
        fVar2.f621a.recycle();
        fVar2.f621a = null;
        pVar2.f23020n = null;
        int i6 = this.f586v;
        if (i6 == -1) {
            return true;
        }
        pVar2.m2007a(this, i6);
        return true;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        if (view instanceof MotionHelper) {
            MotionHelper motionHelper = (MotionHelper) view;
            if (this.f576p0 == null) {
                this.f576p0 = new ArrayList<>();
            }
            this.f576p0.add(motionHelper);
            if (motionHelper.f531h) {
                if (this.f574n0 == null) {
                    this.f574n0 = new ArrayList<>();
                }
                this.f574n0.add(motionHelper);
            }
            if (motionHelper.f532i) {
                if (this.f575o0 == null) {
                    this.f575o0 = new ArrayList<>();
                }
                this.f575o0.add(motionHelper);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        ArrayList<MotionHelper> arrayList = this.f574n0;
        if (arrayList != null) {
            arrayList.remove(view);
        }
        ArrayList<MotionHelper> arrayList2 = this.f575o0;
        if (arrayList2 != null) {
            arrayList2.remove(view);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View, android.view.ViewParent
    public void requestLayout() {
        MotionScene pVar;
        MotionScene.C6002b bVar;
        if (this.f587v0 || this.f586v != -1 || (pVar = this.f578r) == null || (bVar = pVar.f23009c) == null || bVar.f23041q != 0) {
            super.requestLayout();
        }
    }

    /* renamed from: s */
    public void m12422s(float f) {
        MotionScene pVar = this.f578r;
        if (pVar != null) {
            float f2 = this.f552O;
            float f3 = this.f542D;
            if (f2 != f3 && this.f555R) {
                this.f552O = f3;
            }
            float f4 = this.f552O;
            if (f4 != f) {
                this.f562b0 = false;
                this.f554Q = f;
                this.f540C = pVar.m2005c() / 1000.0f;
                setProgress(this.f554Q);
                this.f580s = this.f578r.m2002f();
                this.f555R = false;
                this.f538B = getNanoTime();
                this.f556S = true;
                this.f542D = f4;
                this.f552O = f4;
                invalidate();
            }
        }
    }

    public void setDebugMode(int i) {
        this.f560W = i;
        invalidate();
    }

    public void setInteractionEnabled(boolean z) {
        this.f594z = z;
    }

    public void setInterpolatedProgress(float f) {
        if (this.f578r != null) {
            setState(EnumC0096i.MOVING);
            Interpolator f2 = this.f578r.m2002f();
            if (f2 != null) {
                setProgress(f2.getInterpolation(f));
                return;
            }
        }
        setProgress(f);
    }

    public void setOnHide(float f) {
        ArrayList<MotionHelper> arrayList = this.f575o0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.f575o0.get(i).setProgress(f);
            }
        }
    }

    public void setOnShow(float f) {
        ArrayList<MotionHelper> arrayList = this.f574n0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.f574n0.get(i).setProgress(f);
            }
        }
    }

    public void setProgress(float f) {
        EnumC0096i iVar = EnumC0096i.FINISHED;
        if (!isAttachedToWindow()) {
            if (this.f545F0 == null) {
                this.f545F0 = new C0094g();
            }
            this.f545F0.f622a = f;
            return;
        }
        if (f <= 0.0f) {
            this.f586v = this.f584u;
            if (this.f552O == 0.0f) {
                setState(iVar);
            }
        } else if (f >= 1.0f) {
            this.f586v = this.f588w;
            if (this.f552O == 1.0f) {
                setState(iVar);
            }
        } else {
            this.f586v = -1;
            setState(EnumC0096i.MOVING);
        }
        if (this.f578r != null) {
            this.f555R = true;
            this.f554Q = f;
            this.f542D = f;
            this.f553P = -1L;
            this.f538B = -1L;
            this.f580s = null;
            this.f556S = true;
            invalidate();
        }
    }

    public void setScene(MotionScene pVar) {
        C6033u uVar;
        this.f578r = pVar;
        boolean k = m12372k();
        pVar.f23021o = k;
        MotionScene.C6002b bVar = pVar.f23009c;
        if (!(bVar == null || (uVar = bVar.f23036l) == null)) {
            uVar.m1980b(k);
        }
        m12426B();
    }

    public void setState(EnumC0096i iVar) {
        EnumC0096i iVar2 = EnumC0096i.FINISHED;
        if (iVar != iVar2 || this.f586v != -1) {
            EnumC0096i iVar3 = this.f546G0;
            this.f546G0 = iVar;
            EnumC0096i iVar4 = EnumC0096i.MOVING;
            if (iVar3 == iVar4 && iVar == iVar4) {
                m12420u();
            }
            int ordinal = iVar3.ordinal();
            if (ordinal == 0 || ordinal == 1) {
                if (iVar == iVar4) {
                    m12420u();
                }
                if (iVar == iVar2) {
                    m12419v();
                }
            } else if (ordinal == 2 && iVar == iVar2) {
                m12419v();
            }
        }
    }

    public void setTransition(int i) {
        MotionScene.C6002b bVar;
        MotionScene pVar = this.f578r;
        if (pVar != null) {
            Iterator<MotionScene.C6002b> it = pVar.f23010d.iterator();
            while (true) {
                if (!it.hasNext()) {
                    bVar = null;
                    break;
                }
                bVar = it.next();
                if (bVar.f23025a == i) {
                    break;
                }
            }
            this.f584u = bVar.f23028d;
            this.f588w = bVar.f23027c;
            if (!isAttachedToWindow()) {
                if (this.f545F0 == null) {
                    this.f545F0 = new C0094g();
                }
                C0094g gVar = this.f545F0;
                gVar.f624c = this.f584u;
                gVar.f625d = this.f588w;
                return;
            }
            float f = Float.NaN;
            int i2 = this.f586v;
            if (i2 == this.f584u) {
                f = 0.0f;
            } else if (i2 == this.f588w) {
                f = 1.0f;
            }
            MotionScene pVar2 = this.f578r;
            pVar2.f23009c = bVar;
            C6033u uVar = bVar.f23036l;
            if (uVar != null) {
                uVar.m1980b(pVar2.f23021o);
            }
            this.f547H0.m12404d(this.f578r.m2006b(this.f584u), this.f578r.m2006b(this.f588w));
            m12426B();
            this.f552O = Float.isNaN(f) ? 0.0f : f;
            if (Float.isNaN(f)) {
                Log.v("MotionLayout", C5249a.m3673b() + " transitionToStart ");
                m12422s(0.0f);
                return;
            }
            setProgress(f);
        }
    }

    public void setTransitionDuration(int i) {
        MotionScene pVar = this.f578r;
        if (pVar == null) {
            Log.e("MotionLayout", "MotionScene not defined");
            return;
        }
        MotionScene.C6002b bVar = pVar.f23009c;
        if (bVar != null) {
            bVar.f23032h = i;
        } else {
            pVar.f23016j = i;
        }
    }

    public void setTransitionListener(AbstractC0095h hVar) {
        this.f557T = hVar;
    }

    public void setTransitionState(Bundle bundle) {
        if (this.f545F0 == null) {
            this.f545F0 = new C0094g();
        }
        C0094g gVar = this.f545F0;
        Objects.requireNonNull(gVar);
        gVar.f622a = bundle.getFloat("motion.progress");
        gVar.f623b = bundle.getFloat("motion.velocity");
        gVar.f624c = bundle.getInt("motion.StartState");
        gVar.f625d = bundle.getInt("motion.EndState");
        if (isAttachedToWindow()) {
            this.f545F0.m12401a();
        }
    }

    /* renamed from: t */
    public void m12421t(boolean z) {
        float f;
        boolean z2;
        int i;
        float f2;
        EnumC0096i iVar = EnumC0096i.FINISHED;
        if (this.f553P == -1) {
            this.f553P = getNanoTime();
        }
        float f3 = this.f552O;
        if (f3 > 0.0f && f3 < 1.0f) {
            this.f586v = -1;
        }
        boolean z3 = true;
        boolean z4 = false;
        if (this.f573m0 || (this.f556S && (z || this.f554Q != f3))) {
            float signum = Math.signum(this.f554Q - f3);
            long nanoTime = getNanoTime();
            Interpolator interpolator = this.f580s;
            if (!(interpolator instanceof MotionInterpolator)) {
                f = ((((float) (nanoTime - this.f553P)) * signum) * 1.0E-9f) / this.f540C;
                this.f582t = f;
            } else {
                f = 0.0f;
            }
            float f4 = this.f552O + f;
            if (this.f555R) {
                f4 = this.f554Q;
            }
            int i2 = (signum > 0.0f ? 1 : (signum == 0.0f ? 0 : -1));
            if ((i2 <= 0 || f4 < this.f554Q) && (signum > 0.0f || f4 > this.f554Q)) {
                z2 = false;
            } else {
                f4 = this.f554Q;
                this.f556S = false;
                z2 = true;
            }
            this.f552O = f4;
            this.f542D = f4;
            this.f553P = nanoTime;
            if (interpolator != null && !z2) {
                if (this.f562b0) {
                    f2 = interpolator.getInterpolation(((float) (nanoTime - this.f538B)) * 1.0E-9f);
                    this.f552O = f2;
                    this.f553P = nanoTime;
                    Interpolator interpolator2 = this.f580s;
                    if (interpolator2 instanceof MotionInterpolator) {
                        float a = ((MotionInterpolator) interpolator2).mo2013a();
                        this.f582t = a;
                        if (Math.abs(a) * this.f540C <= 1.0E-5f) {
                            this.f556S = false;
                        }
                        if (a > 0.0f && f2 >= 1.0f) {
                            this.f552O = 1.0f;
                            this.f556S = false;
                            f2 = 1.0f;
                        }
                        if (a < 0.0f && f2 <= 0.0f) {
                            this.f552O = 0.0f;
                            this.f556S = false;
                            f4 = 0.0f;
                        }
                    }
                } else {
                    f2 = interpolator.getInterpolation(f4);
                    Interpolator interpolator3 = this.f580s;
                    if (interpolator3 instanceof MotionInterpolator) {
                        this.f582t = ((MotionInterpolator) interpolator3).mo2013a();
                    } else {
                        this.f582t = ((interpolator3.getInterpolation(f4 + f) - f2) * signum) / f;
                    }
                }
                f4 = f2;
            }
            if (Math.abs(this.f582t) > 1.0E-5f) {
                setState(EnumC0096i.MOVING);
            }
            if ((i2 > 0 && f4 >= this.f554Q) || (signum <= 0.0f && f4 <= this.f554Q)) {
                f4 = this.f554Q;
                this.f556S = false;
            }
            int i3 = (f4 > 1.0f ? 1 : (f4 == 1.0f ? 0 : -1));
            if (i3 >= 0 || f4 <= 0.0f) {
                this.f556S = false;
                setState(iVar);
            }
            int childCount = getChildCount();
            this.f573m0 = false;
            long nanoTime2 = getNanoTime();
            this.f541C0 = f4;
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = getChildAt(i4);
                MotionController mVar = this.f536A.get(childAt);
                if (mVar != null) {
                    this.f573m0 = mVar.m2016c(childAt, f4, nanoTime2, this.f543D0) | this.f573m0;
                }
            }
            boolean z5 = (i2 > 0 && f4 >= this.f554Q) || (signum <= 0.0f && f4 <= this.f554Q);
            if (!this.f573m0 && !this.f556S && z5) {
                setState(iVar);
            }
            if (this.f587v0) {
                requestLayout();
            }
            this.f573m0 = (!z5) | this.f573m0;
            if (f4 > 0.0f || (i = this.f584u) == -1 || this.f586v == i) {
                z4 = false;
            } else {
                this.f586v = i;
                this.f578r.m2006b(i).m9948a(this);
                setState(iVar);
                z4 = true;
            }
            if (f4 >= 1.0d) {
                int i5 = this.f586v;
                int i6 = this.f588w;
                if (i5 != i6) {
                    this.f586v = i6;
                    this.f578r.m2006b(i6).m9948a(this);
                    setState(iVar);
                    z4 = true;
                }
            }
            if (this.f573m0 || this.f556S) {
                invalidate();
            } else if ((i2 > 0 && i3 == 0) || (signum < 0.0f && f4 == 0.0f)) {
                setState(iVar);
            }
            if ((!this.f573m0 && this.f556S && i2 > 0 && i3 == 0) || (signum < 0.0f && f4 == 0.0f)) {
                m12415z();
            }
        }
        float f5 = this.f552O;
        if (f5 >= 1.0f) {
            int i7 = this.f586v;
            int i8 = this.f588w;
            if (i7 == i8) {
                z3 = z4;
            }
            this.f586v = i8;
        } else {
            if (f5 <= 0.0f) {
                int i9 = this.f586v;
                int i10 = this.f584u;
                if (i9 == i10) {
                    z3 = z4;
                }
                this.f586v = i10;
            }
            this.f548I0 |= z4;
            if (z4 && !this.f544E0) {
                requestLayout();
            }
            this.f542D = this.f552O;
        }
        z4 = z3;
        this.f548I0 |= z4;
        if (z4) {
            requestLayout();
        }
        this.f542D = this.f552O;
    }

    @Override // android.view.View
    public String toString() {
        Context context = getContext();
        return C5249a.m3672c(context, this.f584u) + "->" + C5249a.m3672c(context, this.f588w) + " (pos:" + this.f552O + " Dpos/Dt:" + this.f582t;
    }

    /* renamed from: u */
    public final void m12420u() {
        ArrayList<AbstractC0095h> arrayList;
        if ((this.f557T != null || ((arrayList = this.f576p0) != null && !arrayList.isEmpty())) && this.f585u0 != this.f542D) {
            if (this.f583t0 != -1) {
                AbstractC0095h hVar = this.f557T;
                if (hVar != null) {
                    hVar.mo12399b(this, this.f584u, this.f588w);
                }
                ArrayList<AbstractC0095h> arrayList2 = this.f576p0;
                if (arrayList2 != null) {
                    Iterator<AbstractC0095h> it = arrayList2.iterator();
                    while (it.hasNext()) {
                        it.next().mo12399b(this, this.f584u, this.f588w);
                    }
                }
            }
            this.f583t0 = -1;
            float f = this.f542D;
            this.f585u0 = f;
            AbstractC0095h hVar2 = this.f557T;
            if (hVar2 != null) {
                hVar2.mo12400a(this, this.f584u, this.f588w, f);
            }
            ArrayList<AbstractC0095h> arrayList3 = this.f576p0;
            if (arrayList3 != null) {
                Iterator<AbstractC0095h> it2 = arrayList3.iterator();
                while (it2.hasNext()) {
                    it2.next().mo12400a(this, this.f584u, this.f588w, this.f542D);
                }
            }
        }
    }

    /* renamed from: v */
    public void m12419v() {
        int i;
        ArrayList<Integer> arrayList;
        ArrayList<AbstractC0095h> arrayList2;
        if ((this.f557T != null || ((arrayList2 = this.f576p0) != null && !arrayList2.isEmpty())) && this.f583t0 == -1) {
            this.f583t0 = this.f586v;
            if (!this.f551L0.isEmpty()) {
                i = this.f551L0.get(arrayList.size() - 1).intValue();
            } else {
                i = -1;
            }
            int i2 = this.f586v;
            if (!(i == i2 || i2 == -1)) {
                this.f551L0.add(Integer.valueOf(i2));
            }
        }
        m12427A();
    }

    /* renamed from: w */
    public void m12418w(int i, float f, float f2, float f3, float[] fArr) {
        String str;
        HashMap<View, MotionController> hashMap = this.f536A;
        View view = this.f686a.get(i);
        MotionController mVar = hashMap.get(view);
        if (mVar != null) {
            mVar.m2017b(f, f2, f3, fArr);
            float y = view.getY();
            this.f558U = f;
            this.f559V = y;
            return;
        }
        if (view == null) {
            str = outline.m3595w("", i);
        } else {
            str = view.getContext().getResources().getResourceName(i);
        }
        Log.w("MotionLayout", "WARNING could not find view id " + str);
    }

    /* renamed from: x */
    public final boolean m12417x(float f, float f2, View view, MotionEvent motionEvent) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                if (m12417x(view.getLeft() + f, view.getTop() + f2, viewGroup.getChildAt(i), motionEvent)) {
                    return true;
                }
            }
        }
        this.f549J0.set(view.getLeft() + f, view.getTop() + f2, f + view.getRight(), f2 + view.getBottom());
        if (motionEvent.getAction() == 0) {
            if (this.f549J0.contains(motionEvent.getX(), motionEvent.getY()) && view.onTouchEvent(motionEvent)) {
                return true;
            }
        } else if (view.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    /* renamed from: y */
    public final void m12416y(AttributeSet attributeSet) {
        MotionScene pVar;
        String str;
        f535M0 = isInEditMode();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0820f.f5270p);
            int indexCount = obtainStyledAttributes.getIndexCount();
            boolean z = true;
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                int i2 = 2;
                if (index == 2) {
                    this.f578r = new MotionScene(getContext(), this, obtainStyledAttributes.getResourceId(index, -1));
                } else if (index == 1) {
                    this.f586v = obtainStyledAttributes.getResourceId(index, -1);
                } else if (index == 4) {
                    this.f554Q = obtainStyledAttributes.getFloat(index, 0.0f);
                    this.f556S = true;
                } else if (index == 0) {
                    z = obtainStyledAttributes.getBoolean(index, z);
                } else if (index == 5) {
                    if (this.f560W == 0) {
                        if (!obtainStyledAttributes.getBoolean(index, false)) {
                            i2 = 0;
                        }
                        this.f560W = i2;
                    }
                } else if (index == 3) {
                    this.f560W = obtainStyledAttributes.getInt(index, 0);
                }
            }
            obtainStyledAttributes.recycle();
            if (this.f578r == null) {
                Log.e("MotionLayout", "WARNING NO app:layoutDescription tag");
            }
            if (!z) {
                this.f578r = null;
            }
        }
        if (this.f560W != 0) {
            MotionScene pVar2 = this.f578r;
            if (pVar2 == null) {
                Log.e("MotionLayout", "CHECK: motion scene not set! set \"app:layoutDescription=\"@xml/file\"");
            } else {
                int i3 = pVar2.m1999i();
                MotionScene pVar3 = this.f578r;
                ConstraintSet b = pVar3.m2006b(pVar3.m1999i());
                String c = C5249a.m3672c(getContext(), i3);
                int childCount = getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = getChildAt(i4);
                    int id = childAt.getId();
                    if (id == -1) {
                        StringBuilder W = outline.m3643W("CHECK: ", c, " ALL VIEWS SHOULD HAVE ID's ");
                        W.append(childAt.getClass().getName());
                        W.append(" does not!");
                        Log.w("MotionLayout", W.toString());
                    }
                    if ((b.f5158c.containsKey(Integer.valueOf(id)) ? b.f5158c.get(Integer.valueOf(id)) : null) == null) {
                        StringBuilder W2 = outline.m3643W("CHECK: ", c, " NO CONSTRAINTS for ");
                        W2.append(C5249a.m3671d(childAt));
                        Log.w("MotionLayout", W2.toString());
                    }
                }
                Integer[] numArr = (Integer[]) b.f5158c.keySet().toArray(new Integer[0]);
                int length = numArr.length;
                int[] iArr = new int[length];
                for (int i5 = 0; i5 < length; i5++) {
                    iArr[i5] = numArr[i5].intValue();
                }
                for (int i6 = 0; i6 < length; i6++) {
                    int i7 = iArr[i6];
                    String c2 = C5249a.m3672c(getContext(), i7);
                    if (findViewById(iArr[i6]) == null) {
                        Log.w("MotionLayout", "CHECK: " + c + " NO View matches id " + c2);
                    }
                    if (b.m9942g(i7).f5162d.f5198d == -1) {
                        Log.w("MotionLayout", "CHECK: " + c + "(" + c2 + ") no LAYOUT_HEIGHT");
                    }
                    if (b.m9942g(i7).f5162d.f5196c == -1) {
                        Log.w("MotionLayout", "CHECK: " + c + "(" + c2 + ") no LAYOUT_HEIGHT");
                    }
                }
                SparseIntArray sparseIntArray = new SparseIntArray();
                SparseIntArray sparseIntArray2 = new SparseIntArray();
                Iterator<MotionScene.C6002b> it = this.f578r.f23010d.iterator();
                while (it.hasNext()) {
                    MotionScene.C6002b next = it.next();
                    if (next == this.f578r.f23009c) {
                        Log.v("MotionLayout", "CHECK: CURRENT");
                    }
                    StringBuilder T = outline.m3646T("CHECK: transition = ");
                    Context context = getContext();
                    String resourceEntryName = next.f23028d == -1 ? "null" : context.getResources().getResourceEntryName(next.f23028d);
                    if (next.f23027c == -1) {
                        str = outline.m3662D(resourceEntryName, " -> null");
                    } else {
                        StringBuilder V = outline.m3644V(resourceEntryName, " -> ");
                        V.append(context.getResources().getResourceEntryName(next.f23027c));
                        str = V.toString();
                    }
                    T.append(str);
                    Log.v("MotionLayout", T.toString());
                    Log.v("MotionLayout", "CHECK: transition.setDuration = " + next.f23032h);
                    if (next.f23028d == next.f23027c) {
                        Log.e("MotionLayout", "CHECK: start and end constraint set should not be the same!");
                    }
                    int i8 = next.f23028d;
                    int i9 = next.f23027c;
                    String c3 = C5249a.m3672c(getContext(), i8);
                    String c4 = C5249a.m3672c(getContext(), i9);
                    if (sparseIntArray.get(i8) == i9) {
                        Log.e("MotionLayout", "CHECK: two transitions with the same start and end " + c3 + "->" + c4);
                    }
                    if (sparseIntArray2.get(i9) == i8) {
                        Log.e("MotionLayout", "CHECK: you can't have reverse transitions" + c3 + "->" + c4);
                    }
                    sparseIntArray.put(i8, i9);
                    sparseIntArray2.put(i9, i8);
                    if (this.f578r.m2006b(i8) == null) {
                        Log.e("MotionLayout", " no such constraintSetStart " + c3);
                    }
                    if (this.f578r.m2006b(i9) == null) {
                        Log.e("MotionLayout", " no such constraintSetEnd " + c3);
                    }
                }
            }
        }
        if (this.f586v == -1 && (pVar = this.f578r) != null) {
            this.f586v = pVar.m1999i();
            this.f584u = this.f578r.m1999i();
            this.f588w = this.f578r.m2004d();
        }
    }

    /* renamed from: z */
    public final void m12415z() {
        MotionScene.C6002b bVar;
        C6033u uVar;
        View view;
        MotionScene pVar = this.f578r;
        if (pVar != null) {
            if (pVar.m2007a(this, this.f586v)) {
                requestLayout();
                return;
            }
            int i = this.f586v;
            if (i != -1) {
                MotionScene pVar2 = this.f578r;
                Iterator<MotionScene.C6002b> it = pVar2.f23010d.iterator();
                while (it.hasNext()) {
                    MotionScene.C6002b next = it.next();
                    if (next.f23037m.size() > 0) {
                        Iterator<MotionScene.C6002b.View$OnClickListenerC6003a> it2 = next.f23037m.iterator();
                        while (it2.hasNext()) {
                            it2.next().m1992b(this);
                        }
                    }
                }
                Iterator<MotionScene.C6002b> it3 = pVar2.f23012f.iterator();
                while (it3.hasNext()) {
                    MotionScene.C6002b next2 = it3.next();
                    if (next2.f23037m.size() > 0) {
                        Iterator<MotionScene.C6002b.View$OnClickListenerC6003a> it4 = next2.f23037m.iterator();
                        while (it4.hasNext()) {
                            it4.next().m1992b(this);
                        }
                    }
                }
                Iterator<MotionScene.C6002b> it5 = pVar2.f23010d.iterator();
                while (it5.hasNext()) {
                    MotionScene.C6002b next3 = it5.next();
                    if (next3.f23037m.size() > 0) {
                        Iterator<MotionScene.C6002b.View$OnClickListenerC6003a> it6 = next3.f23037m.iterator();
                        while (it6.hasNext()) {
                            it6.next().m1993a(this, i, next3);
                        }
                    }
                }
                Iterator<MotionScene.C6002b> it7 = pVar2.f23012f.iterator();
                while (it7.hasNext()) {
                    MotionScene.C6002b next4 = it7.next();
                    if (next4.f23037m.size() > 0) {
                        Iterator<MotionScene.C6002b.View$OnClickListenerC6003a> it8 = next4.f23037m.iterator();
                        while (it8.hasNext()) {
                            it8.next().m1993a(this, i, next4);
                        }
                    }
                }
            }
            if (this.f578r.m1994n() && (bVar = this.f578r.f23009c) != null && (uVar = bVar.f23036l) != null) {
                int i2 = uVar.f23074d;
                if (i2 != -1) {
                    view = uVar.f23085o.findViewById(i2);
                    if (view == null) {
                        StringBuilder T = outline.m3646T("cannot find TouchAnchorId @id/");
                        T.append(C5249a.m3672c(uVar.f23085o.getContext(), uVar.f23074d));
                        Log.e("TouchResponse", T.toString());
                    }
                } else {
                    view = null;
                }
                if (view instanceof NestedScrollView) {
                    NestedScrollView nestedScrollView = (NestedScrollView) view;
                    nestedScrollView.setOnTouchListener(new TouchResponse(uVar));
                    nestedScrollView.setOnScrollChangeListener(new C6032t(uVar));
                }
            }
        }
    }

    public void setTransition(MotionScene.C6002b bVar) {
        C6033u uVar;
        MotionScene pVar = this.f578r;
        pVar.f23009c = bVar;
        if (!(bVar == null || (uVar = bVar.f23036l) == null)) {
            uVar.m1980b(pVar.f23021o);
        }
        setState(EnumC0096i.SETUP);
        if (this.f586v == this.f578r.m2004d()) {
            this.f552O = 1.0f;
            this.f542D = 1.0f;
            this.f554Q = 1.0f;
        } else {
            this.f552O = 0.0f;
            this.f542D = 0.0f;
            this.f554Q = 0.0f;
        }
        boolean z = true;
        if ((bVar.f23042r & 1) == 0) {
            z = false;
        }
        this.f553P = z ? -1L : getNanoTime();
        int i = this.f578r.m1999i();
        int d = this.f578r.m2004d();
        if (i != this.f584u || d != this.f588w) {
            this.f584u = i;
            this.f588w = d;
            this.f578r.m1995m(i, d);
            this.f547H0.m12404d(this.f578r.m2006b(this.f584u), this.f578r.m2006b(this.f588w));
            C0091d dVar = this.f547H0;
            int i2 = this.f584u;
            int i3 = this.f588w;
            dVar.f618e = i2;
            dVar.f619f = i3;
            dVar.m12403e();
            m12426B();
        }
    }

    public MotionLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m12416y(attributeSet);
    }

    public MotionLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m12416y(attributeSet);
    }
}
