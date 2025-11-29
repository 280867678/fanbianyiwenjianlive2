package cc.shinichi.library.view.c;

import android.graphics.Camera;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* compiled from: AnimatorProxy.java */
/* loaded from: classes.dex */
public final class a extends Animation {
    public static final boolean E0;
    private static final WeakHashMap<View, a> F0;
    private float C0;
    private float D0;
    private final WeakReference<View> o0;
    private boolean t0;
    private float v0;
    private float w0;
    private float x0;
    private float y0;
    private float z0;
    private final Camera p0 = new Camera();
    private final RectF q0 = new RectF();
    private final RectF r0 = new RectF();
    private final Matrix s0 = new Matrix();
    private float u0 = 1.0f;
    private float A0 = 1.0f;
    private float B0 = 1.0f;

    static {
        E0 = Integer.valueOf(Build.VERSION.SDK).intValue() < 11;
        F0 = new WeakHashMap<>();
    }

    private a(View view) {
        setDuration(0L);
        setFillAfter(true);
        view.setAnimation(this);
        this.o0 = new WeakReference<>(view);
    }

    public static a a(View view) {
        a aVar = F0.get(view);
        if (aVar != null && aVar == view.getAnimation()) {
            return aVar;
        }
        a aVar2 = new a(view);
        F0.put(view, aVar2);
        return aVar2;
    }

    private void q() {
        View view = this.o0.get();
        if (view != null && view.getParent() != null) {
            RectF rectF = this.r0;
            a(rectF, view);
            rectF.union(this.q0);
            ((View) view.getParent()).invalidate((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
        }
    }

    private void r() {
        View view = this.o0.get();
        if (view != null) {
            a(this.q0, view);
        }
    }

    @Override // android.view.animation.Animation
    protected void applyTransformation(float f, Transformation transformation) {
        View view = this.o0.get();
        if (view != null) {
            transformation.setAlpha(this.u0);
            a(transformation.getMatrix(), view);
        }
    }

    public void b(float f) {
        if (!this.t0 || this.v0 != f) {
            r();
            this.t0 = true;
            this.v0 = f;
            q();
        }
    }

    public float c() {
        return this.u0;
    }

    public float d() {
        return this.v0;
    }

    public float e() {
        return this.w0;
    }

    public float f() {
        return this.z0;
    }

    public float g() {
        return this.x0;
    }

    public float h() {
        return this.y0;
    }

    public float i() {
        return this.A0;
    }

    public float j() {
        return this.B0;
    }

    public int k() {
        View view = this.o0.get();
        if (view == null) {
            return 0;
        }
        return view.getScrollX();
    }

    public int l() {
        View view = this.o0.get();
        if (view == null) {
            return 0;
        }
        return view.getScrollY();
    }

    public float m() {
        return this.C0;
    }

    public float n() {
        return this.D0;
    }

    public float o() {
        View view = this.o0.get();
        if (view == null) {
            return 0.0f;
        }
        return view.getLeft() + this.C0;
    }

    public float p() {
        View view = this.o0.get();
        if (view == null) {
            return 0.0f;
        }
        return view.getTop() + this.D0;
    }

    public void c(float f) {
        if (!this.t0 || this.w0 != f) {
            r();
            this.t0 = true;
            this.w0 = f;
            q();
        }
    }

    public void d(float f) {
        if (this.z0 != f) {
            r();
            this.z0 = f;
            q();
        }
    }

    public void e(float f) {
        if (this.x0 != f) {
            r();
            this.x0 = f;
            q();
        }
    }

    public void f(float f) {
        if (this.y0 != f) {
            r();
            this.y0 = f;
            q();
        }
    }

    public void g(float f) {
        if (this.A0 != f) {
            r();
            this.A0 = f;
            q();
        }
    }

    public void h(float f) {
        if (this.B0 != f) {
            r();
            this.B0 = f;
            q();
        }
    }

    public void i(float f) {
        if (this.C0 != f) {
            r();
            this.C0 = f;
            q();
        }
    }

    public void j(float f) {
        if (this.D0 != f) {
            r();
            this.D0 = f;
            q();
        }
    }

    public void k(float f) {
        View view = this.o0.get();
        if (view != null) {
            i(f - view.getLeft());
        }
    }

    public void l(float f) {
        View view = this.o0.get();
        if (view != null) {
            j(f - view.getTop());
        }
    }

    public void a(float f) {
        if (this.u0 != f) {
            this.u0 = f;
            View view = this.o0.get();
            if (view != null) {
                view.invalidate();
            }
        }
    }

    public void b(int i) {
        View view = this.o0.get();
        if (view != null) {
            view.scrollTo(view.getScrollX(), i);
        }
    }

    public void a(int i) {
        View view = this.o0.get();
        if (view != null) {
            view.scrollTo(i, view.getScrollY());
        }
    }

    private void a(RectF rectF, View view) {
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        Matrix matrix = this.s0;
        matrix.reset();
        a(matrix, view);
        this.s0.mapRect(rectF);
        rectF.offset(view.getLeft(), view.getTop());
        float f = rectF.right;
        float f2 = rectF.left;
        if (f < f2) {
            rectF.right = f2;
            rectF.left = f;
        }
        float f3 = rectF.bottom;
        float f4 = rectF.top;
        if (f3 < f4) {
            rectF.top = f3;
            rectF.bottom = f4;
        }
    }

    private void a(Matrix matrix, View view) {
        float width = view.getWidth();
        float height = view.getHeight();
        boolean z = this.t0;
        float f = z ? this.v0 : width / 2.0f;
        float f2 = z ? this.w0 : height / 2.0f;
        float f3 = this.x0;
        float f4 = this.y0;
        float f5 = this.z0;
        if (!(f3 == 0.0f && f4 == 0.0f && f5 == 0.0f)) {
            Camera camera = this.p0;
            camera.save();
            camera.rotateX(f3);
            camera.rotateY(f4);
            camera.rotateZ(-f5);
            camera.getMatrix(matrix);
            camera.restore();
            matrix.preTranslate(-f, -f2);
            matrix.postTranslate(f, f2);
        }
        float f6 = this.A0;
        float f7 = this.B0;
        if (!(f6 == 1.0f && f7 == 1.0f)) {
            matrix.postScale(f6, f7);
            matrix.postTranslate((-(f / width)) * ((f6 * width) - width), (-(f2 / height)) * ((f7 * height) - height));
        }
        matrix.postTranslate(this.C0, this.D0);
    }
}
