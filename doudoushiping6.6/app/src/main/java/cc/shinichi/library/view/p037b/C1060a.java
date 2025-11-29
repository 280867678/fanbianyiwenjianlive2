package cc.shinichi.library.view.p037b;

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
/* loaded from: classes2.dex */
public final class C1060a extends Animation {

    /* renamed from: a */
    public static final boolean f3121a;

    /* renamed from: b */
    private static final WeakHashMap<View, C1060a> f3122b;

    /* renamed from: c */
    private final WeakReference<View> f3123c;

    /* renamed from: h */
    private boolean f3128h;

    /* renamed from: j */
    private float f3130j;

    /* renamed from: k */
    private float f3131k;

    /* renamed from: l */
    private float f3132l;

    /* renamed from: m */
    private float f3133m;

    /* renamed from: n */
    private float f3134n;

    /* renamed from: q */
    private float f3137q;

    /* renamed from: r */
    private float f3138r;

    /* renamed from: d */
    private final Camera f3124d = new Camera();

    /* renamed from: e */
    private final RectF f3125e = new RectF();

    /* renamed from: f */
    private final RectF f3126f = new RectF();

    /* renamed from: g */
    private final Matrix f3127g = new Matrix();

    /* renamed from: i */
    private float f3129i = 1.0f;

    /* renamed from: o */
    private float f3135o = 1.0f;

    /* renamed from: p */
    private float f3136p = 1.0f;

    static {
        f3121a = Integer.valueOf(Build.VERSION.SDK).intValue() < 11;
        f3122b = new WeakHashMap<>();
    }

    private C1060a(View view) {
        setDuration(0L);
        setFillAfter(true);
        view.setAnimation(this);
        this.f3123c = new WeakReference<>(view);
    }

    /* renamed from: a */
    public static C1060a m70063a(View view) {
        C1060a aVar = f3122b.get(view);
        if (aVar != null && aVar == view.getAnimation()) {
            return aVar;
        }
        C1060a aVar2 = new C1060a(view);
        f3122b.put(view, aVar2);
        return aVar2;
    }

    /* renamed from: a */
    public float m70068a() {
        return this.f3129i;
    }

    /* renamed from: a */
    public void m70067a(float f) {
        if (this.f3129i != f) {
            this.f3129i = f;
            View view = this.f3123c.get();
            if (view != null) {
                view.invalidate();
            }
        }
    }

    /* renamed from: b */
    public float m70062b() {
        return this.f3130j;
    }

    /* renamed from: b */
    public void m70061b(float f) {
        if (!this.f3128h || this.f3130j != f) {
            m70037o();
            this.f3128h = true;
            this.f3130j = f;
            m70036p();
        }
    }

    /* renamed from: c */
    public float m70059c() {
        return this.f3131k;
    }

    /* renamed from: c */
    public void m70058c(float f) {
        if (!this.f3128h || this.f3131k != f) {
            m70037o();
            this.f3128h = true;
            this.f3131k = f;
            m70036p();
        }
    }

    /* renamed from: d */
    public float m70057d() {
        return this.f3134n;
    }

    /* renamed from: d */
    public void m70056d(float f) {
        if (this.f3134n != f) {
            m70037o();
            this.f3134n = f;
            m70036p();
        }
    }

    /* renamed from: e */
    public float m70055e() {
        return this.f3132l;
    }

    /* renamed from: e */
    public void m70054e(float f) {
        if (this.f3132l != f) {
            m70037o();
            this.f3132l = f;
            m70036p();
        }
    }

    /* renamed from: f */
    public float m70053f() {
        return this.f3133m;
    }

    /* renamed from: f */
    public void m70052f(float f) {
        if (this.f3133m != f) {
            m70037o();
            this.f3133m = f;
            m70036p();
        }
    }

    /* renamed from: g */
    public float m70051g() {
        return this.f3135o;
    }

    /* renamed from: g */
    public void m70050g(float f) {
        if (this.f3135o != f) {
            m70037o();
            this.f3135o = f;
            m70036p();
        }
    }

    /* renamed from: h */
    public float m70049h() {
        return this.f3136p;
    }

