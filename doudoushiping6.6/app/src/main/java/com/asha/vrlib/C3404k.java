package com.asha.vrlib;

import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import com.asha.vrlib.C3408l;
import com.asha.vrlib.p099b.C3291d;
import com.asha.vrlib.p099b.C3298i;
import java.util.LinkedList;
import java.util.List;

/* renamed from: com.asha.vrlib.k */
/* loaded from: classes2.dex */
public class C3404k {

    /* renamed from: o */
    private static final int f10134o = 0;

    /* renamed from: p */
    private static final int f10135p = 1;

    /* renamed from: a */
    private C3408l.AbstractC3416d f10136a;

    /* renamed from: c */
    private GestureDetector f10138c;

    /* renamed from: f */
    private boolean f10141f;

    /* renamed from: g */
    private float f10142g;

    /* renamed from: h */
    private float f10143h;

    /* renamed from: i */
    private float f10144i;

    /* renamed from: j */
    private float f10145j;

    /* renamed from: k */
    private float f10146k;

    /* renamed from: l */
    private ValueAnimator f10147l;

    /* renamed from: m */
    private boolean f10148m;

    /* renamed from: n */
    private C3291d f10149n;

    /* renamed from: q */
    private float f10150q;

    /* renamed from: b */
    private List<C3408l.AbstractC3422j> f10137b = new LinkedList();

    /* renamed from: d */
    private int f10139d = 0;

    /* renamed from: e */
    private C3407a f10140e = new C3407a();

    public C3404k(Context context) {
        this.f10138c = new GestureDetector(context, new GestureDetector.SimpleOnGestureListener() { // from class: com.asha.vrlib.k.1
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                if (C3404k.this.f10139d == 1) {
                    return false;
                }
                for (C3408l.AbstractC3422j jVar : C3404k.this.f10137b) {
                    jVar.mo60478a(motionEvent);
                }
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                if (C3404k.this.f10139d == 1) {
                    return false;
                }
                if (C3404k.this.f10136a != null) {
                    C3404k.this.f10136a.mo60486a(C3404k.this.m60607c(f), C3404k.this.m60607c(f2));
                }
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                if (C3404k.this.f10139d == 1 || !C3404k.this.f10148m) {
                    return false;
                }
                C3404k.this.m60624a(f, f2);
                return true;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public float m60607c(float f) {
        return (f / this.f10146k) * this.f10150q;
    }

    /* renamed from: d */
    private void m60604d() {
        ValueAnimator valueAnimator = this.f10147l;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m60624a(float f, float f2) {
        m60604d();
        this.f10147l = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofFloat("vx", f, 0.0f), PropertyValuesHolder.ofFloat("vy", f2, 0.0f)).setDuration(this.f10149n.m61026b());
        this.f10147l.setInterpolator(this.f10149n.m61030a());
        this.f10147l.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.asha.vrlib.k.2

            /* renamed from: b */
            private long f10153b = 0;

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                long currentPlayTime = valueAnimator.getCurrentPlayTime();
                float f3 = (float) (currentPlayTime - this.f10153b);
                float floatValue = ((((Float) valueAnimator.getAnimatedValue("vx")).floatValue() * f3) / (-1000.0f)) * C3404k.this.f10149n.m61025c();
                float floatValue2 = ((((Float) valueAnimator.getAnimatedValue("vy")).floatValue() * f3) / (-1000.0f)) * C3404k.this.f10149n.m61025c();
                this.f10153b = currentPlayTime;
                if (C3404k.this.f10136a != null) {
                    C3404k.this.f10136a.mo60486a(C3404k.this.m60607c(floatValue), C3404k.this.m60607c(floatValue2));
                }
            }
        });
        this.f10147l.start();
    }

