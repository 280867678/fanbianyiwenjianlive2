package com.seven.movie.share.mvp.model.entity;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Paint.Style;
import android.graphics.Rect;
import android.text.TextPaint;
import com.common.use.util.StringUtils;

public class CanvasLocal {
    private int canvasHeight;
    private int canvasWidth;
    private String coordinate;
    private int lineWidth;
    public int x;
    public int y;

    public CanvasLocal(String str) {
        this.coordinate = str;
        parseCoordinate();
    }

    public CanvasLocal(String str, int i, int i2) {
        this.coordinate = str;
        this.canvasWidth = i;
        this.canvasHeight = i2;
        parseCoordinate();
    }

    private void parseCoordinate() {
        if (!StringUtils.isEmpty(this.coordinate)) {
            String[] split = this.coordinate.split(",");
            if (split != null) {
                if (split.length >= 2) {
                    try {
                        this.x = Integer.valueOf(split[0]).intValue();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    try {
                        this.y = Integer.valueOf(split[1]).intValue();
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
            }
        }
    }

    public void drawTxt(Canvas canvas, String str, String str2, int i) {
        drawMultiLineTxt(canvas, str, str2, i, 1);
    }

    public void drawMultiLineTxt(Canvas canvas, String str, String str2, int i, int i2) {
        if (!StringUtils.isEmpty(str) && i != 1) {
            str2 = convertColor(str2);
            Paint textPaint = new TextPaint();
            if (str2 != null) {
                textPaint.setColor(str2);
            }
            textPaint.setTextSize((float) i);
            textPaint.setStyle(Style.FILL_AND_STROKE);
            textPaint.setAntiAlias(true);
            textPaint.setFilterBitmap(true);
            str2 = new Rect();
            textPaint.getTextBounds(str, 0, str.length(), str2);
            i = str2.width();
            str2 = str2.height();
            if (this.x == -1) {
                this.x = (this.canvasWidth / 2) - (i / 2);
            }
            int i3 = this.lineWidth;
            if (i3 == 0) {
                i3 = this.x;
            } else {
                i3 = ((i3 - i) / 2) + this.x;
            }
            if (i2 == 1) {
                i2 = this.y + str2;
            } else {
                i2 = (i2 * 7) + (this.y + (str2 * i2));
            }
            canvas.drawText(str, (float) i3, (float) i2, textPaint);
            this.lineWidth = i;
        }
    }

    private int convertColor(java.lang.String r1) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = this;
        r1 = android.graphics.Color.parseColor(r1);	 Catch:{ Exception -> 0x0005 }
        return r1;
    L_0x0005:
        r1 = 0;
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.share.mvp.model.entity.CanvasLocal.convertColor(java.lang.String):int");
    }
}
