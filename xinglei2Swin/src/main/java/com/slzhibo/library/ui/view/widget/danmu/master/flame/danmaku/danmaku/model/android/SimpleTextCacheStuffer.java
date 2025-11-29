package com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.SpecialDanmaku;
import com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.AndroidDisplayer.DisplayerConfig;
import java.util.HashMap;
import java.util.Map;

public class SimpleTextCacheStuffer extends BaseCacheStuffer {
    private static final Map<Float, Float> sTextHeightCache = new HashMap();

    protected void drawBackground(BaseDanmaku baseDanmaku, Canvas canvas, float f, float f2) {
    }

    protected Float getCacheHeight(BaseDanmaku baseDanmaku, Paint paint) {
        baseDanmaku = Float.valueOf(paint.getTextSize());
        Float f = (Float) sTextHeightCache.get(baseDanmaku);
        if (f != null) {
            return f;
        }
        paint = paint.getFontMetrics();
        f = Float.valueOf((paint.descent - paint.ascent) + paint.leading);
        sTextHeightCache.put(baseDanmaku, f);
        return f;
    }

    public void measure(BaseDanmaku baseDanmaku, TextPaint textPaint, boolean z) {
        z = false;
        Float valueOf = Float.valueOf(0.0f);
        if (baseDanmaku.lines == null) {
            CharSequence charSequence = baseDanmaku.text;
            if (charSequence != null) {
                z = textPaint.measureText(charSequence.toString());
                valueOf = getCacheHeight(baseDanmaku, textPaint);
            }
            baseDanmaku.paintWidth = z;
            baseDanmaku.paintHeight = valueOf.floatValue();
            return;
        }
        valueOf = getCacheHeight(baseDanmaku, textPaint);
        for (String str : baseDanmaku.lines) {
            if (str.length() > 0) {
                z = Math.max(textPaint.measureText(str), z);
            }
        }
        baseDanmaku.paintWidth = z;
        baseDanmaku.paintHeight = ((float) baseDanmaku.lines.length) * valueOf.floatValue();
    }

    protected void drawStroke(BaseDanmaku baseDanmaku, String str, Canvas canvas, float f, float f2, Paint paint) {
        if (str != null) {
            canvas.drawText(str, f, f2, paint);
        } else {
            canvas.drawText(baseDanmaku.text.toString(), f, f2, paint);
        }
    }

    protected void drawText(BaseDanmaku baseDanmaku, String str, Canvas canvas, float f, float f2, TextPaint textPaint, boolean z) {
        if (z && (baseDanmaku instanceof SpecialDanmaku)) {
            textPaint.setAlpha(true);
        }
        if (str != null) {
            canvas.drawText(str, f, f2, textPaint);
        } else {
            canvas.drawText(baseDanmaku.text.toString(), f, f2, textPaint);
        }
    }

    public void clearCaches() {
        sTextHeightCache.clear();
    }

    public void drawDanmaku(BaseDanmaku baseDanmaku, Canvas canvas, float f, float f2, boolean z, DisplayerConfig displayerConfig) {
        float f3;
        BaseDanmaku baseDanmaku2 = baseDanmaku;
        boolean z2 = z;
        DisplayerConfig displayerConfig2 = displayerConfig;
        int i = baseDanmaku2.padding;
        float f4 = f + ((float) i);
        float f5 = f2 + ((float) i);
        if (baseDanmaku2.borderColor != 0) {
            f4 += 4.0f;
            f5 += 4.0f;
        }
        float f6 = f5;
        float f7 = f4;
        displayerConfig2.definePaintParams(z2);
        Paint paint = displayerConfig2.getPaint(baseDanmaku2, z2);
        drawBackground(baseDanmaku, canvas, f, f2);
        String[] strArr = baseDanmaku2.lines;
        boolean z3 = true;
        boolean z4 = false;
        float f8;
        if (strArr == null) {
            if (displayerConfig2.hasStroke(baseDanmaku2)) {
                displayerConfig2.applyPaintConfig(baseDanmaku2, paint, true);
                f5 = f6 - paint.ascent();
                if (displayerConfig2.HAS_PROJECTION) {
                    f8 = f5 + displayerConfig2.sProjectionOffsetY;
                    f3 = displayerConfig2.sProjectionOffsetX + f7;
                } else {
                    f8 = f5;
                    f3 = f7;
                }
                drawStroke(baseDanmaku, null, canvas, f3, f8, paint);
            }
            displayerConfig2.applyPaintConfig(baseDanmaku2, paint, false);
            drawText(baseDanmaku, null, canvas, f7, f6 - paint.ascent(), paint, z);
        } else if (strArr.length == 1) {
            if (displayerConfig2.hasStroke(baseDanmaku2)) {
                displayerConfig2.applyPaintConfig(baseDanmaku2, paint, true);
                f5 = f6 - paint.ascent();
                if (displayerConfig2.HAS_PROJECTION) {
                    f8 = f5 + displayerConfig2.sProjectionOffsetY;
                    f3 = displayerConfig2.sProjectionOffsetX + f7;
                } else {
                    f8 = f5;
                    f3 = f7;
                }
                drawStroke(baseDanmaku, strArr[0], canvas, f3, f8, paint);
            }
            displayerConfig2.applyPaintConfig(baseDanmaku2, paint, false);
            drawText(baseDanmaku, strArr[0], canvas, f7, f6 - paint.ascent(), paint, z);
        } else {
            float length = (baseDanmaku2.paintHeight - ((float) (baseDanmaku2.padding * 2))) / ((float) strArr.length);
            int i2 = 0;
            while (i2 < strArr.length) {
                int i3;
                if (strArr[i2] != null) {
                    if (strArr[i2].length() != 0) {
                        if (displayerConfig2.hasStroke(baseDanmaku2)) {
                            displayerConfig2.applyPaintConfig(baseDanmaku2, paint, z3);
                            f5 = ((((float) i2) * length) + f6) - paint.ascent();
                            if (displayerConfig2.HAS_PROJECTION) {
                                f8 = f5 + displayerConfig2.sProjectionOffsetY;
                                f3 = displayerConfig2.sProjectionOffsetX + f7;
                            } else {
                                f8 = f5;
                                f3 = f7;
                            }
                            i3 = i2;
                            drawStroke(baseDanmaku, strArr[i2], canvas, f3, f8, paint);
                        } else {
                            i3 = i2;
                        }
                        displayerConfig2.applyPaintConfig(baseDanmaku2, paint, z4);
                        drawText(baseDanmaku, strArr[i3], canvas, f7, ((((float) i3) * length) + f6) - paint.ascent(), paint, z);
                        i2 = i3 + 1;
                        z2 = z;
                        z4 = false;
                        z3 = true;
                    }
                }
                i3 = i2;
                i2 = i3 + 1;
                z2 = z;
                z4 = false;
                z3 = true;
            }
        }
        if (baseDanmaku2.underlineColor != 0) {
            f3 = (f2 + baseDanmaku2.paintHeight) - ((float) displayerConfig2.UNDERLINE_HEIGHT);
            float f9 = f + baseDanmaku2.paintWidth;
            canvas.drawLine(f, f3, f9, f3, displayerConfig2.getUnderlinePaint(baseDanmaku2));
        }
        if (baseDanmaku2.borderColor != 0) {
            f9 = f + baseDanmaku2.paintWidth;
            f3 = f2 + baseDanmaku2.paintHeight;
            canvas.drawRect(f, f2, f9, f3, displayerConfig2.getBorderPaint(baseDanmaku2));
        }
    }
}
