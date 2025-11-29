package master.flame.danmaku.danmaku.model.android;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import java.lang.ref.SoftReference;
import master.flame.danmaku.danmaku.model.AbstractC19894d;

/* renamed from: master.flame.danmaku.danmaku.model.android.j */
/* loaded from: classes.dex */
public class C19889j extends C19888i {
    @Override // master.flame.danmaku.danmaku.model.android.C19888i, master.flame.danmaku.danmaku.model.android.AbstractC19880b
    public void measure(AbstractC19894d dVar, TextPaint textPaint, boolean z) {
        CharSequence charSequence;
        if (!(dVar.f60886m instanceof Spanned) || (charSequence = dVar.f60886m) == null) {
            super.measure(dVar, textPaint, z);
            return;
        }
        StaticLayout staticLayout = new StaticLayout(charSequence, textPaint, (int) Math.ceil(StaticLayout.getDesiredWidth(dVar.f60886m, textPaint)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
        dVar.f60899z = staticLayout.getWidth();
        dVar.f60862A = staticLayout.getHeight();
        dVar.f60888o = new SoftReference(staticLayout);
    }

    @Override // master.flame.danmaku.danmaku.model.android.C19888i
    /* renamed from: a */
    public void mo8937a(AbstractC19894d dVar, String str, Canvas canvas, float f, float f2, Paint paint) {
        if (dVar.f60888o == null) {
            super.mo8937a(dVar, str, canvas, f, f2, paint);
        }
    }

    @Override // master.flame.danmaku.danmaku.model.android.C19888i
    /* renamed from: a */
    public void mo8936a(AbstractC19894d dVar, String str, Canvas canvas, float f, float f2, TextPaint textPaint, boolean z) {
        if (dVar.f60888o == null) {
            super.mo8936a(dVar, str, canvas, f, f2, textPaint, z);
            return;
        }
        StaticLayout staticLayout = (StaticLayout) ((SoftReference) dVar.f60888o).get();
        boolean z2 = true;
        boolean z3 = (dVar.f60880S & 1) != 0;
        boolean z4 = (dVar.f60880S & 2) != 0;
        if (z4 || staticLayout == null) {
            if (z4) {
                dVar.f60880S &= -3;
            }
            CharSequence charSequence = dVar.f60886m;
            if (charSequence != null) {
                if (z3) {
                    staticLayout = new StaticLayout(charSequence, textPaint, (int) Math.ceil(StaticLayout.getDesiredWidth(dVar.f60886m, textPaint)), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
                    dVar.f60899z = staticLayout.getWidth();
                    dVar.f60862A = staticLayout.getHeight();
                    dVar.f60880S &= -2;
                } else {
                    staticLayout = new StaticLayout(charSequence, textPaint, (int) dVar.f60899z, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
                }
                dVar.f60888o = new SoftReference(staticLayout);
            } else {
                return;
            }
        }
        if (f == 0.0f || f2 == 0.0f) {
            z2 = false;
        } else {
            canvas.save();
            canvas.translate(f, f2 + textPaint.ascent());
        }
        staticLayout.draw(canvas);
        if (z2) {
            canvas.restore();
        }
    }

    @Override // master.flame.danmaku.danmaku.model.android.C19888i, master.flame.danmaku.danmaku.model.android.AbstractC19880b
    public void clearCaches() {
        super.clearCaches();
        System.gc();
    }

    @Override // master.flame.danmaku.danmaku.model.android.AbstractC19880b
    public void clearCache(AbstractC19894d dVar) {
        super.clearCache(dVar);
        if (dVar.f60888o instanceof SoftReference) {
            ((SoftReference) dVar.f60888o).clear();
        }
    }

    @Override // master.flame.danmaku.danmaku.model.android.AbstractC19880b
    public void releaseResource(AbstractC19894d dVar) {
        clearCache(dVar);
        super.releaseResource(dVar);
    }
}
