package d.b.a.u.k;

import a.b.a.g0;
import a.b.a.h0;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import d.b.a.u.l.f;

/* compiled from: ImageViewTarget.java */
/* loaded from: classes.dex */
public abstract class h<Z> extends p<ImageView, Z> implements f.a {
    @h0

    /* renamed from: j  reason: collision with root package name */
    private Animatable f7200j;

    public h(ImageView imageView) {
        super(imageView);
    }

    @Override // d.b.a.u.k.b, d.b.a.u.k.n
    public void a(@h0 Drawable drawable) {
        super.a(drawable);
        c((h<Z>) null);
        d(drawable);
    }

    protected abstract void a(@h0 Z z);

    @Override // d.b.a.u.k.p, d.b.a.u.k.b, d.b.a.u.k.n
    public void b(@h0 Drawable drawable) {
        super.b(drawable);
        c((h<Z>) null);
        d(drawable);
    }

    @Override // d.b.a.u.k.p, d.b.a.u.k.b, d.b.a.u.k.n
    public void c(@h0 Drawable drawable) {
        super.c(drawable);
        Animatable animatable = this.f7200j;
        if (animatable != null) {
            animatable.stop();
        }
        c((h<Z>) null);
        d(drawable);
    }

    @Override // d.b.a.u.l.f.a
    @h0
    public Drawable d() {
        return ((ImageView) this.f7215b).getDrawable();
    }

    @Deprecated
    public h(ImageView imageView, boolean z) {
        super(imageView, z);
    }

    @Override // d.b.a.u.l.f.a
    public void d(Drawable drawable) {
        ((ImageView) this.f7215b).setImageDrawable(drawable);
    }

    @Override // d.b.a.u.k.n
    public void a(@g0 Z z, @h0 f<? super Z> fVar) {
        if (fVar == null || !fVar.a(z, this)) {
            c((h<Z>) z);
        } else {
            b((h<Z>) z);
        }
    }

    @Override // d.b.a.u.k.b, d.b.a.r.i
    public void b() {
        Animatable animatable = this.f7200j;
        if (animatable != null) {
            animatable.start();
        }
    }

    private void b(@h0 Z z) {
        if (z instanceof Animatable) {
            this.f7200j = (Animatable) z;
            this.f7200j.start();
            return;
        }
        this.f7200j = null;
    }

    private void c(@h0 Z z) {
        a((h<Z>) z);
        b((h<Z>) z);
    }

    @Override // d.b.a.u.k.b, d.b.a.r.i
    public void a() {
        Animatable animatable = this.f7200j;
        if (animatable != null) {
            animatable.stop();
        }
    }
}
