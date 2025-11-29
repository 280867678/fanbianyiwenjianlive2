package d.b.a.u.l;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import d.b.a.u.l.f;

/* compiled from: BitmapContainerTransitionFactory.java */
/* loaded from: classes.dex */
public abstract class a<R> implements g<R> {

    /* renamed from: a  reason: collision with root package name */
    private final g<Drawable> f7228a;

    /* compiled from: BitmapContainerTransitionFactory.java */
    /* renamed from: d.b.a.u.l.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private final class C0181a implements f<R> {

        /* renamed from: a  reason: collision with root package name */
        private final f<Drawable> f7229a;

        C0181a(f<Drawable> fVar) {
            this.f7229a = fVar;
        }

        @Override // d.b.a.u.l.f
        public boolean a(R r, f.a aVar) {
            return this.f7229a.a(new BitmapDrawable(aVar.getView().getResources(), a.this.a(r)), aVar);
        }
    }

    public a(g<Drawable> gVar) {
        this.f7228a = gVar;
    }

    protected abstract Bitmap a(R r);

    @Override // d.b.a.u.l.g
    public f<R> a(d.b.a.q.a aVar, boolean z) {
        return new C0181a(this.f7228a.a(aVar, z));
    }
}
