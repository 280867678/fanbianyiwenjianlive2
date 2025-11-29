package com.shuyu.gsyvideoplayer.utils;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.recyclerview.widget.RecyclerView;
import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes.dex */
public class AnimatedGifEncoder {
    public int colorDepth;
    public byte[] colorTab;
    public int height;
    public Bitmap image;
    public byte[] indexedPixels;
    public OutputStream out;
    public byte[] pixels;
    public int transIndex;
    public int width;

    /* renamed from: x */
    public int f3404x = 0;

    /* renamed from: y */
    public int f3405y = 0;
    public int transparent = -1;
    public int repeat = -1;
    public int delay = 0;
    public boolean started = false;
    public boolean[] usedEntry = new boolean[256];
    public int palSize = 7;
    public int dispose = -1;
    public boolean closeStream = false;
    public boolean firstFrame = true;
    public boolean sizeSet = false;
    public int sample = 10;

    public boolean addFrame(Bitmap bitmap) {
        if (bitmap == null || !this.started) {
            return false;
        }
        try {
            if (!this.sizeSet) {
                setSize(bitmap.getWidth(), bitmap.getHeight());
            }
            this.image = bitmap;
            getImagePixels();
            analyzePixels();
            if (this.firstFrame) {
                writeLSD();
                writePalette();
                if (this.repeat >= 0) {
                    writeNetscapeExt();
                }
            }
            writeGraphicCtrlExt();
            writeImageDesc();
            if (!this.firstFrame) {
                writePalette();
            }
            writePixels();
            this.firstFrame = false;
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    public void analyzePixels() {
        byte[] bArr = this.pixels;
        int length = bArr.length;
        int i = length / 3;
        this.indexedPixels = new byte[i];
        NeuQuant neuQuant = new NeuQuant(bArr, length, this.sample);
        this.colorTab = neuQuant.process();
        int i2 = 0;
        while (true) {
            byte[] bArr2 = this.colorTab;
            if (i2 >= bArr2.length) {
                break;
            }
            byte b = bArr2[i2];
            int i3 = i2 + 2;
            bArr2[i2] = bArr2[i3];
            bArr2[i3] = b;
            this.usedEntry[i2 / 3] = false;
            i2 += 3;
        }
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            byte[] bArr3 = this.pixels;
            int i6 = i4 + 1;
            int i7 = i6 + 1;
            i4 = i7 + 1;
            int map = neuQuant.map(bArr3[i4] & 255, bArr3[i6] & 255, bArr3[i7] & 255);
            this.usedEntry[map] = true;
            this.indexedPixels[i5] = (byte) map;
        }
        this.pixels = null;
        this.colorDepth = 8;
        this.palSize = 7;
        int i8 = this.transparent;
        if (i8 != -1) {
            this.transIndex = findClosest(i8);
        }
    }

    public int findClosest(int i) {
        byte[] bArr = this.colorTab;
        if (bArr == null) {
            return -1;
        }
        int i2 = (i >> 16) & NeuQuant.maxnetpos;
        int i3 = (i >> 8) & NeuQuant.maxnetpos;
        int i4 = 0;
        int i5 = (i >> 0) & NeuQuant.maxnetpos;
        int i6 = 16777216;
        int length = bArr.length;
        int i7 = 0;
        while (i4 < length) {
            byte[] bArr2 = this.colorTab;
            int i8 = i4 + 1;
            int i9 = i2 - (bArr2[i4] & 255);
            int i10 = i8 + 1;
            int i11 = i3 - (bArr2[i8] & 255);
            int i12 = i5 - (bArr2[i10] & 255);
            int i13 = (i12 * i12) + (i11 * i11) + (i9 * i9);
            int i14 = i10 / 3;
            if (this.usedEntry[i14] && i13 < i6) {
                i7 = i14;
                i6 = i13;
            }
            i4 = i10 + 1;
        }
        return i7;
    }

    public boolean finish() {
        boolean z;
        if (!this.started) {
            return false;
        }
        this.started = false;
        try {
            this.out.write(59);
            this.out.flush();
            if (this.closeStream) {
                this.out.close();
            }
            z = true;
        } catch (IOException unused) {
            z = false;
        }
        this.transIndex = 0;
        this.out = null;
        this.image = null;
        this.pixels = null;
        this.indexedPixels = null;
        this.colorTab = null;
        this.closeStream = false;
        this.firstFrame = true;
        return z;
    }

    public int[] getImageData(Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int[] iArr = new int[width * height];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        return iArr;
    }

    public void getImagePixels() {
        int width = this.image.getWidth();
        int height = this.image.getHeight();
        int i = this.width;
        if (!(width == i && height == this.height)) {
            Bitmap createBitmap = Bitmap.createBitmap(i, this.height, Bitmap.Config.RGB_565);
            new Canvas(createBitmap).drawBitmap(this.image, 0.0f, 0.0f, new Paint());
            this.image = createBitmap;
        }
        int[] imageData = getImageData(this.image);
        this.pixels = new byte[imageData.length * 3];
        for (int i2 = 0; i2 < imageData.length; i2++) {
            int i3 = imageData[i2];
            int i4 = i2 * 3;
            byte[] bArr = this.pixels;
            int i5 = i4 + 1;
            bArr[i4] = (byte) ((i3 >> 0) & NeuQuant.maxnetpos);
            bArr[i5] = (byte) ((i3 >> 8) & NeuQuant.maxnetpos);
            bArr[i5 + 1] = (byte) ((i3 >> 16) & NeuQuant.maxnetpos);
        }
    }

    public void setDelay(int i) {
        this.delay = i / 10;
    }

    public void setDispose(int i) {
        if (i >= 0) {
            this.dispose = i;
        }
    }

    public void setFrameRate(float f) {
        if (f != 0.0f) {
            this.delay = (int) (100.0f / f);
        }
    }

    public void setPosition(int i, int i2) {
        this.f3404x = i;
        this.f3405y = i2;
    }

    public void setQuality(int i) {
        if (i < 1) {
            i = 1;
        }
        this.sample = i;
    }

    public void setRepeat(int i) {
        if (i >= 0) {
            this.repeat = i;
        }
    }

    public void setSize(int i, int i2) {
        this.width = i;
        this.height = i2;
        if (i < 1) {
            this.width = 320;
        }
        if (i2 < 1) {
            this.height = 240;
        }
        this.sizeSet = true;
    }

    public void setTransparent(int i) {
        this.transparent = i;
    }

    public boolean start(OutputStream outputStream) {
        boolean z = false;
        if (outputStream == null) {
            return false;
        }
        z = true;
        this.closeStream = false;
        this.out = outputStream;
        try {
            writeString("GIF89a");
        } catch (IOException unused) {
        }
        this.started = z;
        return z;
    }

    public void writeGraphicCtrlExt() {
        int i;
        this.out.write(33);
        this.out.write(249);
        this.out.write(4);
        int i2 = 2;
        if (this.transparent == -1) {
            i = 0;
            i2 = 0;
        } else {
            i = 1;
        }
        int i3 = this.dispose;
        if (i3 >= 0) {
            i2 = i3 & 7;
        }
        this.out.write(i | (i2 << 2) | 0 | 0);
        writeShort(this.delay);
        this.out.write(this.transIndex);
        this.out.write(0);
    }

    public void writeImageDesc() {
        this.out.write(44);
        writeShort(this.f3404x);
        writeShort(this.f3405y);
        writeShort(this.width);
        writeShort(this.height);
        if (this.firstFrame) {
            this.out.write(0);
        } else {
            this.out.write(this.palSize | RecyclerView.AbstractC0155d0.FLAG_IGNORE);
        }
    }

    public void writeLSD() {
        writeShort(this.width);
        writeShort(this.height);
        this.out.write(this.palSize | 240);
        this.out.write(0);
        this.out.write(0);
    }

    public void writeNetscapeExt() {
        this.out.write(33);
        this.out.write(NeuQuant.maxnetpos);
        this.out.write(11);
        writeString("NETSCAPE2.0");
        this.out.write(3);
        this.out.write(1);
        writeShort(this.repeat);
        this.out.write(0);
    }

    public void writePalette() {
        OutputStream outputStream = this.out;
        byte[] bArr = this.colorTab;
        outputStream.write(bArr, 0, bArr.length);
        int length = 768 - this.colorTab.length;
        for (int i = 0; i < length; i++) {
            this.out.write(0);
        }
    }

    public void writePixels() {
        new LZWEncoder(this.width, this.height, this.indexedPixels, this.colorDepth).encode(this.out);
    }

    public void writeShort(int i) {
        this.out.write(i & NeuQuant.maxnetpos);
        this.out.write((i >> 8) & NeuQuant.maxnetpos);
    }

    public void writeString(String str) {
        for (int i = 0; i < str.length(); i++) {
            this.out.write((byte) str.charAt(i));
        }
    }
}
