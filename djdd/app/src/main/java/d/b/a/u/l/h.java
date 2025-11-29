package d.b.a.u.l;

import android.content.Context;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import d.b.a.u.l.k;

/* compiled from: ViewAnimationFactory.java */
/* loaded from: classes.dex */
public class h<R> implements g<R> {

    /* renamed from: a  reason: collision with root package name */
    private final k.a f7241a;

    /* renamed from: b  reason: collision with root package name */
    private f<R> f7242b;

    /* compiled from: ViewAnimationFactory.java */
    /* loaded from: classes.dex */
    private static class a implements k.a {

        /* renamed from: a  reason: collision with root package name */
        private final Animation f7243a;

        a(Animation animation) {
            this.f7243a = animation;
        }

        @Override // d.b.a.u.l.k.a
        public Animation a(Context context) {
            return this.f7243a;
        }
    }

    /* compiled from: ViewAnimationFactory.java */
    /* loaded from: classes.dex */
    private static class b implements k.a {

        /* renamed from: a  reason: collision with root package name */
        private final int f7244a;

        b(int i2) {
            this.f7244a = i2;
        }

        @Override // d.b.a.u.l.k.a
        public Animation a(Context context) {
            return AnimationUtils.loadAnimation(context, this.f7244a);
        }
    }

    public h(Animation animation) {
        this(new a(animation));
    }

    @Override // d.b.a.u.l.g
    public f<R> a(d.b.a.q.a aVar, boolean z) {
        if (aVar == d.b.a.q.a.MEMORY_CACHE || !z) {
            return e.a();
        }
        if (this.f7242b == null) {
            this.f7242b = new k(this.f7241a);
        }
        return this.f7242b;
    }

    public h(int i2) {
        this(new b(i2));
    }

    h(k.a aVar) {
        this.f7241a = aVar;
    }
}
