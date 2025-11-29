package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.p139a.BitmapPool;
import com.bumptech.glide.load.resource.bitmap.VideoDecoder;

@Deprecated
/* renamed from: com.bumptech.glide.load.resource.bitmap.ag */
/* loaded from: classes.dex */
public class VideoBitmapDecoder extends VideoDecoder<ParcelFileDescriptor> {
    public VideoBitmapDecoder(Context context) {
        this(Glide.m25507b(context).m25508b());
    }

    public VideoBitmapDecoder(BitmapPool eVar) {
        super(eVar, new VideoDecoder.C1941e());
    }
}
