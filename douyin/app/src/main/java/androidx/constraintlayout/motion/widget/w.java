package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.R;
import androidx.core.widget.NestedScrollView;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TouchResponse.java */
/* loaded from: classes.dex */
public class w {
    private static final int A = 1;
    private static final int B = 2;
    private static final int C = 3;
    private static final int D = 4;
    private static final int E = 5;
    private static final int F = 0;
    private static final int G = 1;
    private static final int H = 2;
    private static final int I = 3;
    private static final int J = 4;
    private static final int K = 5;
    private static final int L = 6;
    static final int M = 1;
    static final int N = 2;
    private static final String v = "TouchResponse";
    private static final boolean w = false;
    private static final float[][] x = {new float[]{0.5f, 0.0f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}, new float[]{0.5f, 1.0f}, new float[]{0.5f, 0.5f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}};
    private static final float[][] y = {new float[]{0.0f, -1.0f}, new float[]{0.0f, 1.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}};
    private static final int z = 0;
    private float m;
    private float n;
    private final MotionLayout o;

    /* renamed from: a  reason: collision with root package name */
    private int f418a = 0;

    /* renamed from: b  reason: collision with root package name */
    private int f419b = 0;

    /* renamed from: c  reason: collision with root package name */
    private int f420c = 0;

    /* renamed from: d  reason: collision with root package name */
    private int f421d = -1;
    private int e = -1;
    private int f = -1;
    private float g = 0.5f;
    private float h = 0.5f;
    private float i = 0.0f;
    private float j = 1.0f;
    private boolean k = false;
    private float[] l = new float[2];
    private float p = 4.0f;
    private float q = 1.2f;
    private boolean r = true;
    private float s = 1.0f;
    private int t = 0;
    private float u = 10.0f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TouchResponse.java */
    /* loaded from: classes.dex */
    public class a implements View.OnTouchListener {
        a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TouchResponse.java */
    /* loaded from: classes.dex */
    public class b implements NestedScrollView.b {
        b() {
        }

