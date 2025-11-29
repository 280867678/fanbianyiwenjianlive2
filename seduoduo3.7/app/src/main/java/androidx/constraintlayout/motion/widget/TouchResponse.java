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
import androidx.constraintlayout.widget.C0220R;
import androidx.core.widget.NestedScrollView;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes.dex */
public class TouchResponse {

    /* renamed from: a */
    public static final float[][] f2046a = {new float[]{0.5f, 0.0f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}, new float[]{0.5f, 1.0f}, new float[]{0.5f, 0.5f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}};

    /* renamed from: b */
    public static final float[][] f2047b = {new float[]{0.0f, -1.0f}, new float[]{0.0f, 1.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}};

    /* renamed from: o */
    public float f2060o;

    /* renamed from: p */
    public float f2061p;

    /* renamed from: q */
    public final MotionLayout f2062q;

    /* renamed from: c */
    public int f2048c = 0;

    /* renamed from: d */
    public int f2049d = 0;

    /* renamed from: e */
    public int f2050e = 0;

    /* renamed from: f */
    public int f2051f = -1;

    /* renamed from: g */
    public int f2052g = -1;

    /* renamed from: h */
    public int f2053h = -1;

    /* renamed from: i */
    public float f2054i = 0.5f;

    /* renamed from: j */
    public float f2055j = 0.5f;

    /* renamed from: k */
    public float f2056k = 0.0f;

    /* renamed from: l */
    public float f2057l = 1.0f;

    /* renamed from: m */
    public boolean f2058m = false;

    /* renamed from: n */
    public float[] f2059n = new float[2];

    /* renamed from: r */
    public float f2063r = 4.0f;

    /* renamed from: s */
    public float f2064s = 1.2f;

    /* renamed from: t */
    public boolean f2065t = true;

    /* renamed from: u */
    public float f2066u = 1.0f;

    /* renamed from: v */
    public int f2067v = 0;

    /* renamed from: w */
    public float f2068w = 10.0f;

    public TouchResponse(Context context, MotionLayout motionLayout, XmlPullParser xmlPullParser) {
        this.f2062q = motionLayout;
        m40966a(context, Xml.asAttributeSet(xmlPullParser));
    }

    /* renamed from: a */
    public void m40962a(boolean z) {
        if (z) {
            float[][] fArr = f2047b;
            fArr[4] = fArr[3];
            fArr[5] = fArr[2];
            float[][] fArr2 = f2046a;
            fArr2[5] = fArr2[2];
            fArr2[6] = fArr2[1];
        } else {
            float[][] fArr3 = f2047b;
            fArr3[4] = fArr3[2];
            fArr3[5] = fArr3[3];
            float[][] fArr4 = f2046a;
            fArr4[5] = fArr4[1];
            fArr4[6] = fArr4[2];
        }
        float[][] fArr5 = f2046a;
        int i = this.f2048c;
        this.f2055j = fArr5[i][0];
        this.f2054i = fArr5[i][1];
        float[][] fArr6 = f2047b;
        int i2 = this.f2049d;
        this.f2056k = fArr6[i2][0];
        this.f2057l = fArr6[i2][1];
    }

    /* renamed from: b */
    public float m40960b(float f, float f2) {
        this.f2062q.m41171a(this.f2051f, this.f2062q.getProgress(), this.f2055j, this.f2054i, this.f2059n);
        if (this.f2056k != 0.0f) {
            float[] fArr = this.f2059n;
            if (fArr[0] == 0.0f) {
                fArr[0] = 1.0E-7f;
            }
            return (f * this.f2056k) / this.f2059n[0];
        }
        float[] fArr2 = this.f2059n;
        if (fArr2[1] == 0.0f) {
            fArr2[1] = 1.0E-7f;
        }
        return (f2 * this.f2057l) / this.f2059n[1];
    }

    /* renamed from: c */
    public void m40957c(float f, float f2) {
        float f3;
        float f4 = this.f2056k;
        float f5 = this.f2057l;
        float progress = this.f2062q.getProgress();
        if (!this.f2058m) {
            this.f2058m = true;
            this.f2062q.setProgress(progress);
        }
        this.f2062q.m41171a(this.f2051f, progress, this.f2055j, this.f2054i, this.f2059n);
        float f6 = this.f2056k;
        float[] fArr = this.f2059n;
        if (Math.abs((f6 * fArr[0]) + (this.f2057l * fArr[1])) < 0.01d) {
            float[] fArr2 = this.f2059n;
            fArr2[0] = 0.01f;
            fArr2[1] = 0.01f;
        }
        float f7 = this.f2056k;
        if (f7 != 0.0f) {
            f3 = (f * f7) / this.f2059n[0];
        } else {
            f3 = (f2 * this.f2057l) / this.f2059n[1];
        }
        float max = Math.max(Math.min(progress + f3, 1.0f), 0.0f);
        if (max != this.f2062q.getProgress()) {
            this.f2062q.setProgress(max);
        }
    }

