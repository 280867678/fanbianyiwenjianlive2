package master.flame.danmaku.danmaku.model.android;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import master.flame.danmaku.danmaku.model.AbstractC19894d;
import master.flame.danmaku.danmaku.model.AbstractC19911o;
import master.flame.danmaku.danmaku.model.android.C19878a;

/* renamed from: master.flame.danmaku.danmaku.model.android.b */
/* loaded from: classes.dex */
public abstract class AbstractC19880b {
    protected AbstractC19881a mProxy;

    /* renamed from: master.flame.danmaku.danmaku.model.android.b$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC19881a {
        /* renamed from: a */
        public abstract void m8983a(AbstractC19894d dVar);

        /* renamed from: a */
        public abstract void m8982a(AbstractC19894d dVar, boolean z);
    }

    public void clearCache(AbstractC19894d dVar) {
    }

    public abstract void clearCaches();

    public abstract void drawDanmaku(AbstractC19894d dVar, Canvas canvas, float f, float f2, boolean z, C19878a.C19879a aVar);

    public abstract void measure(AbstractC19894d dVar, TextPaint textPaint, boolean z);

    public void prepare(AbstractC19894d dVar, boolean z) {
        AbstractC19881a aVar = this.mProxy;
        if (aVar != null) {
            aVar.m8982a(dVar, z);
        }
    }

    public boolean drawCache(AbstractC19894d dVar, Canvas canvas, float f, float f2, Paint paint, TextPaint textPaint) {
        C19886g gVar;
        AbstractC19911o<?> d = dVar.m8910d();
        if (d == null || (gVar = (C19886g) d.mo8833b()) == null) {
            return false;
        }
        return gVar.m8949a(canvas, f, f2, paint);
    }

    public void setProxy(AbstractC19881a aVar) {
        this.mProxy = aVar;
    }

    public void releaseResource(AbstractC19894d dVar) {
        AbstractC19881a aVar = this.mProxy;
        if (aVar != null) {
            aVar.m8983a(dVar);
        }
    }
}
