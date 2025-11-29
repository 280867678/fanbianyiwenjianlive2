package com.umeng.social.tool;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;

/* loaded from: classes5.dex */
public class ComposeTool {

    /* renamed from: a */
    public static ComposeDirection f50648a = ComposeDirection.CUSTOM;

    /* renamed from: b */
    public static int f50649b = -16777216;

    /* renamed from: c */
    public static int f50650c = 18;

    /* renamed from: d */
    public static int f50651d = -1;

    /* renamed from: e */
    public static Typeface f50652e = Typeface.DEFAULT;

    /* loaded from: classes5.dex */
    public enum ComposeDirection {
        UP,
        DOWN,
        LEFT,
        RIGHT,
        LEFTUP,
        LEFTDOWN,
        RIGHTUP,
        RIGHTDOWN,
        CUSTOM
    }

    /* renamed from: a */
    public static Bitmap m23409a(Bitmap bitmap, Bitmap bitmap2, boolean z, int i) {
        if (bitmap == null || bitmap2 == null) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int width2 = bitmap2.getWidth();
        int height2 = bitmap2.getHeight();
        Bitmap createBitmap = Bitmap.createBitmap(z ? Math.max(width, width2) : width2 + width + i, z ? height2 + height + i : Math.max(height, height2), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        if (z) {
            canvas.drawBitmap(bitmap2, 0.0f, height + i, (Paint) null);
        } else {
            canvas.drawBitmap(bitmap2, width + i, 0.0f, (Paint) null);
        }
        canvas.save(31);
        canvas.restore();
        return createBitmap;
    }

    /* renamed from: a */
    public static Bitmap m23410a(Bitmap bitmap, Bitmap bitmap2, int i, int i2) {
        if (bitmap == null) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int width2 = bitmap2.getWidth();
        int height2 = bitmap2.getHeight();
        int i3 = (width / 2) - (width2 / 2);
        int i4 = (height / 2) - (height2 / 2);
        Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        if (f50648a == ComposeDirection.CUSTOM) {
            canvas.drawBitmap(bitmap2, i, i2, (Paint) null);
        } else if (f50648a == ComposeDirection.UP) {
            canvas.drawBitmap(bitmap2, i3, 0.0f, (Paint) null);
        } else if (f50648a == ComposeDirection.DOWN) {
            canvas.drawBitmap(bitmap2, i3, height - height2, (Paint) null);
        } else if (f50648a == ComposeDirection.LEFT) {
            canvas.drawBitmap(bitmap2, 0.0f, i4, (Paint) null);
        } else if (f50648a == ComposeDirection.RIGHT) {
            canvas.drawBitmap(bitmap2, width - width2, i4, (Paint) null);
        } else if (f50648a == ComposeDirection.LEFTUP) {
            canvas.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
        } else if (f50648a == ComposeDirection.LEFTDOWN) {
            canvas.drawBitmap(bitmap2, 0.0f, height - height2, (Paint) null);
        } else if (f50648a == ComposeDirection.RIGHTUP) {
            canvas.drawBitmap(bitmap2, width - width2, 0.0f, (Paint) null);
        } else if (f50648a == ComposeDirection.RIGHTDOWN) {
            canvas.drawBitmap(bitmap2, width - width2, height - height2, (Paint) null);
        }
        canvas.save(31);
        canvas.restore();
        return createBitmap;
    }

    /* renamed from: a */
    public static Bitmap m23408a(String str, Bitmap bitmap, int i, int i2) {
        Bitmap.Config config = bitmap.getConfig();
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        TextPaint textPaint = new TextPaint(1);
        textPaint.setColor(f50649b);
        textPaint.setTextSize(f50650c);
        textPaint.setDither(true);
        textPaint.setFilterBitmap(true);
        textPaint.setTypeface(f50652e);
        StaticLayout staticLayout = new StaticLayout(str, textPaint, width, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
        textPaint.getTextBounds(str, 0, str.length(), new Rect());
        Bitmap copy = bitmap.copy(config, true);
        Bitmap createBitmap = Bitmap.createBitmap(width + (i * 2), height + staticLayout.getHeight() + (i2 * 4), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.drawColor(f50651d);
        float f = i;
        canvas.drawBitmap(copy, f, staticLayout.getHeight() + (i2 * 3), (Paint) null);
        canvas.translate(f, i2);
        staticLayout.draw(canvas);
        canvas.save(31);
        canvas.restore();
        return createBitmap;
    }
}
