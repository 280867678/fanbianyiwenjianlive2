package e.t.a.h.f.k.n.a.a.a.b.a.r;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import e.t.a.h.f.k.n.a.a.a.b.a.d;
import e.t.a.h.f.k.n.a.a.a.b.a.n;
import e.t.a.h.f.k.n.a.a.a.b.a.r.a;

/* compiled from: BaseCacheStuffer.java */
/* loaded from: classes2.dex */
public abstract class b {

    /* renamed from: a  reason: collision with root package name */
    public a f13404a;

    /* compiled from: BaseCacheStuffer.java */
    /* loaded from: classes2.dex */
    public static abstract class a {
        public abstract void a(d dVar);

        public abstract void a(d dVar, boolean z);
    }

    public abstract void a();

    public abstract void a(d dVar, Canvas canvas, float f2, float f3, boolean z, a.C0148a aVar);

    public abstract void a(d dVar, TextPaint textPaint, boolean z);

    public void a(d dVar, boolean z) {
        a aVar = this.f13404a;
        if (aVar != null) {
            aVar.a(dVar, z);
        }
    }

    public boolean a(d dVar, Canvas canvas, float f2, float f3, Paint paint, TextPaint textPaint) {
        g gVar;
        n<?> d2 = dVar.d();
        if (d2 == null || (gVar = (g) d2.get()) == null) {
            return false;
        }
        return gVar.a(canvas, f2, f3, paint);
    }

    public void a(a aVar) {
        this.f13404a = aVar;
    }

    public void a(d dVar) {
        a aVar = this.f13404a;
        if (aVar != null) {
            aVar.a(dVar);
        }
    }
}
