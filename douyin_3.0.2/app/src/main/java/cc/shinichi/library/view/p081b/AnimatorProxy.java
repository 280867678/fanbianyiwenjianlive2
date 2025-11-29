package cc.shinichi.library.view.p081b;

import android.graphics.Camera;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* renamed from: cc.shinichi.library.view.b.a */
/* loaded from: classes.dex */
public final class AnimatorProxy extends Animation {

    /* renamed from: a */
    public static final boolean f8689a;

    /* renamed from: b */
    private static final WeakHashMap<View, AnimatorProxy> f8690b;

    /* renamed from: c */
    private final WeakReference<View> f8691c;

    /* renamed from: h */
    private boolean f8696h;

    /* renamed from: j */
    private float f8698j;

    /* renamed from: k */
    private float f8699k;

    /* renamed from: l */
    private float f8700l;

    /* renamed from: m */
    private float f8701m;

    /* renamed from: n */
    private float f8702n;

    /* renamed from: q */
    private float f8705q;

    /* renamed from: r */
    private float f8706r;

    /* renamed from: d */
    private final Camera f8692d = new Camera();

    /* renamed from: e */
    private final RectF f8693e = new RectF();

    /* renamed from: f */
    private final RectF f8694f = new RectF();

    /* renamed from: g */
    private final Matrix f8695g = new Matrix();

    /* renamed from: i */
    private float f8697i = 1.0f;

    /* renamed from: o */
    private float f8703o = 1.0f;

    /* renamed from: p */
    private float f8704p = 1.0f;

    static {
        f8689a = Integer.valueOf(Build.VERSION.SDK).intValue() < 11;
        f8690b = new WeakHashMap<>();
    }

    private AnimatorProxy(View view) {
        setDuration(0L);
        setFillAfter(true);
        view.setAnimation(this);
        this.f8691c = new WeakReference<>(view);
    }

    /* renamed from: a */
    public static AnimatorProxy m30150a(View view) {
        AnimatorProxy aVar = f8690b.get(view);
        if (aVar != null && aVar == view.getAnimation()) {
            return aVar;
        }
        AnimatorProxy aVar2 = new AnimatorProxy(view);
        f8690b.put(view, aVar2);
        return aVar2;
    }

    /* renamed from: a */
    public float m30155a() {
        return this.f8697i;
    }

    /* renamed from: a */
    public void m30154a(float f) {
        if (this.f8697i != f) {
            this.f8697i = f;
            View view = this.f8691c.get();
            if (view != null) {
                view.invalidate();
            }
        }
    }

    /* renamed from: b */
    public float m30149b() {
        return this.f8698j;
    }

    /* renamed from: b */
    public void m30148b(float f) {
        if (!this.f8696h || this.f8698j != f) {
            m30124o();
            this.f8696h = true;
            this.f8698j = f;
            m30123p();
        }
    }

    /* renamed from: c */
    public float m30146c() {
        return this.f8699k;
    }

    /* renamed from: c */
    public void m30145c(float f) {
        if (!this.f8696h || this.f8699k != f) {
            m30124o();
            this.f8696h = true;
            this.f8699k = f;
            m30123p();
        }
    }

    /* renamed from: d */
    public float m30144d() {
        return this.f8702n;
    }

    /* renamed from: d */
    public void m30143d(float f) {
        if (this.f8702n != f) {
            m30124o();
            this.f8702n = f;
            m30123p();
        }
    }

    /* renamed from: e */
    public float m30142e() {
        return this.f8700l;
    }

    /* renamed from: e */
    public void m30141e(float f) {
        if (this.f8700l != f) {
            m30124o();
            this.f8700l = f;
            m30123p();
        }
    }

    /* renamed from: f */
    public float m30140f() {
        return this.f8701m;
    }

    /* renamed from: f */
    public void m30139f(float f) {
        if (this.f8701m != f) {
            m30124o();
            this.f8701m = f;
            m30123p();
        }
    }

    /* renamed from: g */
    public float m30138g() {
        return this.f8703o;
    }

    /* renamed from: g */
    public void m30137g(float f) {
        if (this.f8703o != f) {
            m30124o();
            this.f8703o = f;
            m30123p();
        }
    }

    /* renamed from: h */
    public float m30136h() {
        return this.f8704p;
    }

    /* renamed from: h */
    public void m30135h(float f) {
        if (this.f8704p != f) {
            m30124o();
            this.f8704p = f;
            m30123p();
        }
    }

