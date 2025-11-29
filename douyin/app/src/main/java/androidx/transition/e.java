package androidx.transition;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;

/* compiled from: GhostViewApi14.java */
@SuppressLint({"ViewConstructor"})
/* loaded from: classes.dex */
class e extends View implements g {
    final View o0;
    ViewGroup p0;
    View q0;
    int r0;
    private int s0;
    private int t0;
    Matrix u0;
    private final Matrix v0 = new Matrix();
    private final ViewTreeObserver.OnPreDrawListener w0 = new a();

    /* compiled from: GhostViewApi14.java */
    /* loaded from: classes.dex */
    class a implements ViewTreeObserver.OnPreDrawListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            View view;
            e eVar = e.this;
            eVar.u0 = eVar.o0.getMatrix();
            ViewCompat.x0(e.this);
            e eVar2 = e.this;
            ViewGroup viewGroup = eVar2.p0;
            if (viewGroup == null || (view = eVar2.q0) == null) {
                return true;
            }
            viewGroup.endViewTransition(view);
            ViewCompat.x0(e.this.p0);
            e eVar3 = e.this;
            eVar3.p0 = null;
            eVar3.q0 = null;
            return true;
        }
    }

    e(View view) {
        super(view.getContext());
        this.o0 = view;
        setLayerType(2, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static g a(View view, ViewGroup viewGroup) {
        e a2 = a(view);
        if (a2 == null) {
            FrameLayout a3 = a(viewGroup);
            if (a3 == null) {
                return null;
            }
            a2 = new e(view);
            a3.addView(a2);
        }
        a2.r0++;
        return a2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void b(View view) {
        e a2 = a(view);
        if (a2 != null) {
            a2.r0--;
            if (a2.r0 <= 0) {
                ViewParent parent = a2.getParent();
                if (parent instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) parent;
                    viewGroup.endViewTransition(a2);
                    viewGroup.removeView(a2);
                }
            }
        }
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(this.o0, this);
        int[] iArr = new int[2];
        getLocationOnScreen(iArr);
        this.o0.getLocationOnScreen(r0);
        int[] iArr2 = {(int) (iArr2[0] - this.o0.getTranslationX()), (int) (iArr2[1] - this.o0.getTranslationY())};
        this.s0 = iArr2[0] - iArr[0];
        this.t0 = iArr2[1] - iArr[1];
        this.o0.getViewTreeObserver().addOnPreDrawListener(this.w0);
        this.o0.setVisibility(4);
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        this.o0.getViewTreeObserver().removeOnPreDrawListener(this.w0);
        this.o0.setVisibility(0);
        a(this.o0, (e) null);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        this.v0.set(this.u0);
        this.v0.postTranslate(this.s0, this.t0);
        canvas.setMatrix(this.v0);
        this.o0.draw(canvas);
    }

    @Override // android.view.View, androidx.transition.g
    public void setVisibility(int i) {
        super.setVisibility(i);
        this.o0.setVisibility(i == 0 ? 4 : 0);
    }

    private static FrameLayout a(ViewGroup viewGroup) {
        while (!(viewGroup instanceof FrameLayout)) {
            ViewParent parent = viewGroup.getParent();
            if (!(parent instanceof ViewGroup)) {
                return null;
            }
            viewGroup = (ViewGroup) parent;
        }
        return (FrameLayout) viewGroup;
    }

    @Override // androidx.transition.g
    public void a(ViewGroup viewGroup, View view) {
        this.p0 = viewGroup;
        this.q0 = view;
    }

    private static void a(@NonNull View view, e eVar) {
        view.setTag(R.id.ghost_view, eVar);
    }

    static e a(@NonNull View view) {
        return (e) view.getTag(R.id.ghost_view);
    }
}
