package d.b.a.q.r.e;

import a.b.a.g0;
import a.b.a.h0;
import android.graphics.drawable.Drawable;
import d.b.a.q.p.u;

/* compiled from: NonOwnedDrawableResource.java */
/* loaded from: classes.dex */
final class d extends b<Drawable> {
    private d(Drawable drawable) {
        super(drawable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @h0
    public static u<Drawable> a(@h0 Drawable drawable) {
        if (drawable != null) {
            return new d(drawable);
        }
        return null;
    }

    @Override // d.b.a.q.p.u
    public void a() {
    }

    @Override // d.b.a.q.p.u
    public int b() {
        return Math.max(1, this.f7021a.getIntrinsicWidth() * this.f7021a.getIntrinsicHeight() * 4);
    }

    @Override // d.b.a.q.p.u
    @g0
    public Class<Drawable> c() {
        return this.f7021a.getClass();
    }
}
