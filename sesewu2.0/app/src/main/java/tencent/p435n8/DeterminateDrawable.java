package tencent.p435n8;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Looper;
import android.util.AndroidRuntimeException;
import tencent.p435n8.BaseProgressIndicatorSpec;
import tencent.p675v0.AnimationHandler;
import tencent.p675v0.FloatPropertyCompat;
import tencent.p675v0.SpringAnimation;
import tencent.p675v0.SpringForce;
import tencent.p682v7.AnimatorSetCompat;

/* renamed from: tencent.n8.h */
/* loaded from: classes.dex */
public final class DeterminateDrawable<S extends BaseProgressIndicatorSpec> extends AbstractC3421k {

    /* renamed from: q */
    public static final FloatPropertyCompat<DeterminateDrawable> f14697q = new C3419a("indicatorLevel");

    /* renamed from: l */
    public DrawingDelegate<S> f14698l;

    /* renamed from: m */
    public final SpringForce f14699m;

    /* renamed from: n */
    public final SpringAnimation f14700n;

    /* renamed from: o */
    public float f14701o;

    /* renamed from: p */
    public boolean f14702p = false;

    /* compiled from: DeterminateDrawable.java */
    /* renamed from: tencent.n8.h$a */
    /* loaded from: classes.dex */
    public static class C3419a extends FloatPropertyCompat<DeterminateDrawable> {
        public C3419a(String str) {
            super(str);
        }

        @Override // tencent.p675v0.FloatPropertyCompat
        /* renamed from: a */
        public float mo2942a(DeterminateDrawable hVar) {
            return hVar.f14701o * 10000.0f;
        }

        @Override // tencent.p675v0.FloatPropertyCompat
        /* renamed from: b */
        public void mo2941b(DeterminateDrawable hVar, float f) {
            DeterminateDrawable hVar2 = hVar;
            hVar2.f14701o = f / 10000.0f;
            hVar2.invalidateSelf();
        }
    }

    public DeterminateDrawable(Context context, BaseProgressIndicatorSpec bVar, DrawingDelegate<S> lVar) {
        super(context, bVar);
        this.f14698l = lVar;
        lVar.f14715b = this;
        SpringForce eVar = new SpringForce();
        this.f14699m = eVar;
        eVar.f21674b = 1.0f;
        eVar.f21675c = false;
        eVar.m2940a(50.0f);
        SpringAnimation dVar = new SpringAnimation(this, f14697q);
        this.f14700n = dVar;
        dVar.f21671r = eVar;
        if (this.f14711h != 1.0f) {
            this.f14711h = 1.0f;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect rect = new Rect();
        if (!getBounds().isEmpty() && isVisible() && canvas.getClipBounds(rect)) {
            canvas.save();
            DrawingDelegate<S> lVar = this.f14698l;
            float c = m6816c();
            lVar.f14714a.mo6793a();
            lVar.mo6807a(canvas, c);
            this.f14698l.mo6805c(canvas, this.f14712i);
            this.f14698l.mo6806b(canvas, this.f14712i, 0.0f, this.f14701o, AnimatorSetCompat.m2322q(this.f14705b.f14673c[0], this.f14713j));
            canvas.restore();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f14698l.mo6804d();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f14698l.mo6803e();
    }

    @Override // tencent.p435n8.AbstractC3421k
    /* renamed from: i */
    public boolean mo6808i(boolean z, boolean z2, boolean z3) {
        boolean i = super.mo6808i(z, z2, z3);
        float a = this.f14706c.m6821a(this.f14704a.getContentResolver());
        if (a == 0.0f) {
            this.f14702p = true;
        } else {
            this.f14702p = false;
            this.f14699m.m2940a(50.0f / a);
        }
        return i;
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        this.f14700n.m2948b();
        this.f14701o = getLevel() / 10000.0f;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i) {
        if (this.f14702p) {
            this.f14700n.m2948b();
            this.f14701o = i / 10000.0f;
            invalidateSelf();
        } else {
            SpringAnimation dVar = this.f14700n;
            dVar.f21659b = this.f14701o * 10000.0f;
            dVar.f21660c = true;
            float f = i;
            if (dVar.f21663f) {
                dVar.f21672s = f;
            } else {
                if (dVar.f21671r == null) {
                    dVar.f21671r = new SpringForce(f);
                }
                SpringForce eVar = dVar.f21671r;
                double d = f;
                eVar.f21681i = d;
                double d2 = (float) d;
                if (d2 > Float.MAX_VALUE) {
                    throw new UnsupportedOperationException("Final position of the spring cannot be greater than the max value.");
                } else if (d2 >= dVar.f21664g) {
                    double abs = Math.abs(dVar.f21666i * 0.75f);
                    eVar.f21676d = abs;
                    eVar.f21677e = abs * 62.5d;
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        boolean z = dVar.f21663f;
                        if (!z && !z) {
                            dVar.f21663f = true;
                            if (!dVar.f21660c) {
                                dVar.f21659b = dVar.f21662e.mo2942a(dVar.f21661d);
                            }
                            float f2 = dVar.f21659b;
                            if (f2 > Float.MAX_VALUE || f2 < dVar.f21664g) {
                                throw new IllegalArgumentException("Starting value need to be in between min value and max value");
                            }
                            AnimationHandler a = AnimationHandler.m2951a();
                            if (a.f21644b.size() == 0) {
                                if (a.f21646d == null) {
                                    a.f21646d = new AnimationHandler.C5695d(a.f21645c);
                                }
                                AnimationHandler.C5695d dVar2 = (AnimationHandler.C5695d) a.f21646d;
                                dVar2.f21650b.postFrameCallback(dVar2.f21651c);
                            }
                            if (!a.f21644b.contains(dVar)) {
                                a.f21644b.add(dVar);
                            }
                        }
                    } else {
                        throw new AndroidRuntimeException("Animations may only be started on the main thread");
                    }
                } else {
                    throw new UnsupportedOperationException("Final position of the spring cannot be less than the min value.");
                }
            }
        }
        return true;
    }
}
