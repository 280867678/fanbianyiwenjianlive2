package defpackage;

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
/* renamed from: ji  reason: default package */
/* loaded from: classes.dex */
public final class ji extends Animation {

    /* renamed from: q  reason: collision with root package name */
    public static final boolean f280q;
    private static final WeakHashMap<View, ji> r;
    private final WeakReference<View> a;
    private boolean c;
    private float e;
    private float f;
    private float g;
    private float h;
    private float i;
    private float l;
    private float m;
    private final Camera b = new Camera();
    private float d = 1.0f;
    private float j = 1.0f;
    private float k = 1.0f;
    private final RectF n = new RectF();
    private final RectF o = new RectF();
    private final Matrix p = new Matrix();

    static {
        f280q = Integer.valueOf(Build.VERSION.SDK).intValue() < 11;
        r = new WeakHashMap<>();
    }

    private ji(View view) {
        setDuration(0L);
        setFillAfter(true);
        view.setAnimation(this);
        this.a = new WeakReference<>(view);
    }

    public static ji a(View view) {
        ji jiVar = r.get(view);
        if (jiVar != null && jiVar == view.getAnimation()) {
            return jiVar;
        }
        ji jiVar2 = new ji(view);
        r.put(view, jiVar2);
        return jiVar2;
    }

    private void k() {
        View view = this.a.get();
        if (view != null && view.getParent() != null) {
            RectF rectF = this.o;
            a(rectF, view);
            rectF.union(this.n);
            ((View) view.getParent()).invalidate((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
        }
    }

    private void l() {
        View view = this.a.get();
        if (view != null) {
            a(this.n, view);
        }
    }

    @Override // android.view.animation.Animation
    protected void applyTransformation(float f, Transformation transformation) {
        View view = this.a.get();
        if (view != null) {
            transformation.setAlpha(this.d);
            a(transformation.getMatrix(), view);
        }
    }

    public float b() {
        return this.i;
    }

    public float c() {
        return this.g;
    }

    public float d() {
        return this.h;
    }

    public float e() {
        return this.j;
    }

    public float f() {
        return this.k;
    }

    public float g() {
        return this.l;
    }

    public float h() {
        return this.m;
    }

    public float i() {
        View view = this.a.get();
        if (view == null) {
            return 0.0f;
        }
        return view.getLeft() + this.l;
    }

    public float j() {
        View view = this.a.get();
        if (view == null) {
            return 0.0f;
        }
        return view.getTop() + this.m;
    }

    public void b(float f) {
        if (this.i != f) {
            l();
            this.i = f;
            k();
        }
    }

    public void c(float f) {
        if (this.g != f) {
            l();
            this.g = f;
            k();
        }
    }

    public void d(float f) {
        if (this.h != f) {
            l();
            this.h = f;
            k();
        }
    }

    public void e(float f) {
        if (this.j != f) {
            l();
            this.j = f;
            k();
        }
    }

    public void f(float f) {
        if (this.k != f) {
            l();
            this.k = f;
            k();
        }
    }

    public void g(float f) {
        if (this.l != f) {
            l();
            this.l = f;
            k();
        }
    }

    public void h(float f) {
        if (this.m != f) {
            l();
            this.m = f;
            k();
        }
    }

    public void i(float f) {
        View view = this.a.get();
        if (view != null) {
            g(f - view.getLeft());
        }
    }

    public void j(float f) {
        View view = this.a.get();
        if (view != null) {
            h(f - view.getTop());
        }
    }

    public float a() {
        return this.d;
    }

    public void a(float f) {
        if (this.d != f) {
            this.d = f;
            View view = this.a.get();
            if (view != null) {
                view.invalidate();
            }
        }
    }

    private void a(RectF rectF, View view) {
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        Matrix matrix = this.p;
        matrix.reset();
        a(matrix, view);
        this.p.mapRect(rectF);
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
        boolean z = this.c;
        float f = z ? this.e : width / 2.0f;
        float f2 = z ? this.f : height / 2.0f;
        float f3 = this.g;
        float f4 = this.h;
        float f5 = this.i;
        if (!(f3 == 0.0f && f4 == 0.0f && f5 == 0.0f)) {
            Camera camera = this.b;
            camera.save();
            camera.rotateX(f3);
            camera.rotateY(f4);
            camera.rotateZ(-f5);
            camera.getMatrix(matrix);
            camera.restore();
            matrix.preTranslate(-f, -f2);
            matrix.postTranslate(f, f2);
        }
        float f6 = this.j;
        float f7 = this.k;
        if (!(f6 == 1.0f && f7 == 1.0f)) {
            matrix.postScale(f6, f7);
            matrix.postTranslate((-(f / width)) * ((f6 * width) - width), (-(f2 / height)) * ((f7 * height) - height));
        }
        matrix.postTranslate(this.l, this.m);
    }
}
