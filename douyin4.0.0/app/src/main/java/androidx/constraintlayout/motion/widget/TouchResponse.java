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
import androidx.constraintlayout.widget.C0416R;
import androidx.core.widget.NestedScrollView;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.constraintlayout.motion.widget.w */
/* loaded from: classes.dex */
public class TouchResponse {

    /* renamed from: A */
    private static final int f2650A = 5;

    /* renamed from: B */
    private static final int f2651B = 0;

    /* renamed from: C */
    private static final int f2652C = 1;

    /* renamed from: D */
    private static final int f2653D = 2;

    /* renamed from: E */
    private static final int f2654E = 3;

    /* renamed from: F */
    private static final int f2655F = 4;

    /* renamed from: G */
    private static final int f2656G = 5;

    /* renamed from: H */
    private static final int f2657H = 6;

    /* renamed from: a */
    static final int f2658a = 1;

    /* renamed from: b */
    static final int f2659b = 2;

    /* renamed from: c */
    private static final String f2660c = "TouchResponse";

    /* renamed from: d */
    private static final boolean f2661d = false;

    /* renamed from: t */
    private static final float[][] f2662t = {new float[]{0.5f, 0.0f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}, new float[]{0.5f, 1.0f}, new float[]{0.5f, 0.5f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}};

    /* renamed from: u */
    private static final float[][] f2663u = {new float[]{0.0f, -1.0f}, new float[]{0.0f, 1.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}};

    /* renamed from: v */
    private static final int f2664v = 0;

    /* renamed from: w */
    private static final int f2665w = 1;

    /* renamed from: x */
    private static final int f2666x = 2;

    /* renamed from: y */
    private static final int f2667y = 3;

    /* renamed from: z */
    private static final int f2668z = 4;

    /* renamed from: q */
    private float f2687q;

    /* renamed from: r */
    private float f2688r;

    /* renamed from: s */
    private final MotionLayout f2689s;

    /* renamed from: e */
    private int f2675e = 0;

    /* renamed from: f */
    private int f2676f = 0;

    /* renamed from: g */
    private int f2677g = 0;

    /* renamed from: h */
    private int f2678h = -1;

    /* renamed from: i */
    private int f2679i = -1;

    /* renamed from: j */
    private int f2680j = -1;

    /* renamed from: k */
    private float f2681k = 0.5f;

    /* renamed from: l */
    private float f2682l = 0.5f;

    /* renamed from: m */
    private float f2683m = 0.0f;

    /* renamed from: n */
    private float f2684n = 1.0f;

    /* renamed from: o */
    private boolean f2685o = false;

    /* renamed from: p */
    private float[] f2686p = new float[2];

    /* renamed from: I */
    private float f2669I = 4.0f;

    /* renamed from: J */
    private float f2670J = 1.2f;

    /* renamed from: K */
    private boolean f2671K = true;

    /* renamed from: L */
    private float f2672L = 1.0f;

    /* renamed from: M */
    private int f2673M = 0;

    /* renamed from: N */
    private float f2674N = 10.0f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public TouchResponse(Context context, MotionLayout motionLayout, XmlPullParser xmlPullParser) {
        this.f2689s = motionLayout;
        m41486a(context, Xml.asAttributeSet(xmlPullParser));
    }

    /* renamed from: a */
    public void m41482a(boolean z) {
        if (z) {
            float[][] fArr = f2663u;
            fArr[4] = fArr[3];
            fArr[5] = fArr[2];
            float[][] fArr2 = f2662t;
            fArr2[5] = fArr2[2];
            fArr2[6] = fArr2[1];
        } else {
            float[][] fArr3 = f2663u;
            fArr3[4] = fArr3[2];
            fArr3[5] = fArr3[3];
            float[][] fArr4 = f2662t;
            fArr4[5] = fArr4[1];
            fArr4[6] = fArr4[2];
        }
        float[][] fArr5 = f2662t;
        int i = this.f2675e;
        this.f2682l = fArr5[i][0];
        this.f2681k = fArr5[i][1];
        float[][] fArr6 = f2663u;
        int i2 = this.f2676f;
        this.f2683m = fArr6[i2][0];
        this.f2684n = fArr6[i2][1];
    }