    /* renamed from: d */
    public void m40955d(float f, float f2) {
        float f3;
        boolean z = false;
        this.f2058m = false;
        float progress = this.f2062q.getProgress();
        this.f2062q.m41171a(this.f2051f, progress, this.f2055j, this.f2054i, this.f2059n);
        float f4 = this.f2056k;
        float[] fArr = this.f2059n;
        float f5 = fArr[0];
        float f6 = this.f2057l;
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
            if (this.f2050e != 3) {
                z = true;
            }
            if (z && z2) {
                MotionLayout motionLayout = this.f2062q;
                int i = this.f2050e;
                if (progress < 0.5d) {
                    f8 = 0.0f;
                }
                motionLayout.m41172a(i, f8, f3);
            }
        }
    }

    /* renamed from: e */
    public void m40953e(float f, float f2) {
        this.f2060o = f;
        this.f2061p = f2;
    }

    /* renamed from: f */
    public void m40951f(float f, float f2) {
        this.f2060o = f;
        this.f2061p = f2;
        this.f2058m = false;
    }

    public String toString() {
        return this.f2056k + " , " + this.f2057l;
    }

    /* renamed from: e */
    public int m40954e() {
        return this.f2052g;
    }

    /* renamed from: f */
    public void m40952f() {
        View view;
        int i = this.f2051f;
        if (i != -1) {
            view = this.f2062q.findViewById(i);
            if (view == null) {
                Log.e("TouchResponse", "cannot find TouchAnchorId @id/" + Debug.m41361a(this.f2062q.getContext(), this.f2051f));
            }
        } else {
            view = null;
        }
        if (view instanceof NestedScrollView) {
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            nestedScrollView.setOnTouchListener(new View.OnTouchListener() { // from class: androidx.constraintlayout.motion.widget.TouchResponse.1
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view2, MotionEvent motionEvent) {
                    return false;
                }
            });
            nestedScrollView.setOnScrollChangeListener(new NestedScrollView.OnScrollChangeListener() { // from class: androidx.constraintlayout.motion.widget.TouchResponse.2
                @Override // androidx.core.widget.NestedScrollView.OnScrollChangeListener
                /* renamed from: a */
                public void mo39207a(NestedScrollView nestedScrollView2, int i2, int i3, int i4, int i5) {
                }
            });
        }
    }

    /* renamed from: b */
    public float m40961b() {
        return this.f2064s;
    }

    /* renamed from: d */
    public boolean m40956d() {
        return this.f2065t;
    }

    /* renamed from: b */
    public RectF m40959b(ViewGroup viewGroup, RectF rectF) {
        View findViewById;
        int i = this.f2052g;
        if (i == -1 || (findViewById = viewGroup.findViewById(i)) == null) {
            return null;
        }
        rectF.set(findViewById.getLeft(), findViewById.getTop(), findViewById.getRight(), findViewById.getBottom());
        return rectF;
    }

    /* renamed from: a */
    public final void m40966a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0220R.styleable.OnSwipe);
        m40965a(obtainStyledAttributes);
        obtainStyledAttributes.recycle();
    }

    /* renamed from: a */
    public final void m40965a(TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArray.getIndex(i);
            if (index == C0220R.styleable.OnSwipe_touchAnchorId) {
                this.f2051f = typedArray.getResourceId(index, this.f2051f);
            } else if (index == C0220R.styleable.OnSwipe_touchAnchorSide) {
                this.f2048c = typedArray.getInt(index, this.f2048c);
                float[][] fArr = f2046a;
                int i2 = this.f2048c;
                this.f2055j = fArr[i2][0];
                this.f2054i = fArr[i2][1];
            } else if (index == C0220R.styleable.OnSwipe_dragDirection) {
                this.f2049d = typedArray.getInt(index, this.f2049d);
                float[][] fArr2 = f2047b;
                int i3 = this.f2049d;
                this.f2056k = fArr2[i3][0];
                this.f2057l = fArr2[i3][1];
            } else if (index == C0220R.styleable.OnSwipe_maxVelocity) {
                this.f2063r = typedArray.getFloat(index, this.f2063r);
            } else if (index == C0220R.styleable.OnSwipe_maxAcceleration) {
                this.f2064s = typedArray.getFloat(index, this.f2064s);
            } else if (index == C0220R.styleable.OnSwipe_moveWhenScrollAtTop) {
                this.f2065t = typedArray.getBoolean(index, this.f2065t);
            } else if (index == C0220R.styleable.OnSwipe_dragScale) {
                this.f2066u = typedArray.getFloat(index, this.f2066u);
            } else if (index == C0220R.styleable.OnSwipe_dragThreshold) {
                this.f2068w = typedArray.getFloat(index, this.f2068w);
            } else if (index == C0220R.styleable.OnSwipe_touchRegionId) {
                this.f2052g = typedArray.getResourceId(index, this.f2052g);
            } else if (index == C0220R.styleable.OnSwipe_onTouchUp) {
                this.f2050e = typedArray.getInt(index, this.f2050e);
            } else if (index == C0220R.styleable.OnSwipe_nestedScrollFlags) {
                this.f2067v = typedArray.getInteger(index, 0);
            } else if (index == C0220R.styleable.OnSwipe_limitBoundsTo) {
                this.f2053h = typedArray.getResourceId(index, 0);
            }
        }
    }

    /* renamed from: c */
    public float m40958c() {
        return this.f2063r;
    }

    /* renamed from: a */
    public void m40964a(MotionEvent motionEvent, MotionLayout.MotionTracker motionTracker, int i, MotionScene motionScene) {
        float f;
        int i2;
        float f2;
        motionTracker.mo41100a(motionEvent);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f2060o = motionEvent.getRawX();
            this.f2061p = motionEvent.getRawY();
            this.f2058m = false;
        } else if (action == 1) {
            this.f2058m = false;
            motionTracker.mo41101a(1000);
            float c = motionTracker.mo41098c();
            float b = motionTracker.mo41099b();
            float progress = this.f2062q.getProgress();
            int i3 = this.f2051f;
            if (i3 != -1) {
                this.f2062q.m41171a(i3, progress, this.f2055j, this.f2054i, this.f2059n);
            } else {
                float min = Math.min(this.f2062q.getWidth(), this.f2062q.getHeight());
                float[] fArr = this.f2059n;
                fArr[1] = this.f2057l * min;
                fArr[0] = min * this.f2056k;
            }
            float f3 = this.f2056k;
            float[] fArr2 = this.f2059n;
            float f4 = fArr2[0];
            float f5 = this.f2057l;
            float f6 = fArr2[1];
            if (f3 != 0.0f) {
                f = c / fArr2[0];
            } else {
                f = b / fArr2[1];
            }
            float f7 = !Float.isNaN(f) ? (f / 3.0f) + progress : progress;
            if (f7 != 0.0f && f7 != 1.0f && (i2 = this.f2050e) != 3) {
                this.f2062q.m41172a(i2, ((double) f7) < 0.5d ? 0.0f : 1.0f, f);
                if (0.0f >= progress || 1.0f <= progress) {
                    this.f2062q.setState(MotionLayout.TransitionState.FINISHED);
                }
            } else if (0.0f >= f7 || 1.0f <= f7) {
                this.f2062q.setState(MotionLayout.TransitionState.FINISHED);
            }
        } else if (action == 2) {
            float rawY = motionEvent.getRawY() - this.f2061p;
            float rawX = motionEvent.getRawX() - this.f2060o;
            if (Math.abs((this.f2056k * rawX) + (this.f2057l * rawY)) > this.f2068w || this.f2058m) {
                float progress2 = this.f2062q.getProgress();
                if (!this.f2058m) {
                    this.f2058m = true;
                    this.f2062q.setProgress(progress2);
                }
                int i4 = this.f2051f;
                if (i4 != -1) {
                    this.f2062q.m41171a(i4, progress2, this.f2055j, this.f2054i, this.f2059n);
                } else {
                    float min2 = Math.min(this.f2062q.getWidth(), this.f2062q.getHeight());
                    float[] fArr3 = this.f2059n;
                    fArr3[1] = this.f2057l * min2;
                    fArr3[0] = min2 * this.f2056k;
                }
                float f8 = this.f2056k;
                float[] fArr4 = this.f2059n;
                if (Math.abs(((f8 * fArr4[0]) + (this.f2057l * fArr4[1])) * this.f2066u) < 0.01d) {
                    float[] fArr5 = this.f2059n;
                    fArr5[0] = 0.01f;
                    fArr5[1] = 0.01f;
                }
                if (this.f2056k != 0.0f) {
                    f2 = rawX / this.f2059n[0];
                } else {
                    f2 = rawY / this.f2059n[1];
                }
                float max = Math.max(Math.min(progress2 + f2, 1.0f), 0.0f);
                if (max != this.f2062q.getProgress()) {
                    this.f2062q.setProgress(max);
                    motionTracker.mo41101a(1000);
                    this.f2062q.f1854B = this.f2056k != 0.0f ? motionTracker.mo41098c() / this.f2059n[0] : motionTracker.mo41099b() / this.f2059n[1];
                } else {
                    this.f2062q.f1854B = 0.0f;
                }
                this.f2060o = motionEvent.getRawX();
                this.f2061p = motionEvent.getRawY();
            }
        }
    }

    /* renamed from: a */
    public RectF m40963a(ViewGroup viewGroup, RectF rectF) {
        View findViewById;
        int i = this.f2053h;
        if (i == -1 || (findViewById = viewGroup.findViewById(i)) == null) {
            return null;
        }
        rectF.set(findViewById.getLeft(), findViewById.getTop(), findViewById.getRight(), findViewById.getBottom());
        return rectF;
    }

    /* renamed from: a */
    public float m40967a(float f, float f2) {
        return (f * this.f2056k) + (f2 * this.f2057l);
    }

    /* renamed from: a */
    public int m40968a() {
        return this.f2067v;
    }
}
