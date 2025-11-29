package com.airbnb.lottie;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0243q;
import android.support.annotation.AbstractC0250x;
import android.util.Log;
import android.view.View;
import com.airbnb.lottie.model.C2591e;
import com.airbnb.lottie.model.layer.C2597b;
import com.airbnb.lottie.p051b.C2471a;
import com.airbnb.lottie.p051b.C2472b;
import com.airbnb.lottie.p052c.C2507t;
import com.airbnb.lottie.p053d.C2519e;
import com.airbnb.lottie.p053d.Choreographer$FrameCallbackC2517c;
import com.airbnb.lottie.p054e.AbstractC2534l;
import com.airbnb.lottie.p054e.C2524b;
import com.airbnb.lottie.p054e.C2532j;
import com.tomatolive.library.utils.ConstantUtils;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: com.airbnb.lottie.g */
/* loaded from: classes2.dex */
public class C2537g extends Drawable implements Animatable, Drawable.Callback {

    /* renamed from: c */
    public static final int f4844c = 1;

    /* renamed from: d */
    public static final int f4845d = 2;

    /* renamed from: e */
    public static final int f4846e = -1;

    /* renamed from: f */
    private static final String f4847f = "g";
    @AbstractC0209ag

    /* renamed from: a */
    C2474c f4848a;
    @AbstractC0209ag

    /* renamed from: b */
    C2558m f4849b;

    /* renamed from: h */
    private C2535f f4851h;
    @AbstractC0209ag

    /* renamed from: m */
    private C2472b f4856m;
    @AbstractC0209ag

    /* renamed from: n */
    private String f4857n;
    @AbstractC0209ag

    /* renamed from: o */
    private AbstractC2514d f4858o;
    @AbstractC0209ag

    /* renamed from: p */
    private C2471a f4859p;

    /* renamed from: q */
    private boolean f4860q;
    @AbstractC0209ag

    /* renamed from: r */
    private C2597b f4861r;

    /* renamed from: t */
    private boolean f4863t;

    /* renamed from: g */
    private final Matrix f4850g = new Matrix();

    /* renamed from: i */
    private final Choreographer$FrameCallbackC2517c f4852i = new Choreographer$FrameCallbackC2517c();

    /* renamed from: j */
    private float f4853j = 1.0f;

    /* renamed from: k */
    private final Set<C2548a> f4854k = new HashSet();

    /* renamed from: l */
    private final ArrayList<AbstractC2549b> f4855l = new ArrayList<>();

