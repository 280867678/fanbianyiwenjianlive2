package d.b.a.q.r.c;

import a.b.a.g0;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import d.b.a.q.n;
import d.b.a.q.p.u;
import d.b.a.w.j;
import java.security.MessageDigest;

/* compiled from: BitmapDrawableTransformation.java */
@Deprecated
/* loaded from: classes.dex */
public class d implements n<BitmapDrawable> {

    /* renamed from: a  reason: collision with root package name */
    private final n<Drawable> f6940a;

    public d(n<Bitmap> nVar) {
        this.f6940a = (n) j.a(new q(nVar, false));
    }

    private static u<Drawable> b(u<BitmapDrawable> uVar) {
        return uVar;
    }

    @Override // d.b.a.q.n
    @g0
    public u<BitmapDrawable> a(@g0 Context context, @g0 u<BitmapDrawable> uVar, int i2, int i3) {
        return a(this.f6940a.a(context, b(uVar), i2, i3));
    }

    @Override // d.b.a.q.h
    public boolean equals(Object obj) {
        if (obj instanceof d) {
            return this.f6940a.equals(((d) obj).f6940a);
        }
        return false;
    }

    @Override // d.b.a.q.h
    public int hashCode() {
        return this.f6940a.hashCode();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static u<BitmapDrawable> a(u<Drawable> uVar) {
        if (uVar.get() instanceof BitmapDrawable) {
            return uVar;
        }
        throw new IllegalArgumentException("Wrapped transformation unexpectedly returned a non BitmapDrawable resource: " + uVar.get());
    }

    @Override // d.b.a.q.h
    public void a(@g0 MessageDigest messageDigest) {
        this.f6940a.a(messageDigest);
    }
}
