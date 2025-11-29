package com.bumptech.glide.gifdecoder;

import androidx.annotation.ColorInt;

/* loaded from: classes7.dex */
class GifFrame {
    static final int DISPOSAL_BACKGROUND = 2;
    static final int DISPOSAL_NONE = 1;
    static final int DISPOSAL_PREVIOUS = 3;
    static final int DISPOSAL_UNSPECIFIED = 0;
    int bufferFrameStart;
    int delay;
    int dispose;

    /* renamed from: ih */
    int f895ih;
    boolean interlace;

    /* renamed from: iw */
    int f896iw;

    /* renamed from: ix */
    int f897ix;

    /* renamed from: iy */
    int f898iy;
    @ColorInt
    int[] lct;
    int transIndex;
    boolean transparency;
}
