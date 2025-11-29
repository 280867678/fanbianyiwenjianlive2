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
import androidx.constraintlayout.widget.C0416f;
import androidx.core.widget.NestedScrollView;
import org.xmlpull.v1.XmlPullParser;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.constraintlayout.motion.widget.t */
/* loaded from: classes.dex */
public class C0389t {

    /* renamed from: a */
    private static final float[][] f1794a = {new float[]{0.5f, 0.0f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}, new float[]{0.5f, 1.0f}, new float[]{0.5f, 0.5f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}};

    /* renamed from: b */
    private static final float[][] f1795b = {new float[]{0.0f, -1.0f}, new float[]{0.0f, 1.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}};

    /* renamed from: o */
    private float f1808o;

    /* renamed from: p */
    private float f1809p;

    /* renamed from: q */
    private final MotionLayout f1810q;

    /* renamed from: c */
    private int f1796c = 0;

    /* renamed from: d */
    private int f1797d = 0;

    /* renamed from: e */
    private int f1798e = 0;

    /* renamed from: f */
    private int f1799f = -1;

    /* renamed from: g */
    private int f1800g = -1;

    /* renamed from: h */
    private int f1801h = -1;

    /* renamed from: i */
    private float f1802i = 0.5f;

    /* renamed from: j */
    private float f1803j = 0.5f;

    /* renamed from: k */
    private float f1804k = 0.0f;

    /* renamed from: l */
    private float f1805l = 1.0f;

    /* renamed from: m */
    private boolean f1806m = false;

    /* renamed from: n */
    private float[] f1807n = new float[2];

    /* renamed from: r */
    private float f1811r = 4.0f;

    /* renamed from: s */
    private float f1812s = 1.2f;

    /* renamed from: t */
    private boolean f1813t = true;

    /* renamed from: u */
    private float f1814u = 1.0f;

    /* renamed from: v */
    private int f1815v = 0;

    /* renamed from: w */
    private float f1816w = 10.0f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.motion.widget.t$a */
    /* loaded from: classes.dex */
    public class View$OnTouchListenerC0390a implements View.OnTouchListener {
        View$OnTouchListenerC0390a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.motion.widget.t$b */
    /* loaded from: classes.dex */
    public class C0391b implements NestedScrollView.AbstractC0494b {
        C0391b() {
        }

        @Override // androidx.core.widget.NestedScrollView.AbstractC0494b
        /* renamed from: a */
        public void mo25525a(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0389t(Context context, MotionLayout motionLayout, XmlPullParser xmlPullParser) {
        this.f1810q = motionLayout;
        m26012c(context, Xml.asAttributeSet(xmlPullParser));
    }

    /* renamed from: b */
    private void m26013b(TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArray.getIndex(i);
            if (index == C0416f.f2459j7) {
                this.f1799f = typedArray.getResourceId(index, this.f1799f);
            } else if (index == C0416f.f2469k7) {
                int i2 = typedArray.getInt(index, this.f1796c);
                this.f1796c = i2;
                float[][] fArr = f1794a;
                this.f1803j = fArr[i2][0];
                this.f1802i = fArr[i2][1];
            } else if (index == C0416f.f2369a7) {
                int i3 = typedArray.getInt(index, this.f1797d);
                this.f1797d = i3;
                float[][] fArr2 = f1795b;
                this.f1804k = fArr2[i3][0];
                this.f1805l = fArr2[i3][1];
            } else if (index == C0416f.f2419f7) {
                this.f1811r = typedArray.getFloat(index, this.f1811r);
            } else if (index == C0416f.f2409e7) {
                this.f1812s = typedArray.getFloat(index, this.f1812s);
            } else if (index == C0416f.f2429g7) {
                this.f1813t = typedArray.getBoolean(index, this.f1813t);
            } else if (index == C0416f.f2379b7) {
                this.f1814u = typedArray.getFloat(index, this.f1814u);
            } else if (index == C0416f.f2389c7) {
                this.f1816w = typedArray.getFloat(index, this.f1816w);
            } else if (index == C0416f.f2479l7) {
                this.f1800g = typedArray.getResourceId(index, this.f1800g);
            } else if (index == C0416f.f2449i7) {
                this.f1798e = typedArray.getInt(index, this.f1798e);
            } else if (index == C0416f.f2439h7) {
                this.f1815v = typedArray.getInteger(index, 0);
            } else if (index == C0416f.f2399d7) {
                this.f1801h = typedArray.getResourceId(index, 0);
            }
        }
    }

    /* renamed from: c */
    private void m26012c(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0416f.f2359Z6);
        m26013b(obtainStyledAttributes);
        obtainStyledAttributes.recycle();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public float m26014a(float f, float f2) {
        return (f * this.f1804k) + (f2 * this.f1805l);
    }

