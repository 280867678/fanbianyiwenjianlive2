package d.b.a.q.r.h;

import a.b.a.g0;
import a.b.a.h0;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import d.b.a.q.k;
import d.b.a.q.p.u;
import d.b.a.q.p.z.e;
import d.b.a.q.r.c.f;

/* compiled from: DrawableBytesTranscoder.java */
/* loaded from: classes.dex */
public final class c implements e<Drawable, byte[]> {

    /* renamed from: a  reason: collision with root package name */
    private final e f7079a;

    /* renamed from: b  reason: collision with root package name */
    private final e<Bitmap, byte[]> f7080b;

    /* renamed from: c  reason: collision with root package name */
    private final e<d.b.a.q.r.g.c, byte[]> f7081c;

    public c(@g0 e eVar, @g0 e<Bitmap, byte[]> eVar2, @g0 e<d.b.a.q.r.g.c, byte[]> eVar3) {
        this.f7079a = eVar;
        this.f7080b = eVar2;
        this.f7081c = eVar3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @g0
    private static u<d.b.a.q.r.g.c> a(@g0 u<Drawable> uVar) {
        return uVar;
    }

    @Override // d.b.a.q.r.h.e
    @h0
    public u<byte[]> a(@g0 u<Drawable> uVar, @g0 k kVar) {
        Drawable drawable = uVar.get();
        if (drawable instanceof BitmapDrawable) {
            return this.f7080b.a(f.a(((BitmapDrawable) drawable).getBitmap(), this.f7079a), kVar);
        }
        if (drawable instanceof d.b.a.q.r.g.c) {
            return this.f7081c.a(a(uVar), kVar);
        }
        return null;
    }
}