    /* renamed from: a */
    public boolean m60622a(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action == 1 || action == 3) {
            int i = this.f10139d;
            this.f10139d = 0;
        } else if (action == 6) {
            if (this.f10139d == 1 && motionEvent.getPointerCount() > 2) {
                if ((motionEvent.getAction() >> 8) == 0) {
                    m60611b(motionEvent.getX(1), motionEvent.getY(1), motionEvent.getX(2), motionEvent.getY(2));
                } else if ((motionEvent.getAction() >> 8) == 1) {
                    m60611b(motionEvent.getX(0), motionEvent.getY(0), motionEvent.getX(2), motionEvent.getY(2));
                }
            }
        } else if (action == 5) {
            this.f10139d = 1;
            m60611b(motionEvent.getX(0), motionEvent.getY(0), motionEvent.getX(1), motionEvent.getY(1));
        } else if (action == 2) {
            if (this.f10139d == 1 && motionEvent.getPointerCount() > 1) {
                m60603d(m60606c(motionEvent.getX(0), motionEvent.getY(0), motionEvent.getX(1), motionEvent.getY(1)));
            }
        } else if (action == 0) {
            m60604d();
        }
        this.f10138c.onTouchEvent(motionEvent);
        return true;
    }

    /* renamed from: a */
    public void m60625a(float f) {
        m60601e(this.f10140e.m60592b(f));
    }

    /* renamed from: a */
    public void m60626a() {
        m60601e(this.f10140e.m60595a());
    }

    /* renamed from: d */
    private void m60603d(float f) {
        if (this.f10141f) {
            m60601e(this.f10140e.m60594a(f));
        }
    }

    /* renamed from: e */
    private void m60601e(float f) {
        C3408l.AbstractC3416d dVar = this.f10136a;
        if (dVar != null) {
            dVar.mo60487a(f);
        }
        this.f10146k = f;
    }

    /* renamed from: b */
    private void m60611b(float f, float f2, float f3, float f4) {
        this.f10140e.m60593a(f, f2, f3, f4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static float m60606c(float f, float f2, float f3, float f4) {
        return (float) Math.sqrt(Math.pow(f - f3, 2.0d) + Math.pow(f2 - f4, 2.0d));
    }

    /* renamed from: a */
    public void m60615a(C3408l.AbstractC3422j jVar) {
        if (jVar != null) {
            this.f10137b.add(jVar);
        }
    }

    /* renamed from: a */
    public void m60616a(C3408l.AbstractC3416d dVar) {
        this.f10136a = dVar;
    }

    /* renamed from: b */
    public boolean m60613b() {
        return this.f10141f;
    }

    /* renamed from: a */
    public void m60614a(boolean z) {
        this.f10141f = z;
    }

    /* renamed from: a */
    public void m60620a(C3298i iVar) {
        this.f10142g = iVar.m60976c();
        this.f10143h = iVar.m60978b();
        this.f10144i = iVar.m60980a();
        this.f10145j = iVar.m60974d();
        this.f10145j = Math.max(this.f10142g, this.f10145j);
        this.f10145j = Math.min(this.f10143h, this.f10145j);
        m60601e(this.f10145j);
    }

    /* renamed from: c */
    public boolean m60608c() {
        return this.f10148m;
    }

    /* renamed from: b */
    public void m60609b(boolean z) {
        this.f10148m = z;
    }

    /* renamed from: a */
    public void m60621a(C3291d dVar) {
        this.f10149n = dVar;
    }

    /* renamed from: b */
    public void m60612b(float f) {
        this.f10150q = f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.asha.vrlib.k$a */
    /* loaded from: classes2.dex */
    public class C3407a {

        /* renamed from: b */
        private float f10155b;

        /* renamed from: c */
        private float f10156c;

        /* renamed from: d */
        private float f10157d;

        /* renamed from: e */
        private float f10158e;

        /* renamed from: f */
        private float f10159f;

        /* renamed from: g */
        private float f10160g;

        /* renamed from: h */
        private float f10161h;

        private C3407a() {
        }

        /* renamed from: a */
        public void m60593a(float f, float f2, float f3, float f4) {
            this.f10155b = f;
            this.f10156c = f2;
            this.f10157d = f3;
            this.f10158e = f4;
            this.f10159f = C3404k.m60606c(f, f2, f3, f4);
            this.f10160g = this.f10161h;
        }

        /* renamed from: a */
        public float m60594a(float f) {
            if (this.f10159f == 0.0f) {
                this.f10159f = f;
            }
            this.f10161h = this.f10160g + (((f / this.f10159f) - 1.0f) * C3404k.this.f10144i * 3.0f);
            this.f10161h = Math.max(this.f10161h, C3404k.this.f10142g);
            this.f10161h = Math.min(this.f10161h, C3404k.this.f10143h);
            return this.f10161h;
        }

        /* renamed from: b */
        public float m60592b(float f) {
            this.f10160g = f;
            this.f10161h = f;
            return this.f10161h;
        }

        /* renamed from: a */
        public float m60595a() {
            return m60592b(C3404k.this.f10145j);
        }
    }
}
