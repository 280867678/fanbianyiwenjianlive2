package com.slzhibo.library.ui.view.widget.luban;

import android.graphics.Bitmap;
import android.graphics.Bitmap.CompressFormat;
import android.graphics.BitmapFactory;
import android.graphics.BitmapFactory.Options;
import android.graphics.Matrix;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import org.apache.commons.compress.archivers.tar.TarConstants;

class Engine {
    private boolean focusAlpha;
    private int srcHeight;
    private InputStreamProvider srcImg;
    private int srcWidth;
    private File tagImg;

    Engine(InputStreamProvider inputStreamProvider, File file, boolean z) throws IOException {
        this.tagImg = file;
        this.srcImg = inputStreamProvider;
        this.focusAlpha = z;
        file = new Options();
        file.inJustDecodeBounds = true;
        file.inSampleSize = 1;
        BitmapFactory.decodeStream(inputStreamProvider.open(), false, file);
        this.srcWidth = file.outWidth;
        this.srcHeight = file.outHeight;
    }

    private int computeSize() {
        int i = this.srcWidth;
        if (i % 2 == 1) {
            i++;
        }
        this.srcWidth = i;
        i = this.srcHeight;
        if (i % 2 == 1) {
            i++;
        }
        this.srcHeight = i;
        i = Math.max(this.srcWidth, this.srcHeight);
        float min = ((float) Math.min(this.srcWidth, this.srcHeight)) / ((float) i);
        if (min > 1.0f || ((double) min) <= 0.5625d) {
            double d = (double) min;
            if (d > 0.5625d || d <= 0.5d) {
                double d2 = (double) i;
                Double.isNaN(d);
                double d3 = 1280.0d / d;
                Double.isNaN(d2);
                return (int) Math.ceil(d2 / d3);
            }
            i /= 1280;
            if (i == 0) {
                i = 1;
            }
            return i;
        } else if (i < 1664) {
            return 1;
        } else {
            if (i < 4990) {
                return 2;
            }
            if (i > 4990 && i < TarConstants.DEFAULT_BLKSIZE) {
                return 4;
            }
            i /= 1280;
            if (i == 0) {
                i = 1;
            }
            return i;
        }
    }

    private Bitmap rotatingImage(Bitmap bitmap, int i) {
        Matrix matrix = new Matrix();
        matrix.postRotate((float) i);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    File compress() throws IOException {
        Options options = new Options();
        options.inSampleSize = computeSize();
        Bitmap decodeStream = BitmapFactory.decodeStream(this.srcImg.open(), null, options);
        OutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (Checker.SINGLE.isJPG(this.srcImg.open())) {
            decodeStream = rotatingImage(decodeStream, Checker.SINGLE.getOrientation(this.srcImg.open()));
        }
        decodeStream.compress(this.focusAlpha ? CompressFormat.PNG : CompressFormat.JPEG, 60, byteArrayOutputStream);
        decodeStream.recycle();
        FileOutputStream fileOutputStream = new FileOutputStream(this.tagImg);
        fileOutputStream.write(byteArrayOutputStream.toByteArray());
        fileOutputStream.flush();
        fileOutputStream.close();
        byteArrayOutputStream.close();
        return this.tagImg;
    }
}
