package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.p146a.ArrayPool;
import com.bumptech.glide.load.engine.p146a.BitmapPool;
import com.bumptech.glide.load.resource.bitmap.Downsampler;
import com.bumptech.glide.util.ExceptionCatchingInputStream;
import com.bumptech.glide.util.MarkEnforcingInputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.resource.bitmap.ad */
/* loaded from: classes.dex */
public class StreamBitmapDecoder implements ResourceDecoder<InputStream, Bitmap> {

    /* renamed from: a */
    private final Downsampler f13892a;

    /* renamed from: b */
    private final ArrayPool f13893b;

    public StreamBitmapDecoder(Downsampler oVar, ArrayPool bVar) {
        this.f13892a = oVar;
        this.f13893b = bVar;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo27665a(@NonNull InputStream inputStream, @NonNull Options fVar) {
        return this.f13892a.m27788a(inputStream);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Resource<Bitmap> mo27666a(@NonNull InputStream inputStream, int i, int i2, @NonNull Options fVar) throws IOException {
        RecyclableBufferedInputStream zVar;
        boolean z;
        if (inputStream instanceof RecyclableBufferedInputStream) {
            zVar = (RecyclableBufferedInputStream) inputStream;
            z = false;
        } else {
            zVar = new RecyclableBufferedInputStream(inputStream, this.f13893b);
            z = true;
        }
        ExceptionCatchingInputStream a = ExceptionCatchingInputStream.m27348a(zVar);
        try {
            return this.f13892a.m27786a(new MarkEnforcingInputStream(a), i, i2, fVar, new C2213a(zVar, a));
        } finally {
            a.m27345c();
            if (z) {
                zVar.m27745b();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StreamBitmapDecoder.java */
    /* renamed from: com.bumptech.glide.load.resource.bitmap.ad$a */
    /* loaded from: classes.dex */
    public static class C2213a implements Downsampler.AbstractC2228a {

        /* renamed from: a */
        private final RecyclableBufferedInputStream f13894a;

        /* renamed from: b */
        private final ExceptionCatchingInputStream f13895b;

        C2213a(RecyclableBufferedInputStream zVar, ExceptionCatchingInputStream dVar) {
            this.f13894a = zVar;
            this.f13895b = dVar;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.Downsampler.AbstractC2228a
        /* renamed from: a */
        public void mo27777a() {
            this.f13894a.m27747a();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.Downsampler.AbstractC2228a
        /* renamed from: a */
        public void mo27776a(BitmapPool eVar, Bitmap bitmap) throws IOException {
            IOException b = this.f13895b.m27347b();
            if (b != null) {
                if (bitmap != null) {
                    eVar.mo27773a(bitmap);
                }
                throw b;
            }
        }
    }
}
