package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.p146a.BitmapPool;
import com.bumptech.glide.load.resource.bitmap.VideoDecoder;

@Deprecated
/* renamed from: com.bumptech.glide.load.resource.bitmap.ag */
/* loaded from: classes.dex */
public class VideoBitmapDecoder extends VideoDecoder<ParcelFileDescriptor> {
    public VideoBitmapDecoder(Context context) {
        this(Glide.m28640b(context).m28641b());
    }

    public VideoBitmapDecoder(BitmapPool eVar) {
        super(eVar, new VideoDecoder.C2226e());
    }
}