    /* renamed from: a */
    private void m41486a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0416R.styleable.OnSwipe);
        m41485a(obtainStyledAttributes);
        obtainStyledAttributes.recycle();
    }

    /* renamed from: a */
    private void m41485a(TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArray.getIndex(i);
            if (index == C0416R.styleable.OnSwipe_touchAnchorId) {
                this.f2678h = typedArray.getResourceId(index, this.f2678h);
            } else if (index == C0416R.styleable.OnSwipe_touchAnchorSide) {
                this.f2675e = typedArray.getInt(index, this.f2675e);
                float[][] fArr = f2662t;
                int i2 = this.f2675e;
                this.f2682l = fArr[i2][0];
                this.f2681k = fArr[i2][1];
            } else if (index == C0416R.styleable.OnSwipe_dragDirection) {
                this.f2676f = typedArray.getInt(index, this.f2676f);
                float[][] fArr2 = f2663u;
                int i3 = this.f2676f;
                this.f2683m = fArr2[i3][0];
                this.f2684n = fArr2[i3][1];
            } else if (index == C0416R.styleable.OnSwipe_maxVelocity) {
                this.f2669I = typedArray.getFloat(index, this.f2669I);
            } else if (index == C0416R.styleable.OnSwipe_maxAcceleration) {
                this.f2670J = typedArray.getFloat(index, this.f2670J);
            } else if (index == C0416R.styleable.OnSwipe_moveWhenScrollAtTop) {
                this.f2671K = typedArray.getBoolean(index, this.f2671K);
            } else if (index == C0416R.styleable.OnSwipe_dragScale) {
                this.f2672L = typedArray.getFloat(index, this.f2672L);
            } else if (index == C0416R.styleable.OnSwipe_dragThreshold) {
                this.f2674N = typedArray.getFloat(index, this.f2674N);
            } else if (index == C0416R.styleable.OnSwipe_touchRegionId) {
                this.f2679i = typedArray.getResourceId(index, this.f2679i);
            } else if (index == C0416R.styleable.OnSwipe_onTouchUp) {
                this.f2677g = typedArray.getInt(index, this.f2677g);
            } else if (index == C0416R.styleable.OnSwipe_nestedScrollFlags) {
                this.f2673M = typedArray.getInteger(index, 0);
            } else if (index == C0416R.styleable.OnSwipe_limitBoundsTo) {
                this.f2680j = typedArray.getResourceId(index, 0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m41488a(float f, float f2) {
        this.f2687q = f;
        this.f2688r = f2;
        this.f2685o = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m41484a(MotionEvent motionEvent, MotionLayout.AbstractC0315d dVar, int i, MotionScene sVar) {
        float f;
        int i2;
        float f2;
        dVar.mo41929a(motionEvent);
        switch (motionEvent.getAction()) {
            case 0:
                this.f2687q = motionEvent.getRawX();
                this.f2688r = motionEvent.getRawY();
                this.f2685o = false;
                return;
            case 1:
                this.f2685o = false;
                dVar.mo41931a(1000);
                float c = dVar.mo41926c();
                float d = dVar.mo41924d();
                float progress = this.f2689s.getProgress();
                int i3 = this.f2678h;
                if (i3 != -1) {
                    this.f2689s.m42015a(i3, progress, this.f2682l, this.f2681k, this.f2686p);
                } else {
                    float min = Math.min(this.f2689s.getWidth(), this.f2689s.getHeight());
                    float[] fArr = this.f2686p;
                    fArr[1] = this.f2684n * min;
                    fArr[0] = min * this.f2683m;
                }
                float f3 = this.f2683m;
                float[] fArr2 = this.f2686p;
                float f4 = fArr2[0];
                float f5 = this.f2684n;
                float f6 = fArr2[1];
                if (f3 != 0.0f) {
                    f = c / fArr2[0];
                } else {
                    f = d / fArr2[1];
                }
                float f7 = !Float.isNaN(f) ? (f / 3.0f) + progress : progress;
                if (f7 != 0.0f && f7 != 1.0f && (i2 = this.f2677g) != 3) {
                    this.f2689s.m42016a(i2, ((double) f7) < 0.5d ? 0.0f : 1.0f, f);
                    if (0.0f >= progress || 1.0f <= progress) {
                        this.f2689s.setState(MotionLayout.EnumC0319h.FINISHED);
                        return;
                    }
                    return;
                } else if (0.0f >= f7 || 1.0f <= f7) {
                    this.f2689s.setState(MotionLayout.EnumC0319h.FINISHED);
                    return;
                } else {
                    return;
                }
            case 2:
                float rawY = motionEvent.getRawY() - this.f2688r;
                float rawX = motionEvent.getRawX() - this.f2687q;
                if (Math.abs((this.f2683m * rawX) + (this.f2684n * rawY)) > this.f2674N || this.f2685o) {
                    float progress2 = this.f2689s.getProgress();
                    if (!this.f2685o) {
                        this.f2685o = true;
                        this.f2689s.setProgress(progress2);
                    }
                    int i4 = this.f2678h;
                    if (i4 != -1) {
                        this.f2689s.m42015a(i4, progress2, this.f2682l, this.f2681k, this.f2686p);
                    } else {
                        float min2 = Math.min(this.f2689s.getWidth(), this.f2689s.getHeight());
                        float[] fArr3 = this.f2686p;
                        fArr3[1] = this.f2684n * min2;
                        fArr3[0] = min2 * this.f2683m;
                    }
                    float f8 = this.f2683m;
                    float[] fArr4 = this.f2686p;
                    if (Math.abs(((f8 * fArr4[0]) + (this.f2684n * fArr4[1])) * this.f2672L) < 0.01d) {
                        float[] fArr5 = this.f2686p;
                        fArr5[0] = 0.01f;
                        fArr5[1] = 0.01f;
                    }
                    if (this.f2683m != 0.0f) {
                        f2 = rawX / this.f2686p[0];
                    } else {
                        f2 = rawY / this.f2686p[1];
                    }
                    float max = Math.max(Math.min(progress2 + f2, 1.0f), 0.0f);
                    if (max != this.f2689s.getProgress()) {
                        this.f2689s.setProgress(max);
                        dVar.mo41931a(1000);
                        this.f2689s.f2121k = this.f2683m != 0.0f ? dVar.mo41926c() / this.f2686p[0] : dVar.mo41924d() / this.f2686p[1];
                    } else {
                        this.f2689s.f2121k = 0.0f;
                    }
                    this.f2687q = motionEvent.getRawX();
                    this.f2688r = motionEvent.getRawY();
                    return;
                }
                return;
            default:
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m41479b(float f, float f2) {
        this.f2687q = f;
        this.f2688r = f2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public float m41476c(float f, float f2) {
        this.f2689s.m42015a(this.f2678h, this.f2689s.getProgress(), this.f2682l, this.f2681k, this.f2686p);
        if (this.f2683m != 0.0f) {
            float[] fArr = this.f2686p;
            if (fArr[0] == 0.0f) {
                fArr[0] = 1.0E-7f;
            }
            return (f * this.f2683m) / this.f2686p[0];
        }
        float[] fArr2 = this.f2686p;
        if (fArr2[1] == 0.0f) {
            fArr2[1] = 1.0E-7f;
        }
        return (f2 * this.f2684n) / this.f2686p[1];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void m41474d(float f, float f2) {
        float f3;
        boolean z = false;
        this.f2685o = false;
        float progress = this.f2689s.getProgress();
        this.f2689s.m42015a(this.f2678h, progress, this.f2682l, this.f2681k, this.f2686p);
        float f4 = this.f2683m;
        float[] fArr = this.f2686p;
        float f5 = fArr[0];
        float f6 = this.f2684n;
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
            boolean z2 = progress != 1.0f;
            if (this.f2677g != 3) {
                z = true;
            }
            if (z && z2) {
                MotionLayout motionLayout = this.f2689s;
                int i = this.f2677g;
                if (progress < 0.5d) {
                    f8 = 0.0f;
                }
                motionLayout.m42016a(i, f8, f3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void m41472e(float f, float f2) {
        float f3;
        float f4 = this.f2683m;
        float f5 = this.f2684n;
        float progress = this.f2689s.getProgress();
        if (!this.f2685o) {
            this.f2685o = true;
            this.f2689s.setProgress(progress);
        }
        this.f2689s.m42015a(this.f2678h, progress, this.f2682l, this.f2681k, this.f2686p);
        float f6 = this.f2683m;
        float[] fArr = this.f2686p;
        if (Math.abs((f6 * fArr[0]) + (this.f2684n * fArr[1])) < 0.01d) {
            float[] fArr2 = this.f2686p;
            fArr2[0] = 0.01f;
            fArr2[1] = 0.01f;
        }
        float f7 = this.f2683m;
        if (f7 != 0.0f) {
            f3 = (f * f7) / this.f2686p[0];
        } else {
            f3 = (f2 * this.f2684n) / this.f2686p[1];
        }
        float max = Math.max(Math.min(progress + f3, 1.0f), 0.0f);
        if (max != this.f2689s.getProgress()) {
            this.f2689s.setProgress(max);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m41490a() {
        View view;
        int i = this.f2678h;
        if (i != -1) {
            view = this.f2689s.findViewById(i);
            if (view == null) {
                Log.e(f2660c, "cannot find TouchAnchorId @id/" + Debug.m41909a(this.f2689s.getContext(), this.f2678h));
            }
        } else {
            view = null;
        }
        if (view instanceof NestedScrollView) {
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            nestedScrollView.setOnTouchListener(new View.OnTouchListener() { // from class: androidx.constraintlayout.motion.widget.w.1
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view2, MotionEvent motionEvent) {
                    return false;
                }
            });
            nestedScrollView.setOnScrollChangeListener(new NestedScrollView.AbstractC0648b() { // from class: androidx.constraintlayout.motion.widget.w.2
                @Override // androidx.core.widget.NestedScrollView.AbstractC0648b
                /* renamed from: a */
                public void mo38268a(NestedScrollView nestedScrollView2, int i2, int i3, int i4, int i5) {
                }
            });
        }
    }

    /* renamed from: a */
    public void m41487a(int i) {
        this.f2678h = i;
    }

    /* renamed from: b */
    public int m41481b() {
        return this.f2678h;
    }

    /* renamed from: f */
    public void m41470f(float f, float f2) {
        this.f2682l = f;
        this.f2681k = f2;
    }

    /* renamed from: a */
    public void m41489a(float f) {
        this.f2669I = f;
    }

    /* renamed from: b */
    public void m41480b(float f) {
        this.f2670J = f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public float m41477c() {
        return this.f2670J;
    }

    /* renamed from: d */
    public float m41475d() {
        return this.f2669I;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public boolean m41473e() {
        return this.f2671K;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public RectF m41483a(ViewGroup viewGroup, RectF rectF) {
        View findViewById;
        int i = this.f2679i;
        if (i == -1 || (findViewById = viewGroup.findViewById(i)) == null) {
            return null;
        }
        rectF.set(findViewById.getLeft(), findViewById.getTop(), findViewById.getRight(), findViewById.getBottom());
        return rectF;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public int m41471f() {
        return this.f2679i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public RectF m41478b(ViewGroup viewGroup, RectF rectF) {
        View findViewById;
        int i = this.f2680j;
        if (i == -1 || (findViewById = viewGroup.findViewById(i)) == null) {
            return null;
        }
        rectF.set(findViewById.getLeft(), findViewById.getTop(), findViewById.getRight(), findViewById.getBottom());
        return rectF;
    }

    /* renamed from: g */
    int m41469g() {
        return this.f2680j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public float m41468g(float f, float f2) {
        return (f * this.f2683m) + (f2 * this.f2684n);
    }

    public String toString() {
        return this.f2683m + " , " + this.f2684n;
    }

    /* renamed from: h */
    public int m41467h() {
        return this.f2673M;
    }
}