    /* renamed from: h */
    public void m70048h(float f) {
        if (this.f3136p != f) {
            m70037o();
            this.f3136p = f;
            m70036p();
        }
    }

    /* renamed from: i */
    public int m70047i() {
        View view = this.f3123c.get();
        if (view == null) {
            return 0;
        }
        return view.getScrollX();
    }

    /* renamed from: a */
    public void m70066a(int i) {
        View view = this.f3123c.get();
        if (view != null) {
            view.scrollTo(i, view.getScrollY());
        }
    }

    /* renamed from: j */
    public int m70045j() {
        View view = this.f3123c.get();
        if (view == null) {
            return 0;
        }
        return view.getScrollY();
    }

    /* renamed from: b */
    public void m70060b(int i) {
        View view = this.f3123c.get();
        if (view != null) {
            view.scrollTo(view.getScrollX(), i);
        }
    }

    /* renamed from: k */
    public float m70043k() {
        return this.f3137q;
    }

    /* renamed from: i */
    public void m70046i(float f) {
        if (this.f3137q != f) {
            m70037o();
            this.f3137q = f;
            m70036p();
        }
    }

    /* renamed from: l */
    public float m70041l() {
        return this.f3138r;
    }

    /* renamed from: j */
    public void m70044j(float f) {
        if (this.f3138r != f) {
            m70037o();
            this.f3138r = f;
            m70036p();
        }
    }

    /* renamed from: m */
    public float m70039m() {
        View view = this.f3123c.get();
        if (view == null) {
            return 0.0f;
        }
        return view.getLeft() + this.f3137q;
    }

    /* renamed from: k */
    public void m70042k(float f) {
        View view = this.f3123c.get();
        if (view != null) {
            m70046i(f - view.getLeft());
        }
    }

    /* renamed from: n */
    public float m70038n() {
        View view = this.f3123c.get();
        if (view == null) {
            return 0.0f;
        }
        return view.getTop() + this.f3138r;
    }

    /* renamed from: l */
    public void m70040l(float f) {
        View view = this.f3123c.get();
        if (view != null) {
            m70044j(f - view.getTop());
        }
    }

    /* renamed from: o */
    private void m70037o() {
        View view = this.f3123c.get();
        if (view != null) {
            m70064a(this.f3125e, view);
        }
    }

    /* renamed from: p */
    private void m70036p() {
        View view = this.f3123c.get();
        if (view != null && view.getParent() != null) {
            RectF rectF = this.f3126f;
            m70064a(rectF, view);
            rectF.union(this.f3125e);
            ((View) view.getParent()).invalidate((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
        }
    }

    /* renamed from: a */
    private void m70064a(RectF rectF, View view) {
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        Matrix matrix = this.f3127g;
        matrix.reset();
        m70065a(matrix, view);
        this.f3127g.mapRect(rectF);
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
    private void m70065a(Matrix matrix, View view) {
        float width = view.getWidth();
        float height = view.getHeight();
        boolean z = this.f3128h;
        float f = z ? this.f3130j : width / 2.0f;
        float f2 = z ? this.f3131k : height / 2.0f;
        float f3 = this.f3132l;
        float f4 = this.f3133m;
        float f5 = this.f3134n;
        if (!(f3 == 0.0f && f4 == 0.0f && f5 == 0.0f)) {
            Camera camera = this.f3124d;
            camera.save();
            camera.rotateX(f3);
            camera.rotateY(f4);
            camera.rotateZ(-f5);
            camera.getMatrix(matrix);
            camera.restore();
            matrix.preTranslate(-f, -f2);
            matrix.postTranslate(f, f2);
        }
        float f6 = this.f3135o;
        float f7 = this.f3136p;
        if (!(f6 == 1.0f && f7 == 1.0f)) {
            matrix.postScale(f6, f7);
            matrix.postTranslate((-(f / width)) * ((f6 * width) - width), (-(f2 / height)) * ((f7 * height) - height));
        }
        matrix.postTranslate(this.f3137q, this.f3138r);
    }

    @Override // android.view.animation.Animation
    protected void applyTransformation(float f, Transformation transformation) {
        View view = this.f3123c.get();
        if (view != null) {
            transformation.setAlpha(this.f3129i);
            m70065a(transformation.getMatrix(), view);
        }
    }
}
