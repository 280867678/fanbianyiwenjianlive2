package d.b.a.q.r.g;

import a.b.a.g0;
import android.content.Context;
import android.graphics.Bitmap;
import d.b.a.c;
import d.b.a.q.n;
import d.b.a.q.p.u;
import d.b.a.w.j;
import java.security.MessageDigest;

/* compiled from: GifDrawableTransformation.java */
/* loaded from: classes.dex */
public class f implements n<c> {

    /* renamed from: a  reason: collision with root package name */
    private final n<Bitmap> f7052a;

    public f(n<Bitmap> nVar) {
        this.f7052a = (n) j.a(nVar);
    }

    @Override // d.b.a.q.n
    @g0
    public u<c> a(@g0 Context context, @g0 u<c> uVar, int i2, int i3) {
        c cVar = uVar.get();
        u<Bitmap> fVar = new d.b.a.q.r.c.f(cVar.d(), c.b(context).d());
        u<Bitmap> a2 = this.f7052a.a(context, fVar, i2, i3);
        if (!fVar.equals(a2)) {
            fVar.a();
        }
        cVar.a(this.f7052a, a2.get());
        return uVar;
    }

    @Override // d.b.a.q.h
    public boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.f7052a.equals(((f) obj).f7052a);
        }
        return false;
    }

    @Override // d.b.a.q.h
    public int hashCode() {
        return this.f7052a.hashCode();
    }

    @Override // d.b.a.q.h
    public void a(@g0 MessageDigest messageDigest) {
        this.f7052a.a(messageDigest);
    }
}
