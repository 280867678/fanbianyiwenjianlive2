package e.a.a.d.b.s;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import e.a.a.d.b.d;
import e.a.a.d.b.o;
import e.a.a.d.b.s.a;

/* compiled from: BaseCacheStuffer.java */
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a  reason: collision with root package name */
    protected a f11270a;

    /* compiled from: BaseCacheStuffer.java */
    /* loaded from: classes.dex */
    public static abstract class a {
        public abstract void a(d dVar);

        public abstract void a(d dVar, boolean z);
    }

    public abstract void a();

    public void a(d dVar) {
    }

    public abstract void a(d dVar, Canvas canvas, float f2, float f3, boolean z, a.C0318a aVar);

    public abstract void a(d dVar, TextPaint textPaint, boolean z);

    public void a(d dVar, boolean z) {
        a aVar = this.f11270a;
        if (aVar != null) {
            aVar.a(dVar, z);
        }
    }

    public void b(d dVar) {
        a aVar = this.f11270a;
        if (aVar != null) {
            aVar.a(dVar);
        }
    }

    public boolean a(d dVar, Canvas canvas, float f2, float f3, Paint paint, TextPaint textPaint) {
        h hVar;
        o<?> d2 = dVar.d();
        if (d2 == null || (hVar = (h) d2.get()) == null) {
            return false;
        }
        return hVar.a(canvas, f2, f3, paint);
    }

    public void a(a aVar) {
        this.f11270a = aVar;
    }
}
