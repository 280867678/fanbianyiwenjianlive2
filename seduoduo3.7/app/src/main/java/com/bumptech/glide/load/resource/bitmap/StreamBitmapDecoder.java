package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.resource.bitmap.Downsampler;
import com.bumptech.glide.util.ExceptionPassthroughInputStream;
import com.bumptech.glide.util.MarkEnforcingInputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public class StreamBitmapDecoder implements ResourceDecoder<InputStream, Bitmap> {

    /* renamed from: a */
    public final Downsampler f12027a;

    /* renamed from: b */
    public final ArrayPool f12028b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class UntrustedCallbacks implements Downsampler.DecodeCallbacks {

        /* renamed from: a */
        public final RecyclableBufferedInputStream f12029a;

        /* renamed from: b */
        public final ExceptionPassthroughInputStream f12030b;

        public UntrustedCallbacks(RecyclableBufferedInputStream recyclableBufferedInputStream, ExceptionPassthroughInputStream exceptionPassthroughInputStream) {
            this.f12029a = recyclableBufferedInputStream;
            this.f12030b = exceptionPassthroughInputStream;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeCallbacks
        /* renamed from: a */
        public void mo32493a() {
            this.f12029a.m32502a();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeCallbacks
        /* renamed from: a */
        public void mo32492a(BitmapPool bitmapPool, Bitmap bitmap) throws IOException {
            IOException a = this.f12030b.m32102a();
            if (a != null) {
                if (bitmap != null) {
                    bitmapPool.mo32526a(bitmap);
                }
                throw a;
            }
        }
    }

    public StreamBitmapDecoder(Downsampler downsampler, ArrayPool arrayPool) {
        this.f12027a = downsampler;
        this.f12028b = arrayPool;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo32371a(@NonNull InputStream inputStream, @NonNull Options options) {
        return this.f12027a.m32539a(inputStream);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Resource<Bitmap> mo32372a(@NonNull InputStream inputStream, int i, int i2, @NonNull Options options) throws IOException {
        RecyclableBufferedInputStream recyclableBufferedInputStream;
        boolean z;
        if (inputStream instanceof RecyclableBufferedInputStream) {
            recyclableBufferedInputStream = (RecyclableBufferedInputStream) inputStream;
            z = false;
        } else {
            recyclableBufferedInputStream = new RecyclableBufferedInputStream(inputStream, this.f12028b);
            z = true;
        }
        ExceptionPassthroughInputStream a = ExceptionPassthroughInputStream.m32101a(recyclableBufferedInputStream);
        try {
            return this.f12027a.m32537a(new MarkEnforcingInputStream(a), i, i2, options, new UntrustedCallbacks(recyclableBufferedInputStream, a));
        } finally {
            a.m32100b();
            if (z) {
                recyclableBufferedInputStream.m32500b();
            }
        }
    }
}
