package com.ffmpeg.util.tools;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import com.common.use.util.FileUtils;
import com.common.use.util.ImageUtils;
import java.io.File;

/* loaded from: classes6.dex */
public class CreateImg {
    public static final String WATER_MARK_BOTTOM_LOGO_FILE_NAME = "water_mark_bottom_logo.png";
    public static final String WATER_MARK_LOGO_FILE_NAME = "water_mark_logo.png";
    public static final String WATER_MARK_TAIL_LEADER_FILE_NAME = "water_mark_tail_leader.png";
    private int height;
    private String rootPath;
    private String text;
    private Bitmap textBitmap;
    private String waterMarkTailLeaderPath;
    private int width;

    public CreateImg(String str, String str2) {
        this.rootPath = str;
        this.text = str2;
    }

    private void calImgSize() {
        int[] size;
        if (FileUtils.isFileExists(this.waterMarkTailLeaderPath) && (size = ImageUtils.getSize(this.waterMarkTailLeaderPath)) != null && size.length >= 2) {
            this.width = size[0];
            this.height = size[1];
        }
    }

    private Bitmap textAsBitmap(String str, float f) {
        TextPaint textPaint = new TextPaint();
        textPaint.setColor(-1);
        textPaint.setTextSize(f);
        textPaint.setStyle(Paint.Style.FILL_AND_STROKE);
        textPaint.setAntiAlias(true);
        textPaint.setFilterBitmap(true);
        Rect rect = new Rect();
        textPaint.getTextBounds(str, 0, str.length(), rect);
        rect.height();
        StaticLayout staticLayout = new StaticLayout(str, textPaint, rect.width() + 5, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, true);
        Bitmap createBitmap = Bitmap.createBitmap(staticLayout.getWidth(), staticLayout.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.drawColor(0);
        staticLayout.draw(canvas);
        return createBitmap;
    }

    public void createCodeBitmap(float f, boolean z) {
        StringBuilder sb;
        String str;
        if (!FileUtils.isFileExists(this.rootPath)) {
            FileUtils.createOrExistsDir(this.rootPath);
        }
        if (z) {
            sb = new StringBuilder();
            sb.append(this.rootPath);
            sb.append(File.separator);
            str = WATER_MARK_BOTTOM_LOGO_FILE_NAME;
        } else {
            sb = new StringBuilder();
            sb.append(this.rootPath);
            sb.append(File.separator);
            str = WATER_MARK_TAIL_LEADER_FILE_NAME;
        }
        sb.append(str);
        this.waterMarkTailLeaderPath = sb.toString();
        Bitmap textAsBitmap = textAsBitmap(this.text, f);
        this.textBitmap = textAsBitmap;
        ImageUtils.save(textAsBitmap, this.waterMarkTailLeaderPath, Bitmap.CompressFormat.PNG);
        calImgSize();
    }

    public int getHeight() {
        return this.height;
    }

    public String getWaterMarkTailLeaderPath() {
        return this.waterMarkTailLeaderPath;
    }

    public int getWidth() {
        return this.width;
    }

    public Bitmap mergeBitmap(Bitmap bitmap, Bitmap bitmap2) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int width2 = bitmap2.getWidth();
        int height2 = bitmap2.getHeight();
        int i = width > width2 ? width : width2;
        Bitmap createBitmap = Bitmap.createBitmap(i, height2 + height + 10, bitmap.getConfig());
        Canvas canvas = new Canvas(createBitmap);
        canvas.drawBitmap(bitmap, (i - width) / 2, 0.0f, (Paint) null);
        canvas.drawBitmap(bitmap2, (i - width2) / 2, height + 5, (Paint) null);
        return createBitmap;
    }
}
