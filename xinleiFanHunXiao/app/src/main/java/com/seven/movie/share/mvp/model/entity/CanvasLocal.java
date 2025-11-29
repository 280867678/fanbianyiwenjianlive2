package com.seven.movie.share.mvp.model.entity;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextPaint;
import com.common.use.util.StringUtils;

/* loaded from: classes3.dex */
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
        String[] split;
        if (!StringUtils.isEmpty(this.coordinate) && (split = this.coordinate.split(",")) != null && split.length >= 2) {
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

    public void drawTxt(Canvas canvas, String str, String str2, int i) {
        drawMultiLineTxt(canvas, str, str2, i, 1);
    }

    public void drawMultiLineTxt(Canvas canvas, String str, String str2, int i, int i2) {
        int i3;
        int i4;
        if (!StringUtils.isEmpty(str) && i != 1) {
            int convertColor = convertColor(str2);
            TextPaint textPaint = new TextPaint();
            if (convertColor != 0) {
                textPaint.setColor(convertColor);
            }
            textPaint.setTextSize(i);
            textPaint.setStyle(Paint.Style.FILL_AND_STROKE);
            textPaint.setAntiAlias(true);
            textPaint.setFilterBitmap(true);
            Rect rect = new Rect();
            textPaint.getTextBounds(str, 0, str.length(), rect);
            int width = rect.width();
            int height = rect.height();
            if (this.x == -1) {
                this.x = (this.canvasWidth / 2) - (width / 2);
            }
            int i5 = this.lineWidth;
            if (i5 == 0) {
                i3 = this.x;
            } else {
                i3 = ((i5 - width) / 2) + this.x;
            }
            if (i2 == 1) {
                i4 = this.y + height;
            } else {
                i4 = (i2 * 7) + this.y + (height * i2);
            }
            canvas.drawText(str, i3, i4, textPaint);
            this.lineWidth = width;
        }
    }

    private int convertColor(String str) {
        try {
            return Color.parseColor(str);
        } catch (Exception unused) {
            return 0;
        }
    }
}
