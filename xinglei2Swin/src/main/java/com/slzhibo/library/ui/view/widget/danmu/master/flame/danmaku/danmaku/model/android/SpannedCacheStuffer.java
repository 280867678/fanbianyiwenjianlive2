package com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout.Alignment;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku;
import java.lang.ref.SoftReference;

public class SpannedCacheStuffer extends SimpleTextCacheStuffer {
    public void measure(BaseDanmaku baseDanmaku, TextPaint textPaint, boolean z) {
        CharSequence charSequence = baseDanmaku.text;
        if (!(charSequence instanceof Spanned) || charSequence == null) {
            super.measure(baseDanmaku, textPaint, z);
            return;
        }
        StaticLayout staticLayout = new StaticLayout(charSequence, textPaint, (int) Math.ceil((double) StaticLayout.getDesiredWidth(charSequence, textPaint)), Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
        baseDanmaku.paintWidth = (float) staticLayout.getWidth();
        baseDanmaku.paintHeight = (float) staticLayout.getHeight();
        baseDanmaku.obj = new SoftReference(staticLayout);
    }

    public void drawStroke(BaseDanmaku baseDanmaku, String str, Canvas canvas, float f, float f2, Paint paint) {
        if (baseDanmaku.obj == null) {
            super.drawStroke(baseDanmaku, str, canvas, f, f2, paint);
        }
    }

    public void drawText(BaseDanmaku baseDanmaku, String str, Canvas canvas, float f, float f2, TextPaint textPaint, boolean z) {
        BaseDanmaku baseDanmaku2 = baseDanmaku;
        Canvas canvas2 = canvas;
        float f3 = f;
        Object obj = baseDanmaku2.obj;
        if (obj == null) {
            super.drawText(baseDanmaku, str, canvas, f, f2, textPaint, z);
            return;
        }
        StaticLayout staticLayout = (StaticLayout) ((SoftReference) obj).get();
        int i = 1;
        Object obj2 = (baseDanmaku2.requestFlags & 1) != 0 ? 1 : null;
        Object obj3 = (baseDanmaku2.requestFlags & 2) != 0 ? 1 : null;
        if (obj3 == null) {
            if (staticLayout != null) {
                TextPaint textPaint2 = textPaint;
                if (f3 != 0.0f || f2 == 0.0f) {
                    i = 0;
                } else {
                    canvas.save();
                    canvas2.translate(f3, f2 + textPaint.ascent());
                }
                staticLayout.draw(canvas2);
                if (i != 0) {
                    canvas.restore();
                }
            }
        }
        if (obj3 != null) {
            baseDanmaku2.requestFlags &= -3;
        }
        CharSequence charSequence = baseDanmaku2.text;
        if (charSequence != null) {
            StaticLayout staticLayout2;
            if (obj2 != null) {
                staticLayout2 = new StaticLayout(charSequence, textPaint, (int) Math.ceil((double) StaticLayout.getDesiredWidth(charSequence, textPaint)), Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
                baseDanmaku2.paintWidth = (float) staticLayout2.getWidth();
                baseDanmaku2.paintHeight = (float) staticLayout2.getHeight();
                baseDanmaku2.requestFlags &= -2;
            } else {
                textPaint2 = textPaint;
                staticLayout2 = new StaticLayout(charSequence, textPaint, (int) baseDanmaku2.paintWidth, Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            }
            baseDanmaku2.obj = new SoftReference(staticLayout);
            if (f3 != 0.0f) {
            }
            i = 0;
            staticLayout.draw(canvas2);
            if (i != 0) {
                canvas.restore();
            }
        }
    }

    public void clearCaches() {
        super.clearCaches();
        System.gc();
    }

    public void clearCache(BaseDanmaku baseDanmaku) {
        super.clearCache(baseDanmaku);
        baseDanmaku = baseDanmaku.obj;
        if (baseDanmaku instanceof SoftReference) {
            ((SoftReference) baseDanmaku).clear();
        }
    }

    public void releaseResource(BaseDanmaku baseDanmaku) {
        clearCache(baseDanmaku);
        super.releaseResource(baseDanmaku);
    }
}