    /* renamed from: s */
    private int f4862s = 255;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.airbnb.lottie.g$b */
    /* loaded from: classes2.dex */
    public interface AbstractC2549b {
        /* renamed from: a */
        void mo67396a(C2535f fVar);
    }

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.airbnb.lottie.g$c */
    /* loaded from: classes3.dex */
    public @interface AbstractC2550c {
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public C2537g() {
        this.f4852i.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.airbnb.lottie.g.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (C2537g.this.f4861r != null) {
                    C2537g.this.f4861r.mo67214a(C2537g.this.f4852i.m67563d());
                }
            }
        });
    }

    /* renamed from: a */
    public boolean m67456a() {
        C2597b bVar = this.f4861r;
        return bVar != null && bVar.m67213f();
    }

    /* renamed from: b */
    public boolean m67436b() {
        C2597b bVar = this.f4861r;
        return bVar != null && bVar.m67212g();
    }

    /* renamed from: c */
    public boolean m67428c() {
        return this.f4860q;
    }

    /* renamed from: a */
    public void m67437a(boolean z) {
        if (Build.VERSION.SDK_INT < 19) {
            Log.w(f4847f, "Merge paths are not supported pre-Kit Kat.");
            return;
        }
        this.f4860q = z;
        if (this.f4851h != null) {
            m67461D();
        }
    }

    /* renamed from: d */
    public boolean m67424d() {
        return this.f4860q;
    }

    /* renamed from: a */
    public void m67440a(@AbstractC0209ag String str) {
        this.f4857n = str;
    }

    @AbstractC0209ag
    /* renamed from: e */
    public String m67421e() {
        return this.f4857n;
    }

    /* renamed from: f */
    public void m67418f() {
        C2472b bVar = this.f4856m;
        if (bVar != null) {
            bVar.m67656a();
        }
    }

    /* renamed from: a */
    public boolean m67446a(C2535f fVar) {
        if (this.f4851h == fVar) {
            return false;
        }
        m67416h();
        this.f4851h = fVar;
        m67461D();
        this.f4852i.m67566a(fVar);
        m67423d(this.f4852i.getAnimatedFraction());
        m67420e(this.f4853j);
        m67460E();
        Iterator it2 = new ArrayList(this.f4855l).iterator();
        while (it2.hasNext()) {
            ((AbstractC2549b) it2.next()).mo67396a(fVar);
            it2.remove();
        }
        this.f4855l.clear();
        fVar.m67489a(this.f4863t);
        return true;
    }

    /* renamed from: b */
    public void m67429b(boolean z) {
        this.f4863t = z;
        C2535f fVar = this.f4851h;
        if (fVar != null) {
            fVar.m67489a(z);
        }
    }

    @AbstractC0209ag
    /* renamed from: g */
    public C2554k m67417g() {
        C2535f fVar = this.f4851h;
        if (fVar != null) {
            return fVar.m67488b();
        }
        return null;
    }

    /* renamed from: D */
    private void m67461D() {
        this.f4861r = new C2597b(this, C2507t.m67590a(this.f4851h), this.f4851h.m67481h(), this.f4851h);
    }

    /* renamed from: h */
    public void m67416h() {
        m67418f();
        if (this.f4852i.isRunning()) {
            this.f4852i.cancel();
        }
        this.f4851h = null;
        this.f4861r = null;
        this.f4856m = null;
        this.f4852i.m67561f();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(@AbstractC0250x(m72204a = 0, m72203b = 255) int i) {
        this.f4862s = i;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f4862s;
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@AbstractC0209ag ColorFilter colorFilter) {
        Log.w(C2522e.f4797a, "Use addColorFilter instead.");
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@AbstractC0208af Canvas canvas) {
        float f;
        C2522e.m67523b("Drawable#draw");
        if (this.f4861r != null) {
            float f2 = this.f4853j;
            float a = m67449a(canvas);
            if (f2 > a) {
                f = this.f4853j / a;
            } else {
                a = f2;
                f = 1.0f;
            }
            if (f > 1.0f) {
                canvas.save();
                float width = this.f4851h.m67486c().width() / 2.0f;
                float height = this.f4851h.m67486c().height() / 2.0f;
                float f3 = width * a;
                float f4 = height * a;
                canvas.translate((m67399y() * width) - f3, (m67399y() * height) - f4);
                canvas.scale(f, f, f3, f4);
            }
            this.f4850g.reset();
            this.f4850g.preScale(a, a);
            this.f4861r.mo67235a(canvas, this.f4850g, this.f4862s);
            C2522e.m67522c("Drawable#draw");
            if (f > 1.0f) {
                canvas.restore();
            }
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        m67415i();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        m67414j();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return m67402v();
    }

    /* renamed from: i */
    public void m67415i() {
        if (this.f4861r == null) {
            this.f4855l.add(new AbstractC2549b() { // from class: com.airbnb.lottie.g.3
                @Override // com.airbnb.lottie.C2537g.AbstractC2549b
                /* renamed from: a */
                public void mo67396a(C2535f fVar) {
                    C2537g.this.m67415i();
                }
            });
        } else {
            this.f4852i.m67558i();
        }
    }

    /* renamed from: j */
    public void m67414j() {
        this.f4855l.clear();
        this.f4852i.m67557j();
    }

    /* renamed from: k */
    public void m67413k() {
        if (this.f4861r == null) {
            this.f4855l.add(new AbstractC2549b() { // from class: com.airbnb.lottie.g.4
                @Override // com.airbnb.lottie.C2537g.AbstractC2549b
                /* renamed from: a */
                public void mo67396a(C2535f fVar) {
                    C2537g.this.m67413k();
                }
            });
        } else {
            this.f4852i.m67555l();
        }
    }

    /* renamed from: a */
    public void m67453a(int i) {
        this.f4852i.m67565b(i);
    }

    /* renamed from: l */
    public float m67412l() {
        return this.f4852i.m67554m();
    }

    /* renamed from: a */
    public void m67455a(final float f) {
        C2535f fVar = this.f4851h;
        if (fVar == null) {
            this.f4855l.add(new AbstractC2549b() { // from class: com.airbnb.lottie.g.5
                @Override // com.airbnb.lottie.C2537g.AbstractC2549b
                /* renamed from: a */
                public void mo67396a(C2535f fVar2) {
                    C2537g.this.m67455a(f);
                }
            });
        } else {
            m67453a((int) C2519e.m67543a(fVar.m67484e(), this.f4851h.m67483f(), f));
        }
    }

    /* renamed from: b */
    public void m67434b(int i) {
        this.f4852i.m67564c(i);
    }

    /* renamed from: m */
    public float m67411m() {
        return this.f4852i.m67553n();
    }

    /* renamed from: b */
    public void m67435b(@AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) final float f) {
        C2535f fVar = this.f4851h;
        if (fVar == null) {
            this.f4855l.add(new AbstractC2549b() { // from class: com.airbnb.lottie.g.6
                @Override // com.airbnb.lottie.C2537g.AbstractC2549b
                /* renamed from: a */
                public void mo67396a(C2535f fVar2) {
                    C2537g.this.m67435b(f);
                }
            });
        } else {
            m67434b((int) C2519e.m67543a(fVar.m67484e(), this.f4851h.m67483f(), f));
        }
    }

    /* renamed from: a */
    public void m67452a(int i, int i2) {
        this.f4852i.m67567a(i, i2);
    }

    /* renamed from: a */
    public void m67454a(@AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) final float f, @AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) final float f2) {
        C2535f fVar = this.f4851h;
        if (fVar == null) {
            this.f4855l.add(new AbstractC2549b() { // from class: com.airbnb.lottie.g.7
                @Override // com.airbnb.lottie.C2537g.AbstractC2549b
                /* renamed from: a */
                public void mo67396a(C2535f fVar2) {
                    C2537g.this.m67454a(f, f2);
                }
            });
        } else {
            m67452a((int) C2519e.m67543a(fVar.m67484e(), this.f4851h.m67483f(), f), (int) C2519e.m67543a(this.f4851h.m67484e(), this.f4851h.m67483f(), f2));
        }
    }

    /* renamed from: n */
    public void m67410n() {
        this.f4852i.m67560g();
    }

    /* renamed from: c */
    public void m67427c(float f) {
        this.f4852i.m67569a(f);
    }

    /* renamed from: o */
    public float m67409o() {
        return this.f4852i.m67559h();
    }

    /* renamed from: a */
    public void m67450a(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f4852i.addUpdateListener(animatorUpdateListener);
    }

    /* renamed from: b */
    public void m67432b(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f4852i.removeUpdateListener(animatorUpdateListener);
    }

    /* renamed from: p */
    public void m67408p() {
        this.f4852i.removeAllUpdateListeners();
    }

    /* renamed from: a */
    public void m67451a(Animator.AnimatorListener animatorListener) {
        this.f4852i.addListener(animatorListener);
    }

    /* renamed from: b */
    public void m67433b(Animator.AnimatorListener animatorListener) {
        this.f4852i.removeListener(animatorListener);
    }

    /* renamed from: q */
    public void m67407q() {
        this.f4852i.removeAllListeners();
    }

    /* renamed from: c */
    public void m67426c(final int i) {
        if (this.f4851h == null) {
            this.f4855l.add(new AbstractC2549b() { // from class: com.airbnb.lottie.g.8
                @Override // com.airbnb.lottie.C2537g.AbstractC2549b
                /* renamed from: a */
                public void mo67396a(C2535f fVar) {
                    C2537g.this.m67426c(i);
                }
            });
        } else {
            this.f4852i.m67568a(i);
        }
    }

    /* renamed from: r */
    public int m67406r() {
        return (int) this.f4852i.m67562e();
    }

    /* renamed from: d */
    public void m67423d(@AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) final float f) {
        C2535f fVar = this.f4851h;
        if (fVar == null) {
            this.f4855l.add(new AbstractC2549b() { // from class: com.airbnb.lottie.g.9
                @Override // com.airbnb.lottie.C2537g.AbstractC2549b
                /* renamed from: a */
                public void mo67396a(C2535f fVar2) {
                    C2537g.this.m67423d(f);
                }
            });
        } else {
            m67426c((int) C2519e.m67543a(fVar.m67484e(), this.f4851h.m67483f(), f));
        }
    }

    @Deprecated
    /* renamed from: c */
    public void m67425c(boolean z) {
        this.f4852i.setRepeatCount(z ? -1 : 0);
    }

    /* renamed from: d */
    public void m67422d(int i) {
        this.f4852i.setRepeatMode(i);
    }

    /* renamed from: s */
    public int m67405s() {
        return this.f4852i.getRepeatMode();
    }

    /* renamed from: e */
    public void m67419e(int i) {
        this.f4852i.setRepeatCount(i);
    }

    /* renamed from: t */
    public int m67404t() {
        return this.f4852i.getRepeatCount();
    }

    /* renamed from: u */
    public boolean m67403u() {
        return this.f4852i.getRepeatCount() == -1;
    }

    /* renamed from: v */
    public boolean m67402v() {
        return this.f4852i.isRunning();
    }

    /* renamed from: e */
    public void m67420e(float f) {
        this.f4853j = f;
        m67460E();
    }

    /* renamed from: a */
    public void m67447a(AbstractC2514d dVar) {
        this.f4858o = dVar;
        C2472b bVar = this.f4856m;
        if (bVar != null) {
            bVar.m67654a(dVar);
        }
    }

    /* renamed from: a */
    public void m67448a(C2474c cVar) {
        this.f4848a = cVar;
        C2471a aVar = this.f4859p;
        if (aVar != null) {
            aVar.m67660a(cVar);
        }
    }

    /* renamed from: a */
    public void m67444a(C2558m mVar) {
        this.f4849b = mVar;
    }

    @AbstractC0209ag
    /* renamed from: w */
    public C2558m m67401w() {
        return this.f4849b;
    }

    /* renamed from: x */
    public boolean m67400x() {
        return this.f4849b == null && this.f4851h.m67480i().size() > 0;
    }

    /* renamed from: y */
    public float m67399y() {
        return this.f4853j;
    }

    /* renamed from: z */
    public C2535f m67398z() {
        return this.f4851h;
    }

    /* renamed from: E */
    private void m67460E() {
        if (this.f4851h != null) {
            float y = m67399y();
            setBounds(0, 0, (int) (this.f4851h.m67486c().width() * y), (int) (this.f4851h.m67486c().height() * y));
        }
    }

    /* renamed from: A */
    public void m67464A() {
        this.f4855l.clear();
        this.f4852i.cancel();
    }

    /* renamed from: B */
    public void m67463B() {
        this.f4855l.clear();
        this.f4852i.m67556k();
    }

    @AbstractC0243q(m72211a = 0.0d, m72210b = ConstantUtils.COMPONENTS_HEIGHT_PROPORTION)
    /* renamed from: C */
    public float m67462C() {
        return this.f4852i.m67563d();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        C2535f fVar = this.f4851h;
        if (fVar == null) {
            return -1;
        }
        return (int) (fVar.m67486c().width() * m67399y());
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        C2535f fVar = this.f4851h;
        if (fVar == null) {
            return -1;
        }
        return (int) (fVar.m67486c().height() * m67399y());
    }

    /* renamed from: a */
    public List<C2591e> m67443a(C2591e eVar) {
        if (this.f4861r == null) {
            Log.w(C2522e.f4797a, "Cannot resolve KeyPath. Composition is not set yet.");
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        this.f4861r.mo67232a(eVar, 0, arrayList, new C2591e(new String[0]));
        return arrayList;
    }

    /* renamed from: a */
    public <T> void m67442a(final C2591e eVar, final T t, final C2532j<T> jVar) {
        if (this.f4861r == null) {
            this.f4855l.add(new AbstractC2549b() { // from class: com.airbnb.lottie.g.10
                @Override // com.airbnb.lottie.C2537g.AbstractC2549b
                /* renamed from: a */
                public void mo67396a(C2535f fVar) {
                    C2537g.this.m67442a(eVar, (C2591e) t, (C2532j<C2591e>) jVar);
                }
            });
            return;
        }
        boolean z = true;
        if (eVar.m67271a() != null) {
            eVar.m67271a().mo67202a(t, jVar);
        } else {
            List<C2591e> a = m67443a(eVar);
            for (int i = 0; i < a.size(); i++) {
                a.get(i).m67271a().mo67202a(t, jVar);
            }
            z = true ^ a.isEmpty();
        }
        if (z) {
            invalidateSelf();
            if (t == AbstractC2552i.f4914w) {
                m67423d(m67462C());
            }
        }
    }

    /* renamed from: a */
    public <T> void m67441a(C2591e eVar, T t, final AbstractC2534l<T> lVar) {
        m67442a(eVar, (C2591e) t, (C2532j<C2591e>) new C2532j<T>() { // from class: com.airbnb.lottie.g.2
            /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.Object] */
            @Override // com.airbnb.lottie.p054e.C2532j
            /* renamed from: a */
            public T mo67397a(C2524b<T> bVar) {
                return lVar.m67494a(bVar);
            }
        });
    }

    @AbstractC0209ag
    /* renamed from: a */
    public Bitmap m67439a(String str, @AbstractC0209ag Bitmap bitmap) {
        C2472b F = m67459F();
        if (F == null) {
            Log.w(C2522e.f4797a, "Cannot update bitmap. Most likely the drawable is not added to a View which prevents Lottie from getting a Context.");
            return null;
        }
        Bitmap a = F.m67652a(str, bitmap);
        invalidateSelf();
        return a;
    }

    @AbstractC0209ag
    /* renamed from: b */
    public Bitmap m67430b(String str) {
        C2472b F = m67459F();
        if (F != null) {
            return F.m67653a(str);
        }
        return null;
    }

    /* renamed from: F */
    private C2472b m67459F() {
        if (getCallback() == null) {
            return null;
        }
        C2472b bVar = this.f4856m;
        if (bVar != null && !bVar.m67655a(m67457H())) {
            this.f4856m.m67656a();
            this.f4856m = null;
        }
        if (this.f4856m == null) {
            this.f4856m = new C2472b(getCallback(), this.f4857n, this.f4858o, this.f4851h.m67477l());
        }
        return this.f4856m;
    }

    @AbstractC0209ag
    /* renamed from: a */
    public Typeface m67438a(String str, String str2) {
        C2471a G = m67458G();
        if (G != null) {
            return G.m67658a(str, str2);
        }
        return null;
    }

    /* renamed from: G */
    private C2471a m67458G() {
        if (getCallback() == null) {
            return null;
        }
        if (this.f4859p == null) {
            this.f4859p = new C2471a(getCallback(), this.f4848a);
        }
        return this.f4859p;
    }

    @AbstractC0209ag
    /* renamed from: H */
    private Context m67457H() {
        Drawable.Callback callback = getCallback();
        if (callback != null && (callback instanceof View)) {
            return ((View) callback).getContext();
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(@AbstractC0208af Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(@AbstractC0208af Drawable drawable, @AbstractC0208af Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(@AbstractC0208af Drawable drawable, @AbstractC0208af Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    /* renamed from: a */
    private float m67449a(@AbstractC0208af Canvas canvas) {
        return Math.min(canvas.getWidth() / this.f4851h.m67486c().width(), canvas.getHeight() / this.f4851h.m67486c().height());
    }

    /* renamed from: com.airbnb.lottie.g$a */
    /* loaded from: classes2.dex */
    private static class C2548a {

        /* renamed from: a */
        final String f4884a;
        @AbstractC0209ag

        /* renamed from: b */
        final String f4885b;
        @AbstractC0209ag

        /* renamed from: c */
        final ColorFilter f4886c;

        C2548a(@AbstractC0209ag String str, @AbstractC0209ag String str2, @AbstractC0209ag ColorFilter colorFilter) {
            this.f4884a = str;
            this.f4885b = str2;
            this.f4886c = colorFilter;
        }

        public int hashCode() {
            String str = this.f4884a;
            int hashCode = str != null ? 527 * str.hashCode() : 17;
            String str2 = this.f4885b;
            return str2 != null ? hashCode * 31 * str2.hashCode() : hashCode;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C2548a)) {
                return false;
            }
            C2548a aVar = (C2548a) obj;
            return hashCode() == aVar.hashCode() && this.f4886c == aVar.f4886c;
        }
    }
}
