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
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.motion.widget.s;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.k;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Constraints;
import androidx.constraintlayout.widget.R;
import androidx.core.view.ViewCompat;
import androidx.core.view.v;
import androidx.exifinterface.media.ExifInterface;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes.dex */
public class MotionLayout extends ConstraintLayout implements v {
    public static final int h2 = 0;
    public static final int i2 = 1;
    public static final int j2 = 2;
    public static final int k2 = 3;
    public static final int l2 = 4;
    public static final int m2 = 5;
    static final String n2 = "MotionLayout";
    private static final boolean o2 = false;
    public static boolean p2 = false;
    public static final int q2 = 0;
    public static final int r2 = 1;
    public static final int s2 = 2;
    static final int t2 = 50;
    public static final int u2 = 0;
    public static final int v2 = 1;
    public static final int w2 = 2;
    public static final int x2 = 3;
    private static final float y2 = 1.0E-5f;
    int A1;
    float C1;
    float D1;
    long E1;
    float F1;
    int R1;
    int S1;
    int T1;
    s U0;
    int U1;
    Interpolator V0;
    int V1;
    int W1;
    float X1;
    private h a2;
    private long i1;
    private boolean k1;
    private i n1;
    private float o1;
    private float p1;
    d r1;
    private androidx.constraintlayout.motion.widget.d v1;
    int x1;
    int y1;
    int z1;
    float W0 = 0.0f;
    private int X0 = -1;
    int Y0 = -1;
    private int Z0 = -1;
    private int a1 = 0;
    private int b1 = 0;
    private boolean c1 = true;
    HashMap<View, p> d1 = new HashMap<>();
    private long e1 = 0;
    private float f1 = 1.0f;
    float g1 = 0.0f;
    float h1 = 0.0f;
    float j1 = 0.0f;
    boolean l1 = false;
    boolean m1 = false;
    int q1 = 0;
    private boolean s1 = false;
    private b.c.a.a.h t1 = new b.c.a.a.h();
    private c u1 = new c();
    boolean w1 = true;
    boolean B1 = false;
    private boolean G1 = false;
    private ArrayList<MotionHelper> H1 = null;
    private ArrayList<MotionHelper> I1 = null;
    private ArrayList<i> J1 = null;
    private int K1 = 0;
    private long L1 = -1;
    private float M1 = 0.0f;
    private int N1 = 0;
    private float O1 = 0.0f;
    boolean P1 = false;
    protected boolean Q1 = false;
    private androidx.constraintlayout.motion.widget.g Y1 = new androidx.constraintlayout.motion.widget.g();
    private boolean Z1 = false;
    j b2 = j.UNDEFINED;
    e c2 = new e();
    private boolean d2 = false;
    private RectF e2 = new RectF();
    private View f2 = null;
    ArrayList<Integer> g2 = new ArrayList<>();

    /* loaded from: classes.dex */
    class a implements Runnable {
        final /* synthetic */ View o0;

