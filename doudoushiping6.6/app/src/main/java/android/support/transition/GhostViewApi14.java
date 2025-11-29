package android.support.transition;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0213ak;
import android.support.p019v4.view.ViewCompat;
import android.support.transition.AbstractC0655h;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;

@AbstractC0213ak(m72229a = 14)
@SuppressLint({"ViewConstructor"})
/* loaded from: classes2.dex */
class GhostViewApi14 extends View implements AbstractC0655h {

    /* renamed from: a */
    final View f2470a;

    /* renamed from: b */
    ViewGroup f2471b;

    /* renamed from: c */
    View f2472c;

    /* renamed from: d */
    int f2473d;

    /* renamed from: e */
    Matrix f2474e;

    /* renamed from: f */
    private int f2475f;

    /* renamed from: g */
    private int f2476g;

    /* renamed from: h */
    private final Matrix f2477h = new Matrix();

    /* renamed from: i */
    private final ViewTreeObserver.OnPreDrawListener f2478i = new ViewTreeObserver.OnPreDrawListener() { // from class: android.support.transition.GhostViewApi14.1
        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            GhostViewApi14 ghostViewApi14 = GhostViewApi14.this;
            ghostViewApi14.f2474e = ghostViewApi14.f2470a.getMatrix();
            ViewCompat.postInvalidateOnAnimation(GhostViewApi14.this);
            if (GhostViewApi14.this.f2471b == null || GhostViewApi14.this.f2472c == null) {
                return true;
            }
            GhostViewApi14.this.f2471b.endViewTransition(GhostViewApi14.this.f2472c);
            ViewCompat.postInvalidateOnAnimation(GhostViewApi14.this.f2471b);
            GhostViewApi14 ghostViewApi142 = GhostViewApi14.this;
            ghostViewApi142.f2471b = null;
            ghostViewApi142.f2472c = null;
            return true;
        }
    };

    /* renamed from: android.support.transition.GhostViewApi14$a */
    /* loaded from: classes3.dex */
    static class C0567a implements AbstractC0655h.AbstractC0656a {
        @Override // android.support.transition.AbstractC0655h.AbstractC0656a
        /* renamed from: a */
        public AbstractC0655h mo70559a(View view, ViewGroup viewGroup, Matrix matrix) {
            GhostViewApi14 a = GhostViewApi14.m70808a(view);
            if (a == null) {
                FrameLayout a2 = m70806a(viewGroup);
                if (a2 == null) {
                    return null;
                }
                a = new GhostViewApi14(view);
                a2.addView(a);
            }
            a.f2473d++;
            return a;
        }

        @Override // android.support.transition.AbstractC0655h.AbstractC0656a
        /* renamed from: a */
        public void mo70560a(View view) {
            GhostViewApi14 a = GhostViewApi14.m70808a(view);
            if (a != null) {
                a.f2473d--;
                if (a.f2473d <= 0) {
                    ViewParent parent = a.getParent();
                    if (parent instanceof ViewGroup) {
                        ViewGroup viewGroup = (ViewGroup) parent;
                        viewGroup.endViewTransition(a);
                        viewGroup.removeView(a);
                    }
                }
            }
        }

        /* renamed from: a */
        private static FrameLayout m70806a(ViewGroup viewGroup) {
            while (!(viewGroup instanceof FrameLayout)) {
                ViewParent parent = viewGroup.getParent();
                if (!(parent instanceof ViewGroup)) {
                    return null;
                }
                viewGroup = (ViewGroup) parent;
            }
            return (FrameLayout) viewGroup;
        }
    }

    GhostViewApi14(View view) {
        super(view.getContext());
        this.f2470a = view;
        setLayerType(2, null);
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        m70807a(this.f2470a, this);
        int[] iArr = new int[2];
        getLocationOnScreen(iArr);
        this.f2470a.getLocationOnScreen(r0);
        int[] iArr2 = {(int) (iArr2[0] - this.f2470a.getTranslationX()), (int) (iArr2[1] - this.f2470a.getTranslationY())};
        this.f2475f = iArr2[0] - iArr[0];
        this.f2476g = iArr2[1] - iArr[1];
        this.f2470a.getViewTreeObserver().addOnPreDrawListener(this.f2478i);
        this.f2470a.setVisibility(4);
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        this.f2470a.getViewTreeObserver().removeOnPreDrawListener(this.f2478i);
        this.f2470a.setVisibility(0);
        m70807a(this.f2470a, (GhostViewApi14) null);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        this.f2477h.set(this.f2474e);
        this.f2477h.postTranslate(this.f2475f, this.f2476g);
        canvas.setMatrix(this.f2477h);
        this.f2470a.draw(canvas);
    }

    @Override // android.view.View, android.support.transition.AbstractC0655h
    public void setVisibility(int i) {
        super.setVisibility(i);
        this.f2470a.setVisibility(i == 0 ? 4 : 0);
    }

    @Override // android.support.transition.AbstractC0655h
    /* renamed from: a */
    public void mo70561a(ViewGroup viewGroup, View view) {
        this.f2471b = viewGroup;
        this.f2472c = view;
    }

    /* renamed from: a */
    private static void m70807a(@AbstractC0208af View view, GhostViewApi14 ghostViewApi14) {
        view.setTag(C0568R.C0570id.ghost_view, ghostViewApi14);
    }

    /* renamed from: a */
    static GhostViewApi14 m70808a(@AbstractC0208af View view) {
        return (GhostViewApi14) view.getTag(C0568R.C0570id.ghost_view);
    }
}
