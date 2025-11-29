package d.b.a.q.r.c;

import a.b.a.g0;
import android.graphics.drawable.BitmapDrawable;
import d.b.a.q.p.q;
import d.b.a.q.p.z.e;
import d.b.a.q.r.e.b;
import d.b.a.w.l;

/* compiled from: BitmapDrawableResource.java */
/* loaded from: classes.dex */
public class c extends b<BitmapDrawable> implements q {

    /* renamed from: b  reason: collision with root package name */
    private final e f6939b;

    public c(BitmapDrawable bitmapDrawable, e eVar) {
        super(bitmapDrawable);
        this.f6939b = eVar;
    }

    @Override // d.b.a.q.p.u
    public void a() {
        this.f6939b.a(((BitmapDrawable) this.f7021a).getBitmap());
    }

    @Override // d.b.a.q.p.u
    public int b() {
        return l.a(((BitmapDrawable) this.f7021a).getBitmap());
    }

    @Override // d.b.a.q.p.u
    @g0
    public Class<BitmapDrawable> c() {
        return BitmapDrawable.class;
    }

    @Override // d.b.a.q.r.e.b, d.b.a.q.p.q
    public void initialize() {
        ((BitmapDrawable) this.f7021a).getBitmap().prepareToDraw();
    }
}
