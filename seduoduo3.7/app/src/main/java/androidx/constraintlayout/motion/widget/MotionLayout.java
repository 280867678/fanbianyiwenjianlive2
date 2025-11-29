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
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.motion.utils.StopLogic;
import androidx.constraintlayout.motion.widget.MotionScene;
import androidx.constraintlayout.solver.widgets.Barrier;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.solver.widgets.Flow;
import androidx.constraintlayout.solver.widgets.Guideline;
import androidx.constraintlayout.solver.widgets.Helper;
import androidx.constraintlayout.solver.widgets.HelperWidget;
import androidx.constraintlayout.solver.widgets.VirtualLayout;
import androidx.constraintlayout.widget.C0220R;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintLayoutStates;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.constraintlayout.widget.Constraints;
import androidx.constraintlayout.widget.StateSet;
import androidx.core.view.NestedScrollingParent3;
import com.tencent.smtt.sdk.WebView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes.dex */
public class MotionLayout extends ConstraintLayout implements NestedScrollingParent3 {

    /* renamed from: y */
    public static boolean f1851y;

    /* renamed from: A */
    public Interpolator f1852A;

    /* renamed from: Aa */
    public int f1853Aa;

    /* renamed from: Ba */
    public int f1855Ba;

    /* renamed from: Ca */
    public int f1857Ca;

    /* renamed from: Da */
    public int f1859Da;

    /* renamed from: Ea */
    public int f1861Ea;

    /* renamed from: Fa */
    public float f1863Fa;

    /* renamed from: Ia */
    public StateCache f1869Ia;

    /* renamed from: N */
    public long f1878N;

    /* renamed from: P */
    public boolean f1882P;

    /* renamed from: S */
    public TransitionListener f1885S;

    /* renamed from: T */
    public float f1886T;

    /* renamed from: U */
    public float f1887U;

    /* renamed from: W */
    public DevModeDraw f1889W;

    /* renamed from: da */
    public DesignTool f1893da;

    /* renamed from: fa */
    public int f1895fa;

    /* renamed from: ga */
    public int f1896ga;

    /* renamed from: ha */
    public int f1897ha;

    /* renamed from: ia */
    public int f1898ia;

    /* renamed from: ka */
    public float f1900ka;

    /* renamed from: la */
    public float f1901la;

    /* renamed from: ma */
    public long f1902ma;

    /* renamed from: na */
    public float f1903na;

    /* renamed from: z */
    public MotionScene f1915z;

    /* renamed from: za */
    public int f1916za;

    /* renamed from: B */
    public float f1854B = 0.0f;

    /* renamed from: C */
    public int f1856C = -1;

    /* renamed from: D */
    public int f1858D = -1;

    /* renamed from: E */
    public int f1860E = -1;

    /* renamed from: F */
    public int f1862F = 0;

    /* renamed from: G */
    public int f1864G = 0;

    /* renamed from: H */
    public boolean f1866H = true;

    /* renamed from: I */
    public HashMap<View, MotionController> f1868I = new HashMap<>();

    /* renamed from: J */
    public long f1870J = 0;

    /* renamed from: K */
    public float f1872K = 1.0f;

    /* renamed from: L */
    public float f1874L = 0.0f;

    /* renamed from: M */
    public float f1876M = 0.0f;

    /* renamed from: O */
    public float f1880O = 0.0f;

    /* renamed from: Q */
    public boolean f1883Q = false;

    /* renamed from: R */
    public boolean f1884R = false;

    /* renamed from: V */
    public int f1888V = 0;

    /* renamed from: aa */
    public boolean f1890aa = false;

    /* renamed from: ba */
    public StopLogic f1891ba = new StopLogic();

    /* renamed from: ca */
    public DecelerateInterpolator f1892ca = new DecelerateInterpolator();

    /* renamed from: ea */
    public boolean f1894ea = true;

    /* renamed from: ja */
    public boolean f1899ja = false;

    /* renamed from: oa */
    public boolean f1904oa = false;

    /* renamed from: pa */
    public ArrayList<MotionHelper> f1905pa = null;

    /* renamed from: qa */
    public ArrayList<MotionHelper> f1906qa = null;

    /* renamed from: ra */
    public ArrayList<TransitionListener> f1907ra = null;

    /* renamed from: sa */
    public int f1908sa = 0;

    /* renamed from: ta */
    public long f1909ta = -1;

    /* renamed from: ua */
    public float f1910ua = 0.0f;

    /* renamed from: va */
    public int f1911va = 0;

    /* renamed from: wa */
    public float f1912wa = 0.0f;

    /* renamed from: xa */
    public boolean f1913xa = false;

    /* renamed from: ya */
    public boolean f1914ya = false;

    /* renamed from: Ga */
    public KeyCache f1865Ga = new KeyCache();

    /* renamed from: Ha */
    public boolean f1867Ha = false;

    /* renamed from: Ja */
    public TransitionState f1871Ja = TransitionState.UNDEFINED;

    /* renamed from: Ka */
    public Model f1873Ka = new Model();

    /* renamed from: La */
    public boolean f1875La = false;

    /* renamed from: Ma */
    public RectF f1877Ma = new RectF();

    /* renamed from: Na */
    public View f1879Na = null;

    /* renamed from: Oa */
    public ArrayList<Integer> f1881Oa = new ArrayList<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.motion.widget.MotionLayout$2 */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C01972 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f1918a = new int[TransitionState.values().length];

