package com.tencent.qcloud.tim.uikit.component.gatherimage;

import android.graphics.Bitmap;
import android.graphics.Canvas;

/* loaded from: classes.dex */
public interface Synthesizer {
    boolean asyncLoadImageList();

    void drawDrawable(Canvas canvas);

    Bitmap synthesizeImageList();
}