    /* renamed from: i */
    public int m30134i() {
        View view = this.f8691c.get();
        if (view == null) {
            return 0;
        }
        return view.getScrollX();
    }

    /* renamed from: a */
    public void m30153a(int i) {
        View view = this.f8691c.get();
        if (view != null) {
            view.scrollTo(i, view.getScrollY());
        }
    }

    /* renamed from: j */
    public int m30132j() {
        View view = this.f8691c.get();
        if (view == null) {
            return 0;
        }
        return view.getScrollY();
    }

    /* renamed from: b */
    public void m30147b(int i) {
        View view = this.f8691c.get();
        if (view != null) {
            view.scrollTo(view.getScrollX(), i);
        }
    }

    /* renamed from: k */
    public float m30130k() {
        return this.f8705q;
    }

    /* renamed from: i */
    public void m30133i(float f) {
        if (this.f8705q != f) {
            m30124o();
            this.f8705q = f;
            m30123p();
        }
    }

    /* renamed from: l */
    public float m30128l() {
        return this.f8706r;
    }

    /* renamed from: j */
    public void m30131j(float f) {
        if (this.f8706r != f) {
            m30124o();
            this.f8706r = f;
            m30123p();
        }
    }

    /* renamed from: m */
    public float m30126m() {
        View view = this.f8691c.get();
        if (view == null) {
            return 0.0f;
        }
        return view.getLeft() + this.f8705q;
    }

    /* renamed from: k */
    public void m30129k(float f) {
        View view = this.f8691c.get();
        if (view != null) {
            m30133i(f - view.getLeft());
        }
    }

    /* renamed from: n */
    public float m30125n() {
        View view = this.f8691c.get();
        if (view == null) {
            return 0.0f;
        }
        return view.getTop() + this.f8706r;
    }

    /* renamed from: l */
    public void m30127l(float f) {
        View view = this.f8691c.get();
        if (view != null) {
            m30131j(f - view.getTop());
        }
    }

    /* renamed from: o */
    private void m30124o() {
        View view = this.f8691c.get();
        if (view != null) {
            m30151a(this.f8693e, view);
        }
    }

    /* renamed from: p */
    private void m30123p() {
        View view = this.f8691c.get();
        if (view != null && view.getParent() != null) {
            RectF rectF = this.f8694f;
            m30151a(rectF, view);
            rectF.union(this.f8693e);
            ((View) view.getParent()).invalidate((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
        }
    }

    /* renamed from: a */
    private void m30151a(RectF rectF, View view) {
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        Matrix matrix = this.f8695g;
        matrix.reset();
        m30152a(matrix, view);
        this.f8695g.mapRect(rectF);
        rectF.offset(view.getLeft(), view.getTop());
        if (rectF.right < rectF.left) {
            float f = rectF.right;
            rectF.right = rectF.left;
            rectF.left = f;
        }
        if (rectF.bottom < rectF.top) {
            float f2 = rectF.top;
            rectF.top = rectF.bottom;
            rectF.bottom = f2;
        }
    }

    /* renamed from: a */
    private void m30152a(Matrix matrix, View view) {
        float width = view.getWidth();
        float height = view.getHeight();
        boolean z = this.f8696h;
        float f = z ? this.f8698j : width / 2.0f;
        float f2 = z ? this.f8699k : height / 2.0f;
        float f3 = this.f8700l;
        float f4 = this.f8701m;
        float f5 = this.f8702n;
        if (!(f3 == 0.0f && f4 == 0.0f && f5 == 0.0f)) {
            Camera camera = this.f8692d;
            camera.save();
            camera.rotateX(f3);
            camera.rotateY(f4);
            camera.rotateZ(-f5);
            camera.getMatrix(matrix);
            camera.restore();
            matrix.preTranslate(-f, -f2);
            matrix.postTranslate(f, f2);
        }
        float f6 = this.f8703o;
        float f7 = this.f8704p;
        if (!(f6 == 1.0f && f7 == 1.0f)) {
            matrix.postScale(f6, f7);
            matrix.postTranslate((-(f / width)) * ((f6 * width) - width), (-(f2 / height)) * ((f7 * height) - height));
        }
        matrix.postTranslate(this.f8705q, this.f8706r);
    }

    @Override // android.view.animation.Animation
    protected void applyTransformation(float f, Transformation transformation) {
        View view = this.f8691c.get();
        if (view != null) {
            transformation.setAlpha(this.f8697i);
            m30152a(transformation.getMatrix(), view);
        }
    }
}
