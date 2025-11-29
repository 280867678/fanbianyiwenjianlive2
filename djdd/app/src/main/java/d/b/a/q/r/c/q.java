package d.b.a.q.r.c;

import a.b.a.g0;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import d.b.a.c;
import d.b.a.q.n;
import d.b.a.q.p.u;
import d.b.a.q.p.z.e;
import java.security.MessageDigest;

/* compiled from: DrawableTransformation.java */
/* loaded from: classes.dex */
public class q implements n<Drawable> {

    /* renamed from: a  reason: collision with root package name */
    private final n<Bitmap> f6981a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f6982b;

    public q(n<Bitmap> nVar, boolean z) {
        this.f6981a = nVar;
        this.f6982b = z;
    }

    public n<BitmapDrawable> a() {
        return this;
    }

    @Override // d.b.a.q.n
    @g0
    public u<Drawable> a(@g0 Context context, @g0 u<Drawable> uVar, int i2, int i3) {
        e d2 = c.b(context).d();
        Drawable drawable = uVar.get();
        u<Bitmap> a2 = p.a(d2, drawable, i2, i3);
        if (a2 != null) {
            u<Bitmap> a3 = this.f6981a.a(context, a2, i2, i3);
            if (!a3.equals(a2)) {
                return a(context, a3);
            }
            a3.a();
            return uVar;
        } else if (!this.f6982b) {
            return uVar;
        } else {
            throw new IllegalArgumentException("Unable to convert " + drawable + " to a Bitmap");
        }
    }

    @Override // d.b.a.q.h
    public boolean equals(Object obj) {
        if (obj instanceof q) {
            return this.f6981a.equals(((q) obj).f6981a);
        }
        return false;
    }

    @Override // d.b.a.q.h
    public int hashCode() {
        return this.f6981a.hashCode();
    }

    private u<Drawable> a(Context context, u<Bitmap> uVar) {
        return t.a(context.getResources(), uVar);
    }

    @Override // d.b.a.q.h
    public void a(@g0 MessageDigest messageDigest) {
        this.f6981a.a(messageDigest);
    }
}