        static {
            try {
                f1918a[TransitionState.UNDEFINED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1918a[TransitionState.SETUP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1918a[TransitionState.MOVING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1918a[TransitionState.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public interface MotionTracker {
        /* renamed from: a */
        void mo41102a();

        /* renamed from: a */
        void mo41101a(int i);

        /* renamed from: a */
        void mo41100a(MotionEvent motionEvent);

        /* renamed from: b */
        float mo41099b();

        /* renamed from: c */
        float mo41098c();
    }

    /* loaded from: classes.dex */
    public interface TransitionListener {
        /* renamed from: a */
        void mo40950a(MotionLayout motionLayout, int i);

        /* renamed from: a */
        void mo40949a(MotionLayout motionLayout, int i, int i2);

        /* renamed from: a */
        void mo40948a(MotionLayout motionLayout, int i, int i2, float f);

        /* renamed from: a */
        void mo40947a(MotionLayout motionLayout, int i, boolean z, float f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public enum TransitionState {
        UNDEFINED,
        SETUP,
        MOVING,
        FINISHED
    }

    public MotionLayout(@NonNull Context context) {
        super(context);
        m41166a((AttributeSet) null);
    }

    /* renamed from: a */
    public static boolean m41174a(float f, float f2, float f3) {
        if (f > 0.0f) {
            float f4 = f / f3;
            return f2 + ((f * f4) - (((f3 * f4) * f4) / 2.0f)) > 1.0f;
        }
        float f5 = (-f) / f3;
        return f2 + ((f * f5) + (((f3 * f5) * f5) / 2.0f)) < 0.0f;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* renamed from: a */
    public void mo39233a(View view, int i, int i2, int i3, int i4, int i5) {
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* renamed from: a */
    public void mo39229a(View view, View view2, int i, int i2) {
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        long j;
        m41159a(false);
        super.dispatchDraw(canvas);
        if (this.f1915z != null) {
            if ((this.f1888V & 1) == 1 && !isInEditMode()) {
                this.f1908sa++;
                long nanoTime = getNanoTime();
                long j2 = this.f1909ta;
                if (j2 != -1) {
                    if (nanoTime - j2 > 200000000) {
                        this.f1910ua = ((int) ((this.f1908sa / (((float) j) * 1.0E-9f)) * 100.0f)) / 100.0f;
                        this.f1908sa = 0;
                        this.f1909ta = nanoTime;
                    }
                } else {
                    this.f1909ta = nanoTime;
                }
                Paint paint = new Paint();
                paint.setTextSize(42.0f);
                StringBuilder sb = new StringBuilder();
                sb.append(this.f1910ua + " fps " + Debug.m41359a(this, this.f1856C) + " -> ");
                sb.append(Debug.m41359a(this, this.f1860E));
                sb.append(" (progress: ");
                sb.append(((int) (getProgress() * 1000.0f)) / 10.0f);
                sb.append(" ) state=");
                int i = this.f1858D;
                sb.append(i == -1 ? "undefined" : Debug.m41359a(this, i));
                String sb2 = sb.toString();
                paint.setColor(WebView.NIGHT_MODE_COLOR);
                canvas.drawText(sb2, 11.0f, getHeight() - 29, paint);
                paint.setColor(-7864184);
                canvas.drawText(sb2, 10.0f, getHeight() - 30, paint);
            }
            if (this.f1888V > 1) {
                if (this.f1889W == null) {
                    this.f1889W = new DevModeDraw();
                }
                this.f1889W.m41118a(canvas, this.f1868I, this.f1915z.m41045d(), this.f1888V);
            }
        }
    }

    public int[] getConstraintSetIds() {
        MotionScene motionScene = this.f1915z;
        if (motionScene == null) {
            return null;
        }
        return motionScene.m41055b();
    }

    public int getCurrentState() {
        return this.f1858D;
    }

    public ArrayList<MotionScene.Transition> getDefinedTransitions() {
        MotionScene motionScene = this.f1915z;
        if (motionScene == null) {
            return null;
        }
        return motionScene.m41049c();
    }

    public DesignTool getDesignTool() {
        if (this.f1893da == null) {
            this.f1893da = new DesignTool(this);
        }
        return this.f1893da;
    }

    public int getEndState() {
        return this.f1860E;
    }

    public long getNanoTime() {
        return System.nanoTime();
    }

    public float getProgress() {
        return this.f1876M;
    }

    public int getStartState() {
        return this.f1856C;
    }

    public float getTargetPosition() {
        return this.f1880O;
    }

    public Bundle getTransitionState() {
        if (this.f1869Ia == null) {
            this.f1869Ia = new StateCache();
        }
        this.f1869Ia.m41089c();
        return this.f1869Ia.m41092b();
    }

    public long getTransitionTimeMs() {
        MotionScene motionScene = this.f1915z;
        if (motionScene != null) {
            this.f1872K = motionScene.m41045d() / 1000.0f;
        }
        return this.f1872K * 1000.0f;
    }

    public float getVelocity() {
        return this.f1854B;
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        if (Build.VERSION.SDK_INT >= 19) {
            return super.isAttachedToWindow();
        }
        return getWindowToken() != null;
    }

    /* renamed from: l */
    public final void m41131l() {
        MotionScene motionScene = this.f1915z;
        if (motionScene != null) {
            if (motionScene.m41051b(this, this.f1858D)) {
                requestLayout();
                return;
            }
            int i = this.f1858D;
            if (i != -1) {
                this.f1915z.m41060a(this, i);
            }
            if (this.f1915z.m41030n()) {
                this.f1915z.m41031m();
            }
        }
    }

    /* renamed from: m */
    public final void m41130m() {
        ArrayList<TransitionListener> arrayList;
        if (this.f1885S != null || ((arrayList = this.f1907ra) != null && !arrayList.isEmpty())) {
            this.f1913xa = false;
            Iterator<Integer> it = this.f1881Oa.iterator();
            while (it.hasNext()) {
                Integer next = it.next();
                TransitionListener transitionListener = this.f1885S;
                if (transitionListener != null) {
                    transitionListener.mo40950a(this, next.intValue());
                }
                ArrayList<TransitionListener> arrayList2 = this.f1907ra;
                if (arrayList2 != null) {
                    Iterator<TransitionListener> it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        it2.next().mo40950a(this, next.intValue());
                    }
                }
            }
            this.f1881Oa.clear();
        }
    }

    /* renamed from: n */
    public void m41129n() {
        this.f1873Ka.m41105b();
        invalidate();
    }

    /* renamed from: o */
    public final void m41128o() {
        int childCount = getChildCount();
        this.f1873Ka.m41111a();
        boolean z = true;
        this.f1883Q = true;
        int width = getWidth();
        int height = getHeight();
        int a = this.f1915z.m41072a();
        int i = 0;
        if (a != -1) {
            for (int i2 = 0; i2 < childCount; i2++) {
                MotionController motionController = this.f1868I.get(getChildAt(i2));
                if (motionController != null) {
                    motionController.m41185b(a);
                }
            }
        }
        for (int i3 = 0; i3 < childCount; i3++) {
            MotionController motionController2 = this.f1868I.get(getChildAt(i3));
            if (motionController2 != null) {
                this.f1915z.m41062a(motionController2);
                motionController2.m41195a(width, height, this.f1872K, getNanoTime());
            }
        }
        float j = this.f1915z.m41034j();
        if (j != 0.0f) {
            boolean z2 = ((double) j) < 0.0d;
            float abs = Math.abs(j);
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
                MotionController motionController3 = this.f1868I.get(getChildAt(i4));
                if (!Float.isNaN(motionController3.f1831k)) {
                    break;
                }
                float b = motionController3.m41186b();
                float c = motionController3.m41181c();
                float f5 = z2 ? c - b : c + b;
                f3 = Math.min(f3, f5);
                f4 = Math.max(f4, f5);
                i4++;
            }
            if (z) {
                for (int i5 = 0; i5 < childCount; i5++) {
                    MotionController motionController4 = this.f1868I.get(getChildAt(i5));
                    if (!Float.isNaN(motionController4.f1831k)) {
                        f2 = Math.min(f2, motionController4.f1831k);
                        f = Math.max(f, motionController4.f1831k);
                    }
                }
                while (i < childCount) {
                    MotionController motionController5 = this.f1868I.get(getChildAt(i));
                    if (!Float.isNaN(motionController5.f1831k)) {
                        motionController5.f1833m = 1.0f / (1.0f - abs);
                        if (z2) {
                            motionController5.f1832l = abs - (((f - motionController5.f1831k) / (f - f2)) * abs);
                        } else {
                            motionController5.f1832l = abs - (((motionController5.f1831k - f2) * abs) / (f - f2));
                        }
                    }
                    i++;
                }
                return;
            }
            while (i < childCount) {
                MotionController motionController6 = this.f1868I.get(getChildAt(i));
                float b2 = motionController6.m41186b();
                float c2 = motionController6.m41181c();
                float f6 = z2 ? c2 - b2 : c2 + b2;
                motionController6.f1833m = 1.0f / (1.0f - abs);
                motionController6.f1832l = abs - (((f6 - f3) * abs) / (f4 - f3));
                i++;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int i;
        super.onAttachedToWindow();
        MotionScene motionScene = this.f1915z;
        if (!(motionScene == null || (i = this.f1858D) == -1)) {
            ConstraintSet a = motionScene.m41070a(i);
            this.f1915z.m41061a(this);
            if (a != null) {
                a.m40479b(this);
            }
            this.f1856C = this.f1858D;
        }
        m41131l();
        StateCache stateCache = this.f1869Ia;
        if (stateCache != null) {
            stateCache.m41096a();
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        MotionScene.Transition transition;
        TouchResponse e;
        int e2;
        RectF b;
        MotionScene motionScene = this.f1915z;
        if (motionScene != null && this.f1866H && (transition = motionScene.f1981c) != null && transition.m41010f() && (e = transition.m41012e()) != null && ((motionEvent.getAction() != 0 || (b = e.m40959b(this, new RectF())) == null || b.contains(motionEvent.getX(), motionEvent.getY())) && (e2 = e.m40954e()) != -1)) {
            View view = this.f1879Na;
            if (view == null || view.getId() != e2) {
                this.f1879Na = findViewById(e2);
            }
            View view2 = this.f1879Na;
            if (view2 != null) {
                this.f1877Ma.set(view2.getLeft(), this.f1879Na.getTop(), this.f1879Na.getRight(), this.f1879Na.getBottom());
                if (this.f1877Ma.contains(motionEvent.getX(), motionEvent.getY()) && !m41173a(0.0f, 0.0f, this.f1879Na, motionEvent)) {
                    return onTouchEvent(motionEvent);
                }
            }
        }
        return false;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.f1867Ha = true;
        try {
            if (this.f1915z == null) {
                super.onLayout(z, i, i2, i3, i4);
                return;
            }
            int i5 = i3 - i;
            int i6 = i4 - i2;
            if (!(this.f1897ha == i5 && this.f1898ia == i6)) {
                m41129n();
                m41159a(true);
            }
            this.f1897ha = i5;
            this.f1898ia = i6;
            this.f1895fa = i5;
            this.f1896ga = i6;
        } finally {
            this.f1867Ha = false;
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public void onMeasure(int i, int i2) {
        if (this.f1915z == null) {
            super.onMeasure(i, i2);
            return;
        }
        boolean z = false;
        boolean z2 = (this.f1862F == i && this.f1864G == i2) ? false : true;
        if (this.f1875La) {
            this.f1875La = false;
            m41131l();
            m41130m();
            z2 = true;
        }
        if (this.f2664h) {
            z2 = true;
        }
        this.f1862F = i;
        this.f1864G = i2;
        int k = this.f1915z.m41033k();
        int e = this.f1915z.m41042e();
        if ((z2 || this.f1873Ka.m41110a(k, e)) && this.f1856C != -1) {
            super.onMeasure(i, i2);
            this.f1873Ka.m41106a(this.f2659c, this.f1915z.m41070a(k), this.f1915z.m41070a(e));
            this.f1873Ka.m41105b();
            this.f1873Ka.m41103c(k, e);
        } else {
            z = true;
        }
        if (this.f1914ya || z) {
            int paddingTop = getPaddingTop() + getPaddingBottom();
            int A = this.f2659c.m40821A() + getPaddingLeft() + getPaddingRight();
            int k2 = this.f2659c.m40768k() + paddingTop;
            int i3 = this.f1859Da;
            if (i3 == Integer.MIN_VALUE || i3 == 0) {
                int i4 = this.f1916za;
                A = (int) (i4 + (this.f1863Fa * (this.f1855Ba - i4)));
                requestLayout();
            }
            int i5 = this.f1861Ea;
            if (i5 == Integer.MIN_VALUE || i5 == 0) {
                int i6 = this.f1853Aa;
                k2 = (int) (i6 + (this.f1863Fa * (this.f1857Ca - i6)));
                requestLayout();
            }
            setMeasuredDimension(A, k2);
        }
        m41143g();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i) {
        MotionScene motionScene = this.f1915z;
        if (motionScene != null) {
            motionScene.m41056a(m40529a());
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        MotionScene motionScene = this.f1915z;
        if (motionScene == null || !this.f1866H || !motionScene.m41030n()) {
            return super.onTouchEvent(motionEvent);
        }
        MotionScene.Transition transition = this.f1915z.f1981c;
        if (transition != null && !transition.m41010f()) {
            return super.onTouchEvent(motionEvent);
        }
        this.f1915z.m41063a(motionEvent, getCurrentState(), this);
        return true;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        if (view instanceof MotionHelper) {
            MotionHelper motionHelper = (MotionHelper) view;
            if (this.f1907ra == null) {
                this.f1907ra = new ArrayList<>();
            }
            this.f1907ra.add(motionHelper);
            if (motionHelper.m41177d()) {
                if (this.f1905pa == null) {
                    this.f1905pa = new ArrayList<>();
                }
                this.f1905pa.add(motionHelper);
            }
            if (motionHelper.m41178c()) {
                if (this.f1906qa == null) {
                    this.f1906qa = new ArrayList<>();
                }
                this.f1906qa.add(motionHelper);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        ArrayList<MotionHelper> arrayList = this.f1905pa;
        if (arrayList != null) {
            arrayList.remove(view);
        }
        ArrayList<MotionHelper> arrayList2 = this.f1906qa;
        if (arrayList2 != null) {
            arrayList2.remove(view);
        }
    }

    /* renamed from: p */
    public void m41127p() {
        m41176a(1.0f);
    }

    /* renamed from: q */
    public void m41126q() {
        m41176a(0.0f);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View, android.view.ViewParent
    public void requestLayout() {
        MotionScene motionScene;
        MotionScene.Transition transition;
        if (this.f1914ya || this.f1858D != -1 || (motionScene = this.f1915z) == null || (transition = motionScene.f1981c) == null || transition.m41016c() != 0) {
            super.requestLayout();
        }
    }

    public void setDebugMode(int i) {
        this.f1888V = i;
        invalidate();
    }

    public void setInteractionEnabled(boolean z) {
        this.f1866H = z;
    }

    public void setInterpolatedProgress(float f) {
        if (this.f1915z != null) {
            setState(TransitionState.MOVING);
            Interpolator f2 = this.f1915z.m41040f();
            if (f2 != null) {
                setProgress(f2.getInterpolation(f));
                return;
            }
        }
        setProgress(f);
    }

    public void setOnHide(float f) {
        ArrayList<MotionHelper> arrayList = this.f1906qa;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.f1906qa.get(i).setProgress(f);
            }
        }
    }

    public void setOnShow(float f) {
        ArrayList<MotionHelper> arrayList = this.f1905pa;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.f1905pa.get(i).setProgress(f);
            }
        }
    }

    public void setProgress(float f) {
        if (!isAttachedToWindow()) {
            if (this.f1869Ia == null) {
                this.f1869Ia = new StateCache();
            }
            this.f1869Ia.m41095a(f);
            return;
        }
        if (f <= 0.0f) {
            this.f1858D = this.f1856C;
            if (this.f1876M == 0.0f) {
                setState(TransitionState.FINISHED);
            }
        } else if (f >= 1.0f) {
            this.f1858D = this.f1860E;
            if (this.f1876M == 1.0f) {
                setState(TransitionState.FINISHED);
            }
        } else {
            this.f1858D = -1;
            setState(TransitionState.MOVING);
        }
        if (this.f1915z != null) {
            this.f1882P = true;
            this.f1880O = f;
            this.f1874L = f;
            this.f1878N = -1L;
            this.f1870J = -1L;
            this.f1852A = null;
            this.f1883Q = true;
            invalidate();
        }
    }

    public void setScene(MotionScene motionScene) {
        this.f1915z = motionScene;
        this.f1915z.m41056a(m40529a());
        m41129n();
    }

    public void setState(TransitionState transitionState) {
        if (transitionState != TransitionState.FINISHED || this.f1858D != -1) {
            TransitionState transitionState2 = this.f1871Ja;
            this.f1871Ja = transitionState;
            TransitionState transitionState3 = TransitionState.MOVING;
            if (transitionState2 == transitionState3 && transitionState == transitionState3) {
                m41140h();
            }
            int i = C01972.f1918a[transitionState2.ordinal()];
            if (i == 1 || i == 2) {
                if (transitionState == TransitionState.MOVING) {
                    m41140h();
                }
                if (transitionState == TransitionState.FINISHED) {
                    m41137i();
                }
            } else if (i == 3 && transitionState == TransitionState.FINISHED) {
                m41137i();
            }
        }
    }

    public void setTransition(int i) {
        if (this.f1915z != null) {
            MotionScene.Transition d = m41153d(i);
            int i2 = this.f1858D;
            this.f1856C = d.m41014d();
            this.f1860E = d.m41020b();
            if (!isAttachedToWindow()) {
                if (this.f1869Ia == null) {
                    this.f1869Ia = new StateCache();
                }
                this.f1869Ia.m41090b(this.f1856C);
                this.f1869Ia.m41094a(this.f1860E);
                return;
            }
            float f = Float.NaN;
            int i3 = this.f1858D;
            float f2 = 0.0f;
            if (i3 == this.f1856C) {
                f = 0.0f;
            } else if (i3 == this.f1860E) {
                f = 1.0f;
            }
            this.f1915z.m41059a(d);
            this.f1873Ka.m41106a(this.f2659c, this.f1915z.m41070a(this.f1856C), this.f1915z.m41070a(this.f1860E));
            m41129n();
            if (!Float.isNaN(f)) {
                f2 = f;
            }
            this.f1876M = f2;
            if (Float.isNaN(f)) {
                Log.v("MotionLayout", Debug.m41362a() + " transitionToStart ");
                m41126q();
                return;
            }
            setProgress(f);
        }
    }

    public void setTransitionDuration(int i) {
        MotionScene motionScene = this.f1915z;
        if (motionScene == null) {
            Log.e("MotionLayout", "MotionScene not defined");
        } else {
            motionScene.m41037g(i);
        }
    }

    public void setTransitionListener(TransitionListener transitionListener) {
        this.f1885S = transitionListener;
    }

    public void setTransitionState(Bundle bundle) {
        if (this.f1869Ia == null) {
            this.f1869Ia = new StateCache();
        }
        this.f1869Ia.m41093a(bundle);
        if (isAttachedToWindow()) {
            this.f1869Ia.m41096a();
        }
    }

    @Override // android.view.View
    public String toString() {
        Context context = getContext();
        return Debug.m41361a(context, this.f1856C) + "->" + Debug.m41361a(context, this.f1860E) + " (pos:" + this.f1876M + " Dpos/Dt:" + this.f1854B;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class Model {

        /* renamed from: a */
        public ConstraintWidgetContainer f1942a = new ConstraintWidgetContainer();

        /* renamed from: b */
        public ConstraintWidgetContainer f1943b = new ConstraintWidgetContainer();

        /* renamed from: c */
        public ConstraintSet f1944c = null;

        /* renamed from: d */
        public ConstraintSet f1945d = null;

        /* renamed from: e */
        public int f1946e;

        /* renamed from: f */
        public int f1947f;

        public Model() {
        }

        /* renamed from: a */
        public void m41108a(ConstraintWidgetContainer constraintWidgetContainer, ConstraintWidgetContainer constraintWidgetContainer2) {
            ConstraintWidget constraintWidget;
            ArrayList<ConstraintWidget> J = constraintWidgetContainer.m40624J();
            HashMap<ConstraintWidget, ConstraintWidget> hashMap = new HashMap<>();
            hashMap.put(constraintWidgetContainer, constraintWidgetContainer2);
            constraintWidgetContainer2.m40624J().clear();
            constraintWidgetContainer2.mo40650a(constraintWidgetContainer, hashMap);
            Iterator<ConstraintWidget> it = J.iterator();
            while (it.hasNext()) {
                ConstraintWidget next = it.next();
                if (next instanceof Barrier) {
                    constraintWidget = new Barrier();
                } else if (next instanceof Guideline) {
                    constraintWidget = new Guideline();
                } else if (next instanceof Flow) {
                    constraintWidget = new Flow();
                } else if (next instanceof Helper) {
                    constraintWidget = new HelperWidget();
                } else {
                    constraintWidget = new ConstraintWidget();
                }
                constraintWidgetContainer2.m40620a(constraintWidget);
                hashMap.put(next, constraintWidget);
            }
            Iterator<ConstraintWidget> it2 = J.iterator();
            while (it2.hasNext()) {
                ConstraintWidget next2 = it2.next();
                hashMap.get(next2).mo40650a(next2, hashMap);
            }
        }

        /* renamed from: b */
        public void m41105b() {
            m41104b(MotionLayout.this.f1862F, MotionLayout.this.f1864G);
            MotionLayout.this.m41128o();
        }

        /* renamed from: c */
        public void m41103c(int i, int i2) {
            this.f1946e = i;
            this.f1947f = i2;
        }

        /* renamed from: b */
        public void m41104b(int i, int i2) {
            int mode = View.MeasureSpec.getMode(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            MotionLayout motionLayout = MotionLayout.this;
            motionLayout.f1859Da = mode;
            motionLayout.f1861Ea = mode2;
            int optimizationLevel = motionLayout.getOptimizationLevel();
            MotionLayout motionLayout2 = MotionLayout.this;
            if (motionLayout2.f1858D == motionLayout2.getStartState()) {
                MotionLayout.this.m40522a(this.f1943b, optimizationLevel, i, i2);
                if (this.f1944c != null) {
                    MotionLayout.this.m40522a(this.f1942a, optimizationLevel, i, i2);
                }
            } else {
                if (this.f1944c != null) {
                    MotionLayout.this.m40522a(this.f1942a, optimizationLevel, i, i2);
                }
                MotionLayout.this.m40522a(this.f1943b, optimizationLevel, i, i2);
            }
            if (((MotionLayout.this.getParent() instanceof MotionLayout) && mode == 1073741824 && mode2 == 1073741824) ? false : true) {
                MotionLayout motionLayout3 = MotionLayout.this;
                motionLayout3.f1859Da = mode;
                motionLayout3.f1861Ea = mode2;
                if (motionLayout3.f1858D == motionLayout3.getStartState()) {
                    MotionLayout.this.m40522a(this.f1943b, optimizationLevel, i, i2);
                    if (this.f1944c != null) {
                        MotionLayout.this.m40522a(this.f1942a, optimizationLevel, i, i2);
                    }
                } else {
                    if (this.f1944c != null) {
                        MotionLayout.this.m40522a(this.f1942a, optimizationLevel, i, i2);
                    }
                    MotionLayout.this.m40522a(this.f1943b, optimizationLevel, i, i2);
                }
                MotionLayout.this.f1916za = this.f1942a.m40821A();
                MotionLayout.this.f1853Aa = this.f1942a.m40768k();
                MotionLayout.this.f1855Ba = this.f1943b.m40821A();
                MotionLayout.this.f1857Ca = this.f1943b.m40768k();
                MotionLayout motionLayout4 = MotionLayout.this;
                motionLayout4.f1914ya = (motionLayout4.f1916za == motionLayout4.f1855Ba && motionLayout4.f1853Aa == motionLayout4.f1857Ca) ? false : true;
            }
            MotionLayout motionLayout5 = MotionLayout.this;
            int i3 = motionLayout5.f1916za;
            int i4 = motionLayout5.f1853Aa;
            int i5 = motionLayout5.f1859Da;
            if (i5 == Integer.MIN_VALUE || i5 == 0) {
                MotionLayout motionLayout6 = MotionLayout.this;
                int i6 = motionLayout6.f1916za;
                i3 = (int) (i6 + (motionLayout6.f1863Fa * (motionLayout6.f1855Ba - i6)));
            }
            int i7 = i3;
            int i8 = MotionLayout.this.f1861Ea;
            if (i8 == Integer.MIN_VALUE || i8 == 0) {
                MotionLayout motionLayout7 = MotionLayout.this;
                int i9 = motionLayout7.f1853Aa;
                i4 = (int) (i9 + (motionLayout7.f1863Fa * (motionLayout7.f1857Ca - i9)));
            }
            MotionLayout.this.m40527a(i, i2, i7, i4, this.f1942a.m40736T() || this.f1943b.m40736T(), this.f1942a.m40738R() || this.f1943b.m40738R());
        }

        /* renamed from: a */
        public void m41106a(ConstraintWidgetContainer constraintWidgetContainer, ConstraintSet constraintSet, ConstraintSet constraintSet2) {
            this.f1944c = constraintSet;
            this.f1945d = constraintSet2;
            this.f1942a = new ConstraintWidgetContainer();
            this.f1943b = new ConstraintWidgetContainer();
            this.f1942a.m40730a(MotionLayout.this.f2659c.m40743M());
            this.f1943b.m40730a(MotionLayout.this.f2659c.m40743M());
            this.f1942a.m40622L();
            this.f1943b.m40622L();
            m41108a(MotionLayout.this.f2659c, this.f1942a);
            m41108a(MotionLayout.this.f2659c, this.f1943b);
            if (MotionLayout.this.f1876M > 0.5d) {
                if (constraintSet != null) {
                    m41107a(this.f1942a, constraintSet);
                }
                m41107a(this.f1943b, constraintSet2);
            } else {
                m41107a(this.f1943b, constraintSet2);
                if (constraintSet != null) {
                    m41107a(this.f1942a, constraintSet);
                }
            }
            this.f1942a.m40722f(MotionLayout.this.m40529a());
            this.f1942a.m40734V();
            this.f1943b.m40722f(MotionLayout.this.m40529a());
            this.f1943b.m40734V();
            ViewGroup.LayoutParams layoutParams = MotionLayout.this.getLayoutParams();
            if (layoutParams != null) {
                if (layoutParams.width == -2) {
                    this.f1942a.m40803a(ConstraintWidget.DimensionBehaviour.WRAP_CONTENT);
                    this.f1943b.m40803a(ConstraintWidget.DimensionBehaviour.WRAP_CONTENT);
                }
                if (layoutParams.height == -2) {
                    this.f1942a.m40791b(ConstraintWidget.DimensionBehaviour.WRAP_CONTENT);
                    this.f1943b.m40791b(ConstraintWidget.DimensionBehaviour.WRAP_CONTENT);
                }
            }
        }

        /* renamed from: a */
        public final void m41107a(ConstraintWidgetContainer constraintWidgetContainer, ConstraintSet constraintSet) {
            SparseArray<ConstraintWidget> sparseArray = new SparseArray<>();
            Constraints.LayoutParams layoutParams = new Constraints.LayoutParams(-2, -2);
            sparseArray.clear();
            sparseArray.put(0, constraintWidgetContainer);
            sparseArray.put(MotionLayout.this.getId(), constraintWidgetContainer);
            Iterator<ConstraintWidget> it = constraintWidgetContainer.m40624J().iterator();
            while (it.hasNext()) {
                ConstraintWidget next = it.next();
                sparseArray.put(((View) next.m40776g()).getId(), next);
            }
            Iterator<ConstraintWidget> it2 = constraintWidgetContainer.m40624J().iterator();
            while (it2.hasNext()) {
                ConstraintWidget next2 = it2.next();
                View view = (View) next2.m40776g();
                constraintSet.m40496a(view.getId(), layoutParams);
                next2.m40755q(constraintSet.m40471g(view.getId()));
                next2.m40771i(constraintSet.m40477c(view.getId()));
                if (view instanceof ConstraintHelper) {
                    constraintSet.m40489a((ConstraintHelper) view, next2, layoutParams, sparseArray);
                    if (view instanceof androidx.constraintlayout.widget.Barrier) {
                        ((androidx.constraintlayout.widget.Barrier) view).m40535b();
                    }
                }
                if (Build.VERSION.SDK_INT >= 17) {
                    layoutParams.resolveLayoutDirection(MotionLayout.this.getLayoutDirection());
                } else {
                    layoutParams.resolveLayoutDirection(0);
                }
                MotionLayout.this.m40519a(false, view, next2, (ConstraintLayout.LayoutParams) layoutParams, sparseArray);
                if (constraintSet.m40472f(view.getId()) == 1) {
                    next2.m40757p(view.getVisibility());
                } else {
                    next2.m40757p(constraintSet.m40473e(view.getId()));
                }
            }
            Iterator<ConstraintWidget> it3 = constraintWidgetContainer.m40624J().iterator();
            while (it3.hasNext()) {
                ConstraintWidget next3 = it3.next();
                if (next3 instanceof VirtualLayout) {
                    Helper helper = (Helper) next3;
                    ((ConstraintHelper) next3.m40776g()).m40540a(constraintWidgetContainer, helper, sparseArray);
                    ((VirtualLayout) helper).m40647J();
                }
            }
        }

        /* renamed from: a */
        public ConstraintWidget m41109a(ConstraintWidgetContainer constraintWidgetContainer, View view) {
            if (constraintWidgetContainer.m40776g() == view) {
                return constraintWidgetContainer;
            }
            ArrayList<ConstraintWidget> J = constraintWidgetContainer.m40624J();
            int size = J.size();
            for (int i = 0; i < size; i++) {
                ConstraintWidget constraintWidget = J.get(i);
                if (constraintWidget.m40776g() == view) {
                    return constraintWidget;
                }
            }
            return null;
        }

        /* renamed from: a */
        public void m41111a() {
            int childCount = MotionLayout.this.getChildCount();
            MotionLayout.this.f1868I.clear();
            for (int i = 0; i < childCount; i++) {
                View childAt = MotionLayout.this.getChildAt(i);
                MotionLayout.this.f1868I.put(childAt, new MotionController(childAt));
            }
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt2 = MotionLayout.this.getChildAt(i2);
                MotionController motionController = MotionLayout.this.f1868I.get(childAt2);
                if (motionController != null) {
                    if (this.f1944c != null) {
                        ConstraintWidget a = m41109a(this.f1942a, childAt2);
                        if (a != null) {
                            motionController.m41182b(a, this.f1944c);
                        } else if (MotionLayout.this.f1888V != 0) {
                            Log.e("MotionLayout", Debug.m41362a() + "no widget for  " + Debug.m41360a(childAt2) + " (" + childAt2.getClass().getName() + ")");
                        }
                    }
                    if (this.f1945d != null) {
                        ConstraintWidget a2 = m41109a(this.f1943b, childAt2);
                        if (a2 != null) {
                            motionController.m41190a(a2, this.f1945d);
                        } else if (MotionLayout.this.f1888V != 0) {
                            Log.e("MotionLayout", Debug.m41362a() + "no widget for  " + Debug.m41360a(childAt2) + " (" + childAt2.getClass().getName() + ")");
                        }
                    }
                }
            }
        }

        /* renamed from: a */
        public boolean m41110a(int i, int i2) {
            return (i == this.f1946e && i2 == this.f1947f) ? false : true;
        }
    }

    /* loaded from: classes.dex */
    private static class MyTracker implements MotionTracker {

        /* renamed from: a */
        public static MyTracker f1948a = new MyTracker();

        /* renamed from: b */
        public VelocityTracker f1949b;

        /* renamed from: d */
        public static MyTracker m41097d() {
            f1948a.f1949b = VelocityTracker.obtain();
            return f1948a;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.MotionTracker
        /* renamed from: a */
        public void mo41102a() {
            this.f1949b.recycle();
            this.f1949b = null;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.MotionTracker
        /* renamed from: b */
        public float mo41099b() {
            return this.f1949b.getYVelocity();
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.MotionTracker
        /* renamed from: c */
        public float mo41098c() {
            return this.f1949b.getXVelocity();
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.MotionTracker
        /* renamed from: a */
        public void mo41100a(MotionEvent motionEvent) {
            VelocityTracker velocityTracker = this.f1949b;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.MotionTracker
        /* renamed from: a */
        public void mo41101a(int i) {
            this.f1949b.computeCurrentVelocity(i);
        }
    }

    /* renamed from: i */
    public void m41137i() {
        int i;
        ArrayList<TransitionListener> arrayList;
        if ((this.f1885S != null || ((arrayList = this.f1907ra) != null && !arrayList.isEmpty())) && this.f1911va == -1) {
            this.f1911va = this.f1858D;
            if (!this.f1881Oa.isEmpty()) {
                ArrayList<Integer> arrayList2 = this.f1881Oa;
                i = arrayList2.get(arrayList2.size() - 1).intValue();
            } else {
                i = -1;
            }
            int i2 = this.f1858D;
            if (!(i == i2 || i2 == -1)) {
                this.f1881Oa.add(Integer.valueOf(i2));
            }
        }
        m41130m();
    }

    /* renamed from: j */
    public boolean m41135j() {
        return this.f1866H;
    }

    /* renamed from: k */
    public MotionTracker m41133k() {
        return MyTracker.m41097d();
    }

    /* loaded from: classes.dex */
    class DecelerateInterpolator extends MotionInterpolator {

        /* renamed from: a */
        public float f1919a = 0.0f;

        /* renamed from: b */
        public float f1920b = 0.0f;

        /* renamed from: c */
        public float f1921c;

        public DecelerateInterpolator() {
        }

        /* renamed from: a */
        public void m41124a(float f, float f2, float f3) {
            this.f1919a = f;
            this.f1920b = f2;
            this.f1921c = f3;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2;
            float f3;
            float f4 = this.f1919a;
            if (f4 > 0.0f) {
                float f5 = this.f1921c;
                if (f4 / f5 < f) {
                    f = f4 / f5;
                }
                MotionLayout motionLayout = MotionLayout.this;
                float f6 = this.f1919a;
                float f7 = this.f1921c;
                motionLayout.f1854B = f6 - (f7 * f);
                f2 = (f6 * f) - (((f7 * f) * f) / 2.0f);
                f3 = this.f1920b;
            } else {
                float f8 = this.f1921c;
                if ((-f4) / f8 < f) {
                    f = (-f4) / f8;
                }
                MotionLayout motionLayout2 = MotionLayout.this;
                float f9 = this.f1919a;
                float f10 = this.f1921c;
                motionLayout2.f1854B = (f10 * f) + f9;
                f2 = (f9 * f) + (((f10 * f) * f) / 2.0f);
                f3 = this.f1920b;
            }
            return f2 + f3;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionInterpolator
        /* renamed from: a */
        public float mo41125a() {
            return MotionLayout.this.f1854B;
        }
    }

    /* renamed from: b */
    public void m41158b(int i, int i2, int i3) {
        StateSet stateSet;
        int a;
        MotionScene motionScene = this.f1915z;
        if (!(motionScene == null || (stateSet = motionScene.f1980b) == null || (a = stateSet.m40448a(this.f1858D, i, i2, i3)) == -1)) {
            i = a;
        }
        int i4 = this.f1858D;
        if (i4 != i) {
            if (this.f1856C == i) {
                m41176a(0.0f);
            } else if (this.f1860E == i) {
                m41176a(1.0f);
            } else {
                this.f1860E = i;
                if (i4 != -1) {
                    m41170a(i4, i);
                    m41176a(1.0f);
                    this.f1876M = 0.0f;
                    m41127p();
                    return;
                }
                this.f1890aa = false;
                this.f1880O = 1.0f;
                this.f1874L = 0.0f;
                this.f1876M = 0.0f;
                this.f1878N = getNanoTime();
                this.f1870J = getNanoTime();
                this.f1882P = false;
                this.f1852A = null;
                this.f1872K = this.f1915z.m41045d() / 1000.0f;
                this.f1856C = -1;
                this.f1915z.m41068a(this.f1856C, this.f1860E);
                this.f1915z.m41033k();
                int childCount = getChildCount();
                this.f1868I.clear();
                for (int i5 = 0; i5 < childCount; i5++) {
                    View childAt = getChildAt(i5);
                    this.f1868I.put(childAt, new MotionController(childAt));
                }
                this.f1883Q = true;
                this.f1873Ka.m41106a(this.f2659c, null, this.f1915z.m41070a(i));
                m41129n();
                this.f1873Ka.m41111a();
                m41146f();
                int width = getWidth();
                int height = getHeight();
                for (int i6 = 0; i6 < childCount; i6++) {
                    MotionController motionController = this.f1868I.get(getChildAt(i6));
                    this.f1915z.m41062a(motionController);
                    motionController.m41195a(width, height, this.f1872K, getNanoTime());
                }
                float j = this.f1915z.m41034j();
                if (j != 0.0f) {
                    float f = Float.MAX_VALUE;
                    float f2 = -3.4028235E38f;
                    for (int i7 = 0; i7 < childCount; i7++) {
                        MotionController motionController2 = this.f1868I.get(getChildAt(i7));
                        float c = motionController2.m41181c() + motionController2.m41186b();
                        f = Math.min(f, c);
                        f2 = Math.max(f2, c);
                    }
                    for (int i8 = 0; i8 < childCount; i8++) {
                        MotionController motionController3 = this.f1868I.get(getChildAt(i8));
                        float b = motionController3.m41186b();
                        float c2 = motionController3.m41181c();
                        motionController3.f1833m = 1.0f / (1.0f - j);
                        motionController3.f1832l = j - ((((b + c2) - f) * j) / (f2 - f));
                    }
                }
                this.f1874L = 0.0f;
                this.f1876M = 0.0f;
                this.f1883Q = true;
                invalidate();
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    /* renamed from: c */
    public void mo40515c(int i) {
        this.f2667k = null;
    }

    /* renamed from: d */
    public MotionScene.Transition m41153d(int i) {
        return this.f1915z.m41047c(i);
    }

    /* renamed from: e */
    public void m41149e(int i) {
        if (!isAttachedToWindow()) {
            if (this.f1869Ia == null) {
                this.f1869Ia = new StateCache();
            }
            this.f1869Ia.m41094a(i);
            return;
        }
        m41158b(i, -1, -1);
    }

    /* renamed from: f */
    public final void m41146f() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            MotionController motionController = this.f1868I.get(childAt);
            if (motionController != null) {
                motionController.m41194a(childAt);
            }
        }
    }

    /* renamed from: g */
    public final void m41143g() {
        boolean z;
        float signum = Math.signum(this.f1880O - this.f1876M);
        long nanoTime = getNanoTime();
        float f = this.f1876M + (!(this.f1852A instanceof StopLogic) ? ((((float) (nanoTime - this.f1878N)) * signum) * 1.0E-9f) / this.f1872K : 0.0f);
        if (this.f1882P) {
            f = this.f1880O;
        }
        int i = (signum > 0.0f ? 1 : (signum == 0.0f ? 0 : -1));
        if ((i <= 0 || f < this.f1880O) && (signum > 0.0f || f > this.f1880O)) {
            z = false;
        } else {
            f = this.f1880O;
            z = true;
        }
        Interpolator interpolator = this.f1852A;
        if (interpolator != null && !z) {
            if (this.f1890aa) {
                f = interpolator.getInterpolation(((float) (nanoTime - this.f1870J)) * 1.0E-9f);
            } else {
                f = interpolator.getInterpolation(f);
            }
        }
        if ((i > 0 && f >= this.f1880O) || (signum <= 0.0f && f <= this.f1880O)) {
            f = this.f1880O;
        }
        this.f1863Fa = f;
        int childCount = getChildCount();
        long nanoTime2 = getNanoTime();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            MotionController motionController = this.f1868I.get(childAt);
            if (motionController != null) {
                motionController.m41193a(childAt, f, nanoTime2, this.f1865Ga);
            }
        }
        if (this.f1914ya) {
            requestLayout();
        }
    }

    /* renamed from: h */
    public final void m41140h() {
        ArrayList<TransitionListener> arrayList;
        if ((this.f1885S != null || ((arrayList = this.f1907ra) != null && !arrayList.isEmpty())) && this.f1912wa != this.f1874L) {
            if (this.f1911va != -1) {
                TransitionListener transitionListener = this.f1885S;
                if (transitionListener != null) {
                    transitionListener.mo40949a(this, this.f1856C, this.f1860E);
                }
                ArrayList<TransitionListener> arrayList2 = this.f1907ra;
                if (arrayList2 != null) {
                    Iterator<TransitionListener> it = arrayList2.iterator();
                    while (it.hasNext()) {
                        it.next().mo40949a(this, this.f1856C, this.f1860E);
                    }
                }
                this.f1913xa = true;
            }
            this.f1911va = -1;
            float f = this.f1874L;
            this.f1912wa = f;
            TransitionListener transitionListener2 = this.f1885S;
            if (transitionListener2 != null) {
                transitionListener2.mo40948a(this, this.f1856C, this.f1860E, f);
            }
            ArrayList<TransitionListener> arrayList3 = this.f1907ra;
            if (arrayList3 != null) {
                Iterator<TransitionListener> it2 = arrayList3.iterator();
                while (it2.hasNext()) {
                    it2.next().mo40948a(this, this.f1856C, this.f1860E, this.f1874L);
                }
            }
            this.f1913xa = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class StateCache {

        /* renamed from: a */
        public float f1950a = Float.NaN;

        /* renamed from: b */
        public float f1951b = Float.NaN;

        /* renamed from: c */
        public int f1952c = -1;

        /* renamed from: d */
        public int f1953d = -1;

        /* renamed from: e */
        public final String f1954e = "motion.progress";

        /* renamed from: f */
        public final String f1955f = "motion.velocity";

        /* renamed from: g */
        public final String f1956g = "motion.StartState";

        /* renamed from: h */
        public final String f1957h = "motion.EndState";

        public StateCache() {
        }

        /* renamed from: a */
        public void m41096a() {
            if (!(this.f1952c == -1 && this.f1953d == -1)) {
                int i = this.f1952c;
                if (i == -1) {
                    MotionLayout.this.m41149e(this.f1953d);
                } else {
                    int i2 = this.f1953d;
                    if (i2 == -1) {
                        MotionLayout.this.m41169a(i, -1, -1);
                    } else {
                        MotionLayout.this.m41170a(i, i2);
                    }
                }
                MotionLayout.this.setState(TransitionState.SETUP);
            }
            if (!Float.isNaN(this.f1951b)) {
                MotionLayout.this.m41175a(this.f1950a, this.f1951b);
                this.f1950a = Float.NaN;
                this.f1951b = Float.NaN;
                this.f1952c = -1;
                this.f1953d = -1;
            } else if (!Float.isNaN(this.f1950a)) {
                MotionLayout.this.setProgress(this.f1950a);
            }
        }

        /* renamed from: b */
        public Bundle m41092b() {
            Bundle bundle = new Bundle();
            bundle.putFloat("motion.progress", this.f1950a);
            bundle.putFloat("motion.velocity", this.f1951b);
            bundle.putInt("motion.StartState", this.f1952c);
            bundle.putInt("motion.EndState", this.f1953d);
            return bundle;
        }

        /* renamed from: c */
        public void m41089c() {
            this.f1953d = MotionLayout.this.f1860E;
            this.f1952c = MotionLayout.this.f1856C;
            this.f1951b = MotionLayout.this.getVelocity();
            this.f1950a = MotionLayout.this.getProgress();
        }

        /* renamed from: b */
        public void m41091b(float f) {
            this.f1951b = f;
        }

        /* renamed from: b */
        public void m41090b(int i) {
            this.f1952c = i;
        }

        /* renamed from: a */
        public void m41093a(Bundle bundle) {
            this.f1950a = bundle.getFloat("motion.progress");
            this.f1951b = bundle.getFloat("motion.velocity");
            this.f1952c = bundle.getInt("motion.StartState");
            this.f1953d = bundle.getInt("motion.EndState");
        }

        /* renamed from: a */
        public void m41095a(float f) {
            this.f1950a = f;
        }

        /* renamed from: a */
        public void m41094a(int i) {
            this.f1953d = i;
        }
    }

    /* renamed from: a */
    public void m41170a(int i, int i2) {
        if (!isAttachedToWindow()) {
            if (this.f1869Ia == null) {
                this.f1869Ia = new StateCache();
            }
            this.f1869Ia.m41090b(i);
            this.f1869Ia.m41094a(i2);
            return;
        }
        MotionScene motionScene = this.f1915z;
        if (motionScene != null) {
            this.f1856C = i;
            this.f1860E = i2;
            motionScene.m41068a(i, i2);
            this.f1873Ka.m41106a(this.f2659c, this.f1915z.m41070a(i), this.f1915z.m41070a(i2));
            m41129n();
            this.f1876M = 0.0f;
            m41126q();
        }
    }

    /* renamed from: e */
    public final void m41150e() {
        MotionScene motionScene = this.f1915z;
        if (motionScene == null) {
            Log.e("MotionLayout", "CHECK: motion scene not set! set \"app:layoutDescription=\"@xml/file\"");
            return;
        }
        int k = motionScene.m41033k();
        MotionScene motionScene2 = this.f1915z;
        m41168a(k, motionScene2.m41070a(motionScene2.m41033k()));
        SparseIntArray sparseIntArray = new SparseIntArray();
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        Iterator<MotionScene.Transition> it = this.f1915z.m41049c().iterator();
        while (it.hasNext()) {
            MotionScene.Transition next = it.next();
            if (next == this.f1915z.f1981c) {
                Log.v("MotionLayout", "CHECK: CURRENT");
            }
            m41160a(next);
            int d = next.m41014d();
            int b = next.m41020b();
            String a = Debug.m41361a(getContext(), d);
            String a2 = Debug.m41361a(getContext(), b);
            if (sparseIntArray.get(d) == b) {
                Log.e("MotionLayout", "CHECK: two transitions with the same start and end " + a + "->" + a2);
            }
            if (sparseIntArray2.get(b) == d) {
                Log.e("MotionLayout", "CHECK: you can't have reverse transitions" + a + "->" + a2);
            }
            sparseIntArray.put(d, b);
            sparseIntArray2.put(b, d);
            if (this.f1915z.m41070a(d) == null) {
                Log.e("MotionLayout", " no such constraintSetStart " + a);
            }
            if (this.f1915z.m41070a(b) == null) {
                Log.e("MotionLayout", " no such constraintSetEnd " + a);
            }
        }
    }

    /* renamed from: a */
    public void m41169a(int i, int i2, int i3) {
        setState(TransitionState.SETUP);
        this.f1858D = i;
        this.f1856C = -1;
        this.f1860E = -1;
        ConstraintLayoutStates constraintLayoutStates = this.f2667k;
        if (constraintLayoutStates != null) {
            constraintLayoutStates.m40507a(i, i2, i3);
            return;
        }
        MotionScene motionScene = this.f1915z;
        if (motionScene != null) {
            motionScene.m41070a(i).m40479b(this);
        }
    }

    public void setTransition(MotionScene.Transition transition) {
        this.f1915z.m41059a(transition);
        setState(TransitionState.SETUP);
        if (this.f1858D == this.f1915z.m41042e()) {
            this.f1876M = 1.0f;
            this.f1874L = 1.0f;
            this.f1880O = 1.0f;
        } else {
            this.f1876M = 0.0f;
            this.f1874L = 0.0f;
            this.f1880O = 0.0f;
        }
        this.f1878N = transition.m41028a(1) ? -1L : getNanoTime();
        int k = this.f1915z.m41033k();
        int e = this.f1915z.m41042e();
        if (k != this.f1856C || e != this.f1860E) {
            this.f1856C = k;
            this.f1860E = e;
            this.f1915z.m41068a(this.f1856C, this.f1860E);
            this.f1873Ka.m41106a(this.f2659c, this.f1915z.m41070a(this.f1856C), this.f1915z.m41070a(this.f1860E));
            this.f1873Ka.m41103c(this.f1856C, this.f1860E);
            this.f1873Ka.m41105b();
            m41129n();
        }
    }

    /* renamed from: a */
    public void m41175a(float f, float f2) {
        if (!isAttachedToWindow()) {
            if (this.f1869Ia == null) {
                this.f1869Ia = new StateCache();
            }
            this.f1869Ia.m41095a(f);
            this.f1869Ia.m41091b(f2);
            return;
        }
        setProgress(f);
        setState(TransitionState.MOVING);
        this.f1854B = f2;
        m41176a(1.0f);
    }

    /* loaded from: classes.dex */
    private class DevModeDraw {

        /* renamed from: a */
        public float[] f1922a;

        /* renamed from: d */
        public Path f1925d;

        /* renamed from: q */
        public int f1938q;

        /* renamed from: t */
        public int f1941t;

        /* renamed from: k */
        public final int f1932k = -21965;

        /* renamed from: l */
        public final int f1933l = -2067046;

        /* renamed from: m */
        public final int f1934m = -13391360;

        /* renamed from: n */
        public final int f1935n = 1996488704;

        /* renamed from: o */
        public final int f1936o = 10;

        /* renamed from: r */
        public Rect f1939r = new Rect();

        /* renamed from: s */
        public boolean f1940s = false;

        /* renamed from: e */
        public Paint f1926e = new Paint();

        /* renamed from: f */
        public Paint f1927f = new Paint();

        /* renamed from: g */
        public Paint f1928g = new Paint();

        /* renamed from: h */
        public Paint f1929h = new Paint();

        /* renamed from: j */
        public float[] f1931j = new float[8];

        /* renamed from: i */
        public Paint f1930i = new Paint();

        /* renamed from: p */
        public DashPathEffect f1937p = new DashPathEffect(new float[]{4.0f, 8.0f}, 0.0f);

        /* renamed from: c */
        public float[] f1924c = new float[100];

        /* renamed from: b */
        public int[] f1923b = new int[50];

        public DevModeDraw() {
            this.f1941t = 1;
            this.f1926e.setAntiAlias(true);
            this.f1926e.setColor(-21965);
            this.f1926e.setStrokeWidth(2.0f);
            this.f1926e.setStyle(Paint.Style.STROKE);
            this.f1927f.setAntiAlias(true);
            this.f1927f.setColor(-2067046);
            this.f1927f.setStrokeWidth(2.0f);
            this.f1927f.setStyle(Paint.Style.STROKE);
            this.f1928g.setAntiAlias(true);
            this.f1928g.setColor(-13391360);
            this.f1928g.setStrokeWidth(2.0f);
            this.f1928g.setStyle(Paint.Style.STROKE);
            this.f1929h.setAntiAlias(true);
            this.f1929h.setColor(-13391360);
            this.f1929h.setTextSize(MotionLayout.this.getContext().getResources().getDisplayMetrics().density * 12.0f);
            this.f1930i.setAntiAlias(true);
            this.f1928g.setPathEffect(this.f1937p);
            if (this.f1940s) {
                this.f1926e.setStrokeWidth(8.0f);
                this.f1930i.setStrokeWidth(8.0f);
                this.f1927f.setStrokeWidth(8.0f);
                this.f1941t = 4;
            }
        }

        /* renamed from: a */
        public void m41118a(Canvas canvas, HashMap<View, MotionController> hashMap, int i, int i2) {
            if (!(hashMap == null || hashMap.size() == 0)) {
                canvas.save();
                if (!MotionLayout.this.isInEditMode() && (i2 & 1) == 2) {
                    String str = MotionLayout.this.getContext().getResources().getResourceName(MotionLayout.this.f1860E) + ":" + MotionLayout.this.getProgress();
                    canvas.drawText(str, 10.0f, MotionLayout.this.getHeight() - 30, this.f1929h);
                    canvas.drawText(str, 11.0f, MotionLayout.this.getHeight() - 29, this.f1926e);
                }
                for (MotionController motionController : hashMap.values()) {
                    int a = motionController.m41201a();
                    if (i2 > 0 && a == 0) {
                        a = 1;
                    }
                    if (a != 0) {
                        this.f1938q = motionController.m41187a(this.f1924c, this.f1923b);
                        if (a >= 1) {
                            int i3 = i / 16;
                            float[] fArr = this.f1922a;
                            if (fArr == null || fArr.length != i3 * 2) {
                                this.f1922a = new float[i3 * 2];
                                this.f1925d = new Path();
                            }
                            int i4 = this.f1941t;
                            canvas.translate(i4, i4);
                            this.f1926e.setColor(1996488704);
                            this.f1930i.setColor(1996488704);
                            this.f1927f.setColor(1996488704);
                            this.f1928g.setColor(1996488704);
                            motionController.m41188a(this.f1922a, i3);
                            m41120a(canvas, a, this.f1938q, motionController);
                            this.f1926e.setColor(-21965);
                            this.f1927f.setColor(-2067046);
                            this.f1930i.setColor(-2067046);
                            this.f1928g.setColor(-13391360);
                            int i5 = this.f1941t;
                            canvas.translate(-i5, -i5);
                            m41120a(canvas, a, this.f1938q, motionController);
                            if (a == 5) {
                                m41119a(canvas, motionController);
                            }
                        }
                    }
                }
                canvas.restore();
            }
        }

        /* renamed from: b */
        public final void m41114b(Canvas canvas, int i, int i2, MotionController motionController) {
            int i3;
            int i4;
            float f;
            float f2;
            int i5;
            View view = motionController.f1821a;
            if (view != null) {
                int width = view.getWidth();
                i3 = motionController.f1821a.getHeight();
                i4 = width;
            } else {
                i4 = 0;
                i3 = 0;
            }
            for (int i6 = 1; i6 < i2 - 1; i6++) {
                if (i != 4 || this.f1923b[i6 - 1] != 0) {
                    float[] fArr = this.f1924c;
                    int i7 = i6 * 2;
                    float f3 = fArr[i7];
                    float f4 = fArr[i7 + 1];
                    this.f1925d.reset();
                    this.f1925d.moveTo(f3, f4 + 10.0f);
                    this.f1925d.lineTo(f3 + 10.0f, f4);
                    this.f1925d.lineTo(f3, f4 - 10.0f);
                    this.f1925d.lineTo(f3 - 10.0f, f4);
                    this.f1925d.close();
                    int i8 = i6 - 1;
                    motionController.m41196a(i8);
                    if (i == 4) {
                        int[] iArr = this.f1923b;
                        if (iArr[i8] == 1) {
                            m41115b(canvas, f3 - 0.0f, f4 - 0.0f);
                        } else if (iArr[i8] == 2) {
                            m41122a(canvas, f3 - 0.0f, f4 - 0.0f);
                        } else if (iArr[i8] == 3) {
                            i5 = 3;
                            f2 = f4;
                            f = f3;
                            m41121a(canvas, f3 - 0.0f, f4 - 0.0f, i4, i3);
                            canvas.drawPath(this.f1925d, this.f1930i);
                        }
                        f2 = f4;
                        f = f3;
                        i5 = 3;
                        canvas.drawPath(this.f1925d, this.f1930i);
                    } else {
                        f2 = f4;
                        f = f3;
                        i5 = 3;
                    }
                    if (i == 2) {
                        m41115b(canvas, f - 0.0f, f2 - 0.0f);
                    }
                    if (i == i5) {
                        m41122a(canvas, f - 0.0f, f2 - 0.0f);
                    }
                    if (i == 6) {
                        m41121a(canvas, f - 0.0f, f2 - 0.0f, i4, i3);
                    }
                    canvas.drawPath(this.f1925d, this.f1930i);
                }
            }
            float[] fArr2 = this.f1922a;
            if (fArr2.length > 1) {
                canvas.drawCircle(fArr2[0], fArr2[1], 8.0f, this.f1927f);
                float[] fArr3 = this.f1922a;
                canvas.drawCircle(fArr3[fArr3.length - 2], fArr3[fArr3.length - 1], 8.0f, this.f1927f);
            }
        }

        /* renamed from: c */
        public final void m41113c(Canvas canvas) {
            float[] fArr = this.f1922a;
            float f = fArr[0];
            float f2 = fArr[1];
            float f3 = fArr[fArr.length - 2];
            float f4 = fArr[fArr.length - 1];
            canvas.drawLine(Math.min(f, f3), Math.max(f2, f4), Math.max(f, f3), Math.max(f2, f4), this.f1928g);
            canvas.drawLine(Math.min(f, f3), Math.min(f2, f4), Math.min(f, f3), Math.max(f2, f4), this.f1928g);
        }

        /* renamed from: d */
        public final void m41112d(Canvas canvas) {
            float[] fArr = this.f1922a;
            canvas.drawLine(fArr[0], fArr[1], fArr[fArr.length - 2], fArr[fArr.length - 1], this.f1928g);
        }

        /* renamed from: b */
        public final void m41116b(Canvas canvas) {
            boolean z = false;
            boolean z2 = false;
            for (int i = 0; i < this.f1938q; i++) {
                if (this.f1923b[i] == 1) {
                    z = true;
                }
                if (this.f1923b[i] == 2) {
                    z2 = true;
                }
            }
            if (z) {
                m41112d(canvas);
            }
            if (z2) {
                m41113c(canvas);
            }
        }

        /* renamed from: a */
        public void m41120a(Canvas canvas, int i, int i2, MotionController motionController) {
            if (i == 4) {
                m41116b(canvas);
            }
            if (i == 2) {
                m41112d(canvas);
            }
            if (i == 3) {
                m41113c(canvas);
            }
            m41123a(canvas);
            m41114b(canvas, i, i2, motionController);
        }

        /* renamed from: b */
        public final void m41115b(Canvas canvas, float f, float f2) {
            float[] fArr = this.f1922a;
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
            m41117a(str, this.f1929h);
            canvas.drawTextOnPath(str, path, (hypot2 / 2.0f) - (this.f1939r.width() / 2), -20.0f, this.f1929h);
            canvas.drawLine(f, f2, f10, f11, this.f1928g);
        }

        /* renamed from: a */
        public final void m41123a(Canvas canvas) {
            canvas.drawLines(this.f1922a, this.f1926e);
        }

        /* renamed from: a */
        public void m41117a(String str, Paint paint) {
            paint.getTextBounds(str, 0, str.length(), this.f1939r);
        }

        /* renamed from: a */
        public final void m41122a(Canvas canvas, float f, float f2) {
            float[] fArr = this.f1922a;
            float f3 = fArr[0];
            float f4 = fArr[1];
            float f5 = fArr[fArr.length - 2];
            float f6 = fArr[fArr.length - 1];
            float min = Math.min(f3, f5);
            float max = Math.max(f4, f6);
            float min2 = f - Math.min(f3, f5);
            float max2 = Math.max(f4, f6) - f2;
            String str = "" + (((int) (((min2 * 100.0f) / Math.abs(f5 - f3)) + 0.5d)) / 100.0f);
            m41117a(str, this.f1929h);
            canvas.drawText(str, ((min2 / 2.0f) - (this.f1939r.width() / 2)) + min, f2 - 20.0f, this.f1929h);
            canvas.drawLine(f, f2, Math.min(f3, f5), f2, this.f1928g);
            String str2 = "" + (((int) (((max2 * 100.0f) / Math.abs(f6 - f4)) + 0.5d)) / 100.0f);
            m41117a(str2, this.f1929h);
            canvas.drawText(str2, f + 5.0f, max - ((max2 / 2.0f) - (this.f1939r.height() / 2)), this.f1929h);
            canvas.drawLine(f, f2, f, Math.max(f4, f6), this.f1928g);
        }

        /* renamed from: a */
        public final void m41121a(Canvas canvas, float f, float f2, int i, int i2) {
            String str = "" + (((int) ((((f - (i / 2)) * 100.0f) / (MotionLayout.this.getWidth() - i)) + 0.5d)) / 100.0f);
            m41117a(str, this.f1929h);
            canvas.drawText(str, ((f / 2.0f) - (this.f1939r.width() / 2)) + 0.0f, f2 - 20.0f, this.f1929h);
            canvas.drawLine(f, f2, Math.min(0.0f, 1.0f), f2, this.f1928g);
            String str2 = "" + (((int) ((((f2 - (i2 / 2)) * 100.0f) / (MotionLayout.this.getHeight() - i2)) + 0.5d)) / 100.0f);
            m41117a(str2, this.f1929h);
            canvas.drawText(str2, f + 5.0f, 0.0f - ((f2 / 2.0f) - (this.f1939r.height() / 2)), this.f1929h);
            canvas.drawLine(f, f2, f, Math.max(0.0f, 1.0f), this.f1928g);
        }

        /* renamed from: a */
        public final void m41119a(Canvas canvas, MotionController motionController) {
            this.f1925d.reset();
            for (int i = 0; i <= 50; i++) {
                motionController.m41197a(i / 50, this.f1931j, 0);
                Path path = this.f1925d;
                float[] fArr = this.f1931j;
                path.moveTo(fArr[0], fArr[1]);
                Path path2 = this.f1925d;
                float[] fArr2 = this.f1931j;
                path2.lineTo(fArr2[2], fArr2[3]);
                Path path3 = this.f1925d;
                float[] fArr3 = this.f1931j;
                path3.lineTo(fArr3[4], fArr3[5]);
                Path path4 = this.f1925d;
                float[] fArr4 = this.f1931j;
                path4.lineTo(fArr4[6], fArr4[7]);
                this.f1925d.close();
            }
            this.f1926e.setColor(1140850688);
            canvas.translate(2.0f, 2.0f);
            canvas.drawPath(this.f1925d, this.f1926e);
            canvas.translate(-2.0f, -2.0f);
            this.f1926e.setColor(-65536);
            canvas.drawPath(this.f1925d, this.f1926e);
        }
    }

    /* renamed from: a */
    public void m41172a(int i, float f, float f2) {
        if (this.f1915z != null && this.f1876M != f) {
            this.f1890aa = true;
            this.f1870J = getNanoTime();
            this.f1872K = this.f1915z.m41045d() / 1000.0f;
            this.f1880O = f;
            this.f1883Q = true;
            if (i == 0 || i == 1 || i == 2) {
                if (i == 1) {
                    f = 0.0f;
                } else if (i == 2) {
                    f = 1.0f;
                }
                this.f1891ba.m41372a(this.f1876M, f, f2, this.f1872K, this.f1915z.m41038g(), this.f1915z.m41036h());
                int i2 = this.f1858D;
                this.f1880O = f;
                this.f1858D = i2;
                this.f1852A = this.f1891ba;
            } else if (i != 3) {
                if (i == 4) {
                    this.f1892ca.m41124a(f2, this.f1876M, this.f1915z.m41038g());
                    this.f1852A = this.f1892ca;
                } else if (i == 5) {
                    if (m41174a(f2, this.f1876M, this.f1915z.m41038g())) {
                        this.f1892ca.m41124a(f2, this.f1876M, this.f1915z.m41038g());
                        this.f1852A = this.f1892ca;
                    } else {
                        this.f1891ba.m41372a(this.f1876M, f, f2, this.f1872K, this.f1915z.m41038g(), this.f1915z.m41036h());
                        this.f1854B = 0.0f;
                        int i3 = this.f1858D;
                        this.f1880O = f;
                        this.f1858D = i3;
                        this.f1852A = this.f1891ba;
                    }
                }
            }
            this.f1882P = false;
            this.f1870J = getNanoTime();
            invalidate();
        }
    }

    public MotionLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        m41166a(attributeSet);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* renamed from: b */
    public boolean mo39220b(View view, View view2, int i, int i2) {
        MotionScene.Transition transition;
        MotionScene motionScene = this.f1915z;
        return (motionScene == null || (transition = motionScene.f1981c) == null || transition.m41012e() == null || (this.f1915z.f1981c.m41012e().m40968a() & 2) != 0) ? false : true;
    }

    /* renamed from: a */
    public void m41176a(float f) {
        if (this.f1915z != null) {
            float f2 = this.f1876M;
            float f3 = this.f1874L;
            if (f2 != f3 && this.f1882P) {
                this.f1876M = f3;
            }
            float f4 = this.f1876M;
            if (f4 != f) {
                this.f1890aa = false;
                this.f1880O = f;
                this.f1872K = this.f1915z.m41045d() / 1000.0f;
                setProgress(this.f1880O);
                this.f1852A = this.f1915z.m41040f();
                this.f1882P = false;
                this.f1870J = getNanoTime();
                this.f1883Q = true;
                this.f1874L = f4;
                this.f1876M = f4;
                invalidate();
            }
        }
    }

    /* renamed from: a */
    public void m41165a(View view, float f, float f2, float[] fArr, int i) {
        float f3 = this.f1854B;
        float f4 = this.f1876M;
        if (this.f1852A != null) {
            float signum = Math.signum(this.f1880O - f4);
            float interpolation = this.f1852A.getInterpolation(this.f1876M + 1.0E-5f);
            float interpolation2 = this.f1852A.getInterpolation(this.f1876M);
            f3 = (signum * ((interpolation - interpolation2) / 1.0E-5f)) / this.f1872K;
            f4 = interpolation2;
        }
        Interpolator interpolator = this.f1852A;
        if (interpolator instanceof MotionInterpolator) {
            f3 = ((MotionInterpolator) interpolator).mo41125a();
        }
        float f5 = f3;
        MotionController motionController = this.f1868I.get(view);
        if ((i & 1) == 0) {
            motionController.m41199a(f4, view.getWidth(), view.getHeight(), f, f2, fArr);
        } else {
            motionController.m41200a(f4, f, f2, fArr);
        }
        if (i < 2) {
            fArr[0] = fArr[0] * f5;
            fArr[1] = fArr[1] * f5;
        }
    }

    public MotionLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m41166a(attributeSet);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* renamed from: a */
    public void mo39235a(View view, int i) {
        MotionScene motionScene = this.f1915z;
        if (motionScene != null) {
            float f = this.f1900ka;
            float f2 = this.f1903na;
            motionScene.m41048c(f / f2, this.f1901la / f2);
        }
    }

    @Override // androidx.core.view.NestedScrollingParent3
    /* renamed from: a */
    public void mo39232a(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        if (!(!this.f1899ja && i == 0 && i2 == 0)) {
            iArr[0] = iArr[0] + i3;
            iArr[1] = iArr[1] + i4;
        }
        this.f1899ja = false;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* renamed from: a */
    public void mo39231a(final View view, int i, int i2, int[] iArr, int i3) {
        MotionScene.Transition transition;
        TouchResponse e;
        int e2;
        MotionScene motionScene = this.f1915z;
        if (motionScene != null && (transition = motionScene.f1981c) != null && transition.m41010f()) {
            MotionScene.Transition transition2 = this.f1915z.f1981c;
            if (transition2 == null || !transition2.m41010f() || (e = transition2.m41012e()) == null || (e2 = e.m40954e()) == -1 || view.getId() == e2) {
                MotionScene motionScene2 = this.f1915z;
                if (motionScene2 != null && motionScene2.m41035i()) {
                    float f = this.f1874L;
                    if ((f == 1.0f || f == 0.0f) && view.canScrollVertically(-1)) {
                        return;
                    }
                }
                if (!(transition2.m41012e() == null || (this.f1915z.f1981c.m41012e().m40968a() & 1) == 0)) {
                    float a = this.f1915z.m41071a(i, i2);
                    if ((this.f1876M <= 0.0f && a < 0.0f) || (this.f1876M >= 1.0f && a > 0.0f)) {
                        if (Build.VERSION.SDK_INT >= 21) {
                            view.setNestedScrollingEnabled(false);
                            view.post(new Runnable() { // from class: androidx.constraintlayout.motion.widget.MotionLayout.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    view.setNestedScrollingEnabled(true);
                                }
                            });
                            return;
                        }
                        return;
                    }
                }
                float f2 = this.f1874L;
                long nanoTime = getNanoTime();
                float f3 = i;
                this.f1900ka = f3;
                float f4 = i2;
                this.f1901la = f4;
                this.f1903na = (float) ((nanoTime - this.f1902ma) * 1.0E-9d);
                this.f1902ma = nanoTime;
                this.f1915z.m41054b(f3, f4);
                if (f2 != this.f1874L) {
                    iArr[0] = i;
                    iArr[1] = i2;
                }
                m41159a(false);
                if (iArr[0] != 0 || iArr[1] != 0) {
                    this.f1899ja = true;
                }
            }
        }
    }

    /* renamed from: a */
    public void m41159a(boolean z) {
        float f;
        boolean z2;
        int i;
        if (this.f1878N == -1) {
            this.f1878N = getNanoTime();
        }
        float f2 = this.f1876M;
        if (f2 > 0.0f && f2 < 1.0f) {
            this.f1858D = -1;
        }
        boolean z3 = false;
        if (this.f1904oa || (this.f1883Q && (z || this.f1880O != this.f1876M))) {
            float signum = Math.signum(this.f1880O - this.f1876M);
            long nanoTime = getNanoTime();
            if (!(this.f1852A instanceof MotionInterpolator)) {
                f = ((((float) (nanoTime - this.f1878N)) * signum) * 1.0E-9f) / this.f1872K;
                this.f1854B = f;
            } else {
                f = 0.0f;
            }
            float f3 = this.f1876M + f;
            if (this.f1882P) {
                f3 = this.f1880O;
            }
            int i2 = (signum > 0.0f ? 1 : (signum == 0.0f ? 0 : -1));
            if ((i2 <= 0 || f3 < this.f1880O) && (signum > 0.0f || f3 > this.f1880O)) {
                z2 = false;
            } else {
                f3 = this.f1880O;
                this.f1883Q = false;
                z2 = true;
            }
            this.f1876M = f3;
            this.f1874L = f3;
            this.f1878N = nanoTime;
            Interpolator interpolator = this.f1852A;
            if (interpolator != null && !z2) {
                if (this.f1890aa) {
                    float interpolation = interpolator.getInterpolation(((float) (nanoTime - this.f1870J)) * 1.0E-9f);
                    this.f1876M = interpolation;
                    this.f1878N = nanoTime;
                    Interpolator interpolator2 = this.f1852A;
                    if (interpolator2 instanceof MotionInterpolator) {
                        float a = ((MotionInterpolator) interpolator2).mo41125a();
                        this.f1854B = a;
                        if (Math.abs(a) * this.f1872K <= 1.0E-5f) {
                            this.f1883Q = false;
                        }
                        if (a > 0.0f && interpolation >= 1.0f) {
                            this.f1876M = 1.0f;
                            this.f1883Q = false;
                            interpolation = 1.0f;
                        }
                        if (a < 0.0f && interpolation <= 0.0f) {
                            this.f1876M = 0.0f;
                            this.f1883Q = false;
                            f3 = 0.0f;
                        }
                    }
                    f3 = interpolation;
                } else {
                    float interpolation2 = interpolator.getInterpolation(f3);
                    Interpolator interpolator3 = this.f1852A;
                    if (interpolator3 instanceof MotionInterpolator) {
                        this.f1854B = ((MotionInterpolator) interpolator3).mo41125a();
                    } else {
                        this.f1854B = ((interpolator3.getInterpolation(f3 + f) - interpolation2) * signum) / f;
                    }
                    f3 = interpolation2;
                }
            }
            if (Math.abs(this.f1854B) > 1.0E-5f) {
                setState(TransitionState.MOVING);
            }
            if ((i2 > 0 && f3 >= this.f1880O) || (signum <= 0.0f && f3 <= this.f1880O)) {
                f3 = this.f1880O;
                this.f1883Q = false;
            }
            int i3 = (f3 > 1.0f ? 1 : (f3 == 1.0f ? 0 : -1));
            if (i3 >= 0 || f3 <= 0.0f) {
                this.f1883Q = false;
                setState(TransitionState.FINISHED);
            }
            int childCount = getChildCount();
            this.f1904oa = false;
            long nanoTime2 = getNanoTime();
            this.f1863Fa = f3;
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = getChildAt(i4);
                MotionController motionController = this.f1868I.get(childAt);
                if (motionController != null) {
                    this.f1904oa = motionController.m41193a(childAt, f3, nanoTime2, this.f1865Ga) | this.f1904oa;
                }
            }
            boolean z4 = (i2 > 0 && f3 >= this.f1880O) || (signum <= 0.0f && f3 <= this.f1880O);
            if (!this.f1904oa && !this.f1883Q && z4) {
                setState(TransitionState.FINISHED);
            }
            if (this.f1914ya) {
                requestLayout();
            }
            this.f1904oa = (!z4) | this.f1904oa;
            if (!(f3 > 0.0f || (i = this.f1856C) == -1 || this.f1858D == i)) {
                this.f1858D = i;
                this.f1915z.m41070a(i).m40488a(this);
                setState(TransitionState.FINISHED);
                z3 = true;
            }
            if (f3 >= 1.0d) {
                int i5 = this.f1858D;
                int i6 = this.f1860E;
                if (i5 != i6) {
                    this.f1858D = i6;
                    this.f1915z.m41070a(i6).m40488a(this);
                    setState(TransitionState.FINISHED);
                    z3 = true;
                }
            }
            if (this.f1904oa || this.f1883Q) {
                invalidate();
            } else if ((i2 > 0 && i3 == 0) || (signum < 0.0f && f3 == 0.0f)) {
                setState(TransitionState.FINISHED);
            }
            if ((!this.f1904oa && this.f1883Q && i2 > 0 && i3 == 0) || (signum < 0.0f && f3 == 0.0f)) {
                m41131l();
            }
        }
        float f4 = this.f1876M;
        if (f4 >= 1.0f) {
            if (this.f1858D != this.f1860E) {
                z3 = true;
            }
            this.f1858D = this.f1860E;
        } else if (f4 <= 0.0f) {
            if (this.f1858D != this.f1856C) {
                z3 = true;
            }
            this.f1858D = this.f1856C;
        }
        this.f1875La |= z3;
        if (z3 && !this.f1867Ha) {
            requestLayout();
        }
        this.f1874L = this.f1876M;
    }

    /* renamed from: a */
    public final void m41166a(AttributeSet attributeSet) {
        MotionScene motionScene;
        f1851y = isInEditMode();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C0220R.styleable.MotionLayout);
            int indexCount = obtainStyledAttributes.getIndexCount();
            boolean z = true;
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == C0220R.styleable.MotionLayout_layoutDescription) {
                    this.f1915z = new MotionScene(getContext(), this, obtainStyledAttributes.getResourceId(index, -1));
                } else if (index == C0220R.styleable.MotionLayout_currentState) {
                    this.f1858D = obtainStyledAttributes.getResourceId(index, -1);
                } else if (index == C0220R.styleable.MotionLayout_motionProgress) {
                    this.f1880O = obtainStyledAttributes.getFloat(index, 0.0f);
                    this.f1883Q = true;
                } else if (index == C0220R.styleable.MotionLayout_applyMotionScene) {
                    z = obtainStyledAttributes.getBoolean(index, z);
                } else if (index == C0220R.styleable.MotionLayout_showPaths) {
                    if (this.f1888V == 0) {
                        this.f1888V = obtainStyledAttributes.getBoolean(index, false) ? 2 : 0;
                    }
                } else if (index == C0220R.styleable.MotionLayout_motionDebug) {
                    this.f1888V = obtainStyledAttributes.getInt(index, 0);
                }
            }
            obtainStyledAttributes.recycle();
            if (this.f1915z == null) {
                Log.e("MotionLayout", "WARNING NO app:layoutDescription tag");
            }
            if (!z) {
                this.f1915z = null;
            }
        }
        if (this.f1888V != 0) {
            m41150e();
        }
        if (this.f1858D == -1 && (motionScene = this.f1915z) != null) {
            this.f1858D = motionScene.m41033k();
            this.f1856C = this.f1915z.m41033k();
            this.f1860E = this.f1915z.m41042e();
        }
    }

    /* renamed from: a */
    public final void m41168a(int i, ConstraintSet constraintSet) {
        String a = Debug.m41361a(getContext(), i);
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            int id = childAt.getId();
            if (id == -1) {
                Log.w("MotionLayout", "CHECK: " + a + " ALL VIEWS SHOULD HAVE ID's " + childAt.getClass().getName() + " does not!");
            }
            if (constraintSet.m40482b(id) == null) {
                Log.w("MotionLayout", "CHECK: " + a + " NO CONSTRAINTS for " + Debug.m41360a(childAt));
            }
        }
        int[] b = constraintSet.m40483b();
        for (int i3 = 0; i3 < b.length; i3++) {
            int i4 = b[i3];
            String a2 = Debug.m41361a(getContext(), i4);
            if (findViewById(b[i3]) == null) {
                Log.w("MotionLayout", "CHECK: " + a + " NO View matches id " + a2);
            }
            if (constraintSet.m40477c(i4) == -1) {
                Log.w("MotionLayout", "CHECK: " + a + "(" + a2 + ") no LAYOUT_HEIGHT");
            }
            if (constraintSet.m40471g(i4) == -1) {
                Log.w("MotionLayout", "CHECK: " + a + "(" + a2 + ") no LAYOUT_HEIGHT");
            }
        }
    }

    /* renamed from: a */
    public final void m41160a(MotionScene.Transition transition) {
        Log.v("MotionLayout", "CHECK: transition = " + transition.m41027a(getContext()));
        Log.v("MotionLayout", "CHECK: transition.setDuration = " + transition.m41029a());
        if (transition.m41014d() == transition.m41020b()) {
            Log.e("MotionLayout", "CHECK: start and end constraint set should not be the same!");
        }
    }

    /* renamed from: a */
    public final boolean m41173a(float f, float f2, View view, MotionEvent motionEvent) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                if (m41173a(view.getLeft() + f, view.getTop() + f2, viewGroup.getChildAt(i), motionEvent)) {
                    return true;
                }
            }
        }
        this.f1877Ma.set(view.getLeft() + f, view.getTop() + f2, f + view.getRight(), f2 + view.getBottom());
        if (motionEvent.getAction() == 0) {
            if (this.f1877Ma.contains(motionEvent.getX(), motionEvent.getY()) && view.onTouchEvent(motionEvent)) {
                return true;
            }
        } else if (view.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    /* renamed from: a */
    public void m41171a(int i, float f, float f2, float f3, float[] fArr) {
        String str;
        HashMap<View, MotionController> hashMap = this.f1868I;
        View b = m40517b(i);
        MotionController motionController = hashMap.get(b);
        if (motionController != null) {
            motionController.m41200a(f, f2, f3, fArr);
            float y = b.getY();
            float f4 = this.f1887U;
            int i2 = ((f - this.f1886T) > 0.0f ? 1 : ((f - this.f1886T) == 0.0f ? 0 : -1));
            this.f1886T = f;
            this.f1887U = y;
            return;
        }
        if (b == null) {
            str = "" + i;
        } else {
            str = b.getContext().getResources().getResourceName(i);
        }
        Log.w("MotionLayout", "WARNING could not find view id " + str);
    }

    /* renamed from: a */
    public void m41167a(int i, boolean z, float f) {
        TransitionListener transitionListener = this.f1885S;
        if (transitionListener != null) {
            transitionListener.mo40947a(this, i, z, f);
        }
        ArrayList<TransitionListener> arrayList = this.f1907ra;
        if (arrayList != null) {
            Iterator<TransitionListener> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().mo40947a(this, i, z, f);
            }
        }
    }
}
