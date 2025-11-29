package d.b.a.q.r.c;

import a.b.a.g0;
import a.b.a.h0;
import android.graphics.Bitmap;
import d.b.a.q.p.q;
import d.b.a.q.p.u;
import d.b.a.q.p.z.e;
import d.b.a.w.j;
import d.b.a.w.l;

/* compiled from: BitmapResource.java */
/* loaded from: classes.dex */
public class f implements u<Bitmap>, q {

    /* renamed from: a  reason: collision with root package name */
    private final Bitmap f6943a;

    /* renamed from: b  reason: collision with root package name */
    private final e f6944b;

    public f(@g0 Bitmap bitmap, @g0 e eVar) {
        this.f6943a = (Bitmap) j.a(bitmap, "Bitmap must not be null");
        this.f6944b = (e) j.a(eVar, "BitmapPool must not be null");
    }

    @h0
    public static f a(@h0 Bitmap bitmap, @g0 e eVar) {
        if (bitmap == null) {
            return null;
        }
        return new f(bitmap, eVar);
    }

    @Override // d.b.a.q.p.u
    public int b() {
        return l.a(this.f6943a);
    }

    @Override // d.b.a.q.p.u
    @g0
    public Class<Bitmap> c() {
        return Bitmap.class;
    }

    @Override // d.b.a.q.p.q
    public void initialize() {
        this.f6943a.prepareToDraw();
    }

    @Override // d.b.a.q.p.u
    public void a() {
        this.f6944b.a(this.f6943a);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // d.b.a.q.p.u
    @g0
    public Bitmap get() {
        return this.f6943a;
    }
}
