package p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.p375r;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.BaseDanmaku;
import p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.IDrawingCache;
import p067e.p304t.p305a.p316h.p328f.p352k.p368n.p369a.p370a.p371a.p373b.p374a.p375r.AndroidDisplayer;

/* renamed from: e.t.a.h.f.k.n.a.a.a.b.a.r.b */
/* loaded from: classes2.dex */
public abstract class BaseCacheStuffer {

    /* renamed from: a */
    public AbstractC5868a f19447a;

    /* compiled from: BaseCacheStuffer.java */
    /* renamed from: e.t.a.h.f.k.n.a.a.a.b.a.r.b$a */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC5868a {
        /* renamed from: a */
        public abstract void m2356a(BaseDanmaku dVar);

        /* renamed from: a */
        public abstract void m2355a(BaseDanmaku dVar, boolean z);
    }

    /* renamed from: a */
    public abstract void mo2308a();

    /* renamed from: a */
    public abstract void mo2303a(BaseDanmaku dVar, Canvas canvas, float f, float f2, boolean z, AndroidDisplayer.C5867a aVar);

    /* renamed from: a */
    public abstract void mo2302a(BaseDanmaku dVar, TextPaint textPaint, boolean z);

    /* renamed from: a */
    public void m2358a(BaseDanmaku dVar, boolean z) {
        AbstractC5868a aVar = this.f19447a;
        if (aVar != null) {
            aVar.m2355a(dVar, z);
        }
    }

    /* renamed from: a */
    public boolean m2359a(BaseDanmaku dVar, Canvas canvas, float f, float f2, Paint paint, TextPaint textPaint) {
        DrawingCacheHolder gVar;
        IDrawingCache<?> d = dVar.m2464d();
        if (d == null || (gVar = (DrawingCacheHolder) d.get()) == null) {
            return false;
        }
        return gVar.m2316a(canvas, f, f2, paint);
    }

    /* renamed from: a */
    public void m2357a(AbstractC5868a aVar) {
        this.f19447a = aVar;
    }

    /* renamed from: a */
    public void mo2304a(BaseDanmaku dVar) {
        AbstractC5868a aVar = this.f19447a;
        if (aVar != null) {
            aVar.m2356a(dVar);
        }
    }
}
