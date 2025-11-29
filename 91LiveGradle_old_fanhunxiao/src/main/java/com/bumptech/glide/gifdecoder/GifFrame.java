package com.bumptech.glide.gifdecoder;

import android.support.annotation.ColorInt;

/* access modifiers changed from: package-private */
public class GifFrame {
    static final int DISPOSAL_BACKGROUND = 2;
    static final int DISPOSAL_NONE = 1;
    static final int DISPOSAL_PREVIOUS = 3;
    static final int DISPOSAL_UNSPECIFIED = 0;
    int bufferFrameStart;
    int delay;
    int dispose;

    /* renamed from: ih */
    int f1219ih;
    boolean interlace;

    /* renamed from: iw */
    int f1220iw;

    /* renamed from: ix */
    int f1221ix;

    /* renamed from: iy */
    int f1222iy;
    @ColorInt
    int[] lct;
    int transIndex;
    boolean transparency;

    GifFrame() {
    }
}
