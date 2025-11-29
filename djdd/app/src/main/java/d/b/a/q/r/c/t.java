package d.b.a.q.r.c;

import a.b.a.g0;
import a.b.a.h0;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import d.b.a.c;
import d.b.a.q.p.q;
import d.b.a.q.p.u;
import d.b.a.q.p.z.e;
import d.b.a.w.j;

/* compiled from: LazyBitmapDrawableResource.java */
/* loaded from: classes.dex */
public final class t implements u<BitmapDrawable>, q {

    /* renamed from: a  reason: collision with root package name */
    private final Resources f6992a;

    /* renamed from: b  reason: collision with root package name */
    private final u<Bitmap> f6993b;

    private t(@g0 Resources resources, @g0 u<Bitmap> uVar) {
        this.f6992a = (Resources) j.a(resources);
        this.f6993b = (u) j.a(uVar);
    }

    @Deprecated
    public static t a(Context context, Bitmap bitmap) {
        return (t) a(context.getResources(), f.a(bitmap, c.b(context).d()));
    }

    @Override // d.b.a.q.p.u
    public int b() {
        return this.f6993b.b();
    }

    @Override // d.b.a.q.p.u
    @g0
    public Class<BitmapDrawable> c() {
        return BitmapDrawable.class;
    }

    @Override // d.b.a.q.p.q
    public void initialize() {
        u<Bitmap> uVar = this.f6993b;
        if (uVar instanceof q) {
            ((q) uVar).initialize();
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // d.b.a.q.p.u
    @g0
    public BitmapDrawable get() {
        return new BitmapDrawable(this.f6992a, this.f6993b.get());
    }

    @Deprecated
    public static t a(Resources resources, e eVar, Bitmap bitmap) {
        return (t) a(resources, f.a(bitmap, eVar));
    }

    @h0
    public static u<BitmapDrawable> a(@g0 Resources resources, @h0 u<Bitmap> uVar) {
        if (uVar == null) {
            return null;
        }
        return new t(resources, uVar);
    }

    @Override // d.b.a.q.p.u
    public void a() {
        this.f6993b.a();
    }
}