    /* renamed from: d */
    public int m26011d() {
        return this.f1815v;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public RectF m26010e(ViewGroup viewGroup, RectF rectF) {
        View findViewById;
        int i = this.f1801h;
        if (i == -1 || (findViewById = viewGroup.findViewById(i)) == null) {
            return null;
        }
        rectF.set(findViewById.getLeft(), findViewById.getTop(), findViewById.getRight(), findViewById.getBottom());
        return rectF;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public float m26009f() {
        return this.f1812s;
    }

    /* renamed from: g */
    public float m26008g() {
        return this.f1811r;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public boolean m26007h() {
        return this.f1813t;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public float m26006i(float f, float f2) {
        this.f1810q.m26377f0(this.f1799f, this.f1810q.getProgress(), this.f1803j, this.f1802i, this.f1807n);
        float f3 = this.f1804k;
        if (f3 != 0.0f) {
            float[] fArr = this.f1807n;
            if (fArr[0] == 0.0f) {
                fArr[0] = 1.0E-7f;
            }
            return (f * f3) / fArr[0];
        }
        float[] fArr2 = this.f1807n;
        if (fArr2[1] == 0.0f) {
            fArr2[1] = 1.0E-7f;
        }
        return (f2 * this.f1805l) / fArr2[1];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public RectF m26005j(ViewGroup viewGroup, RectF rectF) {
        View findViewById;
        int i = this.f1800g;
        if (i == -1 || (findViewById = viewGroup.findViewById(i)) == null) {
            return null;
        }
        rectF.set(findViewById.getLeft(), findViewById.getTop(), findViewById.getRight(), findViewById.getBottom());
        return rectF;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public int m26004k() {
        return this.f1800g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public void m26003l(MotionEvent motionEvent, MotionLayout.AbstractC0311f abstractC0311f, int i, C0353q c0353q) {
        int i2;
        abstractC0311f.mo26335a(motionEvent);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f1808o = motionEvent.getRawX();
            this.f1809p = motionEvent.getRawY();
            this.f1806m = false;
        } else if (action == 1) {
            this.f1806m = false;
            abstractC0311f.mo26332d(IjkMediaCodecInfo.RANK_MAX);
            float mo26333c = abstractC0311f.mo26333c();
            float mo26334b = abstractC0311f.mo26334b();
            float progress = this.f1810q.getProgress();
            int i3 = this.f1799f;
            if (i3 != -1) {
                this.f1810q.m26377f0(i3, progress, this.f1803j, this.f1802i, this.f1807n);
            } else {
                float min = Math.min(this.f1810q.getWidth(), this.f1810q.getHeight());
                float[] fArr = this.f1807n;
                fArr[1] = this.f1805l * min;
                fArr[0] = min * this.f1804k;
            }
            float f = this.f1804k;
            float[] fArr2 = this.f1807n;
            float f2 = fArr2[0];
            float f3 = fArr2[1];
            float f4 = f != 0.0f ? mo26333c / fArr2[0] : mo26334b / fArr2[1];
            float f5 = !Float.isNaN(f4) ? (f4 / 3.0f) + progress : progress;
            if (f5 != 0.0f && f5 != 1.0f && (i2 = this.f1798e) != 3) {
                this.f1810q.m26363t0(i2, ((double) f5) < 0.5d ? 0.0f : 1.0f, f4);
                if (0.0f < progress && 1.0f > progress) {
                    return;
                }
            } else if (0.0f < f5 && 1.0f > f5) {
                return;
            }
            this.f1810q.setState(MotionLayout.EnumC0315j.FINISHED);
        } else if (action != 2) {
        } else {
            float rawY = motionEvent.getRawY() - this.f1809p;
            float rawX = motionEvent.getRawX() - this.f1808o;
            if (Math.abs((this.f1804k * rawX) + (this.f1805l * rawY)) <= this.f1816w && !this.f1806m) {
                return;
            }
            float progress2 = this.f1810q.getProgress();
            if (!this.f1806m) {
                this.f1806m = true;
                this.f1810q.setProgress(progress2);
            }
            int i4 = this.f1799f;
            if (i4 != -1) {
                this.f1810q.m26377f0(i4, progress2, this.f1803j, this.f1802i, this.f1807n);
            } else {
                float min2 = Math.min(this.f1810q.getWidth(), this.f1810q.getHeight());
                float[] fArr3 = this.f1807n;
                fArr3[1] = this.f1805l * min2;
                fArr3[0] = min2 * this.f1804k;
            }
            float f6 = this.f1804k;
            float[] fArr4 = this.f1807n;
            if (Math.abs(((f6 * fArr4[0]) + (this.f1805l * fArr4[1])) * this.f1814u) < 0.01d) {
                float[] fArr5 = this.f1807n;
                fArr5[0] = 0.01f;
                fArr5[1] = 0.01f;
            }
            float max = Math.max(Math.min(progress2 + (this.f1804k != 0.0f ? rawX / this.f1807n[0] : rawY / this.f1807n[1]), 1.0f), 0.0f);
            if (max != this.f1810q.getProgress()) {
                this.f1810q.setProgress(max);
                abstractC0311f.mo26332d(IjkMediaCodecInfo.RANK_MAX);
                this.f1810q.f1408A = this.f1804k != 0.0f ? abstractC0311f.mo26333c() / this.f1807n[0] : abstractC0311f.mo26334b() / this.f1807n[1];
            } else {
                this.f1810q.f1408A = 0.0f;
            }
            this.f1808o = motionEvent.getRawX();
            this.f1809p = motionEvent.getRawY();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: m */
    public void m26002m(float f, float f2) {
        float progress = this.f1810q.getProgress();
        if (!this.f1806m) {
            this.f1806m = true;
            this.f1810q.setProgress(progress);
        }
        this.f1810q.m26377f0(this.f1799f, progress, this.f1803j, this.f1802i, this.f1807n);
        float f3 = this.f1804k;
        float[] fArr = this.f1807n;
        if (Math.abs((f3 * fArr[0]) + (this.f1805l * fArr[1])) < 0.01d) {
            float[] fArr2 = this.f1807n;
            fArr2[0] = 0.01f;
            fArr2[1] = 0.01f;
        }
        float f4 = this.f1804k;
        float max = Math.max(Math.min(progress + (f4 != 0.0f ? (f * f4) / this.f1807n[0] : (f2 * this.f1805l) / this.f1807n[1]), 1.0f), 0.0f);
        if (max != this.f1810q.getProgress()) {
            this.f1810q.setProgress(max);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: n */
    public void m26001n(float f, float f2) {
        boolean z = false;
        this.f1806m = false;
        float progress = this.f1810q.getProgress();
        this.f1810q.m26377f0(this.f1799f, progress, this.f1803j, this.f1802i, this.f1807n);
        float f3 = this.f1804k;
        float[] fArr = this.f1807n;
        float f4 = fArr[0];
        float f5 = this.f1805l;
        float f6 = fArr[1];
        float f7 = 0.0f;
        float f8 = f3 != 0.0f ? (f * f3) / fArr[0] : (f2 * f5) / fArr[1];
        if (!Float.isNaN(f8)) {
            progress += f8 / 3.0f;
        }
        if (progress != 0.0f) {
            boolean z2 = progress != 1.0f;
            int i = this.f1798e;
            if (i != 3) {
                z = true;
            }
            if (!z || !z2) {
                return;
            }
            MotionLayout motionLayout = this.f1810q;
            if (progress >= 0.5d) {
                f7 = 1.0f;
            }
            motionLayout.m26363t0(i, f7, f8);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: o */
    public void m26000o(float f, float f2) {
        this.f1808o = f;
        this.f1809p = f2;
    }

    /* renamed from: p */
    public void m25999p(boolean z) {
        if (z) {
            float[][] fArr = f1795b;
            fArr[4] = fArr[3];
            fArr[5] = fArr[2];
            float[][] fArr2 = f1794a;
            fArr2[5] = fArr2[2];
            fArr2[6] = fArr2[1];
        } else {
            float[][] fArr3 = f1795b;
            fArr3[4] = fArr3[2];
            fArr3[5] = fArr3[3];
            float[][] fArr4 = f1794a;
            fArr4[5] = fArr4[1];
            fArr4[6] = fArr4[2];
        }
        float[][] fArr5 = f1794a;
        int i = this.f1796c;
        this.f1803j = fArr5[i][0];
        this.f1802i = fArr5[i][1];
        float[][] fArr6 = f1795b;
        int i2 = this.f1797d;
        this.f1804k = fArr6[i2][0];
        this.f1805l = fArr6[i2][1];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: q */
    public void m25998q(float f, float f2) {
        this.f1808o = f;
        this.f1809p = f2;
        this.f1806m = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: r */
    public void m25997r() {
        View view;
        int i = this.f1799f;
        if (i != -1) {
            view = this.f1810q.findViewById(i);
            if (view == null) {
                Log.e("TouchResponse", "cannot find TouchAnchorId @id/" + C0316a.m26317b(this.f1810q.getContext(), this.f1799f));
            }
        } else {
            view = null;
        }
        if (view instanceof NestedScrollView) {
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            nestedScrollView.setOnTouchListener(new View$OnTouchListenerC0390a());
            nestedScrollView.setOnScrollChangeListener(new C0391b());
        }
    }

    public String toString() {
        return this.f1804k + " , " + this.f1805l;
    }
}
