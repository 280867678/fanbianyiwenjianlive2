package cc.shinichi.library.view.p083b;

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
    public static final boolean f10213a;

    /* renamed from: b */
    private static final WeakHashMap<View, AnimatorProxy> f10214b;

    /* renamed from: c */
    private final WeakReference<View> f10215c;

    /* renamed from: h */
    private boolean f10220h;

    /* renamed from: j */
    private float f10222j;

    /* renamed from: k */
    private float f10223k;

    /* renamed from: l */
    private float f10224l;

    /* renamed from: m */
    private float f10225m;

    /* renamed from: n */
    private float f10226n;

    /* renamed from: q */
    private float f10229q;

    /* renamed from: r */
    private float f10230r;

    /* renamed from: d */
    private final Camera f10216d = new Camera();

    /* renamed from: e */
    private final RectF f10217e = new RectF();

    /* renamed from: f */
    private final RectF f10218f = new RectF();

    /* renamed from: g */
    private final Matrix f10219g = new Matrix();

    /* renamed from: i */
    private float f10221i = 1.0f;

    /* renamed from: o */
    private float f10227o = 1.0f;

    /* renamed from: p */
    private float f10228p = 1.0f;

    static {
        f10213a = Integer.valueOf(Build.VERSION.SDK).intValue() < 11;
        f10214b = new WeakHashMap<>();
    }

    private AnimatorProxy(View view) {
        setDuration(0L);
        setFillAfter(true);
        view.setAnimation(this);
        this.f10215c = new WeakReference<>(view);
    }

    /* renamed from: a */
    public static AnimatorProxy m34007a(View view) {
        AnimatorProxy aVar = f10214b.get(view);
        if (aVar != null && aVar == view.getAnimation()) {
            return aVar;
        }
        AnimatorProxy aVar2 = new AnimatorProxy(view);
        f10214b.put(view, aVar2);
        return aVar2;
    }

    /* renamed from: a */
    public float m34012a() {
        return this.f10221i;
    }

    /* renamed from: a */
    public void m34011a(float f) {
        if (this.f10221i != f) {
            this.f10221i = f;
            View view = this.f10215c.get();
            if (view != null) {
                view.invalidate();
            }
        }
    }

    /* renamed from: b */
    public float m34006b() {
        return this.f10222j;
    }

    /* renamed from: b */
    public void m34005b(float f) {
        if (!this.f10220h || this.f10222j != f) {
            m33981o();
            this.f10220h = true;
            this.f10222j = f;
            m33980p();
        }
    }

    /* renamed from: c */
    public float m34003c() {
        return this.f10223k;
    }

    /* renamed from: c */
    public void m34002c(float f) {
        if (!this.f10220h || this.f10223k != f) {
            m33981o();
            this.f10220h = true;
            this.f10223k = f;
            m33980p();
        }
    }

    /* renamed from: d */
    public float m34001d() {
        return this.f10226n;
    }

    /* renamed from: d */
    public void m34000d(float f) {
        if (this.f10226n != f) {
            m33981o();
            this.f10226n = f;
            m33980p();
        }
    }

    /* renamed from: e */
    public float m33999e() {
        return this.f10224l;
    }

    /* renamed from: e */
    public void m33998e(float f) {
        if (this.f10224l != f) {
            m33981o();
            this.f10224l = f;
            m33980p();
        }
    }

    /* renamed from: f */
    public float m33997f() {
        return this.f10225m;
    }

    /* renamed from: f */
    public void m33996f(float f) {
        if (this.f10225m != f) {
            m33981o();
            this.f10225m = f;
            m33980p();
        }
    }

    /* renamed from: g */
    public float m33995g() {
        return this.f10227o;
    }

    /* renamed from: g */
    public void m33994g(float f) {
        if (this.f10227o != f) {
            m33981o();
            this.f10227o = f;
            m33980p();
        }
    }

    /* renamed from: h */
    public float m33993h() {
        return this.f10228p;
    }

    /* renamed from: h */
    public void m33992h(float f) {
        if (this.f10228p != f) {
            m33981o();
            this.f10228p = f;
            m33980p();
        }
    }

    /* renamed from: i */
    public int m33991i() {
        View view = this.f10215c.get();
        if (view == null) {
            return 0;
        }
        return view.getScrollX();
    }

    /* renamed from: a */
    public void m34010a(int i) {
        View view = this.f10215c.get();
        if (view != null) {
            view.scrollTo(i, view.getScrollY());
        }
    }

    /* renamed from: j */
    public int m33989j() {
        View view = this.f10215c.get();
        if (view == null) {
            return 0;
        }
        return view.getScrollY();
    }

    /* renamed from: b */
    public void m34004b(int i) {
        View view = this.f10215c.get();
        if (view != null) {
            view.scrollTo(view.getScrollX(), i);
        }
    }

    /* renamed from: k */
    public float m33987k() {
        return this.f10229q;
    }

    /* renamed from: i */
    public void m33990i(float f) {
        if (this.f10229q != f) {
            m33981o();
            this.f10229q = f;
            m33980p();
        }
    }

    /* renamed from: l */
    public float m33985l() {
        return this.f10230r;
    }

    /* renamed from: j */
    public void m33988j(float f) {
        if (this.f10230r != f) {
            m33981o();
            this.f10230r = f;
            m33980p();
        }
    }

    /* renamed from: m */
    public float m33983m() {
        View view = this.f10215c.get();
        if (view == null) {
            return 0.0f;
        }
        return view.getLeft() + this.f10229q;
    }

    /* renamed from: k */
    public void m33986k(float f) {
        View view = this.f10215c.get();
        if (view != null) {
            m33990i(f - view.getLeft());
        }
    }

    /* renamed from: n */
    public float m33982n() {
        View view = this.f10215c.get();
        if (view == null) {
            return 0.0f;
        }
        return view.getTop() + this.f10230r;
    }

    /* renamed from: l */
    public void m33984l(float f) {
        View view = this.f10215c.get();
        if (view != null) {
            m33988j(f - view.getTop());
        }
    }

    /* renamed from: o */
    private void m33981o() {
        View view = this.f10215c.get();
        if (view != null) {
            m34008a(this.f10217e, view);
        }
    }

    /* renamed from: p */
    private void m33980p() {
        View view = this.f10215c.get();
        if (view != null && view.getParent() != null) {
            RectF rectF = this.f10218f;
            m34008a(rectF, view);
            rectF.union(this.f10217e);
            ((View) view.getParent()).invalidate((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
        }
    }

    /* renamed from: a */
    private void m34008a(RectF rectF, View view) {
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        Matrix matrix = this.f10219g;
        matrix.reset();
        m34009a(matrix, view);
        this.f10219g.mapRect(rectF);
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
    private void m34009a(Matrix matrix, View view) {
        float width = view.getWidth();
        float height = view.getHeight();
        boolean z = this.f10220h;
        float f = z ? this.f10222j : width / 2.0f;
        float f2 = z ? this.f10223k : height / 2.0f;
        float f3 = this.f10224l;
        float f4 = this.f10225m;
        float f5 = this.f10226n;
        if (!(f3 == 0.0f && f4 == 0.0f && f5 == 0.0f)) {
            Camera camera = this.f10216d;
            camera.save();
            camera.rotateX(f3);
            camera.rotateY(f4);
            camera.rotateZ(-f5);
            camera.getMatrix(matrix);
            camera.restore();
            matrix.preTranslate(-f, -f2);
            matrix.postTranslate(f, f2);
        }
        float f6 = this.f10227o;
        float f7 = this.f10228p;
        if (!(f6 == 1.0f && f7 == 1.0f)) {
            matrix.postScale(f6, f7);
            matrix.postTranslate((-(f / width)) * ((f6 * width) - width), (-(f2 / height)) * ((f7 * height) - height));
        }
        matrix.postTranslate(this.f10229q, this.f10230r);
    }

    @Override // android.view.animation.Animation
    protected void applyTransformation(float f, Transformation transformation) {
        View view = this.f10215c.get();
        if (view != null) {
            transformation.setAlpha(this.f10221i);
            m34009a(transformation.getMatrix(), view);
        }
    }
}