        a(View view) {
            this.o0 = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.o0.setNestedScrollingEnabled(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f332a = new int[j.values().length];

        static {
            try {
                f332a[j.UNDEFINED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f332a[j.SETUP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f332a[j.MOVING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f332a[j.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public interface f {
        float a();

        float a(int i);

        void a(int i, float f);

        void a(MotionEvent motionEvent);

        float b();

        float b(int i);

        void c(int i);

        void clear();

        void recycle();
    }

    /* loaded from: classes.dex */
    public interface i {
        void a(MotionLayout motionLayout, int i);

        void a(MotionLayout motionLayout, int i, int i2);

        void a(MotionLayout motionLayout, int i, int i2, float f);

        void a(MotionLayout motionLayout, int i, boolean z, float f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public enum j {
        UNDEFINED,
        SETUP,
        MOVING,
        FINISHED
    }

    public MotionLayout(@NonNull Context context) {
        super(context);
        a((AttributeSet) null);
    }

    private static boolean a(float f2, float f3, float f4) {
        if (f2 > 0.0f) {
            float f5 = f2 / f4;
            return f3 + ((f2 * f5) - (((f4 * f5) * f5) / 2.0f)) > 1.0f;
        }
        float f6 = (-f2) / f4;
        return f3 + ((f2 * f6) + (((f4 * f6) * f6) / 2.0f)) < 0.0f;
    }

    private void l() {
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            p pVar = this.d1.get(childAt);
            if (pVar != null) {
                pVar.a(childAt);
            }
        }
    }

    private void m() {
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            Log.v(n2, " " + androidx.constraintlayout.motion.widget.c.b() + " " + androidx.constraintlayout.motion.widget.c.a((View) this) + " " + androidx.constraintlayout.motion.widget.c.a(getContext(), this.Y0) + " " + androidx.constraintlayout.motion.widget.c.a(childAt) + childAt.getLeft() + " " + childAt.getTop());
        }
    }

    private void n() {
        boolean z;
        float signum = Math.signum(this.j1 - this.h1);
        long nanoTime = getNanoTime();
        float f2 = this.h1 + (!(this.V0 instanceof b.c.a.a.h) ? ((((float) (nanoTime - this.i1)) * signum) * 1.0E-9f) / this.f1 : 0.0f);
        if (this.k1) {
            f2 = this.j1;
        }
        int i3 = (signum > 0.0f ? 1 : (signum == 0.0f ? 0 : -1));
        if ((i3 <= 0 || f2 < this.j1) && (signum > 0.0f || f2 > this.j1)) {
            z = false;
        } else {
            f2 = this.j1;
            z = true;
        }
        Interpolator interpolator = this.V0;
        if (interpolator != null && !z) {
            if (this.s1) {
                f2 = interpolator.getInterpolation(((float) (nanoTime - this.e1)) * 1.0E-9f);
            } else {
                f2 = interpolator.getInterpolation(f2);
            }
        }
        if ((i3 > 0 && f2 >= this.j1) || (signum <= 0.0f && f2 <= this.j1)) {
            f2 = this.j1;
        }
        this.X1 = f2;
        int childCount = getChildCount();
        long nanoTime2 = getNanoTime();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            p pVar = this.d1.get(childAt);
            if (pVar != null) {
                pVar.a(childAt, f2, nanoTime2, this.Y1);
            }
        }
        if (this.Q1) {
            requestLayout();
        }
    }

    private void o() {
        ArrayList<i> arrayList;
        if ((this.n1 != null || ((arrayList = this.J1) != null && !arrayList.isEmpty())) && this.O1 != this.g1) {
            if (this.N1 != -1) {
                i iVar = this.n1;
                if (iVar != null) {
                    iVar.a(this, this.X0, this.Z0);
                }
                ArrayList<i> arrayList2 = this.J1;
                if (arrayList2 != null) {
                    Iterator<i> it = arrayList2.iterator();
                    while (it.hasNext()) {
                        it.next().a(this, this.X0, this.Z0);
                    }
                }
                this.P1 = true;
            }
            this.N1 = -1;
            float f2 = this.g1;
            this.O1 = f2;
            i iVar2 = this.n1;
            if (iVar2 != null) {
                iVar2.a(this, this.X0, this.Z0, f2);
            }
            ArrayList<i> arrayList3 = this.J1;
            if (arrayList3 != null) {
                Iterator<i> it2 = arrayList3.iterator();
                while (it2.hasNext()) {
                    it2.next().a(this, this.X0, this.Z0, this.g1);
                }
            }
            this.P1 = true;
        }
    }

    private void p() {
        ArrayList<i> arrayList;
        if (this.n1 != null || ((arrayList = this.J1) != null && !arrayList.isEmpty())) {
            this.P1 = false;
            Iterator<Integer> it = this.g2.iterator();
            while (it.hasNext()) {
                Integer next = it.next();
                i iVar = this.n1;
                if (iVar != null) {
                    iVar.a(this, next.intValue());
                }
                ArrayList<i> arrayList2 = this.J1;
                if (arrayList2 != null) {
                    Iterator<i> it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        it2.next().a(this, next.intValue());
                    }
                }
            }
            this.g2.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q() {
        int childCount = getChildCount();
        this.c2.a();
        boolean z = true;
        this.l1 = true;
        int width = getWidth();
        int height = getHeight();
        int a2 = this.U0.a();
        int i3 = 0;
        if (a2 != -1) {
            for (int i4 = 0; i4 < childCount; i4++) {
                p pVar = this.d1.get(getChildAt(i4));
                if (pVar != null) {
                    pVar.c(a2);
                }
            }
        }
        for (int i5 = 0; i5 < childCount; i5++) {
            p pVar2 = this.d1.get(getChildAt(i5));
            if (pVar2 != null) {
                this.U0.a(pVar2);
                pVar2.a(width, height, this.f1, getNanoTime());
            }
        }
        float j3 = this.U0.j();
        if (j3 != 0.0f) {
            boolean z2 = ((double) j3) < 0.0d;
            float abs = Math.abs(j3);
            float f2 = -3.4028235E38f;
            float f3 = Float.MAX_VALUE;
            int i6 = 0;
            float f4 = Float.MAX_VALUE;
            float f5 = -3.4028235E38f;
            while (true) {
                if (i6 >= childCount) {
                    z = false;
                    break;
                }
                p pVar3 = this.d1.get(getChildAt(i6));
                if (!Float.isNaN(pVar3.k)) {
                    break;
                }
                float b2 = pVar3.b();
                float c2 = pVar3.c();
                float f6 = z2 ? c2 - b2 : c2 + b2;
                f4 = Math.min(f4, f6);
                f5 = Math.max(f5, f6);
                i6++;
            }
            if (z) {
                for (int i7 = 0; i7 < childCount; i7++) {
                    p pVar4 = this.d1.get(getChildAt(i7));
                    if (!Float.isNaN(pVar4.k)) {
                        f3 = Math.min(f3, pVar4.k);
                        f2 = Math.max(f2, pVar4.k);
                    }
                }
                while (i3 < childCount) {
                    p pVar5 = this.d1.get(getChildAt(i3));
                    if (!Float.isNaN(pVar5.k)) {
                        pVar5.m = 1.0f / (1.0f - abs);
                        if (z2) {
                            pVar5.l = abs - (((f2 - pVar5.k) / (f2 - f3)) * abs);
                        } else {
                            pVar5.l = abs - (((pVar5.k - f3) * abs) / (f2 - f3));
                        }
                    }
                    i3++;
                }
                return;
            }
            while (i3 < childCount) {
                p pVar6 = this.d1.get(getChildAt(i3));
                float b3 = pVar6.b();
                float c3 = pVar6.c();
                float f7 = z2 ? c3 - b3 : c3 + b3;
                pVar6.m = 1.0f / (1.0f - abs);
                pVar6.l = abs - (((f7 - f4) * abs) / (f5 - f4));
                i3++;
            }
        }
    }

    @Override // androidx.core.view.u
    public void a(View view, int i3, int i4, int i5, int i6, int i7) {
    }

    @Override // androidx.core.view.u
    public void b(View view, View view2, int i3, int i4) {
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        long j3;
        b(false);
        super.dispatchDraw(canvas);
        if (this.U0 != null) {
            if ((this.q1 & 1) == 1 && !isInEditMode()) {
                this.K1++;
                long nanoTime = getNanoTime();
                long j4 = this.L1;
                if (j4 != -1) {
                    if (nanoTime - j4 > 200000000) {
                        this.M1 = ((int) ((this.K1 / (((float) j3) * 1.0E-9f)) * 100.0f)) / 100.0f;
                        this.K1 = 0;
                        this.L1 = nanoTime;
                    }
                } else {
                    this.L1 = nanoTime;
                }
                Paint paint = new Paint();
                paint.setTextSize(42.0f);
                StringBuilder sb = new StringBuilder();
                sb.append(this.M1 + " fps " + androidx.constraintlayout.motion.widget.c.a(this, this.X0) + " -> ");
                sb.append(androidx.constraintlayout.motion.widget.c.a(this, this.Z0));
                sb.append(" (progress: ");
                sb.append(((int) (getProgress() * 1000.0f)) / 10.0f);
                sb.append(" ) state=");
                int i3 = this.Y0;
                sb.append(i3 == -1 ? "undefined" : androidx.constraintlayout.motion.widget.c.a(this, i3));
                String sb2 = sb.toString();
                paint.setColor(ViewCompat.t);
                canvas.drawText(sb2, 11.0f, getHeight() - 29, paint);
                paint.setColor(-7864184);
                canvas.drawText(sb2, 10.0f, getHeight() - 30, paint);
            }
            if (this.q1 > 1) {
                if (this.r1 == null) {
                    this.r1 = new d();
                }
                this.r1.a(canvas, this.d1, this.U0.d(), this.q1);
            }
        }
    }

    public int[] getConstraintSetIds() {
        s sVar = this.U0;
        if (sVar == null) {
            return null;
        }
        return sVar.b();
    }

    public int getCurrentState() {
        return this.Y0;
    }

    public ArrayList<s.b> getDefinedTransitions() {
        s sVar = this.U0;
        if (sVar == null) {
            return null;
        }
        return sVar.c();
    }

    public androidx.constraintlayout.motion.widget.d getDesignTool() {
        if (this.v1 == null) {
            this.v1 = new androidx.constraintlayout.motion.widget.d(this);
        }
        return this.v1;
    }

    public int getEndState() {
        return this.Z0;
    }

    protected long getNanoTime() {
        return System.nanoTime();
    }

    public float getProgress() {
        return this.h1;
    }

    public int getStartState() {
        return this.X0;
    }

    public float getTargetPosition() {
        return this.j1;
    }

    public Bundle getTransitionState() {
        if (this.a2 == null) {
            this.a2 = new h();
        }
        this.a2.c();
        return this.a2.b();
    }

    public long getTransitionTimeMs() {
        s sVar = this.U0;
        if (sVar != null) {
            this.f1 = sVar.d() / 1000.0f;
        }
        return this.f1 * 1000.0f;
    }

    public float getVelocity() {
        return this.W0;
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        if (Build.VERSION.SDK_INT >= 19) {
            return super.isAttachedToWindow();
        }
        return getWindowToken() != null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        s.b bVar;
        int i3;
        super.onAttachedToWindow();
        s sVar = this.U0;
        if (!(sVar == null || (i3 = this.Y0) == -1)) {
            androidx.constraintlayout.widget.c a2 = sVar.a(i3);
            this.U0.a(this);
            if (a2 != null) {
                a2.b(this);
            }
            this.X0 = this.Y0;
        }
        e();
        h hVar = this.a2;
        if (hVar != null) {
            hVar.a();
            return;
        }
        s sVar2 = this.U0;
        if (sVar2 != null && (bVar = sVar2.f402c) != null && bVar.a() == 4) {
            h();
            setState(j.SETUP);
            setState(j.MOVING);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        s.b bVar;
        w k;
        int g2;
        RectF b2;
        s sVar = this.U0;
        if (sVar != null && this.c1 && (bVar = sVar.f402c) != null && bVar.l() && (k = bVar.k()) != null && ((motionEvent.getAction() != 0 || (b2 = k.b(this, new RectF())) == null || b2.contains(motionEvent.getX(), motionEvent.getY())) && (g2 = k.g()) != -1)) {
            View view = this.f2;
            if (view == null || view.getId() != g2) {
                this.f2 = findViewById(g2);
            }
            View view2 = this.f2;
            if (view2 != null) {
                this.e2.set(view2.getLeft(), this.f2.getTop(), this.f2.getRight(), this.f2.getBottom());
                if (this.e2.contains(motionEvent.getX(), motionEvent.getY()) && !a(0.0f, 0.0f, this.f2, motionEvent)) {
                    return onTouchEvent(motionEvent);
                }
            }
        }
        return false;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i3, int i4, int i5, int i6) {
        this.Z1 = true;
        try {
            if (this.U0 == null) {
                super.onLayout(z, i3, i4, i5, i6);
                return;
            }
            int i7 = i5 - i3;
            int i8 = i6 - i4;
            if (!(this.z1 == i7 && this.A1 == i8)) {
                g();
                b(true);
            }
            this.z1 = i7;
            this.A1 = i8;
            this.x1 = i7;
            this.y1 = i8;
        } finally {
            this.Z1 = false;
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    protected void onMeasure(int i3, int i4) {
        if (this.U0 == null) {
            super.onMeasure(i3, i4);
            return;
        }
        boolean z = false;
        boolean z2 = (this.a1 == i3 && this.b1 == i4) ? false : true;
        if (this.d2) {
            this.d2 = false;
            e();
            p();
            z2 = true;
        }
        if (this.v0) {
            z2 = true;
        }
        this.a1 = i3;
        this.b1 = i4;
        int k = this.U0.k();
        int e2 = this.U0.e();
        if ((z2 || this.c2.a(k, e2)) && this.X0 != -1) {
            super.onMeasure(i3, i4);
            this.c2.a(this.q0, this.U0.a(k), this.U0.a(e2));
            this.c2.b();
            this.c2.c(k, e2);
        } else {
            z = true;
        }
        if (this.Q1 || z) {
            int paddingTop = getPaddingTop() + getPaddingBottom();
            int P = this.q0.P() + getPaddingLeft() + getPaddingRight();
            int o = this.q0.o() + paddingTop;
            int i5 = this.V1;
            if (i5 == Integer.MIN_VALUE || i5 == 0) {
                int i6 = this.R1;
                P = (int) (i6 + (this.X1 * (this.T1 - i6)));
                requestLayout();
            }
            int i7 = this.W1;
            if (i7 == Integer.MIN_VALUE || i7 == 0) {
                int i8 = this.S1;
                o = (int) (i8 + (this.X1 * (this.U1 - i8)));
                requestLayout();
            }
            setMeasuredDimension(P, o);
        }
        n();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.w
    public boolean onNestedFling(View view, float f2, float f3, boolean z) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.w
    public boolean onNestedPreFling(View view, float f2, float f3) {
        return false;
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i3) {
        s sVar = this.U0;
        if (sVar != null) {
            sVar.b(a());
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        s sVar = this.U0;
        if (sVar == null || !this.c1 || !sVar.m()) {
            return super.onTouchEvent(motionEvent);
        }
        s.b bVar = this.U0.f402c;
        if (bVar != null && !bVar.l()) {
            return super.onTouchEvent(motionEvent);
        }
        this.U0.a(motionEvent, getCurrentState(), this);
        return true;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        if (view instanceof MotionHelper) {
            MotionHelper motionHelper = (MotionHelper) view;
            if (this.J1 == null) {
                this.J1 = new ArrayList<>();
            }
            this.J1.add(motionHelper);
            if (motionHelper.d()) {
                if (this.H1 == null) {
                    this.H1 = new ArrayList<>();
                }
                this.H1.add(motionHelper);
            }
            if (motionHelper.c()) {
                if (this.I1 == null) {
                    this.I1 = new ArrayList<>();
                }
                this.I1.add(motionHelper);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        ArrayList<MotionHelper> arrayList = this.H1;
        if (arrayList != null) {
            arrayList.remove(view);
        }
        ArrayList<MotionHelper> arrayList2 = this.I1;
        if (arrayList2 != null) {
            arrayList2.remove(view);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View, android.view.ViewParent
    public void requestLayout() {
        s sVar;
        s.b bVar;
        if (this.Q1 || this.Y0 != -1 || (sVar = this.U0) == null || (bVar = sVar.f402c) == null || bVar.f() != 0) {
            super.requestLayout();
        }
    }

    public void setDebugMode(int i3) {
        this.q1 = i3;
        invalidate();
    }

    public void setInteractionEnabled(boolean z) {
        this.c1 = z;
    }

    public void setInterpolatedProgress(float f2) {
        if (this.U0 != null) {
            setState(j.MOVING);
            Interpolator f3 = this.U0.f();
            if (f3 != null) {
                setProgress(f3.getInterpolation(f2));
                return;
            }
        }
        setProgress(f2);
    }

    public void setOnHide(float f2) {
        ArrayList<MotionHelper> arrayList = this.I1;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                this.I1.get(i3).setProgress(f2);
            }
        }
    }

    public void setOnShow(float f2) {
        ArrayList<MotionHelper> arrayList = this.H1;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                this.H1.get(i3).setProgress(f2);
            }
        }
    }

    public void setProgress(float f2) {
        int i3 = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
        if (i3 < 0 || f2 > 1.0f) {
            Log.w(n2, "Warning! Progress is defined for values between 0.0 and 1.0 inclusive");
        }
        if (!isAttachedToWindow()) {
            if (this.a2 == null) {
                this.a2 = new h();
            }
            this.a2.a(f2);
            return;
        }
        if (i3 <= 0) {
            this.Y0 = this.X0;
            if (this.h1 == 0.0f) {
                setState(j.FINISHED);
            }
        } else if (f2 >= 1.0f) {
            this.Y0 = this.Z0;
            if (this.h1 == 1.0f) {
                setState(j.FINISHED);
            }
        } else {
            this.Y0 = -1;
            setState(j.MOVING);
        }
        if (this.U0 != null) {
            this.k1 = true;
            this.j1 = f2;
            this.g1 = f2;
            this.i1 = -1L;
            this.e1 = -1L;
            this.V0 = null;
            this.l1 = true;
            invalidate();
        }
    }

    public void setScene(s sVar) {
        this.U0 = sVar;
        this.U0.b(a());
        g();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setState(j jVar) {
        if (jVar != j.FINISHED || this.Y0 != -1) {
            j jVar2 = this.b2;
            this.b2 = jVar;
            j jVar3 = j.MOVING;
            if (jVar2 == jVar3 && jVar == jVar3) {
                o();
            }
            int i3 = b.f332a[jVar2.ordinal()];
            if (i3 == 1 || i3 == 2) {
                if (jVar == j.MOVING) {
                    o();
                }
                if (jVar == j.FINISHED) {
                    b();
                }
            } else if (i3 == 3 && jVar == j.FINISHED) {
                b();
            }
        }
    }

    public void setTransition(int i3) {
        if (this.U0 != null) {
            s.b f2 = f(i3);
            this.X0 = f2.j();
            this.Z0 = f2.c();
            if (!isAttachedToWindow()) {
                if (this.a2 == null) {
                    this.a2 = new h();
                }
                this.a2.b(this.X0);
                this.a2.a(this.Z0);
                return;
            }
            float f3 = Float.NaN;
            int i4 = this.Y0;
            float f4 = 0.0f;
            if (i4 == this.X0) {
                f3 = 0.0f;
            } else if (i4 == this.Z0) {
                f3 = 1.0f;
            }
            this.U0.c(f2);
            this.c2.a(this.q0, this.U0.a(this.X0), this.U0.a(this.Z0));
            g();
            if (!Float.isNaN(f3)) {
                f4 = f3;
            }
            this.h1 = f4;
            if (Float.isNaN(f3)) {
                Log.v(n2, androidx.constraintlayout.motion.widget.c.b() + " transitionToStart ");
                i();
                return;
            }
            setProgress(f3);
        }
    }

    public void setTransitionDuration(int i3) {
        s sVar = this.U0;
        if (sVar == null) {
            Log.e(n2, "MotionScene not defined");
        } else {
            sVar.f(i3);
        }
    }

    public void setTransitionListener(i iVar) {
        this.n1 = iVar;
    }

    public void setTransitionState(Bundle bundle) {
        if (this.a2 == null) {
            this.a2 = new h();
        }
        this.a2.a(bundle);
        if (isAttachedToWindow()) {
            this.a2.a();
        }
    }

    @Override // android.view.View
    public String toString() {
        Context context = getContext();
        return androidx.constraintlayout.motion.widget.c.a(context, this.X0) + "->" + androidx.constraintlayout.motion.widget.c.a(context, this.Z0) + " (pos:" + this.h1 + " Dpos/Dt:" + this.W0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class e {

        /* renamed from: a  reason: collision with root package name */
        androidx.constraintlayout.solver.widgets.d f341a = new androidx.constraintlayout.solver.widgets.d();

        /* renamed from: b  reason: collision with root package name */
        androidx.constraintlayout.solver.widgets.d f342b = new androidx.constraintlayout.solver.widgets.d();

        /* renamed from: c  reason: collision with root package name */
        androidx.constraintlayout.widget.c f343c = null;

        /* renamed from: d  reason: collision with root package name */
        androidx.constraintlayout.widget.c f344d = null;
        int e;
        int f;

        e() {
        }

        void a(androidx.constraintlayout.solver.widgets.d dVar, androidx.constraintlayout.solver.widgets.d dVar2) {
            ConstraintWidget constraintWidget;
            ArrayList<ConstraintWidget> l0 = dVar.l0();
            HashMap<ConstraintWidget, ConstraintWidget> hashMap = new HashMap<>();
            hashMap.put(dVar, dVar2);
            dVar2.l0().clear();
            dVar2.a(dVar, hashMap);
            Iterator<ConstraintWidget> it = l0.iterator();
            while (it.hasNext()) {
                ConstraintWidget next = it.next();
                if (next instanceof androidx.constraintlayout.solver.widgets.a) {
                    constraintWidget = new androidx.constraintlayout.solver.widgets.a();
                } else if (next instanceof androidx.constraintlayout.solver.widgets.f) {
                    constraintWidget = new androidx.constraintlayout.solver.widgets.f();
                } else if (next instanceof androidx.constraintlayout.solver.widgets.e) {
                    constraintWidget = new androidx.constraintlayout.solver.widgets.e();
                } else if (next instanceof androidx.constraintlayout.solver.widgets.g) {
                    constraintWidget = new androidx.constraintlayout.solver.widgets.h();
                } else {
                    constraintWidget = new ConstraintWidget();
                }
                dVar2.a(constraintWidget);
                hashMap.put(next, constraintWidget);
            }
            Iterator<ConstraintWidget> it2 = l0.iterator();
            while (it2.hasNext()) {
                ConstraintWidget next2 = it2.next();
                hashMap.get(next2).a(next2, hashMap);
            }
        }

        public void b() {
            b(MotionLayout.this.a1, MotionLayout.this.b1);
            MotionLayout.this.q();
        }

        public void c(int i, int i2) {
            this.e = i;
            this.f = i2;
        }

        public void b(int i, int i2) {
            int mode = View.MeasureSpec.getMode(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            MotionLayout motionLayout = MotionLayout.this;
            motionLayout.V1 = mode;
            motionLayout.W1 = mode2;
            int optimizationLevel = motionLayout.getOptimizationLevel();
            MotionLayout motionLayout2 = MotionLayout.this;
            if (motionLayout2.Y0 == motionLayout2.getStartState()) {
                MotionLayout.this.a(this.f342b, optimizationLevel, i, i2);
                if (this.f343c != null) {
                    MotionLayout.this.a(this.f341a, optimizationLevel, i, i2);
                }
            } else {
                if (this.f343c != null) {
                    MotionLayout.this.a(this.f341a, optimizationLevel, i, i2);
                }
                MotionLayout.this.a(this.f342b, optimizationLevel, i, i2);
            }
            if (((MotionLayout.this.getParent() instanceof MotionLayout) && mode == 1073741824 && mode2 == 1073741824) ? false : true) {
                MotionLayout motionLayout3 = MotionLayout.this;
                motionLayout3.V1 = mode;
                motionLayout3.W1 = mode2;
                if (motionLayout3.Y0 == motionLayout3.getStartState()) {
                    MotionLayout.this.a(this.f342b, optimizationLevel, i, i2);
                    if (this.f343c != null) {
                        MotionLayout.this.a(this.f341a, optimizationLevel, i, i2);
                    }
                } else {
                    if (this.f343c != null) {
                        MotionLayout.this.a(this.f341a, optimizationLevel, i, i2);
                    }
                    MotionLayout.this.a(this.f342b, optimizationLevel, i, i2);
                }
                MotionLayout.this.R1 = this.f341a.P();
                MotionLayout.this.S1 = this.f341a.o();
                MotionLayout.this.T1 = this.f342b.P();
                MotionLayout.this.U1 = this.f342b.o();
                MotionLayout motionLayout4 = MotionLayout.this;
                motionLayout4.Q1 = (motionLayout4.R1 == motionLayout4.T1 && motionLayout4.S1 == motionLayout4.U1) ? false : true;
            }
            MotionLayout motionLayout5 = MotionLayout.this;
            int i3 = motionLayout5.R1;
            int i4 = motionLayout5.S1;
            int i5 = motionLayout5.V1;
            if (i5 == Integer.MIN_VALUE || i5 == 0) {
                MotionLayout motionLayout6 = MotionLayout.this;
                int i6 = motionLayout6.R1;
                i3 = (int) (i6 + (motionLayout6.X1 * (motionLayout6.T1 - i6)));
            }
            int i7 = MotionLayout.this.W1;
            if (i7 == Integer.MIN_VALUE || i7 == 0) {
                MotionLayout motionLayout7 = MotionLayout.this;
                int i8 = motionLayout7.S1;
                i4 = (int) (i8 + (motionLayout7.X1 * (motionLayout7.U1 - i8)));
            }
            MotionLayout.this.a(i, i2, i3, i4, this.f341a.A0() || this.f342b.A0(), this.f341a.y0() || this.f342b.y0());
        }

        void a(androidx.constraintlayout.solver.widgets.d dVar, androidx.constraintlayout.widget.c cVar, androidx.constraintlayout.widget.c cVar2) {
            this.f343c = cVar;
            this.f344d = cVar2;
            this.f341a = new androidx.constraintlayout.solver.widgets.d();
            this.f342b = new androidx.constraintlayout.solver.widgets.d();
            this.f341a.a(((ConstraintLayout) MotionLayout.this).q0.r0());
            this.f342b.a(((ConstraintLayout) MotionLayout.this).q0.r0());
            this.f341a.o0();
            this.f342b.o0();
            a(((ConstraintLayout) MotionLayout.this).q0, this.f341a);
            a(((ConstraintLayout) MotionLayout.this).q0, this.f342b);
            if (MotionLayout.this.h1 > 0.5d) {
                if (cVar != null) {
                    a(this.f341a, cVar);
                }
                a(this.f342b, cVar2);
            } else {
                a(this.f342b, cVar2);
                if (cVar != null) {
                    a(this.f341a, cVar);
                }
            }
            this.f341a.i(MotionLayout.this.a());
            this.f341a.B0();
            this.f342b.i(MotionLayout.this.a());
            this.f342b.B0();
            ViewGroup.LayoutParams layoutParams = MotionLayout.this.getLayoutParams();
            if (layoutParams != null) {
                if (layoutParams.width == -2) {
                    this.f341a.a(ConstraintWidget.DimensionBehaviour.WRAP_CONTENT);
                    this.f342b.a(ConstraintWidget.DimensionBehaviour.WRAP_CONTENT);
                }
                if (layoutParams.height == -2) {
                    this.f341a.b(ConstraintWidget.DimensionBehaviour.WRAP_CONTENT);
                    this.f342b.b(ConstraintWidget.DimensionBehaviour.WRAP_CONTENT);
                }
            }
        }

        private void a(androidx.constraintlayout.solver.widgets.d dVar, androidx.constraintlayout.widget.c cVar) {
            SparseArray<ConstraintWidget> sparseArray = new SparseArray<>();
            Constraints.LayoutParams layoutParams = new Constraints.LayoutParams(-2, -2);
            sparseArray.clear();
            sparseArray.put(0, dVar);
            sparseArray.put(MotionLayout.this.getId(), dVar);
            Iterator<ConstraintWidget> it = dVar.l0().iterator();
            while (it.hasNext()) {
                ConstraintWidget next = it.next();
                sparseArray.put(((View) next.i()).getId(), next);
            }
            Iterator<ConstraintWidget> it2 = dVar.l0().iterator();
            while (it2.hasNext()) {
                ConstraintWidget next2 = it2.next();
                View view = (View) next2.i();
                cVar.a(view.getId(), layoutParams);
                next2.w(cVar.i(view.getId()));
                next2.o(cVar.d(view.getId()));
                if (view instanceof ConstraintHelper) {
                    cVar.a((ConstraintHelper) view, next2, layoutParams, sparseArray);
                    if (view instanceof Barrier) {
                        ((Barrier) view).b();
                    }
                }
                if (Build.VERSION.SDK_INT >= 17) {
                    layoutParams.resolveLayoutDirection(MotionLayout.this.getLayoutDirection());
                } else {
                    layoutParams.resolveLayoutDirection(0);
                }
                MotionLayout.this.a(false, view, next2, (ConstraintLayout.LayoutParams) layoutParams, sparseArray);
                if (cVar.h(view.getId()) == 1) {
                    next2.v(view.getVisibility());
                } else {
                    next2.v(cVar.g(view.getId()));
                }
            }
            Iterator<ConstraintWidget> it3 = dVar.l0().iterator();
            while (it3.hasNext()) {
                ConstraintWidget next3 = it3.next();
                if (next3 instanceof k) {
                    androidx.constraintlayout.solver.widgets.g gVar = (androidx.constraintlayout.solver.widgets.g) next3;
                    ((ConstraintHelper) next3.i()).a(dVar, gVar, sparseArray);
                    ((k) gVar).l0();
                }
            }
        }

        ConstraintWidget a(androidx.constraintlayout.solver.widgets.d dVar, View view) {
            if (dVar.i() == view) {
                return dVar;
            }
            ArrayList<ConstraintWidget> l0 = dVar.l0();
            int size = l0.size();
            for (int i = 0; i < size; i++) {
                ConstraintWidget constraintWidget = l0.get(i);
                if (constraintWidget.i() == view) {
                    return constraintWidget;
                }
            }
            return null;
        }

        private void a(String str, ConstraintLayout.LayoutParams layoutParams) {
            StringBuilder sb = new StringBuilder();
            sb.append(" ");
            sb.append(layoutParams.q != -1 ? "SS" : "__");
            String sb2 = sb.toString();
            StringBuilder sb3 = new StringBuilder();
            sb3.append(sb2);
            String str2 = "|__";
            sb3.append(layoutParams.p != -1 ? "|SE" : str2);
            String sb4 = sb3.toString();
            StringBuilder sb5 = new StringBuilder();
            sb5.append(sb4);
            sb5.append(layoutParams.r != -1 ? "|ES" : str2);
            String sb6 = sb5.toString();
            StringBuilder sb7 = new StringBuilder();
            sb7.append(sb6);
            sb7.append(layoutParams.s != -1 ? "|EE" : str2);
            String sb8 = sb7.toString();
            StringBuilder sb9 = new StringBuilder();
            sb9.append(sb8);
            sb9.append(layoutParams.f567d != -1 ? "|LL" : str2);
            String sb10 = sb9.toString();
            StringBuilder sb11 = new StringBuilder();
            sb11.append(sb10);
            sb11.append(layoutParams.e != -1 ? "|LR" : str2);
            String sb12 = sb11.toString();
            StringBuilder sb13 = new StringBuilder();
            sb13.append(sb12);
            sb13.append(layoutParams.f != -1 ? "|RL" : str2);
            String sb14 = sb13.toString();
            StringBuilder sb15 = new StringBuilder();
            sb15.append(sb14);
            sb15.append(layoutParams.g != -1 ? "|RR" : str2);
            String sb16 = sb15.toString();
            StringBuilder sb17 = new StringBuilder();
            sb17.append(sb16);
            sb17.append(layoutParams.h != -1 ? "|TT" : str2);
            String sb18 = sb17.toString();
            StringBuilder sb19 = new StringBuilder();
            sb19.append(sb18);
            sb19.append(layoutParams.i != -1 ? "|TB" : str2);
            String sb20 = sb19.toString();
            StringBuilder sb21 = new StringBuilder();
            sb21.append(sb20);
            sb21.append(layoutParams.j != -1 ? "|BT" : str2);
            String sb22 = sb21.toString();
            StringBuilder sb23 = new StringBuilder();
            sb23.append(sb22);
            if (layoutParams.k != -1) {
                str2 = "|BB";
            }
            sb23.append(str2);
            String sb24 = sb23.toString();
            Log.v(MotionLayout.n2, str + sb24);
        }

        private void a(String str, ConstraintWidget constraintWidget) {
            String str2;
            String str3;
            String str4;
            StringBuilder sb = new StringBuilder();
            sb.append(" ");
            String str5 = "B";
            String str6 = "__";
            if (constraintWidget.K.f != null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(ExifInterface.d5);
                sb2.append(constraintWidget.K.f.e == ConstraintAnchor.Type.TOP ? ExifInterface.d5 : str5);
                str2 = sb2.toString();
            } else {
                str2 = str6;
            }
            sb.append(str2);
            String sb3 = sb.toString();
            StringBuilder sb4 = new StringBuilder();
            sb4.append(sb3);
            if (constraintWidget.M.f != null) {
                StringBuilder sb5 = new StringBuilder();
                sb5.append(str5);
                if (constraintWidget.M.f.e == ConstraintAnchor.Type.TOP) {
                    str5 = ExifInterface.d5;
                }
                sb5.append(str5);
                str3 = sb5.toString();
            } else {
                str3 = str6;
            }
            sb4.append(str3);
            String sb6 = sb4.toString();
            StringBuilder sb7 = new StringBuilder();
            sb7.append(sb6);
            String str7 = "R";
            if (constraintWidget.J.f != null) {
                StringBuilder sb8 = new StringBuilder();
                sb8.append("L");
                sb8.append(constraintWidget.J.f.e == ConstraintAnchor.Type.LEFT ? "L" : str7);
                str4 = sb8.toString();
            } else {
                str4 = str6;
            }
            sb7.append(str4);
            String sb9 = sb7.toString();
            StringBuilder sb10 = new StringBuilder();
            sb10.append(sb9);
            if (constraintWidget.L.f != null) {
                StringBuilder sb11 = new StringBuilder();
                sb11.append(str7);
                if (constraintWidget.L.f.e == ConstraintAnchor.Type.LEFT) {
                    str7 = "L";
                }
                sb11.append(str7);
                str6 = sb11.toString();
            }
            sb10.append(str6);
            String sb12 = sb10.toString();
            Log.v(MotionLayout.n2, str + sb12 + " ---  " + constraintWidget);
        }

        private void a(String str, androidx.constraintlayout.solver.widgets.d dVar) {
            String str2 = str + " " + androidx.constraintlayout.motion.widget.c.a((View) dVar.i());
            Log.v(MotionLayout.n2, str2 + "  ========= " + dVar);
            int size = dVar.l0().size();
            for (int i = 0; i < size; i++) {
                String str3 = str2 + "[" + i + "] ";
                ConstraintWidget constraintWidget = dVar.l0().get(i);
                StringBuilder sb = new StringBuilder();
                sb.append("");
                String str4 = "_";
                sb.append(constraintWidget.K.f != null ? ExifInterface.d5 : str4);
                String sb2 = sb.toString();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(sb2);
                sb3.append(constraintWidget.M.f != null ? "B" : str4);
                String sb4 = sb3.toString();
                StringBuilder sb5 = new StringBuilder();
                sb5.append(sb4);
                sb5.append(constraintWidget.J.f != null ? "L" : str4);
                String sb6 = sb5.toString();
                StringBuilder sb7 = new StringBuilder();
                sb7.append(sb6);
                if (constraintWidget.L.f != null) {
                    str4 = "R";
                }
                sb7.append(str4);
                String sb8 = sb7.toString();
                View view = (View) constraintWidget.i();
                String a2 = androidx.constraintlayout.motion.widget.c.a(view);
                if (view instanceof TextView) {
                    a2 = a2 + "(" + ((Object) ((TextView) view).getText()) + ")";
                }
                Log.v(MotionLayout.n2, str3 + "  " + a2 + " " + constraintWidget + " " + sb8);
            }
            Log.v(MotionLayout.n2, str2 + " done. ");
        }

        public void a() {
            int childCount = MotionLayout.this.getChildCount();
            MotionLayout.this.d1.clear();
            for (int i = 0; i < childCount; i++) {
                View childAt = MotionLayout.this.getChildAt(i);
                MotionLayout.this.d1.put(childAt, new p(childAt));
            }
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt2 = MotionLayout.this.getChildAt(i2);
                p pVar = MotionLayout.this.d1.get(childAt2);
                if (pVar != null) {
                    if (this.f343c != null) {
                        ConstraintWidget a2 = a(this.f341a, childAt2);
                        if (a2 != null) {
                            pVar.b(a2, this.f343c);
                        } else if (MotionLayout.this.q1 != 0) {
                            Log.e(MotionLayout.n2, androidx.constraintlayout.motion.widget.c.b() + "no widget for  " + androidx.constraintlayout.motion.widget.c.a(childAt2) + " (" + childAt2.getClass().getName() + ")");
                        }
                    }
                    if (this.f344d != null) {
                        ConstraintWidget a3 = a(this.f342b, childAt2);
                        if (a3 != null) {
                            pVar.a(a3, this.f344d);
                        } else if (MotionLayout.this.q1 != 0) {
                            Log.e(MotionLayout.n2, androidx.constraintlayout.motion.widget.c.b() + "no widget for  " + androidx.constraintlayout.motion.widget.c.a(childAt2) + " (" + childAt2.getClass().getName() + ")");
                        }
                    }
                }
            }
        }

        public boolean a(int i, int i2) {
            return (i == this.e && i2 == this.f) ? false : true;
        }
    }

    /* loaded from: classes.dex */
    private static class g implements f {

        /* renamed from: b  reason: collision with root package name */
        private static g f345b = new g();

        /* renamed from: a  reason: collision with root package name */
        VelocityTracker f346a;

        private g() {
        }

        public static g c() {
            f345b.f346a = VelocityTracker.obtain();
            return f345b;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.f
        public void a(MotionEvent motionEvent) {
            VelocityTracker velocityTracker = this.f346a;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.f
        public float b() {
            VelocityTracker velocityTracker = this.f346a;
            if (velocityTracker != null) {
                return velocityTracker.getXVelocity();
            }
            return 0.0f;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.f
        public void clear() {
            VelocityTracker velocityTracker = this.f346a;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.f
        public void recycle() {
            VelocityTracker velocityTracker = this.f346a;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f346a = null;
            }
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.f
        public void a(int i, float f) {
            VelocityTracker velocityTracker = this.f346a;
            if (velocityTracker != null) {
                velocityTracker.computeCurrentVelocity(i, f);
            }
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.f
        public float b(int i) {
            if (this.f346a != null) {
                return b(i);
            }
            return 0.0f;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.f
        public void c(int i) {
            VelocityTracker velocityTracker = this.f346a;
            if (velocityTracker != null) {
                velocityTracker.computeCurrentVelocity(i);
            }
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.f
        public float a() {
            VelocityTracker velocityTracker = this.f346a;
            if (velocityTracker != null) {
                return velocityTracker.getYVelocity();
            }
            return 0.0f;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.f
        public float a(int i) {
            VelocityTracker velocityTracker = this.f346a;
            if (velocityTracker != null) {
                return velocityTracker.getXVelocity(i);
            }
            return 0.0f;
        }
    }

    private void k() {
        s sVar = this.U0;
        if (sVar == null) {
            Log.e(n2, "CHECK: motion scene not set! set \"app:layoutDescription=\"@xml/file\"");
            return;
        }
        int k = sVar.k();
        s sVar2 = this.U0;
        b(k, sVar2.a(sVar2.k()));
        SparseIntArray sparseIntArray = new SparseIntArray();
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        Iterator<s.b> it = this.U0.c().iterator();
        while (it.hasNext()) {
            s.b next = it.next();
            if (next == this.U0.f402c) {
                Log.v(n2, "CHECK: CURRENT");
            }
            a(next);
            int j3 = next.j();
            int c2 = next.c();
            String a2 = androidx.constraintlayout.motion.widget.c.a(getContext(), j3);
            String a3 = androidx.constraintlayout.motion.widget.c.a(getContext(), c2);
            if (sparseIntArray.get(j3) == c2) {
                Log.e(n2, "CHECK: two transitions with the same start and end " + a2 + "->" + a3);
            }
            if (sparseIntArray2.get(c2) == j3) {
                Log.e(n2, "CHECK: you can't have reverse transitions" + a2 + "->" + a3);
            }
            sparseIntArray.put(j3, c2);
            sparseIntArray2.put(c2, j3);
            if (this.U0.a(j3) == null) {
                Log.e(n2, " no such constraintSetStart " + a2);
            }
            if (this.U0.a(c2) == null) {
                Log.e(n2, " no such constraintSetEnd " + a2);
            }
        }
    }

    public void i() {
        a(0.0f);
    }

    public void j() {
        this.c2.a(this.q0, this.U0.a(this.X0), this.U0.a(this.Z0));
        g();
    }

    /* loaded from: classes.dex */
    class c extends q {

        /* renamed from: a  reason: collision with root package name */
        float f333a = 0.0f;

        /* renamed from: b  reason: collision with root package name */
        float f334b = 0.0f;

        /* renamed from: c  reason: collision with root package name */
        float f335c;

        c() {
        }

        public void a(float f, float f2, float f3) {
            this.f333a = f;
            this.f334b = f2;
            this.f335c = f3;
        }

        @Override // androidx.constraintlayout.motion.widget.q, android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2;
            float f3;
            float f4 = this.f333a;
            if (f4 > 0.0f) {
                float f5 = this.f335c;
                if (f4 / f5 < f) {
                    f = f4 / f5;
                }
                MotionLayout motionLayout = MotionLayout.this;
                float f6 = this.f333a;
                float f7 = this.f335c;
                motionLayout.W0 = f6 - (f7 * f);
                f2 = (f6 * f) - (((f7 * f) * f) / 2.0f);
                f3 = this.f334b;
            } else {
                float f8 = this.f335c;
                if ((-f4) / f8 < f) {
                    f = (-f4) / f8;
                }
                MotionLayout motionLayout2 = MotionLayout.this;
                float f9 = this.f333a;
                float f10 = this.f335c;
                motionLayout2.W0 = (f10 * f) + f9;
                f2 = (f9 * f) + (((f10 * f) * f) / 2.0f);
                f3 = this.f334b;
            }
            return f2 + f3;
        }

        @Override // androidx.constraintlayout.motion.widget.q
        public float a() {
            return MotionLayout.this.W0;
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public void b(int i3) {
        if (i3 != 0) {
            try {
                this.U0 = new s(getContext(), this, i3);
                if (Build.VERSION.SDK_INT < 19 || isAttachedToWindow()) {
                    this.U0.a(this);
                    this.c2.a(this.q0, this.U0.a(this.X0), this.U0.a(this.Z0));
                    g();
                    this.U0.b(a());
                }
            } catch (Exception e2) {
                throw new IllegalArgumentException("unable to parse MotionScene file", e2);
            }
        } else {
            this.U0 = null;
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    protected void c(int i3) {
        this.y0 = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public f d() {
        return g.c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e() {
        s sVar = this.U0;
        if (sVar != null) {
            if (sVar.b(this, this.Y0)) {
                requestLayout();
                return;
            }
            int i3 = this.Y0;
            if (i3 != -1) {
                this.U0.a(this, i3);
            }
            if (this.U0.m()) {
                this.U0.l();
            }
        }
    }

    @Deprecated
    public void f() {
        Log.e(n2, "This method is deprecated. Please call rebuildScene() instead.");
        g();
    }

    public void g(int i3) {
        if (!isAttachedToWindow()) {
            if (this.a2 == null) {
                this.a2 = new h();
            }
            this.a2.a(i3);
            return;
        }
        b(i3, -1, -1);
    }

    public void h() {
        a(1.0f);
    }

    public void c(boolean z) {
        this.q1 = z ? 2 : 1;
        invalidate();
    }

    public androidx.constraintlayout.widget.c d(int i3) {
        s sVar = this.U0;
        if (sVar == null) {
            return null;
        }
        return sVar.a(i3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class h {

        /* renamed from: a  reason: collision with root package name */
        float f347a = Float.NaN;

        /* renamed from: b  reason: collision with root package name */
        float f348b = Float.NaN;

        /* renamed from: c  reason: collision with root package name */
        int f349c = -1;

        /* renamed from: d  reason: collision with root package name */
        int f350d = -1;
        final String e = "motion.progress";
        final String f = "motion.velocity";
        final String g = "motion.StartState";
        final String h = "motion.EndState";

        h() {
        }

        void a() {
            if (!(this.f349c == -1 && this.f350d == -1)) {
                int i = this.f349c;
                if (i == -1) {
                    MotionLayout.this.g(this.f350d);
                } else {
                    int i2 = this.f350d;
                    if (i2 == -1) {
                        MotionLayout.this.a(i, -1, -1);
                    } else {
                        MotionLayout.this.a(i, i2);
                    }
                }
                MotionLayout.this.setState(j.SETUP);
            }
            if (!Float.isNaN(this.f348b)) {
                MotionLayout.this.a(this.f347a, this.f348b);
                this.f347a = Float.NaN;
                this.f348b = Float.NaN;
                this.f349c = -1;
                this.f350d = -1;
            } else if (!Float.isNaN(this.f347a)) {
                MotionLayout.this.setProgress(this.f347a);
            }
        }

        public Bundle b() {
            Bundle bundle = new Bundle();
            bundle.putFloat("motion.progress", this.f347a);
            bundle.putFloat("motion.velocity", this.f348b);
            bundle.putInt("motion.StartState", this.f349c);
            bundle.putInt("motion.EndState", this.f350d);
            return bundle;
        }

        public void c() {
            this.f350d = MotionLayout.this.Z0;
            this.f349c = MotionLayout.this.X0;
            this.f348b = MotionLayout.this.getVelocity();
            this.f347a = MotionLayout.this.getProgress();
        }

        public void b(float f) {
            this.f348b = f;
        }

        public void b(int i) {
            this.f349c = i;
        }

        public void a(Bundle bundle) {
            this.f347a = bundle.getFloat("motion.progress");
            this.f348b = bundle.getFloat("motion.velocity");
            this.f349c = bundle.getInt("motion.StartState");
            this.f350d = bundle.getInt("motion.EndState");
        }

        public void a(float f) {
            this.f347a = f;
        }

        public void a(int i) {
            this.f350d = i;
        }
    }

    public void a(int i3, boolean z) {
        s.b f2 = f(i3);
        if (z) {
            f2.a(true);
            return;
        }
        s sVar = this.U0;
        if (f2 == sVar.f402c) {
            Iterator<s.b> it = sVar.d(this.Y0).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                s.b next = it.next();
                if (next.l()) {
                    this.U0.f402c = next;
                    break;
                }
            }
        }
        f2.a(false);
    }

    public s.b f(int i3) {
        return this.U0.b(i3);
    }

    public boolean c() {
        return this.c1;
    }

    public void g() {
        this.c2.b();
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String e(int i3) {
        s sVar = this.U0;
        if (sVar == null) {
            return null;
        }
        return sVar.e(i3);
    }

    public void b(int i3, int i4, int i5) {
        androidx.constraintlayout.widget.e eVar;
        int a2;
        s sVar = this.U0;
        if (!(sVar == null || (eVar = sVar.f401b) == null || (a2 = eVar.a(this.Y0, i3, i4, i5)) == -1)) {
            i3 = a2;
        }
        int i6 = this.Y0;
        if (i6 != i3) {
            if (this.X0 == i3) {
                a(0.0f);
            } else if (this.Z0 == i3) {
                a(1.0f);
            } else {
                this.Z0 = i3;
                if (i6 != -1) {
                    a(i6, i3);
                    a(1.0f);
                    this.h1 = 0.0f;
                    h();
                    return;
                }
                this.s1 = false;
                this.j1 = 1.0f;
                this.g1 = 0.0f;
                this.h1 = 0.0f;
                this.i1 = getNanoTime();
                this.e1 = getNanoTime();
                this.k1 = false;
                this.V0 = null;
                this.f1 = this.U0.d() / 1000.0f;
                this.X0 = -1;
                this.U0.a(this.X0, this.Z0);
                this.U0.k();
                int childCount = getChildCount();
                this.d1.clear();
                for (int i7 = 0; i7 < childCount; i7++) {
                    View childAt = getChildAt(i7);
                    this.d1.put(childAt, new p(childAt));
                }
                this.l1 = true;
                this.c2.a(this.q0, null, this.U0.a(i3));
                g();
                this.c2.a();
                l();
                int width = getWidth();
                int height = getHeight();
                for (int i8 = 0; i8 < childCount; i8++) {
                    p pVar = this.d1.get(getChildAt(i8));
                    this.U0.a(pVar);
                    pVar.a(width, height, this.f1, getNanoTime());
                }
                float j3 = this.U0.j();
                if (j3 != 0.0f) {
                    float f2 = Float.MAX_VALUE;
                    float f3 = -3.4028235E38f;
                    for (int i9 = 0; i9 < childCount; i9++) {
                        p pVar2 = this.d1.get(getChildAt(i9));
                        float c2 = pVar2.c() + pVar2.b();
                        f2 = Math.min(f2, c2);
                        f3 = Math.max(f3, c2);
                    }
                    for (int i10 = 0; i10 < childCount; i10++) {
                        p pVar3 = this.d1.get(getChildAt(i10));
                        float b2 = pVar3.b();
                        float c3 = pVar3.c();
                        pVar3.m = 1.0f / (1.0f - j3);
                        pVar3.l = j3 - ((((b2 + c3) - f2) * j3) / (f3 - f2));
                    }
                }
                this.g1 = 0.0f;
                this.h1 = 0.0f;
                this.l1 = true;
                invalidate();
            }
        }
    }

    public void a(int i3, int i4) {
        if (!isAttachedToWindow()) {
            if (this.a2 == null) {
                this.a2 = new h();
            }
            this.a2.b(i3);
            this.a2.a(i4);
            return;
        }
        s sVar = this.U0;
        if (sVar != null) {
            this.X0 = i3;
            this.Z0 = i4;
            sVar.a(i3, i4);
            this.c2.a(this.q0, this.U0.a(i3), this.U0.a(i4));
            g();
            this.h1 = 0.0f;
            i();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setTransition(s.b bVar) {
        this.U0.c(bVar);
        setState(j.SETUP);
        if (this.Y0 == this.U0.e()) {
            this.h1 = 1.0f;
            this.g1 = 1.0f;
            this.j1 = 1.0f;
        } else {
            this.h1 = 0.0f;
            this.g1 = 0.0f;
            this.j1 = 0.0f;
        }
        this.i1 = bVar.a(1) ? -1L : getNanoTime();
        int k = this.U0.k();
        int e2 = this.U0.e();
        if (k != this.X0 || e2 != this.Z0) {
            this.X0 = k;
            this.Z0 = e2;
            this.U0.a(this.X0, this.Z0);
            this.c2.a(this.q0, this.U0.a(this.X0), this.U0.a(this.Z0));
            this.c2.c(this.X0, this.Z0);
            this.c2.b();
            g();
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public void a(int i3, int i4, int i5) {
        setState(j.SETUP);
        this.Y0 = i3;
        this.X0 = -1;
        this.Z0 = -1;
        androidx.constraintlayout.widget.a aVar = this.y0;
        if (aVar != null) {
            aVar.b(i3, i4, i5);
            return;
        }
        s sVar = this.U0;
        if (sVar != null) {
            sVar.a(i3).b(this);
        }
    }

    /* loaded from: classes.dex */
    private class d {
        private static final int v = 16;

        /* renamed from: a  reason: collision with root package name */
        float[] f337a;

        /* renamed from: d  reason: collision with root package name */
        Path f340d;
        int q;
        int t;
        final int k = -21965;
        final int l = -2067046;
        final int m = -13391360;
        final int n = 1996488704;
        final int o = 10;
        Rect r = new Rect();
        boolean s = false;
        Paint e = new Paint();
        Paint f = new Paint();
        Paint g = new Paint();
        Paint h = new Paint();
        private float[] j = new float[8];
        Paint i = new Paint();
        DashPathEffect p = new DashPathEffect(new float[]{4.0f, 8.0f}, 0.0f);

        /* renamed from: c  reason: collision with root package name */
        float[] f339c = new float[100];

        /* renamed from: b  reason: collision with root package name */
        int[] f338b = new int[50];

        public d() {
            this.t = 1;
            this.e.setAntiAlias(true);
            this.e.setColor(-21965);
            this.e.setStrokeWidth(2.0f);
            this.e.setStyle(Paint.Style.STROKE);
            this.f.setAntiAlias(true);
            this.f.setColor(-2067046);
            this.f.setStrokeWidth(2.0f);
            this.f.setStyle(Paint.Style.STROKE);
            this.g.setAntiAlias(true);
            this.g.setColor(-13391360);
            this.g.setStrokeWidth(2.0f);
            this.g.setStyle(Paint.Style.STROKE);
            this.h.setAntiAlias(true);
            this.h.setColor(-13391360);
            this.h.setTextSize(MotionLayout.this.getContext().getResources().getDisplayMetrics().density * 12.0f);
            this.i.setAntiAlias(true);
            this.g.setPathEffect(this.p);
            if (this.s) {
                this.e.setStrokeWidth(8.0f);
                this.i.setStrokeWidth(8.0f);
                this.f.setStrokeWidth(8.0f);
                this.t = 4;
            }
        }

        private void b(Canvas canvas, int i, int i2, p pVar) {
            int i3;
            int i4;
            float f;
            float f2;
            int i5;
            View view = pVar.f396a;
            if (view != null) {
                int width = view.getWidth();
                i3 = pVar.f396a.getHeight();
                i4 = width;
            } else {
                i4 = 0;
                i3 = 0;
            }
            for (int i6 = 1; i6 < i2 - 1; i6++) {
                if (i != 4 || this.f338b[i6 - 1] != 0) {
                    float[] fArr = this.f339c;
                    int i7 = i6 * 2;
                    float f3 = fArr[i7];
                    float f4 = fArr[i7 + 1];
                    this.f340d.reset();
                    this.f340d.moveTo(f3, f4 + 10.0f);
                    this.f340d.lineTo(f3 + 10.0f, f4);
                    this.f340d.lineTo(f3, f4 - 10.0f);
                    this.f340d.lineTo(f3 - 10.0f, f4);
                    this.f340d.close();
                    int i8 = i6 - 1;
                    pVar.a(i8);
                    if (i == 4) {
                        int[] iArr = this.f338b;
                        if (iArr[i8] == 1) {
                            b(canvas, f3 - 0.0f, f4 - 0.0f);
                        } else if (iArr[i8] == 2) {
                            a(canvas, f3 - 0.0f, f4 - 0.0f);
                        } else if (iArr[i8] == 3) {
                            i5 = 3;
                            f2 = f4;
                            f = f3;
                            a(canvas, f3 - 0.0f, f4 - 0.0f, i4, i3);
                            canvas.drawPath(this.f340d, this.i);
                        }
                        f2 = f4;
                        f = f3;
                        i5 = 3;
                        canvas.drawPath(this.f340d, this.i);
                    } else {
                        f2 = f4;
                        f = f3;
                        i5 = 3;
                    }
                    if (i == 2) {
                        b(canvas, f - 0.0f, f2 - 0.0f);
                    }
                    if (i == i5) {
                        a(canvas, f - 0.0f, f2 - 0.0f);
                    }
                    if (i == 6) {
                        a(canvas, f - 0.0f, f2 - 0.0f, i4, i3);
                    }
                    canvas.drawPath(this.f340d, this.i);
                }
            }
            float[] fArr2 = this.f337a;
            if (fArr2.length > 1) {
                canvas.drawCircle(fArr2[0], fArr2[1], 8.0f, this.f);
                float[] fArr3 = this.f337a;
                canvas.drawCircle(fArr3[fArr3.length - 2], fArr3[fArr3.length - 1], 8.0f, this.f);
            }
        }

        private void c(Canvas canvas) {
            float[] fArr = this.f337a;
            float f = fArr[0];
            float f2 = fArr[1];
            float f3 = fArr[fArr.length - 2];
            float f4 = fArr[fArr.length - 1];
            canvas.drawLine(Math.min(f, f3), Math.max(f2, f4), Math.max(f, f3), Math.max(f2, f4), this.g);
            canvas.drawLine(Math.min(f, f3), Math.min(f2, f4), Math.min(f, f3), Math.max(f2, f4), this.g);
        }

        private void d(Canvas canvas) {
            float[] fArr = this.f337a;
            canvas.drawLine(fArr[0], fArr[1], fArr[fArr.length - 2], fArr[fArr.length - 1], this.g);
        }

        public void a(Canvas canvas, HashMap<View, p> hashMap, int i, int i2) {
            if (!(hashMap == null || hashMap.size() == 0)) {
                canvas.save();
                if (!MotionLayout.this.isInEditMode() && (i2 & 1) == 2) {
                    String str = MotionLayout.this.getContext().getResources().getResourceName(MotionLayout.this.Z0) + ":" + MotionLayout.this.getProgress();
                    canvas.drawText(str, 10.0f, MotionLayout.this.getHeight() - 30, this.h);
                    canvas.drawText(str, 11.0f, MotionLayout.this.getHeight() - 29, this.e);
                }
                for (p pVar : hashMap.values()) {
                    int a2 = pVar.a();
                    if (i2 > 0 && a2 == 0) {
                        a2 = 1;
                    }
                    if (a2 != 0) {
                        this.q = pVar.b(this.f339c, this.f338b);
                        if (a2 >= 1) {
                            int i3 = i / 16;
                            float[] fArr = this.f337a;
                            if (fArr == null || fArr.length != i3 * 2) {
                                this.f337a = new float[i3 * 2];
                                this.f340d = new Path();
                            }
                            int i4 = this.t;
                            canvas.translate(i4, i4);
                            this.e.setColor(1996488704);
                            this.i.setColor(1996488704);
                            this.f.setColor(1996488704);
                            this.g.setColor(1996488704);
                            pVar.b(this.f337a, i3);
                            a(canvas, a2, this.q, pVar);
                            this.e.setColor(-21965);
                            this.f.setColor(-2067046);
                            this.i.setColor(-2067046);
                            this.g.setColor(-13391360);
                            int i5 = this.t;
                            canvas.translate(-i5, -i5);
                            a(canvas, a2, this.q, pVar);
                            if (a2 == 5) {
                                a(canvas, pVar);
                            }
                        }
                    }
                }
                canvas.restore();
            }
        }

        private void b(Canvas canvas) {
            boolean z = false;
            boolean z2 = false;
            for (int i = 0; i < this.q; i++) {
                if (this.f338b[i] == 1) {
                    z = true;
                }
                if (this.f338b[i] == 2) {
                    z2 = true;
                }
            }
            if (z) {
                d(canvas);
            }
            if (z2) {
                c(canvas);
            }
        }

        public void a(Canvas canvas, int i, int i2, p pVar) {
            if (i == 4) {
                b(canvas);
            }
            if (i == 2) {
                d(canvas);
            }
            if (i == 3) {
                c(canvas);
            }
            a(canvas);
            b(canvas, i, i2, pVar);
        }

        private void b(Canvas canvas, float f, float f2) {
            float[] fArr = this.f337a;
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
            a(str, this.h);
            canvas.drawTextOnPath(str, path, (hypot2 / 2.0f) - (this.r.width() / 2), -20.0f, this.h);
            canvas.drawLine(f, f2, f10, f11, this.g);
        }

        private void a(Canvas canvas) {
            canvas.drawLines(this.f337a, this.e);
        }

        private void a(Canvas canvas, float f, float f2, float f3, float f4) {
            canvas.drawRect(f, f2, f3, f4, this.g);
            canvas.drawLine(f, f2, f3, f4, this.g);
        }

        void a(String str, Paint paint) {
            paint.getTextBounds(str, 0, str.length(), this.r);
        }

        private void a(Canvas canvas, float f, float f2) {
            float[] fArr = this.f337a;
            float f3 = fArr[0];
            float f4 = fArr[1];
            float f5 = fArr[fArr.length - 2];
            float f6 = fArr[fArr.length - 1];
            float min = Math.min(f3, f5);
            float max = Math.max(f4, f6);
            float min2 = f - Math.min(f3, f5);
            float max2 = Math.max(f4, f6) - f2;
            String str = "" + (((int) (((min2 * 100.0f) / Math.abs(f5 - f3)) + 0.5d)) / 100.0f);
            a(str, this.h);
            canvas.drawText(str, ((min2 / 2.0f) - (this.r.width() / 2)) + min, f2 - 20.0f, this.h);
            canvas.drawLine(f, f2, Math.min(f3, f5), f2, this.g);
            String str2 = "" + (((int) (((max2 * 100.0f) / Math.abs(f6 - f4)) + 0.5d)) / 100.0f);
            a(str2, this.h);
            canvas.drawText(str2, f + 5.0f, max - ((max2 / 2.0f) - (this.r.height() / 2)), this.h);
            canvas.drawLine(f, f2, f, Math.max(f4, f6), this.g);
        }

        private void a(Canvas canvas, float f, float f2, int i, int i2) {
            String str = "" + (((int) ((((f - (i / 2)) * 100.0f) / (MotionLayout.this.getWidth() - i)) + 0.5d)) / 100.0f);
            a(str, this.h);
            canvas.drawText(str, ((f / 2.0f) - (this.r.width() / 2)) + 0.0f, f2 - 20.0f, this.h);
            canvas.drawLine(f, f2, Math.min(0.0f, 1.0f), f2, this.g);
            String str2 = "" + (((int) ((((f2 - (i2 / 2)) * 100.0f) / (MotionLayout.this.getHeight() - i2)) + 0.5d)) / 100.0f);
            a(str2, this.h);
            canvas.drawText(str2, f + 5.0f, 0.0f - ((f2 / 2.0f) - (this.r.height() / 2)), this.h);
            canvas.drawLine(f, f2, f, Math.max(0.0f, 1.0f), this.g);
        }

        private void a(Canvas canvas, p pVar) {
            this.f340d.reset();
            for (int i = 0; i <= 50; i++) {
                pVar.a(i / 50, this.j, 0);
                Path path = this.f340d;
                float[] fArr = this.j;
                path.moveTo(fArr[0], fArr[1]);
                Path path2 = this.f340d;
                float[] fArr2 = this.j;
                path2.lineTo(fArr2[2], fArr2[3]);
                Path path3 = this.f340d;
                float[] fArr3 = this.j;
                path3.lineTo(fArr3[4], fArr3[5]);
                Path path4 = this.f340d;
                float[] fArr4 = this.j;
                path4.lineTo(fArr4[6], fArr4[7]);
                this.f340d.close();
            }
            this.e.setColor(1140850688);
            canvas.translate(2.0f, 2.0f);
            canvas.drawPath(this.f340d, this.e);
            canvas.translate(-2.0f, -2.0f);
            this.e.setColor(androidx.core.d.b.a.f878c);
            canvas.drawPath(this.f340d, this.e);
        }
    }

    public void a(float f2, float f3) {
        if (!isAttachedToWindow()) {
            if (this.a2 == null) {
                this.a2 = new h();
            }
            this.a2.a(f2);
            this.a2.b(f3);
            return;
        }
        setProgress(f2);
        setState(j.MOVING);
        this.W0 = f3;
        a(1.0f);
    }

    public MotionLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        a(attributeSet);
    }

    public void a(int i3, float f2, float f3) {
        if (this.U0 != null && this.h1 != f2) {
            this.s1 = true;
            this.e1 = getNanoTime();
            this.f1 = this.U0.d() / 1000.0f;
            this.j1 = f2;
            this.l1 = true;
            if (i3 == 0 || i3 == 1 || i3 == 2) {
                if (i3 == 1) {
                    f2 = 0.0f;
                } else if (i3 == 2) {
                    f2 = 1.0f;
                }
                this.t1.a(this.h1, f2, f3, this.f1, this.U0.g(), this.U0.h());
                int i4 = this.Y0;
                this.j1 = f2;
                this.Y0 = i4;
                this.V0 = this.t1;
            } else if (i3 != 3) {
                if (i3 == 4) {
                    this.u1.a(f3, this.h1, this.U0.g());
                    this.V0 = this.u1;
                } else if (i3 == 5) {
                    if (a(f3, this.h1, this.U0.g())) {
                        this.u1.a(f3, this.h1, this.U0.g());
                        this.V0 = this.u1;
                    } else {
                        this.t1.a(this.h1, f2, f3, this.f1, this.U0.g(), this.U0.h());
                        this.W0 = 0.0f;
                        int i5 = this.Y0;
                        this.j1 = f2;
                        this.Y0 = i5;
                        this.V0 = this.t1;
                    }
                }
            }
            this.k1 = false;
            this.e1 = getNanoTime();
            invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(boolean z) {
        float f2;
        boolean z2;
        int i3;
        if (this.i1 == -1) {
            this.i1 = getNanoTime();
        }
        float f3 = this.h1;
        if (f3 > 0.0f && f3 < 1.0f) {
            this.Y0 = -1;
        }
        boolean z3 = false;
        if (this.G1 || (this.l1 && (z || this.j1 != this.h1))) {
            float signum = Math.signum(this.j1 - this.h1);
            long nanoTime = getNanoTime();
            if (!(this.V0 instanceof q)) {
                f2 = ((((float) (nanoTime - this.i1)) * signum) * 1.0E-9f) / this.f1;
                this.W0 = f2;
            } else {
                f2 = 0.0f;
            }
            float f4 = this.h1 + f2;
            if (this.k1) {
                f4 = this.j1;
            }
            int i4 = (signum > 0.0f ? 1 : (signum == 0.0f ? 0 : -1));
            if ((i4 <= 0 || f4 < this.j1) && (signum > 0.0f || f4 > this.j1)) {
                z2 = false;
            } else {
                f4 = this.j1;
                this.l1 = false;
                z2 = true;
            }
            this.h1 = f4;
            this.g1 = f4;
            this.i1 = nanoTime;
            Interpolator interpolator = this.V0;
            if (interpolator != null && !z2) {
                if (this.s1) {
                    f4 = interpolator.getInterpolation(((float) (nanoTime - this.e1)) * 1.0E-9f);
                    this.h1 = f4;
                    this.i1 = nanoTime;
                    Interpolator interpolator2 = this.V0;
                    if (interpolator2 instanceof q) {
                        float a2 = ((q) interpolator2).a();
                        this.W0 = a2;
                        if (Math.abs(a2) * this.f1 <= y2) {
                            this.l1 = false;
                        }
                        if (a2 > 0.0f && f4 >= 1.0f) {
                            this.h1 = 1.0f;
                            this.l1 = false;
                            f4 = 1.0f;
                        }
                        if (a2 < 0.0f && f4 <= 0.0f) {
                            this.h1 = 0.0f;
                            this.l1 = false;
                            f4 = 0.0f;
                        }
                    }
                } else {
                    float interpolation = interpolator.getInterpolation(f4);
                    Interpolator interpolator3 = this.V0;
                    if (interpolator3 instanceof q) {
                        this.W0 = ((q) interpolator3).a();
                    } else {
                        this.W0 = ((interpolator3.getInterpolation(f4 + f2) - interpolation) * signum) / f2;
                    }
                    f4 = interpolation;
                }
            }
            if (Math.abs(this.W0) > y2) {
                setState(j.MOVING);
            }
            if ((i4 > 0 && f4 >= this.j1) || (signum <= 0.0f && f4 <= this.j1)) {
                f4 = this.j1;
                this.l1 = false;
            }
            int i5 = (f4 > 1.0f ? 1 : (f4 == 1.0f ? 0 : -1));
            if (i5 >= 0 || f4 <= 0.0f) {
                this.l1 = false;
                setState(j.FINISHED);
            }
            int childCount = getChildCount();
            this.G1 = false;
            long nanoTime2 = getNanoTime();
            this.X1 = f4;
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = getChildAt(i6);
                p pVar = this.d1.get(childAt);
                if (pVar != null) {
                    this.G1 = pVar.a(childAt, f4, nanoTime2, this.Y1) | this.G1;
                }
            }
            boolean z4 = (i4 > 0 && f4 >= this.j1) || (signum <= 0.0f && f4 <= this.j1);
            if (!this.G1 && !this.l1 && z4) {
                setState(j.FINISHED);
            }
            if (this.Q1) {
                requestLayout();
            }
            this.G1 = (!z4) | this.G1;
            if (!(f4 > 0.0f || (i3 = this.X0) == -1 || this.Y0 == i3)) {
                this.Y0 = i3;
                this.U0.a(i3).a(this);
                setState(j.FINISHED);
                z3 = true;
            }
            if (f4 >= 1.0d) {
                int i7 = this.Y0;
                int i8 = this.Z0;
                if (i7 != i8) {
                    this.Y0 = i8;
                    this.U0.a(i8).a(this);
                    setState(j.FINISHED);
                    z3 = true;
                }
            }
            if (this.G1 || this.l1) {
                invalidate();
            } else if ((i4 > 0 && i5 == 0) || (signum < 0.0f && f4 == 0.0f)) {
                setState(j.FINISHED);
            }
            if ((!this.G1 && this.l1 && i4 > 0 && i5 == 0) || (signum < 0.0f && f4 == 0.0f)) {
                e();
            }
        }
        float f5 = this.h1;
        if (f5 >= 1.0f) {
            if (this.Y0 != this.Z0) {
                z3 = true;
            }
            this.Y0 = this.Z0;
        } else if (f5 <= 0.0f) {
            if (this.Y0 != this.X0) {
                z3 = true;
            }
            this.Y0 = this.X0;
        }
        this.d2 |= z3;
        if (z3 && !this.Z1) {
            requestLayout();
        }
        this.g1 = this.h1;
    }

    void a(float f2) {
        if (this.U0 != null) {
            float f3 = this.h1;
            float f4 = this.g1;
            if (f3 != f4 && this.k1) {
                this.h1 = f4;
            }
            float f5 = this.h1;
            if (f5 != f2) {
                this.s1 = false;
                this.j1 = f2;
                this.f1 = this.U0.d() / 1000.0f;
                setProgress(this.j1);
                this.V0 = this.U0.f();
                this.k1 = false;
                this.e1 = getNanoTime();
                this.l1 = true;
                this.g1 = f5;
                this.h1 = f5;
                invalidate();
            }
        }
    }

    public MotionLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        a(attributeSet);
    }

    public void a(View view, float f2, float f3, float[] fArr, int i3) {
        float f4 = this.W0;
        float f5 = this.h1;
        if (this.V0 != null) {
            float signum = Math.signum(this.j1 - f5);
            float interpolation = this.V0.getInterpolation(this.h1 + y2);
            float interpolation2 = this.V0.getInterpolation(this.h1);
            f4 = (signum * ((interpolation - interpolation2) / y2)) / this.f1;
            f5 = interpolation2;
        }
        Interpolator interpolator = this.V0;
        if (interpolator instanceof q) {
            f4 = ((q) interpolator).a();
        }
        p pVar = this.d1.get(view);
        if ((i3 & 1) == 0) {
            pVar.a(f5, view.getWidth(), view.getHeight(), f2, f3, fArr);
        } else {
            pVar.a(f5, f2, f3, fArr);
        }
        if (i3 < 2) {
            fArr[0] = fArr[0] * f4;
            fArr[1] = fArr[1] * f4;
        }
    }

    @Override // androidx.core.view.u
    public boolean a(View view, View view2, int i3, int i4) {
        s.b bVar;
        s sVar = this.U0;
        return (sVar == null || (bVar = sVar.f402c) == null || bVar.k() == null || (this.U0.f402c.k().b() & 2) != 0) ? false : true;
    }

    @Override // androidx.core.view.u
    public void a(View view, int i3) {
        s sVar = this.U0;
        if (sVar != null) {
            float f2 = this.C1;
            float f3 = this.F1;
            sVar.c(f2 / f3, this.D1 / f3);
        }
    }

    @Override // androidx.core.view.v
    public void a(View view, int i3, int i4, int i5, int i6, int i7, int[] iArr) {
        if (!(!this.B1 && i3 == 0 && i4 == 0)) {
            iArr[0] = iArr[0] + i5;
            iArr[1] = iArr[1] + i6;
        }
        this.B1 = false;
    }

    @Override // androidx.core.view.u
    public void a(View view, int i3, int i4, int[] iArr, int i5) {
        s.b bVar;
        w k;
        int g2;
        s sVar = this.U0;
        if (sVar != null && (bVar = sVar.f402c) != null && bVar.l()) {
            s.b bVar2 = this.U0.f402c;
            if (bVar2 == null || !bVar2.l() || (k = bVar2.k()) == null || (g2 = k.g()) == -1 || view.getId() == g2) {
                s sVar2 = this.U0;
                if (sVar2 != null && sVar2.i()) {
                    float f2 = this.g1;
                    if ((f2 == 1.0f || f2 == 0.0f) && view.canScrollVertically(-1)) {
                        return;
                    }
                }
                if (!(bVar2.k() == null || (this.U0.f402c.k().b() & 1) == 0)) {
                    float a2 = this.U0.a(i3, i4);
                    if ((this.h1 <= 0.0f && a2 < 0.0f) || (this.h1 >= 1.0f && a2 > 0.0f)) {
                        if (Build.VERSION.SDK_INT >= 21) {
                            view.setNestedScrollingEnabled(false);
                            view.post(new a(view));
                            return;
                        }
                        return;
                    }
                }
                float f3 = this.g1;
                long nanoTime = getNanoTime();
                float f4 = i3;
                this.C1 = f4;
                float f5 = i4;
                this.D1 = f5;
                this.F1 = (float) ((nanoTime - this.E1) * 1.0E-9d);
                this.E1 = nanoTime;
                this.U0.b(f4, f5);
                if (f3 != this.g1) {
                    iArr[0] = i3;
                    iArr[1] = i4;
                }
                b(false);
                if (iArr[0] != 0 || iArr[1] != 0) {
                    this.B1 = true;
                }
            }
        }
    }

    private void a(AttributeSet attributeSet) {
        s sVar;
        p2 = isInEditMode();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.MotionLayout);
            int indexCount = obtainStyledAttributes.getIndexCount();
            boolean z = true;
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = obtainStyledAttributes.getIndex(i3);
                if (index == R.styleable.MotionLayout_layoutDescription) {
                    this.U0 = new s(getContext(), this, obtainStyledAttributes.getResourceId(index, -1));
                } else if (index == R.styleable.MotionLayout_currentState) {
                    this.Y0 = obtainStyledAttributes.getResourceId(index, -1);
                } else if (index == R.styleable.MotionLayout_motionProgress) {
                    this.j1 = obtainStyledAttributes.getFloat(index, 0.0f);
                    this.l1 = true;
                } else if (index == R.styleable.MotionLayout_applyMotionScene) {
                    z = obtainStyledAttributes.getBoolean(index, z);
                } else if (index == R.styleable.MotionLayout_showPaths) {
                    if (this.q1 == 0) {
                        this.q1 = obtainStyledAttributes.getBoolean(index, false) ? 2 : 0;
                    }
                } else if (index == R.styleable.MotionLayout_motionDebug) {
                    this.q1 = obtainStyledAttributes.getInt(index, 0);
                }
            }
            obtainStyledAttributes.recycle();
            if (this.U0 == null) {
                Log.e(n2, "WARNING NO app:layoutDescription tag");
            }
            if (!z) {
                this.U0 = null;
            }
        }
        if (this.q1 != 0) {
            k();
        }
        if (this.Y0 == -1 && (sVar = this.U0) != null) {
            this.Y0 = sVar.k();
            this.X0 = this.U0.k();
            this.Z0 = this.U0.e();
        }
    }

    private void b(int i3, androidx.constraintlayout.widget.c cVar) {
        String a2 = androidx.constraintlayout.motion.widget.c.a(getContext(), i3);
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            int id = childAt.getId();
            if (id == -1) {
                Log.w(n2, "CHECK: " + a2 + " ALL VIEWS SHOULD HAVE ID's " + childAt.getClass().getName() + " does not!");
            }
            if (cVar.c(id) == null) {
                Log.w(n2, "CHECK: " + a2 + " NO CONSTRAINTS for " + androidx.constraintlayout.motion.widget.c.a(childAt));
            }
        }
        int[] b2 = cVar.b();
        for (int i5 = 0; i5 < b2.length; i5++) {
            int i6 = b2[i5];
            String a3 = androidx.constraintlayout.motion.widget.c.a(getContext(), i6);
            if (findViewById(b2[i5]) == null) {
                Log.w(n2, "CHECK: " + a2 + " NO View matches id " + a3);
            }
            if (cVar.d(i6) == -1) {
                Log.w(n2, "CHECK: " + a2 + "(" + a3 + ") no LAYOUT_HEIGHT");
            }
            if (cVar.i(i6) == -1) {
                Log.w(n2, "CHECK: " + a2 + "(" + a3 + ") no LAYOUT_HEIGHT");
            }
        }
    }

    public boolean b(i iVar) {
        ArrayList<i> arrayList = this.J1;
        if (arrayList == null) {
            return false;
        }
        return arrayList.remove(iVar);
    }

    private void a(s.b bVar) {
        Log.v(n2, "CHECK: transition = " + bVar.a(getContext()));
        Log.v(n2, "CHECK: transition.setDuration = " + bVar.b());
        if (bVar.j() == bVar.c()) {
            Log.e(n2, "CHECK: start and end constraint set should not be the same!");
        }
    }

    protected void b() {
        int i3;
        ArrayList<i> arrayList;
        if ((this.n1 != null || ((arrayList = this.J1) != null && !arrayList.isEmpty())) && this.N1 == -1) {
            this.N1 = this.Y0;
            if (!this.g2.isEmpty()) {
                ArrayList<Integer> arrayList2 = this.g2;
                i3 = arrayList2.get(arrayList2.size() - 1).intValue();
            } else {
                i3 = -1;
            }
            int i4 = this.Y0;
            if (!(i3 == i4 || i4 == -1)) {
                this.g2.add(Integer.valueOf(i4));
            }
        }
        p();
    }

    private boolean a(float f2, float f3, View view, MotionEvent motionEvent) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                if (a(view.getLeft() + f2, view.getTop() + f3, viewGroup.getChildAt(i3), motionEvent)) {
                    return true;
                }
            }
        }
        this.e2.set(view.getLeft() + f2, view.getTop() + f3, f2 + view.getRight(), f3 + view.getBottom());
        if (motionEvent.getAction() == 0) {
            if (this.e2.contains(motionEvent.getX(), motionEvent.getY()) && view.onTouchEvent(motionEvent)) {
                return true;
            }
        } else if (view.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(int i3, float f2, float f3, float f4, float[] fArr) {
        String str;
        HashMap<View, p> hashMap = this.d1;
        View a2 = a(i3);
        p pVar = hashMap.get(a2);
        if (pVar != null) {
            pVar.a(f2, f3, f4, fArr);
            float y = a2.getY();
            int i4 = ((f2 - this.o1) > 0.0f ? 1 : ((f2 - this.o1) == 0.0f ? 0 : -1));
            this.o1 = f2;
            this.p1 = y;
            return;
        }
        if (a2 == null) {
            str = "" + i3;
        } else {
            str = a2.getContext().getResources().getResourceName(i3);
        }
        Log.w(n2, "WARNING could not find view id " + str);
    }

    public void a(i iVar) {
        if (this.J1 == null) {
            this.J1 = new ArrayList<>();
        }
        this.J1.add(iVar);
    }

    public void a(int i3, boolean z, float f2) {
        i iVar = this.n1;
        if (iVar != null) {
            iVar.a(this, i3, z, f2);
        }
        ArrayList<i> arrayList = this.J1;
        if (arrayList != null) {
            Iterator<i> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().a(this, i3, z, f2);
            }
        }
    }

    public void a(int i3, androidx.constraintlayout.widget.c cVar) {
        s sVar = this.U0;
        if (sVar != null) {
            sVar.a(i3, cVar);
        }
        j();
        if (this.Y0 == i3) {
            cVar.b(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int a(String str) {
        s sVar = this.U0;
        if (sVar == null) {
            return 0;
        }
        return sVar.a(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(boolean z) {
        s sVar = this.U0;
        if (sVar != null) {
            sVar.a(z);
        }
    }

    private void a(MotionLayout motionLayout, int i3, int i4) {
        i iVar = this.n1;
        if (iVar != null) {
            iVar.a(this, i3, i4);
        }
        ArrayList<i> arrayList = this.J1;
        if (arrayList != null) {
            Iterator<i> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().a(motionLayout, i3, i4);
            }
        }
    }
}