        @Override // androidx.core.widget.NestedScrollView.b
        public void a(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public w(Context context, MotionLayout motionLayout, XmlPullParser xmlPullParser) {
        this.o = motionLayout;
        a(context, Xml.asAttributeSet(xmlPullParser));
    }

    public void a(boolean z2) {
        if (z2) {
            float[][] fArr = y;
            fArr[4] = fArr[3];
            fArr[5] = fArr[2];
            float[][] fArr2 = x;
            fArr2[5] = fArr2[2];
            fArr2[6] = fArr2[1];
        } else {
            float[][] fArr3 = y;
            fArr3[4] = fArr3[2];
            fArr3[5] = fArr3[3];
            float[][] fArr4 = x;
            fArr4[5] = fArr4[1];
            fArr4[6] = fArr4[2];
        }
        float[][] fArr5 = x;
        int i = this.f418a;
        this.h = fArr5[i][0];
        this.g = fArr5[i][1];
        float[][] fArr6 = y;
        int i2 = this.f419b;
        this.i = fArr6[i2][0];
        this.j = fArr6[i2][1];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float b(float f, float f2) {
        this.o.a(this.f421d, this.o.getProgress(), this.h, this.g, this.l);
        if (this.i != 0.0f) {
            float[] fArr = this.l;
            if (fArr[0] == 0.0f) {
                fArr[0] = 1.0E-7f;
            }
            return (f * this.i) / this.l[0];
        }
        float[] fArr2 = this.l;
        if (fArr2[1] == 0.0f) {
            fArr2[1] = 1.0E-7f;
        }
        return (f2 * this.j) / this.l[1];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(float f, float f2) {
        float f3;
        float progress = this.o.getProgress();
        if (!this.k) {
            this.k = true;
            this.o.setProgress(progress);
        }
        this.o.a(this.f421d, progress, this.h, this.g, this.l);
        float f4 = this.i;
        float[] fArr = this.l;
        if (Math.abs((f4 * fArr[0]) + (this.j * fArr[1])) < 0.01d) {
            float[] fArr2 = this.l;
            fArr2[0] = 0.01f;
            fArr2[1] = 0.01f;
        }
        float f5 = this.i;
        if (f5 != 0.0f) {
            f3 = (f * f5) / this.l[0];
        } else {
            f3 = (f2 * this.j) / this.l[1];
        }
        float max = Math.max(Math.min(progress + f3, 1.0f), 0.0f);
        if (max != this.o.getProgress()) {
            this.o.setProgress(max);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(float f, float f2) {
        float f3;
        boolean z2 = false;
        this.k = false;
        float progress = this.o.getProgress();
        this.o.a(this.f421d, progress, this.h, this.g, this.l);
        float f4 = this.i;
        float[] fArr = this.l;
        float f5 = fArr[0];
        float f6 = this.j;
        float f7 = fArr[1];
        if (f4 != 0.0f) {
            f3 = (f * f4) / fArr[0];
        } else {
            f3 = (f2 * f6) / fArr[1];
        }
        if (!Float.isNaN(f3)) {
            progress += f3 / 3.0f;
        }
        if (progress != 0.0f) {
            float f8 = 1.0f;
            boolean z3 = progress != 1.0f;
            if (this.f420c != 3) {
                z2 = true;
            }
            if (z2 && z3) {
                MotionLayout motionLayout = this.o;
                int i = this.f420c;
                if (progress < 0.5d) {
                    f8 = 0.0f;
                }
                motionLayout.a(i, f8, f3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(float f, float f2) {
        this.m = f;
        this.n = f2;
    }

    public void f(float f, float f2) {
        this.h = f;
        this.g = f2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void g(float f, float f2) {
        this.m = f;
        this.n = f2;
        this.k = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h() {
        View view;
        int i = this.f421d;
        if (i != -1) {
            view = this.o.findViewById(i);
            if (view == null) {
                Log.e(v, "cannot find TouchAnchorId @id/" + c.a(this.o.getContext(), this.f421d));
            }
        } else {
            view = null;
        }
        if (view instanceof NestedScrollView) {
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            nestedScrollView.setOnTouchListener(new a());
            nestedScrollView.setOnScrollChangeListener(new b());
        }
    }

    public String toString() {
        return this.i + " , " + this.j;
    }

    public float e() {
        return this.p;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean f() {
        return this.r;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int g() {
        return this.e;
    }

    public void b(float f) {
        this.p = f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float d() {
        return this.q;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public RectF b(ViewGroup viewGroup, RectF rectF) {
        View findViewById;
        int i = this.e;
        if (i == -1 || (findViewById = viewGroup.findViewById(i)) == null) {
            return null;
        }
        rectF.set(findViewById.getLeft(), findViewById.getTop(), findViewById.getRight(), findViewById.getBottom());
        return rectF;
    }

    private void a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.OnSwipe);
        a(obtainStyledAttributes);
        obtainStyledAttributes.recycle();
    }

    public int b() {
        return this.t;
    }

    private void a(TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArray.getIndex(i);
            if (index == R.styleable.OnSwipe_touchAnchorId) {
                this.f421d = typedArray.getResourceId(index, this.f421d);
            } else if (index == R.styleable.OnSwipe_touchAnchorSide) {
                this.f418a = typedArray.getInt(index, this.f418a);
                float[][] fArr = x;
                int i2 = this.f418a;
                this.h = fArr[i2][0];
                this.g = fArr[i2][1];
            } else if (index == R.styleable.OnSwipe_dragDirection) {
                this.f419b = typedArray.getInt(index, this.f419b);
                float[][] fArr2 = y;
                int i3 = this.f419b;
                this.i = fArr2[i3][0];
                this.j = fArr2[i3][1];
            } else if (index == R.styleable.OnSwipe_maxVelocity) {
                this.p = typedArray.getFloat(index, this.p);
            } else if (index == R.styleable.OnSwipe_maxAcceleration) {
                this.q = typedArray.getFloat(index, this.q);
            } else if (index == R.styleable.OnSwipe_moveWhenScrollAtTop) {
                this.r = typedArray.getBoolean(index, this.r);
            } else if (index == R.styleable.OnSwipe_dragScale) {
                this.s = typedArray.getFloat(index, this.s);
            } else if (index == R.styleable.OnSwipe_dragThreshold) {
                this.u = typedArray.getFloat(index, this.u);
            } else if (index == R.styleable.OnSwipe_touchRegionId) {
                this.e = typedArray.getResourceId(index, this.e);
            } else if (index == R.styleable.OnSwipe_onTouchUp) {
                this.f420c = typedArray.getInt(index, this.f420c);
            } else if (index == R.styleable.OnSwipe_nestedScrollFlags) {
                this.t = typedArray.getInteger(index, 0);
            } else if (index == R.styleable.OnSwipe_limitBoundsTo) {
                this.f = typedArray.getResourceId(index, 0);
            }
        }
    }

    int c() {
        return this.f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(MotionEvent motionEvent, MotionLayout.f fVar, int i, s sVar) {
        float f;
        int i2;
        float f2;
        fVar.a(motionEvent);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.m = motionEvent.getRawX();
            this.n = motionEvent.getRawY();
            this.k = false;
        } else if (action == 1) {
            this.k = false;
            fVar.c(1000);
            float b2 = fVar.b();
            float a2 = fVar.a();
            float progress = this.o.getProgress();
            int i3 = this.f421d;
            if (i3 != -1) {
                this.o.a(i3, progress, this.h, this.g, this.l);
            } else {
                float min = Math.min(this.o.getWidth(), this.o.getHeight());
                float[] fArr = this.l;
                fArr[1] = this.j * min;
                fArr[0] = min * this.i;
            }
            float f3 = this.i;
            float[] fArr2 = this.l;
            float f4 = fArr2[0];
            float f5 = fArr2[1];
            if (f3 != 0.0f) {
                f = b2 / fArr2[0];
            } else {
                f = a2 / fArr2[1];
            }
            float f6 = !Float.isNaN(f) ? (f / 3.0f) + progress : progress;
            if (f6 != 0.0f && f6 != 1.0f && (i2 = this.f420c) != 3) {
                this.o.a(i2, ((double) f6) < 0.5d ? 0.0f : 1.0f, f);
                if (0.0f >= progress || 1.0f <= progress) {
                    this.o.setState(MotionLayout.j.FINISHED);
                }
            } else if (0.0f >= f6 || 1.0f <= f6) {
                this.o.setState(MotionLayout.j.FINISHED);
            }
        } else if (action == 2) {
            float rawY = motionEvent.getRawY() - this.n;
            float rawX = motionEvent.getRawX() - this.m;
            if (Math.abs((this.i * rawX) + (this.j * rawY)) > this.u || this.k) {
                float progress2 = this.o.getProgress();
                if (!this.k) {
                    this.k = true;
                    this.o.setProgress(progress2);
                }
                int i4 = this.f421d;
                if (i4 != -1) {
                    this.o.a(i4, progress2, this.h, this.g, this.l);
                } else {
                    float min2 = Math.min(this.o.getWidth(), this.o.getHeight());
                    float[] fArr3 = this.l;
                    fArr3[1] = this.j * min2;
                    fArr3[0] = min2 * this.i;
                }
                float f7 = this.i;
                float[] fArr4 = this.l;
                if (Math.abs(((f7 * fArr4[0]) + (this.j * fArr4[1])) * this.s) < 0.01d) {
                    float[] fArr5 = this.l;
                    fArr5[0] = 0.01f;
                    fArr5[1] = 0.01f;
                }
                if (this.i != 0.0f) {
                    f2 = rawX / this.l[0];
                } else {
                    f2 = rawY / this.l[1];
                }
                float max = Math.max(Math.min(progress2 + f2, 1.0f), 0.0f);
                if (max != this.o.getProgress()) {
                    this.o.setProgress(max);
                    fVar.c(1000);
                    this.o.W0 = this.i != 0.0f ? fVar.b() / this.l[0] : fVar.a() / this.l[1];
                } else {
                    this.o.W0 = 0.0f;
                }
                this.m = motionEvent.getRawX();
                this.n = motionEvent.getRawY();
            }
        }
    }

    public void a(int i) {
        this.f421d = i;
    }

    public int a() {
        return this.f421d;
    }

    public void a(float f) {
        this.q = f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public RectF a(ViewGroup viewGroup, RectF rectF) {
        View findViewById;
        int i = this.f;
        if (i == -1 || (findViewById = viewGroup.findViewById(i)) == null) {
            return null;
        }
        rectF.set(findViewById.getLeft(), findViewById.getTop(), findViewById.getRight(), findViewById.getBottom());
        return rectF;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float a(float f, float f2) {
        return (f * this.i) + (f2 * this.j);
    }
}
