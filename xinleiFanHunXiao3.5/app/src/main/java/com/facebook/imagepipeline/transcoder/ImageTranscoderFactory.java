package com.facebook.imagepipeline.transcoder;

import androidx.annotation.Nullable;
import com.facebook.imageformat.ImageFormat;

/* loaded from: classes7.dex */
public interface ImageTranscoderFactory {
    @Nullable
    ImageTranscoder createImageTranscoder(ImageFormat imageFormat, boolean z);
}
