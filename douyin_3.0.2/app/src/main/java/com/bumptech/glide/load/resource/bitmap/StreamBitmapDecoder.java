package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.p139a.ArrayPool;
import com.bumptech.glide.load.engine.p139a.BitmapPool;
import com.bumptech.glide.load.resource.bitmap.Downsampler;
import com.bumptech.glide.util.ExceptionCatchingInputStream;
import com.bumptech.glide.util.MarkEnforcingInputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.resource.bitmap.ad */
/* loaded from: classes.dex */
public class StreamBitmapDecoder implements ResourceDecoder<InputStream, Bitmap> {

    /* renamed from: a */
    private final Downsampler f12148a;

    /* renamed from: b */
    private final ArrayPool f12149b;

    public StreamBitmapDecoder(Downsampler oVar, ArrayPool bVar) {
        this.f12148a = oVar;
        this.f12149b = bVar;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo24532a(@NonNull InputStream inputStream, @NonNull Options fVar) {
        return this.f12148a.m24655a(inputStream);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Resource<Bitmap> mo24533a(@NonNull InputStream inputStream, int i, int i2, @NonNull Options fVar) throws IOException {
        RecyclableBufferedInputStream zVar;
        boolean z;
        if (inputStream instanceof RecyclableBufferedInputStream) {
            zVar = (RecyclableBufferedInputStream) inputStream;
            z = false;
        } else {
            zVar = new RecyclableBufferedInputStream(inputStream, this.f12149b);
            z = true;
        }
        ExceptionCatchingInputStream a = ExceptionCatchingInputStream.m24215a(zVar);
        try {
            return this.f12148a.m24653a(new MarkEnforcingInputStream(a), i, i2, fVar, new C1928a(zVar, a));
        } finally {
            a.m24212c();
            if (z) {
                zVar.m24612b();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StreamBitmapDecoder.java */
    /* renamed from: com.bumptech.glide.load.resource.bitmap.ad$a */
    /* loaded from: classes.dex */
    public static class C1928a implements Downsampler.AbstractC1943a {

        /* renamed from: a */
        private final RecyclableBufferedInputStream f12150a;

        /* renamed from: b */
        private final ExceptionCatchingInputStream f12151b;

        C1928a(RecyclableBufferedInputStream zVar, ExceptionCatchingInputStream dVar) {
            this.f12150a = zVar;
            this.f12151b = dVar;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.Downsampler.AbstractC1943a
        /* renamed from: a */
        public void mo24644a() {
            this.f12150a.m24614a();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.Downsampler.AbstractC1943a
        /* renamed from: a */
        public void mo24643a(BitmapPool eVar, Bitmap bitmap) throws IOException {
            IOException b = this.f12151b.m24214b();
            if (b != null) {
                if (bitmap != null) {
                    eVar.mo24640a(bitmap);
                }
                throw b;
            }
        }
    }
}
